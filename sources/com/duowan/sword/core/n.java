package com.duowan.sword.core;

import android.app.Application;
import com.duowan.sword.plugin.Plugin;
import com.duowan.sword.plugin.s;
import com.duowan.sword.plugin.t;
import java.util.Iterator;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
public final class n {

    @NotNull
    public static final a c = null;
    private k a;

    @Nullable
    private j b;

    @Metadata
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        c = new a(null);
    }

    public n() {
    }

    public final void a() {
        k r0 = this.a;     // Catch: Exception -> L12
        if (r0 != null) goto L5;
        Intrinsics.x("pluginRepository");     // Catch: Exception -> L12
        r0 = null;
    L5:
        Set<Plugin<?>> r1 = r0.h();     // Catch: Exception -> L12
        if (r1 == null) goto L18;
        Iterator<T> r2 = r1.iterator();     // Catch: Exception -> L12
    L8:
        if (r2.hasNext() == false) goto L19;
        ((Plugin) r2.next()).close();     // Catch: Exception -> L12
        goto L8
    L19:
        return;
    L18:
        return;
    L12:
        e = move-exception;
        s.b("SwordClient", "close client error:" + e.getMessage(), new Object[0]);
    }

    public final void b(@NotNull Application r5) {
        Intrinsics.checkNotNullParameter(r5, "application");
        s.f("SwordClient", "init...", new Object[0]);
        g r0 = new g();
        f r1 = new f();
        t.f = r1;
        t.h = r0;
        k r2 = new k(new m());
        this.a = r2;
        t.i = r2;
        r0.d(new h());
        k r3 = this.a;
        if (r3 != null) goto L5;
        Intrinsics.x("pluginRepository");
        r3 = null;
    L5:
        this.b = new j(r3, r5);
        r5.registerActivityLifecycleCallbacks(new com.duowan.sword.core.a(r1));
    }

    public final boolean c() {
        j r0 = this.b;
        if (r0 != null) goto L7;
        return false;
    L7:
        return r0.b();
    }

    public final void d(boolean r4, @NotNull Function1<? super Boolean, Unit> r5) {
        Intrinsics.checkNotNullParameter(r5, "finished");
        s.f("SwordClient", "start...", new Object[0]);
        j r0 = this.b;
        if (r0 == null) goto L6;
        r0.c(r4, r5);
        return;
    }
}
