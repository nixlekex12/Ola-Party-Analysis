package com.yy.hiidostatis.inner.util;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Build;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Iterator;
import okio.Segment;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes5.dex */
public class e {
    private static boolean a;
    private static boolean b;
    private static int c;
    private static final String[] d = null;
    private static final String[] e = null;
    private static final String[] f = null;
    private static final String[] g = null;
    private static final String[] h = null;
    private static final String[] i = null;
    private static final String[] j = null;

    public static class a {
        public int a;
        public long b;
        public int c;

        public a(String r1, String r2, String r3, String r4, String r5, String r6, String r7, String r8, String r9, String r10, String r11, String r12, String r13, String r14) {
            this.a = Integer.parseInt(r1, 16);
            this.b = Long.parseLong(r2, 16);
            this.c = Integer.parseInt(r3, 16);
        }

        static a a(String[] r16) {
            return new a(r16[1], r16[2], r16[3], r16[4], r16[5], r16[6], r16[7], r16[8], r16[9], r16[10], r16[11], r16[12], r16[13], r16[14]);
        }
    }

    static {
        d = new String[]{"15555215554", "15555215556", "15555215558", "15555215560", "15555215562", "15555215564", "15555215566", "15555215568", "15555215570", "15555215572", "15555215574", "15555215576", "15555215578", "15555215580", "15555215582", "15555215584"};
        e = new String[]{"000000000000000", "e21833235b6eef10", "012345678912345"};
        f = new String[]{"310260000000000"};
        g = new String[]{"/dev/socket/qemud", "/dev/qemu_pipe"};
        h = new String[]{"/system/lib/libc_malloc_debug_qemu.so", "/sys/qemu_trace", "/init.nox.rc", "/ueventd.nox.rc", "/etc/init.nox.sh"};
        i = new String[]{"/dev/socket/genyd", "/dev/socket/baseband_genyd"};
        j = new String[]{"goldfish"};
    }

    public static int a(Context r0) {
        k(r0);
        return c;
    }

    private static int b(Context r3) {
        int r0 = 0;
    L36:
        return 0;
    L4:
        if (f(r3) == false) goto L6;
        int r1 = 1;
    L8:
        if (g(r3) == false) goto L10;
        int r2 = 4;
    L11:
        int r4 = r1 | r2;     // Catch: Throwable -> L36
        if (d(r3) == false) goto L14;
        int r5 = 8;
    L15:
        int r6 = r5 | r4;     // Catch: Throwable -> L36
        if (e() == false) goto L18;
        int r7 = 16;
    L19:
        int r8 = r6 | r7;     // Catch: Throwable -> L36
        if (h() == false) goto L22;
        int r9 = 32;
    L23:
        int r10 = r8 | r9;     // Catch: Throwable -> L36
        if (j() == false) goto L26;
        int r11 = 64;
    L27:
        int r12 = r10 | r11;     // Catch: Throwable -> L36
        if (i() == false) goto L30;
        int r13 = TJ.FLAG_FORCESSE3;
    L31:
        int r14 = r12 | r13;     // Catch: Throwable -> L36
        if (c() == false) goto L35;
        r0 = 256;
    L35:
        return r14 | r0;
    L30:
        r13 = 0;
        goto L31
    L26:
        r11 = 0;
        goto L27
    L22:
        r9 = 0;
        goto L23
    L18:
        r7 = 0;
        goto L19
    L14:
        r5 = 0;
        goto L15
    L10:
        r2 = 0;
        goto L11
    L6:
        r1 = 0;
        goto L8
    }

    public static boolean c() throws IOException {
        boolean r0 = false;
        BufferedReader r1 = null;
        BufferedReader r2 = new BufferedReader(new InputStreamReader(new FileInputStream("/proc/net/tcp")), 1000);     // Catch: Throwable -> L26
        r2.readLine();     // Catch: Throwable -> L25
        ArrayList r3 = new ArrayList();     // Catch: Throwable -> L25
    L5:
        String r4 = r2.readLine();     // Catch: Throwable -> L25
        if (r4 == null) goto L8;
        r3.add(a.a(r4.split("\\W+")));     // Catch: Throwable -> L25
        goto L5
    L8:
        r2.close();     // Catch: Throwable -> L25
        Iterator r5 = r3.iterator();     // Catch: Throwable -> L25
    L10:
        if (r5.hasNext() == false) goto L14;
        a r6 = (a) r5.next();     // Catch: Throwable -> L25
        if (r6.b != 0) goto L10;
        int r7 = r6.c;     // Catch: Throwable -> L25
    L15:
        if (r7 == (-1)) goto L24;
        Iterator r8 = r3.iterator();     // Catch: Throwable -> L25
    L17:
        if (r8.hasNext() == false) goto L24;
        a r9 = (a) r8.next();     // Catch: Throwable -> L25
        if (r9.b == 0) goto L17;
        if (r9.c != r7) goto L17;
        r0 = true;
    L24:
        r2.close();
    L29:
        return r0;
    L14:
        r7 = -1;
    L25:
        r1 = r2;
    L27:
        if (r1 == null) goto L29;
        r1.close();
        goto L29
    }

    @SuppressLint({"NewApi"})
    public static boolean d(Context r5) {
        String r6 = Build.BRAND;
        String r0 = Build.DEVICE;
        String r1 = Build.MODEL;
        String r2 = Build.PRODUCT;
        if (r6.compareTo("generic") != 0) goto L5;
        return true;
    L5:
        if (r0.compareTo("generic") != 0) goto L7;
        return true;
    L7:
        if (r1.compareTo("sdk") != 0) goto L9;
        return true;
    L9:
        if (r2.compareTo("sdk") != 0) goto L12;
        return true;
    L12:
        if (Build.HARDWARE.compareTo("goldfish") == 0) goto L20;
        return false;
    L20:
        return true;
    }

    public static boolean e() {
        String[] r0 = i;
        int r1 = r0.length;
        int r3 = 0;
    L3:
        if (r3 >= r1) goto L9;
        if (new File(r0[r3]).exists() == true) goto L6;
        r3 = r3 + 1;
        goto L3
    L6:
        return true;
    L9:
        return false;
    }

    public static boolean f(Context r0) {
        return false;
    }

    public static boolean g(Context r0) {
        return false;
    }

    public static boolean h() {
        String[] r0 = g;
        int r1 = r0.length;
        int r3 = 0;
    L3:
        if (r3 >= r1) goto L9;
        if (new File(r0[r3]).exists() == true) goto L6;
        r3 = r3 + 1;
        goto L3
    L6:
        return true;
    L9:
        return false;
    }

    public static boolean i() {
        File[] r1 = {new File("/proc/tty/drivers"), new File("/proc/cpuinfo")};
        int r2 = 0;
    L3:
        if (r2 >= 2) goto L17;
        File r5 = r1[r2];
        if (r5.exists() == false) goto L16;
        if (r5.canRead() == false) goto L16;
        byte[] r6 = new byte[Segment.SHARE_MINIMUM];
        FileInputStream r7 = new FileInputStream(r5);     // Catch: Throwable -> L18
        r7.read(r6);     // Catch: Throwable -> L18
        r7.close();     // Catch: Throwable -> L18
    L10:
        String r8 = new String(r6);
        String[] r9 = j;
        int r10 = r9.length;
        int r11 = 0;
    L11:
        if (r11 >= r10) goto L16;
        if (r8.indexOf(r9[r11]) != (-1)) goto L14;
        r11 = r11 + 1;
        goto L11
    L14:
        return true;
    L16:
        r2 = r2 + 1;
        goto L3
    L17:
        return false;
    }

    public static boolean j() {
        String[] r0 = h;
        int r1 = r0.length;
        int r3 = 0;
    L3:
        if (r3 >= r1) goto L9;
        if (new File(r0[r3]).exists() == true) goto L6;
        r3 = r3 + 1;
        goto L3
    L6:
        return true;
    L9:
        return false;
    }

    private static void k(Context r1) {
        if (b == true) goto L13;
        int r2 = b(r1);     // Catch: Throwable -> L10
        c = r2;     // Catch: Throwable -> L10
        if (r2 <= 0) goto L7;
        boolean r3 = true;
    L8:
        a = r3;     // Catch: Throwable -> L10
        b = true;     // Catch: Throwable -> L10
        return;
    L7:
        r3 = false;
        goto L8
    L13:
        return;
    }

    public static boolean l(Context r0) {
        k(r0);
        return a;
    }
}
