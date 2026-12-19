package com.google.android.gms.internal.ads;

import android.graphics.Point;
import android.media.MediaCodecInfo;
import android.util.Pair;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.VisibleForTesting;
import okio.Segment;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes3.dex */
public final class zztp {
    public final String zza;
    public final String zzb;
    public final String zzc;

    @Nullable
    public final MediaCodecInfo.CodecCapabilities zzd;
    public final boolean zze;
    public final boolean zzf;
    public final boolean zzg;
    private final boolean zzh;

    @VisibleForTesting
    zztp(String r1, String r2, String r3, @Nullable MediaCodecInfo.CodecCapabilities r4, boolean r5, boolean r6, boolean r7, boolean r8, boolean r9, boolean r10) {
        r1.getClass();
        this.zza = r1;
        this.zzb = r2;
        this.zzc = r3;
        this.zzd = r4;
        this.zzg = r5;
        this.zze = r8;
        this.zzf = r10;
        this.zzh = zzcg.zzh(r2);
    }

    public static zztp zzc(String r12, String r13, String r14, @Nullable MediaCodecInfo.CodecCapabilities r15, boolean r16, boolean r17, boolean r18, boolean r19, boolean r20) {
        if (r15 != null) goto L5;
    L18:
        boolean r8 = false;
    L19:
        if (r15 == null) goto L23;
        int r3 = zzgd.zza;
        if (r15.isFeatureSupported("tunneled-playback") == false) goto L23;
        boolean r9 = true;
    L24:
        if (r20 == true) goto L30;
        if (r15 == null) goto L29;
        int r4 = zzgd.zza;
        if (r15.isFeatureSupported("secure-playback") == true) goto L30;
    L29:
        boolean r10 = false;
    L32:
        return new zztp(r12, r13, r14, r15, r16, r17, r18, r8, r9, r10);
    L30:
        r10 = true;
    L23:
        r9 = false;
        goto L24
    L5:
        if (r15.isFeatureSupported("adaptive-playback") == false) goto L18;
        if (zzgd.zza > 22) goto L17;
        String r5 = zzgd.zzd;
        if ("ODROID-XU3".equals(r5) == true) goto L13;
        if ("Nexus 10".equals(r5) == false) goto L17;
    L13:
        if ("OMX.Exynos.AVC.Decoder".equals(r12) == true) goto L18;
        if ("OMX.Exynos.AVC.Decoder.secure".equals(r12) == true) goto L18;
    L17:
        r8 = true;
        goto L19
    }

    @RequiresApi
    private static Point zzi(MediaCodecInfo.VideoCapabilities r3, int r4, int r5) {
        int r0 = r3.getWidthAlignment();
        int r6 = r3.getHeightAlignment();
        int r2 = zzgd.zza;
        return new Point((((r4 + r0) - 1) / r0) * r0, (((r5 + r6) - 1) / r6) * r6);
    }

    private final void zzj(String r4) {
        zzfk.zzb("MediaCodecInfo", "NoSupport [" + r4 + "] [" + this.zza + ", " + this.zzb + "] [" + zzgd.zze + "]");
    }

    @RequiresApi
    private static boolean zzk(MediaCodecInfo.VideoCapabilities r3, int r4, int r5, double r6) {
        Point r7 = zzi(r3, r4, r5);
        int r8 = r7.x;
        int r9 = r7.y;
        if (r6 == (-1.0d)) goto L10;
        if (r6 < 1.0d) goto L10;
        return r3.areSizeAndRateSupported(r8, r9, Math.floor(r6));
    L10:
        return r3.isSizeSupported(r8, r9);
    }

    private final boolean zzl(zzan r12, boolean r13) {
        Pair r0 = zzuj.zza(r12);
        if (r0 == null) goto L76;
        int r2 = ((Integer) r0.first).intValue();
        int r1 = ((Integer) r0.second).intValue();
        int r4 = 8;
        if ("video/dolby-vision".equals(r12.zzn) == false) goto L14;
        if ("video/avc".equals(this.zzb) == false) goto L11;
        r1 = 0;
        r2 = 8;
        goto L14
    L11:
        if ("video/hevc".equals(this.zzb) == false) goto L14;
        r1 = 0;
        r2 = 2;
    L14:
        if (this.zzh == true) goto L17;
        if (r2 != 42) goto L76;
        r2 = 42;
    L17:
        MediaCodecInfo.CodecProfileLevel[] r3 = zzh();
        if (zzgd.zza <= 23) goto L20;
    L61:
        int r5 = r3.length;
        int r8 = 0;
    L62:
        if (r8 >= r5) goto L78;
        MediaCodecInfo.CodecProfileLevel r9 = r3[r8];
        if (r9.profile != r2) goto L77;
        if (r9.level >= r1) goto L69;
        if (r13 == true) goto L77;
    L69:
        if ("video/hevc".equals(this.zzb) == false) goto L76;
        if (r2 != 2) goto L76;
        String r10 = zzgd.zzb;
        if ("sailfish".equals(r10) == true) goto L77;
        if ("marlin".equals(r10) == false) goto L76;
    L77:
        r8 = r8 + 1;
        goto L62
    L78:
        zzj("codec.profileLevel, " + r12.zzk + ", " + this.zzc);
        return false;
    L20:
        if ("video/x-vnd.on2.vp9".equals(this.zzb) == false) goto L61;
        if (r3.length != 0) goto L61;
        MediaCodecInfo.CodecCapabilities r6 = this.zzd;
        if (r6 == null) goto L28;
        MediaCodecInfo.VideoCapabilities r7 = r6.getVideoCapabilities();
        if (r7 == null) goto L28;
        int r11 = ((Integer) r7.getBitrateRange().getUpper()).intValue();
    L30:
        if (r11 < 180000000) goto L33;
        r4 = Segment.SHARE_MINIMUM;
    L60:
        MediaCodecInfo.CodecProfileLevel r14 = new MediaCodecInfo.CodecProfileLevel();
        r14.profile = 1;
        r14.level = r4;
        r3 = new MediaCodecInfo.CodecProfileLevel[]{r14};
        goto L61
    L33:
        if (r11 < 120000000) goto L36;
        r4 = 512;
        goto L60
    L36:
        if (r11 < 60000000) goto L39;
        r4 = 256;
        goto L60
    L39:
        if (r11 < 30000000) goto L42;
        r4 = TJ.FLAG_FORCESSE3;
        goto L60
    L42:
        if (r11 < 18000000) goto L45;
        r4 = 64;
        goto L60
    L45:
        if (r11 < 12000000) goto L48;
        r4 = 32;
        goto L60
    L48:
        if (r11 < 7200000) goto L51;
        r4 = 16;
        goto L60
    L51:
        if (r11 >= 3600000) goto L60;
        if (r11 < 1800000) goto L57;
        r4 = 4;
        goto L60
    L57:
        if (r11 < 800000) goto L59;
        r4 = 2;
        goto L60
    L59:
        r4 = 1;
    L28:
        r11 = 0;
    L76:
        return true;
    }

    private final boolean zzm(zzan r3) {
        if (this.zzb.equals(r3.zzn) == false) goto L5;
        return true;
    L5:
        if (this.zzb.equals(zzuj.zzc(r3)) == true) goto L11;
        return false;
    L11:
        return true;
    }

    public final String toString() {
        return this.zza;
    }

    @Nullable
    @RequiresApi
    public final Point zza(int r2, int r3) {
        MediaCodecInfo.CodecCapabilities r0 = this.zzd;
        if (r0 == null) goto L11;
        MediaCodecInfo.VideoCapabilities r1 = r0.getVideoCapabilities();
        if (r1 != null) goto L8;
        return null;
    L8:
        return zzi(r1, r2, r3);
    L11:
        return null;
    }

    public final zziy zzb(zzan r14, zzan r15) {
        if (true == zzgd.zzG(r14.zzn, r15.zzn)) goto L5;
        int r0 = 8;
    L7:
        if (this.zzh == false) goto L41;
        if (r14.zzv == r15.zzv) goto L12;
        r0 = r0 | Segment.SHARE_MINIMUM;
    L12:
        if (this.zze == true) goto L19;
        if (r14.zzs == r15.zzs) goto L16;
    L17:
        r0 = r0 | 512;
        goto L19
    L16:
        if (r14.zzt != r15.zzt) goto L17;
    L19:
        if (zzt.zzg(r14.zzz) == false) goto L23;
        if (zzt.zzg(r15.zzz) == false) goto L23;
    L25:
        String r2 = this.zza;
        if (zzgd.zzd.startsWith("SM-T230") == true) goto L28;
    L32:
        if (r0 != 0) goto L39;
        String r3 = this.zza;
        if (true == r14.zzd(r15)) goto L36;
        int r6 = 2;
    L38:
        return new zziy(r3, r14, r15, r6, 0);
    L36:
        r6 = 3;
    L39:
        int r12 = r0;
        return new zziy(this.zza, r14, r15, 0, r12);
    L28:
        if ("OMX.MARVELL.VIDEO.HW.CODA7542DECODER".equals(r2) == false) goto L32;
        if (r14.zzd(r15) == true) goto L32;
        r0 = r0 | 2;
    L23:
        if (zzgd.zzG(r14.zzz, r15.zzz) == true) goto L25;
        r0 = r0 | 2048;
        goto L25
    L41:
        if (r14.zzA == r15.zzA) goto L44;
        r0 = r0 | 4096;
    L44:
        if (r14.zzB == r15.zzB) goto L47;
        r0 = r0 | Segment.SIZE;
    L47:
        if (r14.zzC == r15.zzC) goto L49;
        r0 = r0 | 16384;
    L49:
        if (r0 != 0) goto L62;
        if ("audio/mp4a-latm".equals(this.zzb) == false) goto L62;
        Pair r1 = zzuj.zza(r14);
        Pair r4 = zzuj.zza(r15);
        if (r1 == null) goto L62;
        if (r4 == null) goto L62;
        int r5 = ((Integer) r1.first).intValue();
        int r7 = ((Integer) r4.first).intValue();
        if (r5 != 42) goto L62;
        if (r7 != 42) goto L62;
        return new zziy(this.zza, r14, r15, 3, 0);
    L62:
        if (r14.zzd(r15) == true) goto L65;
        r0 = r0 | 32;
    L65:
        if ("audio/opus".equals(this.zzb) == false) goto L67;
        r0 = r0 | 2;
    L67:
        if (r0 != 0) goto L39;
        return new zziy(this.zza, r14, r15, 1, 0);
    L5:
        r0 = 0;
        goto L7
    }

    public final boolean zzd(zzan r3) {
        if (zzm(r3) == true) goto L5;
    L8:
        return false;
    L5:
        if (zzl(r3, false) == false) goto L8;
        return true;
    }

    public final boolean zze(zzan r8) throws zzud {
        if (zzm(r8) == true) goto L6;
        return false;
    L6:
        if (zzl(r8, true) == true) goto L9;
        return false;
    L9:
        if (this.zzh == false) goto L18;
        int r1 = r8.zzs;
        if (r1 <= 0) goto L17;
        int r2 = r8.zzt;
        if (r2 <= 0) goto L17;
        int r0 = zzgd.zza;
        return zzg(r1, r2, r8.zzu);
    L17:
        return true;
    L18:
        int r3 = zzgd.zza;
        int r4 = r8.zzB;
        if (r4 == (-1)) goto L30;
        MediaCodecInfo.CodecCapabilities r5 = this.zzd;
        if (r5 != null) goto L24;
        String r9 = "sampleRate.caps";
    L23:
        zzj(r9);
        return false;
    L24:
        MediaCodecInfo.AudioCapabilities r6 = r5.getAudioCapabilities();
        if (r6 != null) goto L28;
        r9 = "sampleRate.aCaps";
        goto L23
    L28:
        if (r6.isSampleRateSupported(r4) == true) goto L30;
        r9 = "sampleRate.support, " + r4;
    L30:
        int r10 = r8.zzA;
        if (r10 == (-1)) goto L79;
        MediaCodecInfo.CodecCapabilities r7 = this.zzd;
        if (r7 != null) goto L36;
        String r11 = "channelCount.caps";
    L35:
        zzj(r11);
        return false;
    L36:
        MediaCodecInfo.AudioCapabilities r12 = r7.getAudioCapabilities();
        if (r12 != null) goto L39;
        r11 = "channelCount.aCaps";
        goto L35
    L39:
        String r13 = this.zza;
        String r14 = this.zzb;
        int r15 = r12.getMaxInputChannelCount();
        if (r15 <= 1) goto L42;
    L76:
        if (r15 >= r10) goto L79;
        r11 = "channelCount.support, " + r10;
        goto L35
    L42:
        if (zzgd.zza < 26) goto L46;
        if (r15 > 0) goto L76;
    L46:
        if ("audio/mpeg".equals(r14) == true) goto L76;
        if ("audio/3gpp".equals(r14) == true) goto L76;
        if ("audio/amr-wb".equals(r14) == true) goto L76;
        if ("audio/mp4a-latm".equals(r14) == true) goto L76;
        if ("audio/vorbis".equals(r14) == true) goto L76;
        if ("audio/opus".equals(r14) == true) goto L76;
        if ("audio/raw".equals(r14) == true) goto L76;
        if ("audio/flac".equals(r14) == true) goto L76;
        if ("audio/g711-alaw".equals(r14) == true) goto L76;
        if ("audio/g711-mlaw".equals(r14) == true) goto L76;
        if ("audio/gsm".equals(r14) == true) goto L76;
        if ("audio/ac3".equals(r14) == false) goto L72;
        int r16 = 6;
    L75:
        zzfk.zzf("MediaCodecInfo", "AssumedMaxChannelAdjustment: " + r13 + ", [" + r15 + " to " + r16 + "]");
        r15 = r16;
        goto L76
    L72:
        if ("audio/eac3".equals(r14) == false) goto L74;
        r16 = 16;
        goto L75
    L74:
        r16 = 30;
    L79:
        return true;
    }

    public final boolean zzf(zzan r2) {
        if (this.zzh == true) goto L5;
        Pair r3 = zzuj.zza(r2);
        if (r3 != null) goto L9;
        return false;
    L9:
        if (((Integer) r3.first).intValue() != 42) goto L14;
        return true;
    L14:
        return false;
    L5:
        return this.zze;
    }

    @RequiresApi
    public final boolean zzg(int r8, int r9, double r10) {
        MediaCodecInfo.CodecCapabilities r0 = this.zzd;
        if (r0 != null) goto L7;
        String r11 = "sizeAndRate.caps";
    L5:
        zzj(r11);
        return false;
    L7:
        MediaCodecInfo.VideoCapabilities r1 = r0.getVideoCapabilities();
        if (r1 != null) goto L11;
        r11 = "sizeAndRate.vCaps";
        goto L5
    L11:
        if (zzgd.zza < 29) goto L20;
        int r2 = zztr.zza(r1, r8, r9, r10);
        if (r2 == 2) goto L31;
        if (r2 != 1) goto L20;
        StringBuilder r3 = new StringBuilder();
        String r4 = "sizeAndRate.cover, ";
    L18:
        r3.append(r4);
        r3.append(r8);
        r3.append("x");
        r3.append(r9);
        r3.append("@");
        r3.append(r10);
        r11 = r3.toString();
    L31:
        return true;
    L20:
        if (zzk(r1, r8, r9, r10) == true) goto L31;
        if (r8 < r9) goto L23;
    L30:
        r3 = new StringBuilder();
        r4 = "sizeAndRate.support, ";
        goto L18
    L23:
        if ("OMX.MTK.VIDEO.DECODER.HEVC".equals(this.zza) == false) goto L27;
        if ("mcv5a".equals(zzgd.zzb) == true) goto L30;
    L27:
        if (zzk(r1, r9, r8, r10) == false) goto L30;
        zzfk.zzb("MediaCodecInfo", "AssumedSupport [" + ("sizeAndRate.rotated, " + r8 + "x" + r9 + "@" + r10) + "] [" + this.zza + ", " + this.zzb + "] [" + zzgd.zze + "]");
        goto L31
    }

    public final MediaCodecInfo.CodecProfileLevel[] zzh() {
        MediaCodecInfo.CodecCapabilities r0 = this.zzd;
        if (r0 == null) goto L7;
        MediaCodecInfo.CodecProfileLevel[] r1 = r0.profileLevels;
        if (r1 == null) goto L7;
        return r1;
    L7:
        return new MediaCodecInfo.CodecProfileLevel[0];
    }
}
