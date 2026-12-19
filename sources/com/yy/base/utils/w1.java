package com.yy.base.utils;

import android.app.Application;
import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.os.StatFs;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.Nullable;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.File;
import java.io.FileDescriptor;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.Locale;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.regex.Pattern;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import java.util.zip.ZipInputStream;
import okio.Segment;

/* JADX INFO: loaded from: classes5.dex */
public class w1 extends com.yy.base.utils.c {
    private static final AtomicInteger e = null;
    static final String[] f = null;
    private static c g;
    private static c h;
    private static b i;
    private static final ArrayList<String> j = null;
    private static final ArrayList<String> k = null;
    private static final Pattern l = null;
    private static File m;
    private static long n;
    private static long o;
    private FileOutputStream b;
    private BufferedOutputStream c;
    private File d;

    class a implements c {
        a() {
        }

        private void a(String r1, int r2) {
        }

        @Override // com.yy.base.utils.w1.c
        public void b(String r2, String r3) {
            if (w1.i() == null) goto L5;
            w1.i().b(r2, r3);
        L5:
            a(r3, 4);
        }

        @Override // com.yy.base.utils.w1.c
        public void d(String r2) {
            if (w1.i() == null) goto L5;
            w1.i().d(r2);
        L5:
            a(r2, 2);
        }

        @Override // com.yy.base.utils.w1.c
        public void e(String r2, String r3) {
            if (w1.i() == null) goto L5;
            w1.i().e(r2, r3);
        L5:
            a(r2, 10);
        }

        @Override // com.yy.base.utils.w1.c
        public void f(String r4, String r5, String r6) {
            if (w1.i() == null) goto L5;
            w1.i().f(r4, r5, r6);
        L5:
            ArrayList r7 = w1.g();
            monitor-enter(r7);
            w1.g().remove(r4 + "/" + r5);     // Catch: Throwable -> L18
            monitor-exit(r7);     // Catch: Throwable -> L18
            ArrayList r0 = w1.h();
            monitor-enter(r0);
            w1.h().remove(r4 + "/" + r5);     // Catch: Throwable -> L15
            monitor-exit(r0);     // Catch: Throwable -> L15
            a(r4, 8);
            return;
        L15:
            th = move-exception;
            throw th;
        L18:
            th = move-exception;
            throw th;
        }

        @Override // com.yy.base.utils.w1.c
        public void g(String r2) {
            if (w1.i() == null) goto L5;
            w1.i().g(r2);
        L5:
            a(r2, 3);
        }

        @Override // com.yy.base.utils.w1.c
        public void h(String r2) {
            if (w1.i() == null) goto L5;
            w1.i().h(r2);
        L5:
            a(r2, 9);
        }

        @Override // com.yy.base.utils.w1.c
        public void i(String r2) {
            if (w1.i() == null) goto L5;
            w1.i().i(r2);
        L5:
            a(r2, 11);
        }

        @Override // com.yy.base.utils.w1.c
        public void j(String r2, int r3) {
            if (w1.i() == null) goto L5;
            w1.i().j(r2, r3);
        L5:
            a(r2, 6);
        }

        @Override // com.yy.base.utils.w1.c
        public void k(String r2) {
            if (w1.i() == null) goto L5;
            w1.i().k(r2);
        L5:
            a(r2, 12);
        }

        @Override // com.yy.base.utils.w1.c
        public void l(String r2, int r3) {
            if (w1.i() == null) goto L5;
            w1.i().l(r2, r3);
        L5:
            a(r2, 7);
        }

        @Override // com.yy.base.utils.w1.c
        public void m(String r2, String r3) {
            if (w1.i() == null) goto L5;
            w1.i().m(r2, r3);
        L5:
            a(r2, 1);
        }

        @Override // com.yy.base.utils.w1.c
        public void n(String r3) {
            if (w1.i() == null) goto L5;
            w1.i().n(r3);
        L5:
            ArrayList r0 = w1.g();
            monitor-enter(r0);
            w1.g().remove(r3);     // Catch: Throwable -> L18
            monitor-exit(r0);     // Catch: Throwable -> L18
            ArrayList r1 = w1.h();
            monitor-enter(r1);
            w1.h().remove(r3);     // Catch: Throwable -> L15
            monitor-exit(r1);     // Catch: Throwable -> L15
            a(r3, 5);
            return;
        L15:
            th = move-exception;
            throw th;
        L18:
            th = move-exception;
            throw th;
        }
    }

    public interface b {
        boolean a(String r1);

        boolean b(String r1);

        boolean c();
    }

    public interface c {
        void b(String r1, String r2);

        void d(String r1);

        void e(String r1, String r2);

        void f(String r1, String r2, String r3);

        void g(String r1);

        void h(String r1);

        void i(String r1);

        void j(String r1, int r2);

        void k(String r1);

        void l(String r1, int r2);

        void m(String r1, String r2);

        void n(String r1);
    }

    static {
        e = new AtomicInteger(0);
        f = new String[]{".aac", ".wav", ".m4a", ".rec", ".mp4", ".rec2"};
        g = new a();
        j = new ArrayList();
        k = new ArrayList();
        l = Pattern.compile("[^A-Za-z0-9]");
        n = 0;
        o = 1073741824;
    }

    private w1(File r2, FileOutputStream r3) throws Exception {
        this(r2, r3, true);
    }

    private w1(File r1, FileOutputStream r2, boolean r3) throws Exception {
        this.d = r1;     // Catch: Throwable -> L14 Exception -> L16
        this.b = r2;     // Catch: Throwable -> L14 Exception -> L16
        if (r1 == null) goto L13;
        if (r2 != null) goto L7;
        this.b = new FileOutputStream(this.d);     // Catch: Throwable -> L14 Exception -> L16
    L7:
        BufferedOutputStream r4 = new BufferedOutputStream(this.b);     // Catch: Throwable -> L14 Exception -> L16
        this.c = r4;     // Catch: Throwable -> L14 Exception -> L16
        if (r3 == false) goto L36;
        r4.close();
        FileOutputStream r5 = this.b;
        if (r5 == null) goto L37;
    L24:
        r5.close();
        return;
    L37:
        return;
    L36:
        return;
    L13:
        throw new Exception("YYFileOutput, can not create file output stream");     // Catch: Throwable -> L14 Exception -> L16
    L16:
        e = move-exception;
        e.printStackTrace();     // Catch: Throwable -> L14
        if (r3 == false) goto L38;
        BufferedOutputStream r6 = this.c;
        if (r6 == null) goto L22;
        r6.close();
    L22:
        r5 = this.b;
        if (r5 != null) goto L24;
        return;
    L38:
        return;
    L14:
        th = move-exception;
        if (r3 == false) goto L33;
        BufferedOutputStream r7 = this.c;
        if (r7 == null) goto L30;
        r7.close();
    L30:
        FileOutputStream r8 = this.b;
        if (r8 == null) goto L33;
        r8.close();
    L33:
        throw th;
    }

    public static String A(String r2) {
        if (f.a(r2) == false) goto L6;
        return r2;
    L6:
        if (r2.indexOf(37) != (-1)) goto L8;
        return r2;
    L8:
        return Uri.decode(r2);
    }

    @Deprecated
    public static void A0(Bitmap r3, String r4, Bitmap.CompressFormat r5, int r6) throws Exception {
        if (r3 != null) goto L4;
        return;
    L4:
        c r0 = g;
        if (r0 == null) goto L7;
        r0.l(r4, r3.getByteCount());
    L7:
        if (r5 != null) goto L9;
        r5 = Bitmap.CompressFormat.PNG;
    L9:
        File r1 = new File(r4);
        if (r1.exists() == true) goto L12;
        r1.createNewFile();
    L12:
        FileOutputStream r7 = null;
        FileOutputStream r2 = new FileOutputStream(r1);     // Catch: Throwable -> L21 Exception -> L23
        r3.compress(r5, r6, r2);     // Catch: Throwable -> L17 Exception -> L19
        r2.close();     // Catch: IOException -> L29
        return;
    L39:
        return;
    L19:
        e = e;
    L24:
        com.yy.base.a.c("YYFileUtils", "Couldn't access file %s due to %s", new Object[]{r1, e});     // Catch: Throwable -> L21
        throw e;     // Catch: Throwable -> L21
    L17:
        th = th;
        r7 = r2;
    L26:
        if (r7 != null) goto L33;
    L28:
        throw th;
    L33:
        r7.close();     // Catch: IOException -> L30
    L21:
        th = th;
    L23:
        e = e;
        goto L24
    }

    @Deprecated
    public static boolean B(File r0) {
        if (C(r0) != 0) goto L5;
        return true;
    L5:
        return false;
    }

    @Deprecated
    public static void B0(Bitmap r1, String r2) throws Exception {
        z0(r1, r2, Bitmap.CompressFormat.JPEG);
    }

    public static byte C(File r8) {
        byte r0 = 7;
        if (r8 != null) goto L5;
    L28:
        if (r8 == null) goto L37;
        ArrayList<String> r1 = j;
        monitor-enter(r1);
        r1.remove(r8.getPath());     // Catch: Throwable -> L34
        monitor-exit(r1);     // Catch: Throwable -> L34
    L34:
        th = move-exception;
        throw th;
    L37:
        return 7;
    L5:
        if (r8.exists() == false) goto L28;
        c r2 = g;
        if (r2 == null) goto L11;
        r2.n(r8.getPath());
    L11:
        if (r8.isDirectory() == false) goto L21;
        File[] r3 = r8.listFiles();
        if (r3 == null) goto L21;
        int r4 = r3.length;
        int r5 = 0;
        byte r6 = 0;
    L15:
        if (r5 >= r4) goto L23;
        if (r6 == C(r3[r5])) goto L20;
        r6 = 6;
    L20:
        r5 = r5 + 1;
    L23:
        if (r8.delete() == false) goto L25;
        r0 = 0;
    L25:
        if (r0 == r6) goto L27;
        return 6;
    L27:
        return r0;
    L21:
        r6 = 0;
        goto L23
    }

    public static void C0(Bitmap r5, String r6) throws Exception {
        if (r5 != null) goto L4;
        return;
    L4:
        c r0 = g;
        if (r0 == null) goto L7;
        r0.l(r6, r5.getByteCount());
    L7:
        File r1 = new File(r6 + "_tmp");
        if (r1.exists() == true) goto L10;
        r1.createNewFile();
    L10:
        FileOutputStream r2 = null;
        FileOutputStream r3 = new FileOutputStream(r1);     // Catch: Throwable -> L19 Exception -> L21
        r5.compress(Bitmap.CompressFormat.JPEG, 100, r3);     // Catch: Throwable -> L15 Exception -> L17
        r1.renameTo(new File(r6));     // Catch: Throwable -> L15 Exception -> L17
        r3.close();     // Catch: IOException -> L27
        return;
    L38:
        return;
    L17:
        e = e;
        r2 = r3;
    L22:
        com.yy.base.a.c("YYFileUtils", "Couldn't access file %s due to %s", new Object[]{r1, e});     // Catch: Throwable -> L19
        throw e;     // Catch: Throwable -> L19
    L15:
        th = th;
        r2 = r3;
    L24:
        if (r2 != null) goto L31;
    L26:
        throw th;
    L31:
        r2.close();     // Catch: IOException -> L28
    L21:
        e = e;
    L19:
        th = th;
        goto L24
    }

    public static byte D(String r1) {
        if (f.a(r1) == false) goto L5;
        return 7;
    L5:
        return C(new File(r1));
    }

    public static void D0(String r1, String r2) {
        FileWriter r0 = new FileWriter(z(r2, false));     // Catch: IOException -> L5
        r0.write(r1);     // Catch: IOException -> L5
        r0.close();     // Catch: IOException -> L5
        return;
    L5:
        e = move-exception;
        Log.e("YYFileUtils", "printStackTrace", e);
        com.yy.base.a.d("YYFileUtils", e);
    }

    public static boolean E(String r2) {
        String r0 = J(r2);
        if (f.a(r0) == false) goto L6;
        return false;
    L6:
        c r1 = g;
        if (r1 == null) goto L9;
        r1.d(r2);
    L9:
        com.yy.base.utils.c.d(r0);
        return true;
    }

    public static void E0(byte[] r6, String r7) {
        BufferedOutputStream r2 = null;
        FileOutputStream r8 = new FileOutputStream(new File(r7));     // Catch: Throwable -> L20 Exception -> L22
        BufferedOutputStream r5 = new BufferedOutputStream(r8);     // Catch: Exception -> L18 Throwable -> L36
        r5.write(r6);     // Catch: Throwable -> L14 Exception -> L16
        r5.close();     // Catch: Exception -> L8
    L52:
        r8.close();     // Catch: Exception -> L12
        return;
    L12:
        e = move-exception;
        com.yy.base.a.c("YYFileUtils", "saveFile error!" + e, new Object[0]);
        return;
    L8:
        e = move-exception;
        com.yy.base.a.c("YYFileUtils", "saveFile error!", new Object[]{e});
        goto L52
    L16:
        e = e;
        r2 = r5;
    L24:
        com.yy.base.a.c("YYFileUtils", "saveFile error!", new Object[]{e});     // Catch: Throwable -> L36
        if (r2 != null) goto L50;
    L30:
        if (r8 == null) goto L68;
        r8.close();     // Catch: Exception -> L33
        return;
    L33:
        e = move-exception;
        com.yy.base.a.c("YYFileUtils", "saveFile error!" + e, new Object[0]);
        return;
    L68:
        return;
    L50:
        r2.close();     // Catch: Exception -> L28
    L28:
        e = move-exception;
        com.yy.base.a.c("YYFileUtils", "saveFile error!", new Object[]{e});
    L14:
        th = th;
        r2 = r5;
    L37:
        if (r2 != null) goto L58;
    L42:
        if (r8 == null) goto L71;
        r8.close();     // Catch: Exception -> L45
        throw th;
    L45:
        e = move-exception;
        com.yy.base.a.c("YYFileUtils", "saveFile error!" + e, new Object[0]);
        throw th;
    L71:
        throw th;
    L58:
        r2.close();     // Catch: Exception -> L40
    L40:
        e = move-exception;
        com.yy.base.a.c("YYFileUtils", "saveFile error!", new Object[]{e});
    L18:
        e = e;
    L36:
        th = th;
        goto L37
    L22:
        e = e;
        r8 = null;
    L20:
        th = th;
        r8 = null;
        goto L37
    }

    public static long F() {
        return Z() / 1024;
    L4:
        com.yy.base.a.c("YYFileUtils", "get available internal storge size failed", new Object[0]);
        return -1;
    }

    public static void F0(byte[] r7, String r8, String r9) {
        BufferedOutputStream r2 = null;
        File r5 = new File(r8);     // Catch: Throwable -> L23 Exception -> L25
        if (r5.exists() == true) goto L6;
        r5.mkdirs();     // Catch: Throwable -> L23 Exception -> L25
    L6:
        FileOutputStream r10 = new FileOutputStream(new File(r8 + File.separator + r9));     // Catch: Throwable -> L23 Exception -> L25
        BufferedOutputStream r11 = new BufferedOutputStream(r10);     // Catch: Exception -> L21 Throwable -> L39
        r11.write(r7);     // Catch: Throwable -> L17 Exception -> L19
        r11.close();     // Catch: Exception -> L11
    L55:
        r10.close();     // Catch: Exception -> L15
        return;
    L15:
        e = move-exception;
        com.yy.base.a.c("YYFileUtils", "saveFile error!" + e, new Object[0]);
        return;
    L11:
        e = move-exception;
        com.yy.base.a.c("YYFileUtils", "saveFile error!", new Object[]{e});
        goto L55
    L19:
        e = e;
        r2 = r11;
    L27:
        com.yy.base.a.c("YYFileUtils", "saveFile error!", new Object[]{e});     // Catch: Throwable -> L39
        if (r2 != null) goto L53;
    L33:
        if (r10 == null) goto L71;
        r10.close();     // Catch: Exception -> L36
        return;
    L36:
        e = move-exception;
        com.yy.base.a.c("YYFileUtils", "saveFile error!" + e, new Object[0]);
        return;
    L71:
        return;
    L53:
        r2.close();     // Catch: Exception -> L31
    L31:
        e = move-exception;
        com.yy.base.a.c("YYFileUtils", "saveFile error!", new Object[]{e});
    L17:
        th = th;
        r2 = r11;
    L40:
        if (r2 != null) goto L61;
    L45:
        if (r10 == null) goto L74;
        r10.close();     // Catch: Exception -> L48
        throw th;
    L48:
        e = move-exception;
        com.yy.base.a.c("YYFileUtils", "saveFile error!" + e, new Object[0]);
        throw th;
    L74:
        throw th;
    L61:
        r2.close();     // Catch: Exception -> L43
    L43:
        e = move-exception;
        com.yy.base.a.c("YYFileUtils", "saveFile error!", new Object[]{e});
    L21:
        e = e;
    L39:
        th = th;
        goto L40
    L25:
        e = e;
        r10 = null;
    L23:
        th = th;
        r10 = null;
        goto L40
    }

    public static byte[] G(File r7) throws IOException {
        FileInputStream r1 = null;
        byte[] r0 = new byte[4096];     // Catch: Throwable -> L25
        FileInputStream r3 = new FileInputStream(r7);     // Catch: Throwable -> L25
        ByteArrayOutputStream r4 = new ByteArrayOutputStream();     // Catch: Throwable -> L22
    L35:
        int r2 = r3.read(r0);     // Catch: Throwable -> L20
        if (r2 == (-1)) goto L8;
        r4.write(r0, 0, r2);     // Catch: Throwable -> L20
        goto L35
    L8:
        byte[] r5 = r4.toByteArray();     // Catch: Throwable -> L20
        c r6 = g;     // Catch: Throwable -> L20
        if (r6 == null) goto L15;
        String r8 = r7.getAbsolutePath();     // Catch: Throwable -> L20
        if (r5 == null) goto L13;
        int r9 = r5.length;     // Catch: Throwable -> L20
    L14:
        r6.j(r8, r9);     // Catch: Throwable -> L20
        goto L15
    L13:
        r9 = 0;
    L15:
        c r10 = g;
        if (r10 == null) goto L18;
        r10.j(r7.getAbsolutePath(), 0);
    L18:
        r3.close();
        r4.close();
        return r5;
    L20:
        th = th;
    L24:
        r1 = r3;
    L27:
        c r11 = g;
        if (r11 == null) goto L30;
        r11.j(r7.getAbsolutePath(), 0);
    L30:
        if (r1 == null) goto L32;
        r1.close();
    L32:
        if (r4 == null) goto L34;
        r4.close();
    L34:
        throw th;
    L22:
        th = th;
        r4 = null;
    L25:
        th = th;
        r4 = null;
        goto L27
    }

    public static boolean G0(String r5, String r6) {
        ByteArrayInputStream r0 = new ByteArrayInputStream(r5.getBytes());
        FileOutputStream r1 = new FileOutputStream(z(r6, false));     // Catch: Exception -> L10
        byte[] r2 = new byte[Segment.SIZE];     // Catch: Exception -> L10
    L4:
        int r3 = r0.read(r2, 0, Segment.SIZE);     // Catch: Exception -> L10
        if (r3 == (-1)) goto L7;
        r1.write(r2, 0, r3);     // Catch: Exception -> L10
        goto L4
    L7:
        r1.close();     // Catch: Exception -> L10
        r0.close();     // Catch: Exception -> L10
        return true;
    L10:
        e = move-exception;
        com.yy.base.a.c("YYFileUtils", "saveToPath error!" + e, new Object[0]);
        return false;
    }

    public static File H() {
        if (k0() == false) goto L7;
        File r0 = m;
        if (r0 == null) goto L7;
        return r0;
    L7:
        File r1 = com.yy.base.utils.filestorage.b.l().a("config");
        m = r1;
        return r1;
    }

    public static void H0(b r0) {
        i = r0;
    }

    public static File I(String r3) {
        File r0 = H();
        if (TextUtils.isEmpty(r3) == false) goto L5;
        return r0;
    L5:
        File r1 = new File(r0, r3);
        c r4 = g;
        if (r4 == null) goto L9;
        r4.d(r1.getAbsolutePath());
    L9:
        if (r1.exists() == false) goto L11;
    L14:
        return r1;
    L11:
        if (r1.mkdirs() == true) goto L14;
        com.yy.base.a.q("YYFileUtils", "getConfigDir", new Object[0]);
        return r0;
    }

    public static void I0(c r0) {
        h = r0;
    }

    public static String J(String r3) {
        if (f.a(r3) == false) goto L5;
        return null;
    L5:
        int r0 = r3.lastIndexOf(File.separatorChar);
        if (r0 != (-1)) goto L9;
        return null;
    L9:
        return r3.substring(0, r0);
    }

    public static boolean J0(String r1, String r2) {
        return K0(r1, r2, false);
    }

    public static String K(String r1) throws IllegalArgumentException {
        int r0 = r1.lastIndexOf(46);
        if (r0 > 0) goto L7;
        return "";
    L7:
        return r1.substring(r0 + 1);
    }

    public static boolean K0(String r16, String r17, boolean r18) {
        if (com.yy.base.a.b == false) goto L5;
        SystemClock.elapsedRealtime();
    L5:
        c r4 = g;
        if (r4 == null) goto L8;
        r4.e(r16, r17);
    L8:
        File r5 = new File(r16);
        ZipFile r6 = null;
        BufferedInputStream r7 = null;
        r7 = null;
        r7 = null;
        File r8 = new File(r17);     // Catch: Throwable -> L53 Exception -> L55
        if (r8.exists() == false) goto L12;
        B(r8);     // Catch: Throwable -> L53 Exception -> L55
    L12:
        r8.mkdirs();     // Catch: Throwable -> L53 Exception -> L55
        String r9 = r8.getAbsolutePath() + ("-tmp" + e.addAndGet(1));     // Catch: Throwable -> L53 Exception -> L55
        File r10 = new File(r9);     // Catch: Throwable -> L53 Exception -> L55
        if (r10.exists() == false) goto L15;
        B(r10);     // Catch: Throwable -> L53 Exception -> L55
    L15:
        r10.mkdirs();     // Catch: Throwable -> L53 Exception -> L55
        com.yy.base.a.l("YYFileUtils", "unZip zipPath: %s, descDirTmp: %s, descDir: %s", new Object[]{r16, r9, r17});     // Catch: Throwable -> L53 Exception -> L55
        ZipFile r11 = new ZipFile(r5);     // Catch: Throwable -> L53 Exception -> L55
        Enumeration<? extends ZipEntry> r0 = r11.entries();     // Catch: Exception -> L51 Throwable -> L61
        BufferedOutputStream r12 = null;
    L93:
    L49:
        e = e;
    L58:
        if (r7 != null) goto L97;
    L64:
        if (r12 != null) goto L101;
    L68:
        com.yy.base.a.c("YYFileUtils", "unZip zipFilePath: " + r16, new Object[]{e});     // Catch: Throwable -> L61
        if (r11 != null) goto L91;
    L74:
        if (r18 == false) goto L76;
        r5.delete();
    L76:
        return false;
    L91:
        r11.close();     // Catch: IOException -> L72
    L72:
        e = move-exception;
        e.printStackTrace();
        goto L74
    L101:
        r12.close();     // Catch: Throwable -> L61 IOException -> L67
    L67:
        com.yy.base.a.c("YYFileUtils", "unZip zipFilePath: " + r16, new Object[]{e});     // Catch: Throwable -> L61
        goto L68
    L97:
        r7.close();     // Catch: Throwable -> L61 IOException -> L63
    L63:
        com.yy.base.a.c("YYFileUtils", "unZip zipFilePath: " + r16, new Object[]{e});     // Catch: Throwable -> L61
        goto L64
    L19:
        if (r0.hasMoreElements() == false) goto L39;
        ZipEntry r14 = r0.nextElement();     // Catch: Exception -> L49 Throwable -> L61
        String r15 = r14.getName();     // Catch: Exception -> L49 Throwable -> L61
        BufferedInputStream r13 = new BufferedInputStream(r11.getInputStream(r14));     // Catch: Exception -> L49 Throwable -> L61
        String r19 = (r9 + "/" + r15).replaceAll("\\*", "/");     // Catch: Exception -> L37 Throwable -> L61
        File r110 = new File(r19.substring(0, r19.lastIndexOf(47)));     // Catch: Exception -> L37 Throwable -> L61
        if (r110.exists() == true) goto L25;
        r110.mkdirs();     // Catch: Exception -> L37 Throwable -> L61
    L25:
        if (new File(r19).isDirectory() == true) goto L26;
        BufferedOutputStream r20 = new BufferedOutputStream(new FileOutputStream(r19));     // Catch: Exception -> L37 Throwable -> L61
        byte[] r111 = new byte[Segment.SIZE];     // Catch: Exception -> L35 Throwable -> L61
    L30:
        int r112 = r13.read(r111);     // Catch: Exception -> L35 Throwable -> L61
        if (r112 <= 0) goto L33;
        r20.write(r111, 0, r112);     // Catch: Exception -> L35 Throwable -> L61
        goto L30
    L33:
        r13.close();     // Catch: Exception -> L35 Throwable -> L61
        r20.flush();     // Catch: Exception -> L35 Throwable -> L61
        r20.close();     // Catch: Exception -> L35 Throwable -> L61
        r12 = r20;
    L35:
        e = e;
        r12 = r20;
    L38:
        r7 = r13;
    L26:
        r7 = r13;
    L37:
        e = e;
        goto L38
    L39:
        boolean r2 = r10.renameTo(r8);     // Catch: Exception -> L49 Throwable -> L61
        if (r2 == true) goto L99;
        com.yy.base.a.c("YYFileUtils", "unZip rename failed pathFile: %s, descFile: %s", new Object[]{r10.getAbsolutePath(), r8.getAbsolutePath()});     // Catch: Exception -> L49 Throwable -> L61
    L99:
        r11.close();     // Catch: IOException -> L44
    L46:
        if (r18 == false) goto L48;
        r5.delete();
    L48:
        return r2;
    L44:
        e = move-exception;
        e.printStackTrace();
    L61:
        th = move-exception;
        Throwable r1 = th;
        r6 = r11;
    L77:
        if (r6 != null) goto L95;
    L82:
        if (r18 == false) goto L109;
        r5.delete();
        throw r1;
    L109:
        throw r1;
    L95:
        r6.close();     // Catch: IOException -> L80
    L80:
        e = move-exception;
        e.printStackTrace();
    L51:
        e = e;
        r12 = null;
        goto L58
    L55:
        e = e;
        r11 = null;
        r12 = null;
    L53:
        th = move-exception;
        r1 = th;
        goto L77
    }

    @Nullable
    public static String L(String r2) {
        String r3 = O(r2);
        int r0 = r3.lastIndexOf(".");
        if (r0 != (-1)) goto L5;
        return null;
    L5:
        return r3.substring(r0);
    }

    public static File[] L0(String r1, String r2, String r3) throws IOException {
        return M0(new File(r1), r2, r3);
    }

    public static long M(String r2) {
        return new File(r2).length();
    }

    public static File[] M0(File r6, String r7, String r8) throws IOException {
        if (r.e(r7) == true) goto L43;
        if (com.yy.base.a.b == false) goto L7;
        SystemClock.elapsedRealtime();
    L7:
        c r9 = g;
        if (r9 == null) goto L11;
        if (r6 == null) goto L11;
        r9.e(r6.getPath(), r7);
    L11:
        String r10 = File.separator;
        if (r7.endsWith(r10) == true) goto L14;
        r7 = r7 + r10;
    L14:
        File r11 = new File(r7);
        if (r11.isDirectory() == true) goto L17;
    L18:
        r11.mkdir();
    L19:
        ZipInputStream r12 = new ZipInputStream(new FileInputStream(r6.getPath()));
        ArrayList r13 = new ArrayList();     // Catch: Throwable -> L39
    L21:
        ZipEntry r0 = r12.getNextEntry();     // Catch: Throwable -> L39
        if (r0 == null) goto L36;
        String r1 = r0.getName();     // Catch: Throwable -> L39
        if (r0.isDirectory() == true) goto L25;
        File r2 = new File(r11 + File.separator + r1);     // Catch: Throwable -> L39
        File r3 = r2.getParentFile();     // Catch: Throwable -> L39
        if (r3.exists() == true) goto L29;
    L30:
        r3.mkdirs();     // Catch: Throwable -> L39
    L31:
        r2.createNewFile();     // Catch: Throwable -> L39
        FileOutputStream r4 = new FileOutputStream(r2);     // Catch: Throwable -> L39
        byte[] r5 = new byte[Segment.SHARE_MINIMUM];     // Catch: Throwable -> L39
    L32:
        int r14 = r12.read(r5);     // Catch: Throwable -> L39
        if (r14 == (-1)) goto L35;
        r4.write(r5, 0, r14);     // Catch: Throwable -> L39
        r4.flush();     // Catch: Throwable -> L39
        goto L32
    L35:
        r4.close();     // Catch: Throwable -> L39
        r13.add(r2);     // Catch: Throwable -> L39
        goto L21
    L29:
        if (r3.isDirectory() == true) goto L31;
    L25:
        new File(r11 + File.separator + r1.substring(0, r1.length() - 1)).mkdirs();     // Catch: Throwable -> L39
        goto L21
    L36:
        File[] r15 = new File[r13.size()];     // Catch: Throwable -> L39
        r13.toArray(r15);     // Catch: Throwable -> L39
        m(r12);
        return r15;
    L39:
        th = move-exception;
        m(r12);
        throw th;
    L17:
        if (r11.exists() == true) goto L19;
    L43:
        throw new IOException();
    }

    public static String N(File r11, long r12) throws IOException {
        if (com.yy.base.a.b == false) goto L5;
        SystemClock.elapsedRealtime();
    L5:
        c r1 = g;
        if (r1 == null) goto L8;
        r1.h(r11.getPath());
    L8:
        long r2 = System.currentTimeMillis();
        MessageDigest r3 = MessageDigest.getInstance("MD5");     // Catch: NoSuchAlgorithmException -> L22
        BufferedInputStream r4 = new BufferedInputStream(new FileInputStream(r11));
        byte[] r13 = new byte[16384];
    L11:
        int r5 = r4.read(r13);
        if (r5 <= 0) goto L20;
        long r6 = System.currentTimeMillis();
        if (r12 <= 0) goto L19;
        if ((r6 - r2) <= r12) goto L19;
        r4.close();
        r3.reset();
        return "";
    L19:
        r3.update(r13, 0, r5);
        goto L11
    L20:
        r4.close();
        return n.b(r3.digest());
    L22:
        e = move-exception;
        com.yy.base.a.e(e);
        return "";
    }

    public static String O(String r1) {
        if (r1 != null) goto L4;
        return null;
    L4:
        return r1.substring(r1.lastIndexOf(File.separator) + 1);
    }

    public static boolean O0(File r6, byte[] r7, int r8, int r9) {
        return Q0(r6, null, r7, r8, r9, false);
    }

    public static String P(String r2) {
        if (TextUtils.isEmpty(r2) == true) goto L10;
        int r0 = r2.lastIndexOf(46);
        if (r0 > (-1)) goto L7;
        return r2;
    L7:
        if (r0 < r2.length()) goto L9;
        return r2;
    L9:
        return r2.substring(0, r0);
    L10:
        return r2;
    }

    private static boolean P0(File r4, byte[] r5, boolean r6, boolean r7, boolean r8) throws IOException {
        if (r5 == null) goto L38;
        if (r4 == null) goto L38;
        if (com.yy.base.a.b == false) goto L9;
        SystemClock.elapsedRealtime();
    L9:
        c r1 = g;
        if (r1 == null) goto L14;
        if (r8 == false) goto L14;
        r1.l(r4.getPath(), r5.length);
    L14:
        if (r4.exists() == false) goto L41;
    L24:
        FileOutputStream r9 = null;
        FileOutputStream r2 = new FileOutputStream(r4, r6);     // Catch: Throwable -> L35
        r2.write(r5, 0, r5.length);     // Catch: Throwable -> L33
        r2.flush();     // Catch: Throwable -> L33
        if (r7 == false) goto L31;
        FileDescriptor r10 = r2.getFD();     // Catch: Throwable -> L33
        if (r10 == null) goto L31;
        r10.sync();     // Catch: Throwable -> L33
    L31:
        v.b(r2);
        return true;
    L33:
        th = th;
        r9 = r2;
    L36:
        v.b(r9);
        throw th;
    L35:
        th = th;
        goto L36
    L41:
        File r11 = r4.getParentFile();     // Catch: Exception -> L22
        if (r11 != null) goto L18;
    L20:
        r4.createNewFile();     // Catch: Exception -> L22
        goto L24
    L18:
        if (r11.exists() == true) goto L20;
        r11.mkdirs();     // Catch: Exception -> L22
    L22:
        e = move-exception;
        com.yy.base.a.c("FileUtil", "Empty Catch on createNewFile", new Object[]{e});
    L38:
        return false;
    }

    public static String Q(Context r3, Uri r4) {
        if (r4 != null) goto L5;
        return null;
    L5:
        String r1 = r4.getPath();
        if (p1.E(r1) == true) goto L12;
        File r2 = new File(r1);
        if (r2.isFile() == false) goto L12;
        return r2.getPath();
    L12:
        if ("file".equals(r4.getScheme()) == false) goto L16;
        return A(r4.toString().substring(7));
    L16:
        if (RemoteMessageConst.Notification.CONTENT.equals(r4.getScheme()) == true) goto L18;
        return null;
    L18:
        return x.e(r3, r4);
    }

    public static boolean Q0(File r4, byte[] r5, byte[] r6, int r7, int r8, boolean r9) {
        if (com.yy.base.a.b == false) goto L5;
        SystemClock.elapsedRealtime();
    L5:
        c r0 = g;
        if (r0 == null) goto L13;
        if (r4 == null) goto L13;
        String r2 = r4.getPath();
        if (r6 == null) goto L11;
        int r3 = r6.length;
    L12:
        r0.l(r2, r3);
        goto L13
    L11:
        r3 = 0;
    L13:
        FileOutputStream r1 = null;
        FileOutputStream r10 = new FileOutputStream(r4);     // Catch: Throwable -> L28 Exception -> L30
        if (r5 != null) goto L40;
    L17:
        r10.write(r6, r7, r8);     // Catch: Throwable -> L24 Exception -> L26
        r10.flush();     // Catch: Throwable -> L24 Exception -> L26
        if (r9 == false) goto L22;
        FileDescriptor r11 = r10.getFD();     // Catch: Throwable -> L24 Exception -> L26
        if (r11 == null) goto L22;
        r11.sync();     // Catch: Throwable -> L24 Exception -> L26
    L26:
        e = e;
        r1 = r10;
    L31:
        com.yy.base.a.b("YYFileUtils", "Some errors", new Object[]{e});     // Catch: Throwable -> L28
        v.b(r1);
        return false;
    L24:
        th = th;
        r1 = r10;
    L34:
        v.b(r1);
        throw th;
    L22:
        v.b(r10);
        return true;
    L40:
        r10.write(r5);     // Catch: Throwable -> L24 Exception -> L26
    L28:
        th = th;
    L30:
        e = e;
        goto L31
    }

    public static long R(File r2) {
    L8:
        e = move-exception;
        com.yy.base.a.d("YYFileUtils", e);
        return 0;
    L3:
        if (r2.isDirectory() == false) goto L7;
        return T(r2);
    L7:
        return r2.length();
    }

    public static void R0(File r1, byte[] r2, boolean r3) throws IOException {
        S0(r1, r2, r3, false);
    }

    public static String S(long r2) {
        return new DecimalFormat("0.00M").format((r2 / 1024.0f) / 1024.0f);
    }

    public static boolean S0(File r1, byte[] r2, boolean r3, boolean r4) throws IOException {
        return P0(r1, r2, r3, r4, true);
    }

    public static long T(File r6) {
        c r0 = g;
        int r1 = 0;
        if (r0 == null) goto L5;
        r0.j(r6.getAbsolutePath(), 0);
    L5:
        long r2 = 0;
        File[] r7 = r6.listFiles();     // Catch: Exception -> L16
        if (r.j(r7) == false) goto L9;
        return 0;
    L9:
        if (r1 >= r7.length) goto L18;
        if (r7[r1].isDirectory() == false) goto L14;
        long r4 = T(r7[r1]);     // Catch: Exception -> L16
    L15:
        r2 = r2 + r4;
        r1 = r1 + 1;
        goto L9
    L14:
        r4 = r7[r1].length();     // Catch: Exception -> L16
    L18:
        return r2;
    L16:
        e = move-exception;
        com.yy.base.a.d("YYFileUtils", e);
        goto L18
    }

    public static boolean T0(File r1, byte[] r2, boolean r3, boolean r4) throws IOException {
        return P0(r1, r2, r3, r4, false);
    }

    public static String U(Uri r5) {
        if (e0(r5.toString()) == false) goto L5;
    L10:
        String r0 = com.yy.base.utils.filestorage.d.e(r5);
        StringBuilder r1 = new StringBuilder();
        r1.append(UUID.randomUUID().toString());
        r1.append("_");
        r1.append(System.currentTimeMillis());
        if (p1.G(r0) == false) goto L13;
        String r2 = "." + r0;
    L14:
        r1.append(r2);
        String r3 = r1.toString();
        File r4 = b0(com.yy.base.b.a(), r3);
        if (u(r5, r4.getAbsolutePath()) == true) goto L20;
        com.yy.base.a.c("YYFileUtils", "copyFileFromUri failed, uri %s, tempFile %s, try getInternalCacheDir", new Object[]{r5, r4});
        File r6 = com.yy.base.utils.filestorage.b.l().m("temp");
        if (r6 == null) goto L20;
        r4 = new File(r6, r3);
        u(r5, r4.getAbsolutePath());
    L20:
        return r4.getAbsolutePath();
    L13:
        r2 = ".jpg";
        goto L14
    L5:
        if (b1.c() == false) goto L21;
        if (m0(r5.toString()) == false) goto L10;
    L21:
        return Q(com.yy.base.b.a(), r5);
    }

    public static String V(String r5) {
        if (e0(r5) == false) goto L5;
    L8:
        String r0 = com.yy.base.utils.filestorage.d.f(r5);
        Application r1 = com.yy.base.b.a();
        StringBuilder r2 = new StringBuilder();
        r2.append(UUID.randomUUID().toString());
        r2.append("_");
        r2.append(System.currentTimeMillis());
        if (p1.G(r0) == false) goto L11;
        String r3 = "." + r0;
    L12:
        r2.append(r3);
        File r4 = b0(r1, r2.toString());
        u(Uri.parse(r5), r4.getAbsolutePath());
        return r4.getAbsolutePath();
    L11:
        r3 = ".jpg";
        goto L12
    L5:
        if (b1.c() == true) goto L7;
        return r5;
    L7:
        if (m0(r5) == false) goto L8;
        return r5;
    }

    @Deprecated
    public static String W() {
        return com.yy.base.utils.filestorage.b.l().c(false, "tmp").getAbsolutePath();
    }

    public static long X() {
        long r0 = n;
        if (r0 <= o) goto L14;
        com.yy.base.a.b("YYFileUtils", "getSDCardAvailableSize greater than 1G return %d", new Object[]{Long.valueOf(r0)});
        return n;
    L14:
        StatFs r1 = new StatFs(com.yy.base.utils.filestorage.b.l().h());     // Catch: Exception -> L11
        long r2 = r1.getBlockSizeLong() * r1.getAvailableBlocksLong();     // Catch: Exception -> L11
        n = r2;     // Catch: Exception -> L11
        com.yy.base.a.b("YYFileUtils", "getSDCardAvailableSize %d", new Object[]{Long.valueOf(r2)});     // Catch: Exception -> L11
        c r3 = g;     // Catch: Exception -> L11
        if (r3 == null) goto L9;
        r3.k(com.yy.base.utils.filestorage.b.l().h());     // Catch: Exception -> L11
    L9:
        return n;
    L11:
        e = move-exception;
        com.yy.base.a.d("YYFileUtils", e);
        return -1;
    }

    public static String Y() {
        StringBuilder r0 = new StringBuilder();
        r0.append(Environment.getExternalStorageDirectory().getPath());
        String r1 = File.separator;
        r0.append(r1);
        String r2 = r0.toString();
        String r3 = Build.BRAND;
        if (TextUtils.isEmpty(r3) == true) goto L5;
        String r4 = r3.toLowerCase();
        if (r4.contains("vivo") == false) goto L11;
        return r2 + "相机";
    L11:
        if (r4.contains("meizu") == false) goto L15;
        return r2 + "DCIM" + r1 + "Video";
    L15:
        return r2 + "DCIM" + r1 + "Camera";
    L5:
        return r2 + "DCIM" + r1 + "Camera";
    }

    public static long Z() {
        long r0 = 0;
        StatFs r2 = new StatFs(com.yy.base.utils.filestorage.b.l().j());     // Catch: Throwable -> L7
        long r3 = r2.getBlockSizeLong();     // Catch: Throwable -> L7
        r0 = r2.getAvailableBlocksLong() * r3;     // Catch: Throwable -> L7
        c r4 = g;     // Catch: Throwable -> L7
        if (r4 == null) goto L6;
        r4.k(com.yy.base.utils.filestorage.b.l().j());     // Catch: Throwable -> L7
    L6:
        return r0;
    L7:
        com.yy.base.a.c("YYFileUtils", "get available internal storge size failed", new Object[0]);
        return r0;
    }

    public static long a0() {
        long r0 = 0;
        StatFs r2 = new StatFs(com.yy.base.utils.filestorage.b.l().j());     // Catch: Exception -> L7
        r0 = r2.getBlockCountLong() * r2.getBlockSizeLong();     // Catch: Exception -> L7
        c r3 = g;     // Catch: Exception -> L7
        if (r3 == null) goto L9;
        r3.k(com.yy.base.utils.filestorage.b.l().j());     // Catch: Exception -> L7
    L9:
        return r0;
    L7:
        e = move-exception;
        com.yy.base.a.c("YYFileUtils", "getSystemTotalSize", new Object[]{e});
        goto L9
    }

    public static /* bridge */ /* synthetic */ void b(String r0, boolean r1) {
        com.yy.base.utils.c.b(r0, r1);
    }

    public static File b0(Context r3, String r4) {
        String r5 = d0();
        File r0 = new File(r5);
        if (r0.exists() == true) goto L15;
        c r1 = g;
        if (r1 == null) goto L7;
        r1.d(r5);
    L7:
        r0.mkdirs();
        File r6 = new File(r0.getAbsolutePath() + "/.nomedia");
        r6.createNewFile();     // Catch: IOException -> L12
        c r2 = g;     // Catch: IOException -> L12
        if (r2 == null) goto L15;
        r2.g(r6.getAbsolutePath());     // Catch: IOException -> L12
    L12:
        e = move-exception;
        com.yy.base.a.c("saved", "Empty Catch on createDir", new Object[]{e});
    L15:
        return new File(r0.getAbsolutePath() + File.separator + r4);
    }

    public static String c0(Context r8, String r9) {
        if (com.yy.base.a.b == false) goto L5;
        SystemClock.elapsedRealtime();
    L5:
        String r2 = "";
        if (f.a(r9) == false) goto L8;
        return "";
    L8:
        File r3 = new File(r9);
        int r5 = 0;
        if (r3.isFile() == false) goto L52;
        FileInputStream r4 = null;
    L37:
        th = th;
    L62:
        c r6 = g;     // Catch: Throwable -> L45
        if (r6 == null) goto L41;
        r6.j(r9, 0);     // Catch: Throwable -> L45
    L41:
        com.yy.base.a.c("YYFileUtils", "getTxtFileContent error! " + th, new Object[0]);     // Catch: Throwable -> L45
        if (r4 == null) goto L52;
        r4.close();     // Catch: Exception -> L35
    L66:
    L45:
        th = move-exception;
        if (r4 != null) goto L64;
    L51:
        throw th;
    L64:
        r4.close();     // Catch: Exception -> L49
    L49:
        e = move-exception;
        Log.e("YYFileUtils", "Empty Catch on getTxtFileContent", e);
        goto L51
    L12:
        if (r9.startsWith(r8.getFilesDir().getPath()) == false) goto L14;
        FileInputStream r10 = r8.openFileInput(O(r9));     // Catch: Throwable -> L37
    L15:
        r4 = r10;
        if (r4 == null) goto L26;
        BufferedReader r7 = new BufferedReader(new InputStreamReader(r4));     // Catch: Throwable -> L37
        StringBuffer r11 = new StringBuffer();     // Catch: Throwable -> L37
    L18:
        String r12 = r7.readLine();     // Catch: Throwable -> L37
        if (r12 == null) goto L21;
        r11.append(r12);     // Catch: Throwable -> L37
        r11.append("\n");     // Catch: Throwable -> L37
        goto L18
    L21:
        String r13 = r11.toString();     // Catch: Throwable -> L37
        r7.close();     // Catch: Throwable -> L24
        r2 = r13;
    L24:
        th = move-exception;
        r2 = r13;
        th = th;
    L26:
        c r14 = g;     // Catch: Throwable -> L37
        if (r14 == null) goto L32;
        if (r2 == null) goto L30;
        int r15 = r2.length();     // Catch: Throwable -> L37
    L31:
        r14.j(r9, r15);     // Catch: Throwable -> L37
        goto L32
    L30:
        r15 = 0;
    L32:
        if (r4 == null) goto L52;
        r4.close();     // Catch: Exception -> L35
        goto L66
    L14:
        r10 = new FileInputStream(r3);     // Catch: Throwable -> L37
    L35:
        e = move-exception;
        Log.e("YYFileUtils", "Empty Catch on getTxtFileContent", e);
    L52:
        c r16 = g;
        if (r16 == null) goto L57;
        if (r2 == null) goto L56;
        r5 = r2.length();
    L56:
        r16.j(r9, r5);
    L57:
        return r2;
    }

    @Deprecated
    public static String d0() {
        return W() + File.separator + "temp";
    }

    public static boolean e0(String r1) {
        if (p1.E(r1) == false) goto L7;
        return false;
    L7:
        return r1.startsWith("content://");
    }

    public static boolean f0(File r6) {
        if (r6 != null) goto L5;
        return false;
    L5:
        String r1 = r6.getAbsolutePath();
        b r2 = i;
        boolean r3 = true;
        if (r2 != null) goto L8;
    L10:
        boolean r4 = false;
    L11:
        if (r4 == false) goto L26;
        ArrayList<String> r5 = k;
        monitor-enter(r5);
    L23:
        th = move-exception;
        throw th;
    L15:
        if (r5.contains(r1) == true) goto L17;
        monitor-exit(r5);     // Catch: Throwable -> L23
        goto L26
    L17:
        if (com.yy.base.a.b == false) goto L19;
        com.yy.base.a.l("YYFileUtils", "judge dir exist use cache:%s", new Object[]{r1});     // Catch: Throwable -> L23
    L19:
        monitor-exit(r5);     // Catch: Throwable -> L23
        return true;
    L26:
        c r7 = g;
        if (r7 == null) goto L65;
        r7.d(r1);
    L65:
    L57:
        ArrayList<String> r8 = k;
        monitor-enter(r8);
        r8.remove(r1);     // Catch: Throwable -> L62
        return false;
    L62:
        th = move-exception;
        throw th;
    L30:
        if (i0(r6) == true) goto L32;
    L34:
        r3 = false;
    L35:
        if (r3 == false) goto L47;
        if (r4 == false) goto L47;
        ArrayList<String> r9 = k;     // Catch: Exception -> L57
        monitor-enter(r9);     // Catch: Exception -> L57
    L44:
        th = move-exception;
        throw th;     // Catch: Exception -> L57
    L40:
        if (r9.contains(r1) == true) goto L42;
        r9.add(r1);     // Catch: Throwable -> L44
    L42:
        monitor-exit(r9);     // Catch: Throwable -> L44
    L56:
        return r3;
    L47:
        if (r3 == true) goto L56;
        ArrayList<String> r10 = k;     // Catch: Exception -> L57
        monitor-enter(r10);     // Catch: Exception -> L57
        r10.remove(r1);     // Catch: Throwable -> L53
        monitor-exit(r10);     // Catch: Throwable -> L53
    L53:
        th = move-exception;
        throw th;     // Catch: Exception -> L57
    L32:
        if (h0(r6) == false) goto L34;
    L8:
        if (r2.b(r1) == false) goto L10;
        r4 = true;
        goto L11
    }

    static /* bridge */ /* synthetic */ ArrayList g() {
        return k;
    }

    public static boolean g0(String r2) {
        if (f.a(r2) == false) goto L8;
        return false;
    L8:
        return f0(new File(r2));
    L7:
        return false;
    }

    static /* bridge */ /* synthetic */ ArrayList h() {
        return j;
    }

    private static boolean h0(File r1) {
        if (r1 != null) goto L8;
        return false;
    L8:
        return r1.isDirectory();
    L7:
        return false;
    }

    static /* bridge */ /* synthetic */ c i() {
        return h;
    }

    private static boolean i0(File r1) {
        if (r1 != null) goto L8;
        return false;
    L8:
        return r1.exists();
    L7:
        return false;
    }

    public static boolean j(File r2, String r3, long r4) {
        if (r2 != null) goto L5;
    L24:
        return false;
    L5:
        if (r2.exists() == false) goto L24;
        if (r2.isFile() == false) goto L24;
        if (p1.E(r3) == true) goto L24;
        String r5 = N(r2, r4);     // Catch: IOException -> L17
        if (p1.E(r5) == false) goto L20;
        return false;
    L20:
        String r6 = r3.trim();
        Locale r7 = Locale.ENGLISH;
        if (r6.toLowerCase(r7).equals(r5.trim().toLowerCase(r7)) == false) goto L24;
        return true;
    L15:
        e = e;
    L19:
        e.printStackTrace();
    L17:
        e = e;
        r5 = "";
        goto L19
    }

    public static boolean j0(String r8) {
        if (f.a(r8) == false) goto L5;
        return false;
    L5:
        b r0 = i;
        boolean r2 = true;
        if (r0 != null) goto L8;
    L10:
        boolean r1 = false;
    L11:
        if (r1 == false) goto L26;
        ArrayList<String> r3 = j;
        monitor-enter(r3);
    L23:
        th = move-exception;
        throw th;
    L15:
        if (r3.contains(r8) == true) goto L17;
        monitor-exit(r3);     // Catch: Throwable -> L23
        goto L26
    L17:
        if (com.yy.base.a.b == false) goto L19;
        com.yy.base.a.l("YYFileUtils", "judge file exist use cache:%s", new Object[]{r8});     // Catch: Throwable -> L23
    L19:
        monitor-exit(r3);     // Catch: Throwable -> L23
        return true;
    L26:
        c r4 = g;
        if (r4 == null) goto L72;
        r4.d(r8);
    L72:
        File r5 = new File(r8);     // Catch: Exception -> L57
        if (i0(r5) == true) goto L32;
    L34:
        r2 = false;
    L35:
        if (r2 == false) goto L47;
        if (r1 == false) goto L47;
        ArrayList<String> r6 = j;     // Catch: Exception -> L57
        monitor-enter(r6);     // Catch: Exception -> L57
    L44:
        th = move-exception;
        throw th;     // Catch: Exception -> L57
    L40:
        if (r6.contains(r8) == true) goto L42;
        r6.add(r8);     // Catch: Throwable -> L44
    L42:
        monitor-exit(r6);     // Catch: Throwable -> L44
    L56:
        return r2;
    L47:
        if (r2 == true) goto L56;
        ArrayList<String> r7 = j;     // Catch: Exception -> L57
        monitor-enter(r7);     // Catch: Exception -> L57
        r7.remove(r8);     // Catch: Throwable -> L53
        monitor-exit(r7);     // Catch: Throwable -> L53
    L53:
        th = move-exception;
        throw th;     // Catch: Exception -> L57
    L32:
        if (r5.length() <= 0) goto L34;
    L57:
        ArrayList<String> r9 = j;
        monitor-enter(r9);
        r9.remove(r8);     // Catch: Throwable -> L62
        return false;
    L62:
        th = move-exception;
        throw th;
    L8:
        if (r0.a(r8) == false) goto L10;
        r1 = true;
        goto L11
    }

    public static boolean k(String r0, String r1) throws IOException {
        String r2 = n0.f(r0);
        if (r2 != null) goto L7;
        return false;
    L7:
        return r2.equals(r1);
    }

    public static boolean k0() {
        b r0 = i;
        if (r0 != null) goto L5;
    L7:
        return false;
    L5:
        if (r0.c() == false) goto L7;
        return true;
    }

    public static boolean l0(String r1) {
        if (p1.E(r1) == false) goto L7;
        return false;
    L7:
        return new File(r1).exists();
    }

    public static void m(Closeable r0) {
        if (r0 != null) goto L9;
        return;
    L9:
        r0.close();     // Catch: IOException -> L6
        return;
    L6:
        e = move-exception;
        e.printStackTrace();
    }

    public static boolean m0(String r2) {
        if (p1.E(r2) == false) goto L6;
        return false;
    L6:
        if (r2.startsWith(com.yy.base.utils.filestorage.b.l().h()) == false) goto L8;
    L13:
        return true;
    L8:
        if (r2.startsWith(com.yy.base.utils.filestorage.b.l().j()) == true) goto L13;
        if (r2.startsWith(com.yy.base.utils.filestorage.b.l().n()) == true) goto L13;
        if (r2.startsWith(com.yy.base.utils.filestorage.b.l().p()) == true) goto L13;
        return false;
    }

    public static void n(File r1, File r2) throws FileNotFoundException, IOException {
        o(r1, r2, new byte[65536]);
    }

    public static byte n0(String r1) {
        if (p1.E(r1) == false) goto L6;
        return 1;
    L6:
        c r0 = g;
        if (r0 == null) goto L9;
        r0.i(r1);
    L9:
        File r2 = new File(r1);
        if (r2.exists() == false) goto L14;
        return 2;
    L14:
        if (r2.mkdirs() == false) goto L17;
        return 0;
    L17:
        return 5;
    }

    private static void o(File r3, File r4, byte[] r5) throws FileNotFoundException, IOException {
        if (com.yy.base.a.b == false) goto L5;
        SystemClock.elapsedRealtime();
    L5:
        c r0 = g;
        if (r0 == null) goto L10;
        if (r3 == null) goto L10;
        if (r4 == null) goto L10;
        r0.b(r3.getPath(), r4.getPath());
    L10:
        FileInputStream r1 = new FileInputStream(r3);
        File r2 = r4.getParentFile();
        if (r2.exists() == true) goto L14;
        r2.mkdirs();
    L14:
        if (r4.isDirectory() == false) goto L16;
        r4 = new File(r4, r3.getName());
    L16:
        FileOutputStream r6 = new FileOutputStream(r4);
    L29:
        int r7 = r1.read(r5);     // Catch: Throwable -> L23 IOException -> L25
        if (r7 == (-1)) goto L21;
        r6.write(r5, 0, r7);     // Catch: Throwable -> L23 IOException -> L25
    L21:
        r1.close();
        r6.close();
        return;
    L23:
        th = move-exception;
        r1.close();
        r6.close();
        throw th;
    L25:
        e = move-exception;
        throw e;     // Catch: Throwable -> L23
    }

    public static w1 o0(String r2, boolean r3) throws Exception {
        c r0 = g;
        if (r0 == null) goto L5;
        r0.k(r2);
    L5:
        com.yy.base.utils.c.b(r2.substring(0, r2.lastIndexOf(File.separator)), true);
        File r1 = new File(r2);
        if (r1.exists() == true) goto L11;
        if (r1.createNewFile() == true) goto L11;
        r1 = null;
    L11:
        return new w1(r1, null, r3);
    }

    public static boolean p(Context r5, String r6, String r7, String r8) {
        c r0 = g;
        if (r0 == null) goto L5;
        r0.m(r6, "copy");
    L5:
        x(r7);
        InputStream r1 = null;
        InputStream r9 = r5.getAssets().open(r6);     // Catch: Throwable -> L24 IOException -> L26
    L67:
        File r3 = new File(r7, r6);     // Catch: Throwable -> L18 IOException -> L21
        FileOutputStream r10 = new FileOutputStream(r3);     // Catch: Throwable -> L18 IOException -> L21
    L63:
        v(r9, r10, new byte[4096]);     // Catch: Throwable -> L14 IOException -> L16
        J0(r3.getPath(), r8);     // Catch: Throwable -> L14 IOException -> L16
        if (r9 == null) goto L59;
        r9.close();     // Catch: IOException -> L45
    L59:
        r10.close();     // Catch: IOException -> L46
        return true;
    L70:
        return true;
    L16:
        e = e;
    L23:
        r1 = r9;
    L51:
        com.yy.base.a.c("FileUtil", "Failed to copy asset file: " + r6, new Object[]{e});     // Catch: Throwable -> L37
        if (r1 != null) goto L49;
    L33:
        if (r10 != null) goto L57;
    L35:
        return false;
    L57:
        r10.close();     // Catch: IOException -> L48
        goto L35
    L49:
        r1.close();     // Catch: IOException -> L32
    L37:
        th = th;
    L38:
        if (r1 != null) goto L53;
    L42:
        if (r10 == null) goto L71;
        r10.close();     // Catch: IOException -> L47
        throw th;
    L72:
        throw th;
    L71:
        throw th;
    L53:
        r1.close();     // Catch: IOException -> L41
    L14:
        th = th;
    L20:
        r1 = r9;
    L21:
        e = e;
        r10 = null;
    L18:
        th = th;
        r10 = null;
    L26:
        e = e;
        r10 = null;
    L24:
        th = th;
        r10 = null;
        goto L38
    }

    public static byte[] p0(File r6) {
        if (com.yy.base.a.b == false) goto L5;
        SystemClock.elapsedRealtime();
    L5:
        FileInputStream r1 = null;
    L23:
        e = e;
        FileInputStream r2 = null;
    L25:
        com.yy.base.a.b("YYFileUtils", "Some errors", new Object[]{e});     // Catch: Throwable -> L28
        v.b(r2);
    L27:
        return null;
    L28:
        th = th;
        r1 = r2;
    L30:
        v.b(r1);
        throw th;
    L21:
        th = th;
        goto L30
    L7:
        if (r6.exists() == false) goto L20;
        r2 = new FileInputStream(r6);     // Catch: Throwable -> L21 Exception -> L23
        byte[] r3 = v.a(r2);     // Catch: Exception -> L18 Throwable -> L28
        c r4 = g;     // Catch: Exception -> L18 Throwable -> L28
        if (r4 == null) goto L16;
        String r7 = r6.getPath();     // Catch: Exception -> L18 Throwable -> L28
        if (r3 == null) goto L14;
        int r5 = r3.length;     // Catch: Exception -> L18 Throwable -> L28
    L15:
        r4.j(r7, r5);     // Catch: Exception -> L18 Throwable -> L28
        goto L16
    L14:
        r5 = 0;
    L16:
        v.b(r2);
        return r3;
    L18:
        e = e;
        goto L25
    L20:
        v.b(null);
        goto L27
    }

    public static void q(File r9, File r10, boolean r11) throws IOException {
        if (r9.isDirectory() == false) goto L20;
        String[] r0 = r9.list();
        int r1 = 0;
    L6:
        if (r1 >= r0.length) goto L18;
        String r2 = r0[r1];
        File r3 = new File(r9.getAbsolutePath(), r2);
        if (r3.isDirectory() == false) goto L10;
        r(r3, r10.getAbsolutePath() + File.separatorChar + r2, r11);
    L17:
        r1 = r1 + 1;
        goto L6
    L10:
        File r4 = new File(r10, r2);
        if (r11 == true) goto L13;
    L16:
        n(r3, r4);
        goto L17
    L13:
        if (r4.exists() == false) goto L16;
        if (r3.lastModified() <= r4.lastModified()) goto L17;
    L18:
        return;
    L20:
        throw new IllegalArgumentException("Cannot copy contents of the file [" + r9.getAbsolutePath() + "]: specify a directory instead.");
    }

    public static byte[] q0(String r1) {
        if (p1.E(r1) == false) goto L7;
        return null;
    L7:
        return p0(new File(r1));
    }

    public static void r(File r1, String r2, boolean r3) throws IOException {
        if (r2 != null) goto L4;
        return;
    L4:
        if (r2.length() == 0) goto L9;
        q(r1, new File(r2), r3);
        return;
    }

    @Nullable
    public static byte[] r0(String r4) {
        InputStream r0 = null;
        InputStream r1 = com.yy.base.b.a().getAssets().open(r4);     // Catch: Throwable -> L12 Exception -> L14
        c r2 = g;     // Catch: Exception -> L10 Throwable -> L19
        if (r2 == null) goto L7;
        r2.m(r4, "read");     // Catch: Exception -> L10 Throwable -> L19
    L7:
        byte[] r5 = v.a(r1);     // Catch: Exception -> L10 Throwable -> L19
        v.b(r1);
        return r5;
    L10:
        e = e;
    L16:
        com.yy.base.a.d("YYFileUtils", e);     // Catch: Throwable -> L19
        v.b(r1);
        return null;
    L19:
        th = th;
        r0 = r1;
    L21:
        v.b(r0);
        throw th;
    L14:
        e = e;
        r1 = null;
    L12:
        th = th;
        goto L21
    }

    public static void s(File r3, File r4) throws IOException {
        if (com.yy.base.a.b == false) goto L5;
        SystemClock.elapsedRealtime();
    L5:
        if (r3 == null) goto L16;
        if (r4 == null) goto L17;
        c r0 = g;
        if (r0 == null) goto L12;
        r0.b(r3.getAbsolutePath(), r4.getAbsolutePath());
    L12:
        if (r4.exists() == false) goto L14;
        r4.delete();
    L14:
        r4.createNewFile();
        w(new FileInputStream(r3), new FileOutputStream(r4));
        return;
    L17:
        return;
    }

    @Nullable
    public static String s0(String r4) {
    L10:
        e = move-exception;
        Log.e("YYFileUtils", "printStackTrace", e);
        return null;
    L4:
        if (j0(r4) == true) goto L6;
        return null;
    L6:
        FileInputStream r1 = new FileInputStream(r4);     // Catch: IOException -> L10
        byte[] r2 = new byte[r1.available()];     // Catch: IOException -> L10
        r1.read(r2);     // Catch: IOException -> L10
        r1.close();     // Catch: IOException -> L10
        String r3 = new String(r2);     // Catch: IOException -> L10
        c r5 = g;     // Catch: IOException -> L10
        if (r5 == null) goto L9;
        r5.j(r4, r3.length());     // Catch: IOException -> L10
    L9:
        return r3;
    }

    public static boolean t(String r2, String r3) {
    L10:
        e = move-exception;
        com.yy.base.a.c("YYFileUtils", "lcy copy file failed: %s", new Object[]{e});
        return false;
    L4:
        if (b1.c() == true) goto L6;
    L8:
        s(new File(r2), new File(r3));     // Catch: Exception -> L10
    L9:
        return true;
    L6:
        if (e0(r2) == false) goto L8;
        u(Uri.parse(r2), r3);     // Catch: Exception -> L10
        goto L9
    }

    @Deprecated
    public static void t0(File r0) {
        if (r0 != null) goto L4;
        return;
    L4:
        C(r0);
    }

    public static boolean u(Uri r4, String r5) {
        InputStream r1 = com.yy.base.b.a().getContentResolver().openInputStream(r4);     // Catch: Exception -> L9
        if (r1 == null) goto L8;
        w(r1, new FileOutputStream(new File(r5)));     // Catch: Exception -> L9
        c r2 = g;     // Catch: Exception -> L9
        if (r2 == null) goto L8;
        r2.b(r4.getPath(), r5);     // Catch: Exception -> L9
    L8:
        return true;
    L9:
        e = move-exception;
        com.yy.base.a.c("YYFileUtils", "lcy copy file failed: %s", new Object[]{e});
        return false;
    }

    @Deprecated
    public static void u0(String r1) {
        t0(new File(r1));
    }

    static long v(InputStream r4, OutputStream r5, byte[] r6) throws IOException {
        long r0 = 0;
    L3:
        int r3 = r4.read(r6);
        if ((-1) == r3) goto L6;
        r5.write(r6, 0, r3);
        r0 = r0 + ((long) r3);
        goto L3
    L6:
        return r0;
    }

    public static void v0(String r11, String... r12) {
        File r0 = new File(r11);
        if (r0.isDirectory() == false) goto L30;
        File[] r13 = r0.listFiles();
        if (r13 != null) goto L7;
        return;
    L7:
        if (r13.length <= 0) goto L37;
        int r1 = r13.length;
        int r2 = 0;
    L9:
        if (r2 >= r1) goto L38;
        File r3 = r13[r2];
        String r4 = r3.getAbsolutePath();
        int r5 = r12.length;
        int r6 = 0;
    L11:
        boolean r7 = true;
        if (r6 >= r5) goto L23;
        String r8 = r12[r6];
        String r9 = File.separator;
        if (r8.endsWith(r9) == false) goto L17;
        r8 = r8.substring(0, r8.length() - 1);
    L17:
        if (r4.endsWith(r9) == false) goto L20;
        r4 = r4.substring(0, r8.length() - 1);
    L20:
        if (r4.equals(r8) == true) goto L24;
        r6 = r6 + 1;
    L24:
        if (r7 == true) goto L29;
        c r10 = g;
        if (r10 == null) goto L28;
        r10.n(r3.getPath());
    L28:
        B(r3);
    L29:
        r2 = r2 + 1;
        goto L9
    L23:
        r7 = false;
        goto L24
    L38:
        return;
    L37:
        return;
    }

    private static void w(InputStream r3, OutputStream r4) throws IOException {
        int r0 = r3.available();
        if (r0 != 0) goto L5;
        r0 = 4096;
    L7:
        byte[] r1 = new byte[r0];
    L8:
        int r2 = r3.read(r1);
        if (r2 == (-1)) goto L10;
        r4.write(r1, 0, r2);
        goto L8
    L10:
        r3.close();
        r4.flush();
        r4.close();
        return;
    L5:
        if (r0 < 1048576) goto L7;
        r0 = 1048576;
        goto L7
    }

    @Deprecated
    public static void w0(File r0) {
        if (r0 != null) goto L4;
        return;
    L4:
        C(r0);
    }

    public static void x(String r1) {
        c r0 = g;
        if (r0 == null) goto L5;
        r0.g(r1);
    L5:
        com.yy.base.utils.c.b(r1, true);
    }

    @Deprecated
    public static void x0(String r1) {
        if (f.a(r1) == true) goto L6;
        C(new File(r1));
        return;
    }

    public static w1 y(String r2) throws Exception {
        c r0 = g;
        if (r0 == null) goto L6;
        r0.g(r2);
    L6:
        return new w1(com.yy.base.utils.c.c(J(r2), O(r2)), null);
    }

    public static void y0(String r3, String r4) {
        File r0 = new File(r3);     // Catch: Exception -> L6
        String r5 = r0.getPath();     // Catch: Exception -> L6
        String r1 = r0.getName();     // Catch: Exception -> L6
        r0.renameTo(new File(r4));     // Catch: Exception -> L6
        c r6 = g;     // Catch: Exception -> L6
        if (r6 == null) goto L9;
        r6.f(r5, r1, r0.getName());     // Catch: Exception -> L6
        return;
    L9:
        return;
    }

    public static File z(String r1, boolean r2) {
        c r0 = g;
        if (r0 == null) goto L5;
        r0.g(r1);
    L5:
        File r3 = new File(r1);
        if (r2 == true) goto L11;
        if (r3.exists() == false) goto L11;
        r3.delete();
    L11:
        if (r3.exists() == false) goto L22;
    L21:
        return r3;
    L22:
        File r4 = r3.getParentFile();     // Catch: Exception -> L19
        if (r4 != null) goto L15;
    L17:
        r3.createNewFile();     // Catch: Exception -> L19
        goto L21
    L15:
        if (r4.exists() == true) goto L17;
        r4.mkdirs();     // Catch: Exception -> L19
    L19:
        e = move-exception;
        com.yy.base.a.d("YYFileUtils", e);
        goto L21
    }

    @Deprecated
    public static void z0(Bitmap r1, String r2, Bitmap.CompressFormat r3) throws Exception {
        A0(r1, r2, r3, 100);
    }

    public boolean N0(Bitmap r4, int r5) {
        if (r4 != null) goto L10;
        return false;
    L10:
        return r4.compress(Bitmap.CompressFormat.JPEG, r5, this.c);
    L7:
        th = move-exception;
        com.yy.base.a.d("YYFileUtils", th);
        return false;
    }

    public void l() {
        BufferedOutputStream r0 = this.c;     // Catch: IOException -> L9
        if (r0 == null) goto L5;
        r0.flush();     // Catch: IOException -> L9
        this.c.close();     // Catch: IOException -> L9
    L5:
        FileOutputStream r1 = this.b;     // Catch: IOException -> L9
        if (r1 == null) goto L12;
        r1.close();     // Catch: IOException -> L9
        return;
    L12:
        return;
    }
}
