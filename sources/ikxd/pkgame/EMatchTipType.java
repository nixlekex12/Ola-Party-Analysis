package ikxd.pkgame;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes10.dex */
public final enum EMatchTipType extends Enum<EMatchTipType> implements WireEnum {
    private static final /* synthetic */ EMatchTipType[] $VALUES = null;
    public static final ProtoAdapter<EMatchTipType> ADAPTER = null;
    public static final EMatchTipType EMatchTipTypeNone = null;
    public static final EMatchTipType EMatchTipTypeNormal = null;
    public static final EMatchTipType EMatchTipTypeWithGame = null;
    public static final EMatchTipType UNRECOGNIZED = null;
    private final int value;

    static {
        EMatchTipType r0 = new EMatchTipType("EMatchTipTypeNone", 0, 0);
        EMatchTipTypeNone = r0;
        EMatchTipType r1 = new EMatchTipType("EMatchTipTypeNormal", 1, 1);
        EMatchTipTypeNormal = r1;
        EMatchTipType r3 = new EMatchTipType("EMatchTipTypeWithGame", 2, 2);
        EMatchTipTypeWithGame = r3;
        EMatchTipType r5 = new EMatchTipType("UNRECOGNIZED", 3, -1);
        UNRECOGNIZED = r5;
        $VALUES = new EMatchTipType[]{r0, r1, r3, r5};
        ADAPTER = ProtoAdapter.newEnumAdapter(EMatchTipType.class);
    }

    private EMatchTipType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static EMatchTipType fromValue(int r1) {
        if (r1 == 0) goto L14;
        if (r1 == 1) goto L12;
        if (r1 == 2) goto L10;
        return UNRECOGNIZED;
    L10:
        return EMatchTipTypeWithGame;
    L12:
        return EMatchTipTypeNormal;
    L14:
        return EMatchTipTypeNone;
    }

    public static EMatchTipType valueOf(String r1) {
        return (EMatchTipType) Enum.valueOf(EMatchTipType.class, r1);
    }

    public static EMatchTipType[] values() {
        return (EMatchTipType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
