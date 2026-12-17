package dev.freelook;
import net.minecraft.client.gui.*; import net.minecraft.client.gui.screen.*; import net.minecraft.client.gui.widget.ButtonWidget; import net.minecraft.text.Text;
public final class SettingsScreen extends Screen {
 private final Screen parent; public SettingsScreen(Screen p){super(Text.literal("FreeLook"));parent=p;}
 @Override protected void init(){int x=width/2-100,y=height/4;
  addDrawableChild(ButtonWidget.builder(Text.literal("Mode: "+(FreeLookClient.toggle?"Toggle":"Hold")),b->{FreeLookClient.toggle=!FreeLookClient.toggle;FreeLookClient.stop();FreeLookClient.save();b.setMessage(Text.literal("Mode: "+(FreeLookClient.toggle?"Toggle":"Hold")));}).dimensions(x,y,200,20).build());
  addDrawableChild(ButtonWidget.builder(perspectiveText(),b->{FreeLookClient.perspective=(FreeLookClient.perspective+1)%3;FreeLookClient.save();b.setMessage(perspectiveText());}).dimensions(x,y+26,200,20).build());
  addDrawableChild(ButtonWidget.builder(Text.literal("Disabled Servers ("+FreeLookClient.disabled.size()+")"),b->client.setScreen(new DisabledServersScreen(this))).dimensions(x,y+52,200,20).build());
  addDrawableChild(ButtonWidget.builder(Text.literal("Done"),b->{FreeLookClient.save();client.setScreen(parent);}).dimensions(x,y+88,200,20).build()); }
 @Override public void close(){FreeLookClient.save();client.setScreen(parent);}
 private static Text perspectiveText(){String value=switch(FreeLookClient.perspective){case FreeLookClient.FIRST_PERSON->"First Person";case FreeLookClient.SECOND_PERSON->"Second Person";default->"Third Person";};return Text.literal("Perspective: "+value);}
}
