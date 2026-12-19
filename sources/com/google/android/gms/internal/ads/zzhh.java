package com.google.android.gms.internal.ads;

import android.net.Uri;
import androidx.annotation.Nullable;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class zzhh {
    public static final /* synthetic */ int zzh = 0;
    public final Uri zza;
    public final int zzb;

    @Nullable
    public final byte[] zzc;
    public final Map zzd;
    public final long zze;
    public final long zzf;
    public final int zzg;

    static {
        zzbv.zzb("media3.datasource");
    }

    private zzhh(Uri r3, long r4, int r6, @Nullable byte[] r7, Map r8, long r9, long r11, @Nullable String r13, int r14, @Nullable Object r15) {
        boolean r5 = false;
        if (r9 < 0) goto L5;
        boolean r16 = true;
    L6:
        zzeq.zzd(r16);
        zzeq.zzd(r16);
        if (r11 <= 0) goto L9;
    L11:
        r5 = true;
    L12:
        zzeq.zzd(r5);
        r3.getClass();
        this.zza = r3;
        this.zzb = 1;
        this.zzc = null;
        this.zzd = Collections.unmodifiableMap(new HashMap(r8));
        this.zze = r9;
        this.zzf = r11;
        this.zzg = r14;
        return;
    L9:
        if (r11 != (-1)) goto L12;
        r11 = -1;
        goto L11
    L5:
        r16 = false;
        goto L6
    }

    /* synthetic */ zzhh(Uri r15, long r16, int r18, byte[] r19, Map r20, long r21, long r23, String r25, int r26, Object r27, zzhg r28) {
        this(r15, 0, 1, null, r20, r21, r23, null, r26, null);
    }

    @Deprecated
    public zzhh(Uri r15, long r16, long r18, @Nullable String r20) {
        this(r15, 0, 1, null, Collections.emptyMap(), r16, r18, null, 0, null);
    }

    public final String toString() {
        return "DataSpec[GET " + this.zza.toString() + ", " + this.zze + ", " + this.zzf + ", null, " + this.zzg + "]";
    }

    public final zzhf zza() {
        return new zzhf(this, null);
    }

    public final boolean zzb(int r2) {
        if ((this.zzg & r2) != r2) goto L6;
        return true;
    L6:
        return false;
    }
}
