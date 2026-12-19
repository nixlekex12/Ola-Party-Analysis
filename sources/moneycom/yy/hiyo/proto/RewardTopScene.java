package moneycom.yy.hiyo.proto;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes10.dex */
public final enum RewardTopScene extends Enum<RewardTopScene> implements WireEnum {
    private static final /* synthetic */ RewardTopScene[] $VALUES = null;
    public static final ProtoAdapter<RewardTopScene> ADAPTER = null;
    public static final RewardTopScene ActivityPrize = null;
    public static final RewardTopScene CDebug = null;
    public static final RewardTopScene Charge = null;
    public static final RewardTopScene GROWING_ACTIVITY = null;
    public static final RewardTopScene Lottery = null;
    public static final RewardTopScene PolicyPrize = null;
    public static final RewardTopScene REVENUE_ACTIVITY = null;
    public static final RewardTopScene REVENUE_BUILDING = null;
    public static final RewardTopScene REVENUE_FUNCTION = null;
    public static final RewardTopScene Revenue = null;
    public static final RewardTopScene TOPSCENE_NONE = null;
    public static final RewardTopScene UNRECOGNIZED = null;
    private final int value;

    static {
        RewardTopScene r0 = new RewardTopScene("TOPSCENE_NONE", 0, 0);
        TOPSCENE_NONE = r0;
        RewardTopScene r1 = new RewardTopScene("Charge", 1, 1);
        Charge = r1;
        RewardTopScene r3 = new RewardTopScene("Revenue", 2, 2);
        Revenue = r3;
        RewardTopScene r5 = new RewardTopScene("Lottery", 3, 3);
        Lottery = r5;
        RewardTopScene r7 = new RewardTopScene("ActivityPrize", 4, 4);
        ActivityPrize = r7;
        RewardTopScene r9 = new RewardTopScene("PolicyPrize", 5, 5);
        PolicyPrize = r9;
        RewardTopScene r11 = new RewardTopScene("CDebug", 6, 6);
        CDebug = r11;
        RewardTopScene r13 = new RewardTopScene("REVENUE_ACTIVITY", 7, 11);
        REVENUE_ACTIVITY = r13;
        RewardTopScene r15 = new RewardTopScene("GROWING_ACTIVITY", 8, 12);
        GROWING_ACTIVITY = r15;
        RewardTopScene r14 = new RewardTopScene("REVENUE_BUILDING", 9, 13);
        REVENUE_BUILDING = r14;
        RewardTopScene r4 = new RewardTopScene("REVENUE_FUNCTION", 10, 14);
        REVENUE_FUNCTION = r4;
        RewardTopScene r2 = new RewardTopScene("UNRECOGNIZED", 11, -1);
        UNRECOGNIZED = r2;
        $VALUES = new RewardTopScene[]{r0, r1, r3, r5, r7, r9, r11, r13, r15, r14, r4, r2};
        ADAPTER = ProtoAdapter.newEnumAdapter(RewardTopScene.class);
    }

    private RewardTopScene(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static RewardTopScene fromValue(int r0) {
        switch(r0) {
            case 0: goto L26;
            case 1: goto L24;
            case 2: goto L22;
            case 3: goto L20;
            case 4: goto L18;
            case 5: goto L16;
            case 6: goto L14;
            case 7: goto L4;
            case 8: goto L4;
            case 9: goto L4;
            case 10: goto L4;
            case 11: goto L12;
            case 12: goto L10;
            case 13: goto L8;
            case 14: goto L6;
            default: goto L4;
        };
    L4:
        return UNRECOGNIZED;
    L6:
        return REVENUE_FUNCTION;
    L8:
        return REVENUE_BUILDING;
    L10:
        return GROWING_ACTIVITY;
    L12:
        return REVENUE_ACTIVITY;
    L14:
        return CDebug;
    L16:
        return PolicyPrize;
    L18:
        return ActivityPrize;
    L20:
        return Lottery;
    L22:
        return Revenue;
    L24:
        return Charge;
    L26:
        return TOPSCENE_NONE;
    }

    public static RewardTopScene valueOf(String r1) {
        return (RewardTopScene) Enum.valueOf(RewardTopScene.class, r1);
    }

    public static RewardTopScene[] values() {
        return (RewardTopScene[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
