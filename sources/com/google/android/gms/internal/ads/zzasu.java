package com.google.android.gms.internal.ads;

import com.inmobi.commons.core.configs.AdConfig;
import java.nio.ByteBuffer;
import java.util.Date;

/* JADX INFO: loaded from: classes3.dex */
public final class zzasu extends zzhjy {
    private Date zza;
    private Date zzh;
    private long zzi;
    private long zzj;
    private double zzk;
    private float zzl;
    private zzhki zzm;
    private long zzn;

    public zzasu() {
        super("mvhd");
        this.zzk = 1.0d;
        this.zzl = 1.0f;
        this.zzm = zzhki.zza;
    }

    public final String toString() {
        return "MovieHeaderBox[creationTime=" + this.zza + ";modificationTime=" + this.zzh + ";timescale=" + this.zzi + ";duration=" + this.zzj + ";rate=" + this.zzk + ";volume=" + this.zzl + ";matrix=" + this.zzm + ";nextTrackId=" + this.zzn + "]";
    }

    public final long zzd() {
        return this.zzj;
    }

    public final long zze() {
        return this.zzi;
    }

    @Override // com.google.android.gms.internal.ads.zzhjw
    public final void zzf(ByteBuffer r24) {
        zzi(r24);
        if (zzh() != 1) goto L5;
        this.zza = zzhkd.zza(zzasq.zzf(r24));
        this.zzh = zzhkd.zza(zzasq.zzf(r24));
        this.zzi = zzasq.zze(r24);
        long r3 = zzasq.zzf(r24);
    L6:
        this.zzj = r3;
        this.zzk = zzasq.zzb(r24);
        byte[] r1 = new byte[2];
        r24.get(r1);
        this.zzl = ((short) ((r1[1] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) | ((short) (65280 & (r1[0] << 8))))) / 256.0f;
        zzasq.zzd(r24);
        zzasq.zze(r24);
        zzasq.zze(r24);
        double r5 = zzasq.zzb(r24);
        double r7 = zzasq.zzb(r24);
        double r13 = zzasq.zza(r24);
        this.zzm = new zzhki(r5, r7, zzasq.zzb(r24), zzasq.zzb(r24), r13, zzasq.zza(r24), zzasq.zza(r24), zzasq.zzb(r24), zzasq.zzb(r24));
        r24.getInt();
        r24.getInt();
        r24.getInt();
        r24.getInt();
        r24.getInt();
        r24.getInt();
        this.zzn = zzasq.zze(r24);
        return;
    L5:
        this.zza = zzhkd.zza(zzasq.zze(r24));
        this.zzh = zzhkd.zza(zzasq.zze(r24));
        this.zzi = zzasq.zze(r24);
        r3 = zzasq.zze(r24);
        goto L6
    }
}
