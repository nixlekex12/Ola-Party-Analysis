package com.google.android.gms.fido.fido2.api.common;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes2.dex */
public final enum PublicKeyCredentialType extends Enum<PublicKeyCredentialType> implements Parcelable {

    @NonNull
    public static final Parcelable.Creator<PublicKeyCredentialType> CREATOR = null;

    @NonNull
    public static final PublicKeyCredentialType PUBLIC_KEY = null;
    private static final /* synthetic */ PublicKeyCredentialType[] zza = null;

    @NonNull
    private final String zzb;

    public static class UnsupportedPublicKeyCredTypeException extends Exception {
        public UnsupportedPublicKeyCredTypeException(@NonNull String r1) {
            super(r1);
        }
    }

    static {
        PublicKeyCredentialType r0 = new PublicKeyCredentialType("PUBLIC_KEY", 0, "public-key");
        PUBLIC_KEY = r0;
        zza = new PublicKeyCredentialType[]{r0};
        CREATOR = new zzaq();
    }

    private PublicKeyCredentialType(String r1, int r2, String r3) {
        super("PUBLIC_KEY", 0);
        this.zzb = "public-key";
    }

    @NonNull
    public static PublicKeyCredentialType fromString(@NonNull String r6) throws UnsupportedPublicKeyCredTypeException {
        PublicKeyCredentialType[] r0 = values();
        int r1 = r0.length;
        int r3 = 0;
    L3:
        if (r3 >= r1) goto L9;
        PublicKeyCredentialType r4 = r0[r3];
        if (r6.equals(r4.zzb) == true) goto L6;
        r3 = r3 + 1;
        goto L3
    L6:
        return r4;
    L9:
        throw new UnsupportedPublicKeyCredTypeException(String.format("PublicKeyCredentialType %s not supported", new Object[]{r6}));
    }

    @NonNull
    public static PublicKeyCredentialType valueOf(@NonNull String r1) {
        return (PublicKeyCredentialType) Enum.valueOf(PublicKeyCredentialType.class, r1);
    }

    @NonNull
    public static PublicKeyCredentialType[] values() {
        return (PublicKeyCredentialType[]) zza.clone();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // java.lang.Enum
    @NonNull
    public String toString() {
        return this.zzb;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel r1, int r2) {
        r1.writeString(this.zzb);
    }
}
