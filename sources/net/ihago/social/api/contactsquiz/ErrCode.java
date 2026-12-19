package net.ihago.social.api.contactsquiz;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum ErrCode extends Enum<ErrCode> implements WireEnum {
    private static final /* synthetic */ ErrCode[] $VALUES = null;
    public static final ProtoAdapter<ErrCode> ADAPTER = null;
    public static final ErrCode UNRECOGNIZED = null;
    public static final ErrCode kErrCodeInternalServerError = null;
    public static final ErrCode kErrCodeSuccess = null;
    public static final ErrCode kErrUnsupportedCountry = null;
    private final int value;

    static {
        ErrCode r0 = new ErrCode("kErrCodeSuccess", 0, 0);
        kErrCodeSuccess = r0;
        ErrCode r1 = new ErrCode("kErrCodeInternalServerError", 1, 500);
        kErrCodeInternalServerError = r1;
        ErrCode r3 = new ErrCode("kErrUnsupportedCountry", 2, 601);
        kErrUnsupportedCountry = r3;
        ErrCode r5 = new ErrCode("UNRECOGNIZED", 3, -1);
        UNRECOGNIZED = r5;
        $VALUES = new ErrCode[]{r0, r1, r3, r5};
        ADAPTER = ProtoAdapter.newEnumAdapter(ErrCode.class);
    }

    private ErrCode(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static ErrCode fromValue(int r1) {
        if (r1 == 0) goto L14;
        if (r1 == 500) goto L12;
        if (r1 == 601) goto L10;
        return UNRECOGNIZED;
    L10:
        return kErrUnsupportedCountry;
    L12:
        return kErrCodeInternalServerError;
    L14:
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
