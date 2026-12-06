package net.okocraft.suffix.core.api.command;

import net.okocraft.suffix.core.api.command.sender.CommandSender;

import java.util.List;

public interface TabCompleter {

    List<String> onTabComplete(CommandSender sender, String[] args);
}
