package com.facebook.appevents;

import android.content.Context;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
public final class c {

    @NotNull
    private final HashMap<AccessTokenAppIdPair, d0> a;

    public c() {
        this.a = new HashMap();
    }

    private final synchronized d0 e(AccessTokenAppIdPair r5) {
        monitor-enter(this);
        d0 r0 = this.a.get(r5);     // Catch: Throwable -> L15
        if (r0 != null) goto L8;
        Context r1 = com.facebook.w.l();     // Catch: Throwable -> L15
        com.facebook.internal.b r2 = com.facebook.internal.b.f.e(r1);     // Catch: Throwable -> L15
        if (r2 == null) goto L8;
        r0 = new d0(r2, AppEventsLogger.b.b(r1));     // Catch: Throwable -> L15
    L8:
        if (r0 == null) goto L10;
        this.a.put(r5, r0);     // Catch: Throwable -> L15
        monitor-exit(this);
        return r0;
    L10:
        monitor-exit(this);
        return null;
    L15:
        th = move-exception;
        throw th;
    }

    public final synchronized void a(@NotNull AccessTokenAppIdPair r2, @NotNull AppEvent r3) {
        monitor-enter(this);
        Intrinsics.checkNotNullParameter(r2, "accessTokenAppIdPair");     // Catch: Throwable -> L9
        Intrinsics.checkNotNullParameter(r3, "appEvent");     // Catch: Throwable -> L9
        d0 r4 = e(r2);     // Catch: Throwable -> L9
        if (r4 == null) goto L7;
        r4.a(r3);     // Catch: Throwable -> L9
    L7:
        monitor-exit(this);
        return;
    L9:
        th = move-exception;
        throw th;
    }

    public final synchronized void b(@Nullable PersistedEvents r4) {
        monitor-enter(this);
        if (r4 != null) goto L21;
        monitor-exit(this);
        return;
    L21:
        Iterator<Map.Entry<AccessTokenAppIdPair, List<AppEvent>>> r5 = r4.entrySet().iterator();     // Catch: Throwable -> L18
    L8:
        if (r5.hasNext() == false) goto L16;
        Map.Entry<AccessTokenAppIdPair, List<AppEvent>> r0 = r5.next();     // Catch: Throwable -> L18
        d0 r1 = e(r0.getKey());     // Catch: Throwable -> L18
        if (r1 == null) goto L8;
        Iterator<AppEvent> r2 = r0.getValue().iterator();     // Catch: Throwable -> L18
    L13:
        if (r2.hasNext() == false) goto L8;
        r1.a(r2.next());     // Catch: Throwable -> L18
        goto L13
    L16:
        monitor-exit(this);
        return;
    L18:
        th = move-exception;
        throw th;
    }

    @Nullable
    public final synchronized d0 c(@NotNull AccessTokenAppIdPair r2) {
        monitor-enter(this);
        Intrinsics.checkNotNullParameter(r2, "accessTokenAppIdPair");     // Catch: Throwable -> L6
        d0 r3 = this.a.get(r2);     // Catch: Throwable -> L6
        monitor-exit(this);
        return r3;
    L6:
        th = move-exception;
        throw th;
    }

    public final synchronized int d() {
        monitor-enter(this);
        int r0 = 0;
        Iterator<d0> r1 = this.a.values().iterator();     // Catch: Throwable -> L11
    L6:
        if (r1.hasNext() == false) goto L9;
        r0 = r0 + r1.next().c();
        goto L6
    L9:
        monitor-exit(this);
        return r0;
    L11:
        th = move-exception;
        throw th;
    }

    @NotNull
    public final synchronized Set<AccessTokenAppIdPair> f() {
        monitor-enter(this);
        Set<AccessTokenAppIdPair> r0 = this.a.keySet();     // Catch: Throwable -> L6
        Intrinsics.checkNotNullExpressionValue(r0, "stateMap.keys");     // Catch: Throwable -> L6
        monitor-exit(this);
        return r0;
    L6:
        th = move-exception;
        throw th;
    }
}
