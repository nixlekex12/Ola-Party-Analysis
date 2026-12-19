package net.ihago.rec.srv.home;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum ItemType extends Enum<ItemType> implements WireEnum {
    private static final /* synthetic */ ItemType[] $VALUES = null;
    public static final ProtoAdapter<ItemType> ADAPTER = null;
    public static final ItemType ItemTypeAdvertising = null;
    public static final ItemType ItemTypeBanner = null;
    public static final ItemType ItemTypeBannerGame = null;
    public static final ItemType ItemTypeChannelClientEnt = null;
    public static final ItemType ItemTypeClassification = null;
    public static final ItemType ItemTypeClientEnt = null;
    public static final ItemType ItemTypeCommon = null;
    public static final ItemType ItemTypeGame = null;
    public static final ItemType ItemTypeGameEnt = null;
    public static final ItemType ItemTypeMLBBOper = null;
    public static final ItemType ItemTypeMiniGameRank = null;
    public static final ItemType ItemTypeNone = null;
    public static final ItemType ItemTypeQuickJoin = null;
    public static final ItemType ItemTypeReservation = null;
    public static final ItemType ItemTypeRoom = null;
    public static final ItemType ItemTypeRoomGame = null;
    public static final ItemType ItemTypeTagBannerGame = null;
    public static final ItemType ItemTypeTags = null;
    public static final ItemType ItemTypeTalkTopicTag = null;
    public static final ItemType ItemTypeTopPullDown = null;
    public static final ItemType UNRECOGNIZED = null;
    private final int value;

    static {
        ItemType r0 = new ItemType("ItemTypeNone", 0, 0);
        ItemTypeNone = r0;
        ItemType r1 = new ItemType("ItemTypeGame", 1, 1);
        ItemTypeGame = r1;
        ItemType r3 = new ItemType("ItemTypeRoom", 2, 2);
        ItemTypeRoom = r3;
        ItemType r5 = new ItemType("ItemTypeQuickJoin", 3, 3);
        ItemTypeQuickJoin = r5;
        ItemType r7 = new ItemType("ItemTypeClassification", 4, 4);
        ItemTypeClassification = r7;
        ItemType r9 = new ItemType("ItemTypeClientEnt", 5, 5);
        ItemTypeClientEnt = r9;
        ItemType r11 = new ItemType("ItemTypeBanner", 6, 6);
        ItemTypeBanner = r11;
        ItemType r13 = new ItemType("ItemTypeReservation", 7, 7);
        ItemTypeReservation = r13;
        ItemType r15 = new ItemType("ItemTypeGameEnt", 8, 8);
        ItemTypeGameEnt = r15;
        ItemType r14 = new ItemType("ItemTypeCommon", 9, 20);
        ItemTypeCommon = r14;
        ItemType r12 = new ItemType("ItemTypeRoomGame", 10, 21);
        ItemTypeRoomGame = r12;
        ItemType r10 = new ItemType("ItemTypeTagBannerGame", 11, 22);
        ItemTypeTagBannerGame = r10;
        ItemType r4 = new ItemType("ItemTypeTalkTopicTag", 12, 23);
        ItemTypeTalkTopicTag = r4;
        ItemType r6 = new ItemType("ItemTypeBannerGame", 13, 24);
        ItemTypeBannerGame = r6;
        ItemType r8 = new ItemType("ItemTypeTags", 14, 26);
        ItemTypeTags = r8;
        ItemType r16 = new ItemType("ItemTypeChannelClientEnt", 15, 27);
        ItemTypeChannelClientEnt = r16;
        ItemType r17 = new ItemType("ItemTypeMiniGameRank", 16, 28);
        ItemTypeMiniGameRank = r17;
        ItemType r18 = new ItemType("ItemTypeTopPullDown", 17, 29);
        ItemTypeTopPullDown = r18;
        ItemType r19 = new ItemType("ItemTypeMLBBOper", 18, 30);
        ItemTypeMLBBOper = r19;
        ItemType r20 = new ItemType("ItemTypeAdvertising", 19, 31);
        ItemTypeAdvertising = r20;
        ItemType r21 = new ItemType("UNRECOGNIZED", 20, -1);
        UNRECOGNIZED = r21;
        $VALUES = new ItemType[]{r0, r1, r3, r5, r7, r9, r11, r13, r15, r14, r12, r10, r4, r6, r8, r16, r17, r18, r19, r20, r21};
        ADAPTER = ProtoAdapter.newEnumAdapter(ItemType.class);
    }

    private ItemType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static ItemType fromValue(int r0) {
        switch(r0) {
            case 0: goto L46;
            case 1: goto L44;
            case 2: goto L42;
            case 3: goto L40;
            case 4: goto L38;
            case 5: goto L36;
            case 6: goto L34;
            case 7: goto L32;
            case 8: goto L30;
            default: goto L3;
        };
    L3:
        switch(r0) {
            case 20: goto L28;
            case 21: goto L26;
            case 22: goto L24;
            case 23: goto L22;
            case 24: goto L20;
            default: goto L4;
        };
    L4:
        switch(r0) {
            case 26: goto L18;
            case 27: goto L16;
            case 28: goto L14;
            case 29: goto L12;
            case 30: goto L10;
            case 31: goto L8;
            default: goto L6;
        };
    L6:
        return UNRECOGNIZED;
    L8:
        return ItemTypeAdvertising;
    L10:
        return ItemTypeMLBBOper;
    L12:
        return ItemTypeTopPullDown;
    L14:
        return ItemTypeMiniGameRank;
    L16:
        return ItemTypeChannelClientEnt;
    L18:
        return ItemTypeTags;
    L20:
        return ItemTypeBannerGame;
    L22:
        return ItemTypeTalkTopicTag;
    L24:
        return ItemTypeTagBannerGame;
    L26:
        return ItemTypeRoomGame;
    L28:
        return ItemTypeCommon;
    L30:
        return ItemTypeGameEnt;
    L32:
        return ItemTypeReservation;
    L34:
        return ItemTypeBanner;
    L36:
        return ItemTypeClientEnt;
    L38:
        return ItemTypeClassification;
    L40:
        return ItemTypeQuickJoin;
    L42:
        return ItemTypeRoom;
    L44:
        return ItemTypeGame;
    L46:
        return ItemTypeNone;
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
