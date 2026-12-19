package com.google.android.gms.fido.fido2.api.common;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes2.dex */
public final enum Attachment extends Enum<Attachment> implements Parcelable {

    @NonNull
    public static final Parcelable.Creator<Attachment> CREATOR = null;

    @NonNull
    public static final Attachment CROSS_PLATFORM = null;

    @NonNull
    public static final Attachment PLATFORM = null;
    private static final /* synthetic */ Attachment[] zza = null;

    @NonNull
    private final String zzb;

    public static class UnsupportedAttachmentException extends Exception {
        public UnsupportedAttachmentException(@NonNull String r3) {
            super(String.format("Attachment %s not supported", new Object[]{r3}));
        }
    }

    static {
        Attachment r0 = new Attachment("PLATFORM", 0, "platform");
        PLATFORM = r0;
        Attachment r1 = new Attachment("CROSS_PLATFORM", 1, "cross-platform");
        CROSS_PLATFORM = r1;
        zza = new Attachment[]{r0, r1};
        CREATOR = new zza();
    }

    private Attachment(String r1, int r2, String r3) {
        super(r1, r2);
        this.zzb = r3;
    }

    @NonNull
    public static Attachment fromString(@NonNull String r5) throws UnsupportedAttachmentException {
        Attachment[] r0 = values();
        int r1 = r0.length;
        int r2 = 0;
    L3:
        if (r2 >= r1) goto L9;
        Attachment r3 = r0[r2];
        if (r5.equals(r3.zzb) == true) goto L6;
        r2 = r2 + 1;
        goto L3
    L6:
        return r3;
    L9:
        throw new UnsupportedAttachmentException(r5);
    }

    @NonNull
    public static Attachment valueOf(@NonNull String r1) {
        return (Attachment) Enum.valueOf(Attachment.class, r1);
    }

    @NonNull
    public static Attachment[] values() {
        return (Attachment[]) zza.clone();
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
