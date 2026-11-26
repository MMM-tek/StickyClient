package net.minecraft.client.gui.screens;

import java.util.List;
import net.minecraft.client.SessionLogManager;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.StringWidget;
import net.minecraft.network.chat.Component;

public class SessionLogsScreen extends Screen {
   private final Screen parent;
   private int scrollOffset = 0;

   public SessionLogsScreen(Screen parent) {
      super(Component.literal("Session Logs"));
      this.parent = parent;
      SessionLogManager.get().log("Session Logs screen opened");
   }

   @Override
   protected void init() {
      super.init();
      List<String> entries = SessionLogManager.get().getEntries();
      int visibleLines = 18;
      int start = Math.max(0, entries.size() - visibleLines - scrollOffset);
      int y = 30;
      for (int i = start; i < Math.min(start + visibleLines, entries.size()); i++) {
         String line = entries.get(i);
         this.addRenderableWidget(new StringWidget(10, y, this.width - 20, 10, Component.literal(line), this.font));
         y += 11;
      }
      if (entries.isEmpty()) {
         this.addRenderableWidget(new StringWidget(this.width / 2 - 60, this.height / 2, 120, 10, Component.literal("No session logs yet"), this.font));
      }
      this.addRenderableWidget(Button.builder(Component.literal("Clear"), button -> {
         SessionLogManager.get().clear();
         this.minecraft.gui.setScreen(new SessionLogsScreen(this.parent));
      }).bounds(this.width / 2 - 155, this.height - 28, 100, 20).build());
      this.addRenderableWidget(Button.builder(Component.literal("Back"), button -> this.minecraft.gui.setScreen(this.parent))
         .bounds(this.width / 2 - 50, this.height - 28, 100, 20)
         .build());
      this.addRenderableWidget(Button.builder(Component.literal("Refresh"), button -> this.minecraft.gui.setScreen(new SessionLogsScreen(this.parent)))
         .bounds(this.width / 2 + 55, this.height - 28, 100, 20)
         .build());
   }

   @Override
   public void extractBackground(GuiGraphicsExtractor graphics, int mouseX, int mouseY, float partialTick) {
      this.extractMenuBackground(graphics);
   }
}
