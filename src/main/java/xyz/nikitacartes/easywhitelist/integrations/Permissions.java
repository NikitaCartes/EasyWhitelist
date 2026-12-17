package xyz.nikitacartes.easywhitelist.integrations;

import net.minecraft.commands.CommandSourceStack;
//? if fabric && >=26.4 {
import net.fabricmc.fabric.api.permission.v1.PermissionPredicates;
import net.minecraft.resources.Identifier;
import java.util.Locale;
//?} elif >=26.4 {
/*import net.minecraft.commands.Commands;
import net.minecraft.server.permissions.PermissionCheck;
*///?} elif fabric {
/*import static me.lucko.fabric.api.permissions.v0.Permissions.check;
import static xyz.nikitacartes.easywhitelist.EasyWhitelist.permissionsLoaded;
*///?}
//? if >=1.21.11 {
import net.minecraft.server.permissions.PermissionLevel;
//?}
//? if >=1.21.11 && (neoforge || <26.4) {
/*import net.minecraft.server.permissions.Permission;
*///?}
import org.jetbrains.annotations.NotNull;

import java.util.function.Predicate;

/**
 * Permission checks for EasyWhitelist commands.
 *   Fabric 26.4+: {@code fabric-permission-api-v1}.
 *   Fabric before 26.4: {@code fabric-permissions-api-v0} (lucko), when it is installed.
 *   NeoForge and Forge: vanilla op levels only.
 */
public class Permissions {

    // Permission levels as ints: the PermissionLevel enum only exists from 1.21.11.
    public static final int ADMINS = 3;
    public static final int OWNERS = 4;

    public static @NotNull Predicate<CommandSourceStack> require(@NotNull String permission, int defaultRequiredLevel) {
        //? if fabric && >=26.4 {
        return PermissionPredicates.require(id(permission), PermissionLevel.byId(defaultRequiredLevel));
        //?} elif >=26.4 {
        /*return Commands.hasPermission(new PermissionCheck.Require(new Permission.HasCommandLevel(PermissionLevel.byId(defaultRequiredLevel))));
        *///?} elif fabric {
        /*return source -> permissionsLoaded ? check(source, permission, defaultRequiredLevel) : isOp(source, defaultRequiredLevel);
        *///?} else {
        /*return source -> isOp(source, defaultRequiredLevel);
        *///?}
    }

    //? if fabric && >=26.4 {
    // LuckPerms reads "easywhitelist:commands/easyban" as "easywhitelist.commands.easyban",
    // so the node names stay the same as before 26.4. Identifier paths must be lowercase.
    private static Identifier id(String permission) {
        int dot = permission.indexOf('.');
        return Identifier.fromNamespaceAndPath(permission.substring(0, dot), permission.substring(dot + 1).replace('.', '/').toLowerCase(Locale.ENGLISH));
    }
    //?}

    //? if <1.21.11 {
    /*private static boolean isOp(CommandSourceStack source, int level) {
        return source.hasPermission(level);
    }
    *///?} elif <26.4 {
    /*private static boolean isOp(CommandSourceStack source, int level) {
        return source.permissions().hasPermission(new Permission.HasCommandLevel(PermissionLevel.byId(level)));
    }
    *///?}
}
