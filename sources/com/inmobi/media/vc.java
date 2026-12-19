package com.inmobi.media;

import android.annotation.TargetApi;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Binder;
import android.os.Build;
import android.webkit.WebSettings;
import android.webkit.WebView;
import androidx.annotation.VisibleForTesting;
import androidx.annotation.WorkerThread;
import com.huawei.hms.support.api.entity.core.CommonCode;
import java.io.File;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public final class vc {

    @NotNull
    public static final vc a = null;

    @Nullable
    public static Context b = null;

    @NotNull
    public static String c = "";

    @Nullable
    public static String d;

    @NotNull
    public static final AtomicBoolean e = null;

    @NotNull
    public static final kotlin.j f = null;
    public static boolean g;
    public static final ExecutorService h = null;
    public static int i;

    public static final class a extends Lambda implements Function0<h8> {
        public static final a a = null;

        static {
            a = new a();
        }

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public h8 invoke() {
            return new h8();
        }
    }

    static {
        a = new vc();
        String r0 = vc.class.getSimpleName();
        e = new AtomicBoolean();
        f = kotlin.k.b(a.a);
        Intrinsics.checkNotNullExpressionValue(r0, "TAG");
        h = com.yy.base.taskexecutor.hook.a.i(new q5(r0), "\u200bcom.inmobi.media.vc", "com.inmobi.media.vc#<clinit>");
    }

    public vc() {
    }

    @JvmStatic
    public static final void a(@Nullable Context r1, @NotNull Application.ActivityLifecycleCallbacks r2) {
        Intrinsics.checkNotNullParameter(r2, "lifecycleCallbacks");
        if ((r1 instanceof Activity) == true) goto L5;
        return;
    L5:
        Activity r3 = (Activity) r1;
        r3.getApplication().unregisterActivityLifecycleCallbacks(r2);
        r3.getApplication().registerActivityLifecycleCallbacks(r2);
    }

    @JvmStatic
    public static final void a(@NotNull Runnable r1) {
        Intrinsics.checkNotNullParameter(r1, "runnable");
        h.submit(r1);
    }

    public static final void a(boolean r1) {
        e.set(r1);
    }

    @Nullable
    public static final String b() {
        return d;
    }

    @JvmStatic
    public static final void b(@NotNull Context r3, @NotNull String r4) {
        Intrinsics.checkNotNullParameter(r3, "context");
        Intrinsics.checkNotNullParameter(r4, "accountId");
        vc r0 = a;
        i = 1;
        b = r3.getApplicationContext();
        e.set(true);
        r0.b(r3);
        d = r4;
    }

    public static final void b(boolean r0) {
        g = r0;
    }

    @JvmStatic
    public static /* synthetic */ void c() {
    }

    public static final void c(Context r2) {
        Intrinsics.checkNotNullParameter(r2, "$context");
        Intrinsics.checkNotNullParameter(r2, "context");     // Catch: Exception -> L5
        WebView r0 = new WebView(r2);     // Catch: Exception -> L5
        r0.setWebViewClient(new jf());     // Catch: Exception -> L5
        String r3 = r0.getSettings().getUserAgentString();     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r3, "WebViewUtils.getSafeWebV….settings.userAgentString");     // Catch: Exception -> L5
        c = r3;     // Catch: Exception -> L5
        return;
    L5:
        e = move-exception;
        f(null);
        Intrinsics.checkNotNullExpressionValue("vc", "TAG");
        Intrinsics.o("SDK encountered an unexpected error in SdkContext.fetchWebviewUserAgent().handler() method; ", e.getMessage());
    }

    @VisibleForTesting
    public static final void c(@Nullable String r0) {
        d = r0;
    }

    @Nullable
    public static final Context d() {
        return b;
    }

    @JvmStatic
    public static /* synthetic */ void e() {
    }

    @NotNull
    public static final h8 f() {
        return (h8) f.getValue();
    }

    @VisibleForTesting
    public static final void f(@Nullable Context r0) {
        b = r0;
    }

    @JvmStatic
    public static /* synthetic */ void g() {
    }

    public static /* synthetic */ void j() {
    }

    @NotNull
    public static final String k() {
        String r1 = "";
        if (c.length() != 0) goto L5;
        boolean r4 = true;
    L6:
        if (r4 == false) goto L24;
        r1 = a.d(b);     // Catch: Exception -> L10 je -> L12
    L22:
        c = r1;
        goto L24
    L12:
        e = move-exception;
        Intrinsics.checkNotNullExpressionValue("vc", "TAG");
        Intrinsics.o("SDK encountered an unexpected error in getting user agent information; ", e.getMessage());
        w5.a.a(new g2(e));
        String r0 = System.getProperty("http.agent");     // Catch: Exception -> L20
        if (r0 == null) goto L18;
        r1 = r0;
    L18:
        Intrinsics.checkNotNullExpressionValue("vc", "TAG");     // Catch: Exception -> L20
        Intrinsics.o("Using system-defined User Agent: ", r1);     // Catch: Exception -> L20
    L20:
        e = move-exception;
        Intrinsics.checkNotNullExpressionValue("vc", "TAG");
        Intrinsics.o("SDK encountered an unexpected error in getting property of http.agent; ", e.getMessage());
        Intrinsics.checkNotNullExpressionValue("vc", "TAG");
        w5.a.a(new g2(e));
    L10:
        e = move-exception;
        Intrinsics.checkNotNullExpressionValue("vc", "TAG");
        Intrinsics.o("SDK encountered an unexpected error in getting user agent information; ", e.getMessage());
    L24:
        return c;
    L5:
        r4 = false;
        goto L6
    }

    @JvmStatic
    public static /* synthetic */ void l() {
    }

    public static final boolean m() {
        return e.get();
    }

    @JvmStatic
    public static /* synthetic */ void n() {
    }

    public static final boolean o() {
        return g;
    }

    @JvmStatic
    public static /* synthetic */ void p() {
    }

    public static final boolean q() {
        if (i != 2) goto L5;
        return true;
    L5:
        return false;
    }

    @JvmStatic
    public static /* synthetic */ void r() {
    }

    @JvmStatic
    public static final void u() {
        b = null;
        d = null;
        i = 0;
    }

    @NotNull
    public final File a(@NotNull String r6) {
        Intrinsics.checkNotNullParameter(r6, "key");
        a();
        File r1 = e(b);
        int r2 = r6.length() / 2;
        String r3 = r6.substring(0, r2);
        Intrinsics.checkNotNullExpressionValue(r3, "(this as java.lang.Strin…ing(startIndex, endIndex)");
        String r4 = String.valueOf(r3.hashCode() & Integer.MAX_VALUE);
        String r7 = r6.substring(r2);
        Intrinsics.checkNotNullExpressionValue(r7, "(this as java.lang.String).substring(startIndex)");
        return new File(r1, Intrinsics.o(r4, Integer.valueOf(r7.hashCode() & Integer.MAX_VALUE)));
    }

    @WorkerThread
    public final void a() {
        Context r0 = b;
        if (r0 == null) goto L9;
        File r1 = e(r0);
        if (r1.mkdir() == true) goto L7;
        r1.isDirectory();
    L7:
        Intrinsics.checkNotNullExpressionValue("vc", "TAG");
        return;
    }

    @VisibleForTesting
    public final void a(int r1) {
        i = r1;
    }

    @WorkerThread
    public final void a(@NotNull Context r3) {
        Intrinsics.checkNotNullParameter(r3, "context");
        r4.a(e(r3));     // Catch: Exception -> L5
        return;
    L5:
        e = move-exception;
        Intrinsics.checkNotNullExpressionValue("vc", "TAG");
        Intrinsics.o("SDK encountered unexpected error in clearMediaCacheDirectory; ", e.getMessage());
    }

    public final void a(@NotNull Context r2, @NotNull Intent r3) {
        Intrinsics.checkNotNullParameter(r2, "context");
        Intrinsics.checkNotNullParameter(r3, CommonCode.Resolution.HAS_RESOLUTION_FROM_APK);
        if ((r2 instanceof Activity) == true) goto L5;
        r3.setFlags(268435456);
    L5:
        r2.startActivity(r3);
    }

    public final boolean a(@Nullable Context r5, @Nullable String r6) {
        if (r5 == null) goto L28;
        if (r6 == null) goto L33;
        PackageManager r1 = r5.getPackageManager();
        if (Build.VERSION.SDK_INT >= 23) goto L24;
        String r7 = r1.getNameForUid(Binder.getCallingUid());
        if (r7 != null) goto L11;
        return false;
    L11:
        if (r1.checkPermission(r6, r7) != 0) goto L30;
    L20:
        return true;
    L30:
        return false;
    L24:
        String[] r8 = r5.getPackageManager().getPackageInfo(r5.getPackageName(), 4096).requestedPermissions;     // Catch: Exception -> L22
        if (r8 == null) goto L31;
        int r2 = r8.length;     // Catch: Exception -> L22
        int r3 = 0;
    L17:
        if (r3 >= r2) goto L34;
        if (Intrinsics.c(r8[r3], r6) == true) goto L20;
        r3 = r3 + 1;
        goto L17
    L34:
        return false;
    L31:
        return false;
    L22:
        Intrinsics.checkNotNullExpressionValue("vc", "TAG");
        return false;
    L33:
        return false;
    L28:
        return false;
    }

    public final void b(Context r1) {
    }

    @WorkerThread
    public final void b(@NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, "primaryAccountId");
        Context r0 = b;
        if (r0 == null) goto L7;
        t6.b.a(r0, "coppa_store").b("im_accid", r4);
        return;
    }

    @TargetApi(17)
    public final String d(Context r2) throws je {
        if (r2 != null) goto L10;
        Context r3 = null;
    L5:
        String r4 = WebSettings.getDefaultUserAgent(r3);     // Catch: Exception -> L7
        Intrinsics.checkNotNullExpressionValue(r4, "{\n            WebSetting…icationContext)\n        }");     // Catch: Exception -> L7
        return r4;
    L7:
        e = move-exception;
        throw new je(e.getMessage());
    L10:
        r3 = r2.getApplicationContext();     // Catch: Exception -> L7
        goto L5
    }

    @NotNull
    public final File e(@Nullable Context r3) {
        if (r3 != null) goto L5;
        File r4 = null;
    L7:
        return new File(r4, "im_cached_content");
    L5:
        r4 = r3.getFilesDir();
        goto L7
    }

    @WorkerThread
    @Nullable
    public final String h() {
        Context r0 = b;
        if (r0 != null) goto L6;
        return null;
    L6:
        return t6.b.a(r0, "coppa_store").a("im_accid", null);
    }

    public final int i() {
        return i;
    }

    public final void s() {
        d = null;
        b = null;
        i = 3;
    }

    public final void t() {
        i = 2;
    }
}
