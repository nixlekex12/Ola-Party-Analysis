package com.google.android.gms.fido.u2f.api.messagebased;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public final enum ResponseType extends Enum<ResponseType> {

    @NonNull
    public static final ResponseType REGISTER = null;

    @NonNull
    public static final ResponseType SIGN = null;
    private static final /* synthetic */ ResponseType[] zza = null;
    private final String zzb;

    static {
        ResponseType r0 = new ResponseType("REGISTER", 0, "u2f_register_response");
        REGISTER = r0;
        ResponseType r1 = new ResponseType("SIGN", 1, "u2f_sign_response");
        SIGN = r1;
        zza = new ResponseType[]{r0, r1};
    }

    private ResponseType(String r1, int r2, String r3) {
        super(r1, r2);
        this.zzb = r3;
    }

    @NonNull
    public static ResponseType getResponseTypeForRequestType(@NonNull RequestType r2) throws RequestType.UnsupportedRequestTypeException {
        if (r2 == null) goto L14;
        int r0 = r2.ordinal();
        if (r0 == 0) goto L12;
        if (r0 != 1) goto L10;
        return SIGN;
    L10:
        throw new RequestType.UnsupportedRequestTypeException(r2.toString());
    L12:
        return REGISTER;
    L14:
        throw new RequestType.UnsupportedRequestTypeException(null);
    }

    @NonNull
    public static ResponseType valueOf(@NonNull String r1) {
        return (ResponseType) Enum.valueOf(ResponseType.class, r1);
    }

    @NonNull
    public static ResponseType[] values() {
        return (ResponseType[]) zza.clone();
    }

    @Override // java.lang.Enum
    @NonNull
    public String toString() {
        return this.zzb;
    }
}
