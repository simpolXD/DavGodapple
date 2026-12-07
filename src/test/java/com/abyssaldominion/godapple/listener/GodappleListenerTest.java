package com.abyssaldominion.godapple.listener;

import com.abyssaldominion.godapple.AbyssalDominionGodapple;
import com.abyssaldominion.godapple.manager.ConfigManager;
import org.bukkit.Material;
import org.bukkit.Server;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.player.PlayerItemConsumeEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.scheduler.BukkitScheduler;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class GodappleListenerTest {
    @Test
    void handlerReceivesOnlySuccessfulEventsAtMonitorPriority() throws Exception {
        var registration = GodappleListener.class
            .getMethod("onPlayerItemConsume", PlayerItemConsumeEvent.class)
            .getAnnotation(EventHandler.class);
        assertTrue(registration.ignoreCancelled());
        assertEquals(EventPriority.MONITOR, registration.priority());
    }

    @Test
    void cancelledEventsDoNotScheduleAnyWorkEvenRepeatedly() {
        var plugin = mock(AbyssalDominionGodapple.class);
        var listener = new GodappleListener(plugin);
        var event = mock(PlayerItemConsumeEvent.class);
        when(event.isCancelled()).thenReturn(true);
        for (int i = 0; i < 1000; i++) listener.onPlayerItemConsume(event);
        verifyNoInteractions(plugin);
        verify(event, never()).getPlayer();
    }

    @Test
    void cancellationAfterHandlerPreventsEffectApplication() {
        var plugin = mock(AbyssalDominionGodapple.class);
        var config = mock(ConfigManager.class);
        var server = mock(Server.class);
        var scheduler = mock(BukkitScheduler.class);
        var player = mock(Player.class);
        var event = mock(PlayerItemConsumeEvent.class);
        var apple = mock(ItemStack.class);
        when(apple.getType()).thenReturn(Material.ENCHANTED_GOLDEN_APPLE);
        when(event.getItem()).thenReturn(apple);
        when(event.getPlayer()).thenReturn(player);
        when(plugin.getConfigManager()).thenReturn(config);
        when(config.isEnabled()).thenReturn(true);
        when(plugin.getServer()).thenReturn(server);
        when(server.getScheduler()).thenReturn(scheduler);

        new GodappleListener(plugin).onPlayerItemConsume(event);

        var task = ArgumentCaptor.forClass(Runnable.class);
        verify(scheduler).runTaskLater(same(plugin), task.capture(), eq(1L));
        when(event.isCancelled()).thenReturn(true);
        task.getValue().run();
        verifyNoInteractions(player);
    }
}
