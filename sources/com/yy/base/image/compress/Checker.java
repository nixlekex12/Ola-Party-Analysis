package com.yy.base.image.compress;

import android.graphics.BitmapFactory;
import android.media.ExifInterface;
import android.util.Log;
import com.inmobi.commons.core.configs.AdConfig;
import com.yy.base.utils.p1;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.util.Arrays;

/* JADX INFO: loaded from: classes5.dex */
final enum Checker extends Enum<Checker> {
    private static final /* synthetic */ Checker[] $VALUES = null;
    private static final byte[] JPEG_SIGNATURE = null;
    public static final Checker SINGLE = null;

    static {
        Checker r0 = new Checker("SINGLE", 0);
        SINGLE = r0;
        $VALUES = new Checker[]{r0};
        JPEG_SIGNATURE = new byte[]{-1, -40, -1};
    }

    private Checker(String r1, int r2) {
        super(r1, r2);
    }

    private int getOrientation(byte[] r12) {
        if (r12 != null) goto L5;
        return 0;
    L5:
        int r1 = 0;
    L7:
        if ((r1 + 3) >= r12.length) goto L41;
        int r2 = r1 + 1;
        if ((r12[r1] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) != 255) goto L40;
        int r3 = r12[r2] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        if (r3 == 255) goto L39;
        r2 = r2 + 1;
        if (r3 == 216) goto L39;
        if (r3 == 1) goto L39;
        if (r3 == 217) goto L40;
        if (r3 == 218) goto L40;
        int r4 = pack(r12, r2, 2, false);
        if (r4 < 2) goto L36;
        int r9 = r2 + r4;
        if (r9 > r12.length) goto L36;
        if (r3 != 225) goto L35;
        if (r4 < 8) goto L35;
        if (pack(r12, r2 + 2, 4, false) != 1165519206) goto L35;
        if (pack(r12, r2 + 6, 2, false) != 0) goto L35;
        r1 = r2 + 8;
        int r5 = r4 - 8;
    L42:
        if (r5 <= 8) goto L79;
        int r6 = pack(r12, r1, 4, false);
        if (r6 != 1229531648) goto L46;
    L48:
        if (r6 != 1229531648) goto L50;
        boolean r7 = true;
    L51:
        int r8 = pack(r12, r1 + 4, 4, r7) + 2;
        if (r8 < 10) goto L78;
        if (r8 > r5) goto L78;
        int r10 = r1 + r8;
        int r11 = r5 - r8;
        int r13 = pack(r12, r10 - 2, 2, r7);
    L56:
        int r14 = r13 - 1;
        if (r13 <= 0) goto L79;
        if (r11 < 12) goto L79;
        if (pack(r12, r10, 2, r7) == 274) goto L62;
        r10 = r10 + 12;
        r11 = r11 - 12;
        r13 = r14;
        goto L56
    L62:
        int r15 = pack(r12, r10 + 8, 2, r7);
        if (r15 != 1) goto L65;
        return 0;
    L65:
        if (r15 != 3) goto L67;
        return 180;
    L67:
        if (r15 == 6) goto L72;
        if (r15 == 8) goto L70;
        String r16 = "Unsupported orientation";
    L37:
        Log.e("Luban", r16);
        return 0;
    L70:
        return 270;
    L72:
        return 90;
    L78:
        r16 = "Invalid offset";
        goto L37
    L50:
        r7 = false;
        goto L51
    L46:
        if (r6 == 1296891946) goto L48;
        r16 = "Invalid byte order";
    L79:
        r16 = "Orientation not found";
    L35:
        r1 = r9;
    L36:
        r16 = "Invalid length";
    L39:
        r1 = r2;
    L40:
        r1 = r2;
    L41:
        r5 = 0;
        goto L42
    }

    private boolean isJPG(byte[] r4) {
        if (r4 != null) goto L5;
    L9:
        return false;
    L5:
        if (r4.length < 3) goto L9;
        return Arrays.equals(JPEG_SIGNATURE, new byte[]{r4[0], r4[1], r4[2]});
    }

    private int pack(byte[] r3, int r4, int r5, boolean r6) {
        if (r6 == false) goto L4;
        r4 = r4 + (r5 - 1);
        int r7 = -1;
    L5:
        int r0 = 0;
    L6:
        int r1 = r5 - 1;
        if (r5 <= 0) goto L9;
        r0 = (r3[r4] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) | (r0 << 8);
        r4 = r4 + r7;
        r5 = r1;
        goto L6
    L9:
        return r0;
    L4:
        r7 = 1;
        goto L5
    }

    private byte[] toByteArray(InputStream r7) {
        if (r7 == null) goto L5;
        ByteArrayOutputStream r1 = new ByteArrayOutputStream();
        byte[] r3 = new byte[4096];
    L32:
        int r4 = r7.read(r3, 0, 4096);     // Catch: Throwable -> L17 Exception -> L19
        if (r4 == (-1)) goto L37;
        r1.write(r3, 0, r4);     // Catch: Throwable -> L17 Exception -> L19
    L37:
        r1.close();     // Catch: IOException -> L13
    L16:
        return r1.toByteArray();
    L13:
        e = move-exception;
        e.printStackTrace();
    L19:
        byte[] r8 = new byte[0];     // Catch: Throwable -> L17
        r1.close();     // Catch: IOException -> L22
    L24:
        return r8;
    L22:
        e = move-exception;
        e.printStackTrace();
    L17:
        th = move-exception;
        r1.close();     // Catch: IOException -> L27
    L29:
        throw th;
    L27:
        e = move-exception;
        e.printStackTrace();
        goto L29
    L5:
        return new byte[0];
    }

    public static Checker valueOf(String r1) {
        return (Checker) Enum.valueOf(Checker.class, r1);
    }

    public static Checker[] values() {
        return (Checker[]) $VALUES.clone();
    }

    String extSuffix(f r5) {
        InputStream r0 = null;
        BitmapFactory.Options r1 = new BitmapFactory.Options();     // Catch: Throwable -> L13 Exception -> L26
        r1.inJustDecodeBounds = true;     // Catch: Throwable -> L13 Exception -> L26
        InputStream r6 = r5.f0();     // Catch: Throwable -> L13 Exception -> L26
        com.yy.base.memoryrecycle.b.o(r6, null, r1);     // Catch: Throwable -> L10 Exception -> L12
        String r2 = r1.outMimeType.replace("image/", ".");     // Catch: Throwable -> L10 Exception -> L12
        r6.close();     // Catch: IOException -> L7
    L9:
        return r2;
    L7:
        e = move-exception;
        e.printStackTrace();
        goto L9
    L12:
        r0 = r6;
    L10:
        Throwable th = th;
    L31:
        r6.close();     // Catch: IOException -> L23
    L25:
        throw th;
    L23:
        e = move-exception;
        e.printStackTrace();
        goto L25
    L13:
        th = move-exception;
        th = th;
        r6 = null;
    L27:
        r0.close();     // Catch: IOException -> L18
    L20:
        return ".jpg";
    L18:
        e = move-exception;
        e.printStackTrace();
        goto L20
    }

    int getOrientation(InputStream r1) {
        return getOrientation(toByteArray(r1));
    }

    int getOrientation(String r3) {
        ExifInterface r0 = new ExifInterface(r3);     // Catch: IOException -> L4
    L7:
        if (r0 == null) goto L21;
        int r1 = r0.getAttributeInt("Orientation", 0);
        if (r1 != 3) goto L11;
        return 180;
    L11:
        if (r1 != 6) goto L13;
        return 90;
    L13:
        if (r1 != 8) goto L24;
        return 270;
    L24:
        return 0;
    L21:
        return 0;
    L4:
        e = move-exception;
        e.printStackTrace();
        r0 = null;
        goto L7
    }

    boolean isForceCompressFormat(String r9, Luban.Builder.ForceCompressFormat... r10) {
        if (r10 != null) goto L5;
        return false;
    L5:
        int r1 = r10.length;
        int r2 = 0;
    L6:
        if (r2 >= r1) goto L15;
        String[] r3 = r10[r2].extendNames;
        int r4 = r3.length;
        int r5 = 0;
    L8:
        if (r5 >= r4) goto L14;
        if (p1.n(r3[r5], p1.r(r9)) == true) goto L11;
        r5 = r5 + 1;
        goto L8
    L11:
        return true;
    L14:
        r2 = r2 + 1;
        goto L6
    L15:
        return false;
    }

    boolean isJPG(InputStream r1) {
        return isJPG(toByteArray(r1));
    }

    boolean needCompress(int r5, String r6) {
        if (r5 <= 0) goto L11;
        File r1 = new File(r6);
        if (r1.exists() == true) goto L7;
    L9:
        return false;
    L7:
        if (r1.length() <= (r5 << 10)) goto L9;
        return true;
    L11:
        return true;
    }
}
