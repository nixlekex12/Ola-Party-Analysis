package com.yy.appbase.unifyconfig.config;

import android.content.Context;
import android.os.Build;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.webservice.webwindow.webviewx.WebViewXReuseProxy;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@SourceDebugExtension
public final class f3 extends com.yy.appbase.unifyconfig.config.a {

    @NotNull
    public static final a b = null;

    @Nullable
    private g3 a;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        public final boolean a() {
            com.yy.appbase.unifyconfig.config.a r0 = UnifyConfig.INSTANCE.getConfigData(BssCode.DEVICE_BLACK_LIST_CONFIG);
            if ((r0 instanceof f3) == false) goto L5;
            f3 r1 = (f3) r0;
        L6:
            if (r1 != null) goto L8;
        L10:
            return false;
        L8:
            if (r1.a() == false) goto L10;
            return true;
        L5:
            r1 = null;
            goto L6
        }

        public final boolean b() {
            com.yy.appbase.unifyconfig.config.a r0 = UnifyConfig.INSTANCE.getConfigData(BssCode.DEVICE_BLACK_LIST_CONFIG);
            if ((r0 instanceof f3) == false) goto L5;
            f3 r1 = (f3) r0;
        L6:
            if (r1 != null) goto L8;
        L10:
            return false;
        L8:
            if (r1.b() == false) goto L10;
            return true;
        L5:
            r1 = null;
            goto L6
        }

        public final boolean c() {
            com.yy.appbase.unifyconfig.config.a r0 = UnifyConfig.INSTANCE.getConfigData(BssCode.DEVICE_BLACK_LIST_CONFIG);
            if ((r0 instanceof f3) == false) goto L5;
            f3 r1 = (f3) r0;
        L6:
            if (r1 != null) goto L8;
        L10:
            return false;
        L8:
            if (r1.c() == false) goto L10;
            return true;
        L5:
            r1 = null;
            goto L6
        }
    }

    static {
        b = new a(null);
    }

    public f3() {
    }

    private final boolean e(int r2, int r3) {
        if (r3 == (-1)) goto L8;
        if (r3 == 0) goto L8;
        if (r3 == r2) goto L8;
        return false;
    L8:
        return true;
    }

    private final boolean f(String r4, String r5) {
        if (r5.length() != 0) goto L5;
        boolean r0 = true;
    L6:
        if (r0 == false) goto L9;
        return true;
    L9:
        if (com.yy.base.utils.p1.n(r5, "*") == false) goto L12;
        return true;
    L12:
        if (com.yy.base.utils.p1.n(r5, r4) == false) goto L14;
        return true;
    L14:
        return false;
    L5:
        r0 = false;
        goto L6
    }

    private final boolean g(String r6) {
        if (r6.length() != 0) goto L5;
        boolean r0 = true;
    L6:
        if (r0 == false) goto L8;
    L17:
        return true;
    L8:
        if (com.yy.base.utils.p1.n(r6, "*") == true) goto L17;
        com.yy.base.utils.v1 r1 = com.yy.base.utils.v1.a;
        Context r3 = com.yy.base.g.b;
        Intrinsics.checkNotNullExpressionValue(r3, "sApplicationContext");
        String r2 = r1.b(r3);
        if (r2 != null) goto L13;
    L16:
        return false;
    L13:
        if (com.yy.base.utils.p1.n(r6, r2) == false) goto L16;
        com.yy.base.logger.m.l("DeviceBlackListConfig", "match web view " + r2, new Object[0]);
        return true;
    L5:
        r0 = false;
        goto L6
    }

    public final boolean a() {
        g3 r0 = this.a;
        if (r0 == null) goto L25;
        List<com.yy.appbase.unifyconfig.config.data.b> r1 = r0.a();
        if (r1 == null) goto L43;
        Iterator<T> r2 = r1.iterator();
    L8:
        if (r2.hasNext() == false) goto L44;
        com.yy.appbase.unifyconfig.config.data.b r3 = (com.yy.appbase.unifyconfig.config.data.b) r2.next();
        if (e(Build.VERSION.SDK_INT, r3.f()) == false) goto L8;
        if (e(com.yy.base.g.e, r3.e()) == false) goto L8;
        String r4 = Build.MODEL;
        Intrinsics.checkNotNullExpressionValue(r4, "MODEL");
        if (f(r4, r3.d()) == false) goto L8;
        String r5 = Build.BRAND;
        Intrinsics.checkNotNullExpressionValue(r5, "BRAND");
        if (f(r5, r3.a()) == false) goto L8;
        String r6 = com.yy.base.utils.u.m();
        Intrinsics.checkNotNullExpressionValue(r6, "getGpuVendor()");
        if (f(r6, r3.c()) == false) goto L8;
        String r7 = com.yy.base.utils.u.k();
        Intrinsics.checkNotNullExpressionValue(r7, "getGpuName()");
        if (f(r7, r3.b()) == false) goto L8;
        if (g(r3.g()) == false) goto L8;
        return true;
    L44:
        return false;
    L43:
        return false;
    L25:
        return false;
    }

    public final boolean b() {
        g3 r0 = this.a;
        if (r0 == null) goto L25;
        List<com.yy.appbase.unifyconfig.config.data.b> r1 = r0.b();
        if (r1 == null) goto L43;
        Iterator<T> r2 = r1.iterator();
    L8:
        if (r2.hasNext() == false) goto L44;
        com.yy.appbase.unifyconfig.config.data.b r3 = (com.yy.appbase.unifyconfig.config.data.b) r2.next();
        if (e(Build.VERSION.SDK_INT, r3.f()) == false) goto L8;
        if (e(com.yy.base.g.e, r3.e()) == false) goto L8;
        String r4 = Build.MODEL;
        Intrinsics.checkNotNullExpressionValue(r4, "MODEL");
        if (f(r4, r3.d()) == false) goto L8;
        String r5 = Build.BRAND;
        Intrinsics.checkNotNullExpressionValue(r5, "BRAND");
        if (f(r5, r3.a()) == false) goto L8;
        String r6 = com.yy.base.utils.u.m();
        Intrinsics.checkNotNullExpressionValue(r6, "getGpuVendor()");
        if (f(r6, r3.c()) == false) goto L8;
        String r7 = com.yy.base.utils.u.k();
        Intrinsics.checkNotNullExpressionValue(r7, "getGpuName()");
        if (f(r7, r3.b()) == false) goto L8;
        if (g(r3.g()) == false) goto L8;
        return true;
    L44:
        return false;
    L43:
        return false;
    L25:
        return false;
    }

    public final boolean c() {
        g3 r0 = this.a;
        if (r0 == null) goto L25;
        List<com.yy.appbase.unifyconfig.config.data.b> r1 = r0.d();
        if (r1 == null) goto L43;
        Iterator<T> r2 = r1.iterator();
    L8:
        if (r2.hasNext() == false) goto L44;
        com.yy.appbase.unifyconfig.config.data.b r3 = (com.yy.appbase.unifyconfig.config.data.b) r2.next();
        if (e(Build.VERSION.SDK_INT, r3.f()) == false) goto L8;
        if (e(com.yy.base.g.e, r3.e()) == false) goto L8;
        String r4 = Build.MODEL;
        Intrinsics.checkNotNullExpressionValue(r4, "MODEL");
        if (f(r4, r3.d()) == false) goto L8;
        String r5 = Build.BRAND;
        Intrinsics.checkNotNullExpressionValue(r5, "BRAND");
        if (f(r5, r3.a()) == false) goto L8;
        String r6 = com.yy.base.utils.u.m();
        Intrinsics.checkNotNullExpressionValue(r6, "getGpuVendor()");
        if (f(r6, r3.c()) == false) goto L8;
        String r7 = com.yy.base.utils.u.k();
        Intrinsics.checkNotNullExpressionValue(r7, "getGpuName()");
        if (f(r7, r3.b()) == false) goto L8;
        if (g(r3.g()) == false) goto L8;
        return true;
    L44:
        return false;
    L43:
        return false;
    L25:
        return false;
    }

    public final int d() {
        g3 r0 = this.a;
        if (r0 == null) goto L8;
        Integer r1 = r0.c().get(Integer.valueOf(com.yy.base.g.e));
        if (r1 != null) goto L7;
        return 2;
    L7:
        return r1.intValue();
    L8:
        return 2;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    @NotNull
    public BssCode getBssCode() {
        return BssCode.DEVICE_BLACK_LIST_CONFIG;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public void parseConfig(@Nullable String r5) {
        if (CommonExtensionsKt.k(r5) == true) goto L10;
        com.yy.base.logger.m.d("DeviceBlackListConfig", "parseConfig error, configs is null or empty", new Object[0]);
        return;
    L10:
        this.a = (g3) com.yy.base.utils.json.a.j(r5, g3.class);     // Catch: Exception -> L6
        WebViewXReuseProxy.setMaxCount(d());     // Catch: Exception -> L6
        return;
    L6:
        e = move-exception;
        com.yy.base.logger.m.d("DeviceBlackListConfig", "parseConfig error, " + e.getMessage(), new Object[0]);
    }
}
