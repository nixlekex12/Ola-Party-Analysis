package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.io.IOException;
import java.util.List;
import okio.Segment;

/* JADX INFO: loaded from: classes3.dex */
final class zzagk implements zzadu {
    private final zzfu zza;
    private zzadx zzb;
    private int zzc;
    private int zzd;
    private int zze;
    private long zzf;

    @Nullable
    private zzaie zzg;
    private zzadv zzh;
    private zzagn zzi;

    @Nullable
    private zzakj zzj;

    public zzagk() {
        this.zza = new zzfu(6);
        this.zzf = -1;
    }

    private final int zza(zzadv r4) throws IOException {
        this.zza.zzH(2);
        zzadi r5 = (zzadi) r4;
        r5.zzm(this.zza.zzM(), 0, 2, false);
        return this.zza.zzq();
    }

    private final void zzg() {
        zzadx r0 = this.zzb;
        r0.getClass();
        r0.zzD();
        this.zzb.zzO(new zzaes(-9223372036854775807L, 0));
        this.zzc = 6;
    }

    @Override // com.google.android.gms.internal.ads.zzadu
    public final int zzb(zzadv r24, zzaeq r25) throws IOException {
        int r3 = this.zzc;
        if (r3 == 0) goto L90;
        if (r3 != 1) goto L6;
        this.zza.zzH(2);
        ((zzadi) r24).zzn(this.zza.zzM(), 0, 2, false);
        this.zze = this.zza.zzq() - 2;
        this.zzc = 2;
        return 0;
    L6:
        if (r3 == 2) goto L39;
        if (r3 == 4) goto L24;
        if (r3 == 5) goto L16;
        if (r3 != 6) goto L14;
        return -1;
    L14:
        throw new IllegalStateException();
    L16:
        if (this.zzi != null) goto L18;
    L19:
        this.zzh = r24;
        this.zzi = new zzagn(r24, this.zzf);
    L20:
        zzakj r1 = this.zzj;
        r1.getClass();
        int r2 = r1.zzb(this.zzi, r25);
        if (r2 != 1) goto L23;
        r25.zza += this.zzf;
    L23:
        return r2;
    L18:
        if (r24 == this.zzh) goto L20;
    L24:
        long r6 = r24.zzf();
        long r10 = this.zzf;
        if (r6 == r10) goto L27;
        r25.zza = r10;
        return 1;
    L27:
        if (r24.zzm(this.zza.zzM(), 0, 1, true) == true) goto L29;
    L28:
        zzg();
    L35:
        return 0;
    L29:
        r24.zzj();
        if (this.zzj != null) goto L32;
        this.zzj = new zzakj(zzalt.zza, 8);
    L32:
        zzagn r4 = new zzagn(r24, this.zzf);
        this.zzi = r4;
        if (this.zzj.zzf(r4) == false) goto L28;
        zzakj r5 = this.zzj;
        long r7 = this.zzf;
        zzadx r8 = this.zzb;
        r8.getClass();
        r5.zzd(new zzagp(r7, r8));
        zzaie r9 = this.zzg;
        r9.getClass();
        zzadx r11 = this.zzb;
        r11.getClass();
        zzafa r12 = r11.zzw(Segment.SHARE_MINIMUM, 4);
        zzal r13 = new zzal();
        r13.zzB("image/jpeg");
        r13.zzQ(new zzcd(-9223372036854775807L, new zzcc[]{r9}));
        r12.zzl(r13.zzad());
        this.zzc = 5;
        goto L35
    L39:
        if (this.zzd != 65505) goto L85;
        zzfu r14 = new zzfu(this.zze);
        ((zzadi) r24).zzn(r14.zzM(), 0, this.zze, false);
        if (this.zzg == null) goto L43;
    L84:
        int r15 = 0;
    L86:
        this.zzc = r15;
        return r15;
    L43:
        if ("http://ns.adobe.com/xap/1.0/".equals(r14.zzx(0)) == false) goto L84;
        String r16 = r14.zzx(0);
        if (r16 == null) goto L84;
        long r17 = r24.zzd();
        if (r17 != (-1)) goto L49;
    L48:
        zzaie r18 = null;
    L81:
        this.zzg = r18;
        if (r18 == null) goto L84;
        this.zzf = r18.zzd;
        goto L84
    L49:
        zzagm r19 = zzagq.zza(r16);
        if (r19 == null) goto L48;
        if (r19.zzb.size() < 2) goto L48;
        int r20 = r19.zzb.size() - 1;
        long r110 = -1;
        long r111 = -1;
        long r112 = -1;
        long r113 = -1;
        boolean r21 = false;
    L56:
        if (r20 < 0) goto L72;
        zzagl r114 = (zzagl) r19.zzb.get(r20);
        boolean r22 = "video/mp4".equals(r114.zza) | r21;
        if (r20 != 0) goto L60;
        r17 = r17 - r114.zzd;
        long r23 = 0;
    L61:
        long r26 = r17;
        r17 = r23;
        if (r22 == true) goto L64;
    L66:
        if (r20 != 0) goto L68;
        r111 = r26;
    L68:
        if (r20 != 0) goto L70;
        r110 = r17;
    L70:
        r20 = r20 - 1;
        r21 = r22;
        goto L56
    L64:
        if (r17 == r26) goto L66;
        r113 = r26 - r17;
        r112 = r17;
        r22 = false;
        goto L66
    L60:
        r23 = r17 - r114.zzc;
        goto L61
    L72:
        if (r112 == (-1)) goto L48;
        if (r113 == (-1)) goto L48;
        if (r110 == (-1)) goto L48;
        if (r111 == (-1)) goto L48;
        r18 = new zzaie(r110, r111, r19.zza, r112, r113);
        goto L81
    L85:
        r15 = 0;
        ((zzadi) r24).zzo(this.zze, false);
        goto L86
    L90:
        this.zza.zzH(2);
        ((zzadi) r24).zzn(this.zza.zzM(), 0, 2, false);
        int r27 = this.zza.zzq();
        this.zzd = r27;
        if (r27 != 65498) goto L97;
        if (this.zzf == (-1)) goto L95;
        this.zzc = 4;
        return 0;
    L95:
        zzg();
        return 0;
    L97:
        if (r27 < 65488) goto L101;
        if (r27 > 65497) goto L101;
        return 0;
    L101:
        if (r27 == 65281) goto L111;
        this.zzc = 1;
        return 0;
    L111:
        return 0;
    }

    @Override // com.google.android.gms.internal.ads.zzadu
    public final /* synthetic */ List zzc() {
        return zzgbc.zzm();
    }

    @Override // com.google.android.gms.internal.ads.zzadu
    public final void zzd(zzadx r1) {
        this.zzb = r1;
    }

    @Override // com.google.android.gms.internal.ads.zzadu
    public final void zze(long r4, long r6) {
        if (r4 != 0) goto L7;
        this.zzc = 0;
        this.zzj = null;
        return;
    L7:
        if (this.zzc != 5) goto L10;
        zzakj r0 = this.zzj;
        r0.getClass();
        r0.zze(r4, r6);
        return;
    }

    @Override // com.google.android.gms.internal.ads.zzadu
    public final boolean zzf(zzadv r7) throws IOException {
        if (zza(r7) == 65496) goto L5;
        return false;
    L5:
        int r0 = zza(r7);
        this.zzd = r0;
        if (r0 != 65504) goto L9;
        this.zza.zzH(2);
        zzadi r2 = (zzadi) r7;
        r2.zzm(this.zza.zzM(), 0, 2, false);
        r2.zzl(this.zza.zzq() - 2, false);
        r0 = zza(r7);
        this.zzd = r0;
    L9:
        if (r0 != 65505) goto L16;
        zzadi r8 = (zzadi) r7;
        r8.zzl(2, false);
        this.zza.zzH(6);
        r8.zzm(this.zza.zzM(), 0, 6, false);
        if (this.zza.zzu() != 1165519206) goto L16;
        if (this.zza.zzq() != 0) goto L16;
        return true;
    L16:
        return false;
    }
}
