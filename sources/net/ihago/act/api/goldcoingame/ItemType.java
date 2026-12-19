package net.ihago.act.api.goldcoingame;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes10.dex */
public final enum ItemType extends Enum<ItemType> implements WireEnum {
    private static final /* synthetic */ ItemType[] $VALUES = null;
    public static final ProtoAdapter<ItemType> ADAPTER = null;
    public static final ItemType UNRECOGNIZED = null;
    public static final ItemType kAvatar = null;
    public static final ItemType kCurrency = null;
    public static final ItemType kGameGoods = null;
    public static final ItemType kGameJump = null;
    public static final ItemType kObject = null;
    public static final ItemType kPhoneCharge = null;
    public static final ItemType kVoucherAmusement = null;
    public static final ItemType kVoucherDeals = null;
    public static final ItemType kVoucherGames = null;
    public static final ItemType kVoucherMtix = null;
    public static final ItemType kVoucherPhysical = null;
    public static final ItemType kVoucherUtilities = null;
    private final int value;

    static {
        ItemType r0 = new ItemType("kPhoneCharge", 0, 0);
        kPhoneCharge = r0;
        ItemType r1 = new ItemType("kAvatar", 1, 1);
        kAvatar = r1;
        ItemType r3 = new ItemType("kObject", 2, 2);
        kObject = r3;
        ItemType r5 = new ItemType("kGameJump", 3, 4);
        kGameJump = r5;
        ItemType r7 = new ItemType("kCurrency", 4, 6);
        kCurrency = r7;
        ItemType r10 = new ItemType("kGameGoods", 5, 7);
        kGameGoods = r10;
        ItemType r12 = new ItemType("kVoucherDeals", 6, 8);
        kVoucherDeals = r12;
        ItemType r15 = new ItemType("kVoucherGames", 7, 9);
        kVoucherGames = r15;
        ItemType r11 = new ItemType("kVoucherAmusement", 8, 10);
        kVoucherAmusement = r11;
        ItemType r14 = new ItemType("kVoucherPhysical", 9, 11);
        kVoucherPhysical = r14;
        ItemType r13 = new ItemType("kVoucherUtilities", 10, 12);
        kVoucherUtilities = r13;
        ItemType r9 = new ItemType("kVoucherMtix", 11, 13);
        kVoucherMtix = r9;
        ItemType r8 = new ItemType("UNRECOGNIZED", 12, -1);
        UNRECOGNIZED = r8;
        $VALUES = new ItemType[]{r0, r1, r3, r5, r7, r10, r12, r15, r11, r14, r13, r9, r8};
        ADAPTER = ProtoAdapter.newEnumAdapter(ItemType.class);
    }

    private ItemType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static ItemType fromValue(int r0) {
        switch(r0) {
            case 0: goto L28;
            case 1: goto L26;
            case 2: goto L24;
            case 3: goto L4;
            case 4: goto L22;
            case 5: goto L4;
            case 6: goto L20;
            case 7: goto L18;
            case 8: goto L16;
            case 9: goto L14;
            case 10: goto L12;
            case 11: goto L10;
            case 12: goto L8;
            case 13: goto L6;
            default: goto L4;
        };
    L4:
        return UNRECOGNIZED;
    L6:
        return kVoucherMtix;
    L8:
        return kVoucherUtilities;
    L10:
        return kVoucherPhysical;
    L12:
        return kVoucherAmusement;
    L14:
        return kVoucherGames;
    L16:
        return kVoucherDeals;
    L18:
        return kGameGoods;
    L20:
        return kCurrency;
    L22:
        return kGameJump;
    L24:
        return kObject;
    L26:
        return kAvatar;
    L28:
        return kPhoneCharge;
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
