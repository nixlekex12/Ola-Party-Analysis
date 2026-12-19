package com.facebook;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import com.facebook.internal.a1;
import com.facebook.internal.z0;
import com.huawei.hms.support.api.entity.core.CommonCode;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
public abstract class g {

    @NotNull
    public static final a d = null;
    private static final String e = null;

    @NotNull
    private final BroadcastReceiver a;

    @NotNull
    private final androidx.localbroadcastmanager.content.a b;
    private boolean c;

    @Metadata
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    @Metadata
    private final class b extends BroadcastReceiver {
        final /* synthetic */ g a;

        public b(g r2) {
            Intrinsics.checkNotNullParameter(r2, "this$0");
            this.a = r2;
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(@NotNull Context r2, @NotNull Intent r3) {
            Intrinsics.checkNotNullParameter(r2, "context");
            Intrinsics.checkNotNullParameter(r3, CommonCode.Resolution.HAS_RESOLUTION_FROM_APK);
            if (Intrinsics.c("com.facebook.sdk.ACTION_CURRENT_ACCESS_TOKEN_CHANGED", r3.getAction()) == false) goto L6;
            z0 r4 = z0.a;
            z0.l0(g.a(), "AccessTokenChanged");
            AccessToken r5 = (AccessToken) r3.getParcelableExtra("com.facebook.sdk.EXTRA_OLD_ACCESS_TOKEN");
            AccessToken r6 = (AccessToken) r3.getParcelableExtra("com.facebook.sdk.EXTRA_NEW_ACCESS_TOKEN");
            this.a.d(r5, r6);
            return;
        }
    }

    static {
        d = new a(null);
        e = g.class.getSimpleName();
    }

    public g() {
        a1.o();
        this.a = new b(this);
        androidx.localbroadcastmanager.content.a r0 = androidx.localbroadcastmanager.content.a.b(w.l());
        Intrinsics.checkNotNullExpressionValue(r0, "getInstance(FacebookSdk.getApplicationContext())");
        this.b = r0;
        e();
    }

    public static final /* synthetic */ String a() {
        return e;
    }

    private final void b() {
        IntentFilter r0 = new IntentFilter();
        r0.addAction("com.facebook.sdk.ACTION_CURRENT_ACCESS_TOKEN_CHANGED");
        this.b.c(this.a, r0);
    }

    public final boolean c() {
        return this.c;
    }

    protected abstract void d(@Nullable AccessToken r1, @Nullable AccessToken r2);

    public final void e() {
        if (this.c == false) goto L5;
        return;
    L5:
        b();
        this.c = true;
    }

    public final void f() {
        if (this.c == true) goto L5;
        return;
    L5:
        this.b.e(this.a);
        this.c = false;
    }
}
