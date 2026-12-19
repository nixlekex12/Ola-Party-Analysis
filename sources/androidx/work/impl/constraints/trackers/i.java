package androidx.work.impl.constraints.trackers;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;

/* JADX INFO: loaded from: classes.dex */
@RestrictTo
public class i {
    private static i e;
    private a a;
    private b b;
    private g c;
    private h d;

    private i(@NonNull Context r2, @NonNull androidx.work.impl.utils.taskexecutor.a r3) {
        Context r4 = r2.getApplicationContext();
        this.a = new a(r4, r3);
        this.b = new b(r4, r3);
        this.c = new g(r4, r3);
        this.d = new h(r4, r3);
    }

    @NonNull
    public static synchronized i c(Context r2, androidx.work.impl.utils.taskexecutor.a r3) {
        monitor-enter(i.class);
    L10:
        th = move-exception;
        throw th;
    L5:
        if (e != null) goto L7;
        e = new i(r2, r3);     // Catch: Throwable -> L10
    L7:
        i r4 = e;     // Catch: Throwable -> L10
        monitor-exit(i.class);
        return r4;
    }

    @NonNull
    public a a() {
        return this.a;
    }

    @NonNull
    public b b() {
        return this.b;
    }

    @NonNull
    public g d() {
        return this.c;
    }

    @NonNull
    public h e() {
        return this.d;
    }
}
