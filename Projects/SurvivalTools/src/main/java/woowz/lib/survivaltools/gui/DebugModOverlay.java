package woowz.lib.survivaltools.gui;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Player;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import woowz.lib.survivaltools.data.DataInfo;
import woowz.lib.survivaltools.data.GlobalData;
import woowz.lib.survivaltools.data.PlayerData;

import java.util.ArrayList;
import java.util.List;

enum Dir{
    Left,
    Center,
    Right
}

@OnlyIn(Dist.CLIENT)
public class DebugModOverlay {
    public static void renderText(Font font, List<String> massive, int algin){
        int i = 0;
        for(String message : massive){
                int screenwidth = gg.guiWidth();
                int textwidth = font.width(message);

                int xmin = 6;
                int xmax = screenwidth - xmin;
                int ymin = xmin;
                int x = Math.clamp((algin == -1 ? 0 : (algin == 0 ? ((int) Math.floor((float) screenwidth / 2 - (float) textwidth / 2)) : screenwidth - textwidth)), xmin, xmax) - (algin == 1 ? xmin : 0);
                int y = ymin + i * 9;

                gg.fill(x - 1, y - 1, x + textwidth, y + 8, -1873784752);
                gg.drawString(font, message, x, y, 14737632, false);
                i++;
        }
    }

    private static GuiGraphics gg;
    private static List<String> Left = new ArrayList<>();
    private static List<String> Middle = new ArrayList<>();
    private static List<String> Right = new ArrayList<>();

    private static void AddToDT(Dir dir, String message){
        switch (dir){
            case Left:
                Left.add(message);
                break;
            case Center:
                Middle.add(message);
                break;
            default:
                Right.add(message);
                break;
        }
    }
    private static String Translate(String str,boolean thatEnum){
        return Component.translatable((thatEnum?"enum.":"debugwindow.")+str.toLowerCase()).getString();
    }
    private static String Translate(String str){
        return Translate(str,false);
    }
    private static final String ravno = "=";
    private static final int ravno_size = 5;
    private static final String Dots = ":";
    private static final String LeftSkobka = "[";
    private static final String RightSkobka = "]";
    public static void DTCategory(Dir dir, String category_){
        String category = Translate(category_);
        int spacescount = (int)Math.round(gg.guiWidth()/(ravno_size+1)/6);
        String result = Dots+ravno.repeat(spacescount)+Dots;
        if(!category.isBlank()){
            int categorycount = category.length();
            float spacelong = spacescount-categorycount/2;
            if(spacelong<=0){
                result = Dots + LeftSkobka + category + RightSkobka + Dots;
            }else {
                int spaceleft;
                int spaceright;
                if (Math.round(spacelong) == spacelong) {
                    spaceleft = (int) spacelong;
                    spaceright = spaceleft;
                } else {
                    spaceleft = (int) Math.ceil(spacelong);
                    spaceright = spaceleft;
                }
                result = Dots + ravno.repeat(spaceleft) + LeftSkobka + category + RightSkobka + ravno.repeat(spaceright) + Dots;
            }
        }
        AddToDT(dir,result);
    }
    public static void DT(Dir dir, String message,Object value,boolean showmax){
        AddToDT(dir,Translate(message)+": "+value.toString()+"/"+DataInfo.Max);
    }
    public static void DT(Dir dir, String message,Object value){
        String val = value.toString();
        String clazz = value.getClass().getName();
        if(clazz.contains("woowz.lib.survivaltools.enums.")){
            Enum<?> en = (Enum<?>)value;
            val = Translate(value.getClass().getSimpleName()+"."+en.toString(),true);
        }
        if(clazz=="float"){
            /* ХЗ КАК СДЕЛАТЬ ЦВЕТНЫМ */
            float f = (float) value;
            if(f>=900){
                val = "§a"+val;
            }else if(f>=700){
                val = "§2"+val;
            }else if(f>=600){
                val = "§e"+val;
            }else if(f>=300){
                val = "§6"+val;
            }else if(f>=100){
                val = "§c"+val;
            }else if(f>0){
                val = "§4"+val;
            }else{
                val = "§0"+val;
            }
            val += "§r";
        }
        AddToDT(dir,Translate(message)+": "+val);
    }
    public static void DT(Dir dir, String message){
        AddToDT(dir,Translate(message));
    }

    public static int TotalIDs = 3;
    public static void render(GuiGraphics gg_, int id) {
        Minecraft minecraft = Minecraft.getInstance();
        Player player = minecraft.player;
        Font font = minecraft.font;
        gg = gg_;

        Left = new ArrayList<>();
        Middle = new ArrayList<>();
        Right = new ArrayList<>();

        DT(Dir.Right,"id",id);

        switch (id){
            case 0:
                DT(Dir.Right,"livestats");

                DTCategory(Dir.Left,"base");
                DT(Dir.Left,"nickname",player.getDisplayName().getString());

                DTCategory(Dir.Left,"nutrition");
                DT(Dir.Left,"food",PlayerData.clientinfo.Food,true);
                DT(Dir.Left,"water",PlayerData.clientinfo.Water,true);
                DT(Dir.Left,"vitamine_a",PlayerData.clientinfo.VitaminA,true);
                DT(Dir.Left,"vitamine_b",PlayerData.clientinfo.VitaminB,true);
                DT(Dir.Left,"vitamine_c",PlayerData.clientinfo.VitaminC,true);
                DT(Dir.Left,"vitamine_d",PlayerData.clientinfo.VitaminD,true);
                DT(Dir.Left,"vitamine_e",PlayerData.clientinfo.VitaminE,true);

                DTCategory(Dir.Left,"stats");
                DT(Dir.Left,"vomit",PlayerData.clientinfo.Vomit,true);
                DT(Dir.Left,"stamine",PlayerData.clientinfo.Energy,true);
                DT(Dir.Left,"stamine_main",PlayerData.clientinfo.DayEnergy,true);
                DT(Dir.Left,"poo", PlayerData.clientinfo.Poo, true);
                DT(Dir.Left,"pee",PlayerData.clientinfo.Pee,true);
                DT(Dir.Left,"muscles",PlayerData.clientinfo.Muscles,true);
                DT(Dir.Left,"fat",PlayerData.clientinfo.Fat,true);

                DTCategory(Dir.Left,"body");
                DT(Dir.Left,"height",PlayerData.clientinfo.Height*200+"cm");

                break;
            case 1:
                DT(Dir.Right,"livestatssup");

                DTCategory(Dir.Left,"diseases");
                DT(Dir.Left,"allergy",PlayerData.clientinfo.Allergy);

                break;
            case 2:
                DT(Dir.Right,"global");

                DTCategory(Dir.Left,"server");
                DT(Dir.Left,"buildmode", GlobalData.clientinfo.BuildMode);

                break;
            default:
                DT(Dir.Right,"idk");

                DT(Dir.Center,"notcreated");
                break;
        }

        minecraft.getProfiler().push("debug");
        gg.drawManaged(() -> {
            renderText(font,Left,-1);
            renderText(font,Middle,0);
            renderText(font,Right,1);
        });
        minecraft.getProfiler().pop();
    }
}
