package com.github.nxkoo.orbitalrailgunneoforge.energy;

import com.github.nxkoo.orbitalrailgunneoforge.ForgeOrbitalRailgunMod;
import com.github.nxkoo.orbitalrailgunneoforge.config.OrbitalConfig;
import net.minecraft.util.Mth;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.energy.IEnergyStorage;

public class RailgunEnergyStorage implements IEnergyStorage {
    private final ItemStack stack;

    public RailgunEnergyStorage(ItemStack stack) {
        this.stack = stack;
    }

    @Override
    public int receiveEnergy(int maxReceive, boolean simulate) {
        int capacity = getMaxEnergyStored();
        int energy = getStoredEnergy(capacity);
        int received = Math.min(Math.max(0, maxReceive), capacity - energy);
        if (!simulate && received > 0) {
            stack.set(ForgeOrbitalRailgunMod.RAILGUN_ENERGY.get(), energy + received);
        }
        return received;
    }

    @Override
    public int extractEnergy(int maxExtract, boolean simulate) {
        int energy = getEnergyStored();
        int extracted = Math.min(Math.max(0, maxExtract), energy);
        if (!simulate && extracted > 0) {
            stack.set(ForgeOrbitalRailgunMod.RAILGUN_ENERGY.get(), energy - extracted);
        }
        return extracted;
    }

    @Override
    public int getEnergyStored() {
        return getStoredEnergy(getMaxEnergyStored());
    }

    @Override
    public int getMaxEnergyStored() {
        return OrbitalConfig.getRailgunEnergyCost();
    }

    @Override
    public boolean canExtract() {
        return getMaxEnergyStored() > 0;
    }

    @Override
    public boolean canReceive() {
        return getMaxEnergyStored() > 0;
    }

    private int getStoredEnergy(int capacity) {
        return Mth.clamp(stack.getOrDefault(ForgeOrbitalRailgunMod.RAILGUN_ENERGY.get(), 0), 0, capacity);
    }
}
