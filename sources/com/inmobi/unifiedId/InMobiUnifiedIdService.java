package com.inmobi.unifiedId;

import androidx.annotation.VisibleForTesting;
import androidx.annotation.WorkerThread;
import com.inmobi.ads.exceptions.SdkNotInitializedException;
import com.inmobi.media.de;
import com.inmobi.media.fd;
import com.inmobi.media.fe;
import com.inmobi.media.he;
import com.inmobi.media.lb;
import com.inmobi.media.u5;
import com.inmobi.media.vc;
import com.inmobi.media.x4;
import java.util.HashMap;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
public final class InMobiUnifiedIdService {

    @NotNull
    public static final InMobiUnifiedIdService INSTANCE = null;

    @NotNull
    public static final AtomicBoolean a = null;

    static {
        INSTANCE = new InMobiUnifiedIdService();
        a = new AtomicBoolean();
    }

    public InMobiUnifiedIdService() {
    }

    public static final void a() {
        Intrinsics.checkNotNullExpressionValue("InMobiUnifiedIdService", "TAG");
        a.set(false);
        monitor-enter(x4.class);
        Objects.toString(x4.b);     // Catch: Throwable -> L19
        x4.b = null;     // Catch: Throwable -> L19
        monitor-exit(x4.class);
        JSONObject r0 = de.b;
        monitor-enter(r0);
        he r3 = de.d;     // Catch: Throwable -> L16
        if (r3 == null) goto L12;
        r3.B.compareAndSet(false, true);     // Catch: Throwable -> L16
    L12:
        de.d = null;     // Catch: Throwable -> L16
        de.c.clear();     // Catch: Throwable -> L16
        Unit r4 = Unit.a;     // Catch: Throwable -> L16
        monitor-exit(r0);
        u5.b(null);
        u5.a(null);
        u5.e = false;
        u5.d = false;
        return;
    L16:
        th = move-exception;
        throw th;
    L19:
        th = move-exception;
        throw th;
    }

    @JvmStatic
    @WorkerThread
    public static final void a(InMobiUnifiedIdInterface r4) {
        Intrinsics.checkNotNullExpressionValue("InMobiUnifiedIdService", "TAG");
        JSONObject r0 = u5.b();
        fe r1 = fe.a;
        if (r1.b(r0) == true) goto L8;
        if (r0 == null) goto L8;
        if (r1.c(r0) == false) goto L8;
    L7:
        de.a.a(r4);
        return;
    L8:
        if (r4 != null) goto L10;
        return;
    L10:
        if (r1.b(r0) == true) goto L12;
        r1.a(r4, r0, null);
        return;
    L12:
        if (a.get() == true) goto L7;
        r1.a(r4, null, new Error("Push api needs to called prior to fetch"));
    }

    public static final void a(InMobiUserDataModel r4) {
        Intrinsics.checkNotNullExpressionValue("InMobiUnifiedIdService", "TAG");
        Intrinsics.o("pushInternal ", r4);
        fe r0 = fe.a;
        if (r0.c() == false) goto L6;
    L4:
        Intrinsics.checkNotNullExpressionValue("InMobiUnifiedIdService", "TAG");
        return;
    L6:
        if (r0.b() == true) goto L4;
        if (Intrinsics.c(lb.a.o(), Boolean.TRUE) == true) goto L4;
        x4 r1 = x4.a;
        if (r4 == null) goto L14;
    L16:
        if (r4 == null) goto L20;
        InMobiUserDataModel r2 = x4.b;
        if (r2 == null) goto L20;
        boolean r3 = Intrinsics.c(r4, r2);
    L21:
        if (r3 == false) goto L26;
        if (a.get() == false) goto L26;
        Intrinsics.checkNotNullExpressionValue("InMobiUnifiedIdService", "TAG");
    L26:
        monitor-enter(x4.class);
        Objects.toString(x4.b);     // Catch: Throwable -> L44
        Objects.toString(r4);     // Catch: Throwable -> L44
        x4.b = r4;     // Catch: Throwable -> L44
        monitor-exit(x4.class);
        a.set(true);
        de r5 = de.a;
        JSONObject r6 = de.b;
        monitor-enter(r6);
    L41:
        th = move-exception;
        throw th;
    L32:
        if (r5.a() == false) goto L37;
        he r7 = de.d;     // Catch: Throwable -> L41
        if (r7 == null) goto L37;
        r7.B.compareAndSet(false, true);     // Catch: Throwable -> L41
    L37:
        Unit r8 = Unit.a;     // Catch: Throwable -> L41
        monitor-exit(r6);
        r5.b();
        return;
    L44:
        th = move-exception;
        throw th;
    L20:
        r3 = false;
        goto L21
    L14:
        if (x4.b != null) goto L16;
        r3 = true;
        goto L21
    }

    public static final void b(InMobiUnifiedIdInterface r0) {
        fetchUnifiedIdsInternal$media_release(r0);
    }

    @JvmStatic
    public static final void fetchUnifiedIds(@Nullable final InMobiUnifiedIdInterface r3) {
        Intrinsics.checkNotNullExpressionValue("InMobiUnifiedIdService", "TAG");
        if (vc.q() == false) goto L6;
        vc.a(new c(r3));
        return;
    L6:
        Intrinsics.checkNotNullExpressionValue("InMobiUnifiedIdService", "TAG");
        throw new SdkNotInitializedException("InMobiUnifiedIdService");
    }

    @JvmStatic
    @WorkerThread
    public static final void fetchUnifiedIdsInternal$media_release(@Nullable InMobiUnifiedIdInterface r4) {
        Intrinsics.checkNotNullExpressionValue("InMobiUnifiedIdService", "TAG");
        fd.a("FetchApiInvoked", new HashMap(), null, 4);
        fe r0 = fe.a;
        if (r0.c() == false) goto L8;
        Intrinsics.checkNotNullExpressionValue("InMobiUnifiedIdService", "TAG");
        Error r1 = new Error("UnifiedId Service not enabled, please connect with your respective partner manager");
    L5:
        r0.a(r4, null, r1);
        return;
    L8:
        if (r0.b() == false) goto L11;
        Intrinsics.checkNotNullExpressionValue("InMobiUnifiedIdService", "TAG");
        r1 = new Error("User has opted out for tracking");
        goto L5
    L11:
        if (Intrinsics.c(lb.a.o(), Boolean.TRUE) == false) goto L14;
        Intrinsics.checkNotNullExpressionValue("InMobiUnifiedIdService", "TAG");
        r1 = new Error("User has age restriction");
        goto L5
    L14:
        monitor-enter(de.class);
        de r2 = de.a;     // Catch: Throwable -> L22
        if (r2.a() == false) goto L18;
        r2.a(r4);     // Catch: Throwable -> L22
    L19:
        Unit r5 = Unit.a;     // Catch: Throwable -> L22
        monitor-exit(de.class);
        return;
    L18:
        a(r4);     // Catch: Throwable -> L22
    L22:
        th = move-exception;
        throw th;
    }

    @VisibleForTesting
    public static /* synthetic */ void isPushCalled$annotations() {
    }

    @JvmStatic
    public static final void push(@Nullable final InMobiUserDataModel r3) {
        Intrinsics.checkNotNullExpressionValue("InMobiUnifiedIdService", "TAG");
        Intrinsics.o("push ", r3);
        if (vc.q() == false) goto L6;
        vc.a(new b(r3));
        return;
    L6:
        Intrinsics.checkNotNullExpressionValue("InMobiUnifiedIdService", "TAG");
        throw new SdkNotInitializedException("InMobiUnifiedIdService");
    }

    @JvmStatic
    public static final void reset() {
        Intrinsics.checkNotNullExpressionValue("InMobiUnifiedIdService", "TAG");
        if (vc.q() == false) goto L6;
        vc.a(new a());
        return;
    L6:
        Intrinsics.checkNotNullExpressionValue("InMobiUnifiedIdService", "TAG");
        throw new SdkNotInitializedException("InMobiUnifiedIdService");
    }

    @NotNull
    public final AtomicBoolean isPushCalled() {
        return a;
    }
}
