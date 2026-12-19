package com.yy.hiyo.proto;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes9.dex */
public final enum BannerSourceType extends Enum<BannerSourceType> implements WireEnum {
    private static final /* synthetic */ BannerSourceType[] $VALUES = null;
    public static final ProtoAdapter<BannerSourceType> ADAPTER = null;
    public static final BannerSourceType EBST_CHAT = null;
    public static final BannerSourceType EBST_KTV = null;
    public static final BannerSourceType EBST_NONE = null;
    public static final BannerSourceType EBST_ONMIC_TOGETER = null;
    public static final BannerSourceType EBST_PICKME = null;
    public static final BannerSourceType EBST_SEND_GIFT_TO_ME = null;
    public static final BannerSourceType UNRECOGNIZED = null;
    private final int value;

    static {
        BannerSourceType r0 = new BannerSourceType("EBST_NONE", 0, 0);
        EBST_NONE = r0;
        BannerSourceType r1 = new BannerSourceType("EBST_KTV", 1, 1);
        EBST_KTV = r1;
        BannerSourceType r3 = new BannerSourceType("EBST_PICKME", 2, 2);
        EBST_PICKME = r3;
        BannerSourceType r5 = new BannerSourceType("EBST_CHAT", 3, 3);
        EBST_CHAT = r5;
        BannerSourceType r7 = new BannerSourceType("EBST_ONMIC_TOGETER", 4, 4);
        EBST_ONMIC_TOGETER = r7;
        BannerSourceType r9 = new BannerSourceType("EBST_SEND_GIFT_TO_ME", 5, 5);
        EBST_SEND_GIFT_TO_ME = r9;
        BannerSourceType r11 = new BannerSourceType("UNRECOGNIZED", 6, -1);
        UNRECOGNIZED = r11;
        $VALUES = new BannerSourceType[]{r0, r1, r3, r5, r7, r9, r11};
        ADAPTER = ProtoAdapter.newEnumAdapter(BannerSourceType.class);
    }

    private BannerSourceType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static BannerSourceType fromValue(int r1) {
        if (r1 == 0) goto L26;
        if (r1 == 1) goto L24;
        if (r1 == 2) goto L22;
        if (r1 == 3) goto L20;
        if (r1 == 4) goto L18;
        if (r1 == 5) goto L16;
        return UNRECOGNIZED;
    L16:
        return EBST_SEND_GIFT_TO_ME;
    L18:
        return EBST_ONMIC_TOGETER;
    L20:
        return EBST_CHAT;
    L22:
        return EBST_PICKME;
    L24:
        return EBST_KTV;
    L26:
        return EBST_NONE;
    }

    public static BannerSourceType valueOf(String r1) {
        return (BannerSourceType) Enum.valueOf(BannerSourceType.class, r1);
    }

    public static BannerSourceType[] values() {
        return (BannerSourceType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
