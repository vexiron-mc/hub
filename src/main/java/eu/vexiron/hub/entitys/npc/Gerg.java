package eu.vexiron.hub.entitys.npc;

import eu.vexiron.hub.entitys.tags.NpcTags;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import net.minestom.server.component.DataComponents;
import net.minestom.server.coordinate.Pos;
import net.minestom.server.entity.Entity;
import net.minestom.server.entity.EntityType;
import net.minestom.server.entity.VillagerProfession;
import net.minestom.server.entity.VillagerType;
import net.minestom.server.entity.metadata.villager.VillagerMeta;

import static eu.vexiron.hub.world.Init.instance;

public class Gerg {
    public Gerg() {
        Pos spawnPosition = new Pos(-0.8D,200.5D,2.8D, 210f, 0f);
        Entity villager = new Entity(EntityType.VILLAGER);
        VillagerMeta meta = (VillagerMeta) villager.getEntityMeta();
        villager.set(DataComponents.CUSTOM_NAME,
                Component.text("Gerg", NamedTextColor.WHITE));
        villager.setCustomNameVisible(true);
        villager.setTag(NpcTags.ID, "gerg");
        meta.setVillagerData(new VillagerMeta.VillagerData(
                VillagerType.PLAINS,
                VillagerProfession.LIBRARIAN,
                VillagerMeta.Level.JOURNEYMAN
        ));

        villager.setInstance(instance, spawnPosition);
    }
}
