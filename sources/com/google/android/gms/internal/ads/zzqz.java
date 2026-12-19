package com.google.android.gms.internal.ads;

import android.media.AudioTrack;
import android.os.SystemClock;
import androidx.annotation.Nullable;
import com.inmobi.commons.core.configs.CrashConfig;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes3.dex */
final class zzqz {
    private long zzA;
    private long zzB;
    private long zzC;
    private boolean zzD;
    private long zzE;
    private long zzF;
    private boolean zzG;
    private long zzH;
    private zzer zzI;
    private final zzqy zza;
    private final long[] zzb;

    @Nullable
    private AudioTrack zzc;
    private int zzd;

    @Nullable
    private zzqx zze;
    private int zzf;
    private boolean zzg;
    private long zzh;
    private float zzi;
    private boolean zzj;
    private long zzk;
    private long zzl;

    @Nullable
    private Method zzm;
    private long zzn;
    private boolean zzo;
    private boolean zzp;
    private long zzq;
    private long zzr;
    private long zzs;
    private long zzt;
    private long zzu;
    private int zzv;
    private int zzw;
    private long zzx;
    private long zzy;
    private long zzz;

    public zzqz(zzqy r3) {
        this.zza = r3;
        this.zzm = AudioTrack.class.getMethod("getLatency", null);     // Catch: NoSuchMethodException -> L6
    L4:
        this.zzb = new long[10];
        this.zzI = zzer.zza;
    }

    private final long zzl() {
        long r0 = SystemClock.elapsedRealtime();
        int r6 = 2;
        if (this.zzx == (-9223372036854775807L)) goto L11;
        AudioTrack r2 = this.zzc;
        r2.getClass();
        if (r2.getPlayState() != 2) goto L9;
        return this.zzz;
    L9:
        return Math.min(this.zzA, this.zzz + zzgd.zzo(zzgd.zzp(zzgd.zzr(r0) - this.zzx, this.zzi), this.zzf));
    L11:
        if ((r0 - this.zzr) < 5) goto L42;
        AudioTrack r3 = this.zzc;
        r3.getClass();
        int r4 = r3.getPlayState();
        if (r4 == 1) goto L40;
        long r7 = r3.getPlaybackHeadPosition() & 4294967295L;
        long r9 = 0;
        if (this.zzg == false) goto L24;
        if (r4 == 2) goto L19;
        r6 = r4;
    L22:
        r7 = r7 + this.zzu;
        r4 = r6;
        goto L24
    L19:
        if (r7 != 0) goto L22;
        this.zzu = this.zzs;
    L24:
        if (zzgd.zza > 29) goto L37;
        if (r7 == 0) goto L28;
        r9 = r7;
    L35:
        this.zzy = -9223372036854775807L;
        r7 = r9;
        goto L37
    L28:
        if (this.zzs <= 0) goto L35;
        if (r4 != 3) goto L35;
        if (this.zzy != (-9223372036854775807L)) goto L40;
        this.zzy = r0;
    L37:
        if (this.zzs <= r7) goto L39;
        this.zzt++;
    L39:
        this.zzs = r7;
    L40:
        this.zzr = r0;
    L42:
        return (this.zzs + this.zzH) + (this.zzt << 32);
    }

    private final long zzm() {
        return zzgd.zzs(zzl(), this.zzf);
    }

    private final void zzn() {
        this.zzk = 0;
        this.zzw = 0;
        this.zzv = 0;
        this.zzl = 0;
        this.zzC = 0;
        this.zzF = 0;
        this.zzj = false;
    }

    public final long zza(boolean r23) {
        zzqz r0 = this;
        AudioTrack r1 = r0.zzc;
        r1.getClass();
        if (r1.getPlayState() != 3) goto L44;
        long r2 = System.nanoTime() / 1000;
        if ((r2 - r0.zzl) < CrashConfig.DEFAULT_INCOMPLETE_LOG_THRESHOLD_INTERVAL) goto L17;
        long r8 = zzm();
        if (r8 == 0) goto L44;
        r0.zzb[r0.zzv] = zzgd.zzq(r8, r0.zzi) - r2;
        r0.zzv = (r0.zzv + 1) % 10;
        int r9 = r0.zzw;
        if (r9 >= 10) goto L12;
        r0.zzw = r9 + 1;
    L12:
        r0.zzl = r2;
        r0.zzk = 0;
        int r10 = 0;
    L13:
        int r11 = r0.zzw;
        if (r10 >= r11) goto L17;
        r0.zzk = r0.zzk + (r0.zzb[r10] / ((long) r11));
        r10 = r10 + 1;
    L17:
        if (r0.zzg == true) goto L44;
        zzqx r12 = r0.zze;
        r12.getClass();
        if (r12.zzg(r2) == true) goto L21;
        String r5 = "DefaultAudioSink";
    L31:
        if (r0.zzp == false) goto L44;
        Method r3 = r0.zzm;
        if (r3 == null) goto L44;
        if ((r2 - r0.zzq) < 500000) goto L44;
        AudioTrack r4 = r0.zzc;     // Catch: Exception -> L42
        r4.getClass();
        Integer r6 = (Integer) r3.invoke(r4, new Object[0]);     // Catch: Exception -> L42
        int r7 = zzgd.zza;     // Catch: Exception -> L42
        long r13 = (((long) r6.intValue()) * 1000) - r0.zzh;     // Catch: Exception -> L42
        r0.zzn = r13;     // Catch: Exception -> L42
        long r14 = Math.max(r13, 0);     // Catch: Exception -> L42
        r0.zzn = r14;     // Catch: Exception -> L42
        if (r14 <= 5000000) goto L43;
        zzfk.zzf(r5, "Ignoring impossibly large audio latency: " + r14);     // Catch: Exception -> L42
        r0.zzn = 0;     // Catch: Exception -> L42
    L43:
        r0.zzq = r2;
    L42:
        r0.zzm = null;
        goto L43
    L21:
        long r15 = r12.zzb();
        long r16 = r12.zza();
        r5 = "DefaultAudioSink";
        long r17 = zzm();
        if (Math.abs(r15 - r2) <= 5000000) goto L26;
        zzrz r18 = ((zzru) r0.zza).zza;
        long r19 = zzrz.zzC(r18);
        long r110 = zzrz.zzD(r18);
        StringBuilder r20 = new StringBuilder();
        zzqx r21 = r12;
        r20.append("Spurious audio timestamp (system clock mismatch): ");
        r20.append(r16);
        r20.append(", ");
        r20.append(r15);
        r20.append(", ");
        r20.append(r2);
        r20.append(", ");
        r20.append(r17);
        r20.append(", ");
        r20.append(r19);
        r20.append(", ");
        r20.append(r110);
        String r22 = r20.toString();
    L24:
        zzfk.zzf(r5, r22);
        r21.zzd();
    L25:
        r0 = this;
        goto L31
    L26:
        r21 = r12;
        if (Math.abs(zzgd.zzs(r16, r0.zzf) - r17) <= 5000000) goto L29;
        zzrz r24 = ((zzru) r0.zza).zza;
        r22 = "Spurious audio timestamp (frame position mismatch): " + r16 + ", " + r15 + ", " + r2 + ", " + r17 + ", " + zzrz.zzC(r24) + ", " + zzrz.zzD(r24);
        goto L24
    L29:
        r21.zzc();
    L44:
        long r25 = System.nanoTime() / 1000;
        zzqx r26 = r0.zze;
        r26.getClass();
        boolean r27 = r26.zzf();
        if (r27 == false) goto L48;
        long r28 = zzgd.zzs(r26.zza(), r0.zzf) + zzgd.zzp(r25 - r26.zzb(), r0.zzi);
    L54:
        if (r0.zzD == r27) goto L56;
        r0.zzF = r0.zzC;
        r0.zzE = r0.zzB;
    L56:
        long r29 = r25 - r0.zzF;
        if (r29 >= 1000000) goto L60;
        long r111 = r0.zzE + zzgd.zzp(r29, r0.zzi);
        long r30 = (r29 * 1000) / 1000000;
        r28 = ((r28 * r30) + ((1000 - r30) * r111)) / 1000;
    L60:
        if (r0.zzj == true) goto L66;
        long r31 = r0.zzB;
        if (r28 <= r31) goto L66;
        r0.zzj = true;
        int r32 = zzgd.zza;
        long r33 = System.currentTimeMillis() - zzgd.zzu(zzgd.zzq(zzgd.zzu(r28 - r31), r0.zzi));
        zzrz r34 = ((zzru) r0.zza).zza;
        if (zzrz.zzF(r34) == null) goto L66;
        zzsf.zzae(((zzse) zzrz.zzF(r34)).zza).zzv(r33);
    L66:
        r0.zzC = r25;
        r0.zzB = r28;
        r0.zzD = r27;
        return r28;
    L48:
        if (r0.zzw != 0) goto L50;
        r28 = zzm();
    L51:
        if (r23 == true) goto L54;
        r28 = Math.max(0, r28 - r0.zzn);
        goto L54
    L50:
        r28 = zzgd.zzp(r0.zzk + r25, r0.zzi);
        goto L51
    }

    public final void zzb(long r3) {
        this.zzz = zzl();
        this.zzx = zzgd.zzr(SystemClock.elapsedRealtime());
        this.zzA = r3;
    }

    public final void zzc() {
        zzn();
        this.zzc = null;
        this.zze = null;
    }

    public final void zzd(AudioTrack r4, boolean r5, int r6, int r7, int r8) {
        this.zzc = r4;
        this.zzd = r8;
        this.zze = new zzqx(r4);
        this.zzf = r4.getSampleRate();
        boolean r0 = true;
        if (r5 == true) goto L5;
    L10:
        r0 = false;
    L11:
        this.zzg = r0;
        boolean r9 = zzgd.zzK(r6);
        this.zzp = r9;
        if (r9 == false) goto L14;
        long r10 = zzgd.zzs(r8 / r7, this.zzf);
    L15:
        this.zzh = r10;
        this.zzs = 0;
        this.zzt = 0;
        this.zzG = false;
        this.zzH = 0;
        this.zzu = 0;
        this.zzo = false;
        this.zzx = -9223372036854775807L;
        this.zzy = -9223372036854775807L;
        this.zzq = 0;
        this.zzn = 0;
        this.zzi = 1.0f;
        return;
    L14:
        r10 = -9223372036854775807L;
        goto L15
    L5:
        if (zzgd.zza >= 23) goto L10;
        if (r6 == 5) goto L11;
        if (r6 != 6) goto L10;
        r6 = 6;
        goto L11
    }

    public final void zze(zzer r1) {
        this.zzI = r1;
    }

    public final void zzf() {
        if (this.zzx == (-9223372036854775807L)) goto L5;
        this.zzx = zzgd.zzr(SystemClock.elapsedRealtime());
    L5:
        zzqx r0 = this.zze;
        r0.getClass();
        r0.zze();
    }

    public final boolean zzg(long r5) {
        if (r5 <= zzgd.zzo(zza(false), this.zzf)) goto L5;
        return true;
    L5:
        if (this.zzg == false) goto L11;
        AudioTrack r6 = this.zzc;
        r6.getClass();
        if (r6.getPlayState() != 2) goto L11;
        if (zzl() != 0) goto L11;
        return true;
    L11:
        return false;
    }

    public final boolean zzh() {
        AudioTrack r0 = this.zzc;
        r0.getClass();
        if (r0.getPlayState() != 3) goto L6;
        return true;
    L6:
        return false;
    }

    public final boolean zzi(long r6) {
        if (this.zzy != (-9223372036854775807L)) goto L5;
        return false;
    L5:
        if (r6 > 0) goto L7;
        return false;
    L7:
        if ((SystemClock.elapsedRealtime() - this.zzy) < 200) goto L13;
        return true;
    L13:
        return false;
    }

    public final boolean zzj(long r10) {
        AudioTrack r0 = this.zzc;
        r0.getClass();
        int r1 = r0.getPlayState();
        if (this.zzg == true) goto L5;
    L13:
        boolean r2 = this.zzo;
        boolean r11 = zzg(r10);
        this.zzo = r11;
        if (r2 == false) goto L20;
        if (r11 == true) goto L20;
        if (r1 == 1) goto L20;
        zzqy r12 = this.zza;
        int r4 = this.zzd;
        long r5 = zzgd.zzu(this.zzh);
        zzru r13 = (zzru) r12;
        zzrz r14 = r13.zza;
        if (zzrz.zzF(r14) == null) goto L20;
        long r7 = SystemClock.elapsedRealtime() - zzrz.zzB(r14);
        zzsf.zzae(((zzse) zzrz.zzF(r13.zza)).zza).zzx(r4, r5, r7);
    L20:
        return true;
    L5:
        if (r1 != 2) goto L8;
        this.zzo = false;
        return false;
    L8:
        if (r1 != 1) goto L13;
        if (zzl() == 0) goto L12;
        r1 = 1;
        goto L13
    L12:
        return false;
    }

    public final boolean zzk() {
        zzn();
        if (this.zzx != (-9223372036854775807L)) goto L6;
        zzqx r0 = this.zze;
        r0.getClass();
        r0.zze();
        return true;
    L6:
        this.zzz = zzl();
        return false;
    }
}
