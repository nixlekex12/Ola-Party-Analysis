package com.yy.hiyo;

import android.R;
import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.res.Configuration;
import android.os.Build;
import android.os.Bundle;
import android.os.SystemClock;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.annotation.NonNull;
import com.yy.appbase.unifyconfig.config.y0;
import com.yy.base.bridge.j;
import com.yy.base.env.l;
import com.yy.base.g;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.a1;
import com.yy.base.utils.d1;
import com.yy.base.utils.g1;
import com.yy.base.utils.w0;
import com.yy.framework.core.t;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import com.yy.hiyo.aab.BaseSplitActivity;
import com.yy.hiyo.applicationroute.i;
import com.yy.hiyo.appopenad.WaitSplashAppOpenAd;
import com.yy.hiyo.home.base.startup.h;
import com.yy.hiyo.newchannellist.NewChannelListRequest;

/* JADX INFO: loaded from: classes5.dex */
public class MainActivity extends BaseSplitActivity {
    private com.yy.hiyo.home.base.startup.e j;
    private t k;
    private boolean l;
    private boolean m;
    private volatile boolean n;
    private final WaitSplashAppOpenAd o;

    class a implements ViewTreeObserver.OnPreDrawListener {
        final /* synthetic */ View a;
        final /* synthetic */ MainActivity b;

        a(MainActivity r1, View r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            if (com.yy.hiyo.home.base.c.a() == true) goto L5;
        L8:
            return false;
        L5:
            if (l.E == true) goto L8;
            this.a.getViewTreeObserver().removeOnPreDrawListener(this);
            m.l("MainActivity", "onPreDraw() true", new Object[0]);
            return true;
        }
    }

    class b implements t {
        final /* synthetic */ int a;
        final /* synthetic */ int b;
        final /* synthetic */ Intent c;
        final /* synthetic */ MainActivity d;

        b(MainActivity r1, int r2, int r3, Intent r4) {
            this.d = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
        }

        @Override // com.yy.framework.core.t
        public void notify(y r4) {
            m.l("MainActivity", "onActivityResult notify", new Object[0]);
            if (r4 != null) goto L5;
        L7:
            z.i().t(com.yy.framework.core.e.h, MainActivity.g(this.d));
            MainActivity.h(this.d, null);
            return;
        L5:
            if (r4.a != com.yy.framework.core.e.h) goto L7;
            MainActivity.b(this.d).f(this.a, this.b, this.c);
            MainActivity.c(this.d, this.a, this.b, this.c);
            goto L7
        }
    }

    public MainActivity() {
        this.l = true;
        this.o = new WaitSplashAppOpenAd(this);
    }

    public static /* synthetic */ void a(MainActivity r0) {
        r0.l();
    }

    static /* synthetic */ com.yy.hiyo.home.base.startup.e b(MainActivity r0) {
        return r0.j;
    }

    static /* synthetic */ void c(MainActivity r0, int r1, int r2, Intent r3) {
        super.onActivityResult(r1, r2, r3);
    }

    static /* synthetic */ t g(MainActivity r0) {
        return r0.k;
    }

    static /* synthetic */ t h(MainActivity r0, t r1) {
        r0.k = r1;
        return r1;
    }

    private void i() {
        View r0 = findViewById(R.id.content);
        r0.getViewTreeObserver().addOnPreDrawListener(new a(this, r0));
        this.o.f();
    }

    private void j() {
        if (com.yy.base.startup.a.g().k() == false) goto L5;
        m();
        return;
    L5:
        Intent r0 = getIntent();
        if (r0 != null) goto L8;
    L11:
        p(r0);
        return;
    L8:
        if (r0.hasExtra("INTENT_EXTRA_FORCE_TO_FRONT") == false) goto L11;
        m.d("MainActivity", "handleForOriginActivity %s", new Object[]{r0.getExtras()});
    }

    private boolean k(Bundle r6) {
        if (Build.VERSION.SDK_INT <= 22) goto L8;
        if (l.K == true) goto L8;
        return true;
    L8:
        if (l.G() == false) goto L12;
        if (l.K() == false) goto L12;
    L15:
        m.d("MainActivity", "findNativeLibraryPath", new Object[0]);
        boolean r2 = h.d(this);
        this.l = r2;
        if (r2 == true) goto L19;
        super.onCreate(r6);
        h.f(this, "so miss");
        return false;
    L19:
        return true;
    L12:
        if (l.J() == true) goto L15;
        if (h.g() == false) goto L19;
        goto L15
    }

    private void l() {
        int r0 = Build.VERSION.SDK_INT;
        if (r0 >= 26) goto L5;
        return;
    L5:
        if (r0 <= 28) goto L8;
        return;
    L8:
        if (this.n == false) goto L11;
        return;
    L11:
        if (d1.g("main_activity_resume_hook", true) == true) goto L13;
        return;
    L13:
        this.n = true;
        d.a.a();
    }

    private void m() {
        com.yy.base.startup.a.g().e();
        MainActivity r0 = (MainActivity) com.yy.base.startup.a.g().h();
        r0.onNewIntent(getIntent());
        r0.onRestart();
        r0.onStart();
        r0.onResume();
    }

    private boolean n() {
        if (this.m == true) goto L5;
        return false;
    L5:
        boolean r0 = d1.g("main_activity_resume_catch", true);
        long r3 = d1.n("key_last_catch_main_activity_resume_time", 0);
        if (r0 == true) goto L8;
        return false;
    L8:
        if (Math.abs(r3 - System.currentTimeMillis()) <= 60000) goto L12;
        return true;
    L12:
        return false;
    }

    private String o() {
        return "Unable to resume activity {com.yy.hiyo/com.yy.hiyo.MainActivity}: java.lang.IllegalArgumentException";
    }

    private void p(Intent r5) {
        Object[] r1 = new Object[1];
        if (r5 != null) goto L5;
        Object r2 = "";
    L6:
        r1[0] = r2;
        m.l("MainActivity", "startOriginActivityByReorderToFront %s", r1);
        Intent r3 = new Intent();
        r3.setComponent(new ComponentName(this, MainActivity.class));
        if (r5 == null) goto L12;
        Bundle r4 = r5.getExtras();
        if (r4 != null) goto L11;
        r4 = new Bundle();
    L11:
        r4.putBoolean("INTENT_EXTRA_FORCE_TO_FRONT", true);
        r3.putExtras(r4);
    L12:
        r3.addFlags(262144);
        Activity r0 = com.yy.base.startup.a.g().f();
        if ((r0 instanceof MainActivity) == false) goto L16;
        r0.startActivity(r3);
        ((MainActivity) r0).onNewIntent(r5);
        return;
    L16:
        return;
    L5:
        r2 = r5.getExtras();
        goto L6
    }

    private void q(String r6) {
        StringBuilder r0 = new StringBuilder();
        r0.append("liteapp run ");
        String r2 = "1";
        if (l.j0 == false) goto L5;
        String r1 = "1";
    L6:
        r0.append(r1);
        String r3 = r0.toString();
        StringBuilder r4 = new StringBuilder();
        r4.append(r3);
        r4.append(" end ");
        if (l.k0 == false) goto L9;
        String r5 = "1";
    L10:
        r4.append(r5);
        String r7 = r4.toString();
        StringBuilder r8 = new StringBuilder();
        r8.append(r7);
        r8.append(" myapp run ");
        if (l.l0 == false) goto L13;
        String r9 = "1";
    L14:
        r8.append(r9);
        String r10 = r8.toString();
        StringBuilder r11 = new StringBuilder();
        r11.append(r10);
        r11.append(" end ");
        if (l.m0 == true) goto L18;
        r2 = "0";
    L18:
        r11.append(r2);
        throw new RuntimeException(r11.toString() + " " + r6);
    L13:
        r9 = "0";
        goto L14
    L9:
        r5 = "0";
        goto L10
    L5:
        r1 = "0";
        goto L6
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    protected void attachBaseContext(Context r1) {
        super.attachBaseContext(com.yy.hiyo.login.base.language.a.g(r1));
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.core.app.ComponentActivity, android.app.Activity, android.view.Window.Callback
    public boolean dispatchKeyEvent(KeyEvent r7) {
        com.yy.hiyo.home.base.startup.e r0 = this.j;
        if (r0 == null) goto L10;
        int r1 = r0.a(r7);
        m.l("MainActivity", "dispatchKeyEvent:%d", new Object[]{Integer.valueOf(r1)});
        if (r1 != 1) goto L8;
        return true;
    L8:
        if (r1 != 2) goto L10;
        return false;
    L10:
        boolean r8 = super.dispatchKeyEvent(r7);
        m.l("MainActivity", "dispatchKeyEvent2:%b", new Object[]{Boolean.valueOf(r8)});
        return r8;
    }

    @Override // android.app.Activity
    public void finish() {
        super.finish();
        m.l("MainActivity", "finish()", new Object[0]);
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public SharedPreferences getSharedPreferences(String r3, int r4) {
        g1 r0 = g1.a;
        if (getApplicationContext() != null) goto L5;
        Context r1 = this;
    L6:
        r0.c(r1);
        return r0.f(this, r3, r4, true);
    L5:
        r1 = getApplicationContext();
        goto L6
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    protected void onActivityResult(int r4, int r5, Intent r6) {
        StringBuilder r0 = new StringBuilder();
        r0.append("onActivityResult requestCode: ");
        r0.append(r4);
        r0.append(", resultCode: ");
        r0.append(r5);
        r0.append(", mProxy: ");
        String r2 = "null";
        if (this.j != null) goto L5;
        String r1 = "null";
    L6:
        r0.append(r1);
        r0.append(", sIsServicesInited: ");
        r0.append(l.P);
        r0.append(", data: ");
        if (r6 == null) goto L10;
        r2 = r6.toString();
    L10:
        r0.append(r2);
        m.l("MainActivity", r0.toString(), new Object[0]);
        if (this.j != null) goto L14;
        return;
    L14:
        if (l.P == false) goto L16;
        this.j.f(r4, r5, r6);
        super.onActivityResult(r4, r5, r6);
    L17:
        com.yy.base.activity.b.b(r4, r5, r6);
        return;
    L16:
        this.k = new b(this, r4, r5, r6);
        z.i().p(com.yy.framework.core.e.h, this.k);
        goto L17
    L5:
        r1 = "not null";
        goto L6
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        com.yy.hiyo.home.base.startup.e r0 = this.j;
        if (r0 != null) goto L5;
    L16:
        m.l("MainActivity", "onBackPressed()", new Object[0]);
        return;
    L5:
        if (r0.g() == true) goto L16;
        m.l("MainActivity", "onBackPressed to handle", new Object[0]);
        if (Build.VERSION.SDK_INT < 31) goto L10;
    L8:
        super.onBackPressed();
        goto L16
    L10:
        if (d1.g("key_proce_hot_switch", true) == false) goto L8;
        this.j.p(true);
        m.l("MainActivity", "onBackPressed moveTaskToBack", new Object[0]);     // Catch: Exception -> L14
        moveTaskToBack(true);     // Catch: Exception -> L14
        g.i = true;     // Catch: Exception -> L14
    L14:
        e = move-exception;
        m.e("MainActivity", e);
        goto L8
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration r2) {
        super.onConfigurationChanged(r2);
        w0.a();
        a1.f().v(this, r2.orientation);
        z.i().l(y.a(com.yy.framework.core.e.d));
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle r8) {
        m.l("MainActivity", "onCreate start", new Object[0]);
        com.yy.hiyo.bugfix.a.a(this);
        if (com.yy.base.utils.g.e() == true) goto L5;
    L9:
        int r1 = com.live.party.R.style.AppTheme;
    L10:
        setTheme(r1);
        this.m = false;
        if (com.yy.base.startup.a.g().a(this) == false) goto L14;
        super.onCreate(r8);
        finish();
        j();
        return;
    L14:
        l.C = true;
        g.g = SystemClock.uptimeMillis();
        if (getIntent() != null) goto L17;
        String r3 = null;
    L18:
        l.s0 = r3;
        i.N(getApplication(), true);
        if (k(r8) == true) goto L22;
        return;
    L22:
        if (Build.VERSION.SDK_INT < 31) goto L24;
        androidx.core.splashscreen.a.c(this);
    L24:
        com.yy.base.timing.b.a("startup", "MainActivity onCreate");
        super.onCreate(r8);
        if (l.S == true) goto L27;
        g.t = true;
        l.S = true;
    L27:
        com.yy.hiyo.auto.a.c(getIntent());
        com.yy.hiyo.login.account.m.q().P();
        com.yy.appbase.thirdreport.h.a.m(this);
        this.j = new com.yy.hiyo.home.base.startup.e(this);     // Catch: Throwable -> L30 ExceptionInInitializerError -> L32
    L34:
        j.g(this);
        this.j.h(getIntent());
        j.h(getIntent());
        i();
        l.V();
        com.yy.appbase.useractionstat.b.t();
        if (y0.i() == false) goto L37;
    L42:
        m.d("MainActivity", "onCreate() end", new Object[0]);
        return;
    L37:
        if (com.yy.base.env.a.e() == true) goto L40;
        NewChannelListRequest.a.i("MainActivity.onCreate");
    L40:
        if (com.yy.appbase.account.b.n() <= 0) goto L42;
        com.yy.hiyo.channel.module.recommend.v6.f.a.a();
    L30:
        e = move-exception;
        q(e.getMessage());
        goto L34
    L17:
        r3 = getIntent().getAction();
        goto L18
    L5:
        if (d1.q() == false) goto L9;
        if (d1.g("key_is_env_setting_theme", false) == false) goto L9;
        r1 = com.live.party.R.style.AppEnvTheme;
        goto L10
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        com.yy.hiyo.home.base.startup.e r0 = this.j;
        if (r0 == null) goto L5;
        r0.i();
        m.l("MainActivity", "onDestroy()", new Object[0]);
    L5:
        com.yy.base.activity.b.a();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onNewIntent(Intent r5) {
        super.onNewIntent(r5);
        StringBuilder r0 = new StringBuilder();
        r0.append("onNewIntent intent: ");
        if (r5 != null) goto L5;
        String r1 = "null";
    L6:
        r0.append(r1);
        m.l("MainActivity", r0.toString(), new Object[0]);
        if (this.j == null) goto L9;
        m.l("MainActivity", "onNewIntent", new Object[0]);
        this.j.j(r5);
    L9:
        com.hgrouter.yyuri.d.a(r5);
        return;
    L5:
        r1 = r5.toString();
        goto L6
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onPause() {
        super.onPause();
        com.yy.hiyo.home.base.startup.e r0 = this.j;
        if (r0 == null) goto L5;
        r0.k();
        m.l("MainActivity", "onPause()", new Object[0]);
    L5:
        u.q(new f(this));
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onRequestPermissionsResult(int r1, @NonNull String[] r2, @NonNull int[] r3) {
        super.onRequestPermissionsResult(r1, r2, r3);
        com.yy.appbase.permission.b.f(r1, r2, r3);
    }

    @Override // android.app.Activity
    public void onRestart() {
        super.onRestart();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();     // Catch: RuntimeException -> L10
        g.i = false;     // Catch: RuntimeException -> L10
        if (this.l == false) goto L18;
        com.yy.hiyo.auto.a.b(this);     // Catch: RuntimeException -> L10
        com.yy.hiyo.home.base.startup.e r2 = this.j;     // Catch: RuntimeException -> L10
        if (r2 == null) goto L8;
        r2.l();     // Catch: RuntimeException -> L10
    L8:
        m.d("MainActivity", "onResume()", new Object[0]);     // Catch: RuntimeException -> L10
    L18:
        this.m = false;
        return;
    L10:
        e = move-exception;
        if (n() == false) goto L21;
        String r3 = e.getMessage();
        if (r3 != null) goto L16;
    L20:
        throw e;
    L16:
        if (r3.contains(o()) == false) goto L20;
        m.c("MainActivity", "onResume restart", e, new Object[0]);
        d1.x("key_last_catch_main_activity_resume_time", System.currentTimeMillis());
        com.yy.hiyo.restart.a.b(this);
        goto L18
    L21:
        throw e;
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        super.onStart();
        com.yy.hiyo.home.base.startup.e r0 = this.j;
        if (r0 == null) goto L6;
        r0.m();
        m.l("MainActivity", "onStart()", new Object[0]);
        return;
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onStop() {
        super.onStop();
        this.m = true;
        com.yy.hiyo.home.base.startup.e r0 = this.j;
        if (r0 == null) goto L6;
        r0.n();
        m.l("MainActivity", "onStop()", new Object[0]);
        return;
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onWindowFocusChanged(boolean r4) {
        super.onWindowFocusChanged(r4);
        if (this.j == null) goto L6;
        m.l("MainActivity", "onWindowFocusChanged hasFocus: %b", new Object[]{Boolean.valueOf(r4)});
        this.j.o(r4);
        return;
    }

    @Override // android.app.Activity, android.content.ContextWrapper, android.content.Context
    public void startActivity(Intent r2) {
        if (l.T == true) goto L5;
    L12:
        super.startActivity(r2);     // Catch: Throwable -> L9
        return;
    L9:
        th = move-exception;
        m.e("MainActivity", th);
        return;
    L5:
        if (g.f == false) goto L12;
    }

    @Override // android.app.Activity, android.content.ContextWrapper, android.content.Context
    public void startActivity(Intent r2, Bundle r3) {
        if (l.T == true) goto L5;
    L7:
        super.startActivity(r2, r3);
        return;
    L5:
        if (g.f == false) goto L7;
    }
}
