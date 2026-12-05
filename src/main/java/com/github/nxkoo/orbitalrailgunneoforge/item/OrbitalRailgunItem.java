package com.github.nxkoo.orbitalrailgunneoforge.item;

import com.github.nxkoo.orbitalrailgunneoforge.client.item.OrbitalRailgunRenderer;
import com.github.nxkoo.orbitalrailgunneoforge.config.OrbitalConfig;
import com.github.nxkoo.orbitalrailgunneoforge.registry.ModSounds;
import net.minecraft.ChatFormatting;
import net.minecraft.client.renderer.BlockEntityWithoutLevelRenderer;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.util.Mth;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.UseAnim;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.gameevent.GameEvent;
import net.neoforged.neoforge.capabilities.Capabilities;
import net.neoforged.neoforge.client.extensions.common.IClientItemExtensions;
import net.neoforged.neoforge.energy.IEnergyStorage;
import software.bernie.geckolib.animatable.GeoItem;
import software.bernie.geckolib.animatable.instance.AnimatableInstanceCache;
import software.bernie.geckolib.animation.AnimatableManager;
import software.bernie.geckolib.util.GeckoLibUtil;

import java.util.List;
import java.util.function.Consumer;

import static net.minecraft.ChatFormatting.GRAY;
import static net.minecraft.ChatFormatting.GREEN;

public class OrbitalRailgunItem extends Item implements GeoItem {

    private final AnimatableInstanceCache cache = GeckoLibUtil.createInstanceCache(this);

    public OrbitalRailgunItem( Properties properties ) {
        super(properties);
    }

    @Override
    public UseAnim getUseAnimation( ItemStack stack ) {
        return UseAnim.NONE;
    }

    @Override
    public int getUseDuration( ItemStack stack, LivingEntity entity ) {
        return 72000;
    }

    @Override
    public InteractionResultHolder<ItemStack> use( Level level, Player player, InteractionHand hand ) {
        ItemStack stack = player.getItemInHand(hand);
        if ( player.getCooldowns().isOnCooldown(this) ) {
            return InteractionResultHolder.fail(stack);
        }

        player.startUsingItem(hand);
        if ( level.isClientSide /*&& ModSounds.SCOPE_ON.isPresent()*/ ) {
            player.playSound(ModSounds.SCOPE_ON.get(), 1.0F, 1.0F);
        }
        return InteractionResultHolder.consume(stack);
    }

    @Override
    public void releaseUsing( ItemStack stack, Level level, LivingEntity livingEntity, int timeLeft ) {
        if ( livingEntity instanceof Player player ) {
            player.gameEvent(GameEvent.ITEM_INTERACT_FINISH);
        }
    }

    public void applyCooldown( Player player ) {
        int ticks = Math.max(0, OrbitalConfig.COOLDOWN.get());

        // Prefer server-side so the ClientboundCooldownPacket is sent automatically.
        if ( player instanceof net.minecraft.server.level.ServerPlayer sp ) {
            sp.getCooldowns().addCooldown(this, ticks);
        } else {
            // Fallback (e.g., if called client-side by mistake)
            player.getCooldowns().addCooldown(this, ticks);
        }
    }

    private static float getRelativeEnergy(ItemStack stack) {
        IEnergyStorage storage = stack.getCapability(Capabilities.EnergyStorage.ITEM);
        int capacity = storage == null ? 0 : storage.getMaxEnergyStored();
        return capacity > 0 ? storage.getEnergyStored() / (float) capacity : 0f;
    }

    @Override
    public boolean isBarVisible(ItemStack stack) {
        return OrbitalConfig.getRailgunEnergyCost() > 0;
    }

    @Override
    public int getBarWidth(ItemStack stack) {
        return (int) (getRelativeEnergy(stack) * MAX_BAR_WIDTH);
    }

    @Override
    public int getBarColor(ItemStack stack) {
        return Mth.hsvToRgb(getRelativeEnergy(stack) / 3f, 1, 1);
    }

    @SuppressWarnings("removal")
    @Override
    public void initializeClient( Consumer<IClientItemExtensions> consumer ) {
        consumer.accept(new IClientItemExtensions() {
            private OrbitalRailgunRenderer renderer;

            @Override
            public BlockEntityWithoutLevelRenderer getCustomRenderer() {
                if ( renderer == null ) {
                    renderer = new OrbitalRailgunRenderer();
                }
                return renderer;
            }
        });
    }

    @Override
    public void registerControllers( AnimatableManager.ControllerRegistrar controllerRegistrar ) {
    }

    @Override
    public AnimatableInstanceCache getAnimatableInstanceCache() {
        return cache;
    }

    @Override
    public void appendHoverText( ItemStack stack, TooltipContext p_339594_, List<Component> tooltip, TooltipFlag p_41424_ ) {

        IEnergyStorage energy = stack.getCapability(Capabilities.EnergyStorage.ITEM);
        if (energy != null && energy.getMaxEnergyStored() > 0) {
            MutableComponent storedText = Component.literal(String.valueOf(energy.getEnergyStored())).withStyle(GREEN);
            MutableComponent capacityText = Component.literal(String.valueOf(energy.getMaxEnergyStored())).withStyle(GREEN);
            tooltip.add(Component.translatable("tooltip.orbital_railgun.energy", storedText, capacityText).withStyle(GRAY));
        }

        // Basic one-line tooltip from lang file
        tooltip.add(net.minecraft.network.chat.Component.translatable(getDescriptionId(stack) + ".tooltip")
                .withStyle(ChatFormatting.GRAY));

        if (OrbitalConfig.consumesRailgunOnUse()) {
            tooltip.add(net.minecraft.network.chat.Component.translatable("tooltip.orbital_railgun.consumed_on_use")
                    .withStyle(ChatFormatting.RED, ChatFormatting.ITALIC));
        }

        // Optional: extra details on SHIFT
        if ( net.minecraft.client.gui.screens.Screen.hasShiftDown() ) {
            tooltip.add(net.minecraft.network.chat.Component.translatable(getDescriptionId(stack) + ".tooltip.shift1")
                    .withStyle(ChatFormatting.DARK_AQUA));
            tooltip.add(net.minecraft.network.chat.Component.translatable(getDescriptionId(stack) + ".tooltip.shift2")
                    .withStyle(ChatFormatting.DARK_GREEN));
            tooltip.add(net.minecraft.network.chat.Component.translatable(getDescriptionId(stack) + ".tooltip.shift3")
                    .withStyle(ChatFormatting.DARK_RED));
        } else {
            tooltip.add(net.minecraft.network.chat.Component.translatable("tooltip.orbital_railgun.hold_shift")
                    .withStyle(ChatFormatting.YELLOW, ChatFormatting.ITALIC));
        }
    }
}
