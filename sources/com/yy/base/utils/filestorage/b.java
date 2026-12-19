package com.yy.base.utils.filestorage;

import android.annotation.SuppressLint;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.Uri;
import android.os.Environment;
import androidx.core.content.ContextCompat;
import com.yy.base.f;
import com.yy.base.utils.b1;
import com.yy.base.utils.p1;
import com.yy.base.utils.w1;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;

/* JADX INFO: loaded from: classes5.dex */
public class b extends e {

    @SuppressLint({"StaticFieldLeak"})
    private static final b l = null;
    private static String m;
    private static String n;
    private static String o;
    private static String p;
    public static String q;
    private static volatile boolean r;
    private static volatile boolean s;
    private static File t;
    private static File u;
    BroadcastReceiver a;
    volatile boolean b;
    volatile boolean c;
    private Context d;
    private volatile boolean e;
    private c f;
    private volatile long g;
    private volatile long h;
    private volatile long i;
    private volatile long j;
    private volatile boolean k;

    class a extends BroadcastReceiver {
        final /* synthetic */ b a;

        a(b r1) {
            this.a = r1;
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context r2, Intent r3) {
            com.yy.base.a.l("ExternalStorageReceiver", "Storage: " + r3.getData(), new Object[0]);
            this.a.I();
        }
    }

    static {
        l = new b();
        r = false;
        s = false;
        t = null;
        u = null;
    }

    public b() {
        this.g = -1;
        this.h = -1;
        this.i = -1;
        this.j = -1;
    }

    private void H() {
        if (this.d != null) goto L6;
        com.yy.base.a.c("FileStorageUtils", "mContext null when startWatchingExternalStorage", new Object[0]);
        return;
    L6:
        this.a = new a(this);
        IntentFilter r0 = new IntentFilter();
        r0.addAction("android.intent.action.MEDIA_MOUNTED");
        r0.addAction("android.intent.action.MEDIA_REMOVED");
        this.d.registerReceiver(this.a, r0);
    }

    private void J(String r5) {
        if (com.yy.base.a.b == false) goto L21;
        String r0 = File.separator;     // Catch: Exception -> L17
        if (r5.startsWith(r0) == true) goto L16;
        if (r5.endsWith(r0) == true) goto L14;
        if (r5.split(r0).length > 3) goto L12;
        return;
    L12:
        throw new IllegalArgumentException(String.format("dir max depth is over 3 : %s", new Object[]{r5}));     // Catch: Exception -> L17
    L14:
        throw new IllegalArgumentException("uniqueDirName can not end with '/'");     // Catch: Exception -> L17
    L16:
        throw new IllegalArgumentException("uniqueDirName can not start with '/'");     // Catch: Exception -> L17
    L17:
        e = move-exception;
        e.printStackTrace();
        return;
    }

    public static /* synthetic */ void e(b r0) {
        r0.H();
    }

    private static File f(boolean r2) {
        if (r2 == false) goto L12;
        if (w1.k0() == false) goto L9;
        File r3 = t;
        if (r3 == null) goto L9;
        return r3;
    L9:
        File r4 = l().d(true, "filecache");
        t = r4;
        return r4;
    L12:
        if (w1.k0() == false) goto L16;
        File r5 = u;
        if (r5 == null) goto L16;
        return r5;
    L16:
        File r6 = l().d(false, "filecache");
        if (w1.k0() == true) goto L19;
    L21:
        return r6;
    L19:
        if (r6.exists() == false) goto L21;
        u = r6;
        goto L21
    }

    public static b l() {
        return l;
    }

    @SuppressLint({"IfUsage"})
    private String s(boolean r5, int r6) {
        if (r5 == false) goto L10;
        if (r6 == 0) goto L6;
        if (r6 != 1) goto L17;
        return p();
    L17:
        throw new IllegalArgumentException(String.format("can not get root dir: internal %s , dirType %s", new Object[]{Boolean.valueOf(r5), Integer.valueOf(r6)}));
    L6:
        return n();
    L10:
        if (r6 == 0) goto L12;
        if (r6 != 1) goto L17;
        return j();
    L12:
        return h();
    }

    @Deprecated
    public static boolean w() {
        return false;
    }

    public static boolean z(Context r1) {
        if (ContextCompat.checkSelfPermission(r1, "android.permission.WRITE_EXTERNAL_STORAGE") != 0) goto L5;
        return true;
    L5:
        return false;
    }

    public void A(boolean r1) {
        if (r1 == false) goto L5;
        this.k = false;
        return;
    }

    public synchronized String B(boolean r2, String r3) {
        monitor-enter(this);
        File r0 = new File(f(r2), r3);     // Catch: Throwable -> L8
        if (r0.exists() == false) goto L6;
        w1.B(r0);     // Catch: Throwable -> L8
    L6:
        monitor-exit(this);
        return "";
    L8:
        th = move-exception;
        throw th;
    }

    public synchronized boolean C(Object r6, String r7) {
        monitor-enter(this);
    L42:
        th = move-exception;
        throw th;
    L5:
        if (p1.E(r7) == false) goto L8;
        monitor-exit(this);
        return false;
    L8:
        if (r6 != null) goto L12;
        monitor-exit(this);
        return false;
    L12:
        ObjectOutputStream r3 = null;
        File r4 = new File(f(true), r7);     // Catch: Throwable -> L42
        r4.delete();     // Catch: Throwable -> L25 IOException -> L27
        r4.createNewFile();     // Catch: Throwable -> L25 IOException -> L27
        ObjectOutputStream r8 = new ObjectOutputStream(new FileOutputStream(r4));     // Catch: Throwable -> L25 IOException -> L27
        r8.writeObject(r6);     // Catch: Throwable -> L21 IOException -> L23
        r8.close();     // Catch: Exception -> L17 Throwable -> L42
    L19:
        monitor-exit(this);
        return true;
    L17:
        e = move-exception;
        e.printStackTrace();     // Catch: Throwable -> L42
        goto L19
    L23:
        e = e;
        r3 = r8;
    L28:
        com.yy.base.a.d("FileStorageUtils", e);     // Catch: Throwable -> L25
        if (r3 != null) goto L47;
    L34:
        monitor-exit(this);
        return false;
    L47:
        r3.close();     // Catch: Exception -> L32 Throwable -> L42
    L32:
        e = move-exception;
        e.printStackTrace();     // Catch: Throwable -> L42
    L21:
        th = th;
        r3 = r8;
    L36:
        if (r3 != null) goto L49;
    L41:
        throw th;     // Catch: Throwable -> L42
    L49:
        r3.close();     // Catch: Exception -> L39 Throwable -> L42
    L39:
        e = move-exception;
        e.printStackTrace();     // Catch: Throwable -> L42
    L25:
        th = th;
    L27:
        e = e;
        goto L28
    }

    public synchronized boolean D(boolean r5, String r6, String r7) {
        monitor-enter(this);
    L20:
        th = move-exception;
        throw th;
    L5:
        if (p1.E(r7) == false) goto L8;
        monitor-exit(this);
        return false;
    L8:
        if (r6 != null) goto L10;
        r6 = "";
    L10:
        File r0 = new File(f(r5), r7);     // Catch: Throwable -> L20
        w1.R0(r0, r6.getBytes(), false);     // Catch: IOException -> L16 Throwable -> L20
        if (com.yy.base.a.b == false) goto L14;
        com.yy.base.a.l("FileStorageUtils", "save file %s str length %d", new Object[]{r0.getAbsolutePath(), Integer.valueOf(r6.length())});     // Catch: IOException -> L16 Throwable -> L20
    L14:
        monitor-exit(this);
        return true;
    L16:
        e = move-exception;
        com.yy.base.a.d("FileStorageUtils", e);     // Catch: Throwable -> L20
        return false;
    }

    @Deprecated
    public void E(Context r1) {
    }

    public void F(c r1) {
        this.f = r1;
    }

    public void G() {
        if (this.e == true) goto L6;
        I();
        f.j(new com.yy.base.utils.filestorage.a(this), 10000);
        this.e = true;
        return;
    }

    public void I() {
        String r0 = Environment.getExternalStorageState();
        if ("mounted".equals(r0) == false) goto L6;
        this.c = true;
        this.b = true;
        return;
    L6:
        if ("mounted_ro".equals(r0) == false) goto L8;
        this.b = true;
        this.c = false;
        return;
    L8:
        this.c = false;
        this.b = false;
    }

    @Override // com.yy.base.utils.filestorage.IFileStorage
    public File a(String r7) {
        return g(r7, true, true, false, 1);
    }

    @Override // com.yy.base.utils.filestorage.IFileStorage
    public File b(String r7) {
        return g(r7, true, false, false, 0);
    }

    @Override // com.yy.base.utils.filestorage.e
    @Deprecated
    public /* bridge */ /* synthetic */ File c(boolean r1, String r2) {
        return super.c(r1, r2);
    }

    @Override // com.yy.base.utils.filestorage.e
    @Deprecated
    public /* bridge */ /* synthetic */ File d(boolean r1, String r2) {
        return super.d(r1, r2);
    }

    public File g(String r3, boolean r4, boolean r5, boolean r6, int r7) {
        if (p1.E(r3) == true) goto L27;
        J(r3);
        String r8 = s(r5, r7);
        StringBuilder r9 = new StringBuilder();
        r9.append(r8);
        String r10 = File.separator;
        r9.append(r10);
        r9.append(r3);
        String r11 = r9.toString();
        c r12 = this.f;
        if (r12 == null) goto L10;
        if (r6 == false) goto L10;
        if (r12.getUid() <= 0) goto L10;
        r11 = r11 + r10 + this.f.getUid();
    L10:
        String r13 = r11.intern();
        monitor-enter(r13);
        File r14 = new File(r11);     // Catch: Throwable -> L23
        if (w1.f0(r14) == false) goto L15;
    L21:
        monitor-exit(r13);     // Catch: Throwable -> L23
        return r14;
    L15:
        if (r14.mkdirs() == true) goto L21;
        String r15 = String.format("Can't create dir: %s", new Object[]{r14.getAbsolutePath()});     // Catch: Throwable -> L23
        if (com.yy.base.a.b == true) goto L20;
        com.yy.base.a.c("FileStorageUtils", r15, new Object[0]);     // Catch: Throwable -> L23
        goto L21
    L20:
        throw new RuntimeException(r15);     // Catch: Throwable -> L23
    L23:
        th = move-exception;
        throw th;
    L27:
        throw new IllegalArgumentException("dir name can not be null");
    }

    public String h() {
        Context r0 = this.d;
        if (r0 != null) goto L6;
        r0 = com.yy.base.b.a();
    L6:
        if (o != null) goto L17;
        File r1 = r0.getExternalCacheDir();
        if (r1 != null) goto L14;
        String r2 = m;
        if (r2 != null) goto L13;
        r2 = r0.getCacheDir().getAbsolutePath();
    L13:
        o = r2;
    L15:
        com.yy.base.a.l("FileStorageUtils", "getExternalCacheRootDir:%s", new Object[]{o});
        goto L17
    L14:
        o = r1.getAbsolutePath();
    L17:
        return o;
    }

    public File i(String r7) {
        return g(r7, true, false, false, 1);
    }

    public String j() {
        Context r0 = this.d;
        if (r0 != null) goto L6;
        r0 = com.yy.base.b.a();
    L6:
        if (p != null) goto L16;
        File r1 = r0.getExternalFilesDir(null);
        if (r1 != null) goto L14;
        String r2 = n;
        if (r2 != null) goto L13;
        r2 = r0.getFilesDir().getAbsolutePath();
    L13:
        p = r2;
        goto L16
    L14:
        String r3 = r1.getAbsolutePath();
        p = r3;
        com.yy.base.a.l("FileStorageUtils", "context.externalFilesDir:%s", new Object[]{r3});
    L16:
        return p;
    }

    public File k(String r2) {
        if (com.yy.base.a.b == false) goto L7;
        return i(r2);
    L7:
        return a(r2);
    }

    public File m(String r7) {
        return g(r7, true, true, false, 0);
    }

    public String n() {
        Context r1 = this.d;
        if (r1 != null) goto L6;
        r1 = com.yy.base.b.a();
    L6:
        if (m != null) goto L14;
        m = r1.getCacheDir().getAbsolutePath();     // Catch: Exception -> L10
    L12:
        com.yy.base.a.l("FileStorageUtils", "getInternalCacheRootDir:%s", new Object[]{m});
    L10:
        e = move-exception;
        m = h();
        com.yy.base.a.c("FileStorageUtils", "getInternalCacheRootDir error", new Object[]{e});
    L14:
        return m;
    }

    public File o(String r7) {
        return g(r7, true, true, true, 1);
    }

    public String p() {
        Context r1 = this.d;
        if (r1 != null) goto L6;
        r1 = com.yy.base.b.a();
    L6:
        if (n != null) goto L14;
        n = r1.getFilesDir().getAbsolutePath();     // Catch: Exception -> L10
    L12:
        com.yy.base.a.l("FileStorageUtils", "getInternalFileRootDir:%s", new Object[]{n});
    L10:
        e = move-exception;
        n = j();
        com.yy.base.a.c("FileStorageUtils", "getInternalFileRootDir error", new Object[]{e});
    L14:
        return n;
    }

    public String q(String r5, String r6) {
        if (p1.G(r5) == true) goto L5;
    L22:
        return r6;
    L5:
        if (b1.c() == false) goto L22;
        if (w1.e0(r5) == false) goto L22;
        if (r6 != null) goto L23;
        return "";
    L23:
        String[] r7 = r6.split("/");     // Catch: Exception -> L19
        if (r7.length != 0) goto L14;
        return "";
    L14:
        File r1 = new File(l().b("music"), r7[r7.length - 1]);     // Catch: Exception -> L19
        if (r1.exists() == true) goto L17;
        w1.u(Uri.parse(r5), r1.getAbsolutePath());     // Catch: Exception -> L19
    L17:
        return r1.getAbsolutePath();
    L19:
        e = move-exception;
        com.yy.base.a.c("FileStorageUtils", e.getMessage(), new Object[0]);
        return "";
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v2, types: [java.io.ObjectInputStream] */
    public synchronized Object r(String r4) {
        monitor-enter(this);
    L40:
        th = move-exception;
        throw th;
    L4:
        ?? r1 = 0;
        if (p1.E(r4) == false) goto L45;
        monitor-exit(this);
        return null;
    L45:
    L32:
        th = th;
        r1 = r4;
    L34:
        if (r1 != 0) goto L43;
    L39:
        throw th;     // Catch: Throwable -> L40
    L43:
        r1.close();     // Catch: IOException -> L37 Throwable -> L40
    L37:
        e = move-exception;
        e.printStackTrace();     // Catch: Throwable -> L40
        goto L39
    L53:
        ObjectInputStream r5 = new ObjectInputStream(new FileInputStream(new File(f(true), r4)));     // Catch: Throwable -> L20 Exception -> L22
        Object r0 = r5.readObject();     // Catch: Exception -> L18 Throwable -> L32
        r5.close();     // Catch: IOException -> L14 Throwable -> L40
    L16:
        monitor-exit(this);
        return r0;
    L14:
        e = move-exception;
        e.printStackTrace();     // Catch: Throwable -> L40
    L18:
        e = e;
    L24:
        e.printStackTrace();     // Catch: Throwable -> L32
        if (r5 != null) goto L50;
    L30:
        monitor-exit(this);
        return null;
    L50:
        r5.close();     // Catch: IOException -> L28 Throwable -> L40
    L28:
        e = move-exception;
        e.printStackTrace();     // Catch: Throwable -> L40
        goto L30
    L22:
        e = e;
        r5 = null;
    L20:
        th = th;
        goto L34
    }

    public synchronized String t(boolean r6, String r7) {
        monitor-enter(this);
        File r0 = new File(f(r6), r7);     // Catch: Throwable -> L18
        String r8 = "";
        if (r0.exists() == true) goto L22;
    L16:
        monitor-exit(this);
        return r8;
    L22:
        String r9 = new String(w1.G(r0));     // Catch: IOException -> L12 Throwable -> L18
    L10:
        IOException e = e;
    L14:
        com.yy.base.a.d("FileStorageUtils", e);     // Catch: Throwable -> L18
    L15:
        r8 = r9;
        goto L16
    L7:
        if (com.yy.base.a.b == false) goto L15;
        com.yy.base.a.l("FileStorageUtils", "get file %s str length %d", new Object[]{r0.getAbsolutePath(), Integer.valueOf(r9.length())});     // Catch: IOException -> L10 Throwable -> L18
    L12:
        e = move-exception;
        r9 = "";
        e = e;
    L18:
        th = move-exception;
        throw th;
    }

    public File u() {
        return g("tmp", true, false, false, 0);
    }

    public void v(Context r1, String r2) {
        this.d = r1;
        q = r2;
    }

    public boolean x() {
        G();
        return this.b;
    }

    public boolean y() {
        G();
        return this.c;
    }
}
