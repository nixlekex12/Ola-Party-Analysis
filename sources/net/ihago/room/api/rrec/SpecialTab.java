package net.ihago.room.api.rrec;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum SpecialTab extends Enum<SpecialTab> implements WireEnum {
    private static final /* synthetic */ SpecialTab[] $VALUES = null;
    public static final ProtoAdapter<SpecialTab> ADAPTER = null;
    public static final SpecialTab SPECIAL_TAB_ANCHOR_BY_GOLD = null;
    public static final SpecialTab SPECIAL_TAB_COUNTRY_ID = null;
    public static final SpecialTab SPECIAL_TAB_COUNTRY_IN = null;
    public static final SpecialTab SPECIAL_TAB_COUNTRY_TH = null;
    public static final SpecialTab SPECIAL_TAB_COUNTRY_VI = null;
    public static final SpecialTab SPECIAL_TAB_NEW_ANCHOR = null;
    public static final SpecialTab SPECIAL_TAB_NONE = null;
    public static final SpecialTab SPECIAL_TAB_REGION_RU = null;
    public static final SpecialTab SPECIAL_TAB_REGION_US = null;
    public static final SpecialTab UNRECOGNIZED = null;
    private final int value;

    static {
        SpecialTab r0 = new SpecialTab("SPECIAL_TAB_NONE", 0, 0);
        SPECIAL_TAB_NONE = r0;
        SpecialTab r1 = new SpecialTab("SPECIAL_TAB_COUNTRY_IN", 1, 1);
        SPECIAL_TAB_COUNTRY_IN = r1;
        SpecialTab r3 = new SpecialTab("SPECIAL_TAB_COUNTRY_VI", 2, 2);
        SPECIAL_TAB_COUNTRY_VI = r3;
        SpecialTab r5 = new SpecialTab("SPECIAL_TAB_COUNTRY_ID", 3, 3);
        SPECIAL_TAB_COUNTRY_ID = r5;
        SpecialTab r7 = new SpecialTab("SPECIAL_TAB_COUNTRY_TH", 4, 4);
        SPECIAL_TAB_COUNTRY_TH = r7;
        SpecialTab r9 = new SpecialTab("SPECIAL_TAB_REGION_US", 5, 5);
        SPECIAL_TAB_REGION_US = r9;
        SpecialTab r11 = new SpecialTab("SPECIAL_TAB_NEW_ANCHOR", 6, 6);
        SPECIAL_TAB_NEW_ANCHOR = r11;
        SpecialTab r13 = new SpecialTab("SPECIAL_TAB_REGION_RU", 7, 7);
        SPECIAL_TAB_REGION_RU = r13;
        SpecialTab r15 = new SpecialTab("SPECIAL_TAB_ANCHOR_BY_GOLD", 8, 8);
        SPECIAL_TAB_ANCHOR_BY_GOLD = r15;
        SpecialTab r14 = new SpecialTab("UNRECOGNIZED", 9, -1);
        UNRECOGNIZED = r14;
        $VALUES = new SpecialTab[]{r0, r1, r3, r5, r7, r9, r11, r13, r15, r14};
        ADAPTER = ProtoAdapter.newEnumAdapter(SpecialTab.class);
    }

    private SpecialTab(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static SpecialTab fromValue(int r0) {
        switch(r0) {
            case 0: goto L22;
            case 1: goto L20;
            case 2: goto L18;
            case 3: goto L16;
            case 4: goto L14;
            case 5: goto L12;
            case 6: goto L10;
            case 7: goto L8;
            case 8: goto L6;
            default: goto L4;
        };
    L4:
        return UNRECOGNIZED;
    L6:
        return SPECIAL_TAB_ANCHOR_BY_GOLD;
    L8:
        return SPECIAL_TAB_REGION_RU;
    L10:
        return SPECIAL_TAB_NEW_ANCHOR;
    L12:
        return SPECIAL_TAB_REGION_US;
    L14:
        return SPECIAL_TAB_COUNTRY_TH;
    L16:
        return SPECIAL_TAB_COUNTRY_ID;
    L18:
        return SPECIAL_TAB_COUNTRY_VI;
    L20:
        return SPECIAL_TAB_COUNTRY_IN;
    L22:
        return SPECIAL_TAB_NONE;
    }

    public static SpecialTab valueOf(String r1) {
        return (SpecialTab) Enum.valueOf(SpecialTab.class, r1);
    }

    public static SpecialTab[] values() {
        return (SpecialTab[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
