package com.hgrouter.lifecycle.activity;

import android.app.Activity;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.SystemClock;
import android.view.KeyEvent;
import androidx.appcompat.app.AppCompatActivity;
import com.hgrouter.HgRouter;
import com.hgrouter.lifecycle.f;
import com.hgrouter.yyuri.d;
import com.huawei.hms.support.api.entity.core.CommonCode;
import com.yy.base.activity.ActivityLifecycleImpl;
import com.yy.base.activity.c;
import com.yy.base.g;
import com.yy.framework.core.e;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public abstract class BaseMainActivity extends AppCompatActivity {

    @Nullable
    private c j;

    @NotNull
    private final String k;
    private boolean l;

    public static final class a implements ActivityLifecycleImpl.e {
        final /* synthetic */ BaseMainActivity a;

        a(BaseMainActivity r1) {
            this.a = r1;
        }

        @Override // com.yy.base.activity.ActivityLifecycleImpl.e
        public void a() {
            com.yy.base.a.l(this.a.h(), "onAppUIDestroyed", new Object[0]);
            HgRouter.o("hgroute_app_destroyed", false, 2, null);
            z.i().l(y.a(e.b));
        }

        @Override // com.yy.base.activity.ActivityLifecycleImpl.e
        public void b() {
            com.yy.base.a.l(this.a.h(), "onAppForeground", new Object[0]);
            g.t = true;
            f.a.k();
            z.i().l(new y(e.e, Boolean.TRUE));
        }

        @Override // com.yy.base.activity.ActivityLifecycleImpl.e
        public void c() {
            com.yy.base.a.l(this.a.h(), "onAppBackground", new Object[0]);
            g.t = false;
            f.a.h();
            z.i().l(new y(e.e, Boolean.FALSE));
        }
    }

    public static final class b implements ActivityLifecycleImpl.c {
        final /* synthetic */ BaseMainActivity a;

        b(BaseMainActivity r1) {
            this.a = r1;
        }

        @Override // com.yy.base.activity.ActivityLifecycleImpl.c
        public void onActivityPaused(@Nullable Activity r3) {
            if (Intrinsics.c(r3, this.a) == false) goto L6;
            com.yy.base.a.l(this.a.h(), "onActivityPaused", new Object[0]);
            z.i().l(y.b(e.f, Boolean.FALSE));
            return;
        }

        @Override // com.yy.base.activity.ActivityLifecycleImpl.c
        public void onActivityResumed(@Nullable Activity r3) {
            if (Intrinsics.c(r3, this.a) == false) goto L6;
            com.yy.base.a.l(this.a.h(), "onActivityResumed", new Object[0]);
            z.i().l(y.b(e.f, Boolean.TRUE));
            return;
        }
    }

    public BaseMainActivity() {
        String r0 = getClass().getSimpleName();
        Intrinsics.checkNotNullExpressionValue(r0, "this::class.java.simpleName");
        this.k = r0;
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.core.app.ComponentActivity, android.app.Activity, android.view.Window.Callback
    public boolean dispatchKeyEvent(@NotNull KeyEvent r6) {
        Intrinsics.checkNotNullParameter(r6, "event");
        com.yy.base.a.l(this.k, "dispatchKeyEvent action: " + r6.getAction(), new Object[0]);
        c r0 = this.j;
        if (r0 != null) goto L5;
    L8:
        boolean r1 = super.dispatchKeyEvent(r6);
        com.yy.base.a.l(this.k, "dispatchKeyEvent super  action: " + r6.getAction() + ", result: " + r1, new Object[0]);
        return r1;
    L5:
        if (r0.dispatchKeyEvent(r6) == false) goto L8;
        return true;
    }

    @NotNull
    public abstract c g();

    @NotNull
    protected final String h() {
        return this.k;
    }

    protected boolean i() {
        return false;
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    protected void onActivityResult(int r4, int r5, @Nullable Intent r6) {
        super.onActivityResult(r4, r5, r6);
        com.yy.base.a.l(this.k, "onActivityResult requestCode:" + r4 + " resultCode:" + r5 + ", data:" + r6, new Object[0]);
        c r0 = this.j;
        if (r0 == null) goto L5;
        r0.onActivityResult(r4, r5, r6);
    L5:
        com.yy.base.activity.b.b(r4, r5, r6);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        com.yy.base.a.l(this.k, "onBackPressed", new Object[0]);
        c r0 = this.j;
        if (r0 == null) goto L15;
        if (r0 != null) goto L6;
    L8:
        boolean r1 = false;
    L9:
        if (r1 == true) goto L15;
        return;
    L6:
        if (r0.onBackPressed() == true) goto L8;
        r1 = true;
    L15:
        com.yy.base.a.l(this.k, "onBackPressed moveTaskToBack", new Object[0]);     // Catch: Exception -> L12
        moveTaskToBack(true);     // Catch: Exception -> L12
        g.i = true;     // Catch: Exception -> L12
        return;
    L12:
        e = move-exception;
        com.yy.base.a.d(this.k, e);
        super.onBackPressed();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(@NotNull Configuration r4) {
        Intrinsics.checkNotNullParameter(r4, "newConfig");
        super.onConfigurationChanged(r4);
        com.yy.base.a.l(this.k, "onConfigurationChanged", new Object[0]);
        c r0 = this.j;
        if (r0 == null) goto L5;
        r0.onConfigurationChanged(r4);
    L5:
        z.i().l(y.a(e.d));
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(@Nullable Bundle r5) {
        if (this.l == false) goto L6;
        super.onCreate(r5);
        return;
    L6:
        g.c = this;
        HgRouter.n("hgroute_before_main_activity_create", true);
        ActivityLifecycleImpl.i().s(getClass().getName());
        super.onCreate(r5);
        com.hgrouter.service.b r6 = HgRouter.g(com.yy.framework.service.e.class);
        Intrinsics.e(r6);
        ((com.yy.framework.service.e) r6).Nx(this);
        g.g = SystemClock.uptimeMillis();
        ActivityLifecycleImpl.i().a(new a(this));
        ActivityLifecycleImpl.i().q(new b(this));
        com.hgrouter.stat.a.b("MainActivityProxy.onCreate");
        c r0 = g();
        this.j = r0;
        if (r0 == null) goto L9;
        Intent r3 = getIntent();
        Intrinsics.checkNotNullExpressionValue(r3, CommonCode.Resolution.HAS_RESOLUTION_FROM_APK);
        r0.d(r3);
    L9:
        com.hgrouter.stat.a.a("MainActivityProxy.onCreate");
        g.h = true;
        HgRouter.o("hgroute_main_activity_created", false, 2, null);
        Intent r7 = getIntent();
        Intrinsics.checkNotNullExpressionValue(r7, CommonCode.Resolution.HAS_RESOLUTION_FROM_APK);
        d.a(r7);
        com.yy.base.a.l(this.k, "onCreate", new Object[0]);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        com.yy.base.a.l(this.k, "onDestroy", new Object[0]);
        c r0 = this.j;
        if (r0 == null) goto L5;
        r0.onDestroy();
    L5:
        this.l = false;
        com.yy.base.activity.b.a();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onNewIntent(@NotNull Intent r4) {
        Intrinsics.checkNotNullParameter(r4, CommonCode.Resolution.HAS_RESOLUTION_FROM_APK);
        super.onNewIntent(r4);
        com.yy.base.a.l(this.k, "onNewIntent", new Object[0]);
        c r0 = this.j;
        if (r0 == null) goto L5;
        r0.a(r4);
    L5:
        d.a(r4);
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onPause() {
        super.onPause();
        com.yy.base.a.l(this.k, "onPause", new Object[0]);
        c r0 = this.j;
        if (r0 == null) goto L6;
        r0.onPause();
        return;
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onRequestPermissionsResult(int r4, @NotNull String[] r5, @NotNull int[] r6) {
        Intrinsics.checkNotNullParameter(r5, "permissions");
        Intrinsics.checkNotNullParameter(r6, "grantResults");
        super.onRequestPermissionsResult(r4, r5, r6);
        com.yy.base.a.l(this.k, "onRequestPermissionsResult", new Object[0]);
        c r0 = this.j;
        if (r0 == null) goto L6;
        r0.onRequestPermissionsResult(r4, r5, r6);
        return;
    }

    @Override // android.app.Activity
    protected void onRestart() {
        super.onRestart();
        com.yy.base.a.l(this.k, "onRestart", new Object[0]);
        c r0 = this.j;
        if (r0 == null) goto L6;
        r0.b();
        return;
    }

    @Override // android.app.Activity
    protected void onRestoreInstanceState(@NotNull Bundle r4) {
        Intrinsics.checkNotNullParameter(r4, "savedInstanceState");
        super.onRestoreInstanceState(r4);
        com.yy.base.a.l(this.k, "onRestoreInstanceState", new Object[0]);
        c r0 = this.j;
        if (r0 == null) goto L6;
        r0.c(r4);
        return;
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        com.yy.base.a.l(this.k, "onResume", new Object[0]);
        c r0 = this.j;
        if (r0 == null) goto L6;
        r0.onResume();
        return;
    }

    @Override // androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onSaveInstanceState(@NotNull Bundle r4) {
        Intrinsics.checkNotNullParameter(r4, "outState");
        super.onSaveInstanceState(r4);
        com.yy.base.a.l(this.k, "onSaveInstanceState", new Object[0]);
        c r0 = this.j;
        if (r0 == null) goto L6;
        r0.onSaveInstanceState(r4);
        return;
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onStart() {
        super.onStart();
        com.yy.base.a.l(this.k, "onStart", new Object[0]);
        c r0 = this.j;
        if (r0 == null) goto L6;
        r0.onStart();
        return;
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onStop() {
        super.onStop();
        com.yy.base.a.l(this.k, "onStop", new Object[0]);
        c r0 = this.j;
        if (r0 == null) goto L6;
        r0.onStop();
        return;
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onWindowFocusChanged(boolean r4) {
        super.onWindowFocusChanged(r4);
        com.yy.base.a.l(this.k, "onWindowFocusChanged", new Object[0]);
        c r0 = this.j;
        if (r0 == null) goto L6;
        r0.onWindowFocusChanged(r4);
    L6:
        if (i() == true) goto L12;
        if (r4 == true) goto L9;
        return;
    L9:
        if (g.w == false) goto L14;
        f.w();
        return;
    L14:
        return;
    }
}
