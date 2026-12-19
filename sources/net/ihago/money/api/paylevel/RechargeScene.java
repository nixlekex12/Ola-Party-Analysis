package net.ihago.money.api.paylevel;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum RechargeScene extends Enum<RechargeScene> implements WireEnum {
    private static final /* synthetic */ RechargeScene[] $VALUES = null;
    public static final ProtoAdapter<RechargeScene> ADAPTER = null;
    public static final RechargeScene RechargeSceneFirstPage = null;
    public static final RechargeScene RechargeSceneGiftPanel = null;
    public static final RechargeScene RechargeSceneNone = null;
    public static final RechargeScene RechargeScenePage = null;
    public static final RechargeScene RechargeScenePopWindow = null;
    public static final RechargeScene RechargeSceneSideBar = null;
    public static final RechargeScene RechargeSceneStarted = null;
    public static final RechargeScene UNRECOGNIZED = null;
    private final int value;

    static {
        RechargeScene r0 = new RechargeScene("RechargeSceneNone", 0, 0);
        RechargeSceneNone = r0;
        RechargeScene r1 = new RechargeScene("RechargeSceneSideBar", 1, 1);
        RechargeSceneSideBar = r1;
        RechargeScene r3 = new RechargeScene("RechargeSceneFirstPage", 2, 2);
        RechargeSceneFirstPage = r3;
        RechargeScene r5 = new RechargeScene("RechargeSceneStarted", 3, 3);
        RechargeSceneStarted = r5;
        RechargeScene r7 = new RechargeScene("RechargeSceneGiftPanel", 4, 4);
        RechargeSceneGiftPanel = r7;
        RechargeScene r9 = new RechargeScene("RechargeScenePage", 5, 5);
        RechargeScenePage = r9;
        RechargeScene r11 = new RechargeScene("RechargeScenePopWindow", 6, 6);
        RechargeScenePopWindow = r11;
        RechargeScene r13 = new RechargeScene("UNRECOGNIZED", 7, -1);
        UNRECOGNIZED = r13;
        $VALUES = new RechargeScene[]{r0, r1, r3, r5, r7, r9, r11, r13};
        ADAPTER = ProtoAdapter.newEnumAdapter(RechargeScene.class);
    }

    private RechargeScene(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static RechargeScene fromValue(int r0) {
        switch(r0) {
            case 0: goto L18;
            case 1: goto L16;
            case 2: goto L14;
            case 3: goto L12;
            case 4: goto L10;
            case 5: goto L8;
            case 6: goto L6;
            default: goto L4;
        };
    L4:
        return UNRECOGNIZED;
    L6:
        return RechargeScenePopWindow;
    L8:
        return RechargeScenePage;
    L10:
        return RechargeSceneGiftPanel;
    L12:
        return RechargeSceneStarted;
    L14:
        return RechargeSceneFirstPage;
    L16:
        return RechargeSceneSideBar;
    L18:
        return RechargeSceneNone;
    }

    public static RechargeScene valueOf(String r1) {
        return (RechargeScene) Enum.valueOf(RechargeScene.class, r1);
    }

    public static RechargeScene[] values() {
        return (RechargeScene[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
