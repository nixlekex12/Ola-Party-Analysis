package net.ihago.bbs.srv.entity;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes10.dex */
public final enum ESpiderSource extends Enum<ESpiderSource> implements WireEnum {
    private static final /* synthetic */ ESpiderSource[] $VALUES = null;
    public static final ProtoAdapter<ESpiderSource> ADAPTER = null;
    public static final ESpiderSource ESpiderSourceINS = null;
    public static final ESpiderSource ESpiderSourceKwai = null;
    public static final ESpiderSource ESpiderSourceLike = null;
    public static final ESpiderSource ESpiderSourceNone = null;
    public static final ESpiderSource ESpiderSourceSnack = null;
    public static final ESpiderSource ESpiderSourceTiktok = null;
    public static final ESpiderSource UNRECOGNIZED = null;
    private final int value;

    static {
        ESpiderSource r0 = new ESpiderSource("ESpiderSourceNone", 0, 0);
        ESpiderSourceNone = r0;
        ESpiderSource r1 = new ESpiderSource("ESpiderSourceINS", 1, 3);
        ESpiderSourceINS = r1;
        ESpiderSource r3 = new ESpiderSource("ESpiderSourceTiktok", 2, 4);
        ESpiderSourceTiktok = r3;
        ESpiderSource r6 = new ESpiderSource("ESpiderSourceLike", 3, 5);
        ESpiderSourceLike = r6;
        ESpiderSource r9 = new ESpiderSource("ESpiderSourceSnack", 4, 6);
        ESpiderSourceSnack = r9;
        ESpiderSource r11 = new ESpiderSource("ESpiderSourceKwai", 5, 7);
        ESpiderSourceKwai = r11;
        ESpiderSource r13 = new ESpiderSource("UNRECOGNIZED", 6, -1);
        UNRECOGNIZED = r13;
        $VALUES = new ESpiderSource[]{r0, r1, r3, r6, r9, r11, r13};
        ADAPTER = ProtoAdapter.newEnumAdapter(ESpiderSource.class);
    }

    private ESpiderSource(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static ESpiderSource fromValue(int r1) {
        if (r1 == 0) goto L26;
        if (r1 == 3) goto L24;
        if (r1 == 4) goto L22;
        if (r1 == 5) goto L20;
        if (r1 == 6) goto L18;
        if (r1 == 7) goto L16;
        return UNRECOGNIZED;
    L16:
        return ESpiderSourceKwai;
    L18:
        return ESpiderSourceSnack;
    L20:
        return ESpiderSourceLike;
    L22:
        return ESpiderSourceTiktok;
    L24:
        return ESpiderSourceINS;
    L26:
        return ESpiderSourceNone;
    }

    public static ESpiderSource valueOf(String r1) {
        return (ESpiderSource) Enum.valueOf(ESpiderSource.class, r1);
    }

    public static ESpiderSource[] values() {
        return (ESpiderSource[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
