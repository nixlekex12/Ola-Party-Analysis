package net.ihago.money.api.anchorlevel;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum EShowAnchorRankType extends Enum<EShowAnchorRankType> implements WireEnum {
    private static final /* synthetic */ EShowAnchorRankType[] $VALUES = null;
    public static final ProtoAdapter<EShowAnchorRankType> ADAPTER = null;
    public static final EShowAnchorRankType CHARMRANK_CHARMDAILY = null;
    public static final EShowAnchorRankType CHARMRANK_CHARMMONTHLY = null;
    public static final EShowAnchorRankType CHARMRANK_CHARMWEEKLY = null;
    public static final EShowAnchorRankType CHARMRANK_CONTRIBDAILY = null;
    public static final EShowAnchorRankType CHARMRANK_CONTRIBDAILYTOTAL = null;
    public static final EShowAnchorRankType CHARMRANK_CONTRIBMONTHLY = null;
    public static final EShowAnchorRankType CHARMRANK_CONTRIBMONTHLYTOTAL = null;
    public static final EShowAnchorRankType CHARMRANK_CONTRIBTOTAL = null;
    public static final EShowAnchorRankType CHARMRANK_CONTRIBWEEKLY = null;
    public static final EShowAnchorRankType CHARMRANK_CONTRIBWEEKLYTOTAL = null;
    public static final EShowAnchorRankType CHARMRANK_NOTHING = null;
    public static final EShowAnchorRankType UNRECOGNIZED = null;
    private final int value;

    static {
        EShowAnchorRankType r0 = new EShowAnchorRankType("CHARMRANK_NOTHING", 0, 0);
        CHARMRANK_NOTHING = r0;
        EShowAnchorRankType r1 = new EShowAnchorRankType("CHARMRANK_CONTRIBDAILY", 1, 1);
        CHARMRANK_CONTRIBDAILY = r1;
        EShowAnchorRankType r3 = new EShowAnchorRankType("CHARMRANK_CONTRIBTOTAL", 2, 2);
        CHARMRANK_CONTRIBTOTAL = r3;
        EShowAnchorRankType r5 = new EShowAnchorRankType("CHARMRANK_CHARMDAILY", 3, 3);
        CHARMRANK_CHARMDAILY = r5;
        EShowAnchorRankType r7 = new EShowAnchorRankType("CHARMRANK_CHARMWEEKLY", 4, 4);
        CHARMRANK_CHARMWEEKLY = r7;
        EShowAnchorRankType r9 = new EShowAnchorRankType("CHARMRANK_CONTRIBWEEKLY", 5, 5);
        CHARMRANK_CONTRIBWEEKLY = r9;
        EShowAnchorRankType r11 = new EShowAnchorRankType("CHARMRANK_CHARMMONTHLY", 6, 6);
        CHARMRANK_CHARMMONTHLY = r11;
        EShowAnchorRankType r13 = new EShowAnchorRankType("CHARMRANK_CONTRIBMONTHLY", 7, 7);
        CHARMRANK_CONTRIBMONTHLY = r13;
        EShowAnchorRankType r15 = new EShowAnchorRankType("CHARMRANK_CONTRIBDAILYTOTAL", 8, 8);
        CHARMRANK_CONTRIBDAILYTOTAL = r15;
        EShowAnchorRankType r14 = new EShowAnchorRankType("CHARMRANK_CONTRIBWEEKLYTOTAL", 9, 9);
        CHARMRANK_CONTRIBWEEKLYTOTAL = r14;
        EShowAnchorRankType r12 = new EShowAnchorRankType("CHARMRANK_CONTRIBMONTHLYTOTAL", 10, 10);
        CHARMRANK_CONTRIBMONTHLYTOTAL = r12;
        EShowAnchorRankType r10 = new EShowAnchorRankType("UNRECOGNIZED", 11, -1);
        UNRECOGNIZED = r10;
        $VALUES = new EShowAnchorRankType[]{r0, r1, r3, r5, r7, r9, r11, r13, r15, r14, r12, r10};
        ADAPTER = ProtoAdapter.newEnumAdapter(EShowAnchorRankType.class);
    }

    private EShowAnchorRankType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static EShowAnchorRankType fromValue(int r0) {
        switch(r0) {
            case 0: goto L26;
            case 1: goto L24;
            case 2: goto L22;
            case 3: goto L20;
            case 4: goto L18;
            case 5: goto L16;
            case 6: goto L14;
            case 7: goto L12;
            case 8: goto L10;
            case 9: goto L8;
            case 10: goto L6;
            default: goto L4;
        };
    L4:
        return UNRECOGNIZED;
    L6:
        return CHARMRANK_CONTRIBMONTHLYTOTAL;
    L8:
        return CHARMRANK_CONTRIBWEEKLYTOTAL;
    L10:
        return CHARMRANK_CONTRIBDAILYTOTAL;
    L12:
        return CHARMRANK_CONTRIBMONTHLY;
    L14:
        return CHARMRANK_CHARMMONTHLY;
    L16:
        return CHARMRANK_CONTRIBWEEKLY;
    L18:
        return CHARMRANK_CHARMWEEKLY;
    L20:
        return CHARMRANK_CHARMDAILY;
    L22:
        return CHARMRANK_CONTRIBTOTAL;
    L24:
        return CHARMRANK_CONTRIBDAILY;
    L26:
        return CHARMRANK_NOTHING;
    }

    public static EShowAnchorRankType valueOf(String r1) {
        return (EShowAnchorRankType) Enum.valueOf(EShowAnchorRankType.class, r1);
    }

    public static EShowAnchorRankType[] values() {
        return (EShowAnchorRankType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
