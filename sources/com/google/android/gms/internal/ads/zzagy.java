package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.huawei.hms.framework.common.ContainerUtils;

/* JADX INFO: loaded from: classes3.dex */
@Deprecated
public class zzagy implements zzcc {
    public static final Parcelable.Creator<zzagy> CREATOR = null;
    public final String zza;
    public final String zzb;

    static {
        CREATOR = new zzagx();
    }

    protected zzagy(Parcel r3) {
        String r0 = r3.readString();
        int r1 = zzgd.zza;
        this.zza = r0;
        this.zzb = r3.readString();
    }

    public zzagy(String r1, String r2) {
        this.zza = zzfxm.zzb(r1);
        this.zzb = r2;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if (r5 != null) goto L8;
    L15:
        return false;
    L8:
        if (getClass() != r5.getClass()) goto L15;
        zzagy r6 = (zzagy) r5;
        if (this.zza.equals(r6.zza) == false) goto L15;
        if (this.zzb.equals(r6.zzb) == false) goto L15;
        return true;
    }

    public final int hashCode() {
        int r0 = this.zza.hashCode() + 527;
        return (r0 * 31) + this.zzb.hashCode();
    }

    public final String toString() {
        return "VC: " + this.zza + ContainerUtils.KEY_VALUE_DELIMITER + this.zzb;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r1, int r2) {
        r1.writeString(this.zza);
        r1.writeString(this.zzb);
    }

    @Override // com.google.android.gms.internal.ads.zzcc
    public final void zza(zzby r7) {
        String r0 = this.zza;
        switch(r0.hashCode()) {
            case 62359119: goto L18;
            case 79833656: goto L15;
            case 428414940: goto L12;
            case 1746739798: goto L9;
            case 1939198791: goto L6;
            default: goto L20;
        };
    L20:
        byte r1 = -1;
    L21:
        if (r1 == 0) goto L35;
        if (r1 == 1) goto L33;
        if (r1 == 2) goto L31;
        if (r1 == 3) goto L29;
        if (r1 == 4) goto L27;
        return;
    L27:
        r7.zzh(this.zzb);
        return;
    L29:
        r7.zzc(this.zzb);
        return;
    L31:
        r7.zzd(this.zzb);
        return;
    L33:
        r7.zze(this.zzb);
        return;
    L35:
        r7.zzq(this.zzb);
        return;
    L6:
        if (r0.equals("ARTIST") == false) goto L20;
        r1 = 1;
        goto L21
    L9:
        if (r0.equals("ALBUMARTIST") == false) goto L20;
        r1 = 3;
        goto L21
    L12:
        if (r0.equals("DESCRIPTION") == false) goto L20;
        r1 = 4;
        goto L21
    L15:
        if (r0.equals("TITLE") == false) goto L20;
        r1 = 0;
        goto L21
    L18:
        if (r0.equals("ALBUM") == false) goto L20;
        r1 = 2;
        goto L21
    }
}
