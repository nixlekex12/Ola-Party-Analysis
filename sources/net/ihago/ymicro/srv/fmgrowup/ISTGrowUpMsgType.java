package net.ihago.ymicro.srv.fmgrowup;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum ISTGrowUpMsgType extends Enum<ISTGrowUpMsgType> implements WireEnum {
    private static final /* synthetic */ ISTGrowUpMsgType[] $VALUES = null;
    public static final ProtoAdapter<ISTGrowUpMsgType> ADAPTER = null;
    public static final ISTGrowUpMsgType MSG_LEVELUP = null;
    public static final ISTGrowUpMsgType MSG_NONE = null;
    public static final ISTGrowUpMsgType UNRECOGNIZED = null;
    private final int value;

    static {
        ISTGrowUpMsgType r0 = new ISTGrowUpMsgType("MSG_NONE", 0, 0);
        MSG_NONE = r0;
        ISTGrowUpMsgType r1 = new ISTGrowUpMsgType("MSG_LEVELUP", 1, 1);
        MSG_LEVELUP = r1;
        ISTGrowUpMsgType r3 = new ISTGrowUpMsgType("UNRECOGNIZED", 2, -1);
        UNRECOGNIZED = r3;
        $VALUES = new ISTGrowUpMsgType[]{r0, r1, r3};
        ADAPTER = ProtoAdapter.newEnumAdapter(ISTGrowUpMsgType.class);
    }

    private ISTGrowUpMsgType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static ISTGrowUpMsgType fromValue(int r1) {
        if (r1 == 0) goto L10;
        if (r1 == 1) goto L8;
        return UNRECOGNIZED;
    L8:
        return MSG_LEVELUP;
    L10:
        return MSG_NONE;
    }

    public static ISTGrowUpMsgType valueOf(String r1) {
        return (ISTGrowUpMsgType) Enum.valueOf(ISTGrowUpMsgType.class, r1);
    }

    public static ISTGrowUpMsgType[] values() {
        return (ISTGrowUpMsgType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
