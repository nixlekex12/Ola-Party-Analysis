package net.ihago.ktv.api.search;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum ErrCode extends Enum<ErrCode> implements WireEnum {
    private static final /* synthetic */ ErrCode[] $VALUES = null;
    public static final ProtoAdapter<ErrCode> ADAPTER = null;
    public static final ErrCode UNRECOGNIZED = null;
    public static final ErrCode kErrCodeInternalServerError = null;
    public static final ErrCode kErrCodeSuccess = null;
    public static final ErrCode kErrNotFound = null;
    public static final ErrCode kErrNotModified = null;
    public static final ErrCode kErrSongStatusDiscontinued = null;
    private final int value;

    static {
        ErrCode r0 = new ErrCode("kErrCodeSuccess", 0, 0);
        kErrCodeSuccess = r0;
        ErrCode r1 = new ErrCode("kErrCodeInternalServerError", 1, 500);
        kErrCodeInternalServerError = r1;
        ErrCode r3 = new ErrCode("kErrNotModified", 2, 304);
        kErrNotModified = r3;
        ErrCode r5 = new ErrCode("kErrNotFound", 3, 404);
        kErrNotFound = r5;
        ErrCode r7 = new ErrCode("kErrSongStatusDiscontinued", 4, 1001);
        kErrSongStatusDiscontinued = r7;
        ErrCode r9 = new ErrCode("UNRECOGNIZED", 5, -1);
        UNRECOGNIZED = r9;
        $VALUES = new ErrCode[]{r0, r1, r3, r5, r7, r9};
        ADAPTER = ProtoAdapter.newEnumAdapter(ErrCode.class);
    }

    private ErrCode(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static ErrCode fromValue(int r1) {
        if (r1 == 0) goto L22;
        if (r1 == 304) goto L20;
        if (r1 == 404) goto L18;
        if (r1 == 500) goto L16;
        if (r1 == 1001) goto L14;
        return UNRECOGNIZED;
    L14:
        return kErrSongStatusDiscontinued;
    L16:
        return kErrCodeInternalServerError;
    L18:
        return kErrNotFound;
    L20:
        return kErrNotModified;
    L22:
        return kErrCodeSuccess;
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
