package ikxd.msg;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes10.dex */
public final enum MsgType extends Enum<MsgType> implements WireEnum {
    private static final /* synthetic */ MsgType[] $VALUES = null;
    public static final ProtoAdapter<MsgType> ADAPTER = null;
    public static final MsgType UNRECOGNIZED = null;
    public static final MsgType kMsgTypeSystem = null;
    public static final MsgType kMsgTypeUnknown = null;
    public static final MsgType kMsgTypeUser = null;
    private final int value;

    static {
        MsgType r0 = new MsgType("kMsgTypeUnknown", 0, 0);
        kMsgTypeUnknown = r0;
        MsgType r1 = new MsgType("kMsgTypeSystem", 1, 1);
        kMsgTypeSystem = r1;
        MsgType r3 = new MsgType("kMsgTypeUser", 2, 2);
        kMsgTypeUser = r3;
        MsgType r5 = new MsgType("UNRECOGNIZED", 3, -1);
        UNRECOGNIZED = r5;
        $VALUES = new MsgType[]{r0, r1, r3, r5};
        ADAPTER = ProtoAdapter.newEnumAdapter(MsgType.class);
    }

    private MsgType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static MsgType fromValue(int r1) {
        if (r1 == 0) goto L14;
        if (r1 == 1) goto L12;
        if (r1 == 2) goto L10;
        return UNRECOGNIZED;
    L10:
        return kMsgTypeUser;
    L12:
        return kMsgTypeSystem;
    L14:
        return kMsgTypeUnknown;
    }

    public static MsgType valueOf(String r1) {
        return (MsgType) Enum.valueOf(MsgType.class, r1);
    }

    public static MsgType[] values() {
        return (MsgType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
