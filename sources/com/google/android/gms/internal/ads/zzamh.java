package com.google.android.gms.internal.ads;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.util.SparseArray;
import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.List;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes3.dex */
public final class zzamh implements zzalv {
    private static final byte[] zza = null;
    private static final byte[] zzb = null;
    private static final byte[] zzc = null;
    private final Paint zzd;
    private final Paint zze;
    private final Canvas zzf;
    private final zzama zzg;
    private final zzalz zzh;
    private final zzamg zzi;
    private Bitmap zzj;

    static {
        zza = new byte[]{0, 7, 8, 15};
        zzb = new byte[]{0, 119, -120, -1};
        zzc = new byte[]{0, 17, 34, 51, 68, 85, 102, 119, -120, -103, -86, -69, -52, -35, -18, -1};
    }

    public zzamh(List r11) {
        zzfu r0 = new zzfu((byte[]) r11.get(0));
        int r12 = r0.zzq();
        int r1 = r0.zzq();
        Paint r2 = new Paint();
        this.zzd = r2;
        r2.setStyle(Paint.Style.FILL_AND_STROKE);
        r2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC));
        r2.setPathEffect(null);
        Paint r3 = new Paint();
        this.zze = r3;
        r3.setStyle(Paint.Style.FILL);
        r3.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OVER));
        r3.setPathEffect(null);
        this.zzf = new Canvas();
        this.zzg = new zzama(719, 575, 0, 719, 0, 575);
        this.zzh = new zzalz(0, zzg(), zzh(), zzi());
        this.zzi = new zzamg(r12, r1);
    }

    private static int zzb(int r0, int r1, int r2, int r3) {
        return (((r0 << 24) | (r1 << 16)) | (r2 << 8)) | r3;
    }

    private static zzalz zzc(zzft r23, int r24) {
        int r1 = 8;
        int r2 = r23.zzd(8);
        r23.zzm(8);
        int[] r3 = zzg();
        int[] r4 = zzh();
        int[] r5 = zzi();
        int r6 = r24 - 2;
    L3:
        if (r6 <= 0) goto L24;
        int r7 = r23.zzd(r1);
        int r8 = r23.zzd(r1);
        int r9 = r6 - 2;
        if ((r8 & TJ.FLAG_FORCESSE3) == 0) goto L8;
        int[] r10 = r3;
    L12:
        if ((r8 & 1) == 0) goto L14;
        int r11 = r23.zzd(r1);
        int r12 = r23.zzd(r1);
        int r13 = r23.zzd(r1);
        int r14 = r23.zzd(r1);
        r6 = r9 - 4;
    L16:
        if (r11 != 0) goto L18;
        r14 = 255;
    L18:
        if (r11 != 0) goto L20;
        r13 = 0;
    L20:
        if (r11 != 0) goto L22;
        r12 = 0;
    L22:
        double r15 = r11;
        double r16 = r12 - 128;
        double r17 = r13 - 128;
        r10[r7] = zzb((byte) (255 - (r14 & 255)), Math.max(0, Math.min((int) (r15 + (1.402d * r16)), 255)), Math.max(0, Math.min((int) ((r15 - (0.34414d * r17)) - (r16 * 0.71414d)), 255)), Math.max(0, Math.min((int) (r15 + (r17 * 1.772d)), 255)));
        r2 = r2;
        r1 = 8;
        goto L3
    L14:
        int r18 = r23.zzd(6) << 2;
        int r19 = r23.zzd(4) << 4;
        int r110 = r23.zzd(4) << 4;
        r6 = r9 - 2;
        r13 = r110;
        r14 = r23.zzd(2) << 6;
        r11 = r18;
        r12 = r19;
        goto L16
    L8:
        if ((r8 & 64) == 0) goto L10;
        r10 = r4;
        goto L12
    L10:
        r10 = r5;
        goto L12
    L24:
        return new zzalz(r2, r3, r4, r5);
    }

    private static zzamb zzd(zzft r6) {
        int r1 = r6.zzd(16);
        r6.zzm(4);
        int r2 = r6.zzd(2);
        boolean r3 = r6.zzo();
        r6.zzm(1);
        byte[] r5 = zzgd.zzf;
        if (r2 != 1) goto L5;
        r6.zzm(r6.zzd(8) * 16);
    L11:
        byte[] r4 = r5;
    L13:
        return new zzamb(r1, r3, r5, r4);
    L5:
        if (r2 != 0) goto L11;
        int r7 = r6.zzd(16);
        int r0 = r6.zzd(16);
        if (r7 <= 0) goto L9;
        r5 = new byte[r7];
        r6.zzh(r5, 0, r7);
    L9:
        if (r0 <= 0) goto L11;
        r4 = new byte[r0];
        r6.zzh(r4, 0, r0);
        goto L13
    }

    private static void zze(byte[] r24, int[] r25, int r26, int r27, int r28, @Nullable Paint r29, Canvas r30) {
        zzft r9 = new zzft(r24, r24.length);
        int r2 = r27;
        int r10 = r28;
        byte[] r11 = null;
        byte[] r12 = null;
        byte[] r13 = null;
    L4:
        if (r9.zza() == 0) goto L120;
        int r14 = 8;
        int r3 = r9.zzd(8);
        if (r3 != 240) goto L7;
        r10 = r10 + 2;
        r2 = r27;
        goto L4
    L7:
        int r7 = 4;
        int r5 = 2;
        switch(r3) {
            case 16: goto L76;
            case 17: goto L34;
            case 18: goto L14;
            default: goto L9;
        };
    L14:
        int r15 = r2;
        boolean r4 = false;
    L15:
        int r6 = r9.zzd(8);
        if (r6 == 0) goto L19;
        boolean r17 = r4;
        int r18 = 1;
    L25:
        if (r18 == 0) goto L29;
        if (r29 == null) goto L29;
        r29.setColor(r25[r6]);
        r30.drawRect(r15, r10, r15 + r18, r10 + 1, r29);
    L29:
        r15 = r15 + r18;
        if (r17 == true) goto L32;
        r4 = r17;
        goto L15
    L32:
        r2 = r15;
        goto L4
    L19:
        if (r9.zzo() == true) goto L24;
        int r8 = r9.zzd(7);
        if (r8 == 0) goto L23;
        r17 = r4;
        r18 = r8;
        r6 = 0;
        goto L25
    L23:
        r6 = 0;
        r17 = true;
        r18 = 0;
        goto L25
    L24:
        r17 = r4;
        r18 = r9.zzd(7);
        r6 = r9.zzd(8);
        goto L25
    L34:
        if (r26 != 3) goto L38;
        if (r12 != null) goto L37;
        byte[] r19 = zzc;
    L39:
        int r16 = r2;
        boolean r20 = false;
    L40:
        int r21 = r9.zzd(r7);
        if (r21 == 0) goto L45;
    L43:
        int r110 = 1;
    L65:
        if (r110 == 0) goto L72;
        if (r29 == null) goto L72;
        int r22 = r10 + 1;
        float r23 = r10;
        if (r19 == 0) goto L70;
        r21 = r19[r21];
    L70:
        r29.setColor(r25[r21]);
        r30.drawRect(r16, r23, r16 + r110, r22, r29);
    L72:
        r16 = r16 + r110;
        if (r20 == true) goto L74;
        r20 = r20;
        r5 = 2;
        r7 = 4;
        r14 = 8;
        goto L40
    L74:
        r9.zze();
        r2 = r16;
        goto L4
    L45:
        if (r9.zzo() == true) goto L52;
        int r31 = r9.zzd(3);
        if (r31 == 0) goto L49;
        r20 = r20;
        r110 = r31 + 2;
        r21 = 0;
        goto L65
    L49:
        r21 = 0;
        r20 = true;
    L50:
        r110 = 0;
        goto L65
    L52:
        if (r9.zzo() == true) goto L55;
        int r32 = r9.zzd(r5) + r7;
    L54:
        r20 = r20;
        r110 = r32;
        r21 = r9.zzd(r7);
        goto L65
    L55:
        int r33 = r9.zzd(r5);
        if (r33 == 0) goto L64;
        if (r33 == 1) goto L63;
        if (r33 == r5) goto L62;
        if (r33 == 3) goto L61;
        r20 = r20;
        r21 = 0;
        goto L50
    L61:
        r32 = r9.zzd(r14) + 25;
        goto L54
    L62:
        r32 = r9.zzd(r7) + 9;
        goto L54
    L63:
        r20 = r20;
        r21 = 0;
        r110 = 2;
        goto L65
    L64:
        r21 = 0;
        goto L43
    L37:
        r19 = r12;
        goto L39
    L38:
        r19 = null;
        goto L39
    L76:
        int r0 = 1;
        if (r26 != 3) goto L82;
        if (r11 != null) goto L81;
        byte[] r34 = zzb;
    L80:
        byte[] r111 = r34;
    L87:
        int r35 = r2;
        boolean r36 = false;
    L88:
        int r37 = r9.zzd(2);
        if (r37 == 0) goto L93;
    L91:
        int r112 = 1;
    L108:
        if (r112 == 0) goto L115;
        if (r29 == null) goto L115;
        int r38 = r10 + 1;
        float r39 = r10;
        if (r111 == 0) goto L113;
        r37 = r111[r37];
    L113:
        r29.setColor(r25[r37]);
        r30.drawRect(r35, r39, r35 + r112, r38, r29);
    L115:
        r35 = r35 + r112;
        if (r36 == true) goto L117;
        r36 = r36;
        r0 = 1;
        goto L88
    L117:
        r9.zze();
        r2 = r35;
        goto L4
    L93:
        if (r9.zzo() == false) goto L96;
        r112 = r9.zzd(3) + 3;
        r37 = r9.zzd(2);
        r36 = r36;
        goto L108
    L96:
        if (r9.zzo() == false) goto L98;
        r37 = 0;
        goto L91
    L98:
        int r40 = r9.zzd(2);
        if (r40 == 0) goto L107;
        if (r40 == r0) goto L106;
        if (r40 == 2) goto L105;
        if (r40 == 3) goto L104;
        r36 = r36;
        r37 = 0;
        r112 = 0;
        goto L108
    L104:
        r112 = r9.zzd(8) + 29;
        r37 = r9.zzd(2);
        r36 = r36;
        goto L108
    L105:
        r112 = r9.zzd(4) + 12;
        r37 = r9.zzd(2);
        r36 = r36;
        goto L108
    L106:
        r36 = r36;
        r37 = 0;
        r112 = 2;
        goto L108
    L107:
        r37 = 0;
        r112 = 0;
        r36 = true;
        goto L108
    L81:
        r111 = r11;
        goto L87
    L82:
        if (r26 != 2) goto L86;
        if (r13 != null) goto L85;
        r34 = zza;
        goto L80
    L85:
        r111 = r13;
        goto L87
    L86:
        r111 = null;
        goto L87
    L9:
        switch(r3) {
            case 32: goto L13;
            case 33: goto L12;
            case 34: goto L11;
            default: goto L4;
        };
    L11:
        r12 = zzf(16, 8, r9);
        goto L4
    L12:
        r11 = zzf(4, 8, r9);
        goto L4
    L13:
        r13 = zzf(4, 4, r9);
        goto L4
    }

    private static byte[] zzf(int r3, int r4, zzft r5) {
        byte[] r0 = new byte[r3];
        int r1 = 0;
    L3:
        if (r1 >= r3) goto L5;
        r0[r1] = (byte) r5.zzd(r4);
        r1 = r1 + 1;
        goto L3
    L5:
        return r0;
    }

    private static int[] zzg() {
        return new int[]{0, -1, -16777216, -8421505};
    }

    private static int[] zzh() {
        int[] r1 = new int[16];
        r1[0] = 0;
        int r4 = 1;
    L3:
        if (r4 >= 16) goto L28;
        int r5 = r4 & 4;
        int r6 = r4 & 2;
        int r7 = r4 & 1;
        if (r4 >= 8) goto L16;
        if (1 == r7) goto L8;
        int r8 = 0;
    L9:
        if (r6 == 0) goto L11;
        int r9 = 255;
    L12:
        if (r5 == 0) goto L14;
        int r10 = 255;
    L15:
        r1[r4] = zzb(255, r8, r9, r10);
    L27:
        r4 = r4 + 1;
        goto L3
    L14:
        r10 = 0;
        goto L15
    L11:
        r9 = 0;
        goto L12
    L8:
        r8 = 255;
        goto L9
    L16:
        int r11 = 127;
        if (1 == r7) goto L19;
        int r12 = 0;
    L20:
        if (r6 == 0) goto L22;
        int r13 = 127;
    L23:
        if (r5 != 0) goto L26;
        r11 = 0;
    L26:
        r1[r4] = zzb(255, r12, r13, r11);
        goto L27
    L22:
        r13 = 0;
        goto L23
    L19:
        r12 = 127;
        goto L20
    L28:
        return r1;
    }

    private static int[] zzi() {
        int[] r1 = new int[256];
        r1[0] = 0;
        int r3 = 0;
    L3:
        if (r3 >= 256) goto L110;
        int r5 = 255;
        if (r3 >= 8) goto L17;
        int r7 = r3 & 2;
        int r8 = r3 & 4;
        if (1 == (r3 & 1)) goto L9;
        int r4 = 0;
    L10:
        if (r7 == 0) goto L12;
        int r6 = 255;
    L13:
        if (r8 != 0) goto L16;
        r5 = 0;
    L16:
        r1[r3] = zzb(63, r4, r6, r5);
    L109:
        r3 = r3 + 1;
        goto L3
    L12:
        r6 = 0;
        goto L13
    L9:
        r4 = 255;
        goto L10
    L17:
        int r9 = r3 & 136;
        int r10 = 170;
        int r11 = 85;
        if (r9 != 0) goto L20;
        int r12 = r3 & 16;
        int r13 = r3 & 32;
        int r14 = r3 & 2;
        int r15 = r3 & 64;
        int r16 = r3 & 4;
        if (1 == (r3 & 1)) goto L92;
        int r17 = 0;
    L93:
        if (r12 == 0) goto L95;
        int r18 = 170;
    L96:
        if (r14 == 0) goto L98;
        int r19 = 85;
    L99:
        if (r13 == 0) goto L101;
        int r110 = 170;
    L102:
        if (r16 != 0) goto L105;
        r11 = 0;
    L105:
        if (r15 != 0) goto L108;
        r10 = 0;
    L108:
        int r20 = r19 + r110;
        int r21 = r17 + r18;
        r1[r3] = zzb(255, r21, r20, r11 + r10);
        goto L109
    L101:
        r110 = 0;
        goto L102
    L98:
        r19 = 0;
        goto L99
    L95:
        r18 = 0;
        goto L96
    L92:
        r17 = 85;
        goto L93
    L20:
        if (r9 == 8) goto L69;
        int r22 = 43;
        if (r9 != 128) goto L24;
        int r23 = r3 & 16;
        int r111 = r3 & 32;
        int r112 = r3 & 2;
        int r113 = r3 & 64;
        int r114 = r3 & 4;
        if (1 == (r3 & 1)) goto L49;
        int r24 = 0;
    L50:
        int r25 = r24 + 127;
        if (r23 == 0) goto L53;
        int r26 = 85;
    L54:
        if (r112 == 0) goto L56;
        int r27 = 43;
    L57:
        int r28 = r27 + 127;
        if (r111 == 0) goto L60;
        int r115 = 85;
    L61:
        if (r114 != 0) goto L64;
        r22 = 0;
    L64:
        int r29 = r22 + 127;
        if (r113 != 0) goto L68;
        r11 = 0;
    L68:
        r1[r3] = zzb(255, r25 + r26, r28 + r115, r29 + r11);
        goto L109
    L60:
        r115 = 0;
        goto L61
    L56:
        r27 = 0;
        goto L57
    L53:
        r26 = 0;
        goto L54
    L49:
        r24 = 43;
        goto L50
    L24:
        if (r9 != 136) goto L109;
        int r30 = r3 & 16;
        int r116 = r3 & 32;
        int r117 = r3 & 2;
        int r118 = r3 & 64;
        int r119 = r3 & 4;
        if (1 == (r3 & 1)) goto L29;
        int r31 = 0;
    L30:
        if (r30 == 0) goto L32;
        int r32 = 85;
    L33:
        if (r117 == 0) goto L35;
        int r33 = 43;
    L36:
        if (r116 == 0) goto L38;
        int r120 = 85;
    L39:
        if (r119 != 0) goto L42;
        r22 = 0;
    L42:
        if (r118 != 0) goto L45;
        r11 = 0;
    L45:
        r1[r3] = zzb(255, r31 + r32, r33 + r120, r22 + r11);
        goto L109
    L38:
        r120 = 0;
        goto L39
    L35:
        r33 = 0;
        goto L36
    L32:
        r32 = 0;
        goto L33
    L29:
        r31 = 43;
        goto L30
    L69:
        int r34 = r3 & 16;
        int r35 = r3 & 32;
        int r121 = r3 & 2;
        int r122 = r3 & 64;
        int r123 = r3 & 4;
        if (1 == (r3 & 1)) goto L72;
        int r36 = 0;
    L73:
        if (r34 == 0) goto L75;
        int r37 = 170;
    L76:
        if (r121 == 0) goto L78;
        int r38 = 85;
    L79:
        if (r35 == 0) goto L81;
        int r39 = 170;
    L82:
        if (r123 != 0) goto L85;
        r11 = 0;
    L85:
        if (r122 != 0) goto L88;
        r10 = 0;
    L88:
        int r40 = r38 + r39;
        int r41 = r36 + r37;
        r1[r3] = zzb(127, r41, r40, r11 + r10);
        goto L109
    L81:
        r39 = 0;
        goto L82
    L78:
        r38 = 0;
        goto L79
    L75:
        r37 = 0;
        goto L76
    L72:
        r36 = 85;
        goto L73
    L110:
        return r1;
    }

    @Override // com.google.android.gms.internal.ads.zzalv
    public final void zza(byte[] r34, int r35, int r36, zzalu r37, zzev r38) {
        zzft r3 = new zzft(r34, r35 + r36);
        r3.zzk(r35);
    L4:
        if (r3.zza() < 48) goto L69;
        if (r3.zzd(8) != 15) goto L69;
        zzamg r2 = this.zzi;
        int r8 = r3.zzd(8);
        int r10 = r3.zzd(16);
        int r11 = r3.zzd(16);
        int r12 = r3.zzb() + r11;
        if ((r11 * 8) > r3.zza()) goto L9;
        switch(r8) {
            case 16: goto L57;
            case 17: goto L35;
            case 18: goto L28;
            case 19: goto L21;
            case 20: goto L14;
            default: goto L68;
        };
    L35:
        zzamc r9 = r2.zzi;
        if (r10 != r2.zza) goto L68;
        if (r9 == null) goto L68;
        int r16 = r3.zzd(8);
        r3.zzm(4);
        boolean r17 = r3.zzo();
        r3.zzm(3);
        int r18 = r3.zzd(16);
        int r19 = r3.zzd(16);
        int r20 = r3.zzd(3);
        int r21 = r3.zzd(3);
        r3.zzm(2);
        int r22 = r3.zzd(8);
        int r23 = r3.zzd(8);
        int r24 = r3.zzd(4);
        int r25 = r3.zzd(2);
        r3.zzm(2);
        int r13 = r11 - 10;
        SparseArray r4 = new SparseArray();
    L39:
        if (r13 <= 0) goto L47;
        int r14 = r3.zzd(16);
        int r15 = r3.zzd(2);
        int r28 = r3.zzd(2);
        int r29 = r3.zzd(12);
        r3.zzm(4);
        int r30 = r3.zzd(12);
        r13 = r13 - 6;
        if (r15 == 1) goto L45;
        if (r15 != 2) goto L44;
        r15 = 2;
        goto L45
    L44:
        int r27 = r15;
        int r31 = 0;
        int r32 = 0;
    L46:
        r4.put(r14, new zzamf(r27, r28, r29, r30, r31, r32));
    L45:
        r13 = r13 - 2;
        r27 = r15;
        r31 = r3.zzd(8);
        r32 = r3.zzd(8);
        goto L46
    L47:
        zzame r1 = new zzame(r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r4);
        if (r9.zzb != 0) goto L55;
        zzame r5 = (zzame) r2.zzc.get(r1.zza);
        if (r5 == null) goto L55;
        int r7 = 0;
    L52:
        SparseArray r6 = r5.zzj;
        if (r7 >= r6.size()) goto L55;
        r1.zzj.put(r6.keyAt(r7), (zzamf) r6.valueAt(r7));
        r7 = r7 + 1;
    L55:
        SparseArray r26 = r2.zzc;
        int r33 = r1.zza;
        Object r39 = r1;
    L31:
        r26.put(r33, r39);
    L68:
        r3.zzn(r12 - r3.zzb());
        goto L4
    L14:
        if (r10 != r2.zza) goto L68;
        r3.zzm(4);
        boolean r40 = r3.zzo();
        r3.zzm(3);
        int r110 = r3.zzd(16);
        int r111 = r3.zzd(16);
        if (r40 == false) goto L18;
        int r41 = r3.zzd(16);
        int r42 = r3.zzd(16);
        int r112 = r42;
        int r113 = r3.zzd(16);
        int r114 = r3.zzd(16);
        int r115 = r41;
    L19:
        r2.zzh = new zzama(r110, r111, r115, r112, r113, r114);
        goto L68
    L18:
        r112 = r110;
        r114 = r111;
        r115 = 0;
        r113 = 0;
        goto L19
    L21:
        if (r10 != r2.zza) goto L25;
        zzamb r43 = zzd(r3);
        r26 = r2.zze;
        zzamb r44 = r43;
    L23:
        r33 = r44.zza;
        r39 = r44;
        goto L31
    L25:
        if (r10 != r2.zzb) goto L68;
        zzamb r45 = zzd(r3);
        r26 = r2.zzg;
        r44 = r45;
        goto L23
    L28:
        if (r10 != r2.zza) goto L33;
        zzalz r46 = zzc(r3, r11);
        r26 = r2.zzd;
        zzalz r47 = r46;
    L30:
        r33 = r47.zza;
        r39 = r47;
        goto L31
    L33:
        if (r10 != r2.zzb) goto L68;
        zzalz r48 = zzc(r3, r11);
        r26 = r2.zzf;
        r47 = r48;
        goto L30
    L57:
        if (r10 != r2.zza) goto L68;
        zzamc r49 = r2.zzi;
        int r50 = r3.zzd(8);
        int r51 = r3.zzd(4);
        int r52 = r3.zzd(2);
        r3.zzm(2);
        int r116 = r11 - 2;
        SparseArray r53 = new SparseArray();
    L59:
        if (r116 <= 0) goto L61;
        int r117 = r3.zzd(8);
        r3.zzm(8);
        r53.put(r117, new zzamd(r3.zzd(16), r3.zzd(16)));
        r116 = r116 - 6;
        goto L59
    L61:
        zzamc r54 = new zzamc(r50, r51, r52, r53);
        if (r54.zzb == 0) goto L64;
        r2.zzi = r54;
        r2.zzc.clear();
        r2.zzd.clear();
        r2.zze.clear();
        goto L68
    L64:
        if (r49 == null) goto L68;
        if (r49.zza == r54.zza) goto L68;
        r2.zzi = r54;
        goto L68
    L9:
        zzfk.zzf("DvbParser", "Data field length exceeds limit");
        r3.zzm(r3.zza());
    L69:
        zzamg r55 = this.zzi;
        zzamc r56 = r55.zzi;
        if (r56 != null) goto L73;
        zzaln r57 = new zzaln(zzgbc.zzm(), -9223372036854775807L, -9223372036854775807L);
    L126:
        r38.zza(r57);
        return;
    L73:
        zzama r58 = r55.zzh;
        if (r58 != null) goto L76;
        r58 = this.zzg;
    L76:
        Bitmap r59 = this.zzj;
        if (r59 != null) goto L79;
    L82:
        Bitmap r60 = Bitmap.createBitmap(r58.zza + 1, r58.zzb + 1, Bitmap.Config.ARGB_8888);
        this.zzj = r60;
        this.zzf.setBitmap(r60);
    L83:
        ArrayList r118 = new ArrayList();
        SparseArray r61 = r56.zzc;
        int r62 = 0;
    L85:
        if (r62 >= r61.size()) goto L125;
        this.zzf.save();
        zzamd r63 = (zzamd) r61.valueAt(r62);
        zzame r64 = (zzame) this.zzi.zzc.get(r61.keyAt(r62));
        int r119 = r63.zza + r58.zzc;
        int r65 = r63.zzb + r58.zze;
        this.zzf.clipRect(r119, r65, Math.min(r64.zzc + r119, r58.zzd), Math.min(r64.zzd + r65, r58.zzf));
        zzamg r120 = this.zzi;
        zzalz r121 = (zzalz) r120.zzd.get(r64.zzf);
        if (r121 != null) goto L91;
        zzamg r122 = this.zzi;
        r121 = (zzalz) r122.zzf.get(r64.zzf);
        if (r121 != null) goto L91;
        r121 = this.zzh;
    L91:
        SparseArray r123 = r64.zzj;
        int r124 = 0;
    L93:
        if (r124 >= r123.size()) goto L113;
        int r125 = r123.keyAt(r124);
        zzamf r66 = (zzamf) r123.valueAt(r124);
        zzamb r67 = (zzamb) this.zzi.zze.get(r125);
        if (r67 != null) goto L97;
        r67 = (zzamb) this.zzi.zzg.get(r125);
    L97:
        if (r67 == null) goto L112;
        if (r67.zzb == false) goto L101;
        Paint r126 = null;
    L102:
        int r68 = r64.zze;
        int r69 = r66.zza + r119;
        int r70 = r66.zzb + r65;
        Canvas r71 = this.zzf;
        if (r68 != 3) goto L107;
        int[] r127 = r121.zzd;
    L110:
        int[] r128 = r127;
        Paint r210 = r126;
        zze(r67.zzc, r128, r68, r69, r70, r210, r71);
        zze(r67.zzd, r128, r68, r69, r70 + 1, r210, r71);
        goto L112
    L107:
        if (r68 != 2) goto L109;
        r127 = r121.zzc;
        goto L110
    L109:
        r127 = r121.zzb;
        goto L110
    L101:
        r126 = this.zzd;
    L112:
        r124 = r124 + 1;
        r61 = r61;
        r123 = r123;
        r62 = r62;
        goto L93
    L113:
        SparseArray r211 = r61;
        int r212 = r62;
        float r72 = r65;
        float r73 = r119;
        if (r64.zzb == false) goto L124;
        int r74 = r64.zze;
        if (r74 != 3) goto L119;
        int r75 = r121.zzd[r64.zzg];
    L122:
        this.zze.setColor(r75);
        Canvas r129 = this.zzf;
        int r76 = r64.zzc + r119;
        r129.drawRect(r73, r72, r76, r64.zzd + r65, this.zze);
        goto L124
    L119:
        if (r74 != 2) goto L121;
        r75 = r121.zzc[r64.zzh];
        goto L122
    L121:
        r75 = r121.zzb[r64.zzi];
    L124:
        zzeg r77 = new zzeg();
        r77.zzc(Bitmap.createBitmap(this.zzj, r119, r65, r64.zzc, r64.zzd));
        r77.zzh(r73 / r58.zza);
        r77.zzi(0);
        r77.zze(r72 / r58.zzb, 0);
        r77.zzf(0);
        r77.zzk(r64.zzc / r58.zza);
        r77.zzd(r64.zzd / r58.zzb);
        r118.add(r77.zzp());
        this.zzf.drawColor(0, PorterDuff.Mode.CLEAR);
        this.zzf.restore();
        r62 = r212 + 1;
        r61 = r211;
        goto L85
    L125:
        r57 = new zzaln(r118, -9223372036854775807L, -9223372036854775807L);
        goto L126
    L79:
        if ((r58.zza + 1) != r59.getWidth()) goto L82;
        if ((r58.zzb + 1) == this.zzj.getHeight()) goto L83;
        goto L82
    }
}
