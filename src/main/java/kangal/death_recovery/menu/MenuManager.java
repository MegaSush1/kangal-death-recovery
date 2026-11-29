package kangal.death_recovery.menu;

import net.minecraft.world.item.component.ItemLore;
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

        ItemStack recover_btn = createButton(Items.SKELETON_SKULL,
                Component.literal("Use a recover ticket")
        );


        inventory.setItem(11, recover_btn);
        inventory.setItem(12, recover_btn);
        inventory.setItem(13, recover_btn);
        inventory.setItem(14, recover_btn);
        inventory.setItem(15, recover_btn);

        Map<Integer, Consumer<ServerPlayer>> actions = Map.of(
                11, MenuManager::confirmation,
                12, MenuManager::confirmation,
                13, MenuManager::confirmation,
                14, MenuManager::confirmation,
                15, MenuManager::confirmation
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

    public static void confirmation(ServerPlayer player) {
        SimpleContainer inventory = new SimpleContainer(27);

        ItemStack revive_btn = createButton(
                Items.PLAYER_HEAD,
                Component.literal("Confirm ?")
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

    private static ItemStack createButton(Item item, Component name){

        ItemStack stack = new ItemStack(item);

        stack.set(DataComponents.CUSTOM_NAME, name);

        return stack;
    }

    private static ItemStack createButton(Item item, Component name, Component lore){

        ItemStack stack = createButton(item, name);
        stack.set(DataComponents.LORE, ItemLore.EMPTY.withLineAdded(lore));

        return stack;
    }

    private static ItemStack createCustomButton(Component name,String namespace, String path){

        ItemStack stack = new ItemStack(Items.PAPER);

        stack.set(DataComponents.CUSTOM_NAME, name);
        stack.set(DataComponents.ITEM_MODEL, Identifier.fromNamespaceAndPath(namespace, path));

        return stack;
    }

    private static ItemStack createCustomButton(Component name, Component lore, String namespace, String path){

        ItemStack stack = createCustomButton(name,namespace,path);

        stack.set(DataComponents.LORE, ItemLore.EMPTY.withLineAdded(lore));

        return stack;
    }

}
