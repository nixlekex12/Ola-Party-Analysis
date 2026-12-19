package com.inmobi.media;

import androidx.annotation.WorkerThread;
import com.inmobi.commons.core.configs.SignalsConfig;
import com.inmobi.unifiedId.InMobiUnifiedIdInterface;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public final class de {

    @NotNull
    public static final de a = null;

    @NotNull
    public static final JSONObject b = null;

    @NotNull
    public static final Set<InMobiUnifiedIdInterface> c = null;

    @Nullable
    public static he d;

    static {
        a = new de();
        b = new JSONObject();
        c = new LinkedHashSet();
    }

    public de() {
    }

    @WorkerThread
    public final void a(@Nullable InMobiUnifiedIdInterface r2) {
        if (r2 == null) goto L6;
        c.add(r2);
    L6:
        if (a() == false) goto L8;
        Intrinsics.o("Fetch is optimised and does not make a 2nd api call ", r2);
        return;
    L8:
        b();
    }

    public final boolean a() {
        JSONObject r0 = b;
        monitor-enter(r0);
        he r1 = d;     // Catch: Throwable -> L11
        if (r1 != null) goto L7;
        boolean r2 = false;
    L9:
        monitor-exit(r0);
        return r2;
    L7:
        r2 = !r1.B.get();
    L11:
        th = move-exception;
        throw th;
    }

    @WorkerThread
    public final void b() {
        yc r0 = yc.a;
        u2.b r1 = u2.a;
        SignalsConfig.UnifiedIdServiceConfig r2 = ((SignalsConfig) r1.a("signals", vc.b(), null)).getUnifiedIdServiceConfig();
        JSONObject r3 = b;
        monitor-enter(r3);
        he r13 = new he("POST", r2.getUrl(), new ce(((SignalsConfig) r1.a("signals", vc.b(), null)).getIncludeIdParams()), vc.b(), r2.getMaxRetries(), r2.getRetryInterval(), null, r2.getTimeout());     // Catch: Throwable -> L7
        d = r13;     // Catch: Throwable -> L7
        p5 r4 = new p5(new ee(r13, c), r13, JSONObject.class);     // Catch: Throwable -> L7
        fd.a("UnifiedIdNetworkCallRequested", new HashMap(), null, 4);     // Catch: Throwable -> L7
        n4.a.b().submit(r4);     // Catch: Throwable -> L7
        Unit r5 = Unit.a;     // Catch: Throwable -> L7
        monitor-exit(r3);
        return;
    L7:
        th = move-exception;
        throw th;
    }
}
