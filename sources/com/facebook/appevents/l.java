package com.facebook.appevents;

import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
public final class l {

    @NotNull
    public static final l a = null;
    private static final String b = null;

    static {
        a = new l();
        b = l.class.getName();
    }

    private l() {
    }

    @JvmStatic
    public static final synchronized void a(@NotNull AccessTokenAppIdPair r2, @NotNull d0 r3) {
        monitor-enter(l.class);
    L15:
        th = move-exception;
        throw th;
    L5:
        if (com.facebook.internal.instrument.crashshield.a.d(l.class) == false) goto L18;
        monitor-exit(l.class);
        return;
    L18:
        Intrinsics.checkNotNullParameter(r2, "accessTokenAppIdPair");     // Catch: Throwable -> L11
        Intrinsics.checkNotNullParameter(r3, "appEvents");     // Catch: Throwable -> L11
        com.facebook.appevents.internal.g.b();     // Catch: Throwable -> L11
        PersistedEvents r1 = d.a();     // Catch: Throwable -> L11
        r1.addEvents(r2, r3.d());     // Catch: Throwable -> L11
        d.b(r1);     // Catch: Throwable -> L11
        monitor-exit(l.class);
        return;
    L11:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, l.class);     // Catch: Throwable -> L15
    }

    @JvmStatic
    public static final synchronized void b(@NotNull c r5) {
        monitor-enter(l.class);
    L23:
        th = move-exception;
        throw th;
    L5:
        if (com.facebook.internal.instrument.crashshield.a.d(l.class) == false) goto L27;
        monitor-exit(l.class);
        return;
    L27:
        Intrinsics.checkNotNullParameter(r5, "eventsToPersist");     // Catch: Throwable -> L19
        com.facebook.appevents.internal.g.b();     // Catch: Throwable -> L19
        PersistedEvents r1 = d.a();     // Catch: Throwable -> L19
        Iterator<AccessTokenAppIdPair> r2 = r5.f().iterator();     // Catch: Throwable -> L19
    L10:
        if (r2.hasNext() == false) goto L16;
        AccessTokenAppIdPair r3 = r2.next();     // Catch: Throwable -> L19
        d0 r4 = r5.c(r3);     // Catch: Throwable -> L19
        if (r4 == null) goto L15;
        r1.addEvents(r3, r4.d());     // Catch: Throwable -> L19
        goto L10
    L15:
        throw new IllegalStateException("Required value was null.".toString());     // Catch: Throwable -> L19
    L16:
        d.b(r1);     // Catch: Throwable -> L19
        monitor-exit(l.class);
        return;
    L19:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, l.class);     // Catch: Throwable -> L23
    }
}
