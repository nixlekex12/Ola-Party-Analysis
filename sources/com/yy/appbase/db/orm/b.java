package com.yy.appbase.db.orm;

import androidx.annotation.NonNull;
import com.yy.appbase.db.orm.bean.KvoDbBean;
import io.objectbox.BoxStore;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes5.dex */
public abstract class b {
    private final ConcurrentHashMap<Class<? extends KvoDbBean>, g<? extends KvoDbBean>> a;
    private final ConcurrentHashMap<Class<? extends KvoDbBean>, f<? extends KvoDbBean>> b;

    public b(@NonNull BoxStore r2) {
        this.b = new ConcurrentHashMap();
        this.a = a(r2);
    }

    @NonNull
    protected abstract ConcurrentHashMap<Class<? extends KvoDbBean>, g<? extends KvoDbBean>> a(@NonNull BoxStore r1);

    @NonNull
    public <T extends KvoDbBean> f<T> b(@NonNull Class<T> r3) {
        f<T> r0 = (f) this.b.get(r3);
        if (r0 == null) goto L5;
        return r0;
    L5:
        monitor-enter(r3);
        f<T> r1 = (f) this.b.get(r3);     // Catch: Throwable -> L13
        if (r1 == null) goto L10;
        monitor-exit(r3);     // Catch: Throwable -> L13
        return r1;
    L10:
        f<T> r2 = this.a.get(r3).a();     // Catch: Throwable -> L13
        this.b.put(r3, r2);     // Catch: Throwable -> L13
        monitor-exit(r3);     // Catch: Throwable -> L13
        return r2;
    L13:
        th = move-exception;
        throw th;
    }
}
