package com.google.android.gms.internal.ads;

import android.annotation.SuppressLint;
import android.content.Context;
import android.media.DeniedByServerException;
import android.media.MediaCodec;
import android.media.MediaDrm;
import android.media.MediaDrmResetException;
import android.media.NotProvisionedException;
import android.media.metrics.LogSessionId;
import android.media.metrics.MediaMetricsManager;
import android.media.metrics.NetworkEvent$Builder;
import android.media.metrics.PlaybackErrorEvent$Builder;
import android.media.metrics.PlaybackMetrics$Builder;
import android.media.metrics.PlaybackSession;
import android.media.metrics.PlaybackStateEvent$Builder;
import android.media.metrics.TrackChangeEvent$Builder;
import android.os.SystemClock;
import android.system.ErrnoException;
import android.system.OsConstants;
import android.util.Pair;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.net.SocketTimeoutException;
import java.net.UnknownHostException;
import java.util.HashMap;
import java.util.UUID;
import org.checkerframework.checker.nullness.qual.EnsuresNonNullIf;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;

/* JADX INFO: loaded from: classes3.dex */
@RequiresApi
public final class zzpf implements zzna, zzpg {
    private final Context zza;
    private final zzph zzb;
    private final PlaybackSession zzc;
    private final long zzd;
    private final zzdb zze;
    private final zzcz zzf;
    private final HashMap zzg;
    private final HashMap zzh;

    @Nullable
    private String zzi;

    @Nullable
    private PlaybackMetrics$Builder zzj;
    private int zzk;
    private int zzl;
    private int zzm;

    @Nullable
    private zzcj zzn;

    @Nullable
    private zzpe zzo;

    @Nullable
    private zzpe zzp;

    @Nullable
    private zzpe zzq;

    @Nullable
    private zzan zzr;

    @Nullable
    private zzan zzs;

    @Nullable
    private zzan zzt;
    private boolean zzu;
    private boolean zzv;
    private int zzw;
    private int zzx;
    private int zzy;
    private boolean zzz;

    private zzpf(Context r1, PlaybackSession r2) {
        this.zza = r1.getApplicationContext();
        this.zzc = r2;
        this.zze = new zzdb();
        this.zzf = new zzcz();
        this.zzh = new HashMap();
        this.zzg = new HashMap();
        this.zzd = SystemClock.elapsedRealtime();
        this.zzl = 0;
        this.zzm = 0;
        zzpd r3 = new zzpd(zzpd.zza);
        this.zzb = r3;
        r3.zzh(this);
    }

    @Nullable
    public static zzpf zzb(Context r2) {
        MediaMetricsManager r0 = (MediaMetricsManager) r2.getSystemService("media_metrics");
        if (r0 != null) goto L7;
        return null;
    L7:
        return new zzpf(r2, x.a(r0));
    }

    @SuppressLint({"SwitchIntDef"})
    private static int zzr(int r0) {
        switch(zzgd.zzj(r0)) {
            case 6002: goto L12;
            case 6003: goto L10;
            case 6004: goto L8;
            case 6005: goto L6;
            default: goto L4;
        };
    L4:
        return 27;
    L6:
        return 26;
    L8:
        return 25;
    L10:
        return 28;
    L12:
        return 24;
    }

    private final void zzs() {
        PlaybackMetrics$Builder r0 = this.zzj;
        if (r0 != null) goto L5;
    L21:
        this.zzj = null;
        this.zzi = null;
        this.zzy = 0;
        this.zzw = 0;
        this.zzx = 0;
        this.zzr = null;
        this.zzs = null;
        this.zzt = null;
        this.zzz = false;
        return;
    L5:
        if (this.zzz == false) goto L21;
        g1.a(r0, this.zzy);
        h1.a(this.zzj, this.zzw);
        i1.a(this.zzj, this.zzx);
        Long r1 = (Long) this.zzg.get(this.zzi);
        PlaybackMetrics$Builder r2 = this.zzj;
        if (r1 != null) goto L9;
        long r5 = 0;
    L10:
        j1.a(r2, r5);
        Long r3 = (Long) this.zzh.get(this.zzi);
        PlaybackMetrics$Builder r4 = this.zzj;
        if (r3 != null) goto L13;
        long r6 = 0;
    L14:
        k1.a(r4, r6);
        PlaybackMetrics$Builder r7 = this.zzj;
        if (r3 != null) goto L17;
    L19:
        int r8 = 0;
    L20:
        l1.a(r7, r8);
        u.a(this.zzc, t.a(this.zzj));
        goto L21
    L17:
        if (r3.longValue() <= 0) goto L19;
        r8 = 1;
        goto L20
    L13:
        r6 = r3.longValue();
        goto L14
    L9:
        r5 = r1.longValue();
        goto L10
    }

    private final void zzt(long r7, @Nullable zzan r9, int r10) {
        if (zzgd.zzG(this.zzs, r9) == false) goto L6;
        return;
    L6:
        if (this.zzs != null) goto L8;
        int r5 = 1;
    L9:
        this.zzs = r9;
        zzx(0, r7, r9, r5);
        return;
    L8:
        r5 = 0;
        goto L9
    }

    private final void zzu(long r7, @Nullable zzan r9, int r10) {
        if (zzgd.zzG(this.zzt, r9) == false) goto L6;
        return;
    L6:
        if (this.zzt != null) goto L8;
        int r5 = 1;
    L9:
        this.zzt = r9;
        zzx(2, r7, r9, r5);
        return;
    L8:
        r5 = 0;
        goto L9
    }

    @RequiresNonNull
    private final void zzv(zzdc r8, @Nullable zzvo r9) {
        PlaybackMetrics$Builder r0 = this.zzj;
        if (r9 == null) goto L33;
        int r10 = r8.zza(r9.zza);
        if (r10 == (-1)) goto L32;
        int r2 = 0;
        r8.zzd(r10, this.zzf, false);
        zzcz r11 = this.zzf;
        zzdb r1 = this.zze;
        r8.zze(r11.zzd, r1, 0);
        zzbn r12 = this.zze.zze.zzd;
        int r13 = 2;
        if (r12 == null) goto L18;
        int r14 = zzgd.zzn(r12.zzb);
        if (r14 == 0) goto L17;
        if (r14 == 1) goto L16;
        if (r14 == 2) goto L15;
        r2 = 1;
        goto L18
    L15:
        r2 = 4;
        goto L18
    L16:
        r2 = 5;
        goto L18
    L17:
        r2 = 3;
    L18:
        d0.a(r0, r2);
        zzdb r15 = this.zze;
        if (r15.zzo == (-9223372036854775807L)) goto L28;
        if (r15.zzm == true) goto L28;
        if (r15.zzj == true) goto L28;
        if (r15.zzb() == true) goto L28;
        o0.a(r0, zzgd.zzu(this.zze.zzo));
    L28:
        if (true == this.zze.zzb()) goto L30;
        r13 = 1;
    L30:
        z0.a(r0, r13);
        this.zzz = true;
        return;
    L32:
        return;
    }

    private final void zzw(long r7, @Nullable zzan r9, int r10) {
        if (zzgd.zzG(this.zzr, r9) == false) goto L6;
        return;
    L6:
        if (this.zzr != null) goto L8;
        int r5 = 1;
    L9:
        this.zzr = r9;
        zzx(1, r7, r9, r5);
        return;
    L8:
        r5 = 0;
        goto L9
    }

    private final void zzx(int r4, long r5, @Nullable zzan r7, int r8) {
        TrackChangeEvent$Builder r6 = y.a(new TrackChangeEvent$Builder(r4), r5 - this.zzd);
        if (r7 == null) goto L44;
        g0.a(r6, 1);
        if (r8 == 1) goto L7;
        int r9 = 1;
    L8:
        h0.a(r6, r9);
        String r10 = r7.zzm;
        if (r10 == null) goto L11;
        i0.a(r6, r10);
    L11:
        String r11 = r7.zzn;
        if (r11 == null) goto L14;
        j0.a(r6, r11);
    L14:
        String r12 = r7.zzk;
        if (r12 == null) goto L17;
        k0.a(r6, r12);
    L17:
        int r13 = r7.zzj;
        if (r13 == (-1)) goto L20;
        l0.a(r6, r13);
    L20:
        int r14 = r7.zzs;
        if (r14 == (-1)) goto L23;
        m0.a(r6, r14);
    L23:
        int r15 = r7.zzt;
        if (r15 == (-1)) goto L26;
        n0.a(r6, r15);
    L26:
        int r16 = r7.zzA;
        if (r16 == (-1)) goto L29;
        p0.a(r6, r16);
    L29:
        int r17 = r7.zzB;
        if (r17 == (-1)) goto L32;
        z.a(r6, r17);
    L32:
        String r18 = r7.zze;
        if (r18 == null) goto L41;
        int r2 = zzgd.zza;
        String[] r19 = r18.split("-", -1);
        String r20 = r19[0];
        if (r19.length < 2) goto L37;
        String r21 = r19[1];
    L38:
        Pair r22 = Pair.create(r20, r21);
        a0.a(r6, (String) r22.first);
        Object r23 = r22.second;
        if (r23 == null) goto L41;
        b0.a(r6, (String) r23);
        goto L41
    L37:
        r21 = null;
    L41:
        float r24 = r7.zzu;
        if (r24 == (-1.0f)) goto L45;
        c0.a(r6, r24);
    L45:
        this.zzz = true;
        f0.a(this.zzc, e0.a(r6));
        return;
    L7:
        r9 = 2;
        goto L8
    L44:
        g0.a(r6, 0);
        goto L45
    }

    @EnsuresNonNullIf
    private final boolean zzy(@Nullable zzpe r2) {
        if (r2 == null) goto L7;
        zzph r0 = this.zzb;
        if (r2.zzc.equals(r0.zze()) == false) goto L9;
        return true;
    L9:
        return false;
    L7:
        return false;
    }

    public final LogSessionId zza() {
        return s.a(this.zzc);
    }

    @Override // com.google.android.gms.internal.ads.zzpg
    public final void zzc(zzmy r2, String r3) {
        zzvo r0 = r2.zzd;
        if (r0 != null) goto L5;
    L7:
        zzs();
        this.zzi = r3;
        this.zzj = w.a(v.a(new PlaybackMetrics$Builder(), "AndroidXMedia3"), "1.4.0-alpha01");
        zzv(r2.zzb, r2.zzd);
        return;
    L5:
        if (r0.zzb() == false) goto L7;
    }

    @Override // com.google.android.gms.internal.ads.zzpg
    public final void zzd(zzmy r1, String r2, boolean r3) {
        zzvo r4 = r1.zzd;
        if (r4 == null) goto L7;
        if (r4.zzb() == false) goto L7;
    L9:
        this.zzg.remove(r2);
        this.zzh.remove(r2);
        return;
    L7:
        if (r2.equals(this.zzi) == false) goto L9;
        zzs();
        goto L9
    }

    @Override // com.google.android.gms.internal.ads.zzna
    public final /* synthetic */ void zze(zzmy r1, zzan r2, zziy r3) {
    }

    @Override // com.google.android.gms.internal.ads.zzna
    public final void zzf(zzmy r6, int r7, long r8, long r10) {
        zzvo r11 = r6.zzd;
        if (r11 == null) goto L14;
        zzph r12 = this.zzb;
        zzdc r9 = r6.zzb;
        HashMap r0 = this.zzh;
        String r13 = r12.zzf(r9, r11);
        Long r14 = (Long) r0.get(r13);
        Long r15 = (Long) this.zzg.get(r13);
        HashMap r1 = this.zzh;
        long r2 = 0;
        if (r14 != null) goto L7;
        long r3 = 0;
    L8:
        r1.put(r13, Long.valueOf(r3 + r8));
        HashMap r16 = this.zzg;
        if (r15 == null) goto L12;
        r2 = r15.longValue();
    L12:
        r16.put(r13, Long.valueOf(r2 + ((long) r7)));
        return;
    L7:
        r3 = r14.longValue();
        goto L8
    }

    @Override // com.google.android.gms.internal.ads.zzna
    public final void zzg(zzmy r6, zzvk r7) {
        zzvo r0 = r6.zzd;
        if (r0 == null) goto L20;
        zzan r1 = r7.zzb;
        r1.getClass();
        zzpe r2 = new zzpe(r1, 0, this.zzb.zzf(r6.zzb, r0));
        int r8 = r7.zza;
        if (r8 != 0) goto L8;
    L18:
        this.zzo = r2;
        return;
    L8:
        if (r8 != 1) goto L10;
        this.zzp = r2;
        return;
    L10:
        if (r8 == 2) goto L18;
        if (r8 == 3) goto L14;
        return;
    L14:
        this.zzq = r2;
        return;
    }

    @Override // com.google.android.gms.internal.ads.zzna
    public final /* synthetic */ void zzh(zzmy r1, int r2, long r3) {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.ads.zzna
    public final void zzi(zzct r21, zzmz r22) {
        if (r22.zzb() == 0) goto L270;
        int r3 = 0;
    L7:
        if (r3 >= r22.zzb()) goto L15;
        int r4 = r22.zza(r3);
        zzmy r6 = r22.zzc(r4);
        if (r4 != 0) goto L11;
        this.zzb.zzk(r6);
    L14:
        r3 = r3 + 1;
        goto L7
    L11:
        if (r4 != 11) goto L13;
        this.zzb.zzj(r6, this.zzk);
        goto L14
    L13:
        this.zzb.zzi(r6);
        goto L14
    L15:
        long r5 = SystemClock.elapsedRealtime();
        if (r22.zzd(0) == false) goto L21;
        zzmy r7 = r22.zzc(0);
        if (this.zzj == null) goto L21;
        zzv(r7.zzb, r7.zzd);
    L21:
        if (r22.zzd(2) == false) goto L54;
        if (this.zzj == null) goto L54;
        zzgbc r8 = r21.zzo().zza();
        int r12 = r8.size();
        int r13 = 0;
    L25:
        if (r13 >= r12) goto L36;
        zzdo r14 = (zzdo) r8.get(r13);
        int r15 = 0;
    L27:
        int r16 = r13 + 1;
        if (r15 >= r14.zzb) goto L35;
        if (r14.zzd(r15) == false) goto L34;
        zzae r9 = r14.zzb(r15).zzq;
        if (r9 == null) goto L34;
    L37:
        if (r9 == null) goto L54;
        PlaybackMetrics$Builder r10 = this.zzj;
        int r17 = zzgd.zza;
        int r18 = 0;
    L40:
        if (r18 >= r9.zzb) goto L51;
        UUID r19 = r9.zza(r18).zza;
        if (r19.equals(zzo.zzd) == true) goto L43;
        if (r19.equals(zzo.zze) == true) goto L46;
        if (r19.equals(zzo.zzc) == true) goto L49;
        r18 = r18 + 1;
        goto L40
    L49:
        int r11 = 6;
    L52:
        q0.a(r10, r11);
        goto L54
    L46:
        r11 = 2;
        goto L52
    L43:
        r11 = 3;
        goto L52
    L51:
        r11 = 1;
    L34:
        r15 = r15 + 1;
        goto L27
    L35:
        r13 = r16;
        goto L25
    L36:
        r9 = null;
    L54:
        if (r22.zzd(1011) == false) goto L56;
        this.zzy++;
    L56:
        zzcj r20 = this.zzn;
        if (r20 == null) goto L166;
        Context r23 = this.zza;
        int r110 = 23;
        if (r20.zzb != 1001) goto L62;
        int r24 = 0;
        r110 = 20;
    L164:
        v0.a(this.zzc, u0.a(t0.a(s0.a(r0.a(f1.a(new PlaybackErrorEvent$Builder(), r5 - this.zzd), r110), r24), r20)));
        this.zzz = true;
        this.zzn = null;
        goto L166
    L62:
        zzjh r25 = (zzjh) r20;
        if (r25.zze != 1) goto L65;
        boolean r111 = true;
    L66:
        int r26 = r25.zzi;
        Throwable r112 = r20.getCause();
        r112.getClass();
        if ((r112 instanceof IOException) == true) goto L69;
        if (r111 == false) goto L137;
        if (r26 == 0) goto L136;
        if (r26 != 1) goto L137;
    L136:
        r24 = 0;
        r110 = 35;
    L137:
        if (r111 == false) goto L140;
        if (r26 != 3) goto L140;
        r24 = 0;
        r110 = 15;
    L140:
        if (r111 == false) goto L144;
        if (r26 != 2) goto L144;
    L142:
        r24 = 0;
    L144:
        if ((r112 instanceof zztt) == false) goto L147;
        r24 = zzgd.zzk(((zztt) r112).zzd);
        r110 = 13;
        goto L164
    L147:
        if ((r112 instanceof zzto) == false) goto L151;
        r24 = zzgd.zzk(((zzto) r112).zzb);
    L149:
        r110 = 14;
        goto L164
    L151:
        if ((r112 instanceof OutOfMemoryError) == false) goto L154;
        r24 = 0;
        goto L149
    L154:
        if ((r112 instanceof zzqr) == false) goto L157;
        r24 = ((zzqr) r112).zza;
        r110 = 17;
        goto L164
    L157:
        if ((r112 instanceof zzqu) == false) goto L160;
        r24 = ((zzqu) r112).zza;
        r110 = 18;
        goto L164
    L160:
        if ((r112 instanceof MediaCodec.CryptoException) == false) goto L163;
        r24 = ((MediaCodec.CryptoException) r112).getErrorCode();
    L162:
        r110 = zzr(r24);
        goto L164
    L163:
        r24 = 0;
        r110 = 22;
        goto L164
    L69:
        if ((r112 instanceof zzhx) == false) goto L72;
        r24 = ((zzhx) r112).zzd;
        r110 = 5;
        goto L164
    L72:
        if ((r112 instanceof zzhw) == false) goto L74;
    L132:
        r24 = 0;
        r110 = 11;
        goto L164
    L74:
        if ((r112 instanceof zzch) == true) goto L132;
        boolean r27 = r112 instanceof zzhv;
        if (r27 == true) goto L119;
        if ((r112 instanceof zzif) == true) goto L119;
        if (r20.zzb != 1002) goto L85;
        r24 = 0;
        r110 = 21;
        goto L164
    L85:
        if ((r112 instanceof zzsm) == false) goto L108;
        Throwable r28 = r112.getCause();
        r28.getClass();
        int r29 = zzgd.zza;
        if ((r28 instanceof MediaDrm.MediaDrmStateException) == false) goto L90;
        r24 = zzgd.zzk(((MediaDrm.MediaDrmStateException) r28).getDiagnosticInfo());
        goto L162
    L90:
        if (zzgd.zza < 23) goto L95;
        if ((r28 instanceof MediaDrmResetException) == false) goto L95;
        r24 = 0;
        r110 = 27;
    L95:
        if ((r28 instanceof NotProvisionedException) == false) goto L98;
        r24 = 0;
        r110 = 24;
        goto L164
    L98:
        if ((r28 instanceof DeniedByServerException) == false) goto L101;
        r24 = 0;
        r110 = 29;
        goto L164
    L101:
        if ((r28 instanceof zzsw) == true) goto L142;
        if ((r28 instanceof zzsk) == false) goto L106;
        r24 = 0;
        r110 = 28;
        goto L164
    L106:
        r24 = 0;
        r110 = 30;
        goto L164
    L108:
        if ((r112 instanceof zzhr) == true) goto L110;
    L117:
        r24 = 0;
        r110 = 9;
        goto L164
    L110:
        if ((r112.getCause() instanceof FileNotFoundException) == false) goto L117;
        Throwable r30 = r112.getCause();
        r30.getClass();
        Throwable r31 = r30.getCause();
        int r32 = zzgd.zza;
        if ((r31 instanceof ErrnoException) == true) goto L114;
    L116:
        r24 = 0;
        r110 = 31;
        goto L164
    L114:
        if (((ErrnoException) r31).errno != OsConstants.EACCES) goto L116;
        r24 = 0;
        r110 = 32;
    L119:
        if (zzfs.zzb(r23).zza() != 1) goto L121;
        r24 = 0;
        r110 = 3;
        goto L164
    L121:
        Throwable r33 = r112.getCause();
        if ((r33 instanceof UnknownHostException) == false) goto L125;
        r24 = 0;
        r110 = 6;
        goto L164
    L125:
        if ((r33 instanceof SocketTimeoutException) == false) goto L127;
        r24 = 0;
        r110 = 7;
        goto L164
    L127:
        if (r27 == true) goto L129;
    L131:
        r24 = 0;
        r110 = 8;
        goto L164
    L129:
        if (((zzhv) r112).zzc != 1) goto L131;
        r24 = 0;
        r110 = 4;
        goto L164
    L65:
        r111 = false;
    L166:
        if (r22.zzd(2) == false) goto L179;
        zzdp r34 = r21.zzo();
        boolean r35 = r34.zzb(2);
        boolean r36 = r34.zzb(1);
        boolean r37 = r34.zzb(3);
        if (r35 == true) goto L172;
        if (r36 == true) goto L172;
        if (r37 == false) goto L179;
        r37 = true;
    L172:
        if (r35 == true) goto L174;
        zzw(r5, null, 0);
    L174:
        if (r36 == true) goto L176;
        zzt(r5, null, 0);
    L176:
        if (r37 == true) goto L179;
        zzu(r5, null, 0);
    L179:
        if (zzy(this.zzo) == false) goto L184;
        zzan r38 = this.zzo.zza;
        if (r38.zzt == (-1)) goto L184;
        zzw(r5, r38, 0);
        this.zzo = null;
    L184:
        if (zzy(this.zzp) == false) goto L187;
        zzt(r5, this.zzp.zza, 0);
        this.zzp = null;
    L187:
        if (zzy(this.zzq) == false) goto L190;
        zzu(r5, this.zzq.zza, 0);
        this.zzq = null;
    L190:
        switch(zzfs.zzb(this.zza).zza()) {
            case 0: goto L200;
            case 1: goto L199;
            case 2: goto L198;
            case 3: goto L197;
            case 4: goto L196;
            case 5: goto L195;
            case 6: goto L191;
            case 7: goto L194;
            case 8: goto L191;
            case 9: goto L193;
            case 10: goto L192;
            default: goto L191;
        };
    L191:
        int r113 = 1;
    L202:
        if (r113 == this.zzm) goto L205;
        this.zzm = r113;
        a1.a(this.zzc, y0.a(x0.a(w0.a(new NetworkEvent$Builder(), r113), r5 - this.zzd)));
    L205:
        if (r21.zzf() == 2) goto L208;
        this.zzu = false;
    L208:
        if (((zzmt) r21).zzC() != null) goto L211;
        this.zzv = false;
    L213:
        int r2 = r21.zzf();
        if (this.zzu == false) goto L217;
        int r39 = 5;
    L250:
        if (this.zzl == r39) goto L253;
        this.zzl = r39;
        this.zzz = true;
        e1.a(this.zzc, d1.a(c1.a(b1.a(new PlaybackStateEvent$Builder(), this.zzl), r5 - this.zzd)));
    L253:
        if (r22.zzd(1028) == false) goto L269;
        this.zzb.zzg(r22.zzc(1028));
        return;
    L269:
        return;
    L217:
        if (this.zzv == false) goto L219;
        r39 = 13;
        goto L250
    L219:
        r39 = 4;
        if (r2 != 4) goto L222;
        r39 = 11;
        goto L250
    L222:
        if (r2 != 2) goto L236;
        int r40 = this.zzl;
        if (r40 == 0) goto L235;
        if (r40 == 2) goto L235;
        if (r40 == 12) goto L235;
        if (r21.zzv() == true) goto L232;
        r39 = 7;
        goto L250
    L232:
        if (r21.zzg() == 0) goto L234;
        r39 = 10;
        goto L250
    L234:
        r39 = 6;
    L235:
        r39 = 2;
        goto L250
    L236:
        if (r2 == 3) goto L238;
        if (r2 == 1) goto L246;
    L248:
        r39 = this.zzl;
        goto L250
    L246:
        if (this.zzl == 0) goto L248;
        r39 = 12;
        goto L250
    L238:
        if (r21.zzv() == false) goto L250;
        if (r21.zzg() == 0) goto L243;
        r39 = 9;
        goto L250
    L243:
        r39 = 3;
        goto L250
    L211:
        if (r22.zzd(10) == false) goto L213;
        this.zzv = true;
        goto L213
    L192:
        r113 = 7;
        goto L202
    L193:
        r113 = 8;
        goto L202
    L194:
        r113 = 3;
        goto L202
    L195:
        r113 = 6;
        goto L202
    L196:
        r113 = 5;
        goto L202
    L197:
        r113 = 4;
        goto L202
    L198:
        r113 = 2;
        goto L202
    L199:
        r113 = 9;
        goto L202
    L200:
        r113 = 0;
        goto L202
    }

    @Override // com.google.android.gms.internal.ads.zzna
    public final void zzj(zzmy r1, zzvf r2, zzvk r3, IOException r4, boolean r5) {
    }

    @Override // com.google.android.gms.internal.ads.zzna
    public final /* synthetic */ void zzk(zzmy r1, int r2) {
    }

    @Override // com.google.android.gms.internal.ads.zzna
    public final void zzl(zzmy r1, zzcj r2) {
        this.zzn = r2;
    }

    @Override // com.google.android.gms.internal.ads.zzna
    public final void zzm(zzmy r1, zzcs r2, zzcs r3, int r4) {
        if (r4 != 1) goto L5;
        this.zzu = true;
        r4 = 1;
    L5:
        this.zzk = r4;
    }

    @Override // com.google.android.gms.internal.ads.zzna
    public final /* synthetic */ void zzn(zzmy r1, Object r2, long r3) {
    }

    @Override // com.google.android.gms.internal.ads.zzna
    public final void zzo(zzmy r2, zzix r3) {
        this.zzw += r3.zzg;
        this.zzx += r3.zze;
    }

    @Override // com.google.android.gms.internal.ads.zzna
    public final /* synthetic */ void zzp(zzmy r1, zzan r2, zziy r3) {
    }

    @Override // com.google.android.gms.internal.ads.zzna
    public final void zzq(zzmy r4, zzdv r5) {
        zzpe r6 = this.zzo;
        if (r6 == null) goto L8;
        zzan r0 = r6.zza;
        if (r0.zzt != (-1)) goto L9;
        zzal r1 = r0.zzb();
        r1.zzac(r5.zzc);
        r1.zzI(r5.zzd);
        this.zzo = new zzpe(r1.zzad(), 0, r6.zzc);
        return;
    L9:
        return;
    }
}
