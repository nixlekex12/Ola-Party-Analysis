package com.google.android.gms.fido.u2f.api.messagebased;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public final enum RequestType extends Enum<RequestType> {

    @NonNull
    public static final RequestType REGISTER = null;

    @NonNull
    public static final RequestType SIGN = null;
    private static final /* synthetic */ RequestType[] zza = null;
    private final String zzb;

    public static class UnsupportedRequestTypeException extends Exception {
        public UnsupportedRequestTypeException(@NonNull String r2) {
            super("Unsupported request type ".concat(String.valueOf(r2)));
        }
    }

    static {
        RequestType r0 = new RequestType("REGISTER", 0, "u2f_register_request");
        REGISTER = r0;
        RequestType r1 = new RequestType("SIGN", 1, "u2f_sign_request");
        SIGN = r1;
        zza = new RequestType[]{r0, r1};
    }

    private RequestType(String r1, int r2, String r3) {
        super(r1, r2);
        this.zzb = r3;
    }

    @NonNull
    public static RequestType fromString(@NonNull String r5) throws UnsupportedRequestTypeException {
        RequestType[] r0 = values();
        int r1 = r0.length;
        int r2 = 0;
    L3:
        if (r2 >= r1) goto L9;
        RequestType r3 = r0[r2];
        if (r5.equals(r3.zzb) == true) goto L6;
        r2 = r2 + 1;
        goto L3
    L6:
        return r3;
    L9:
        throw new UnsupportedRequestTypeException(r5);
    }

    @NonNull
    public static RequestType valueOf(@NonNull String r1) {
        return (RequestType) Enum.valueOf(RequestType.class, r1);
    }

    @NonNull
    public static RequestType[] values() {
        return (RequestType[]) zza.clone();
    }

    @Override // java.lang.Enum
    @NonNull
    public String toString() {
        return this.zzb;
    }
}
