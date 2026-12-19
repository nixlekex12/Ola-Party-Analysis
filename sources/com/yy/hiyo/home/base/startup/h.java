package com.yy.hiyo.home.base.startup;

import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.net.Uri;
import android.os.Build;
import android.os.Process;
import com.live.party.R;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.d1;
import com.yy.base.utils.p1;
import com.yy.hiidostatis.api.StatisContent;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

/* JADX INFO: loaded from: classes8.dex */
public class h {

    private static class a {
        public ZipFile a;
        public ZipEntry b;

        public a(ZipFile r1, ZipEntry r2) {
            this.a = r1;
            this.b = r2;
        }

        public String toString() {
            ZipFile r0 = this.a;
            if (r0 != null) goto L11;
            StringBuilder r1 = new StringBuilder();
            r1.append("  ");
            ZipEntry r2 = this.b;
            if (r2 == null) goto L8;
            String r3 = r2.toString();
        L9:
            r1.append(r3);
            return r1.toString();
        L8:
            r3 = "";
            goto L9
        L11:
            return r0.toString();
        }
    }

    public static /* synthetic */ void a(Context r0, DialogInterface r1, int r2) {
        i(r0, r1, r2);
    }

    public static /* synthetic */ void b() {
        h();
    }

    private static a c(Context r16, String[] r17, String r18) {
        String[] r2 = k(r16);
        int r3 = r2.length;
        int r5 = 0;
        ZipFile r7 = null;
        int r6 = 0;
    L3:
        if (r6 >= r3) goto L30;
        String r8 = r2[r6];
        int r0 = 0;
    L5:
        int r9 = r0 + 1;
        if (r0 >= 2) goto L11;
        r7 = new ZipFile(new File(r8), 1);     // Catch: IOException -> L9
    L9:
        e = move-exception;
        e.printStackTrace();
        r0 = r9;
    L11:
        if (r7 == null) goto L29;
        int r1 = 0;
    L14:
        int r10 = r1 + 1;
        if (r1 >= 2) goto L31;
        int r4 = r17.length;
        int r11 = 0;
    L17:
        if (r11 >= r4) goto L23;
        String r13 = "lib" + File.separatorChar + r17[r11] + File.separatorChar + r18;
        com.yy.base.logger.m.d("SoCheckUtil", "Looking for jniNameInApk = " + r13 + "  sourceDir =  " + r8, new Object[r5]);
        ZipEntry r12 = r7.getEntry(r13);
        if (r12 != null) goto L21;
        r11 = r11 + 1;
        r5 = 0;
        goto L17
    L21:
        return new a(r7, r12);
    L23:
        r1 = r10;
        goto L14
    L31:
        r7.close();     // Catch: IOException -> L27
    L27:
        e = move-exception;
        e.printStackTrace();
    L29:
        r6 = r6 + 1;
        r5 = 0;
        goto L3
    L30:
        return null;
    }

    public static boolean d(final Context r4) {
        a r0 = c(r4, m(), "libglide-webp.so");
        if (r0 == null) goto L24;
        ZipFile r5 = r0.a;
        if (r5 != null) goto L26;
    L23:
        return true;
    L26:
        r5.close();     // Catch: Exception -> L21
    L21:
        e = move-exception;
        com.yy.base.logger.m.e("SoCheckUtil", e);
        goto L23
    L24:
        com.yy.appbase.db.c.h();     // Catch: Throwable -> L7
        boolean r1 = false;
    L10:
        if (r1 == false) goto L12;
        d1.u("aab_so_error", true);
        new AlertDialog.Builder(r4).setTitle(R.string.install_error_title).setMessage(R.string.install_error_msg).setCancelable(false).setPositiveButton(R.string.install_error_go_googleplay, new f(r4)).show();
        return false;
    L12:
        if (d1.g("aab_so_error", false) == false) goto L14;
        d1.u("aab_so_error", false);
    L14:
        return true;
    L7:
        th = move-exception;
        com.yy.base.logger.m.e("SoCheckUtil", th);
        r1 = true;
        goto L10
    }

    private static String e(String[] r5) {
        String r0 = "";
        if (r5 == null) goto L7;
        int r1 = r5.length;
        int r2 = 0;
    L5:
        if (r2 >= r1) goto L7;
        r0 = r0 + r5[r2] + "/";
        r2 = r2 + 1;
    L7:
        return r0;
    }

    public static void f(Context r10, String r11) {
        if (com.yy.base.g.f == false) goto L5;
        com.yy.base.logger.m.d("SoCheckUtil", "so error e = " + r11, new Object[0]);
    L5:
        ArrayList r0 = new ArrayList();
        ZipFile r2 = null;
        String[] r12 = k(r10);
        int r3 = r12.length;
        int r4 = 0;
    L6:
        if (r4 >= r3) goto L25;
        String r5 = r12[r4];
        int r6 = 0;
    L8:
        int r7 = r6 + 1;
        if (r6 >= 2) goto L14;
        r2 = new ZipFile(new File(r5), 1);     // Catch: IOException -> L12
    L12:
        e = move-exception;
        e.printStackTrace();
        r6 = r7;
    L14:
        if (r2 == null) goto L24;
        Enumeration<? extends ZipEntry> r8 = r2.entries();
    L18:
        if (r8.hasMoreElements() == false) goto L24;
        String r9 = r8.nextElement().getName();
        if (p1.G(r9) == false) goto L18;
        if (r9.startsWith("lib/arm") == false) goto L18;
        r0.add(r9);
    L24:
        r4 = r4 + 1;
        goto L6
    L25:
        l(e(m()), r0.toString(), r11);
    }

    public static boolean g() {
        return d1.g("aab_so_error", false);
    }

    private static /* synthetic */ void h() {
        Process.killProcess(Process.myPid());
    }

    private static /* synthetic */ void i(Context r2, DialogInterface r3, int r4) {
        j();
        String r5 = r2.getPackageName();
        Intent r6 = new Intent("android.intent.action.VIEW");
        r6.setData(Uri.parse("https://play.google.com/store/apps/details?id=" + r5));
        r6.setPackage("com.android.vending");
        r2.startActivity(r6);     // Catch: Exception -> L5
    L7:
        u.r(new g(), 2000);
        return;
    L5:
        e = move-exception;
        e.printStackTrace();
        goto L7
    }

    public static void j() {
        StatisContent r0 = new StatisContent();
        r0.h("act", "hagoperf");
        r0.h("perftype", "go_gp");
        com.yy.yylite.commonbase.hiido.i.M(r0);
    }

    private static String[] k(Context r4) {
        ApplicationInfo r5 = r4.getApplicationInfo();
        String[] r0 = r5.splitSourceDirs;
        if (r0 == null) goto L9;
        if (r0.length == 0) goto L9;
        String[] r3 = new String[r0.length + 1];
        r3[0] = r5.sourceDir;
        System.arraycopy(r0, 0, r3, 1, r0.length);
        return r3;
    L9:
        return new String[]{r5.sourceDir};
    }

    private static void l(String r3, String r4, String r5) {
        StatisContent r0 = new StatisContent();
        r0.h("act", "hagoperf");
        r0.h("sfield", r3);
        r0.h("sfieldtwo", r4);
        r0.h("sfieldthree", r5);
        r0.h("perftype", "so_detail");
        com.yy.yylite.commonbase.hiido.i.M(r0);
    }

    public static String[] m() {
        String[] r0 = Build.SUPPORTED_ABIS;
        if (r0.length <= 0) goto L5;
        return r0;
    L5:
        String r1 = Build.CPU_ABI2;
        if (p1.E(r1) == true) goto L10;
        return new String[]{Build.CPU_ABI, r1};
    L10:
        return new String[]{Build.CPU_ABI};
    }
}
