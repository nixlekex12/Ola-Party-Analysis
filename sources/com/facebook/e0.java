package com.facebook;

import android.content.Intent;
import com.facebook.internal.z0;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
public final class e0 {

    @NotNull
    public static final a d = null;
    private static volatile e0 e;

    @NotNull
    private final androidx.localbroadcastmanager.content.a a;

    @NotNull
    private final d0 b;

    @Nullable
    private Profile c;

    @Metadata
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @JvmStatic
        @NotNull
        public final synchronized e0 a() {
            monitor-enter(this);
        L12:
            th = move-exception;
            throw th;
        L4:
            if (e0.a() != null) goto L6;
            androidx.localbroadcastmanager.content.a r0 = androidx.localbroadcastmanager.content.a.b(w.l());     // Catch: Throwable -> L12
            Intrinsics.checkNotNullExpressionValue(r0, "getInstance(applicationContext)");     // Catch: Throwable -> L12
            e0.b(new e0(r0, new d0()));     // Catch: Throwable -> L12
        L6:
            e0 r1 = e0.a();     // Catch: Throwable -> L12
            if (r1 == null) goto L10;
            monitor-exit(this);
            return r1;
        L10:
            Intrinsics.x("instance");     // Catch: Throwable -> L12
            throw null;     // Catch: Throwable -> L12
        }
    }

    static {
        d = new a(null);
    }

    public e0(@NotNull androidx.localbroadcastmanager.content.a r2, @NotNull d0 r3) {
        Intrinsics.checkNotNullParameter(r2, "localBroadcastManager");
        Intrinsics.checkNotNullParameter(r3, "profileCache");
        this.a = r2;
        this.b = r3;
    }

    public static final /* synthetic */ e0 a() {
        return e;
    }

    public static final /* synthetic */ void b(e0 r0) {
        e = r0;
    }

    private final void e(Profile r3, Profile r4) {
        Intent r0 = new Intent("com.facebook.sdk.ACTION_CURRENT_PROFILE_CHANGED");
        r0.putExtra("com.facebook.sdk.EXTRA_OLD_PROFILE", r3);
        r0.putExtra("com.facebook.sdk.EXTRA_NEW_PROFILE", r4);
        this.a.d(r0);
    }

    private final void g(Profile r2, boolean r3) {
        Profile r0 = this.c;
        this.c = r2;
        if (r3 == false) goto L9;
        d0 r4 = this.b;
        if (r2 == null) goto L7;
        r4.c(r2);
        goto L9
    L7:
        r4.a();
    L9:
        if (z0.e(r0, r2) == true) goto L12;
        e(r0, r2);
        return;
    }

    @Nullable
    public final Profile c() {
        return this.c;
    }

    public final boolean d() {
        Profile r0 = this.b.b();
        if (r0 == null) goto L6;
        g(r0, false);
        return true;
    L6:
        return false;
    }

    public final void f(@Nullable Profile r2) {
        g(r2, true);
    }
}
