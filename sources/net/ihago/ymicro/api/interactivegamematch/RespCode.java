package net.ihago.ymicro.api.interactivegamematch;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum RespCode extends Enum<RespCode> implements WireEnum {
    private static final /* synthetic */ RespCode[] $VALUES = null;
    public static final ProtoAdapter<RespCode> ADAPTER = null;
    public static final RespCode ERC_EXISTS_INVITING_EVENT = null;
    public static final RespCode ERC_NONE = null;
    public static final RespCode ERC_UNKNOWN_ERR = null;
    public static final RespCode UNRECOGNIZED = null;
    private final int value;

    static {
        RespCode r0 = new RespCode("ERC_NONE", 0, 0);
        ERC_NONE = r0;
        RespCode r1 = new RespCode("ERC_EXISTS_INVITING_EVENT", 1, 20000);
        ERC_EXISTS_INVITING_EVENT = r1;
        RespCode r3 = new RespCode("ERC_UNKNOWN_ERR", 2, 20999);
        ERC_UNKNOWN_ERR = r3;
        RespCode r5 = new RespCode("UNRECOGNIZED", 3, -1);
        UNRECOGNIZED = r5;
        $VALUES = new RespCode[]{r0, r1, r3, r5};
        ADAPTER = ProtoAdapter.newEnumAdapter(RespCode.class);
    }

    private RespCode(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static RespCode fromValue(int r1) {
        if (r1 == 0) goto L14;
        if (r1 == 20000) goto L12;
        if (r1 == 20999) goto L10;
        return UNRECOGNIZED;
    L10:
        return ERC_UNKNOWN_ERR;
    L12:
        return ERC_EXISTS_INVITING_EVENT;
    L14:
        return ERC_NONE;
    }

    public static RespCode valueOf(String r1) {
        return (RespCode) Enum.valueOf(RespCode.class, r1);
    }

    public static RespCode[] values() {
        return (RespCode[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
