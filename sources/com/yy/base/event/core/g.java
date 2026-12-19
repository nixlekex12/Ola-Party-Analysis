package com.yy.base.event.core;

import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.yy.base.logger.m;
import com.yy.base.utils.p1;
import java.lang.ref.WeakReference;
import java.lang.reflect.Method;
import java.util.Comparator;

/* JADX INFO: loaded from: classes5.dex */
public class g {
    static Comparator<g> g;

    @Nullable
    protected final j a;
    protected final int b;
    protected final int c;
    protected final WeakReference<Object> d;
    protected final Method e;
    protected final int f;

    static {
        g = new e();
    }

    public g(Object r2, Method r3, @Nullable j r4, int r5, int r6) {
        this.d = new WeakReference(r2);
        this.e = r3;
        this.a = r4;
        this.c = r6;
        this.b = r5;
        this.f = p1.e(new Object[]{r2.getClass(), r3, Integer.valueOf(r2.hashCode())}).hashCode();
    }

    public static /* synthetic */ void a(g r0, Object r1, d r2) {
        r0.f(r1, r2);
    }

    public static /* synthetic */ int b(g r0, g r1) {
        return g(r0, r1);
    }

    private /* synthetic */ void f(Object r1, d r2) {
        c(r1, r2);
    }

    private static /* synthetic */ int g(g r2, g r3) {
        if (r2.f != r3.f) goto L6;
        return 0;
    L6:
        int r0 = Integer.compare(r3.b, r2.b);
        if (r0 <= 0) goto L9;
        return 1;
    L9:
        if (r0 >= 0) goto L12;
        return -1;
    L12:
        return Integer.compare(r3.f, r2.f);
    }

    protected void c(Object r4, d r5) {
        this.e.invoke(r4, new Object[]{r5});     // Catch: Throwable -> L5
        return;
    L5:
        th = move-exception;
        m.d("FrameWork_Event", "invoke failed target error : " + Log.getStackTraceString(th) + " cause : " + th.getCause() + " method : " + this.e.toString(), new Object[0]);
        if (com.yy.base.g.f == true) goto L10;
        return;
    L10:
        throw new RuntimeException(th);
    }

    public boolean d(d r5) {
        Object r2 = this.d.get();
        if (r2 == null) goto L12;
        h(r2, r5);
        return true;
    L12:
        m.l("FrameWork_Event", "invoke failed target has been recycled, method is : " + this.e.toGenericString(), new Object[0]);     // Catch: Exception -> L7
    L9:
        return false;
    L7:
        e = move-exception;
        m.c("FrameWork_Event", "invoke failed target has been recycled, method is : " + this.e, e, new Object[0]);
        goto L9
    }

    public boolean e() {
        if (this.d.get() == null) goto L5;
        return true;
    L5:
        return false;
    }

    public boolean equals(Object r4) {
        if ((r4 instanceof g) == true) goto L5;
        return false;
    L5:
        g r5 = (g) r4;
        if (r5.f == this.f) goto L8;
        return false;
    L8:
        if (r5.e == this.e) goto L10;
        return false;
    L10:
        if (this.a == r5.a) goto L12;
        return false;
    L12:
        if (this.b == r5.b) goto L14;
        return false;
    L14:
        if (this.c != r5.c) goto L21;
        return true;
    L21:
        return false;
    }

    protected void h(@NonNull final Object r3, final d r4) {
        j r0 = this.a;
        if (r0 == null) goto L5;
        r0.a(new f(this, r3, r4));
        return;
    L5:
        c(r3, r4);
    }

    public int hashCode() {
        return this.f;
    }

    @NonNull
    public String toString() {
        return p1.R(new Object[]{"target : ", this.d.get(), " entry : ", this.e, " thread : ", this.a, " priority : ", Integer.valueOf(this.b), " mReceiverHashCode : ", Integer.valueOf(this.f)});
    }
}
