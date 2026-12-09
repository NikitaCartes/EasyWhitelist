package xyz.nikitacartes.easywhitelist.commands;

import com.mojang.brigadier.CommandDispatcher;
import net.minecraft.commands.CommandSourceStack;
import xyz.nikitacartes.easywhitelist.integrations.Permissions;

//? if >=26.4 {
import static net.minecraft.commands.arguments.StringArgument.getString;
import static net.minecraft.commands.arguments.StringArgument.word;
//?} else {
/*import static com.mojang.brigadier.arguments.StringArgumentType.getString;
import static com.mojang.brigadier.arguments.StringArgumentType.word;
*///?}
import static net.minecraft.commands.Commands.argument;
import static net.minecraft.commands.Commands.literal;
import static xyz.nikitacartes.easywhitelist.integrations.Permissions.OWNERS;
import static net.minecraft.server.commands.DeOpCommands.deopPlayers;
import static xyz.nikitacartes.easywhitelist.EasyWhitelist.getProfileFromNickname;

public class EasyDeOpCommand {

    public static void registerCommand(CommandDispatcher<CommandSourceStack> dispatcher) {
        dispatcher.register(literal("easydeop")
                .requires(Permissions.require("easywhitelist.commands.easydeop", OWNERS))
                .then(argument("targets", word())
                        .executes(ctx ->
                                deopPlayers(ctx.getSource(), getProfileFromNickname(getString(ctx, "targets"), ctx)))));
    }
}
