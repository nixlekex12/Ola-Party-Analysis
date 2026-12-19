package com.google.android.gms.fido.fido2.api.common;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes2.dex */
public final enum ResidentKeyRequirement extends Enum<ResidentKeyRequirement> implements Parcelable {

    @NonNull
    public static final Parcelable.Creator<ResidentKeyRequirement> CREATOR = null;

    @NonNull
    public static final ResidentKeyRequirement RESIDENT_KEY_DISCOURAGED = null;

    @NonNull
    public static final ResidentKeyRequirement RESIDENT_KEY_PREFERRED = null;

    @NonNull
    public static final ResidentKeyRequirement RESIDENT_KEY_REQUIRED = null;
    private static final /* synthetic */ ResidentKeyRequirement[] zza = null;

    @NonNull
    private final String zzb;

    public static class UnsupportedResidentKeyRequirementException extends Exception {
        public UnsupportedResidentKeyRequirementException(@NonNull String r3) {
            super(String.format("Resident key requirement %s not supported", new Object[]{r3}));
        }
    }

    static {
        ResidentKeyRequirement r0 = new ResidentKeyRequirement("RESIDENT_KEY_DISCOURAGED", 0, "discouraged");
        RESIDENT_KEY_DISCOURAGED = r0;
        ResidentKeyRequirement r1 = new ResidentKeyRequirement("RESIDENT_KEY_PREFERRED", 1, "preferred");
        RESIDENT_KEY_PREFERRED = r1;
        ResidentKeyRequirement r3 = new ResidentKeyRequirement("RESIDENT_KEY_REQUIRED", 2, "required");
        RESIDENT_KEY_REQUIRED = r3;
        zza = new ResidentKeyRequirement[]{r0, r1, r3};
        CREATOR = new zzas();
    }

    private ResidentKeyRequirement(String r1, int r2, String r3) {
        super(r1, r2);
        this.zzb = r3;
    }

    @NonNull
    public static ResidentKeyRequirement fromString(@NonNull String r5) throws UnsupportedResidentKeyRequirementException {
        ResidentKeyRequirement[] r0 = values();
        int r1 = r0.length;
        int r2 = 0;
    L3:
        if (r2 >= r1) goto L9;
        ResidentKeyRequirement r3 = r0[r2];
        if (r5.equals(r3.zzb) == true) goto L6;
        r2 = r2 + 1;
        goto L3
    L6:
        return r3;
    L9:
        throw new UnsupportedResidentKeyRequirementException(r5);
    }

    @NonNull
    public static ResidentKeyRequirement valueOf(@NonNull String r1) {
        return (ResidentKeyRequirement) Enum.valueOf(ResidentKeyRequirement.class, r1);
    }

    @NonNull
    public static ResidentKeyRequirement[] values() {
        return (ResidentKeyRequirement[]) zza.clone();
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
