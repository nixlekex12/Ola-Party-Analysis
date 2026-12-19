package com.huawei.hms.opendevice;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import com.huawei.hms.support.log.HMSLog;
import com.huawei.hms.utils.IOUtils;
import com.huawei.secure.android.common.encrypt.utils.BaseKeyUtil;
import com.huawei.secure.android.common.encrypt.utils.EncryptUtil;
import com.huawei.secure.android.common.encrypt.utils.RootKeyUtil;
import com.huawei.secure.android.common.encrypt.utils.WorkKeyCryptUtil;
import com.huawei.secure.android.common.util.IOUtil;
import com.live.party.R;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public abstract class c {
    public static final String a = "c";
    public static Map<String, String> b;
    public static final Object c = null;

    static {
        b = new HashMap();
        c = new Object();
    }

    public static String a() {
        return "2A57086C86EF54970C1E6EB37BFC72B1";
    }

    public static String a(String r1) {
        String r2 = b.get(r1);
        if (TextUtils.isEmpty(r2) == false) goto L6;
        return "";
    L6:
        return r2;
    }

    public static void a(String r2, Context r3) {
        String r4 = p.c(r3.getApplicationContext());
        if (TextUtils.isEmpty(r4) == false) goto L11;
        return;
    L11:
        StringBuilder r1 = new StringBuilder();     // Catch: IOException -> L9
        r1.append(r4);     // Catch: IOException -> L9
        r1.append("/files/s");     // Catch: IOException -> L9
        a("s", r2, r1.toString());     // Catch: IOException -> L9
        return;
    L9:
        HMSLog.e(a, "save keyS IOException.");
    }

    public static void a(String r3, String r4, String r5) throws IOException {
        HMSLog.i(a, "save local secret key.");
        BufferedWriter r0 = null;
        File r1 = new File(r5);     // Catch: Throwable -> L14
        s.a(r1);     // Catch: Throwable -> L14
        OutputStreamWriter r6 = new OutputStreamWriter(new FileOutputStream(r1), "UTF-8");     // Catch: Throwable -> L14
        BufferedWriter r2 = new BufferedWriter(r6);     // Catch: Throwable -> L12
        r2.write(r4);     // Catch: Throwable -> L10
        r2.flush();     // Catch: Throwable -> L10
        b.put(r3, r4);     // Catch: Throwable -> L10
        IOUtils.closeQuietly(r6);
        IOUtils.closeQuietly(r2);
        return;
    L10:
        th = th;
        r0 = r2;
    L16:
        IOUtils.closeQuietly(r6);
        IOUtils.closeQuietly(r0);
        throw th;
    L12:
        th = th;
    L14:
        th = th;
        r6 = null;
        goto L16
    }

    public static void a(String r3, String r4, String r5, String r6, String r7, Context r8) {
        String r9 = p.c(r8.getApplicationContext());
        if (TextUtils.isEmpty(r9) == false) goto L27;
        return;
    L27:
        StringBuilder r1 = new StringBuilder();     // Catch: IOException -> L25
        r1.append(r9);     // Catch: IOException -> L25
        r1.append("/files/math/m");     // Catch: IOException -> L25
        a("m", r3, r1.toString());     // Catch: IOException -> L25
        StringBuilder r0 = new StringBuilder();     // Catch: IOException -> L25
        r0.append(r9);     // Catch: IOException -> L25
        r0.append("/files/panda/p");     // Catch: IOException -> L25
        a("p", r4, r0.toString());     // Catch: IOException -> L25
        StringBuilder r10 = new StringBuilder();     // Catch: IOException -> L25
        r10.append(r9);     // Catch: IOException -> L25
        r10.append("/files/panda/d");     // Catch: IOException -> L25
        a("d", r5, r10.toString());     // Catch: IOException -> L25
        StringBuilder r11 = new StringBuilder();     // Catch: IOException -> L25
        r11.append(r9);     // Catch: IOException -> L25
        r11.append("/files/math/t");     // Catch: IOException -> L25
        a("t", r6, r11.toString());     // Catch: IOException -> L25
        StringBuilder r12 = new StringBuilder();     // Catch: IOException -> L25
        r12.append(r9);     // Catch: IOException -> L25
        r12.append("/files/s");     // Catch: IOException -> L25
        a("s", r7, r12.toString());     // Catch: IOException -> L25
        return;
    L25:
        HMSLog.e(a, "save key IOException.");
    }

    public static byte[] a(Context r2) {
        byte[] r0 = a.a(r2.getString(R.string.push_cat_head));
        byte[] r3 = a.a(r2.getString(R.string.push_cat_body));
        byte[] r1 = a.a(a());
        return a(a(a(r0, r3), r1));
    }

    public static byte[] a(String r8, String r9, String r10, String r11) {
        if (Build.VERSION.SDK_INT < 26) goto L6;
        return BaseKeyUtil.exportRootKey(r8, r9, r10, r11, 32, true);
    L6:
        return BaseKeyUtil.exportRootKey(r8, r9, r10, r11, 32, false);
    }

    public static byte[] a(byte[] r2) {
        int r0 = 0;
        if (r2 == null) goto L12;
        if (r2.length == 0) goto L12;
    L8:
        if (r0 >= r2.length) goto L10;
        r2[r0] = (byte) (r2[r0] >> 2);
        r0 = r0 + 1;
        goto L8
    L10:
        return r2;
    L12:
        return new byte[0];
    }

    public static byte[] a(byte[] r5, byte[] r6) {
        int r0 = 0;
        if (r5 == null) goto L19;
        if (r6 == null) goto L19;
        if (r5.length == 0) goto L19;
        if (r6.length == 0) goto L19;
        int r1 = r5.length;
        if (r1 != r6.length) goto L13;
        byte[] r2 = new byte[r1];
    L15:
        if (r0 >= r1) goto L17;
        r2[r0] = (byte) (r5[r0] ^ r6[r0]);
        r0 = r0 + 1;
        goto L15
    L17:
        return r2;
    L13:
        return new byte[0];
    L19:
        return new byte[0];
    }

    public static String b(Context r3) {
        if (i() == true) goto L5;
        HMSLog.i(a, "work key is empty, execute init.");
        c(r3);
    L5:
        String r0 = WorkKeyCryptUtil.decryptWorkKey(f(), b());
        if (t.a(new String[]{r0}) == false) goto L9;
        return r0;
    L9:
        return e(r3);
    }

    public static byte[] b() {
        return a(d(), e(), c(), g());
    }

    public static String c() {
        return a("d");
    }

    public static void c(Context r12) {
        Object r0 = c;
        monitor-enter(r0);
        d(r12.getApplicationContext());     // Catch: Throwable -> L23
        if (i() == true) goto L8;
        StringBuilder r2 = new StringBuilder();     // Catch: Throwable -> L23
        r2.append(p.c(r12.getApplicationContext()));     // Catch: Throwable -> L23
        r2.append("/shared_prefs/LocalAvengers.xml");     // Catch: Throwable -> L23
        File r1 = new File(r2.toString());     // Catch: Throwable -> L23
        if (r1.exists() == false) goto L18;
        IOUtil.deleteSecure(r1);     // Catch: Throwable -> L23
        HMSLog.i(a, "destroy C, delete file LocalAvengers.xml.");     // Catch: Throwable -> L23
    L18:
        byte[] r3 = EncryptUtil.generateSecureRandom(32);     // Catch: Throwable -> L23
        byte[] r4 = EncryptUtil.generateSecureRandom(32);     // Catch: Throwable -> L23
        byte[] r5 = EncryptUtil.generateSecureRandom(32);     // Catch: Throwable -> L23
        byte[] r6 = EncryptUtil.generateSecureRandom(32);     // Catch: Throwable -> L23
        String r7 = a.a(r3);     // Catch: Throwable -> L23
        String r8 = a.a(r4);     // Catch: Throwable -> L23
        String r9 = a.a(r5);     // Catch: Throwable -> L23
        String r10 = a.a(r6);     // Catch: Throwable -> L23
        a(r7, r8, r9, r10, WorkKeyCryptUtil.encryptWorkKey(a.a(EncryptUtil.generateSecureRandom(32)), a(r7, r8, r9, r10)), r12);     // Catch: Throwable -> L23
        HMSLog.i(a, "generate D.");     // Catch: Throwable -> L23
        monitor-exit(r0);     // Catch: Throwable -> L23
        return;
    L8:
        HMSLog.i(a, "The local secret is already in separate file mode.");     // Catch: Throwable -> L23
        monitor-exit(r0);     // Catch: Throwable -> L23
        return;
    L23:
        th = move-exception;
        throw th;
    }

    public static String d() {
        return a("m");
    }

    public static void d(Context r6) {
        if (i() == false) goto L6;
        HMSLog.i(a, "secretKeyCache not empty.");
        return;
    L6:
        b.clear();
        String r7 = p.c(r6);
        if (TextUtils.isEmpty(r7) == true) goto L12;
        String r0 = s.a(r7 + "/files/math/m");
        String r1 = s.a(r7 + "/files/panda/p");
        String r2 = s.a(r7 + "/files/panda/d");
        String r3 = s.a(r7 + "/files/math/t");
        String r8 = s.a(r7 + "/files/s");
        if (t.a(new String[]{r0, r1, r2, r3, r8}) == false) goto L13;
        b.put("m", r0);
        b.put("p", r1);
        b.put("d", r2);
        b.put("t", r3);
        b.put("s", r8);
        return;
    L13:
        return;
    }

    public static String e() {
        return a("p");
    }

    public static synchronized String e(Context r11) {
        monitor-enter(c.class);
        String r1 = WorkKeyCryptUtil.decryptWorkKey(f(), b());     // Catch: Throwable -> L22
        if (t.a(new String[]{r1}) == false) goto L9;
        HMSLog.i(a, "keyS has been upgraded, no require operate again.");     // Catch: Throwable -> L22
        monitor-exit(c.class);
        return r1;
    L9:
        String r2 = WorkKeyCryptUtil.decryptWorkKey(f(), h());     // Catch: Throwable -> L22
        if (t.a(new String[]{r2}) == false) goto L14;
        HMSLog.i(a, "keyS is encrypt by RootKeyUtil, upgrade encrypt mode.");     // Catch: Throwable -> L22
        a(WorkKeyCryptUtil.encryptWorkKey(r2, b()), r11);     // Catch: Throwable -> L22
        monitor-exit(c.class);
        return r2;
    L14:
        String r3 = WorkKeyCryptUtil.decryptWorkKey(f(), BaseKeyUtil.exportRootKey(d(), e(), c(), g(), 32, false));     // Catch: Throwable -> L22
        if (t.a(new String[]{r3}) == false) goto L19;
        HMSLog.i(a, "keyS is encrypt by ExportRootKey with sha1, upgrade encrypt mode to sha256.");     // Catch: Throwable -> L22
        a(WorkKeyCryptUtil.encryptWorkKey(r3, b()), r11);     // Catch: Throwable -> L22
        monitor-exit(c.class);
        return r3;
    L19:
        HMSLog.e(a, "all mode unable to decrypt root key.");     // Catch: Throwable -> L22
        monitor-exit(c.class);
        return "";
    L22:
        th = move-exception;
        throw th;
    }

    public static String f() {
        return a("s");
    }

    public static String g() {
        return a("t");
    }

    public static RootKeyUtil h() {
        return RootKeyUtil.newInstance(d(), e(), c(), g());
    }

    public static boolean i() {
        return !TextUtils.isEmpty(f());
    }
}
