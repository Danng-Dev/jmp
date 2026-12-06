package top.archiem.jmp.util;


import net.kyori.adventure.title.Title;
import net.kyori.adventure.title.Title.Times;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.Nullable;
import top.archiem.jmp.JMP;

public class TitleHandler {
    private Player player;
    private final TextFormat tfInstance = new TextFormat(JMP.getPlugin(JMP.class).papienabled);

    public TitleHandler(Player player){
        this.player = player;
    }

    public Title titleBuilder(String title, String subtitle, @Nullable Times times){
        return Title.title(tfInstance.format(title, player), tfInstance.format(subtitle, player), times);
    }

}
