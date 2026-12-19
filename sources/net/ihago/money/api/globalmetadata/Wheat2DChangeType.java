package net.ihago.money.api.globalmetadata;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum Wheat2DChangeType extends Enum<Wheat2DChangeType> implements WireEnum {
    private static final /* synthetic */ Wheat2DChangeType[] $VALUES = null;
    public static final ProtoAdapter<Wheat2DChangeType> ADAPTER = null;
    public static final Wheat2DChangeType UNRECOGNIZED = null;
    public static final Wheat2DChangeType Wheat2DChangeTypeNone = null;
    public static final Wheat2DChangeType Wheat2DChangeTypeRow = null;
    public static final Wheat2DChangeType Wheat2DChangeTypeWord = null;
    private final int value;

    static {
        Wheat2DChangeType r0 = new Wheat2DChangeType("Wheat2DChangeTypeNone", 0, 0);
        Wheat2DChangeTypeNone = r0;
        Wheat2DChangeType r1 = new Wheat2DChangeType("Wheat2DChangeTypeRow", 1, 1);
        Wheat2DChangeTypeRow = r1;
        Wheat2DChangeType r3 = new Wheat2DChangeType("Wheat2DChangeTypeWord", 2, 2);
        Wheat2DChangeTypeWord = r3;
        Wheat2DChangeType r5 = new Wheat2DChangeType("UNRECOGNIZED", 3, -1);
        UNRECOGNIZED = r5;
        $VALUES = new Wheat2DChangeType[]{r0, r1, r3, r5};
        ADAPTER = ProtoAdapter.newEnumAdapter(Wheat2DChangeType.class);
    }

    private Wheat2DChangeType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static Wheat2DChangeType fromValue(int r1) {
        if (r1 == 0) goto L14;
        if (r1 == 1) goto L12;
        if (r1 == 2) goto L10;
        return UNRECOGNIZED;
    L10:
        return Wheat2DChangeTypeWord;
    L12:
        return Wheat2DChangeTypeRow;
    L14:
        return Wheat2DChangeTypeNone;
    }

    public static Wheat2DChangeType valueOf(String r1) {
        return (Wheat2DChangeType) Enum.valueOf(Wheat2DChangeType.class, r1);
    }

    public static Wheat2DChangeType[] values() {
        return (Wheat2DChangeType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
