package com.facebook.ads.redexgen.X;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.util.Log;
import com.google.android.gms.location.LocationRequest;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import okio.Utf8;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.6d, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C30866d {
    public static byte[] A02;
    public static String[] A03;
    public static final String A04 = null;
    public static volatile C30866d A05;
    public final C3779Ym A00;
    public final Map<String, C30836a> A01;

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    private Bitmap A02(C31087f r21, C30836a r22, String r23) {
        String r7 = r22.A07;
        int r8 = r22.A03;
        int r5 = r22.A04;
        long r11 = System.currentTimeMillis();
        IOException e = null;
        String r10 = A08(223, 9, 70);
        boolean r4 = r7.startsWith(r10);
        String r1 = A08(239, 22, 123);
        if (r4 == true) goto L7;
        if (r7.startsWith(r1) == true) goto L7;
        boolean r6 = A0C(r8, r5);
        if (A03[2].length() == 5) goto L63;
        A03[3] = "EtuvklQgZLPMp8CYh3QQVMKsyyqrprqR";
        if (r6 == true) goto L64;
        Bitmap r9 = A03(r7);
    L47:
        if (e == null) goto L55;
        String r17 = e.toString();
    L50:
        if (r9 == null) goto L60;
        long r3 = A00(r7, r9);
        long r12 = System.currentTimeMillis() - r11;
        if (r3 <= 0) goto L56;
        C30886f.A03(r21, r22, r23, C30886f.A02, r17, Long.valueOf(r3), Long.valueOf(r12));
        return r9;
    L56:
        C30886f.A03(r21, r22, r23, C30886f.A01, r17, null, null);
        if (C3369Ih.A0t(r21) == false) goto L59;
        return null;
    L59:
        return r9;
    L60:
        C30886f.A03(r21, r22, r23, C30886f.A03, r17, null, null);
        return null;
    L55:
        r17 = null;
        goto L50
    L64:
        r9 = A05(r7, r8, r5);     // Catch: IOException -> L42
    L42:
        e = e;
        A0B(e);
        r9 = A03(r7);
        goto L47
    L63:
        throw new RuntimeException();
    L7:
        if (r7.startsWith(r10) == false) goto L10;
        String r2 = r7.substring(r10.length());
    L9:
        InputStream r13 = null;
        r13 = this.A00.getAssets().open(r2);     // Catch: OutOfMemoryError -> L21 IOException -> L26 Throwable -> L30
        if (A0C(r8, r5) == true) goto L68;
        r9 = BitmapFactory.decodeStream(r13);     // Catch: OutOfMemoryError -> L21 IOException -> L26 Throwable -> L30
    L45:
        if (r13 == null) goto L47;
        A0A(r13);
        goto L47
    L68:
        r9 = AbstractC30906h.A01(r13, r8, r5);     // Catch: Throwable -> L14 OutOfMemoryError -> L16 IOException -> L18
    L18:
        e = e;
    L27:
        A0B(e);     // Catch: Throwable -> L28
        if (r13 == null) goto L36;
        A0A(r13);
    L36:
        return null;
    L16:
        e = e;
    L22:
        A0B(e);     // Catch: Throwable -> L28
        if (r13 == null) goto L25;
        A0A(r13);
    L25:
        return null;
    L14:
        th = th;
    L31:
        if (r13 == null) goto L33;
        A0A(r13);
    L33:
        throw th;
    L28:
        th = th;
    L26:
        e = e;
    L21:
        e = e;
    L30:
        th = th;
        goto L31
    L10:
        r2 = r7.substring(r1.length());
        goto L9
    }

    public static String A08(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A02, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] ^ r4) ^ 89);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A09() {
        A02 = new byte[]{97, 102, 34, 124, 98, 107, 68, 103, 98, 38, 105, 115, 114, 118, 115, 114, 38, 98, 99, 117, 114, 111, 104, 103, 114, 111, 105, 104, 38, 46, 96, 111, 106, 99, 59, 26, 49, 44, 53, 57, 40, 120, 43, 49, 34, 61, 120, 61, 32, 59, 61, 61, 60, 43, 120, 53, 57, 32, 120, 43, 49, 34, 61, 120, 62, 55, 42, 120, 43, 44, 55, 42, 57, Utf8.REPLACEMENT_BYTE, 61, 98, 120, 103, 69, 71, 76, 65, 4, 65, 86, 86, 75, 86, 10, 4, 102, 77, 80, 73, 69, 84, 4, 77, 87, 4, 74, 81, 72, 72, 10, 57, 30, 22, 19, 26, 27, 95, 11, 16, 95, 28, 16, 15, 6, 95, 19, 16, 28, 30, 19, 95, 22, 18, 30, 24, 26, 95, 22, 17, 11, 16, 95, 28, 30, 28, 23, 26, 95, 87, 10, 13, 19, 66, 53, 14, 1, 2, 12, 5, 64, 20, 15, 64, 23, 18, 9, 20, 5, 64, 2, 9, 20, 13, 1, 16, 64, 20, 15, 64, 6, 9, 12, 5, 64, 72, 21, 18, 12, 93, 80, 107, 100, 103, 105, 96, 37, 113, 106, 37, 114, 119, 108, 113, 96, 37, 103, 108, 113, 104, 100, 117, 37, 113, 106, 37, 106, 112, 113, 117, 112, 113, 37, 118, 113, 119, 96, 100, 104, 126, 108, 108, 122, 107, 37, 48, 48, 48, Utf8.REPLACEMENT_BYTE, 48, 53, 60, 99, 118, 118, 68, 75, 78, 71, 24, 13, 13, 13, 67, 76, 70, 80, 77, 75, 70, 125, 67, 81, 81, 71, 86, 13, 27, 31, 19, 21, 23, 0, 3, 13, 8, 77, 86, 83, 86, 87, 79, 86};
    }

    static {
        A03 = new String[]{"xEW9LSpkxtcMkiVkCjWXuTu5CJHPJiyq", "tTP", "A", "dhAFlm3SiPB0s9864OvgcmZEVzRtwwmX", "mnE9bSEHBlleLkXo6La2W5bpkmZqSUyN", "0jwmHWkFqK", "xBcWrb6s57BN1yke0uYkFqIHC7aAgPEb", "dL0KwaEpZdlIbw3ka3MpOkzONR5qkJY2"};
        A09();
        A04 = C30866d.class.getSimpleName();
    }

    public C30866d(C3779Ym r2) {
        this.A01 = Collections.synchronizedMap(new HashMap());
        this.A00 = r2;
    }

    private int A00(String r12, Bitmap r13) {
        String r6 = A08(0, 2, 17);
        if (r13 != null) goto L6;
        A0B(null);
        return 0;
    L6:
        File r9 = new File(A07(this.A00), r12.hashCode() + A08(2, 4, 85));
        ByteArrayOutputStream r0 = new ByteArrayOutputStream();     // Catch: OutOfMemoryError -> L19 IOException -> L23 FileNotFoundException -> L27 Throwable -> L31
        r13.compress(Bitmap.CompressFormat.PNG, 100, r0);     // Catch: OutOfMemoryError -> L19 IOException -> L23 FileNotFoundException -> L27 Throwable -> L31
        int r4 = r0.size();     // Catch: OutOfMemoryError -> L19 IOException -> L23 FileNotFoundException -> L27 Throwable -> L31
        if (r4 < C3369Ih.A0F(this.A00)) goto L12;
        A0B(new Throwable(A08(35, 42, 1) + r4));     // Catch: OutOfMemoryError -> L19 IOException -> L23 FileNotFoundException -> L27 Throwable -> L31
        A0A(r0);
        A0A(null);
        return 0;
    L12:
        FileOutputStream r1 = new FileOutputStream(r9);     // Catch: OutOfMemoryError -> L19 IOException -> L23 FileNotFoundException -> L27 Throwable -> L31
        r0.writeTo(r1);     // Catch: OutOfMemoryError -> L19 IOException -> L23 FileNotFoundException -> L27 Throwable -> L31
        r1.flush();     // Catch: OutOfMemoryError -> L19 IOException -> L23 FileNotFoundException -> L27 Throwable -> L31
        A0A(r0);
        if (A03[7].charAt(22) != 'z') goto L16;
        A03[4] = "r6vsbyQxsbBUkJdqjFKv7NMRisOUwCFh";
        A0A(r1);
        return r4;
    L16:
        throw new RuntimeException();
    L31:
        th = move-exception;
        A0A(null);
        A0A(null);
        throw th;
    L19:
        e = move-exception;
        A0B(e);     // Catch: Throwable -> L31
        Log.e(A04, A08(184, 39, 92), e);     // Catch: Throwable -> L31
        A0A(null);
        A0A(null);
        return 0;
    L27:
        e = move-exception;
        Log.e(A04, A08(6, 29, 95) + r9.getPath() + r6, e);     // Catch: Throwable -> L31
        A0B(e);     // Catch: Throwable -> L31
        A0A(null);
        A0A(null);
        return 0;
    L23:
        e = move-exception;
        A0B(e);     // Catch: Throwable -> L31
        Log.e(A04, A08(148, 36, 57) + r12 + r6, e);     // Catch: Throwable -> L31
        A0A(null);
        A0A(null);
        return 0;
    }

    private final Bitmap A01(C31087f r12, C30836a r13, int r14, int r15, String r16) {
        if (C30886f.A06(r12) == true) goto L5;
    L11:
        String r10 = r13.A07;
        C30876e r5 = new C30876e(r13.A05, r13.A06, A08(261, 5, 43), r16, r10);
        File r3 = A07(this.A00);
        StringBuilder r4 = new StringBuilder().append(r10.hashCode());
        String url = A08(2, 4, 85);
        String url2 = r4.append(url).toString();
        File r1 = new File(r3, url2);
        if (r1.exists() == true) goto L20;
        C30886f.A04(r12, r5, false);
        String url3 = A08(232, 7, 0);
        if (r10.startsWith(url3) == false) goto L30;
        String url4 = A08(239, 22, 123);
        if (r10.startsWith(url4) == true) goto L30;
        return A04(r10, r15, r14);
    L30:
        return A02(r12, r13, r16);
    L20:
        C30886f.A04(r12, r5, true);
    L26:
        e = move-exception;
        A0B(e);
        return null;
    L22:
        if (A0C(r15, r14) == true) goto L31;
        String url5 = r1.getCanonicalPath();     // Catch: IOException -> L26
        return BitmapFactory.decodeFile(url5);
    L31:
        return AbstractC30906h.A02(r1.getCanonicalPath(), r15, r14, this.A00);
    L5:
        if (A08(266, 4, 53).equals(r16) == false) goto L11;
        Map<String, C30836a> r6 = this.A01;
        if (A03[4].charAt(4) != 'b') goto L9;
        A03[1] = "FHlvPh";
        r6.put(r13.A07, r13);
        goto L11
    L9:
        throw new RuntimeException();
    }

    private Bitmap A03(String r4) {
        RJ r0 = C3591Rc.A00(this.A00).ADy(r4, new RY());
        if (r0 == null) goto L8;
        byte[] bytes = r0.A68();
        if (bytes != null) goto L7;
        return null;
    L7:
        return BitmapFactory.decodeByteArray(bytes, 0, bytes.length);
    L8:
        return null;
    }

    private Bitmap A04(String r8, int r9, int r10) {
        boolean r3 = A0C(r9, r10);     // Catch: IOException -> L13
        String r0 = A08(232, 7, 0);
        if (r3 == false) goto L7;
        Bitmap r2 = AbstractC30906h.A02(r8.substring(r0.length()), r9, r10, this.A00);     // Catch: IOException -> L13
    L8:
        int r1 = A00(r8, r2);     // Catch: IOException -> L13
        if (C3369Ih.A0t(this.A00) == false) goto L12;
        if (r1 <= 0) goto L15;
        return r2;
    L15:
        return null;
    L12:
        return r2;
    L7:
        r2 = BitmapFactory.decodeStream(new FileInputStream(r8.substring(r0.length())), null, null);     // Catch: IOException -> L13
    L13:
        e = move-exception;
        Log.e(A04, A08(LocationRequest.PRIORITY_NO_POWER, 43, 38) + r8 + A08(0, 2, 17), e);
        goto L15
    }

    private Bitmap A05(String r3, int r4, int r5) throws IOException {
        URL urlObj = new URL(r3);
        HttpURLConnection connection = (HttpURLConnection) urlObj.openConnection();
        connection.setDoInput(true);
        connection.connect();
        InputStream r1 = connection.getInputStream();
        Bitmap r0 = AbstractC30906h.A01(r1, r4, r5);
        A0A(r1);
        return r0;
    }

    public static C30866d A06(C3779Ym r2) {
        if (A05 != null) goto L15;
        monitor-enter(C30866d.class);
    L11:
        th = move-exception;
        throw th;
    L7:
        if (A05 != null) goto L9;
        A05 = new C30866d(r2);     // Catch: Throwable -> L11
    L9:
        monitor-exit(C30866d.class);     // Catch: Throwable -> L11
    L15:
        return A05;
    }

    public static File A07(C31087f r0) {
        return r0.getCacheDir();
    }

    public static void A0A(Closeable r0) {
        if (r0 != null) goto L7;
        return;
    L7:
        r0.close();     // Catch: IOException -> L6
        return;
    }

    private void A0B(Throwable r7) {
        String r5 = A08(261, 5, 43);
        if (r7 == null) goto L6;
        this.A00.A07().A9a(r5, C8A.A1f, new C8B(r7));
        return;
    L6:
        this.A00.A07().A9a(r5, C8A.A1f, new C8B(A08(77, 28, 125)));
    }

    private boolean A0C(int r2, int r3) {
        if (r2 <= 0) goto L8;
        if (r3 <= 0) goto L8;
        if (C3369Ih.A1A(this.A00) == false) goto L8;
        return true;
    L8:
        return false;
    }

    public final Bitmap A0D(C30836a r7) {
        return A01(this.A00, r7, r7.A04, r7.A03, r7.A01);
    }

    public final Bitmap A0E(C31087f r15, String r16, int r17, int r18, String r19) {
        C30836a r4 = this.A01.get(r16);
        if (C30886f.A06(r15) == false) goto L8;
        if (r4 == null) goto L8;
        return A01(r15, r4, r18, r17, r19);
    L8:
        return A01(r15, new C30836a(r16, r17, r18, A08(270, 7, 97), A08(270, 7, 97)), r18, r17, r19);
    }

    public final File A0F(String r6) {
        File r1 = new File(A07(this.A00), r6.hashCode() + A08(2, 4, 85));
        if (r1.exists() == false) goto L5;
        return r1;
    L5:
        return null;
    }

    public final String A0G(String r6) {
        File r1 = new File(A07(this.A00), r6.hashCode() + A08(2, 4, 85));
        if (r1.exists() == true) goto L5;
        return r6;
    L5:
        return r1.getPath();
    }
}
