package com.facebook;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.facebook.internal.z0;
import com.huawei.hms.support.api.entity.core.CommonCode;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
public final class AuthenticationTokenManager {

    @NotNull
    public static final a d = null;

    @Nullable
    private static AuthenticationTokenManager e;

    @NotNull
    private final androidx.localbroadcastmanager.content.a a;

    @NotNull
    private final h b;

    @Nullable
    private AuthenticationToken c;

    @Metadata
    public static final class CurrentAuthenticationTokenChangedBroadcastReceiver extends BroadcastReceiver {
        public CurrentAuthenticationTokenChangedBroadcastReceiver() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(@NotNull Context r2, @NotNull Intent r3) {
            Intrinsics.checkNotNullParameter(r2, "context");
            Intrinsics.checkNotNullParameter(r3, CommonCode.Resolution.HAS_RESOLUTION_FROM_APK);
        }
    }

    @Metadata
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @JvmStatic
        @NotNull
        public final AuthenticationTokenManager a() {
            AuthenticationTokenManager r0 = AuthenticationTokenManager.a();
            if (r0 != null) goto L14;
            monitor-enter(this);
            AuthenticationTokenManager r1 = AuthenticationTokenManager.a();     // Catch: Throwable -> L11
            if (r1 != null) goto L9;
            androidx.localbroadcastmanager.content.a r2 = androidx.localbroadcastmanager.content.a.b(w.l());     // Catch: Throwable -> L11
            Intrinsics.checkNotNullExpressionValue(r2, "getInstance(applicationContext)");     // Catch: Throwable -> L11
            AuthenticationTokenManager r3 = new AuthenticationTokenManager(r2, new h());     // Catch: Throwable -> L11
            AuthenticationTokenManager.b(r3);     // Catch: Throwable -> L11
            r1 = r3;
        L9:
            monitor-exit(this);
            return r1;
        L11:
            th = move-exception;
            throw th;
        L14:
            return r0;
        }
    }

    static {
        d = new a(null);
    }

    public AuthenticationTokenManager(@NotNull androidx.localbroadcastmanager.content.a r2, @NotNull h r3) {
        Intrinsics.checkNotNullParameter(r2, "localBroadcastManager");
        Intrinsics.checkNotNullParameter(r3, "authenticationTokenCache");
        this.a = r2;
        this.b = r3;
    }

    public static final /* synthetic */ AuthenticationTokenManager a() {
        return e;
    }

    public static final /* synthetic */ void b(AuthenticationTokenManager r0) {
        e = r0;
    }

    private final void d(AuthenticationToken r4, AuthenticationToken r5) {
        Intent r0 = new Intent(w.l(), CurrentAuthenticationTokenChangedBroadcastReceiver.class);
        r0.setAction("com.facebook.sdk.ACTION_CURRENT_AUTHENTICATION_TOKEN_CHANGED");
        r0.putExtra("com.facebook.sdk.EXTRA_OLD_AUTHENTICATION_TOKEN", r4);
        r0.putExtra("com.facebook.sdk.EXTRA_NEW_AUTHENTICATION_TOKEN", r5);
        this.a.d(r0);
    }

    private final void f(AuthenticationToken r2, boolean r3) {
        AuthenticationToken r0 = c();
        this.c = r2;
        if (r3 == false) goto L9;
        h r4 = this.b;
        if (r2 == null) goto L7;
        r4.b(r2);
        goto L9
    L7:
        r4.a();
        z0 r5 = z0.a;
        z0.i(w.l());
    L9:
        if (z0.e(r0, r2) == true) goto L12;
        d(r0, r2);
        return;
    }

    @Nullable
    public final AuthenticationToken c() {
        return this.c;
    }

    public final void e(@Nullable AuthenticationToken r2) {
        f(r2, true);
    }
}
