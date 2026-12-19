package common;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes10.dex */
public final enum YMicroRet extends Enum<YMicroRet> implements WireEnum {
    private static final /* synthetic */ YMicroRet[] $VALUES = null;
    public static final ProtoAdapter<YMicroRet> ADAPTER = null;
    public static final YMicroRet UNRECOGNIZED = null;
    public static final YMicroRet YMicroRetBadRequest = null;
    public static final YMicroRet YMicroRetConflict = null;
    public static final YMicroRet YMicroRetForbidden = null;
    public static final YMicroRet YMicroRetInternalServerError = null;
    public static final YMicroRet YMicroRetMethodNotAllowed = null;
    public static final YMicroRet YMicroRetNotFound = null;
    public static final YMicroRet YMicroRetSuccess = null;
    public static final YMicroRet YMicroRetTimeout = null;
    public static final YMicroRet YMicroRetTooManyRequests = null;
    public static final YMicroRet YMicroRetUnauthorized = null;
    private final int value;

    static {
        YMicroRet r0 = new YMicroRet("YMicroRetSuccess", 0, 0);
        YMicroRetSuccess = r0;
        YMicroRet r1 = new YMicroRet("YMicroRetBadRequest", 1, 400);
        YMicroRetBadRequest = r1;
        YMicroRet r3 = new YMicroRet("YMicroRetUnauthorized", 2, 401);
        YMicroRetUnauthorized = r3;
        YMicroRet r5 = new YMicroRet("YMicroRetForbidden", 3, 403);
        YMicroRetForbidden = r5;
        YMicroRet r7 = new YMicroRet("YMicroRetNotFound", 4, 404);
        YMicroRetNotFound = r7;
        YMicroRet r9 = new YMicroRet("YMicroRetMethodNotAllowed", 5, 405);
        YMicroRetMethodNotAllowed = r9;
        YMicroRet r11 = new YMicroRet("YMicroRetTimeout", 6, 408);
        YMicroRetTimeout = r11;
        YMicroRet r13 = new YMicroRet("YMicroRetConflict", 7, 409);
        YMicroRetConflict = r13;
        YMicroRet r12 = new YMicroRet("YMicroRetTooManyRequests", 8, 429);
        YMicroRetTooManyRequests = r12;
        YMicroRet r10 = new YMicroRet("YMicroRetInternalServerError", 9, 500);
        YMicroRetInternalServerError = r10;
        YMicroRet r8 = new YMicroRet("UNRECOGNIZED", 10, -1);
        UNRECOGNIZED = r8;
        $VALUES = new YMicroRet[]{r0, r1, r3, r5, r7, r9, r11, r13, r12, r10, r8};
        ADAPTER = ProtoAdapter.newEnumAdapter(YMicroRet.class);
    }

    private YMicroRet(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static YMicroRet fromValue(int r1) {
        if (r1 == 0) goto L37;
        if (r1 == 429) goto L35;
        if (r1 == 500) goto L33;
        if (r1 == 400) goto L31;
        if (r1 == 401) goto L29;
        if (r1 == 408) goto L27;
        if (r1 == 409) goto L25;
        switch(r1) {
            case 403: goto L23;
            case 404: goto L21;
            case 405: goto L19;
            default: goto L17;
        };
    L17:
        return UNRECOGNIZED;
    L19:
        return YMicroRetMethodNotAllowed;
    L21:
        return YMicroRetNotFound;
    L23:
        return YMicroRetForbidden;
    L25:
        return YMicroRetConflict;
    L27:
        return YMicroRetTimeout;
    L29:
        return YMicroRetUnauthorized;
    L31:
        return YMicroRetBadRequest;
    L33:
        return YMicroRetInternalServerError;
    L35:
        return YMicroRetTooManyRequests;
    L37:
        return YMicroRetSuccess;
    }

    public static YMicroRet valueOf(String r1) {
        return (YMicroRet) Enum.valueOf(YMicroRet.class, r1);
    }

    public static YMicroRet[] values() {
        return (YMicroRet[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
