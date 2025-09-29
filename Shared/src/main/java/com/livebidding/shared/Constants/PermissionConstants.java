package com.livebidding.shared.Constants;

/**
 * A utility class to hold all permission strings as constants.
 * This prevents typos and allows for easy autocompletion in the IDE.
 * The private constructor prevents this class from being instantiated.
 */
public final class PermissionConstants {

    private PermissionConstants() {}

    // --- Item Permissions ---
    public static final String ITEM_CREATE = "ITEM_CREATE";
    public static final String ITEM_READ_PUBLIC = "ITEM_READ_PUBLIC";
    public static final String ITEM_UPDATE_OWN = "ITEM_UPDATE_OWN";
    public static final String ITEM_DELETE_OWN = "ITEM_DELETE_OWN";
    public static final String ITEM_CLAIM = "ITEM_CLAIM";

    // --- Auction Permissions ---
    public static final String AUCTION_CREATE = "AUCTION_CREATE";
    public static final String AUCTION_READ_PUBLIC = "AUCTION_READ_PUBLIC";
    public static final String AUCTION_MANAGE_LIFECYCLE = "AUCTION_MANAGE_LIFECYCLE"; // Start, end, pause
    public static final String AUCTION_CANCEL_OWN = "AUCTION_CANCEL_OWN";

    // --- Bidding Permissions ---
    public static final String BID_PLACE = "BID_PLACE";

    // --- Resource-Specific Permissions (for Tier 3 checks) ---
    public static final String ITEM_MANAGE_AUCTION = "ITEM_MANAGE_AUCTION"; // For an item owner to cancel an auction of their item

    // --- Platform Administration Permissions ---
    public static final String PLATFORM_MANAGE_CONTENT = "PLATFORM_MANAGE_CONTENT"; // For mods/admins to delete any item/auction
    public static final String PLATFORM_MANAGE_USERS = "PLATFORM_MANAGE_USERS"; // For admins to manage roles, suspend users, etc.
}