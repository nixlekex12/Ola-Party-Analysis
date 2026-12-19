package com.yy.hiyo.channel.plugins.party3d.rhythm;

import android.util.Log;
import com.inmobi.commons.core.configs.AdConfig;
import java.io.DataInputStream;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public class a {
    public static String a = "BeatParseUtil";

    /* JADX INFO: renamed from: com.yy.hiyo.channel.plugins.party3d.rhythm.a$a, reason: collision with other inner class name */
    public static class C1612a {
        public int a;
        public List<Long> b;

        public C1612a() {
            this.b = new ArrayList();
        }
    }

    static {
    }

    public static final byte[] a(float r3) {
        int r4 = Float.floatToIntBits(r3);
        return new byte[]{(byte) (r4 >> 24), (byte) (r4 >> 16), (byte) (r4 >> 8), (byte) r4};
    }

    public static float b(byte[] r2, int r3) {
        int r0 = ((r2[r3] << 24) | ((r2[r3 + 1] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 16)) | ((r2[r3 + 2] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8);
        return Float.intBitsToFloat((r2[r3 + 3] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) | r0);
    }

    public static final long c(byte[] r4) {
        return ((long) ByteBuffer.wrap(r4).order(ByteOrder.LITTLE_ENDIAN).getInt()) & 4294967295L;
    }

    public static C1612a d(String r11) {
        FileInputStream r0 = null;
        FileInputStream r1 = new FileInputStream(r11);     // Catch: Throwable -> L57 Exception -> L59
    L108:
        DataInputStream r12 = new DataInputStream(r1);     // Catch: Throwable -> L52 Exception -> L54
    L96:
        byte[] r3 = new byte[10];     // Catch: Throwable -> L48 Exception -> L50
        r12.read(r3, 0, 10);     // Catch: Throwable -> L48 Exception -> L50
        String r2 = new String(r3, StandardCharsets.UTF_8);     // Catch: Throwable -> L48 Exception -> L50
        if ("rhythmsync".equalsIgnoreCase(r2) == true) goto L18;
        Log.i(a, "Protocol fixed header " + r2 + " is wrong.");     // Catch: Throwable -> L48 Exception -> L50
        r1.close();     // Catch: IOException -> L11
    L94:
        r12.close();     // Catch: IOException -> L15
    L17:
        return null;
    L15:
        e = move-exception;
        e.printStackTrace();
    L11:
        e = move-exception;
        e.printStackTrace();
        goto L94
    L18:
        C1612a r4 = new C1612a();     // Catch: Throwable -> L48 Exception -> L50
        byte r5 = r12.readByte();     // Catch: Exception -> L46 Throwable -> L48
        Log.i(a, "parseNewBeat version " + r5 + "，fixSignStr =" + r2);     // Catch: Exception -> L46 Throwable -> L48
        r4.a = r5;     // Catch: Exception -> L46 Throwable -> L48
        if (r5 != 1) goto L103;
    L31:
        if (r12.available() <= 0) goto L92;
        byte[] r6 = new byte[4];     // Catch: Exception -> L46 Throwable -> L48
        r12.read(r6, 0, 4);     // Catch: Exception -> L46 Throwable -> L48
        byte r7 = r12.readByte();     // Catch: Exception -> L46 Throwable -> L48
        long r8 = c(r6);     // Catch: Exception -> L46 Throwable -> L48
        if (r7 != 1) goto L36;
        r4.b.add(Long.valueOf(r8));     // Catch: Exception -> L46 Throwable -> L48
    L36:
        Log.i(a, "parseNewBeat pd " + r8 + "，beat =" + r7);     // Catch: Exception -> L46 Throwable -> L48
        goto L31
    L92:
        r1.close();     // Catch: IOException -> L40
    L42:
        r12.close();     // Catch: IOException -> L44
    L85:
    L69:
        return r4;
    L40:
        e = move-exception;
        e.printStackTrace();
        goto L42
    L103:
        r1.close();     // Catch: IOException -> L24
    L97:
        r12.close();     // Catch: IOException -> L28
    L30:
        return null;
    L28:
        e = move-exception;
        e.printStackTrace();
    L24:
        e = move-exception;
        e.printStackTrace();
    L46:
        e = e;
    L56:
        r0 = r1;
    L88:
        e.printStackTrace();     // Catch: Throwable -> L70
        if (r0 != null) goto L105;
    L67:
        if (r12 == null) goto L69;
        r12.close();     // Catch: IOException -> L44
        goto L85
    L105:
        r0.close();     // Catch: IOException -> L65
    L65:
        e = move-exception;
        e.printStackTrace();
    L70:
        th = move-exception;
        r1 = r0;
        Throwable th = th;
    L72:
        if (r1 != null) goto L90;
    L77:
        if (r12 == null) goto L112;
        r12.close();     // Catch: IOException -> L80
        throw th;
    L80:
        e = move-exception;
        e.printStackTrace();
        throw th;
    L112:
        throw th;
    L90:
        r1.close();     // Catch: IOException -> L75
    L75:
        e = move-exception;
        e.printStackTrace();
    L50:
        e = e;
        r4 = null;
    L48:
        th = th;
    L54:
        e = e;
        r12 = null;
        r4 = null;
    L52:
        th = move-exception;
        th = th;
        r12 = null;
    L44:
        e = move-exception;
        e.printStackTrace();
    L59:
        e = e;
        r12 = null;
        r4 = null;
    L57:
        th = move-exception;
        r1 = null;
        th = th;
        r12 = null;
        goto L72
    }

    public static byte[] e(byte[] r2, int r3, int r4) {
        byte[] r0 = new byte[r4];
        System.arraycopy(r2, r3, r0, 0, r4);
        return r0;
    }
}
