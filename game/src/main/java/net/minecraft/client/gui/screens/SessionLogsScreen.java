package net.minecraft.client.gui.screens;

import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.StringWidget;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import java.util.ArrayList;
import java.util.List;

public class SessionLogsScreen extends Screen {
   private final Screen parent;
   private final List<String> logLines = new ArrayList<>();

   public SessionLogsScreen(Screen parent) {
      super(Component.literal("Session Logs"));
      this.parent = parent;
      // Placeholder session logs
      this.logLines.add("[Session] Client started");
      this.logLines.add("[Session] World loaded");
      this.logLines.add("[Session] Player joined");
      this.logLines.add("[Session] Redstone traps active");
      this.logLines.add("[Session] FPS: " + (this.minecraft != null ? this.minecraft.getFps() : "N/A"));
      this.logLines.add("[Session] Session time tracking enabled");
   }

   @Override
   protected void init() {
      super.init();
      int y = 40;
      for (int i = 0; i < Math.min(this.logLines.size(), 12); i++) {
         String line = this.logLines.get(i);
         this.addRenderableWidget(new StringWidget(20, y, this.width - 40, 10, Component.literal(line), this.font));
         y += 12;
      }
      this.addRenderableWidget(Button.builder(Component.literal("Back"), button -> this.minecraft.gui.setScreen(this.parent))
         .bounds(this.width / 2 - 100, this.height - 30, 200, 20)
         .build());
   }

   @Override
   public void extractBackground(GuiGraphicsExtractor graphics, int mouseX, int mouseY, float partialTick) {
      this.extractMenuBackground(graphics);
   }
}
