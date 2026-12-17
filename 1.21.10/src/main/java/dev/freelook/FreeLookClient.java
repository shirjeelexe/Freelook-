package dev.freelook;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import net.minecraft.util.Identifier;
import org.lwjgl.glfw.GLFW;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import java.util.*;
import java.nio.file.*;

public final class FreeLookClient implements ClientModInitializer {
 public static KeyBinding ACTIVATE, MENU;
 private static final KeyBinding.Category CATEGORY=KeyBinding.Category.create(Identifier.of("freelook","main"));
 public static final int FIRST_PERSON=0, SECOND_PERSON=1, THIRD_PERSON=2;
 public static boolean active=false, toggle=false;
 public static int perspective=THIRD_PERSON;
 public static float yaw, pitch;
 public static float zoomProgress;
 public static boolean vanillaThirdPerson;
 private static float zoomFrom, zoomTarget;
 private static long zoomStartedAtNanos=System.nanoTime();
 private static final long ZOOM_DURATION_NANOS=280_000_000L;
 public static final Set<String> disabled=new LinkedHashSet<>();
 private static boolean wasDown;
 private static net.minecraft.client.world.ClientWorld lastWorld;
 private static final Path FILE=Paths.get("config/freelook.properties");
 public static boolean allowed(MinecraftClient c) {
  if(c.player==null||c.world==null||c.isInSingleplayer()) return c.player!=null&&c.world!=null;
  if(c.getCurrentServerEntry()==null) return false;
  String a=c.getCurrentServerEntry().address;
  return !disabled.contains(normalize(a));
 }
 private static String normalize(String s){ return s.trim().toLowerCase(Locale.ROOT).replaceAll("\\.$",""); }
 public static void start(MinecraftClient c){ if(!allowed(c)||c.player.isSleeping())return; active=true; yaw=c.player.getYaw(); pitch=c.player.getPitch(); }
 public static void stop(){ active=false; }
 public static void updateZoom(){
  float target=active&&perspective!=FIRST_PERSON?1f:0f;
  if(target!=zoomTarget){zoomFrom=zoomProgress;zoomTarget=target;zoomStartedAtNanos=System.nanoTime();}
  if(zoomProgress==zoomTarget)return;
  float t=Math.min(1f,(System.nanoTime()-zoomStartedAtNanos)/(float)ZOOM_DURATION_NANOS);
  float eased=t*t*t*(t*(t*6f-15f)+10f);
  zoomProgress=zoomFrom+(zoomTarget-zoomFrom)*eased;
  if(t>=1f)zoomProgress=zoomTarget;
 }
 public static boolean cameraThirdPerson(boolean original){
  updateZoom();
  if(active)return perspective!=FIRST_PERSON;
  return zoomProgress>0f||original;
 }
 public static boolean cameraFrontView(boolean original){
  if(active||zoomProgress>0f)return perspective==SECOND_PERSON;
  return original;
 }
 public static float cameraDistance(float vanillaDistance){
  if(!active&&zoomProgress<=0f)return vanillaDistance;
  float t=tZoom(zoomProgress);
  float normalDistance=vanillaThirdPerson?vanillaDistance:0f;
  return normalDistance+(vanillaDistance-normalDistance)*t;
 }
 private static float tZoom(float value){return value*(3f-2f*value);}
 public static boolean hideHand(){return active||zoomProgress>0f;}
 @Override public void onInitializeClient(){ load();
  ACTIVATE=KeyBindingHelper.registerKeyBinding(new KeyBinding("key.freelook.activate",InputUtil.Type.KEYSYM,GLFW.GLFW_KEY_LEFT_ALT,CATEGORY));
  MENU=KeyBindingHelper.registerKeyBinding(new KeyBinding("key.freelook.menu",InputUtil.Type.KEYSYM,GLFW.GLFW_KEY_M,CATEGORY));
  ClientTickEvents.END_CLIENT_TICK.register(c->{
   if(lastWorld!=c.world){ if(lastWorld!=null)stop(); lastWorld=c.world; }
   while(MENU.wasPressed()) c.setScreen(new SettingsScreen(c.currentScreen));
   boolean down=ACTIVATE.isPressed();
   if(!allowed(c)||c.player.isSleeping()) stop();
   else if(toggle){ if(ACTIVATE.wasPressed()){if(active)stop();else start(c);} }
   else { if(down&&!wasDown)start(c); if(!down)stop(); }
   updateZoom();
   wasDown=down;
  });
 }
 public static void save(){ try{Files.createDirectories(FILE.getParent()); Properties p=new Properties();p.setProperty("mode",toggle?"toggle":"hold");p.setProperty("perspective",Integer.toString(perspective));p.setProperty("disabled",String.join(";",disabled));try(var o=Files.newOutputStream(FILE)){p.store(o,"FreeLook settings");}}catch(Exception ignored){} }
 private static void load(){try{Properties p=new Properties();if(Files.exists(FILE))try(var in=Files.newInputStream(FILE)){p.load(in);}toggle="toggle".equals(p.getProperty("mode"));String saved=p.getProperty("perspective","2");perspective=saved.equalsIgnoreCase("first")?FIRST_PERSON:saved.equalsIgnoreCase("third")?THIRD_PERSON:saved.equalsIgnoreCase("second")?SECOND_PERSON:Integer.parseInt(saved);if(perspective<FIRST_PERSON||perspective>THIRD_PERSON)perspective=THIRD_PERSON;String s=p.getProperty("disabled","");for(String e:s.split(";"))if(!e.isBlank())disabled.add(normalize(e));}catch(Exception ignored){perspective=THIRD_PERSON;}}
}


