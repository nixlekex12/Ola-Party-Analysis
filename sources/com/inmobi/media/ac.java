package com.inmobi.media;

import android.os.SystemClock;
import java.util.Map;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
public final class ac {

    @NotNull
    public final xb a;
    public long b;

    @NotNull
    public AtomicInteger c;

    @NotNull
    public AtomicBoolean d;

    public ac(@NotNull xb r2) {
        Intrinsics.checkNotNullParameter(r2, "renderViewMetaData");
        this.a = r2;
        this.c = new AtomicInteger(r2.a().a());
        this.d = new AtomicBoolean(false);
    }

    public final Map<String, Object> a() {
        boolean r2 = false;
        Map<String, Object> r0 = kotlin.collections.j0.m(new Pair[]{kotlin.o.a("plType", String.valueOf(this.a.a.m())), kotlin.o.a("plId", String.valueOf(this.a.a.l())), kotlin.o.a("adType", String.valueOf(this.a.a.b())), kotlin.o.a("markupType", this.a.b), kotlin.o.a("networkType", u3.q()), kotlin.o.a("retryCount", String.valueOf(this.a.d)), kotlin.o.a("creativeType", this.a.e), kotlin.o.a("adPosition", String.valueOf(this.a.g)), kotlin.o.a("isRewarded", String.valueOf(this.a.f))});
        if (this.a.c.length() <= 0) goto L5;
        r2 = true;
    L5:
        if (r2 == false) goto L7;
        r0.put("metadataBlob", this.a.c);
    L7:
        return r0;
    }

    public final void b() {
        this.b = SystemClock.elapsedRealtime();
        Map<String, Object> r0 = a();
        long r1 = this.a.h.a.c;
        ScheduledExecutorService r3 = me.a;
        r0.put("latency", Long.valueOf(SystemClock.elapsedRealtime() - r1));
        fd.a("WebViewLoadCalled", r0, null, 4);
    }
}
