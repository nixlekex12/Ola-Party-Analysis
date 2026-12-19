package com.yy.appbase.db;

import android.util.Log;
import com.yy.appbase.data.l;
import com.yy.base.g;
import io.objectbox.BoxStore;
import java.io.File;
import java.util.HashMap;

/* JADX INFO: loaded from: classes5.dex */
public class a {
    private volatile BoxStore a;
    private final HashMap<Class, io.objectbox.a> b;
    private volatile long c;

    public a(long r3) {
        this.b = new HashMap();
        this.c = -1;
        c.h();
        this.c = r3;
        c(r3);
    }

    private File b(long r4) {
        return com.yy.base.utils.filestorage.b.l().d(true, "db_channel_" + r4);
    }

    private synchronized void c(long r4) {
        monitor-enter(this);
    L14:
        th = move-exception;
        throw th;
    L4:
        if (this.a != null) goto L11;
        File r0 = g.b.getApplicationContext().getFilesDir();     // Catch: Throwable -> L14
        if (r0 != null) goto L8;
    L10:
        this.a = l.e0().e(b(r4)).a();     // Catch: Throwable -> L14
        d.a(this.a);     // Catch: Throwable -> L14
        goto L11
    L8:
        if (r0.exists() == true) goto L10;
        r0.mkdirs();     // Catch: Throwable -> L14
    L11:
        Log.i("ChannelDataBox", "initUserDb uid:" + r4);     // Catch: Throwable -> L14
        monitor-exit(this);
    }

    public <T> io.objectbox.a<T> a(Class r4) {
        BoxStore r0 = this.a;
        if (r0 != null) goto L6;
        return null;
    L6:
        HashMap<Class, io.objectbox.a> r1 = this.b;
        monitor-enter(r1);
        io.objectbox.a r2 = this.b.get(r4);     // Catch: Throwable -> L13
        if (r2 != null) goto L11;
        r2 = r0.d(r4);     // Catch: Throwable -> L13
        this.b.put(r4, r2);     // Catch: Throwable -> L13
    L11:
        monitor-exit(r1);     // Catch: Throwable -> L13
        return r2;
    L13:
        th = move-exception;
        throw th;
    }
}
