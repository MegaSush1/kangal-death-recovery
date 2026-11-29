package kangal.death_recovery.menu;

import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.Container;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.ChestMenu;
import net.minecraft.world.inventory.ContainerInput;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.item.ItemStack;
import org.jspecify.annotations.NonNull;

import java.util.Map;
import java.util.function.Consumer;

public class ActionMenu extends ChestMenu {

    private final Map<Integer, Consumer<ServerPlayer>> actions;

    public ActionMenu(
            int containerId,
            Inventory inventory,
            Container container,
            Map<Integer, Consumer<ServerPlayer>> actions)
    {
        super(
                MenuType.GENERIC_9x3,
                containerId,
                inventory,
                container,
                3
        );

        this.actions = actions;
    }

    @Override
    public void clicked(
            int slotIndex,
            int buttonNum,
            @NonNull ContainerInput containerInput,
            @NonNull Player player
    ) {

        // check if not serverplayer
        if (!(player instanceof ServerPlayer serverPlayer)){
            return;
        }

        // only left click
        if (containerInput != ContainerInput.PICKUP || buttonNum != 0){
            return;
        }

        // only click inside chest inventory
        if (slotIndex < 0 || slotIndex >= 27){
            return;
        }

        Consumer<ServerPlayer> action = actions.get(slotIndex);

        if (action != null){
            action.accept(serverPlayer);
        }

    }

    @Override
    public @NonNull ItemStack quickMoveStack (@NonNull Player player, int slotIndex){
        return ItemStack.EMPTY;
    }
}
