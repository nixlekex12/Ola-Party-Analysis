package com.google.android.gms.internal.ads;

import android.annotation.TargetApi;
import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Bundle;
import android.os.SystemClock;
import android.os.Trace;
import androidx.annotation.CallSuper;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.UUID;
import okio.Segment;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes3.dex */
public abstract class zztv extends zziw {
    private static final byte[] zzb = null;
    private boolean zzA;
    private boolean zzB;
    private boolean zzC;
    private boolean zzD;
    private boolean zzE;
    private long zzF;
    private int zzG;
    private int zzH;

    @Nullable
    private ByteBuffer zzI;
    private boolean zzJ;
    private boolean zzK;
    private boolean zzL;
    private boolean zzM;
    private boolean zzN;
    private boolean zzO;
    private int zzP;
    private int zzQ;
    private int zzR;
    private boolean zzS;
    private boolean zzT;
    private boolean zzU;
    private long zzV;
    private long zzW;
    private boolean zzX;
    private boolean zzY;
    private boolean zzZ;
    protected zzix zza;
    private zztu zzaa;
    private long zzab;
    private boolean zzac;

    @Nullable
    private zzsu zzad;

    @Nullable
    private zzsu zzae;
    private final zztl zzc;
    private final zztx zzd;
    private final float zze;
    private final zzin zzf;
    private final zzin zzg;
    private final zzin zzh;
    private final zzti zzi;
    private final MediaCodec.BufferInfo zzj;
    private final ArrayDeque zzk;
    private final zzsg zzl;

    @Nullable
    private zzan zzm;

    @Nullable
    private zzan zzn;

    @Nullable
    private MediaCrypto zzo;
    private float zzp;

    @Nullable
    private zztm zzq;

    @Nullable
    private zzan zzr;

    @Nullable
    private MediaFormat zzs;
    private boolean zzt;
    private float zzu;

    @Nullable
    private ArrayDeque zzv;

    @Nullable
    private zztt zzw;

    @Nullable
    private zztp zzx;
    private int zzy;
    private boolean zzz;

    static {
        zzb = new byte[]{0, 0, 1, 103, 66, -64, 11, -38, 37, -112, 0, 0, 1, 104, -50, 15, 19, 32, 0, 0, 1, 101, -120, -124, 13, -50, 113, 24, -96, 0, 47, -65, 28, 49, -61, 39, 93, 120};
    }

    public zztv(int r1, zztl r2, zztx r3, boolean r4, float r5) {
        super(r1);
        this.zzc = r2;
        this.zzd = r3;
        this.zze = r5;
        this.zzf = new zzin(0, 0);
        this.zzg = new zzin(0, 0);
        this.zzh = new zzin(2, 0);
        zzti r6 = new zzti();
        this.zzi = r6;
        this.zzj = new MediaCodec.BufferInfo();
        this.zzp = 1.0f;
        this.zzk = new ArrayDeque();
        this.zzaa = zztu.zza;
        r6.zzi(0);
        r6.zzc.order(ByteOrder.nativeOrder());
        this.zzl = new zzsg();
        this.zzu = -1.0f;
        this.zzy = 0;
        this.zzP = 0;
        this.zzG = -1;
        this.zzH = -1;
        this.zzF = -9223372036854775807L;
        this.zzV = -9223372036854775807L;
        this.zzW = -9223372036854775807L;
        this.zzab = -9223372036854775807L;
        this.zzQ = 0;
        this.zzR = 0;
        this.zza = new zzix();
    }

    protected static boolean zzaL(zzan r0) {
        if (r0.zzH == 0) goto L6;
        return false;
    L6:
        return true;
    }

    private final void zzaM() {
        this.zzG = -1;
        this.zzg.zzc = null;
    }

    private final void zzaN() {
        this.zzH = -1;
        this.zzI = null;
    }

    private final void zzaO(zztu r5) {
        this.zzaa = r5;
        if (r5.zzd == (-9223372036854775807L)) goto L6;
        this.zzac = true;
        return;
    }

    @RequiresApi
    private final void zzaP() throws zzjh {
        zzsu r0 = this.zzae;
        r0.getClass();
        this.zzad = r0;
        this.zzQ = 0;
        this.zzR = 0;
    }

    @TargetApi(23)
    private final boolean zzaQ() throws zzjh {
        if (this.zzS == false) goto L9;
        this.zzQ = 1;
        if (this.zzA == false) goto L8;
        this.zzR = 3;
        return false;
    L8:
        this.zzR = 2;
    L10:
        return true;
    L9:
        zzaP();
        goto L10
    }

    private final boolean zzaR() throws zzjh {
        zztm r0 = this.zzq;
        if (r0 != null) goto L5;
    L104:
        return false;
    L5:
        if (this.zzQ == 2) goto L104;
        if (this.zzX == true) goto L104;
        if (this.zzG >= 0) goto L16;
        int r1 = r0.zza();
        this.zzG = r1;
        if (r1 >= 0) goto L14;
        return false;
    L14:
        this.zzg.zzc = r0.zzf(r1);
        this.zzg.zzb();
    L16:
        if (this.zzQ != 1) goto L23;
        if (this.zzE == true) goto L20;
        this.zzT = true;
        r0.zzj(this.zzG, 0, 0, 0, 4);
        zzaM();
    L20:
        this.zzQ = 2;
        return false;
    L23:
        if (this.zzC == false) goto L27;
        this.zzC = false;
        ByteBuffer r2 = this.zzg.zzc;
        r2.getClass();
        r2.put(zzb);
        r0.zzj(this.zzG, 0, 38, 0, 0);
        zzaM();
        this.zzS = true;
        return true;
    L27:
        if (this.zzP != 1) goto L33;
        int r3 = 0;
    L29:
        zzan r4 = this.zzr;
        r4.getClass();
        if (r3 >= r4.zzp.size()) goto L32;
        byte[] r5 = (byte[]) this.zzr.zzp.get(r3);
        ByteBuffer r6 = this.zzg.zzc;
        r6.getClass();
        r6.put(r5);
        r3 = r3 + 1;
        goto L29
    L32:
        this.zzP = 2;
    L33:
        ByteBuffer r7 = this.zzg.zzc;
        r7.getClass();
        int r8 = r7.position();
        zzlj r9 = zzcX();
        int r10 = zzcV(r9, this.zzg, 0);     // Catch: zzim -> L101
        if (r10 != (-3)) goto L42;
        if (zzQ() == false) goto L40;
        this.zzW = this.zzV;
    L40:
        return false;
    L42:
        if (r10 == (-5)) goto L44;
        zzin r11 = this.zzg;
        if (r11.zzf() == false) goto L65;
        this.zzW = this.zzV;
        if (this.zzP != 2) goto L53;
        r11.zzb();
        this.zzP = 1;
    L53:
        this.zzX = true;
        if (this.zzS == true) goto L105;
        zzao();
        return false;
    L105:
    L61:
        e = move-exception;
        throw zzi(e, this.zzm, false, zzgd.zzj(e.getErrorCode()));
    L58:
        if (this.zzE == true) goto L60;
        this.zzT = true;     // Catch: MediaCodec.CryptoException -> L61
        r0.zzj(this.zzG, 0, 0, 0, 4);     // Catch: MediaCodec.CryptoException -> L61
        zzaM();     // Catch: MediaCodec.CryptoException -> L61
    L60:
        return false;
    L65:
        if (this.zzS == false) goto L67;
    L72:
        boolean r12 = r11.zzk();
        if (r12 == false) goto L75;
        r11.zzb.zzb(r8);
    L75:
        long r13 = this.zzg.zze;
        if (this.zzZ == true) goto L78;
    L82:
        long r14 = Math.max(this.zzV, r13);
        this.zzV = r14;
        if (zzQ() == false) goto L85;
    L86:
        this.zzW = r14;
    L87:
        this.zzg.zzj();
        zzin r15 = this.zzg;
        if (r15.zze() == false) goto L90;
        zzaj(r15);
    L90:
        zzaB(this.zzg);
        zzat(this.zzg);
        if (r12 == false) goto L93;
        r0.zzk(this.zzG, 0, this.zzg.zzb, r13, 0);     // Catch: MediaCodec.CryptoException -> L98
    L96:
        zzaM();
        this.zzS = true;
        this.zzP = 0;
        this.zza.zzc++;
        return true;
    L93:
        int r16 = this.zzG;     // Catch: MediaCodec.CryptoException -> L98
        ByteBuffer r17 = this.zzg.zzc;     // Catch: MediaCodec.CryptoException -> L98
        r17.getClass();
        r0.zzj(r16, 0, r17.limit(), r13, 0);     // Catch: MediaCodec.CryptoException -> L98
    L98:
        e = move-exception;
        throw zzi(e, this.zzm, false, zzgd.zzj(e.getErrorCode()));
    L85:
        if (this.zzg.zzh() == false) goto L87;
    L78:
        if (this.zzk.isEmpty() == true) goto L80;
        zztu r18 = (zztu) this.zzk.peekLast();
    L81:
        zzga r19 = r18.zze;
        zzan r20 = this.zzm;
        r20.getClass();
        r19.zzd(r13, r20);
        this.zzZ = false;
        goto L82
    L80:
        r18 = this.zzaa;
        goto L81
    L67:
        if (r11.zzg() == true) goto L72;
        r11.zzb();
        if (this.zzP != 2) goto L71;
        this.zzP = 1;
    L71:
        return true;
    L44:
        if (this.zzP != 2) goto L46;
        this.zzg.zzb();
        this.zzP = 1;
    L46:
        zzac(r9);
        return true;
    L101:
        e = move-exception;
        zzak(e);
        zzaU(0);
        zzah();
        return true;
    }

    private final boolean zzaS() {
        if (this.zzH < 0) goto L6;
        return true;
    L6:
        return false;
    }

    private final boolean zzaT(long r5, long r7) {
        if (r7 >= r5) goto L14;
        zzan r2 = this.zzn;
        if (r2 != null) goto L7;
    L12:
        return true;
    L7:
        if (Objects.equals(r2.zzn, "audio/opus") == false) goto L12;
        if (zzaep.zzf(r5, r7) == true) goto L15;
        return true;
    L15:
        return false;
    L14:
        return false;
    }

    private final boolean zzaU(int r4) throws zzjh {
        zzin r0 = this.zzf;
        zzlj r1 = zzcX();
        r0.zzb();
        int r5 = zzcV(r1, this.zzf, r4 | 4);
        if (r5 != (-5)) goto L7;
        zzac(r1);
        return true;
    L7:
        if (r5 == (-4)) goto L9;
        return false;
    L9:
        if (this.zzf.zzf() == false) goto L14;
        this.zzX = true;
        zzao();
        return false;
    L14:
        return false;
    }

    private final boolean zzaV(@Nullable zzan r5) throws zzjh {
        if (zzgd.zza >= 23) goto L6;
    L22:
        return true;
    L6:
        if (this.zzq == null) goto L22;
        if (this.zzR == 3) goto L22;
        if (zzcU() == 0) goto L22;
        float r0 = this.zzp;
        r5.getClass();
        float r6 = zzZ(r0, r5, zzT());
        float r1 = this.zzu;
        if (r1 == r6) goto L22;
        if (r6 != (-1.0f)) goto L18;
        zzae();
        return false;
    L18:
        if (r1 == (-1.0f)) goto L20;
    L21:
        Bundle r2 = new Bundle();
        r2.putFloat("operating-rate", r6);
        zztm r3 = this.zzq;
        r3.getClass();
        r3.zzp(r2);
        this.zzu = r6;
        goto L22
    L20:
        if (r6 <= this.zze) goto L22;
        goto L21
    }

    private final void zzad() {
        this.zzN = false;
        this.zzi.zzb();
        this.zzh.zzb();
        this.zzM = false;
        this.zzL = false;
        this.zzl.zzb();
    }

    private final void zzae() throws zzjh {
        if (this.zzS == false) goto L6;
        this.zzQ = 1;
        this.zzR = 3;
        return;
    L6:
        zzaD();
        zzaz();
    }

    private final void zzah() {
        zztm r0 = this.zzq;     // Catch: Throwable -> L5
        zzeq.zzb(r0);     // Catch: Throwable -> L5
        r0.zzi();     // Catch: Throwable -> L5
        zzaE();
        return;
    L5:
        th = move-exception;
        zzaE();
        throw th;
    }

    private final void zzai(zztp r20, @Nullable MediaCrypto r21) throws Exception {
        zzan r1 = this.zzm;
        r1.getClass();
        String r2 = r20.zza;
        int r3 = zzgd.zza;
        if (r3 >= 23) goto L5;
        float r6 = -1.0f;
    L7:
        if (r6 > this.zze) goto L9;
        r6 = -1.0f;
    L9:
        zzaC(r1);
        zzh();
        long r9 = SystemClock.elapsedRealtime();
        zztk r7 = zzaf(r20, r1, null, r6);
        if (r3 < 31) goto L218;
        zzts.zza(r7, zzn());
    L218:
        Trace.beginSection("createCodec:" + r2);     // Catch: Throwable -> L215
        this.zzq = this.zzc.zzd(r7);     // Catch: Throwable -> L215
        Trace.endSection();
        zzh();
        long r11 = SystemClock.elapsedRealtime();
        if (r20.zze(r1) == true) goto L134;
        Object[] r4 = new Object[2];
        StringBuilder r5 = new StringBuilder();
        r5.append("id=");
        r5.append(r1.zzb);
        r5.append(", mimeType=");
        r5.append(r1.zzn);
        if (r1.zzm == null) goto L19;
        r5.append(", container=");
        r5.append(r1.zzm);
    L19:
        if (r1.zzj == (-1)) goto L22;
        r5.append(", bitrate=");
        r5.append(r1.zzj);
    L22:
        if (r1.zzk == null) goto L25;
        r5.append(", codecs=");
        r5.append(r1.zzk);
    L25:
        if (r1.zzq == null) goto L48;
        LinkedHashSet r15 = new LinkedHashSet();
        int r8 = 0;
    L27:
        zzae r14 = r1.zzq;
        zztk r16 = r7;
        if (r8 >= r14.zzb) goto L47;
        UUID r10 = r14.zza(r8).zza;
        if (r10.equals(zzo.zzb) == false) goto L34;
        String r12 = "cenc";
    L32:
        r15.add(r12);
    L46:
        r8 = r8 + 1;
        r7 = r16;
        r9 = r9;
        goto L27
    L34:
        if (r10.equals(zzo.zzc) == false) goto L37;
        r12 = "clearkey";
        goto L32
    L37:
        if (r10.equals(zzo.zze) == false) goto L40;
        r12 = "playready";
        goto L32
    L40:
        if (r10.equals(zzo.zzd) == false) goto L43;
        r12 = "widevine";
        goto L32
    L43:
        if (r10.equals(zzo.zza) == false) goto L45;
        r12 = "universal";
        goto L32
    L45:
        r15.add("unknown (" + r10.toString() + ")");
        goto L46
    L47:
        long r17 = r9;
        r5.append(", drm=[");
        zzfxv.zzb(r5, r15, ",");
        r5.append(']');
    L50:
        if (r1.zzs != (-1)) goto L52;
    L54:
        zzt r13 = r1.zzz;
        if (r13 == null) goto L62;
        if (r13.zze() == false) goto L59;
    L60:
        r5.append(", color=");
        r5.append(r1.zzz.zzd());
        goto L62
    L59:
        if (r13.zzf() == true) goto L60;
    L62:
        if (r1.zzu == (-1.0f)) goto L65;
        r5.append(", fps=");
        r5.append(r1.zzu);
    L65:
        if (r1.zzA == (-1)) goto L68;
        r5.append(", channels=");
        r5.append(r1.zzA);
    L68:
        if (r1.zzB == (-1)) goto L71;
        r5.append(", sample_rate=");
        r5.append(r1.zzB);
    L71:
        if (r1.zze == null) goto L74;
        r5.append(", language=");
        r5.append(r1.zze);
    L74:
        if (r1.zzd.isEmpty() == true) goto L77;
        r5.append(", labels=[");
        zzfxv.zzb(r5, r1.zzd, ",");
        r5.append("]");
    L77:
        if (r1.zzf == 0) goto L86;
        r5.append(", selectionFlags=[");
        int r18 = r1.zzf;
        ArrayList r19 = new ArrayList();
        if ((r18 & 1) == 0) goto L82;
        r19.add("default");
    L82:
        if ((r18 & 2) == 0) goto L84;
        r19.add("forced");
    L84:
        zzfxv.zzb(r5, r19, ",");
        r5.append("]");
    L86:
        if (r1.zzg == 0) goto L133;
        r5.append(", roleFlags=[");
        int r22 = r1.zzg;
        ArrayList r23 = new ArrayList();
        if ((r22 & 1) == 0) goto L91;
        r23.add("main");
    L91:
        if ((r22 & 2) == 0) goto L94;
        r23.add("alt");
    L94:
        if ((r22 & 4) == 0) goto L97;
        r23.add("supplementary");
    L97:
        if ((r22 & 8) == 0) goto L100;
        r23.add("commentary");
    L100:
        if ((r22 & 16) == 0) goto L103;
        r23.add("dub");
    L103:
        if ((r22 & 32) == 0) goto L106;
        r23.add("emergency");
    L106:
        if ((r22 & 64) == 0) goto L109;
        r23.add("caption");
    L109:
        if ((r22 & TJ.FLAG_FORCESSE3) == 0) goto L112;
        r23.add("subtitle");
    L112:
        if ((r22 & 256) == 0) goto L115;
        r23.add("sign");
    L115:
        if ((r22 & 512) == 0) goto L118;
        r23.add("describes-video");
    L118:
        if ((r22 & Segment.SHARE_MINIMUM) == 0) goto L121;
        r23.add("describes-music");
    L121:
        if ((r22 & 2048) == 0) goto L124;
        r23.add("enhanced-intelligibility");
    L124:
        if ((r22 & 4096) == 0) goto L127;
        r23.add("transcribes-dialog");
    L127:
        if ((r22 & Segment.SIZE) == 0) goto L130;
        r23.add("easy-read");
    L130:
        if ((r22 & 16384) == 0) goto L132;
        r23.add("trick-play");
    L132:
        zzfxv.zzb(r5, r23, ",");
        r5.append("]");
    L133:
        r4[0] = r5.toString();
        r4[1] = r2;
        zzfk.zzf("MediaCodecRenderer", String.format(Locale.US, "Format exceeds selected codec's capabilities [%s, %s]", r4));
    L135:
        this.zzx = r20;
        this.zzu = r6;
        this.zzr = r1;
        int r24 = zzgd.zza;
        if (r24 > 25) goto L149;
        if ("OMX.Exynos.avc.dec.secure".equals(r2) == false) goto L149;
        String r25 = zzgd.zzd;
        if (r25.startsWith("SM-T585") == false) goto L142;
    L147:
        int r26 = 2;
    L164:
        this.zzy = r26;
        this.zzr.getClass();
        if (r24 == 29) goto L167;
    L169:
        boolean r27 = false;
    L170:
        this.zzz = r27;
        if (r24 <= 23) goto L173;
    L176:
        boolean r28 = false;
    L177:
        this.zzA = r28;
        if (r24 == 21) goto L180;
    L182:
        boolean r29 = false;
    L183:
        this.zzB = r29;
        String r30 = r20.zza;
        if (r24 <= 25) goto L186;
    L189:
        if (r24 > 29) goto L203;
        if ("OMX.broadcom.video_decoder.tunnel".equals(r30) == false) goto L193;
    L188:
        boolean r110 = true;
    L210:
        this.zzE = r110;
        this.zzq.getClass();
        if (zzcU() != 2) goto L213;
        zzh();
        this.zzF = SystemClock.elapsedRealtime() + 1000;
    L213:
        this.zza.zza++;
        zzal(r2, r16, r11, r11 - r17);
        return;
    L193:
        if ("OMX.broadcom.video_decoder.tunnel.secure".equals(r30) == true) goto L188;
        if ("OMX.bcm.vdec.avc.tunnel".equals(r30) == true) goto L188;
        if ("OMX.bcm.vdec.avc.tunnel.secure".equals(r30) == true) goto L188;
        if ("OMX.bcm.vdec.hevc.tunnel".equals(r30) == true) goto L188;
        if ("OMX.bcm.vdec.hevc.tunnel.secure".equals(r30) == true) goto L188;
    L203:
        if ("Amazon".equals(zzgd.zzc) == true) goto L205;
    L209:
        r110 = false;
        goto L210
    L205:
        if ("AFTS".equals(zzgd.zzd) == false) goto L209;
        if (r20.zzf == false) goto L209;
    L186:
        if ("OMX.rk.video_decoder.avc".equals(r30) == true) goto L188;
    L180:
        if ("OMX.google.aac.decoder".equals(r2) == false) goto L182;
        r29 = true;
        goto L183
    L173:
        if ("OMX.google.vorbis.decoder".equals(r2) == false) goto L176;
        r28 = true;
        goto L177
    L167:
        if ("c2.android.aac.decoder".equals(r2) == false) goto L169;
        r27 = true;
        goto L170
    L142:
        if (r25.startsWith("SM-A510") == true) goto L147;
        if (r25.startsWith("SM-A520") == true) goto L147;
        if (r25.startsWith("SM-J700") == true) goto L147;
    L149:
        if (r24 < 24) goto L151;
    L163:
        r26 = 0;
        goto L164
    L151:
        if ("OMX.Nvidia.h264.decode".equals(r2) == false) goto L153;
    L154:
        String r31 = zzgd.zzb;
        if ("flounder".equals(r31) == false) goto L157;
    L162:
        r26 = 1;
        goto L164
    L157:
        if ("flounder_lte".equals(r31) == true) goto L162;
        if ("grouper".equals(r31) == true) goto L162;
        if ("tilapia".equals(r31) == false) goto L163;
    L153:
        if ("OMX.Nvidia.h264.decode.secure".equals(r2) == false) goto L163;
    L52:
        if (r1.zzt == (-1)) goto L54;
        r5.append(", res=");
        r5.append(r1.zzs);
        r5.append("x");
        r5.append(r1.zzt);
        goto L54
    L48:
        r16 = r7;
        r17 = r9;
        goto L50
    L134:
        r16 = r7;
        r17 = r9;
    L215:
        th = move-exception;
        Trace.endSection();
        throw th;
    L5:
        r6 = zzZ(this.zzp, r1, zzT());
        goto L7
    }

    @TargetApi(23)
    private final void zzao() throws zzjh {
        int r0 = this.zzR;
        if (r0 != 1) goto L5;
        zzah();
        return;
    L5:
        if (r0 != 2) goto L7;
        zzah();
        zzaP();
        return;
    L7:
        if (r0 == 3) goto L10;
        this.zzY = true;
        zzaq();
        return;
    L10:
        zzaD();
        zzaz();
    }

    @Override // com.google.android.gms.internal.ads.zziw
    protected void zzC() {
        zzad();     // Catch: Throwable -> L6
        zzaD();     // Catch: Throwable -> L6
        this.zzae = null;
        return;
    L6:
        th = move-exception;
        this.zzae = null;
        throw th;
    }

    @Override // com.google.android.gms.internal.ads.zziw
    protected final void zzF(zzan[] r16, long r17, long r19, zzvo r21) throws zzjh {
        if (this.zzaa.zzd != (-9223372036854775807L)) goto L7;
        zzaO(new zztu(-9223372036854775807L, r17, r19));
        return;
    L7:
        if (this.zzk.isEmpty() == false) goto L18;
        long r1 = this.zzV;
        if (r1 == (-9223372036854775807L)) goto L14;
        long r5 = this.zzab;
        if (r5 == (-9223372036854775807L)) goto L18;
        if (r5 < r1) goto L18;
    L14:
        zzaO(new zztu(-9223372036854775807L, r17, r19));
        if (this.zzaa.zzd == (-9223372036854775807L)) goto L20;
        zzap();
        return;
    L20:
        return;
    L18:
        this.zzk.add(new zztu(this.zzV, r17, r19));
    }

    @Override // com.google.android.gms.internal.ads.zziw, com.google.android.gms.internal.ads.zzmn
    public void zzM(float r1, float r2) throws zzjh {
        this.zzp = r2;
        zzaV(this.zzr);
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 10071. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    @Override // com.google.android.gms.internal.ads.zzmn
    public void zzV(long r22, long r24) throws com.google.android.gms.internal.ads.zzjh {
        /*  JADX ERROR: Simple mode code generation failed
            jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x0000: MOVE (r15v0 ?? I:??[OBJECT, ARRAY]) = (r21v0 'this' ?? I:??[OBJECT, ARRAY] A[IMMUTABLE_TYPE, THIS]) A[DECLARE_VAR] in method: com.google.android.gms.internal.ads.zztv.zzV(long, long):void, file: classes3.dex
            	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:310)
            	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:273)
            	at jadx.core.codegen.MethodGen.generateSimpleCode(MethodGen.java:348)
            	at jadx.core.codegen.MethodGen.addSimpleMethodCode(MethodGen.java:316)
            	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:279)
            	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:420)
            	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
            	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:299)
            	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(Unknown Source)
            	at java.base/java.util.ArrayList.forEach(Unknown Source)
            	at java.base/java.util.stream.SortedOps$RefSortingSink.end(Unknown Source)
            	at java.base/java.util.stream.Sink$ChainedReference.end(Unknown Source)
            	at java.base/java.util.stream.ReferencePipeline$7$1FlatMap.end(Unknown Source)
            	at java.base/java.util.stream.AbstractPipeline.copyInto(Unknown Source)
            	at java.base/java.util.stream.AbstractPipeline.wrapAndCopyInto(Unknown Source)
            	at java.base/java.util.stream.ForEachOps$ForEachOp.evaluateSequential(Unknown Source)
            	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.evaluateSequential(Unknown Source)
            	at java.base/java.util.stream.AbstractPipeline.evaluate(Unknown Source)
            	at java.base/java.util.stream.ReferencePipeline.forEach(Unknown Source)
            	at jadx.core.codegen.ClassGen.addInnerClsAndMethods(ClassGen.java:295)
            	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:284)
            	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:268)
            	at jadx.core.codegen.ClassGen.addClassCode(ClassGen.java:160)
            	at jadx.core.codegen.ClassGen.makeClass(ClassGen.java:104)
            	at jadx.core.codegen.CodeGen.wrapCodeGen(CodeGen.java:45)
            	at jadx.core.codegen.CodeGen.generateJavaCode(CodeGen.java:34)
            	at jadx.core.codegen.CodeGen.generate(CodeGen.java:22)
            	at jadx.core.ProcessClass.process(ProcessClass.java:89)
            	at jadx.core.ProcessClass.generateCode(ProcessClass.java:127)
            	at jadx.core.dex.nodes.ClassNode.generateClassCode(ClassNode.java:414)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:402)
            	at jadx.core.dex.nodes.ClassNode.getCode(ClassNode.java:352)
            Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.ArgType.getPrimitiveType()" because "type" is null
            	at jadx.core.codegen.ClassGen.useType(ClassGen.java:564)
            	at jadx.core.codegen.InsnGen.useType(InsnGen.java:269)
            	at jadx.core.codegen.InsnGen.declareVar(InsnGen.java:166)
            	at jadx.core.codegen.InsnGen.declareVar(InsnGen.java:159)
            	at jadx.core.codegen.InsnGen.assignVar(InsnGen.java:152)
            	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:299)
            	... 31 more
            */
        /*
            Method dump skipped, instruction units count: 1007
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zztv.zzV(long, long):void");
    }

    @Override // com.google.android.gms.internal.ads.zzmn
    public boolean zzW() {
        return this.zzY;
    }

    @Override // com.google.android.gms.internal.ads.zzmn
    public boolean zzX() {
        if (this.zzm != null) goto L5;
    L14:
        return false;
    L5:
        if (zzS() == false) goto L7;
        return true;
    L7:
        if (zzaS() == false) goto L9;
        return true;
    L9:
        if (this.zzF == (-9223372036854775807L)) goto L14;
        zzh();
        if (SystemClock.elapsedRealtime() >= this.zzF) goto L14;
        return true;
    }

    @Override // com.google.android.gms.internal.ads.zzmp
    public final int zzY(zzan r4) throws zzjh {
        return zzaa(this.zzd, r4);
    L4:
        e = move-exception;
        throw zzi(e, r4, false, 4002);
    }

    protected float zzZ(float r1, zzan r2, zzan[] r3) {
        throw null;
    }

    @CallSuper
    protected void zzaA(long r4) {
        this.zzab = r4;
    L4:
        if (this.zzk.isEmpty() == true) goto L8;
        if (r4 < ((zztu) this.zzk.peek()).zzb) goto L11;
        zztu r0 = (zztu) this.zzk.poll();
        r0.getClass();
        zzaO(r0);
        zzap();
        goto L4
    L11:
        return;
    }

    protected void zzaB(zzin r1) throws zzjh {
    }

    protected void zzaC(zzan r1) throws zzjh {
    }

    protected final void zzaD() {
        zztm r1 = this.zzq;     // Catch: Throwable -> L10
        if (r1 == null) goto L8;
        r1.zzl();     // Catch: Throwable -> L10
        this.zza.zzb++;     // Catch: Throwable -> L10
        zztp r2 = this.zzx;     // Catch: Throwable -> L10
        r2.getClass();
        zzam(r2.zza);     // Catch: Throwable -> L10
    L8:
        this.zzq = null;
        this.zzo = null;
        this.zzad = null;
        zzaF();
        return;
    L10:
        th = move-exception;
        this.zzq = null;
        this.zzo = null;
        this.zzad = null;
        zzaF();
        throw th;
    }

    @CallSuper
    protected void zzaE() {
        zzaM();
        zzaN();
        this.zzF = -9223372036854775807L;
        this.zzT = false;
        this.zzS = false;
        this.zzC = false;
        this.zzD = false;
        this.zzJ = false;
        this.zzK = false;
        this.zzV = -9223372036854775807L;
        this.zzW = -9223372036854775807L;
        this.zzab = -9223372036854775807L;
        this.zzQ = 0;
        this.zzR = 0;
        this.zzP = this.zzO ? 1 : 0;
    }

    @CallSuper
    protected final void zzaF() {
        zzaE();
        this.zzv = null;
        this.zzx = null;
        this.zzr = null;
        this.zzs = null;
        this.zzt = false;
        this.zzU = false;
        this.zzu = -1.0f;
        this.zzy = 0;
        this.zzz = false;
        this.zzA = false;
        this.zzB = false;
        this.zzE = false;
        this.zzO = false;
        this.zzP = 0;
    }

    protected final boolean zzaG() throws zzjh {
        boolean r0 = zzaH();
        if (r0 == false) goto L5;
        zzaz();
    L5:
        return r0;
    }

    protected final boolean zzaH() {
        if (this.zzq != null) goto L5;
        return false;
    L5:
        int r0 = this.zzR;
        if (r0 != 3) goto L8;
    L30:
        zzaD();
        return true;
    L8:
        if (this.zzz == false) goto L12;
        if (this.zzU == false) goto L30;
    L12:
        if (this.zzA == false) goto L16;
        if (this.zzT == true) goto L30;
    L16:
        if (r0 != 2) goto L28;
        int r1 = zzgd.zza;
        if (r1 < 23) goto L20;
        boolean r4 = true;
    L21:
        zzeq.zzf(r4);
        if (r1 < 23) goto L28;
        zzaP();     // Catch: zzjh -> L25
    L25:
        e = move-exception;
        zzfk.zzg("MediaCodecRenderer", "Failed to update the DRM session, releasing the codec instead.", e);
        zzaD();
        return true;
    L20:
        r4 = false;
    L28:
        zzah();
        return false;
    }

    protected final boolean zzaI() {
        return this.zzL;
    }

    protected final boolean zzaJ(zzan r2) {
        if (this.zzae == null) goto L5;
        return false;
    L5:
        if (zzas(r2) == false) goto L10;
        return true;
    L10:
        return false;
    }

    protected boolean zzaK(zztp r1) {
        return true;
    }

    protected abstract int zzaa(zztx r1, zzan r2) throws zzud;

    protected zziy zzab(zztp r1, zzan r2, zzan r3) {
        throw null;
    }

    @Nullable
    @CallSuper
    protected zziy zzac(zzlj r12) throws zzjh {
        boolean r0 = true;
        this.zzZ = true;
        zzan r4 = r12.zza;
        r4.getClass();
        if (r4.zzn == null) goto L80;
        zzsu r13 = r12.zzb;
        this.zzae = r13;
        this.zzm = r4;
        if (this.zzL == false) goto L8;
        this.zzN = true;
        return null;
    L8:
        zztm r1 = this.zzq;
        if (r1 != null) goto L12;
        this.zzv = null;
        zzaz();
        return null;
    L12:
        zztp r3 = this.zzx;
        r3.getClass();
        zzan r5 = this.zzr;
        r5.getClass();
        zzsu r6 = this.zzad;
        if (r6 != r13) goto L77;
        if (r13 == r6) goto L16;
        boolean r14 = true;
    L17:
        if (r14 == true) goto L19;
    L22:
        boolean r7 = true;
    L23:
        zzeq.zzf(r7);
        zziy r8 = zzab(r3, r5, r4);
        int r9 = r8.zzd;
        int r10 = 2;
        if (r9 == 0) goto L66;
        if (r9 == 1) goto L53;
        if (r9 == 2) goto L36;
        if (zzaV(r4) == false) goto L54;
        this.zzr = r4;
        if (r14 == true) goto L33;
    L67:
        r10 = 0;
    L69:
        if (r8.zzd != 0) goto L71;
    L76:
        return r8;
    L71:
        if (this.zzq != r1) goto L75;
        if (this.zzR != 3) goto L76;
    L75:
        return new zziy(r3.zza, r5, r4, 0, r10);
    L33:
        if (zzaQ() == true) goto L67;
    L54:
        r10 = 16;
        goto L69
    L36:
        if (zzaV(r4) == false) goto L54;
        this.zzO = true;
        this.zzP = 1;
        int r11 = this.zzy;
        if (r11 == 2) goto L47;
        if (r11 == 1) goto L42;
    L46:
        r0 = false;
        goto L47
    L42:
        if (r4.zzs != r5.zzs) goto L46;
        if (r4.zzt != r5.zzt) goto L46;
    L47:
        this.zzC = r0;
        this.zzr = r4;
        if (r14 == false) goto L67;
        if (zzaQ() == true) goto L67;
    L53:
        if (zzaV(r4) == false) goto L54;
        this.zzr = r4;
        if (r14 == false) goto L61;
        if (zzaQ() == true) goto L67;
    L61:
        if (this.zzS == false) goto L67;
        this.zzQ = 1;
        if (this.zzA == false) goto L65;
        this.zzR = 3;
        goto L69
    L65:
        this.zzR = 1;
        goto L67
    L66:
        zzae();
        goto L67
    L19:
        if (zzgd.zza >= 23) goto L22;
        r7 = false;
        goto L23
    L16:
        r14 = false;
        goto L17
    L77:
        zzae();
        return new zziy(r3.zza, r5, r4, 0, TJ.FLAG_FORCESSE3);
    L80:
        throw zzi(new IllegalArgumentException("Sample MIME type is null."), r4, false, 4005);
    }

    protected abstract zztk zzaf(zztp r1, zzan r2, @Nullable MediaCrypto r3, float r4);

    protected abstract List zzag(zztx r1, zzan r2, boolean r3) throws zzud;

    protected void zzaj(zzin r1) throws zzjh {
        throw null;
    }

    protected void zzak(Exception r1) {
        throw null;
    }

    protected void zzal(String r1, zztk r2, long r3, long r5) {
        throw null;
    }

    protected void zzam(String r1) {
        throw null;
    }

    protected void zzan(zzan r1, @Nullable MediaFormat r2) throws zzjh {
        throw null;
    }

    protected void zzap() {
    }

    protected void zzaq() throws zzjh {
    }

    protected abstract boolean zzar(long r1, long r3, @Nullable zztm r5, @Nullable ByteBuffer r6, int r7, int r8, int r9, long r10, boolean r12, boolean r13, zzan r14) throws zzjh;

    protected boolean zzas(zzan r1) {
        return false;
    }

    protected int zzat(zzin r1) {
        return 0;
    }

    protected final long zzau() {
        return this.zzaa.zzd;
    }

    protected final long zzav() {
        return this.zzaa.zzc;
    }

    @Nullable
    protected final zztm zzaw() {
        return this.zzq;
    }

    protected zzto zzax(Throwable r2, @Nullable zztp r3) {
        return new zzto(r2, r3);
    }

    @Nullable
    protected final zztp zzay() {
        return this.zzx;
    }

    protected final void zzaz() throws zzjh {
        if (this.zzq == null) goto L5;
        return;
    L5:
        if (this.zzL == true) goto L93;
        zzan r0 = this.zzm;
        if (r0 != null) goto L10;
        return;
    L10:
        if (zzaJ(r0) == false) goto L21;
        zzad();
        String r1 = r0.zzn;
        if ("audio/mp4a-latm".equals(r1) == false) goto L14;
    L18:
        this.zzi.zzn(32);
    L19:
        this.zzL = true;
        return;
    L14:
        if ("audio/mpeg".equals(r1) == true) goto L18;
        if ("audio/opus".equals(r1) == true) goto L18;
        this.zzi.zzn(1);
        goto L19
    L21:
        zzsu r2 = this.zzae;
        this.zzad = r2;
        if (r2 == null) goto L79;
        zzeq.zzf(true);
        zzsu r3 = this.zzad;
        boolean r4 = zzsv.zza;
        r3.zza();
    L79:
    L73:
        e = move-exception;
        throw zzi(e, r0, false, 4001);
    L26:
        if (this.zzad == null) goto L28;
        zzeq.zzb(r0.zzn);     // Catch: zztt -> L73
    L28:
        zzan r5 = this.zzm;     // Catch: zztt -> L73
        r5.getClass();
        if (this.zzv != null) goto L42;
        List r6 = zzag(this.zzd, r5, false);     // Catch: zzud -> L38 zztt -> L73
        r6.isEmpty();     // Catch: zzud -> L38 zztt -> L73
        this.zzv = new ArrayDeque();     // Catch: zzud -> L38 zztt -> L73
        if (r6.isEmpty() == true) goto L36;
        this.zzv.add((zztp) r6.get(0));     // Catch: zzud -> L38 zztt -> L73
    L36:
        this.zzw = null;     // Catch: zzud -> L38 zztt -> L73
    L38:
        e = move-exception;
        throw new zztt(r5, e, false, -49998);     // Catch: zztt -> L73
    L42:
        if (this.zzv.isEmpty() == true) goto L72;
        ArrayDeque r7 = this.zzv;     // Catch: zztt -> L73
        r7.getClass();
        zztp r8 = (zztp) r7.peekFirst();     // Catch: zztt -> L73
    L47:
        if (this.zzq != null) goto L69;
        zztp r9 = (zztp) r7.peekFirst();     // Catch: zztt -> L73
        r9.getClass();
        if (zzaK(r9) == false) goto L95;
        zzai(r9, null);     // Catch: Exception -> L54
    L54:
        e = move-exception;
        if (r9 != r8) goto L58;
        zzfk.zzf("MediaCodecRenderer", "Preferred decoder instantiation failed. Sleeping for 50ms then retrying.");     // Catch: Exception -> L59
        Thread.sleep(50);     // Catch: Exception -> L59
        zzai(r9, null);     // Catch: Exception -> L59
    L59:
        e = move-exception;
        zzfk.zzg("MediaCodecRenderer", "Failed to initialize decoder: ".concat(r9.zza), e);     // Catch: zztt -> L73
        r7.removeFirst();     // Catch: zztt -> L73
        zztt r10 = new zztt(r5, e, false, r9);     // Catch: zztt -> L73
        zzak(r10);     // Catch: zztt -> L73
        zztt r11 = this.zzw;     // Catch: zztt -> L73
        if (r11 != null) goto L63;
        this.zzw = r10;     // Catch: zztt -> L73
    L65:
        if (r7.isEmpty() == false) goto L47;
        throw this.zzw;     // Catch: zztt -> L73
    L63:
        this.zzw = zztt.zza(r11, r10);     // Catch: zztt -> L73
        goto L65
    L58:
        throw e;     // Catch: Exception -> L59
    L95:
        return;
    L69:
        this.zzv = null;     // Catch: zztt -> L73
        return;
    L72:
        throw new zztt(r5, null, false, -49999);     // Catch: zztt -> L73
    }

    @Override // com.google.android.gms.internal.ads.zziw, com.google.android.gms.internal.ads.zzmp
    public final int zze() {
        return 8;
    }

    @Override // com.google.android.gms.internal.ads.zziw
    protected void zzw() {
        this.zzm = null;
        zzaO(zztu.zza);
        this.zzk.clear();
        zzaH();
    }

    @Override // com.google.android.gms.internal.ads.zziw
    protected void zzx(boolean r1, boolean r2) throws zzjh {
        this.zza = new zzix();
    }

    @Override // com.google.android.gms.internal.ads.zziw
    protected void zzz(long r1, boolean r3) throws zzjh {
        this.zzX = false;
        this.zzY = false;
        if (this.zzL == false) goto L5;
        this.zzi.zzb();
        this.zzh.zzb();
        this.zzM = false;
        this.zzl.zzb();
    L6:
        zzga r2 = this.zzaa.zze;
        if (r2.zza() <= 0) goto L9;
        this.zzZ = true;
    L9:
        r2.zze();
        this.zzk.clear();
        return;
    L5:
        zzaG();
        goto L6
    }
}
