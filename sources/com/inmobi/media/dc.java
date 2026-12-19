package com.inmobi.media;

import java.util.Collections;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
public final class dc {

    @NotNull
    public static final dc a = null;

    @NotNull
    public static final Set<cc<?>> b = null;

    public static final class a extends Lambda implements Function2<cc<?>, Long, Unit> {
        public static final a a = null;

        static {
            a = new a();
        }

        public a() {
            super(2);
        }

        @Override // kotlin.jvm.functions.Function2
        public Unit invoke(cc<?> r3, Long r4) {
            cc<?> r5 = r3;
            long r0 = r4.longValue();
            Intrinsics.checkNotNullParameter(r5, "_request");
            dc.a.a(r5, r0);
            return Unit.a;
        }
    }

    static {
        a = new dc();
        Intrinsics.checkNotNullExpressionValue(dc.class.getSimpleName(), "RequestHolder::class.java.simpleName");
        Set<cc<?>> r0 = Collections.newSetFromMap(new ConcurrentHashMap());
        Intrinsics.checkNotNullExpressionValue(r0, "newSetFromMap(ConcurrentHashMap())");
        b = r0;
    }

    public dc() {
    }

    public final void a(cc<?> r4, long r5) {
        int r0 = r4.f.ordinal();
        if (r0 != 0) goto L5;
        ScheduledThreadPoolExecutor r1 = (ScheduledThreadPoolExecutor) n4.d.getValue();
    L10:
        r1.schedule(new ec(r4, a.a), r5, TimeUnit.MILLISECONDS);
        return;
    L5:
        if (r0 != 1) goto L8;
        r1 = n4.a.b();
        goto L10
    L8:
        throw new NoWhenBranchMatchedException();
    }
}
