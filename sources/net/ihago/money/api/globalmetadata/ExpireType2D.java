package net.ihago.money.api.globalmetadata;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum ExpireType2D extends Enum<ExpireType2D> implements WireEnum {
    private static final /* synthetic */ ExpireType2D[] $VALUES = null;
    public static final ProtoAdapter<ExpireType2D> ADAPTER = null;
    public static final ExpireType2D ExpireType2DAcc = null;
    public static final ExpireType2D ExpireType2DDaily = null;
    public static final ExpireType2D ExpireType2DGeneral = null;
    public static final ExpireType2D ExpireType2DNone = null;
    public static final ExpireType2D UNRECOGNIZED = null;
    private final int value;

    static {
        ExpireType2D r0 = new ExpireType2D("ExpireType2DNone", 0, 0);
        ExpireType2DNone = r0;
        ExpireType2D r1 = new ExpireType2D("ExpireType2DGeneral", 1, 1);
        ExpireType2DGeneral = r1;
        ExpireType2D r3 = new ExpireType2D("ExpireType2DDaily", 2, 2);
        ExpireType2DDaily = r3;
        ExpireType2D r5 = new ExpireType2D("ExpireType2DAcc", 3, 3);
        ExpireType2DAcc = r5;
        ExpireType2D r7 = new ExpireType2D("UNRECOGNIZED", 4, -1);
        UNRECOGNIZED = r7;
        $VALUES = new ExpireType2D[]{r0, r1, r3, r5, r7};
        ADAPTER = ProtoAdapter.newEnumAdapter(ExpireType2D.class);
    }

    private ExpireType2D(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static ExpireType2D fromValue(int r1) {
        if (r1 == 0) goto L18;
        if (r1 == 1) goto L16;
        if (r1 == 2) goto L14;
        if (r1 == 3) goto L12;
        return UNRECOGNIZED;
    L12:
        return ExpireType2DAcc;
    L14:
        return ExpireType2DDaily;
    L16:
        return ExpireType2DGeneral;
    L18:
        return ExpireType2DNone;
    }

    public static ExpireType2D valueOf(String r1) {
        return (ExpireType2D) Enum.valueOf(ExpireType2D.class, r1);
    }

    public static ExpireType2D[] values() {
        return (ExpireType2D[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
