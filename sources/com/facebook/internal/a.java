package com.facebook.internal;

import android.content.Intent;
import com.huawei.hms.api.FailedBinderCallBack;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
public final class a {

    @NotNull
    public static final C0326a d = null;

    @Nullable
    private static a e;
    private int a;

    @NotNull
    private final UUID b;

    @Nullable
    private Intent c;

    /* JADX INFO: renamed from: com.facebook.internal.a$a, reason: collision with other inner class name */
    @Metadata
    public static final class C0326a {
        private C0326a() {
        }

        public /* synthetic */ C0326a(DefaultConstructorMarker r1) {
            this();
        }

        public static final /* synthetic */ boolean a(C0326a r0, a r1) {
            return r0.d(r1);
        }

        private final synchronized boolean d(a r2) {
            monitor-enter(this);
            a r0 = c();     // Catch: Throwable -> L9
            a.b(r2);     // Catch: Throwable -> L9
            if (r0 == null) goto L6;
            boolean r3 = true;
        L7:
            monitor-exit(this);
            return r3;
        L6:
            r3 = false;
        L9:
            th = move-exception;
            throw th;
        }

        @JvmStatic
        @Nullable
        public final synchronized a b(@NotNull UUID r4, int r5) {
            monitor-enter(this);
            Intrinsics.checkNotNullParameter(r4, FailedBinderCallBack.CALLER_ID);     // Catch: Throwable -> L15
            a r0 = c();     // Catch: Throwable -> L15
            if (r0 != null) goto L6;
        L13:
            monitor-exit(this);
            return null;
        L6:
            if (Intrinsics.c(r0.c(), r4) == false) goto L13;
            if (r0.d() != r5) goto L13;
            d(null);     // Catch: Throwable -> L15
            monitor-exit(this);
            return r0;
        L15:
            th = move-exception;
            throw th;
        }

        @Nullable
        public final a c() {
            return a.a();
        }
    }

    static {
        d = new C0326a(null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @JvmOverloads
    public a(int r3) {
        this(r3, null, 2, 0 == true ? 1 : 0);
    }

    @JvmOverloads
    public a(int r2, @NotNull UUID r3) {
        Intrinsics.checkNotNullParameter(r3, FailedBinderCallBack.CALLER_ID);
        this.a = r2;
        this.b = r3;
    }

    public /* synthetic */ a(int r1, UUID r2, int r3, DefaultConstructorMarker r4) {
        if ((r3 & 2) == 0) goto L5;
        r2 = UUID.randomUUID();
        Intrinsics.checkNotNullExpressionValue(r2, "randomUUID()");
    L5:
        this(r1, r2);
    }

    public static final /* synthetic */ a a() {
        if (com.facebook.internal.instrument.crashshield.a.d(a.class) == false) goto L10;
        return null;
    L10:
        return e;
    L7:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, a.class);
        return null;
    }

    public static final /* synthetic */ void b(a r2) {
        if (com.facebook.internal.instrument.crashshield.a.d(a.class) == false) goto L10;
        return;
    L10:
        e = r2;     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, a.class);
    }

    @NotNull
    public final UUID c() {
        if (com.facebook.internal.instrument.crashshield.a.d(this) == false) goto L10;
        return null;
    L10:
        return this.b;
    L7:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, this);
        return null;
    }

    public final int d() {
        if (com.facebook.internal.instrument.crashshield.a.d(this) == false) goto L10;
        return 0;
    L10:
        return this.a;
    L7:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, this);
        return 0;
    }

    @Nullable
    public final Intent e() {
        if (com.facebook.internal.instrument.crashshield.a.d(this) == false) goto L10;
        return null;
    L10:
        return this.c;
    L7:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, this);
        return null;
    }

    public final boolean f() {
        if (com.facebook.internal.instrument.crashshield.a.d(this) == false) goto L10;
        return false;
    L10:
        return C0326a.a(d, this);
    L7:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, this);
        return false;
    }

    public final void g(@Nullable Intent r2) {
        if (com.facebook.internal.instrument.crashshield.a.d(this) == false) goto L10;
        return;
    L10:
        this.c = r2;     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, this);
    }
}
