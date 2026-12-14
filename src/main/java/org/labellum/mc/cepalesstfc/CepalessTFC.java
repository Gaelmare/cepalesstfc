package org.labellum.mc.cepalesstfc;

import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.packs.PackType;
import net.minecraft.server.packs.repository.Pack;
import net.minecraft.server.packs.repository.PackSource;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.event.AddPackFindersEvent;

@Mod(CepalessTFC.MOD_ID)
public final class CepalessTFC
{
    public static final String MOD_ID = "cepalesstfc";

    public CepalessTFC(IEventBus modBus)
    {
        modBus.addListener(CepalessTFC::addPackFinders);
    }

    /**
     * Registers resourcepacks/cepalesstfc as its own resource pack instead of folding it into the
     * shared "Mod Resources" pack, which sits below every user-selected pack. 
     * This allows the resources in this mod to be moved separately
     */
    private static void addPackFinders(AddPackFindersEvent event)
    {
        event.addPackFinders(
            ResourceLocation.fromNamespaceAndPath(MOD_ID, "resourcepacks/cepalesstfc"),
            PackType.CLIENT_RESOURCES,
            Component.literal("Cepaless TFC"),
            PackSource.BUILT_IN,
            true,
            Pack.Position.TOP
        );
    }
}
