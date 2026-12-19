package com.inmobi.media;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import androidx.browser.customtabs.CustomTabsIntent;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public final class j2 implements i3.b, Application.ActivityLifecycleCallbacks {

    @NotNull
    public final String a;

    @Nullable
    public final f2 b;

    @NotNull
    public final qb c;

    @NotNull
    public final String d;

    @NotNull
    public final i3 e;

    @NotNull
    public final Context f;

    public j2(@NotNull String r2, @NotNull Context r3, @Nullable f2 r4, @NotNull qb r5, @NotNull String r6) {
        Intrinsics.checkNotNullParameter(r2, "urlToLoad");
        Intrinsics.checkNotNullParameter(r3, "context");
        Intrinsics.checkNotNullParameter(r5, "redirectionValidator");
        Intrinsics.checkNotNullParameter(r6, "api");
        this.a = r2;
        this.b = r4;
        this.c = r5;
        this.d = r6;
        i3 r7 = new i3();
        this.e = r7;
        r7.a(this);
        Context r8 = r3.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(r8, "context.applicationContext");
        this.f = r8;
        a(r3);
    }

    @Override // com.inmobi.media.i3.b
    public void a() {
    }

    @Override // com.inmobi.media.i3.b
    public void a(int r1, @Nullable Bundle r2) {
        if (r1 != 5) goto L5;
        f2 r3 = this.b;
        if (r3 == null) goto L19;
        r3.b();
        return;
    L19:
        return;
    L5:
        if (r1 != 6) goto L17;
        f2 r4 = this.b;
        if (r4 == null) goto L18;
        r4.a();
        return;
    L18:
        return;
    }

    public final void a(Context r1) {
        vc.a(r1, this);
    }

    @Override // com.inmobi.media.i3.b
    public void b() {
        Uri r0 = Uri.parse(this.a);
        Intrinsics.checkNotNullExpressionValue(r0, "parse(urlToLoad)");
        i3 r2 = this.e;
        androidx.browser.customtabs.d r3 = r2.a;
        if (r3 != null) goto L5;
        androidx.browser.customtabs.m r4 = null;
    L6:
        CustomTabsIntent.b r1 = new CustomTabsIntent.b(r4);
        r1.b();
        i3.a r5 = i3.d;
        Context r6 = this.f;
        CustomTabsIntent r7 = r1.a();
        Intrinsics.checkNotNullExpressionValue(r7, "intentBuilder.build()");
        f2 r8 = this.b;
        qb r9 = this.c;
        String r10 = this.d;
        Intrinsics.checkNotNullParameter(r6, "context");
        Intrinsics.checkNotNullParameter(r7, "customTabsIntent");
        Intrinsics.checkNotNullParameter(r0, "uri");
        Intrinsics.checkNotNullParameter(r9, "redirectionValidator");
        Intrinsics.checkNotNullParameter(r10, "api");
        String r11 = l3.a(r6);
        if (r11 != null) goto L12;
        Intrinsics.checkNotNullExpressionValue("i3", "LOG_TAG");     // Catch: Exception -> L14
        if (r8 == null) goto L19;
        String r12 = r0.toString();     // Catch: Exception -> L14
        Intrinsics.checkNotNullExpressionValue(r12, "uri.toString()");     // Catch: Exception -> L14
        r8.a(r12, r10);     // Catch: Exception -> L14
    L19:
        return;
    L12:
        r7.a.setFlags(268435456);     // Catch: Exception -> L14
        r7.a.setPackage(r11);     // Catch: Exception -> L14
        r7.a(r6, r0);     // Catch: Exception -> L14
    L14:
        p2 r13 = p2.a;     // Catch: Exception -> L16
        String r14 = r0.toString();     // Catch: Exception -> L16
        Intrinsics.checkNotNullExpressionValue(r14, "uri.toString()");     // Catch: Exception -> L16
        r13.a(r6, r14, r9, r10);     // Catch: Exception -> L16
    L17:
        i3.a r15 = i3.d;
        return;
    L16:
        i3.a r16 = i3.d;
        goto L17
    L5:
        r4 = r3.f(new k3(r2));
        goto L6
    }

    public final void c() {
        i3 r0 = this.e;
        Context r1 = this.f;
        if (r0.a != null) goto L11;
        if (r1 == null) goto L12;
        String r2 = l3.a(r1);
        if (r2 == null) goto L13;
        j3 r3 = new j3(r0);
        r0.b = r3;
        androidx.browser.customtabs.d.a(r1, r2, r3);
        return;
    L13:
        return;
    L12:
        return;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(@NotNull Activity r1, @Nullable Bundle r2) {
        Intrinsics.checkNotNullParameter(r1, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(@NotNull Activity r5) {
        Intrinsics.checkNotNullParameter(r5, "activity");
        i3 r0 = this.e;
        Context r1 = this.f;
        r0.getClass();
        Intrinsics.checkNotNullParameter(r1, "context");
        androidx.browser.customtabs.i r2 = r0.b;
        if (r2 == null) goto L6;
        r1.unbindService(r2);
        r0.a = null;
    L6:
        r0.b = null;
        r5.getApplication().unregisterActivityLifecycleCallbacks(this);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(@NotNull Activity r2) {
        Intrinsics.checkNotNullParameter(r2, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(@NotNull Activity r2) {
        Intrinsics.checkNotNullParameter(r2, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(@NotNull Activity r2, @NotNull Bundle r3) {
        Intrinsics.checkNotNullParameter(r2, "activity");
        Intrinsics.checkNotNullParameter(r3, "outState");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(@NotNull Activity r2) {
        Intrinsics.checkNotNullParameter(r2, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(@NotNull Activity r2) {
        Intrinsics.checkNotNullParameter(r2, "activity");
    }
}
