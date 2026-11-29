package kangal.death_recovery.menu;

import net.minecraft.world.item.component.ResolvableProfile;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.SimpleMenuProvider;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;

import java.util.Map;
import java.util.function.Consumer;

public class MenuManager {

    public static void open(ServerPlayer player) {
        SimpleContainer inventory = new SimpleContainer(27);

        ItemStack btn = createButton(
                Items.AIR,
                "LONG BUTTON"
        );


        inventory.setItem(11, btn);
        inventory.setItem(12, btn);
        inventory.setItem(13, btn);
        inventory.setItem(14, btn);
        inventory.setItem(15, btn);

        Map<Integer, Consumer<ServerPlayer>> actions = Map.of(
                11, MenuManager::open2,
                12, MenuManager::open2,
                13, MenuManager::open2,
                14, MenuManager::open2,
                15, MenuManager::open2
        );

        // Make player open the menu
        player.openMenu(
                new SimpleMenuProvider(
                        (containerId, playerInventory, player1) ->
                                new ActionMenu(
                                        containerId,
                                        playerInventory,
                                        inventory,
                                        actions
                                ),
                        Component.empty()
                )
        );

    }

    public static void open2(ServerPlayer player) {
        SimpleContainer inventory = new SimpleContainer(27);

        ItemStack revive_btn = createButton(
                Items.PLAYER_HEAD,
                "go back boy"
        );
        revive_btn.set(DataComponents.PROFILE, ResolvableProfile.createResolved(player.getGameProfile()));

        inventory.setItem(13, revive_btn);

        Map<Integer, Consumer<ServerPlayer>> actions = Map.of(
                13, MenuManager::open
        );

        // Make player open the menu
        player.openMenu(
                new SimpleMenuProvider(
                        (containerId, playerInventory, player1) ->
                                new ActionMenu(
                                        containerId,
                                        playerInventory,
                                        inventory,
                                        actions
                                ),
                        Component.empty()
                )
        );

    }

    private static ItemStack createButton(Item item, String name){

        ItemStack stack = new ItemStack(item);

        stack.set(DataComponents.CUSTOM_NAME,
                Component.literal(name)
        );

        return stack;
    }

}
