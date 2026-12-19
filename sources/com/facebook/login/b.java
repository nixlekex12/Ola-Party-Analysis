package com.facebook.login;

import android.content.ComponentName;
import android.net.Uri;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
public final class b extends androidx.browser.customtabs.i {

    @NotNull
    public static final a c = null;

    @Nullable
    private static androidx.browser.customtabs.d d;

    @Nullable
    private static androidx.browser.customtabs.m f;

    @NotNull
    private static final ReentrantLock g = null;

    @Metadata
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        public static final /* synthetic */ void a(a r0) {
            r0.d();
        }

        private final void d() {
            b.b().lock();
            if (b.c() != null) goto L8;
            androidx.browser.customtabs.d r0 = b.a();
            if (r0 == null) goto L8;
            b.d(r0.f(null));
        L8:
            b.b().unlock();
        }

        @JvmStatic
        @Nullable
        public final androidx.browser.customtabs.m b() {
            b.b().lock();
            androidx.browser.customtabs.m r0 = b.c();
            b.d(null);
            b.b().unlock();
            return r0;
        }

        @JvmStatic
        public final void c(@NotNull Uri r3) {
            Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.Notification.URL);
            d();
            b.b().lock();
            androidx.browser.customtabs.m r0 = b.c();
            if (r0 == null) goto L6;
            r0.i(r3, null, null);
        L6:
            b.b().unlock();
        }
    }

    static {
        c = new a(null);
        g = new ReentrantLock();
    }

    public b() {
    }

    public static final /* synthetic */ androidx.browser.customtabs.d a() {
        return d;
    }

    public static final /* synthetic */ ReentrantLock b() {
        return g;
    }

    public static final /* synthetic */ androidx.browser.customtabs.m c() {
        return f;
    }

    public static final /* synthetic */ void d(androidx.browser.customtabs.m r0) {
        f = r0;
    }

    @Override // androidx.browser.customtabs.i
    public void onCustomTabsServiceConnected(@NotNull ComponentName r3, @NotNull androidx.browser.customtabs.d r4) {
        Intrinsics.checkNotNullParameter(r3, "name");
        Intrinsics.checkNotNullParameter(r4, "newClient");
        r4.h(0);
        d = r4;
        a.a(c);
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(@NotNull ComponentName r2) {
        Intrinsics.checkNotNullParameter(r2, "componentName");
    }
}
