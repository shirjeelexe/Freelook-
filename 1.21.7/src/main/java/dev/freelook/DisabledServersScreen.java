package dev.freelook;
import net.minecraft.client.gui.*; import net.minecraft.client.gui.screen.*; import net.minecraft.client.gui.widget.*; import net.minecraft.text.Text;
public final class DisabledServersScreen extends Screen {
 private final Screen parent; private TextFieldWidget address; public DisabledServersScreen(Screen p){super(Text.literal("Disabled Servers"));parent=p;}
 @Override protected void init(){int x=width/2-150,y=35;address=new TextFieldWidget(textRenderer,x,y,220,20,Text.literal("Server address"));address.setMaxLength(255);addDrawableChild(address);
 addDrawableChild(ButtonWidget.builder(Text.literal("Add"),b->{String s=address.getText().trim().toLowerCase();if(!s.isEmpty())FreeLookClient.disabled.add(s);address.setText("");FreeLookClient.save();clearAndInit();}).dimensions(x+226,y,74,20).build());
 int row=y+30;for(String server:FreeLookClient.disabled){if(row>height-50)break;addDrawableChild(new TextWidget(x,row,220,20,Text.literal(server),textRenderer));final String entry=server;addDrawableChild(ButtonWidget.builder(Text.literal("Remove"),b->{FreeLookClient.disabled.remove(entry);FreeLookClient.save();clearAndInit();}).dimensions(x+226,row,74,20).build());row+=24;}
 addDrawableChild(ButtonWidget.builder(Text.literal("Done"),b->client.setScreen(parent)).dimensions(width/2-100,height-35,200,20).build()); }
 @Override public void render(net.minecraft.client.gui.DrawContext c,int mx,int my,float d){renderBackground(c,mx,my,d);super.render(c,mx,my,d);}
 @Override public void close(){client.setScreen(parent);}
}
