package com.google.android.gms.ads.internal.util.client;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

/* JADX INFO: loaded from: classes2.dex */
@SafeParcelable.Class(creator = "VersionInfoParcelCreator")
@SafeParcelable.Reserved({1})
public final class VersionInfoParcel extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<VersionInfoParcel> CREATOR = null;

    @NonNull
    @SafeParcelable.Field(id = 2)
    public String afmaVersion;

    @SafeParcelable.Field(id = 3)
    public int buddyApkVersion;

    @SafeParcelable.Field(id = 4)
    public int clientJarVersion;

    @SafeParcelable.Field(id = 5)
    public boolean isClientJar;

    @SafeParcelable.Field(id = 6)
    public boolean isLiteSdk;

    static {
        CREATOR = new zzs();
    }

    public VersionInfoParcel(int r7, int r8, boolean r9) {
        this(r7, r8, r9, false, false);
    }

    public VersionInfoParcel(int r7, int r8, boolean r9, boolean r10) {
        this(r7, r8, r9, false, r10);
    }

    public VersionInfoParcel(int r9, int r10, boolean r11, boolean r12, boolean r13) {
        if (r11 == false) goto L4;
        String r14 = "0";
    L7:
        this("afma-sdk-a-v" + r9 + "." + r10 + "." + r14, r9, r10, r11, r13);
        return;
    L4:
        if (r12 == false) goto L6;
        r14 = "2";
        goto L7
    L6:
        r14 = "1";
        goto L7
    }

    @SafeParcelable.Constructor
    VersionInfoParcel(@SafeParcelable.Param(id = 2) String r1, @SafeParcelable.Param(id = 3) int r2, @SafeParcelable.Param(id = 4) int r3, @SafeParcelable.Param(id = 5) boolean r4, @SafeParcelable.Param(id = 6) boolean r5) {
        this.afmaVersion = r1;
        this.buddyApkVersion = r2;
        this.clientJarVersion = r3;
        this.isClientJar = r4;
        this.isLiteSdk = r5;
    }

    @NonNull
    public static VersionInfoParcel forPackage() {
        return new VersionInfoParcel(12451000, 12451000, true);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel r4, int r5) {
        int r6 = SafeParcelWriter.beginObjectHeader(r4);
        SafeParcelWriter.writeString(r4, 2, this.afmaVersion, false);
        SafeParcelWriter.writeInt(r4, 3, this.buddyApkVersion);
        SafeParcelWriter.writeInt(r4, 4, this.clientJarVersion);
        SafeParcelWriter.writeBoolean(r4, 5, this.isClientJar);
        SafeParcelWriter.writeBoolean(r4, 6, this.isLiteSdk);
        SafeParcelWriter.finishObjectHeader(r4, r6);
    }
}
