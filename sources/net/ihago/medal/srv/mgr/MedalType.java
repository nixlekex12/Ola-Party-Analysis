package net.ihago.medal.srv.mgr;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum MedalType extends Enum<MedalType> implements WireEnum {
    private static final /* synthetic */ MedalType[] $VALUES = null;
    public static final ProtoAdapter<MedalType> ADAPTER = null;
    public static final MedalType MEDAL_TYPE_DEFAULT = null;
    public static final MedalType MEDAL_TYPE_ONE = null;
    public static final MedalType MEDAL_TYPE_THREE = null;
    public static final MedalType MEDAL_TYPE_TWO = null;
    public static final MedalType UNRECOGNIZED = null;
    private final int value;

    static {
        MedalType r0 = new MedalType("MEDAL_TYPE_DEFAULT", 0, 0);
        MEDAL_TYPE_DEFAULT = r0;
        MedalType r1 = new MedalType("MEDAL_TYPE_ONE", 1, 1);
        MEDAL_TYPE_ONE = r1;
        MedalType r3 = new MedalType("MEDAL_TYPE_TWO", 2, 2);
        MEDAL_TYPE_TWO = r3;
        MedalType r5 = new MedalType("MEDAL_TYPE_THREE", 3, 3);
        MEDAL_TYPE_THREE = r5;
        MedalType r7 = new MedalType("UNRECOGNIZED", 4, -1);
        UNRECOGNIZED = r7;
        $VALUES = new MedalType[]{r0, r1, r3, r5, r7};
        ADAPTER = ProtoAdapter.newEnumAdapter(MedalType.class);
    }

    private MedalType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static MedalType fromValue(int r1) {
        if (r1 == 0) goto L18;
        if (r1 == 1) goto L16;
        if (r1 == 2) goto L14;
        if (r1 == 3) goto L12;
        return UNRECOGNIZED;
    L12:
        return MEDAL_TYPE_THREE;
    L14:
        return MEDAL_TYPE_TWO;
    L16:
        return MEDAL_TYPE_ONE;
    L18:
        return MEDAL_TYPE_DEFAULT;
    }

    public static MedalType valueOf(String r1) {
        return (MedalType) Enum.valueOf(MedalType.class, r1);
    }

    public static MedalType[] values() {
        return (MedalType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
