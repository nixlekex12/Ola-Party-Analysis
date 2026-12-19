package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import com.inmobi.commons.core.configs.AdConfig;
import java.util.Arrays;
import java.util.Collections;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes3.dex */
public final class zzaoh implements zzaoc {
    private static final float[] zza = null;

    @Nullable
    private final zzapr zzb;

    @Nullable
    private final zzfu zzc;
    private final boolean[] zzd;
    private final zzaof zze;

    @Nullable
    private final zzaor zzf;
    private zzaog zzg;
    private long zzh;
    private String zzi;
    private zzafa zzj;
    private boolean zzk;
    private long zzl;

    static {
        zza = new float[]{1.0f, 1.0f, 1.0909091f, 0.90909094f, 1.4545455f, 1.2121212f, 1.0f};
    }

    public zzaoh() {
        this(null);
    }

    zzaoh(@Nullable zzapr r5) {
        this.zzb = r5;
        this.zzd = new boolean[4];
        this.zze = new zzaof(TJ.FLAG_FORCESSE3);
        this.zzl = -9223372036854775807L;
        if (r5 == null) goto L7;
        this.zzf = new zzaor(178, TJ.FLAG_FORCESSE3);
        zzfu r6 = new zzfu();
    L5:
        this.zzc = r6;
        return;
    L7:
        r6 = null;
        this.zzf = null;
        goto L5
    }

    @Override // com.google.android.gms.internal.ads.zzaoc
    public final void zza(zzfu r18) {
        zzeq.zzb(this.zzg);
        zzeq.zzb(this.zzj);
        int r1 = r18.zzd();
        int r2 = r18.zze();
        byte[] r3 = r18.zzM();
        this.zzh += (long) r18.zzb();
        this.zzj.zzq(r18, r18.zzb());
    L3:
        int r4 = zzgr.zza(r3, r1, r2, this.zzd);
        if (r4 == r2) goto L6;
        int r7 = r4 + 3;
        int r5 = r18.zzM()[r7] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        int r8 = r4 - r1;
        if (this.zzk == true) goto L52;
        if (r8 <= 0) goto L16;
        this.zze.zza(r3, r1, r4);
    L16:
        if (r8 >= 0) goto L18;
        int r9 = -r8;
    L20:
        if (this.zze.zzc(r5, r9) == false) goto L52;
        zzafa r10 = this.zzj;
        zzaof r12 = this.zze;
        int r13 = r12.zzb;
        String r14 = this.zzi;
        r14.getClass();
        byte[] r15 = Arrays.copyOf(r12.zzc, r12.zza);
        zzft r16 = new zzft(r15, r15.length);
        r16.zzn(r13);
        r16.zzn(4);
        r16.zzl();
        r16.zzm(8);
        if (r16.zzo() == false) goto L24;
        r16.zzm(4);
        r16.zzm(3);
    L24:
        int r11 = r16.zzd(4);
        if (r11 != 15) goto L31;
        int r17 = r16.zzd(8);
        int r6 = r16.zzd(8);
        if (r6 == 0) goto L34;
        float r19 = r17 / r6;
    L33:
        float r20 = r19;
    L36:
        if (r16.zzo() == false) goto L41;
        r16.zzm(2);
        r16.zzm(1);
        if (r16.zzo() == false) goto L41;
        r16.zzm(15);
        r16.zzl();
        r16.zzm(15);
        r16.zzl();
        r16.zzm(15);
        r16.zzl();
        r16.zzm(3);
        r16.zzm(11);
        r16.zzl();
        r16.zzm(15);
        r16.zzl();
    L41:
        if (r16.zzd(2) == 0) goto L43;
        zzfk.zzf("H263Reader", "Unhandled video object layer shape");
    L43:
        r16.zzl();
        int r110 = r16.zzd(16);
        r16.zzl();
        if (r16.zzo() == false) goto L51;
        if (r110 != 0) goto L47;
        zzfk.zzf("H263Reader", "Invalid vop_increment_time_resolution");
        goto L51
    L47:
        int r111 = r110 - 1;
        int r112 = 0;
    L48:
        if (r111 <= 0) goto L50;
        r111 = r111 >> 1;
        r112 = r112 + 1;
        goto L48
    L50:
        r16.zzm(r112);
    L51:
        r16.zzl();
        int r113 = r16.zzd(13);
        r16.zzl();
        int r114 = r16.zzd(13);
        r16.zzl();
        r16.zzl();
        zzal r115 = new zzal();
        r115.zzK(r14);
        r115.zzX("video/mp4v-es");
        r115.zzac(r113);
        r115.zzI(r114);
        r115.zzT(r20);
        r115.zzL(Collections.singletonList(r15));
        r10.zzl(r115.zzad());
        this.zzk = true;
    L34:
        zzfk.zzf("H263Reader", "Invalid aspect ratio");
        r20 = 1.0f;
        goto L36
    L31:
        if (r11 >= 7) goto L34;
        r19 = zza[r11];
        goto L33
    L18:
        r9 = 0;
    L52:
        this.zzg.zza(r3, r1, r4);
        zzaor r21 = this.zzf;
        if (r21 == null) goto L65;
        if (r8 <= 0) goto L56;
        r21.zza(r3, r1, r4);
        int r116 = 0;
    L58:
        if (this.zzf.zzd(r116) == false) goto L60;
        zzaor r22 = this.zzf;
        int r23 = zzgr.zzb(r22.zza, r22.zzb);
        zzfu r24 = this.zzc;
        int r25 = zzgd.zza;
        r24.zzI(this.zzf.zza, r23);
        this.zzb.zza(this.zzl, this.zzc);
    L60:
        if (r5 != 178) goto L65;
        if (r18.zzM()[r4 + 2] != 1) goto L64;
        this.zzf.zzc(178);
    L64:
        r5 = 178;
        goto L65
    L56:
        r116 = -r8;
    L65:
        int r26 = r2 - r4;
        this.zzg.zzb(this.zzh - ((long) r26), r26, this.zzk);
        this.zzg.zzc(r5, this.zzl);
        r1 = r7;
        goto L3
    L6:
        if (this.zzk == true) goto L8;
        this.zze.zza(r3, r1, r2);
    L8:
        this.zzg.zza(r3, r1, r2);
        zzaor r27 = this.zzf;
        if (r27 == null) goto L71;
        r27.zza(r3, r1, r2);
        return;
    }

    @Override // com.google.android.gms.internal.ads.zzaoc
    public final void zzb(zzadx r3, zzapo r4) {
        r4.zzc();
        this.zzi = r4.zzb();
        zzafa r0 = r3.zzw(r4.zza(), 2);
        this.zzj = r0;
        this.zzg = new zzaog(r0);
        zzapr r1 = this.zzb;
        if (r1 == null) goto L6;
        r1.zzb(r3, r4);
        return;
    }

    @Override // com.google.android.gms.internal.ads.zzaoc
    public final void zzc() {
    }

    @Override // com.google.android.gms.internal.ads.zzaoc
    public final void zzd(long r1, int r3) {
        this.zzl = r1;
    }

    @Override // com.google.android.gms.internal.ads.zzaoc
    public final void zze() {
        zzgr.zzf(this.zzd);
        this.zze.zzb();
        zzaog r0 = this.zzg;
        if (r0 == null) goto L5;
        r0.zzd();
    L5:
        zzaor r1 = this.zzf;
        if (r1 == null) goto L8;
        r1.zzb();
    L8:
        this.zzh = 0;
        this.zzl = -9223372036854775807L;
    }
}
