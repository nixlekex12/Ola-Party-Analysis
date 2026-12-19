package com.applovin.adview;

import android.R;
import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.Process;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.window.OnBackInvokedCallback;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.webkit.internal.l;
import com.applovin.impl.adview.activity.FullscreenAdService;
import com.applovin.impl.n9;
import com.applovin.impl.ob;
import com.applovin.impl.oj;
import com.applovin.impl.qj;
import com.applovin.impl.r;
import com.applovin.impl.r6;
import com.applovin.impl.s;
import com.applovin.impl.s9;
import com.applovin.impl.sdk.k;
import com.applovin.impl.sdk.t;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.impl.x3;
import com.applovin.impl.zp;
import com.applovin.sdk.AppLovinSdk;
import com.applovin.sdk.AppLovinSdkSettings;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import okio.Segment;
import org.json.JSONObject;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes.dex */
public class AppLovinFullscreenActivity extends Activity implements r6 {

    @SuppressLint({"StaticFieldLeak"})
    public static ob parentInterstitialWrapper;
    private k a;
    private n9 b;
    private final AtomicBoolean c;
    private com.applovin.impl.adview.activity.a d;
    private b f;
    private boolean g;

    class a implements n9.d {
        final /* synthetic */ AppLovinFullscreenActivity a;

        a(AppLovinFullscreenActivity r1) {
            this.a = r1;
        }

        @Override // com.applovin.impl.n9.d
        public void a(n9 r2) {
            AppLovinFullscreenActivity.a(this.a, r2);
            r2.A();
        }

        @Override // com.applovin.impl.n9.d
        public void a(String r4, Throwable r5) {
            ob.a(AppLovinFullscreenActivity.parentInterstitialWrapper.f(), AppLovinFullscreenActivity.parentInterstitialWrapper.c(), r4, r5, this.a);
        }
    }

    private static class b implements OnBackInvokedCallback {
        private final Runnable a;

        protected b(Runnable r1) {
            this.a = r1;
        }

        @Override // android.window.OnBackInvokedCallback
        public void onBackInvoked() {
            this.a.run();
        }
    }

    static {
    }

    public AppLovinFullscreenActivity() {
        this.c = new AtomicBoolean(true);
    }

    static /* synthetic */ n9 a(AppLovinFullscreenActivity r0, n9 r1) {
        r0.b = r1;
        return r1;
    }

    private void a() {
        if (((Boolean) this.a.a(oj.s2)).booleanValue() == true) goto L5;
        return;
    L5:
        ob r0 = parentInterstitialWrapper;
        if (r0 != null) goto L8;
        return;
    L8:
        if (r0.f() == null) goto L16;
        List r1 = parentInterstitialWrapper.f().g();
        if (CollectionUtils.isEmpty(r1) == false) goto L13;
        return;
    L13:
        s r2 = (s) r1.get(0);
        JSONObject r3 = new JSONObject();
        JsonUtils.putStringIfValid(r3, "app_killed_postback_url", r2.c());
        JsonUtils.putStringIfValid(r3, "app_killed_postback_backup_url", r2.a());
        String r4 = r3.toString();
        this.a.i0().b(qj.N, r4);
        this.a.i0().b(qj.M, Long.valueOf(System.currentTimeMillis()));
        return;
    }

    public static /* synthetic */ void a(AppLovinFullscreenActivity r0) {
        r0.b();
    }

    private void b() {
        n9 r0 = this.b;
        if (r0 == null) goto L6;
        r0.u();
    L6:
        if (zp.e(getApplicationContext()) == false) goto L9;
        super.onBackPressed();
        return;
    }

    @Override // com.applovin.impl.r6
    public void dismiss() {
        if (x3.l() == true) goto L5;
    L7:
        n9 r0 = this.b;
        if (r0 == null) goto L10;
        r0.f();
        return;
    L10:
        finish();
        return;
    L5:
        if (this.f == null) goto L7;
        getOnBackInvokedDispatcher().unregisterOnBackInvokedCallback(this.f);
        this.f = null;
        goto L7
    }

    @Override // android.app.Activity
    public void onBackPressed() {
        b();
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(@NonNull Configuration r2) {
        super.onConfigurationChanged(r2);
        n9 r0 = this.b;
        if (r0 == null) goto L6;
        r0.a(r2);
        return;
    }

    @Override // android.app.Activity
    protected void onCreate(@Nullable Bundle r10) {
        super.onCreate(r10);
        if (r10 == null) goto L42;
        if (parentInterstitialWrapper != null) goto L42;
        t.j("AppLovinFullscreenActivity", "Dismissing ad. Activity was destroyed while in background.");
        dismiss();
        return;
    L42:
        requestWindowFeature(1);     // Catch: Throwable -> L11
    L13:
        getWindow().setFlags(Segment.SHARE_MINIMUM, Segment.SHARE_MINIMUM);
        getWindow().addFlags(16777216);
        getWindow().addFlags(TJ.FLAG_FORCESSE3);
        View r0 = findViewById(R.id.content);
        r0.setBackgroundColor(-16777216);
        String r1 = getIntent().getStringExtra("com.applovin.interstitial.sdk_key");
        if (TextUtils.isEmpty(r1) == false) goto L22;
        ob r11 = parentInterstitialWrapper;
        if (r11 != null) goto L18;
    L20:
        finish();
        return;
    L18:
        if (r11.f() == null) goto L20;
        ob.a(parentInterstitialWrapper.f(), parentInterstitialWrapper.c(), "Empty SDK key", null, this);
        goto L20
    L22:
        k r2 = AppLovinSdk.getInstance(r1, new AppLovinSdkSettings(this), this).a();
        this.a = r2;
        this.g = ((Boolean) r2.a(oj.I2)).booleanValue();
        r0.setFitsSystemWindows(true);
        r.a(this.g, this);
        if (x3.l() == true) goto L25;
    L27:
        a();
        ob r3 = parentInterstitialWrapper;
        if (r3 == null) goto L30;
        n9.a(r3.f(), parentInterstitialWrapper.b(), parentInterstitialWrapper.c(), parentInterstitialWrapper.d(), parentInterstitialWrapper.g(), this.a, this, new a(this));
        return;
    L30:
        Intent r4 = new Intent(this, FullscreenAdService.class);
        com.applovin.impl.adview.activity.a r5 = new com.applovin.impl.adview.activity.a(this, this.a);
        this.d = r5;
        bindService(r4, r5, 1);
        if (x3.j() == false) goto L45;
        String r12 = this.a.g0().getExtraParameters().get("disable_set_data_dir_suffix");
        if (StringUtils.isValidString(r12) == true) goto L35;
    L40:
        l.a(String.valueOf(Process.myPid()));     // Catch: Throwable -> L39
        return;
    L46:
        return;
    L35:
        if (Boolean.parseBoolean(r12) == false) goto L40;
        return;
    L45:
        return;
    L25:
        if (((Boolean) this.a.a(oj.X5)).booleanValue() == false) goto L27;
        this.f = new b(new com.applovin.adview.a(this));
        getOnBackInvokedDispatcher().registerOnBackInvokedCallback(0, this.f);
    L11:
        th = move-exception;
        t.c("AppLovinFullscreenActivity", "Failed to request window feature", th);
        goto L13
    }

    @Override // android.app.Activity
    protected void onDestroy() {
        k r0 = this.a;
        if (r0 != null) goto L5;
    L7:
        com.applovin.impl.adview.activity.a r1 = this.d;
        if (r1 != null) goto L23;
    L12:
        n9 r2 = this.b;
        if (r2 != null) goto L15;
    L21:
        parentInterstitialWrapper = null;
        super.onDestroy();
        return;
    L15:
        if (r2.B() == false) goto L18;
        parentInterstitialWrapper.i();
    L18:
        if (this.b.k() == true) goto L20;
        this.b.f();
    L20:
        this.b.v();
        goto L21
    L23:
        unbindService(r1);     // Catch: Throwable -> L11
        goto L12
    L5:
        if (((Boolean) r0.a(oj.s2)).booleanValue() == false) goto L7;
        this.a.i0().b(qj.M);
        this.a.i0().b(qj.N);
        goto L7
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int r2, KeyEvent r3) {
        n9 r0 = this.b;
        if (r0 == null) goto L6;
        r0.a(r2, r3);
    L6:
        return super.onKeyDown(r2, r3);
    }

    @Override // android.app.Activity
    protected void onPause() {
        super.onPause();
        n9 r0 = this.b;
        if (r0 == null) goto L6;
        r0.w();
        return;
    }

    @Override // android.app.Activity
    protected void onResume() {
        super.onResume();     // Catch: IllegalArgumentException -> L9
        if (this.c.get() == true) goto L17;
        n9 r0 = this.b;
        if (r0 == null) goto L18;
        r0.x();
        return;
    L18:
        return;
    L17:
        return;
    L9:
        e = move-exception;
        this.a.L();
        if (t.a() == false) goto L13;
        this.a.L().a("AppLovinFullscreenActivity", "Error was encountered in onResume().", e);
    L13:
        this.a.B().a("AppLovinFullscreenActivity", "onResume", e);
        dismiss();
    }

    @Override // android.app.Activity
    protected void onStop() {
        super.onStop();
        n9 r0 = this.b;
        if (r0 == null) goto L6;
        r0.y();
        return;
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onWindowFocusChanged(boolean r3) {
        if (this.b != null) goto L5;
    L11:
        super.onWindowFocusChanged(r3);
        return;
    L5:
        if (this.c.getAndSet(false) == true) goto L7;
    L8:
        this.b.c(r3);
    L9:
        if (r3 == false) goto L11;
        r.a(this.g, this);
        goto L11
    L7:
        if ((this.b instanceof s9) == false) goto L9;
        goto L8
    }

    public void setPresenter(n9 r1) {
        this.b = r1;
    }
}
