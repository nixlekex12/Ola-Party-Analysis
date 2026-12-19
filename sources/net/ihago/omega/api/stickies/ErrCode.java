package net.ihago.omega.api.stickies;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum ErrCode extends Enum<ErrCode> implements WireEnum {
    private static final /* synthetic */ ErrCode[] $VALUES = null;
    public static final ProtoAdapter<ErrCode> ADAPTER = null;
    public static final ErrCode INVALID_SEQ_ID = null;
    public static final ErrCode MAX_STICKY_NUM = null;
    public static final ErrCode OK = null;
    public static final ErrCode TABOO_TEXT = null;
    public static final ErrCode UNRECOGNIZED = null;
    private final int value;

    static {
        ErrCode r0 = new ErrCode("OK", 0, 0);
        OK = r0;
        ErrCode r1 = new ErrCode("INVALID_SEQ_ID", 1, 1);
        INVALID_SEQ_ID = r1;
        ErrCode r3 = new ErrCode("MAX_STICKY_NUM", 2, 2);
        MAX_STICKY_NUM = r3;
        ErrCode r5 = new ErrCode("TABOO_TEXT", 3, 3);
        TABOO_TEXT = r5;
        ErrCode r7 = new ErrCode("UNRECOGNIZED", 4, -1);
        UNRECOGNIZED = r7;
        $VALUES = new ErrCode[]{r0, r1, r3, r5, r7};
        ADAPTER = ProtoAdapter.newEnumAdapter(ErrCode.class);
    }

    private ErrCode(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static ErrCode fromValue(int r1) {
        if (r1 == 0) goto L18;
        if (r1 == 1) goto L16;
        if (r1 == 2) goto L14;
        if (r1 == 3) goto L12;
        return UNRECOGNIZED;
    L12:
        return TABOO_TEXT;
    L14:
        return MAX_STICKY_NUM;
    L16:
        return INVALID_SEQ_ID;
    L18:
        return OK;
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
