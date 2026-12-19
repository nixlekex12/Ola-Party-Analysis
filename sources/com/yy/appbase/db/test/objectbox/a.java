package com.yy.appbase.db.test.objectbox;

import android.util.Log;
import com.yy.appbase.data.ChatSessionDBBean;
import com.yy.appbase.data.l;
import com.yy.base.g;
import io.objectbox.BoxStore;
import java.io.File;
import java.io.IOException;
import java.util.Random;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public abstract class a {
    private static boolean e;
    private static boolean f;
    protected File a;
    protected BoxStore b;
    protected Random c;
    protected boolean d;

    static {
    }

    public a() {
        this.c = new Random();
    }

    private boolean d(File r4) {
        boolean r0 = r4.delete();
        if (r0 == true) goto L5;
        r4.deleteOnExit();
        h("Could not delete " + r4.getAbsolutePath());
    L5:
        return r0;
    }

    private static synchronized void g() {
        monitor-enter(a.class);
    L12:
        th = move-exception;
        throw th;
    L5:
        if (f == false) goto L15;
    L10:
        monitor-exit(a.class);
        return;
    L15:
        com.getkeepsafe.relinker.b.b(g.b, "objectbox-jni", null, null);     // Catch: Exception -> L8 Throwable -> L12
        f = true;     // Catch: Exception -> L8 Throwable -> L12
    L8:
        e = move-exception;
        Log.e("AbstractObjectBoxTest", "loadLibrary error", e);     // Catch: Throwable -> L12
        goto L10
    }

    protected BoxStore a() {
        return b(false);
    }

    protected BoxStore b(boolean r1) {
        return c(r1).a();
    }

    protected io.objectbox.c c(boolean r2) {
        return l.e0().e(this.a);
    }

    protected void e() {
        File r0 = this.a;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.exists() == false) goto L13;
        File[] r1 = this.a.listFiles();
        int r2 = r1.length;
        int r3 = 0;
    L7:
        if (r3 >= r2) goto L9;
        d(r1[r3]);
        r3 = r3 + 1;
        goto L7
    L9:
        d(this.a);
        return;
    }

    protected io.objectbox.a<ChatSessionDBBean> f() {
        return this.b.d(ChatSessionDBBean.class);
    }

    protected void h(String r2) {
        System.err.println(r2);
    }

    protected void i(@Nullable String r2, Exception r3) {
        if (r2 == null) goto L4;
        System.err.println(r2);
    L4:
        r3.printStackTrace();
    }

    protected void j() throws IOException {
        g();
        boolean r1 = false;
        File r0 = com.yy.base.utils.filestorage.b.l().d(false, "object-store-test");
        r0.delete();
        this.a = r0;
        if (e == true) goto L5;
        System.out.println("ObjectBox Java version: " + BoxStore.R());
        System.out.println("ObjectBox Core version: " + BoxStore.V());
        System.out.println("First DB dir: " + this.a);
        e = true;
    L5:
        this.b = a();
        if (System.getProperty("extensive-tests") == null) goto L8;
        r1 = true;
    L8:
        this.d = r1;
    }

    protected void k() throws Exception {
        System.gc();
        System.runFinalization();
        BoxStore r0 = this.b;
        if (r0 != null) goto L14;
    L12:
        e();
        return;
    L14:
        r0.close();     // Catch: Exception -> L10
        this.b.m();     // Catch: Exception -> L10
        File[] r1 = this.a.listFiles();     // Catch: Exception -> L10
        if (r1 == null) goto L12;
        int r2 = r1.length;     // Catch: Exception -> L10
        int r3 = 0;
    L7:
        if (r3 >= r2) goto L12;
        h("File was not deleted: " + r1[r3].getAbsolutePath());     // Catch: Exception -> L10
        r3 = r3 + 1;
    L10:
        e = move-exception;
        i("Could not clean up test", e);
        goto L12
    }
}
