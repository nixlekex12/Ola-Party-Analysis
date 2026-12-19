package com.google.android.gms.internal.ads;

import android.net.Uri;
import androidx.annotation.Nullable;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class zzbn {

    @Deprecated
    public static final zzn zza = null;
    private static final String zzl = null;
    private static final String zzm = null;
    private static final String zzn = null;
    private static final String zzo = null;
    private static final String zzp = null;
    private static final String zzq = null;
    private static final String zzr = null;
    private static final String zzs = null;
    public final Uri zzb;

    @Nullable
    public final String zzc;

    @Nullable
    public final zzbg zzd;

    @Nullable
    public final zzav zze;
    public final List zzf;

    @Nullable
    public final String zzg;
    public final zzgbc zzh;

    @Deprecated
    public final List zzi;

    @Nullable
    public final Object zzj;
    public final long zzk;

    static {
        zzl = Integer.toString(0, 36);
        zzm = Integer.toString(1, 36);
        zzn = Integer.toString(2, 36);
        zzo = Integer.toString(3, 36);
        zzp = Integer.toString(4, 36);
        zzq = Integer.toString(5, 36);
        zzr = Integer.toString(6, 36);
        zzs = Integer.toString(7, 36);
        zza = new zzbl();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* synthetic */ zzbn(Uri r1, String r2, zzbg r3, zzav r4, List r5, String r6, zzgbc r7, Object r8, long r9, zzbm r11) {
        this.zzb = r1;
        int r10 = zzcg.zza;
        this.zzf = r5;
        this.zzh = r7;
        zzgaz r12 = new zzgaz();
        if (r7.size() > 0) goto L6;
        this.zzi = r12.zzi();
        this.zzj = null;
        this.zzk = -9223372036854775807L;
        return;
    L6:
        zzbs r13 = (zzbs) r7.get(0);
        throw null;
    }

    public final boolean equals(@Nullable Object r6) {
        if (this != r6) goto L6;
        return true;
    L6:
        if ((r6 instanceof zzbn) == true) goto L8;
        return false;
    L8:
        zzbn r7 = (zzbn) r6;
        if (this.zzb.equals(r7.zzb) == true) goto L11;
    L27:
        return false;
    L11:
        if (zzgd.zzG(null, null) == false) goto L27;
        if (zzgd.zzG(null, null) == false) goto L27;
        if (zzgd.zzG(null, null) == false) goto L27;
        if (this.zzf.equals(r7.zzf) == false) goto L27;
        if (zzgd.zzG(null, null) == false) goto L27;
        if (this.zzh.equals(r7.zzh) == false) goto L27;
        if (zzgd.zzG(null, null) == false) goto L27;
        if (zzgd.zzG(-9223372036854775807L, -9223372036854775807L) == false) goto L27;
        return true;
    }

    public final int hashCode() {
        return (int) ((((long) (((((this.zzb.hashCode() * 923521) + this.zzf.hashCode()) * 961) + this.zzh.hashCode()) * 31)) * 31) - Long.MAX_VALUE);
    }
}
