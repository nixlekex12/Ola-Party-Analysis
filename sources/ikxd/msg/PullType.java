package ikxd.msg;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes10.dex */
public final enum PullType extends Enum<PullType> implements WireEnum {
    private static final /* synthetic */ PullType[] $VALUES = null;
    public static final ProtoAdapter<PullType> ADAPTER = null;
    public static final PullType AutoBack = null;
    public static final PullType Default = null;
    public static final PullType UNRECOGNIZED = null;
    private final int value;

    static {
        PullType r0 = new PullType("Default", 0, 0);
        Default = r0;
        PullType r1 = new PullType("AutoBack", 1, 1);
        AutoBack = r1;
        PullType r3 = new PullType("UNRECOGNIZED", 2, -1);
        UNRECOGNIZED = r3;
        $VALUES = new PullType[]{r0, r1, r3};
        ADAPTER = ProtoAdapter.newEnumAdapter(PullType.class);
    }

    private PullType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static PullType fromValue(int r1) {
        if (r1 == 0) goto L10;
        if (r1 == 1) goto L8;
        return UNRECOGNIZED;
    L8:
        return AutoBack;
    L10:
        return Default;
    }

    public static PullType valueOf(String r1) {
        return (PullType) Enum.valueOf(PullType.class, r1);
    }

    public static PullType[] values() {
        return (PullType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
