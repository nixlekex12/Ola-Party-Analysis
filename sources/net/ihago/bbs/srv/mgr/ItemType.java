package net.ihago.bbs.srv.mgr;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes10.dex */
public final enum ItemType extends Enum<ItemType> implements WireEnum {
    private static final /* synthetic */ ItemType[] $VALUES = null;
    public static final ProtoAdapter<ItemType> ADAPTER = null;
    public static final ItemType ITEM_TYPE_ACTIVITY_BANNER = null;
    public static final ItemType ITEM_TYPE_BANNER = null;
    public static final ItemType ITEM_TYPE_CHANNEL_ACT = null;
    public static final ItemType ITEM_TYPE_CHANNEL_TAB = null;
    public static final ItemType ITEM_TYPE_CITY = null;
    public static final ItemType ITEM_TYPE_DISCOVERPEOPLE = null;
    public static final ItemType ITEM_TYPE_FOLLOWED_FOLLOW = null;
    public static final ItemType ITEM_TYPE_FOLLOW_CREATE_CHANNEL = null;
    public static final ItemType ITEM_TYPE_FOLLOW_JOIN_CHANNEL = null;
    public static final ItemType ITEM_TYPE_GAME_VIDEO = null;
    public static final ItemType ITEM_TYPE_GROUP = null;
    public static final ItemType ITEM_TYPE_HAGO_TV = null;
    public static final ItemType ITEM_TYPE_HOT_TAG = null;
    public static final ItemType ITEM_TYPE_NEW_USER = null;
    public static final ItemType ITEM_TYPE_NONE = null;
    public static final ItemType ITEM_TYPE_POST = null;
    public static final ItemType ITEM_TYPE_RECC_USER = null;
    public static final ItemType ITEM_TYPE_REC_LIVE = null;
    public static final ItemType ITEM_TYPE_SAME_CITY = null;
    public static final ItemType ITEM_TYPE_TAG_TAB = null;
    public static final ItemType ITEM_TYPE_WEMEET = null;
    public static final ItemType UNRECOGNIZED = null;
    private final int value;

    static {
        ItemType r0 = new ItemType("ITEM_TYPE_NONE", 0, 0);
        ITEM_TYPE_NONE = r0;
        ItemType r1 = new ItemType("ITEM_TYPE_POST", 1, 1);
        ITEM_TYPE_POST = r1;
        ItemType r3 = new ItemType("ITEM_TYPE_CHANNEL_TAB", 2, 2);
        ITEM_TYPE_CHANNEL_TAB = r3;
        ItemType r5 = new ItemType("ITEM_TYPE_TAG_TAB", 3, 3);
        ITEM_TYPE_TAG_TAB = r5;
        ItemType r7 = new ItemType("ITEM_TYPE_BANNER", 4, 4);
        ITEM_TYPE_BANNER = r7;
        ItemType r9 = new ItemType("ITEM_TYPE_HOT_TAG", 5, 5);
        ITEM_TYPE_HOT_TAG = r9;
        ItemType r11 = new ItemType("ITEM_TYPE_SAME_CITY", 6, 6);
        ITEM_TYPE_SAME_CITY = r11;
        ItemType r13 = new ItemType("ITEM_TYPE_WEMEET", 7, 7);
        ITEM_TYPE_WEMEET = r13;
        ItemType r15 = new ItemType("ITEM_TYPE_DISCOVERPEOPLE", 8, 8);
        ITEM_TYPE_DISCOVERPEOPLE = r15;
        ItemType r14 = new ItemType("ITEM_TYPE_GAME_VIDEO", 9, 9);
        ITEM_TYPE_GAME_VIDEO = r14;
        ItemType r12 = new ItemType("ITEM_TYPE_CITY", 10, 10);
        ITEM_TYPE_CITY = r12;
        ItemType r10 = new ItemType("ITEM_TYPE_RECC_USER", 11, 11);
        ITEM_TYPE_RECC_USER = r10;
        ItemType r8 = new ItemType("ITEM_TYPE_NEW_USER", 12, 12);
        ITEM_TYPE_NEW_USER = r8;
        ItemType r6 = new ItemType("ITEM_TYPE_ACTIVITY_BANNER", 13, 13);
        ITEM_TYPE_ACTIVITY_BANNER = r6;
        ItemType r4 = new ItemType("ITEM_TYPE_GROUP", 14, 14);
        ITEM_TYPE_GROUP = r4;
        ItemType r2 = new ItemType("ITEM_TYPE_HAGO_TV", 15, 20);
        ITEM_TYPE_HAGO_TV = r2;
        ItemType r16 = new ItemType("ITEM_TYPE_REC_LIVE", 16, 21);
        ITEM_TYPE_REC_LIVE = r16;
        ItemType r17 = new ItemType("ITEM_TYPE_CHANNEL_ACT", 17, 22);
        ITEM_TYPE_CHANNEL_ACT = r17;
        ItemType r18 = new ItemType("ITEM_TYPE_FOLLOWED_FOLLOW", 18, 23);
        ITEM_TYPE_FOLLOWED_FOLLOW = r18;
        ItemType r19 = new ItemType("ITEM_TYPE_FOLLOW_CREATE_CHANNEL", 19, 24);
        ITEM_TYPE_FOLLOW_CREATE_CHANNEL = r19;
        ItemType r20 = new ItemType("ITEM_TYPE_FOLLOW_JOIN_CHANNEL", 20, 25);
        ITEM_TYPE_FOLLOW_JOIN_CHANNEL = r20;
        ItemType r21 = new ItemType("UNRECOGNIZED", 21, -1);
        UNRECOGNIZED = r21;
        $VALUES = new ItemType[]{r0, r1, r3, r5, r7, r9, r11, r13, r15, r14, r12, r10, r8, r6, r4, r2, r16, r17, r18, r19, r20, r21};
        ADAPTER = ProtoAdapter.newEnumAdapter(ItemType.class);
    }

    private ItemType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static ItemType fromValue(int r0) {
        switch(r0) {
            case 0: goto L47;
            case 1: goto L45;
            case 2: goto L43;
            case 3: goto L41;
            case 4: goto L39;
            case 5: goto L37;
            case 6: goto L35;
            case 7: goto L33;
            case 8: goto L31;
            case 9: goto L29;
            case 10: goto L27;
            case 11: goto L25;
            case 12: goto L23;
            case 13: goto L21;
            case 14: goto L19;
            default: goto L3;
        };
    L3:
        switch(r0) {
            case 20: goto L17;
            case 21: goto L15;
            case 22: goto L13;
            case 23: goto L11;
            case 24: goto L9;
            case 25: goto L7;
            default: goto L5;
        };
    L5:
        return UNRECOGNIZED;
    L7:
        return ITEM_TYPE_FOLLOW_JOIN_CHANNEL;
    L9:
        return ITEM_TYPE_FOLLOW_CREATE_CHANNEL;
    L11:
        return ITEM_TYPE_FOLLOWED_FOLLOW;
    L13:
        return ITEM_TYPE_CHANNEL_ACT;
    L15:
        return ITEM_TYPE_REC_LIVE;
    L17:
        return ITEM_TYPE_HAGO_TV;
    L19:
        return ITEM_TYPE_GROUP;
    L21:
        return ITEM_TYPE_ACTIVITY_BANNER;
    L23:
        return ITEM_TYPE_NEW_USER;
    L25:
        return ITEM_TYPE_RECC_USER;
    L27:
        return ITEM_TYPE_CITY;
    L29:
        return ITEM_TYPE_GAME_VIDEO;
    L31:
        return ITEM_TYPE_DISCOVERPEOPLE;
    L33:
        return ITEM_TYPE_WEMEET;
    L35:
        return ITEM_TYPE_SAME_CITY;
    L37:
        return ITEM_TYPE_HOT_TAG;
    L39:
        return ITEM_TYPE_BANNER;
    L41:
        return ITEM_TYPE_TAG_TAB;
    L43:
        return ITEM_TYPE_CHANNEL_TAB;
    L45:
        return ITEM_TYPE_POST;
    L47:
        return ITEM_TYPE_NONE;
    }

    public static ItemType valueOf(String r1) {
        return (ItemType) Enum.valueOf(ItemType.class, r1);
    }

    public static ItemType[] values() {
        return (ItemType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
