package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import com.huawei.hms.support.api.entity.core.JosStatusCodes;
import com.inmobi.commons.core.configs.AdConfig;
import java.math.RoundingMode;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicInteger;
import okio.Segment;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes3.dex */
public final class zzadr {
    public static final /* synthetic */ int zza = 0;
    private static final int[] zzb = null;
    private static final int[] zzc = null;
    private static final int[] zzd = null;
    private static final int[] zze = null;
    private static final int[] zzf = null;
    private static final int[] zzg = null;
    private static final int[] zzh = null;
    private static final int[] zzi = null;
    private static final int[] zzj = null;

    static {
        zzb = new int[]{1, 2, 2, 2, 2, 3, 3, 4, 4, 5, 6, 6, 6, 7, 8, 8};
        zzc = new int[]{-1, JosStatusCodes.RTN_CODE_COMMON_ERROR, 16000, 32000, -1, -1, 11025, 22050, 44100, -1, -1, 12000, 24000, 48000, -1, -1};
        zzd = new int[]{64, 112, TJ.FLAG_FORCESSE3, 192, 224, 256, 384, 448, 512, 640, 768, 896, Segment.SHARE_MINIMUM, 1152, 1280, 1536, 1920, 2048, 2304, 2560, 2688, 2816, 2823, 2944, 3072, 3840, 4096, 6144, 7680};
        zze = new int[]{JosStatusCodes.RTN_CODE_COMMON_ERROR, 16000, 32000, 64000, 128000, 22050, 44100, 88200, 176400, 352800, 12000, 24000, 48000, 96000, 192000, 384000};
        zzf = new int[]{5, 8, 10, 12};
        zzg = new int[]{6, 9, 12, 15};
        zzh = new int[]{2, 4, 6, 8};
        zzi = new int[]{9, 11, 13, 16};
        zzj = new int[]{5, 8, 10, 12};
    }

    public static int zza(byte[] r2) {
        zzft r3 = zzg(r2);
        r3.zzm(42);
        if (true == r3.zzo()) goto L5;
        int r0 = 8;
    L7:
        return r3.zzd(r0) + 1;
    L5:
        r0 = 12;
        goto L7
    }

    public static int zzb(byte[] r2) {
        zzft r3 = zzg(r2);
        r3.zzm(32);
        return zzf(r3, zzj, true) + 1;
    }

    public static zzan zzc(byte[] r4, @Nullable String r5, @Nullable String r6, int r7, @Nullable zzae r8) {
        zzft r9 = zzg(r4);
        r9.zzm(60);
        int r10 = r9.zzd(6);
        int r11 = zzb[r10];
        int r0 = r9.zzd(4);
        int r1 = zzc[r0];
        int r2 = r9.zzd(5);
        if (r2 < 29) goto L5;
        int r3 = -1;
    L6:
        r9.zzm(10);
        if (r9.zzd(2) <= 0) goto L9;
        int r12 = 1;
    L10:
        int r13 = r11 + r12;
        zzal r14 = new zzal();
        r14.zzK(r5);
        r14.zzX("audio/vnd.dts");
        r14.zzx(r3);
        r14.zzy(r13);
        r14.zzY(r1);
        r14.zzE(null);
        r14.zzO(r6);
        r14.zzV(r7);
        return r14.zzad();
    L9:
        r12 = 0;
        goto L10
    L5:
        r3 = (zzd[r2] * 1000) / 2;
        goto L6
    }

    public static zzadq zzd(byte[] r17) throws zzch {
        zzft r0 = zzg(r17);
        r0.zzm(40);
        int r2 = r0.zzd(2);
        boolean r3 = r0.zzo();
        if (true == r3) goto L5;
        int r5 = 16;
    L7:
        if (true == r3) goto L9;
        int r4 = 8;
    L10:
        r0.zzm(r4);
        int r12 = r0.zzd(r5) + 1;
        boolean r6 = r0.zzo();
        int r9 = 0;
        if (r6 == false) goto L32;
        int r10 = r0.zzd(2);
        int r13 = r0.zzd(3) + 1;
        if (r0.zzo() == false) goto L15;
        r0.zzm(36);
    L15:
        int r14 = r0.zzd(3) + 1;
        int r11 = r0.zzd(3) + 1;
        if (r14 != 1) goto L31;
        if (r11 != 1) goto L31;
        int r7 = r2 + 1;
        int r15 = r0.zzd(r7);
        int r16 = 0;
    L19:
        if (r16 >= r7) goto L24;
        if (((r15 >> r16) & 1) != 1) goto L23;
        r0.zzm(8);
    L23:
        r16 = r16 + 1;
        goto L19
    L24:
        int r18 = r13 * 512;
        if (r0.zzo() == false) goto L29;
        r0.zzm(2);
        int r8 = (r0.zzd(2) + 1) << 2;
        int r19 = r0.zzd(2) + 1;
    L27:
        if (r9 >= r19) goto L29;
        r0.zzm(r8);
        r9 = r9 + 1;
    L29:
        r9 = r18;
    L33:
        r0.zzm(r5);
        r0.zzm(12);
        if (r6 == true) goto L36;
        int r1 = -1;
        int r110 = -2147483647;
    L46:
        if (r6 == false) goto L56;
        if (r10 == 0) goto L54;
        if (r10 == 1) goto L53;
        if (r10 != 2) goto L52;
        int r20 = 48000;
    L55:
        long r21 = zzgd.zzt(r9, 1000000, r20, RoundingMode.FLOOR);
    L58:
        return new zzadq("audio/vnd.dts.hd;profile=lbr", r1, r110, r12, r21, 0, null);
    L52:
        throw zzch.zza("Unsupported reference clock code in DTS HD header: " + r10, null);
    L53:
        r20 = 44100;
        goto L55
    L54:
        r20 = 32000;
        goto L55
    L56:
        r21 = -9223372036854775807L;
        goto L58
    L36:
        if (r0.zzo() == false) goto L39;
        r0.zzm(4);
    L39:
        if (r0.zzo() == false) goto L42;
        r0.zzm(24);
    L42:
        if (r0.zzo() == false) goto L44;
        r0.zzn(r0.zzd(10) + 1);
    L44:
        r0.zzm(5);
        int r22 = zze[r0.zzd(4)];
        r1 = r0.zzd(8) + 1;
        r110 = r22;
    L31:
        throw zzch.zzc("Multiple audio presentations or assets not supported");
    L32:
        r10 = -1;
        goto L33
    L9:
        r4 = 12;
        goto L10
    L5:
        r5 = 20;
        goto L7
    }

    public static zzadq zze(byte[] r17, AtomicInteger r18) throws zzch {
        zzft r1 = zzg(r17);
        int r2 = r1.zzd(32);
        int r3 = zzf(r1, zzf, true) + 1;
        if (r2 != 1078008818) goto L5;
        char r4 = 1;
    L6:
        if (r4 != 0) goto L8;
        long r13 = -9223372036854775807L;
        int r11 = -2147483647;
    L38:
        char r0 = 0;
        int r6 = 0;
    L39:
        if (r0 >= r4) goto L41;
        r6 = r6 + zzf(r1, zzg, true);
        r0 = 1;
        goto L39
    L41:
        int r5 = 0;
    L42:
        if (r5 > 0) goto L52;
        if (r4 == 0) goto L47;
        r18.set(zzf(r1, zzh, true));
    L47:
        if (r18.get() == 0) goto L49;
        int r7 = zzf(r1, zzi, true);
    L50:
        r6 = r6 + r7;
        r5 = r5 + 1;
        goto L42
    L49:
        r7 = 0;
        goto L50
    L52:
        return new zzadq("audio/vnd.dts.uhd;profile=p2", 2, r11, r3 + r6, r13, 0, null);
    L8:
        if (r1.zzo() == false) goto L36;
        int r8 = r3 - 2;
        int r9 = r17[r8] << 8;
        int r10 = r17[r3 - 1] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        if ((((char) r9) | r10) != zzgd.zzd(r17, 0, r8, 65535)) goto L34;
        int r12 = r1.zzd(2);
        if (r12 == 0) goto L19;
        if (r12 == 1) goto L18;
        if (r12 != 2) goto L17;
        int r14 = 384;
    L20:
        int r15 = r1.zzd(3) + 1;
        int r16 = r1.zzd(2);
        if (r16 == 0) goto L28;
        if (r16 == 1) goto L27;
        if (r16 != 2) goto L26;
        int r19 = 48000;
    L30:
        if (r1.zzo() == false) goto L32;
        r1.zzm(36);
    L32:
        r11 = (1 << r1.zzd(2)) * r19;
        r13 = zzgd.zzt(r14 * r15, 1000000, r19, RoundingMode.FLOOR);
        goto L38
    L26:
        throw zzch.zza("Unsupported clock rate index in DTS UHD header: " + r16, null);
    L27:
        r19 = 44100;
        goto L30
    L28:
        r19 = 32000;
        goto L30
    L17:
        throw zzch.zza("Unsupported base duration index in DTS UHD header: " + r12, null);
    L18:
        r14 = 480;
        goto L20
    L19:
        r14 = 512;
        goto L20
    L34:
        throw zzch.zza("CRC check failed", null);
    L36:
        throw zzch.zzc("Only supports full channel mask-based audio presentation");
    L5:
        r4 = 0;
        goto L6
    }

    private static int zzf(zzft r4, int[] r5, boolean r6) {
        int r7 = 0;
        int r0 = 0;
        int r1 = 0;
    L4:
        if (r0 >= 3) goto L8;
        if (r4.zzo() == false) goto L8;
        r1 = r1 + 1;
        r0 = r0 + 1;
    L8:
        int r2 = 0;
    L9:
        if (r7 >= r1) goto L12;
        r2 = r2 + (1 << r5[r7]);
        r7 = r7 + 1;
        goto L9
    L12:
        return r2 + r4.zzd(r5[r1]);
    }

    private static zzft zzg(byte[] r6) {
        byte r1 = r6[0];
        if (r1 == 127) goto L33;
        if (r1 == 100) goto L33;
        if (r1 == 64) goto L33;
        if (r1 == 113) goto L33;
        byte[] r7 = Arrays.copyOf(r6, r6.length);
        byte r2 = r7[0];
        if (r2 == (-2)) goto L20;
        if (r2 == (-1)) goto L20;
        if (r2 == 37) goto L20;
        if (r2 == (-14)) goto L20;
        if (r2 == (-24)) goto L20;
    L24:
        int r3 = r7.length;
        zzft r4 = new zzft(r7, r3);
        if (r7[0] != 31) goto L30;
        zzft r0 = new zzft(r7, r3);
    L28:
        if (r0.zza() < 16) goto L30;
        r0.zzm(2);
        r4.zzf(r0.zzd(14), 14);
    L30:
        r4.zzj(r7, r7.length);
        return r4;
    L20:
        int r5 = 0;
    L22:
        if (r5 >= (r7.length - 1)) goto L24;
        byte r8 = r7[r5];
        int r9 = r5 + 1;
        r7[r5] = r7[r9];
        r7[r9] = r8;
        r5 = r5 + 2;
    L33:
        return new zzft(r6, r6.length);
    }
}
