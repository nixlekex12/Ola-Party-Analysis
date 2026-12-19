package com.hiyo.grace.singlerequest;

import com.hiyo.grace.RequestAdapter;
import com.hiyo.grace.common.GraceMessageCenter;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata
public final class j implements com.hiyo.grace.common.h {

    @NotNull
    public static final j a = null;

    @NotNull
    private static final ConcurrentHashMap<String, RequestTaskQueue> b = null;

    @NotNull
    private static final ConcurrentHashMap<String, RequestTaskQueue> c = null;

    static {
        j r0 = new j();
        a = r0;
        GraceMessageCenter.a.e(100, r0);
        b = new ConcurrentHashMap();
        c = new ConcurrentHashMap();
    }

    private j() {
    }

    private final com.hiyo.grace.common.e d() {
        return new com.hiyo.grace.common.e(100, null, 2, null);
    }

    @Override // com.hiyo.grace.common.h
    public void a(@NotNull com.hiyo.grace.common.e r2) {
        Intrinsics.checkNotNullParameter(r2, "graceMessage");
        Object r3 = r2.a();
        Intrinsics.f(r3, "null cannot be cast to non-null type kotlin.String");
        ConcurrentHashMap<String, RequestTaskQueue> r0 = c;
        RequestTaskQueue r4 = r0.remove((String) r3);
        if (r4 == null) goto L6;
        r4.l();
        return;
    }

    @NotNull
    public final <T> RequestTaskQueue b(@NotNull String r6, @NotNull RequestAdapter<T> r7) {
        Intrinsics.checkNotNullParameter(r6, "key");
        Intrinsics.checkNotNullParameter(r7, "requestAdapter");
        ConcurrentHashMap<String, RequestTaskQueue> r0 = c;
        RequestTaskQueue r1 = r0.get(r6);
        if (r1 != null) goto L5;
        r1 = b.get(r6);
    L5:
        boolean r2 = true;
        if (r1 != null) goto L8;
    L10:
        r2 = false;
    L11:
        if (r2 == false) goto L13;
        r0.remove(r6);
        r1 = null;
    L13:
        if (r1 != null) goto L16;
        RequestTaskQueue r3 = new RequestTaskQueue(r6, r7.D());
        b.put(r6, r3);
        return r3;
    L16:
        return r1;
    L8:
        if (r1.t() != true) goto L10;
        goto L10
    }

    @Nullable
    public final RequestTaskQueue c(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "key");
        return b.get(r2);
    }

    public final boolean e(@NotNull String r5, long r6) {
        Intrinsics.checkNotNullParameter(r5, "key");
        RequestTaskQueue r0 = b.remove(r5);
        if (r0 == null) goto L12;
        if (r6 <= 0) goto L9;
        ConcurrentHashMap<String, RequestTaskQueue> r1 = c;
        if (r1.containsKey(r5) == true) goto L10;
        r1.put(r5, r0);
        com.hiyo.grace.common.e r2 = d();
        r2.c(r5);
        GraceMessageCenter.a.g(r0.p().G(), r2, r6);
    L10:
        return true;
    L9:
        r0.l();
        goto L10
    L12:
        return c.containsKey(r5);
    }

    public final void f() {
        GraceMessageCenter.a.f(100);
        ConcurrentHashMap<String, RequestTaskQueue> r1 = c;
        HashMap r0 = new HashMap(r1);
        r1.clear();
        Iterator r2 = r0.entrySet().iterator();
    L4:
        if (r2.hasNext() == false) goto L6;
        Map.Entry r3 = (Map.Entry) r2.next();
        Intrinsics.checkNotNullExpressionValue(r3, "oldCache.entries");
        ((RequestTaskQueue) r3.getValue()).l();
        goto L4
    }
}
