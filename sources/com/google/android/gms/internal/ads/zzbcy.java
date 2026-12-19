package com.google.android.gms.internal.ads;

import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
@SafeParcelable.Class(creator = "CacheOfferingCreator")
@SafeParcelable.Reserved({1})
public final class zzbcy extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzbcy> CREATOR = null;

    @Nullable
    @SafeParcelable.Field(id = 2)
    public final String zza;

    @SafeParcelable.Field(id = 3)
    public final long zzb;

    @SafeParcelable.Field(id = 4)
    public final String zzc;

    @SafeParcelable.Field(id = 5)
    public final String zzd;

    @SafeParcelable.Field(id = 6)
    public final String zze;

    @SafeParcelable.Field(id = 7)
    public final Bundle zzf;

    @SafeParcelable.Field(id = 8)
    public final boolean zzg;

    @SafeParcelable.Field(id = 9)
    public long zzh;

    @SafeParcelable.Field(id = 10)
    public String zzi;

    @SafeParcelable.Field(id = 11)
    public int zzj;

    static {
        CREATOR = new zzbcz();
    }

    @SafeParcelable.Constructor
    zzbcy(@Nullable @SafeParcelable.Param(id = 2) String r1, @SafeParcelable.Param(id = 3) long r2, @SafeParcelable.Param(id = 4) String r4, @SafeParcelable.Param(id = 5) String r5, @SafeParcelable.Param(id = 6) String r6, @SafeParcelable.Param(id = 7) Bundle r7, @SafeParcelable.Param(id = 8) boolean r8, @SafeParcelable.Param(id = 9) long r9, @SafeParcelable.Param(id = 10) String r11, @SafeParcelable.Param(id = 11) int r12) {
        this.zza = r1;
        this.zzb = r2;
        if (r4 != null) goto L5;
        r4 = "";
    L5:
        this.zzc = r4;
        if (r5 != null) goto L8;
        r5 = "";
    L8:
        this.zzd = r5;
        if (r6 != null) goto L11;
        r6 = "";
    L11:
        this.zze = r6;
        if (r7 != null) goto L14;
        r7 = new Bundle();
    L14:
        this.zzf = r7;
        this.zzg = r8;
        this.zzh = r9;
        this.zzi = r11;
        this.zzj = r12;
    }

    @Nullable
    public static zzbcy zza(Uri r17) {
    L23:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzk("Unable to parse Uri into cache offering.", e);
        return null;
    L4:
        if ("gcache".equals(r17.getScheme()) == true) goto L6;
        return null;
    L6:
        List<String> r2 = r17.getPathSegments();     // Catch: Throwable -> L23 NullPointerException -> L25
        if (r2.size() == 2) goto L10;
        com.google.android.gms.ads.internal.util.client.zzm.zzj("Expected 2 path parts for namespace and id, found :" + r2.size());     // Catch: Throwable -> L23 NullPointerException -> L25
        return null;
    L10:
        String r9 = r2.get(0);     // Catch: Throwable -> L23 NullPointerException -> L25
        String r10 = r2.get(1);     // Catch: Throwable -> L23 NullPointerException -> L25
        String r8 = r17.getHost();     // Catch: Throwable -> L23 NullPointerException -> L25
        String r5 = r17.getQueryParameter(RemoteMessageConst.Notification.URL);     // Catch: Throwable -> L23 NullPointerException -> L25
        boolean r12 = "1".equals(r17.getQueryParameter("read_only"));     // Catch: Throwable -> L23 NullPointerException -> L25
        String r3 = r17.getQueryParameter("expiration");     // Catch: Throwable -> L23 NullPointerException -> L25
        if (r3 != null) goto L14;
        long r4 = 0;
    L13:
        long r6 = r4;
        Bundle r11 = new Bundle();     // Catch: Throwable -> L23 NullPointerException -> L25
        Iterator<String> r7 = r17.getQueryParameterNames().iterator();     // Catch: Throwable -> L23 NullPointerException -> L25
    L17:
        if (r7.hasNext() == false) goto L22;
        String r13 = r7.next();     // Catch: Throwable -> L23 NullPointerException -> L25
        if (r13.startsWith("tag.") == false) goto L17;
        r11.putString(r13.substring(4), r17.getQueryParameter(r13));     // Catch: Throwable -> L23 NullPointerException -> L25
        goto L17
    L22:
        return new zzbcy(r5, r6, r8, r9, r10, r11, r12, 0, "", 0);
    L14:
        r4 = Long.parseLong(r3);     // Catch: Throwable -> L23 NullPointerException -> L25
        goto L13
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r6, int r7) {
        String r8 = this.zza;
        int r0 = SafeParcelWriter.beginObjectHeader(r6);
        SafeParcelWriter.writeString(r6, 2, r8, false);
        SafeParcelWriter.writeLong(r6, 3, this.zzb);
        SafeParcelWriter.writeString(r6, 4, this.zzc, false);
        SafeParcelWriter.writeString(r6, 5, this.zzd, false);
        SafeParcelWriter.writeString(r6, 6, this.zze, false);
        SafeParcelWriter.writeBundle(r6, 7, this.zzf, false);
        SafeParcelWriter.writeBoolean(r6, 8, this.zzg);
        SafeParcelWriter.writeLong(r6, 9, this.zzh);
        SafeParcelWriter.writeString(r6, 10, this.zzi, false);
        SafeParcelWriter.writeInt(r6, 11, this.zzj);
        SafeParcelWriter.finishObjectHeader(r6, r0);
    }
}
