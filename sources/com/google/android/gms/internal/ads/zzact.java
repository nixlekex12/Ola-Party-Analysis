package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import com.google.android.gms.location.LocationRequest;
import com.inmobi.commons.core.configs.AdConfig;
import java.nio.ByteBuffer;
import okio.Utf8;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes3.dex */
public final class zzact {
    public static final /* synthetic */ int zza = 0;
    private static final int[] zzb = null;
    private static final int[] zzc = null;
    private static final int[] zzd = null;
    private static final int[] zze = null;
    private static final int[] zzf = null;
    private static final int[] zzg = null;

    static {
        zzb = new int[]{1, 2, 3, 6};
        zzc = new int[]{48000, 44100, 32000};
        zzd = new int[]{24000, 22050, 16000};
        zze = new int[]{2, 1, 2, 3, 3, 4, 4, 5};
        zzf = new int[]{32, 40, 48, 56, 64, 80, 96, 112, TJ.FLAG_FORCESSE3, 160, 192, 224, 256, 320, 384, 448, 512, 576, 640};
        zzg = new int[]{69, 87, LocationRequest.PRIORITY_LOW_POWER, 121, 139, 174, 208, 243, 278, 348, 417, 487, 557, 696, 835, 975, 1114, 1253, 1393};
    }

    public static int zza(ByteBuffer r3) {
        int r1 = 3;
        if (((r3.get(r3.position() + 5) & 248) >> 3) > 10) goto L5;
        return 1536;
    L5:
        if (((r3.get(r3.position() + 4) & 192) >> 6) == 3) goto L9;
        r1 = (r3.get(r3.position() + 4) & 48) >> 4;
    L9:
        return zzb[r1] * 256;
    }

    public static int zzb(byte[] r4) {
        if (r4.length >= 6) goto L7;
        return -1;
    L7:
        if (((r4[5] & 248) >> 3) <= 10) goto L10;
        int r0 = r4[2] & 7;
        int r5 = r4[3] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        int r6 = (r5 | (r0 << 8)) + 1;
        return r6 + r6;
    L10:
        byte r7 = r4[4];
        return zzf((r7 & 192) >> 6, r7 & Utf8.REPLACEMENT_BYTE);
    }

    public static zzan zzc(zzfu r5, String r6, String r7, @Nullable zzae r8) {
        zzft r0 = new zzft();
        r0.zzi(r5);
        int r1 = r0.zzd(2);
        int r2 = zzc[r1];
        r0.zzm(8);
        int r3 = zze[r0.zzd(3)];
        if (r0.zzd(1) == 0) goto L5;
        r3 = r3 + 1;
    L5:
        int r4 = r0.zzd(5);
        int r9 = zzf[r4] * 1000;
        r0.zze();
        r5.zzK(r0.zzb());
        zzal r10 = new zzal();
        r10.zzK(r6);
        r10.zzX("audio/ac3");
        r10.zzy(r3);
        r10.zzY(r2);
        r10.zzE(r8);
        r10.zzO(r7);
        r10.zzx(r9);
        r10.zzS(r9);
        return r10.zzad();
    }

    public static zzan zzd(zzfu r7, String r8, String r9, @Nullable zzae r10) {
        zzft r0 = new zzft();
        r0.zzi(r7);
        int r1 = r0.zzd(13) * 1000;
        r0.zzm(3);
        int r3 = r0.zzd(2);
        int r4 = zzc[r3];
        r0.zzm(10);
        int r5 = zze[r0.zzd(3)];
        if (r0.zzd(1) == 0) goto L5;
        r5 = r5 + 1;
    L5:
        r0.zzm(3);
        int r2 = r0.zzd(4);
        r0.zzm(1);
        if (r2 <= 0) goto L12;
        r0.zzm(6);
        if (r0.zzd(1) == 0) goto L10;
        r5 = r5 + 2;
    L10:
        r0.zzm(1);
    L12:
        if (r0.zza() <= 7) goto L16;
        r0.zzm(7);
        if (r0.zzd(1) == 0) goto L16;
        String r6 = "audio/eac3-joc";
    L17:
        r0.zze();
        r7.zzK(r0.zzb());
        zzal r11 = new zzal();
        r11.zzK(r8);
        r11.zzX(r6);
        r11.zzy(r5);
        r11.zzY(r4);
        r11.zzE(r10);
        r11.zzO(r9);
        r11.zzS(r1);
        return r11.zzad();
    L16:
        r6 = "audio/eac3";
        goto L17
    }

    public static zzacs zze(zzft r30) {
        int r1 = r30.zzc();
        r30.zzm(40);
        int r3 = r30.zzd(5);
        r30.zzk(r1);
        int r4 = -1;
        if (r3 <= 10) goto L154;
        r30.zzm(16);
        int r10 = r30.zzd(2);
        if (r10 == 0) goto L11;
        if (r10 == 1) goto L10;
        if (r10 != 2) goto L12;
        r4 = 2;
    L12:
        r30.zzm(3);
        int r11 = r30.zzd(11) + 1;
        int r12 = r30.zzd(2);
        if (r12 != 3) goto L15;
        int r13 = zzd[r30.zzd(2)];
        int r14 = 3;
        int r15 = 6;
    L16:
        int r16 = r11 + r11;
        int r17 = r16 * r13;
        int r18 = r17 / (r15 * 32);
        int r19 = r30.zzd(3);
        boolean r110 = r30.zzo();
        int r111 = zze[r19] + (r110 ? 1 : 0);
        r30.zzm(10);
        if (r30.zzo() == false) goto L19;
        r30.zzm(8);
    L19:
        if (r19 != 0) goto L24;
        r30.zzm(5);
        if (r30.zzo() == false) goto L23;
        r30.zzm(8);
    L23:
        int r2 = 0;
        r19 = 0;
    L25:
        if (r4 == 1) goto L27;
        int r5 = r4;
    L32:
        if (r30.zzo() == false) goto L122;
        if (r2 <= 2) goto L36;
        r30.zzm(2);
    L36:
        if ((r2 & 1) == 0) goto L40;
        if (r2 <= 2) goto L40;
        r30.zzm(6);
    L40:
        if ((r2 & 4) == 0) goto L42;
        r30.zzm(6);
    L42:
        if (r110 == true) goto L44;
    L46:
        if (r5 != 0) goto L122;
        if (r30.zzo() == false) goto L50;
        r30.zzm(6);
    L50:
        if (r2 != 0) goto L55;
        if (r30.zzo() == false) goto L55;
        r30.zzm(6);
    L55:
        if (r30.zzo() == false) goto L57;
        r30.zzm(6);
    L57:
        int r6 = r30.zzd(2);
        if (r6 != 1) goto L60;
        r30.zzm(5);
    L102:
        if (r2 >= 2) goto L111;
        if (r30.zzo() == false) goto L106;
        r30.zzm(14);
    L106:
        if (r19 != 0) goto L111;
        if (r30.zzo() == false) goto L111;
        r30.zzm(14);
    L111:
        if (r30.zzo() == false) goto L120;
        if (r14 != 0) goto L114;
        r30.zzm(5);
        r5 = 0;
        r14 = 0;
        goto L122
    L114:
        int r7 = 0;
    L115:
        if (r7 >= r15) goto L120;
        if (r30.zzo() == false) goto L119;
        r30.zzm(5);
    L119:
        r7 = r7 + 1;
    L120:
        r5 = 0;
        goto L122
    L60:
        if (r6 != 2) goto L62;
        r30.zzm(12);
        goto L102
    L62:
        if (r6 != 3) goto L102;
        int r8 = r30.zzd(5);
        if (r30.zzo() == false) goto L95;
        r30.zzm(5);
        if (r30.zzo() == false) goto L69;
        r30.zzm(4);
    L69:
        if (r30.zzo() == false) goto L72;
        r30.zzm(4);
    L72:
        if (r30.zzo() == false) goto L75;
        r30.zzm(4);
    L75:
        if (r30.zzo() == false) goto L78;
        r30.zzm(4);
    L78:
        if (r30.zzo() == false) goto L81;
        r30.zzm(4);
    L81:
        if (r30.zzo() == false) goto L84;
        r30.zzm(4);
    L84:
        if (r30.zzo() == false) goto L87;
        r30.zzm(4);
    L87:
        if (r30.zzo() == false) goto L95;
        if (r30.zzo() == false) goto L92;
        r30.zzm(4);
    L92:
        if (r30.zzo() == false) goto L95;
        r30.zzm(4);
    L95:
        if (r30.zzo() == false) goto L101;
        r30.zzm(5);
        if (r30.zzo() == false) goto L101;
        r30.zzm(7);
        if (r30.zzo() == false) goto L101;
        r30.zzm(8);
    L101:
        r30.zzm((r8 + 2) * 8);
        r30.zze();
        goto L102
    L44:
        if (r30.zzo() == false) goto L46;
        r30.zzm(5);
    L122:
        if (r30.zzo() == false) goto L137;
        r30.zzm(5);
        if (r2 != 2) goto L126;
        r30.zzm(4);
        r2 = 2;
    L126:
        if (r2 < 6) goto L129;
        r30.zzm(2);
    L129:
        if (r30.zzo() == false) goto L131;
        r30.zzm(8);
    L131:
        if (r2 == 0) goto L133;
    L135:
        if (r12 >= 3) goto L137;
        r30.zzl();
        goto L137
    L133:
        if (r30.zzo() == false) goto L135;
        r30.zzm(8);
    L137:
        if (r5 != 0) goto L140;
        if (r14 == 3) goto L140;
        r30.zzl();
    L140:
        if (r5 != 2) goto L146;
        if (r14 != 3) goto L143;
    L144:
        r30.zzm(6);
        goto L146
    L143:
        if (r30.zzo() == true) goto L144;
    L146:
        if (r30.zzo() == true) goto L148;
    L152:
        String r0 = "audio/eac3";
    L153:
        String r21 = r0;
        int r22 = r4;
        int r25 = r16;
        int r24 = r13;
        int r26 = r15 * 256;
        int r27 = r18;
        int r23 = r111;
    L173:
        return new zzacs(r21, r22, r23, r24, r25, r26, r27, null);
    L148:
        if (r30.zzd(6) != 1) goto L152;
        if (r30.zzd(8) != 1) goto L152;
        r0 = "audio/eac3-joc";
        goto L153
    L27:
        if (r30.zzo() == false) goto L29;
        r30.zzm(16);
    L29:
        r5 = 1;
        goto L32
    L24:
        r2 = r19;
        goto L25
    L15:
        int r112 = r30.zzd(2);
        int r113 = zzb[r112];
        r14 = r112;
        r13 = zzc[r12];
        r15 = r113;
        goto L16
    L10:
        r4 = 1;
        goto L12
    L11:
        r4 = 0;
        goto L12
    L154:
        r30.zzm(32);
        int r9 = r30.zzd(2);
        if (r9 != 3) goto L157;
        String r20 = null;
    L158:
        int r28 = r30.zzd(6);
        int[] r29 = zzf;
        int r31 = r29[r28 / 2] * 1000;
        int r114 = zzf(r9, r28);
        r30.zzm(8);
        int r32 = r30.zzd(3);
        if ((r32 & 1) == 0) goto L164;
        if (r32 == 1) goto L164;
        r30.zzm(2);
    L164:
        if ((r32 & 4) == 0) goto L166;
        r30.zzm(2);
    L166:
        if (r32 != 2) goto L168;
        r30.zzm(2);
    L168:
        if (r9 >= 3) goto L170;
        int r115 = zzc[r9];
    L171:
        boolean r33 = r30.zzo();
        r21 = r20;
        r27 = r31;
        r25 = r114;
        r24 = r115;
        r23 = zze[r32] + (r33 ? 1 : 0);
        r22 = -1;
        r26 = 1536;
        goto L173
    L170:
        r115 = -1;
        goto L171
    L157:
        r20 = "audio/ac3";
        goto L158
    }

    private static int zzf(int r2, int r3) {
        if (r2 >= 0) goto L4;
        return -1;
    L4:
        if (r2 >= 3) goto L21;
        if (r3 < 0) goto L22;
        int r0 = r3 >> 1;
        if (r0 >= 19) goto L23;
        int r4 = zzc[r2];
        if (r4 != 44100) goto L13;
        int r5 = zzg[r0] + (r3 & 1);
        return r5 + r5;
    L13:
        int r6 = zzf[r0];
        if (r4 != 32000) goto L18;
        return r6 * 6;
    L18:
        return r6 * 4;
    L23:
        return -1;
    L22:
        return -1;
    L21:
        return -1;
    }
}
