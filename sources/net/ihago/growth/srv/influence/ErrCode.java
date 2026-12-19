package net.ihago.growth.srv.influence;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum ErrCode extends Enum<ErrCode> implements WireEnum {
    private static final /* synthetic */ ErrCode[] $VALUES = null;
    public static final ProtoAdapter<ErrCode> ADAPTER = null;
    public static final ErrCode ERR_CODE_NONE = null;
    public static final ErrCode ERR_CODE_TRAVERSE_END = null;
    public static final ErrCode UNRECOGNIZED = null;
    private final int value;

    static {
        ErrCode r0 = new ErrCode("ERR_CODE_NONE", 0, 0);
        ERR_CODE_NONE = r0;
        ErrCode r1 = new ErrCode("ERR_CODE_TRAVERSE_END", 1, 10001);
        ERR_CODE_TRAVERSE_END = r1;
        ErrCode r3 = new ErrCode("UNRECOGNIZED", 2, -1);
        UNRECOGNIZED = r3;
        $VALUES = new ErrCode[]{r0, r1, r3};
        ADAPTER = ProtoAdapter.newEnumAdapter(ErrCode.class);
    }

    private ErrCode(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static ErrCode fromValue(int r1) {
        if (r1 == 0) goto L10;
        if (r1 == 10001) goto L8;
        return UNRECOGNIZED;
    L8:
        return ERR_CODE_TRAVERSE_END;
    L10:
        return ERR_CODE_NONE;
    }

    public static ErrCode valueOf(String r1) {
        return (ErrCode) Enum.valueOf(ErrCode.class, r1);
    }

    public static ErrCode[] values() {
        return (ErrCode[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
