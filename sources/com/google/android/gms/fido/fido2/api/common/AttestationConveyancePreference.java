package com.google.android.gms.fido.fido2.api.common;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes2.dex */
public final enum AttestationConveyancePreference extends Enum<AttestationConveyancePreference> implements Parcelable {

    @NonNull
    public static final Parcelable.Creator<AttestationConveyancePreference> CREATOR = null;

    @NonNull
    public static final AttestationConveyancePreference DIRECT = null;

    @NonNull
    public static final AttestationConveyancePreference INDIRECT = null;

    @NonNull
    public static final AttestationConveyancePreference NONE = null;
    private static final /* synthetic */ AttestationConveyancePreference[] zza = null;

    @NonNull
    private final String zzb;

    public static class UnsupportedAttestationConveyancePreferenceException extends Exception {
        public UnsupportedAttestationConveyancePreferenceException(@NonNull String r3) {
            super(String.format("Attestation conveyance preference %s not supported", new Object[]{r3}));
        }
    }

    static {
        AttestationConveyancePreference r0 = new AttestationConveyancePreference("NONE", 0, "none");
        NONE = r0;
        AttestationConveyancePreference r1 = new AttestationConveyancePreference("INDIRECT", 1, "indirect");
        INDIRECT = r1;
        AttestationConveyancePreference r3 = new AttestationConveyancePreference("DIRECT", 2, "direct");
        DIRECT = r3;
        zza = new AttestationConveyancePreference[]{r0, r1, r3};
        CREATOR = new zzb();
    }

    private AttestationConveyancePreference(String r1, int r2, String r3) {
        super(r1, r2);
        this.zzb = r3;
    }

    @NonNull
    public static AttestationConveyancePreference fromString(@NonNull String r5) throws UnsupportedAttestationConveyancePreferenceException {
        AttestationConveyancePreference[] r0 = values();
        int r1 = r0.length;
        int r2 = 0;
    L3:
        if (r2 >= r1) goto L9;
        AttestationConveyancePreference r3 = r0[r2];
        if (r5.equals(r3.zzb) == true) goto L6;
        r2 = r2 + 1;
        goto L3
    L6:
        return r3;
    L9:
        throw new UnsupportedAttestationConveyancePreferenceException(r5);
    }

    @NonNull
    public static AttestationConveyancePreference valueOf(@NonNull String r1) {
        return (AttestationConveyancePreference) Enum.valueOf(AttestationConveyancePreference.class, r1);
    }

    @NonNull
    public static AttestationConveyancePreference[] values() {
        return (AttestationConveyancePreference[]) zza.clone();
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
