package com.google.android.gms.fido.u2f.api.common;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.huawei.hms.framework.network.grs.GrsBaseInfo;

/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public final enum ProtocolVersion extends Enum<ProtocolVersion> implements Parcelable {

    @NonNull
    public static final Parcelable.Creator<ProtocolVersion> CREATOR = null;

    @NonNull
    public static final ProtocolVersion UNKNOWN = null;

    @NonNull
    public static final ProtocolVersion V1 = null;

    @NonNull
    public static final ProtocolVersion V2 = null;
    private static final /* synthetic */ ProtocolVersion[] zza = null;
    private final String zzb;

    public static class UnsupportedProtocolException extends Exception {
        public UnsupportedProtocolException(@NonNull String r3) {
            super(String.format("Protocol version %s not supported", new Object[]{r3}));
        }
    }

    static {
        ProtocolVersion r0 = new ProtocolVersion(GrsBaseInfo.CountryCodeSource.UNKNOWN, 0, GrsBaseInfo.CountryCodeSource.UNKNOWN);
        UNKNOWN = r0;
        ProtocolVersion r1 = new ProtocolVersion("V1", 1, "U2F_V1");
        V1 = r1;
        ProtocolVersion r3 = new ProtocolVersion("V2", 2, "U2F_V2");
        V2 = r3;
        zza = new ProtocolVersion[]{r0, r1, r3};
        CREATOR = new zzf();
    }

    private ProtocolVersion(String r1, int r2, String r3) {
        super(r1, r2);
        this.zzb = r3;
    }

    @NonNull
    public static ProtocolVersion fromBytes(@NonNull byte[] r2) throws UnsupportedProtocolException {
        return fromString(new String(r2, "UTF-8"));
    L5:
        e = move-exception;
        throw new RuntimeException(e);
    }

    @NonNull
    public static ProtocolVersion fromString(@NonNull String r5) throws UnsupportedProtocolException {
        if (r5 == null) goto L4;
        ProtocolVersion[] r0 = values();
        int r1 = r0.length;
        int r2 = 0;
    L6:
        if (r2 >= r1) goto L12;
        ProtocolVersion r3 = r0[r2];
        if (r5.equals(r3.zzb) == true) goto L9;
        r2 = r2 + 1;
        goto L6
    L9:
        return r3;
    L12:
        throw new UnsupportedProtocolException(r5);
    L4:
        return UNKNOWN;
    }

    @NonNull
    public static ProtocolVersion valueOf(@NonNull String r1) {
        return (ProtocolVersion) Enum.valueOf(ProtocolVersion.class, r1);
    }

    @NonNull
    public static ProtocolVersion[] values() {
        return (ProtocolVersion[]) zza.clone();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean isCompatible(@NonNull ProtocolVersion r3) {
        ProtocolVersion r0 = UNKNOWN;
        if (equals(r0) == false) goto L5;
        return true;
    L5:
        if (r3.equals(r0) == false) goto L8;
        return true;
    L8:
        return equals(r3);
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
