package net.ihago.money.api.giftpanel;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum GiftPanelType extends Enum<GiftPanelType> implements WireEnum {
    private static final /* synthetic */ GiftPanelType[] $VALUES = null;
    public static final ProtoAdapter<GiftPanelType> ADAPTER = null;
    public static final GiftPanelType TypeBlindGiftDesc = null;
    public static final GiftPanelType TypeGiftAd3dDesc = null;
    public static final GiftPanelType TypeGiftBoxDesc = null;
    public static final GiftPanelType TypeGiftDescWithComponent = null;
    public static final GiftPanelType TypeGiftDescription = null;
    public static final GiftPanelType TypeGiftSvgDesc = null;
    public static final GiftPanelType TypeGiftSvgDescV2 = null;
    public static final GiftPanelType TypeNone = null;
    public static final GiftPanelType UNRECOGNIZED = null;
    private final int value;

    static {
        GiftPanelType r0 = new GiftPanelType("TypeNone", 0, 0);
        TypeNone = r0;
        GiftPanelType r1 = new GiftPanelType("TypeGiftDescription", 1, 1);
        TypeGiftDescription = r1;
        GiftPanelType r3 = new GiftPanelType("TypeGiftDescWithComponent", 2, 2);
        TypeGiftDescWithComponent = r3;
        GiftPanelType r5 = new GiftPanelType("TypeGiftBoxDesc", 3, 3);
        TypeGiftBoxDesc = r5;
        GiftPanelType r7 = new GiftPanelType("TypeGiftSvgDesc", 4, 4);
        TypeGiftSvgDesc = r7;
        GiftPanelType r9 = new GiftPanelType("TypeGiftAd3dDesc", 5, 5);
        TypeGiftAd3dDesc = r9;
        GiftPanelType r11 = new GiftPanelType("TypeBlindGiftDesc", 6, 6);
        TypeBlindGiftDesc = r11;
        GiftPanelType r13 = new GiftPanelType("TypeGiftSvgDescV2", 7, 7);
        TypeGiftSvgDescV2 = r13;
        GiftPanelType r15 = new GiftPanelType("UNRECOGNIZED", 8, -1);
        UNRECOGNIZED = r15;
        $VALUES = new GiftPanelType[]{r0, r1, r3, r5, r7, r9, r11, r13, r15};
        ADAPTER = ProtoAdapter.newEnumAdapter(GiftPanelType.class);
    }

    private GiftPanelType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static GiftPanelType fromValue(int r0) {
        switch(r0) {
            case 0: goto L20;
            case 1: goto L18;
            case 2: goto L16;
            case 3: goto L14;
            case 4: goto L12;
            case 5: goto L10;
            case 6: goto L8;
            case 7: goto L6;
            default: goto L4;
        };
    L4:
        return UNRECOGNIZED;
    L6:
        return TypeGiftSvgDescV2;
    L8:
        return TypeBlindGiftDesc;
    L10:
        return TypeGiftAd3dDesc;
    L12:
        return TypeGiftSvgDesc;
    L14:
        return TypeGiftBoxDesc;
    L16:
        return TypeGiftDescWithComponent;
    L18:
        return TypeGiftDescription;
    L20:
        return TypeNone;
    }

    public static GiftPanelType valueOf(String r1) {
        return (GiftPanelType) Enum.valueOf(GiftPanelType.class, r1);
    }

    public static GiftPanelType[] values() {
        return (GiftPanelType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
