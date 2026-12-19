package net.ihago.achievement.srv.mgr;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes10.dex */
public final enum VersusType extends Enum<VersusType> implements WireEnum {
    private static final /* synthetic */ VersusType[] $VALUES = null;
    public static final ProtoAdapter<VersusType> ADAPTER = null;
    public static final VersusType COMMON_LIKE = null;
    public static final VersusType HIGHLY_DUR = null;
    public static final VersusType HIGHLY_WIN = null;
    public static final VersusType UNRECOGNIZED = null;
    public static final VersusType VT_NONE = null;
    private final int value;

    static {
        VersusType r0 = new VersusType("VT_NONE", 0, 0);
        VT_NONE = r0;
        VersusType r1 = new VersusType("COMMON_LIKE", 1, 1);
        COMMON_LIKE = r1;
        VersusType r3 = new VersusType("HIGHLY_WIN", 2, 2);
        HIGHLY_WIN = r3;
        VersusType r5 = new VersusType("HIGHLY_DUR", 3, 3);
        HIGHLY_DUR = r5;
        VersusType r7 = new VersusType("UNRECOGNIZED", 4, -1);
        UNRECOGNIZED = r7;
        $VALUES = new VersusType[]{r0, r1, r3, r5, r7};
        ADAPTER = ProtoAdapter.newEnumAdapter(VersusType.class);
    }

    private VersusType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static VersusType fromValue(int r1) {
        if (r1 == 0) goto L18;
        if (r1 == 1) goto L16;
        if (r1 == 2) goto L14;
        if (r1 == 3) goto L12;
        return UNRECOGNIZED;
    L12:
        return HIGHLY_DUR;
    L14:
        return HIGHLY_WIN;
    L16:
        return COMMON_LIKE;
    L18:
        return VT_NONE;
    }

    public static VersusType valueOf(String r1) {
        return (VersusType) Enum.valueOf(VersusType.class, r1);
    }

    public static VersusType[] values() {
        return (VersusType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
