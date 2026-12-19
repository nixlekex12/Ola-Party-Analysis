package ikxd.cproxy;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes10.dex */
public final enum EMsgUnpackType extends Enum<EMsgUnpackType> implements WireEnum {
    private static final /* synthetic */ EMsgUnpackType[] $VALUES = null;
    public static final ProtoAdapter<EMsgUnpackType> ADAPTER = null;
    public static final EMsgUnpackType MSG_UNPACK_INNERV2 = null;
    public static final EMsgUnpackType MSG_UNPACK_NONE = null;
    public static final EMsgUnpackType UNRECOGNIZED = null;
    private final int value;

    static {
        EMsgUnpackType r0 = new EMsgUnpackType("MSG_UNPACK_NONE", 0, 0);
        MSG_UNPACK_NONE = r0;
        EMsgUnpackType r1 = new EMsgUnpackType("MSG_UNPACK_INNERV2", 1, 1);
        MSG_UNPACK_INNERV2 = r1;
        EMsgUnpackType r3 = new EMsgUnpackType("UNRECOGNIZED", 2, -1);
        UNRECOGNIZED = r3;
        $VALUES = new EMsgUnpackType[]{r0, r1, r3};
        ADAPTER = ProtoAdapter.newEnumAdapter(EMsgUnpackType.class);
    }

    private EMsgUnpackType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static EMsgUnpackType fromValue(int r1) {
        if (r1 == 0) goto L10;
        if (r1 == 1) goto L8;
        return UNRECOGNIZED;
    L8:
        return MSG_UNPACK_INNERV2;
    L10:
        return MSG_UNPACK_NONE;
    }

    public static EMsgUnpackType valueOf(String r1) {
        return (EMsgUnpackType) Enum.valueOf(EMsgUnpackType.class, r1);
    }

    public static EMsgUnpackType[] values() {
        return (EMsgUnpackType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
