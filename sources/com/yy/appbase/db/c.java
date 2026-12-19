package com.yy.appbase.db;

import android.util.Log;
import androidx.annotation.NonNull;
import com.yy.appbase.data.j;
import com.yy.appbase.data.l;
import com.yy.appbase.db.orm.bean.KvoDbBean;
import com.yy.appbase.db.orm.f;
import com.yy.appbase.db.orm.h;
import com.yy.appbase.service.o;
import com.yy.base.g;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.d1;
import com.yy.base.utils.w1;
import com.yy.hiidostatis.api.StatisContent;
import com.yy.yylite.commonbase.hiido.i;
import io.objectbox.BoxStore;
import io.objectbox.exception.DbException;
import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: loaded from: classes5.dex */
public class c implements o {
    private static boolean l;
    private volatile BoxStore a;
    private volatile BoxStore b;
    private final HashMap<Class, j> c;
    private final HashMap<Class, j> d;
    private final HashMap<Long, BoxStore> f;
    private volatile com.yy.appbase.db.orm.b g;
    private com.yy.appbase.db.orm.b h;
    private volatile long i;
    private boolean j;
    private boolean k;

    class a implements Runnable {
        final /* synthetic */ RuntimeException a;
        final /* synthetic */ c b;

        a(c r1, RuntimeException r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            throw this.a;
        }
    }

    static {
    }

    public c() {
        this.c = new HashMap();
        this.d = new HashMap();
        this.f = new HashMap();
        this.i = -1;
        this.j = false;
        this.k = false;
        h();
        long r1 = com.yy.appbase.account.b.n();
        m.l("DataBox", "DataBox construct uid: " + r1, new Object[0]);
        if (r1 <= 0) goto L5;
        this.i = r1;
        f(r1);
    L5:
        e();
    }

    private File c(long r4) {
        return new File(com.yy.base.utils.filestorage.b.l().n() + File.separator + "db_" + r4);
    }

    private File d(long r4) {
        return com.yy.base.utils.filestorage.b.l().d(true, "db_" + r4);
    }

    private void e() {
        this.b = l.e0().e(com.yy.base.utils.filestorage.b.l().d(true, "db_global")).a();     // Catch: UnsatisfiedLinkError -> L5 DbException -> L7
        this.h = new com.yy.appbase.db.orm.a(this.b);     // Catch: UnsatisfiedLinkError -> L5 DbException -> L7
    L10:
        d.a(this.b);
        return;
    L7:
        e = e;
        m.d("DataBox", "initGlobalDb error: " + Log.getStackTraceString(e), new Object[0]);
    L9:
        this.k = true;
        p(true, e);
    L5:
        e = e;
        m.d("DataBox", "initGlobalDb error: " + Log.getStackTraceString(e), new Object[0]);
        goto L9
    }

    private synchronized void f(long r5) {
        monitor-enter(this);
        HashMap<Long, BoxStore> r0 = this.f;     // Catch: Throwable -> L25
        monitor-enter(r0);     // Catch: Throwable -> L25
        this.a = this.f.get(Long.valueOf(r5));     // Catch: Throwable -> L22
        monitor-exit(r0);     // Catch: Throwable -> L22
    L8:
        if (this.a != null) goto L19;
        n(r5);     // Catch: Throwable -> L25
        this.a = l.e0().e(d(r5)).a();     // Catch: UnsatisfiedLinkError -> L13 DbException -> L16 Throwable -> L25
    L18:
        d.a(this.a);     // Catch: Throwable -> L25
        goto L19
    L16:
        e = e;
        m.d("DataBox", "initUserDb error: " + Log.getStackTraceString(e), new Object[0]);     // Catch: Throwable -> L25
        this.j = true;     // Catch: Throwable -> L25
    L15:
        p(false, e);     // Catch: Throwable -> L25
    L13:
        e = e;
        m.d("DataBox", "initUserDb error: " + Log.getStackTraceString(e), new Object[0]);     // Catch: Throwable -> L25
        this.j = true;     // Catch: Throwable -> L25
    L19:
        this.g = new h(this.a);     // Catch: Throwable -> L25
        monitor-exit(this);
        return;
    L22:
        th = move-exception;
        throw th;     // Catch: Throwable -> L25
    L25:
        th = move-exception;
        throw th;
    }

    public static synchronized void h() {
        monitor-enter(c.class);
    L12:
        th = move-exception;
        throw th;
    L5:
        if (l == false) goto L15;
    L10:
        monitor-exit(c.class);
        return;
    L15:
        com.yy.hiyo.aab.h.a.b("objectbox-jni");     // Catch: Exception -> L8 Throwable -> L12
        l = true;     // Catch: Exception -> L8 Throwable -> L12
    L8:
        e = move-exception;
        m.c("DataBox", "loadLibrary error", e, new Object[0]);     // Catch: Throwable -> L12
        goto L10
    }

    private void i() {
        l();
        long r0 = com.yy.appbase.account.b.n();
        if (r0 == this.i) goto L6;
        this.i = r0;
        f(r0);
        return;
    }

    private void l() {
        HashMap<Long, BoxStore> r0 = this.f;
        monitor-enter(r0);
        this.f.put(Long.valueOf(this.i), this.a);     // Catch: Throwable -> L20
        monitor-exit(r0);     // Catch: Throwable -> L20
        this.i = -1;
        this.a = null;
        HashMap<Class, j> r1 = this.c;
        monitor-enter(r1);
    L17:
        th = move-exception;
        throw th;
    L9:
        if (this.c.size() <= 0) goto L15;
        Iterator<Class> r2 = this.c.keySet().iterator();     // Catch: Throwable -> L17
    L12:
        if (r2.hasNext() == false) goto L14;
        Class r3 = r2.next();     // Catch: Throwable -> L17
        this.c.get(r3).Q();     // Catch: Throwable -> L17
        goto L12
    L14:
        this.c.clear();     // Catch: Throwable -> L17
    L15:
        monitor-exit(r1);     // Catch: Throwable -> L17
        return;
    L20:
        th = move-exception;
        throw th;
    }

    private void n(long r8) {
        if (d1.g("databoxold_move_" + r8, false) == false) goto L5;
        return;
    L5:
        File r0 = c(r8);
        if (r0 != null) goto L8;
    L17:
        d1.u("databoxold_move_" + r8, true);
        return;
    L8:
        if (w1.f0(r0) == false) goto L17;
        File r3 = d(r8);
        if (r0.renameTo(r3) == true) goto L16;
        m.l("DataBox", "rename error!", new Object[0]);
        w1.q(r0, r3, false);     // Catch: IOException -> L14
        m.l("DataBox", "rename success2!", new Object[0]);     // Catch: IOException -> L14
    L14:
        e = move-exception;
        m.d("DataBox", "moveOldUserDb error: " + Log.getStackTraceString(e), new Object[0]);
        goto L17
    L16:
        m.l("DataBox", "rename success!", new Object[0]);
        goto L17
    }

    private void p(boolean r5, Throwable r6) {
        if (r6 == null) goto L4;
        String r0 = r6.toString();
    L6:
        if (r0.contains("Could not open env for DB (30) (error code 30)") == false) goto L9;
        d1.u("hasstorageper", false);
    L9:
        if (r0.contains("io.objectbox.exception.DbException: Incoming property ID") == false) goto L11;
    L16:
        b(r5);
    L17:
        boolean r7 = false;
    L18:
        if (r7 == true) goto L25;
        if (com.yy.base.env.l.E() == false) goto L25;
        if (d1.g("databoxexcep", false) == true) goto L25;
        RuntimeException r1 = new RuntimeException(r6);
        d1.u("databoxexcep", true);
        d1.c();
        u.X(new a(this, r1), 2000);
        return;
    L25:
        if (r0.length() <= 200) goto L27;
        r0 = r0.substring(0, 199);
    L27:
        i.I("dbuserboxcrash", 0, "0");
        StatisContent r8 = new StatisContent();
        r8.h("act", "hagoperf");
        r8.h("sfield", r0);
        r8.h("perftype", "dbuserboxcrash");
        i.M(r8);
        return;
    L11:
        if (r0.contains("is not compatible to its previous definition. Check its type") == true) goto L16;
        if (r0.contains("io.objectbox.exception.DbException: Could not create directory") == false) goto L17;
        r7 = true;
        goto L18
    L4:
        r0 = "";
        goto L6
    }

    @Override // com.yy.appbase.service.o
    public void Oz() {
        i();
    }

    @Override // com.yy.appbase.service.o
    public j Pk(Class<? extends com.yy.appbase.data.b> r4) {
        BoxStore r0 = this.a;
        if (r0 == null) goto L5;
        HashMap<Class, j> r1 = this.c;
        monitor-enter(r1);
        j r2 = this.c.get(r4);     // Catch: Throwable -> L27
        if (r2 != null) goto L25;
        r2 = new j(r0.d(r4));     // Catch: Throwable -> L27
        this.c.put(r4, r2);     // Catch: Throwable -> L27
    L25:
        monitor-exit(r1);     // Catch: Throwable -> L27
        return r2;
    L27:
        th = move-exception;
        throw th;
    L5:
        if (g.f == false) goto L7;
    L19:
        return null;
    L7:
        if (this.j == false) goto L19;
        HashMap<Class, j> r3 = this.c;
        monitor-enter(r3);
        j r5 = this.c.get(r4);     // Catch: Throwable -> L16
        if (r5 != null) goto L14;
        r5 = new j(null);     // Catch: Throwable -> L16
        this.c.put(r4, r5);     // Catch: Throwable -> L16
    L14:
        monitor-exit(r3);     // Catch: Throwable -> L16
        return r5;
    L16:
        th = move-exception;
        throw th;
    }

    public void b(boolean r3) {
        if (r3 == true) goto L6;
        File r4 = c(com.yy.appbase.account.b.n());     // Catch: Exception -> L8
        w1.B(d(com.yy.appbase.account.b.n()));     // Catch: Exception -> L8
        if (r4 == null) goto L13;
    L5:
        w1.B(r4);     // Catch: Exception -> L8
        return;
    L13:
        return;
    L6:
        r4 = com.yy.base.utils.filestorage.b.l().d(true, "db_global");     // Catch: Exception -> L8
    L8:
        e = move-exception;
        m.d("DataBox", "clearDbInner error: " + Log.getStackTraceString(e), new Object[0]);
    }

    @Override // com.yy.appbase.service.o
    @NonNull
    public <T extends KvoDbBean> f<T> q3(@NonNull Class<T> r2) {
        com.yy.appbase.db.orm.b r0 = this.h;
        if (r0 != null) goto L7;
        return null;
    L7:
        return r0.b(r2);
    }

    @Override // com.yy.appbase.service.o
    public void ty() {
        l();
    }

    @Override // com.yy.appbase.service.o
    public j uc(Class<? extends com.yy.appbase.data.b> r3) {
        monitor-enter(this);
    L27:
        th = move-exception;
        throw th;
    L4:
        if (this.b == null) goto L6;
        monitor-exit(this);     // Catch: Throwable -> L27
        monitor-enter(this);
        j r0 = this.d.get(r3);     // Catch: Throwable -> L24
        if (r0 != null) goto L22;
        r0 = new j(this.b.d(r3));     // Catch: Throwable -> L24
        this.d.put(r3, r0);     // Catch: Throwable -> L24
    L22:
        monitor-exit(this);     // Catch: Throwable -> L24
        return r0;
    L24:
        th = move-exception;
        throw th;
    L6:
        if (g.f == false) goto L8;
    L15:
        monitor-exit(this);     // Catch: Throwable -> L27
        return null;
    L8:
        if (this.k == false) goto L15;
        j r1 = this.d.get(r3);     // Catch: Throwable -> L27
        if (r1 != null) goto L13;
        r1 = new j(null);     // Catch: Throwable -> L27
        this.d.put(r3, r1);     // Catch: Throwable -> L27
    L13:
        monitor-exit(this);     // Catch: Throwable -> L27
        return r1;
    }
}
