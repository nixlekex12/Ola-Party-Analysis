package ikxd.cproxy;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes10.dex */
public final enum EMsgType extends Enum<EMsgType> implements WireEnum {
    private static final /* synthetic */ EMsgType[] $VALUES = null;
    public static final ProtoAdapter<EMsgType> ADAPTER = null;
    public static final EMsgType MSG_DOWNSTREAM_RELIABLE = null;
    public static final EMsgType MSG_NONE = null;
    public static final EMsgType UNRECOGNIZED = null;
    private final int value;

    static {
        EMsgType r0 = new EMsgType("MSG_NONE", 0, 0);
        MSG_NONE = r0;
        EMsgType r1 = new EMsgType("MSG_DOWNSTREAM_RELIABLE", 1, 1);
        MSG_DOWNSTREAM_RELIABLE = r1;
        EMsgType r3 = new EMsgType("UNRECOGNIZED", 2, -1);
        UNRECOGNIZED = r3;
        $VALUES = new EMsgType[]{r0, r1, r3};
        ADAPTER = ProtoAdapter.newEnumAdapter(EMsgType.class);
    }

    private EMsgType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static EMsgType fromValue(int r1) {
        if (r1 == 0) goto L10;
        if (r1 == 1) goto L8;
        return UNRECOGNIZED;
    L8:
        return MSG_DOWNSTREAM_RELIABLE;
    L10:
        return MSG_NONE;
    }

    public static EMsgType valueOf(String r1) {
        return (EMsgType) Enum.valueOf(EMsgType.class, r1);
    }

    public static EMsgType[] values() {
        return (EMsgType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
