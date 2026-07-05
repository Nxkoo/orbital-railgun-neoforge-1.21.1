package com.github.nxkoo.orbitalrailgunneoforge.energy;

import com.github.nxkoo.orbitalrailgunneoforge.ForgeOrbitalRailgunMod;
import com.github.nxkoo.orbitalrailgunneoforge.config.OrbitalConfig;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.energy.EnergyStorage;

public class RailgunEnergyStorage extends EnergyStorage {
    private final ItemStack container;

    public RailgunEnergyStorage(ItemStack container) {
        super(OrbitalConfig.ENERGY_COST.get());
        this.container = container;
        this.energy = Math.max(0, Math.min(capacity, container.getOrDefault(ForgeOrbitalRailgunMod.RAILGUN_ENERGY.get(), 0)));
    }

    public static RailgunEnergyStorage of(ItemStack container) {
        return new RailgunEnergyStorage(container);
    }

    @Override
    public int receiveEnergy(int maxReceive, boolean simulate) {
        int energyReceived = super.receiveEnergy(maxReceive, simulate);
        if (!simulate && energyReceived != 0) {
            container.set(ForgeOrbitalRailgunMod.RAILGUN_ENERGY.get(), this.energy);
        }
        return energyReceived;
    }

    @Override
    public int extractEnergy(int maxExtract, boolean simulate) {
        int energyExtracted = super.extractEnergy(maxExtract, simulate);
        if (!simulate && energyExtracted != 0) {
            container.set(ForgeOrbitalRailgunMod.RAILGUN_ENERGY.get(), this.energy);
        }
        return energyExtracted;
    }
}
