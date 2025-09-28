package com.livebidding.shared.Constants;

/**
 * A utility class to hold all permission strings as constants.
 * This prevents typos and allows for easy autocompletion in the IDE.
 * The private constructor prevents this class from being instantiated.
 */
public final class PermissionConstants {

    private PermissionConstants() {}

    // Item Permissions
    public static final String ITEM_CREATE = "ITEM_CREATE";
    public static final String ITEM_READ = "ITEM_READ";
    public static final String ITEM_UPDATE = "ITEM_UPDATE";
    public static final String ITEM_DELETE = "ITEM_DELETE";

    // Auction Permissions
    public static final String AUCTION_CREATE = "AUCTION_CREATE";
    public static final String AUCTION_MANAGE = "AUCTION_MANAGE"; // Start, stop, cancel
    public static final String AUCTION_BID = "AUCTION_BID";
}