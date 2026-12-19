package com.yy.appbase.common.vh;

import com.yy.appbase.ui.adapter.BaseItemBinder;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.c;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class a {

    @NotNull
    public static final a a = null;

    @NotNull
    private static final Map<String, Map<c<?>, b<?>>> b = null;

    static {
        a = new a();
        b = new LinkedHashMap();
    }

    private a() {
    }

    @Nullable
    public final <T> BaseItemBinder<T, ?> a(@NotNull String r2, @NotNull c<T> r3, @Nullable com.yy.appbase.common.event.c r4) {
        Intrinsics.checkNotNullParameter(r2, "group");
        Intrinsics.checkNotNullParameter(r3, "clz");
        Map<c<?>, b<?>> r5 = b.get(r2);
        if (r5 == null) goto L5;
        b<?> r6 = r5.get(r3);
    L6:
        if (r6 == null) goto L10;
        BaseItemBinder<T, ?> r0 = (BaseItemBinder<T, ?>) r6.a(r4);
        Intrinsics.f(r0, "null cannot be cast to non-null type com.yy.appbase.ui.adapter.BaseItemBinder<T of com.yy.appbase.common.vh.GlobalVHPool.getBinder, *>");
        return r0;
    L10:
        return null;
    L5:
        r6 = null;
        goto L6
    }

    public final <T> void b(@NotNull String r3, @NotNull c<T> r4, @NotNull b<T> r5) {
        Intrinsics.checkNotNullParameter(r3, "group");
        Intrinsics.checkNotNullParameter(r4, "clz");
        Intrinsics.checkNotNullParameter(r5, "binderFactory");
        Map<String, Map<c<?>, b<?>>> r0 = b;
        Map<c<?>, b<?>> r1 = r0.get(r3);
        if (r1 != null) goto L5;
        r1 = new LinkedHashMap();
        r0.put(r3, r1);
    L5:
        r1.put(r4, r5);
    }
}
