package com.bz.fxchat.chat.command;

import com.bz.fxchat.chat.teams.TeamData;
import com.bz.fxchat.chat.teams.TeamManager;
import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;

public class TeamChatCommand {
   public static void register(CommandDispatcher<CommandSourceStack> dispatcher) {
      dispatcher.register(
         (LiteralArgumentBuilder)Commands.literal("tc").then(Commands.argument("mensagem", StringArgumentType.greedyString()).executes(ctx -> {
            ServerPlayer player = ((CommandSourceStack)ctx.getSource()).getPlayerOrException();
            TeamData team = TeamManager.getPlayerTeam(player.getUUID());
            if (team == null) {
               ((CommandSourceStack)ctx.getSource()).sendFailure(Component.literal("§c[FXChat] Você não está em um time para usar o /tc."));
               return 0;
            }

            String msg = StringArgumentType.getString(ctx, "mensagem");
            Component formattedTc = Component.literal("§3[TC] §f" + player.getName().getString() + "§7: §b" + msg);
            Component spyTc = Component.literal("§8[SPY-TC] §7(" + team.tag + ") §f" + player.getName().getString() + "§7: §b" + msg);

            for (ServerPlayer onlinePlayer : player.getServer().getPlayerList().getPlayers()) {
               boolean isTeamMember = team.members.contains(onlinePlayer.getUUID());
               if (isTeamMember) {
                  onlinePlayer.sendSystemMessage(formattedTc);
               } else {
                  if (ChatCommand.isSpy(onlinePlayer)) {
                     onlinePlayer.sendSystemMessage(spyTc);
                  }
               }
            }

            return 1;
         }))
      );
   }
}
