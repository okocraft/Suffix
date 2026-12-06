package net.okocraft.suffix.core.api;

import net.okocraft.suffix.core.api.command.Command;
import net.okocraft.suffix.core.api.command.sender.Player;

import java.util.Collection;

public interface ServerInterface {

    void registerCommand(Command command);

    void unregisterCommand(Command command);

    Player getPlayer(String name);

    Collection<Player> getPlayers();
}
