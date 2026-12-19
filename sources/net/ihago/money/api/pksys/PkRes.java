package net.ihago.money.api.pksys;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum PkRes extends Enum<PkRes> implements WireEnum {
    private static final /* synthetic */ PkRes[] $VALUES = null;
    public static final ProtoAdapter<PkRes> ADAPTER = null;
    public static final PkRes Lose = null;
    public static final PkRes PNone = null;
    public static final PkRes Tie = null;
    public static final PkRes UNRECOGNIZED = null;
    public static final PkRes Win = null;
    private final int value;

    static {
        PkRes r0 = new PkRes("PNone", 0, 0);
        PNone = r0;
        PkRes r1 = new PkRes("Win", 1, 1);
        Win = r1;
        PkRes r3 = new PkRes("Lose", 2, 2);
        Lose = r3;
        PkRes r5 = new PkRes("Tie", 3, 3);
        Tie = r5;
        PkRes r7 = new PkRes("UNRECOGNIZED", 4, -1);
        UNRECOGNIZED = r7;
        $VALUES = new PkRes[]{r0, r1, r3, r5, r7};
        ADAPTER = ProtoAdapter.newEnumAdapter(PkRes.class);
    }

    private PkRes(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static PkRes fromValue(int r1) {
        if (r1 == 0) goto L18;
        if (r1 == 1) goto L16;
        if (r1 == 2) goto L14;
        if (r1 == 3) goto L12;
        return UNRECOGNIZED;
    L12:
        return Tie;
    L14:
        return Lose;
    L16:
        return Win;
    L18:
        return PNone;
    }

    public static PkRes valueOf(String r1) {
        return (PkRes) Enum.valueOf(PkRes.class, r1);
    }

    public static PkRes[] values() {
        return (PkRes[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
