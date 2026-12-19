package com.yy.hiyo.user.profile.online;

import com.yy.appbase.data.b;
import com.yy.appbase.data.j;
import com.yy.appbase.service.o;
import com.yy.appbase.util.w;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.z;
import kotlin.reflect.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class a<T extends com.yy.appbase.data.b> {
    static final /* synthetic */ l<Object>[] d = null;

    @NotNull
    private final Class<T> a;

    @NotNull
    private final w b;

    @Nullable
    private volatile j<T> c;

    static {
        d = new l[]{z.i(new PropertyReference1Impl(a.class, "service", "getService()Lcom/yy/appbase/service/IDBService;", 0))};
    }

    public a(@NotNull Class<T> r2) {
        Intrinsics.checkNotNullParameter(r2, "clazz");
        this.a = r2;
        this.b = new w(o.class);
    }

    private final o a() {
        return (o) this.b.a(this, d[0]);
    }

    @Nullable
    public final j<T> b(@NotNull Object r2, @NotNull l<?> r3) {
        Intrinsics.checkNotNullParameter(r2, "thisRef");
        Intrinsics.checkNotNullParameter(r3, "property");
        if (this.c != null) goto L19;
        monitor-enter(this);
    L15:
        th = move-exception;
        throw th;
    L6:
        if (this.c != null) goto L12;
        o r4 = a();     // Catch: Throwable -> L15
        if (r4 == null) goto L10;
        j r5 = r4.uc(this.a);     // Catch: Throwable -> L15
    L11:
        this.c = r5;     // Catch: Throwable -> L15
        goto L12
    L10:
        r5 = null;
    L12:
        Unit r6 = Unit.a;     // Catch: Throwable -> L15
        monitor-exit(this);
    L19:
        return this.c;
    }
}
