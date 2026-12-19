package net.ihago.money.api.report;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum EView extends Enum<EView> implements WireEnum {
    private static final /* synthetic */ EView[] $VALUES = null;
    public static final ProtoAdapter<EView> ADAPTER = null;
    public static final EView TYPE_DIAMOND_RECHARGE = null;
    public static final EView TYPE_GIFT_PANEL = null;
    public static final EView TYPE_H5_ACT = null;
    public static final EView TYPE_NONE = null;
    public static final EView TYPE_SPINACH_GAME = null;
    public static final EView UNRECOGNIZED = null;
    private final int value;

    static {
        EView r0 = new EView("TYPE_NONE", 0, 0);
        TYPE_NONE = r0;
        EView r1 = new EView("TYPE_GIFT_PANEL", 1, 1);
        TYPE_GIFT_PANEL = r1;
        EView r3 = new EView("TYPE_SPINACH_GAME", 2, 2);
        TYPE_SPINACH_GAME = r3;
        EView r5 = new EView("TYPE_H5_ACT", 3, 3);
        TYPE_H5_ACT = r5;
        EView r7 = new EView("TYPE_DIAMOND_RECHARGE", 4, 4);
        TYPE_DIAMOND_RECHARGE = r7;
        EView r9 = new EView("UNRECOGNIZED", 5, -1);
        UNRECOGNIZED = r9;
        $VALUES = new EView[]{r0, r1, r3, r5, r7, r9};
        ADAPTER = ProtoAdapter.newEnumAdapter(EView.class);
    }

    private EView(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static EView fromValue(int r1) {
        if (r1 == 0) goto L22;
        if (r1 == 1) goto L20;
        if (r1 == 2) goto L18;
        if (r1 == 3) goto L16;
        if (r1 == 4) goto L14;
        return UNRECOGNIZED;
    L14:
        return TYPE_DIAMOND_RECHARGE;
    L16:
        return TYPE_H5_ACT;
    L18:
        return TYPE_SPINACH_GAME;
    L20:
        return TYPE_GIFT_PANEL;
    L22:
        return TYPE_NONE;
    }

    public static EView valueOf(String r1) {
        return (EView) Enum.valueOf(EView.class, r1);
    }

    public static EView[] values() {
        return (EView[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
