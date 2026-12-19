package com.yy.hiyo;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.PowerManager;
import android.view.MotionEvent;
import android.view.View;
import android.view.WindowManager;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.fragment.app.FragmentActivity;
import com.hgrouter.HgRouter;
import com.live.party.R;
import com.yy.appbase.push.FloatPushItem;
import com.yy.appbase.push.NotificationManager;
import com.yy.appbase.push.NotificationTrack;
import com.yy.appbase.push.PushNotificationData;
import com.yy.base.imageloader.g;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYRelativeLayout;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.p1;
import com.yy.base.utils.w0;
import com.yy.base.utils.x1;
import okio.Segment;

/* JADX INFO: loaded from: classes5.dex */
public class FloatWindowActivity extends FragmentActivity {
    private com.yy.appbase.screen.c j;
    private FloatPushItem k;
    private boolean l;
    private boolean m;
    private YYRelativeLayout n;
    private String o;
    private PushNotificationData p;
    private final Runnable q;
    Runnable r;

    class a implements com.yy.appbase.screen.c {
        final /* synthetic */ FloatWindowActivity a;

        a(FloatWindowActivity r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.screen.c
        public void a(Context r2) {
            FloatWindowActivity.c(this.a, false);
        }

        @Override // com.yy.appbase.screen.c
        public void b(Context r3) {
            u.Y(this.a.r);
            this.a.finish();
            u.Y(FloatWindowActivity.g(this.a));
            u.X(FloatWindowActivity.g(this.a), 2000);
        }

        @Override // com.yy.appbase.screen.c
        public void c(Context r2) {
            FloatWindowActivity.c(this.a, true);
        }
    }

    class b implements Runnable {
        final /* synthetic */ FloatWindowActivity a;

        b(FloatWindowActivity r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
        L8:
            e = move-exception;
            m.c("FloatWindowActivity", "show float runnable fail", e, new Object[0]);
            return;
        L3:
            if (FloatWindowActivity.h(this.a) != null) goto L5;
            return;
        L5:
            if (FloatWindowActivity.b(this.a) == false) goto L14;
            NotificationManager r0 = NotificationManager.Instance;     // Catch: Exception -> L8
            FloatWindowActivity r1 = this.a;     // Catch: Exception -> L8
            r0.showFloatPushView(r1, new PushNotificationData(FloatWindowActivity.h(r1).getPushId(), "512", FloatWindowActivity.h(this.a).getPushSource(), FloatWindowActivity.j(this.a)).c0(FloatWindowActivity.h(this.a).getContent(), FloatWindowActivity.h(this.a).getTitle(), FloatWindowActivity.h(this.a).getImageUrl()).d0(true, FloatWindowActivity.i(this.a)).h0(FloatWindowActivity.h(this.a).getUid()));     // Catch: Exception -> L8
            return;
        }
    }

    class c implements Runnable {
        final /* synthetic */ FloatWindowActivity a;

        c(FloatWindowActivity r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        @RequiresApi
        public void run() {
            u.Y(this.a.r);
            this.a.finish();
        }
    }

    public FloatWindowActivity() {
        this.q = new b(this);
        this.r = new c(this);
    }

    public static /* synthetic */ void a(FloatWindowActivity r0, View r1) {
        r0.p(r1);
    }

    static /* synthetic */ boolean b(FloatWindowActivity r0) {
        return r0.l;
    }

    static /* synthetic */ boolean c(FloatWindowActivity r0, boolean r1) {
        r0.l = r1;
        return r1;
    }

    static /* synthetic */ Runnable g(FloatWindowActivity r0) {
        return r0.q;
    }

    static /* synthetic */ FloatPushItem h(FloatWindowActivity r0) {
        return r0.k;
    }

    static /* synthetic */ boolean i(FloatWindowActivity r0) {
        return r0.m;
    }

    static /* synthetic */ String j(FloatWindowActivity r0) {
        return r0.o;
    }

    private com.yy.appbase.screen.c k() {
        if (this.j != null) goto L6;
        this.j = new a(this);
    L6:
        return this.j;
    }

    private void l(Intent r7) {
        if (r7 != null) goto L4;
        return;
    L4:
        this.m = r7.getBooleanExtra("offline_msg", false);
        if (r7.hasExtra("push_float_data") == false) goto L8;
        this.k = (FloatPushItem) getIntent().getParcelableExtra("push_float_data");
    L8:
        if (r7.hasExtra("payload") == false) goto L30;
        String r8 = r7.getStringExtra("payload");
        this.o = r8;
        if (p1.G(r8) == false) goto L31;
        FloatPushItem r0 = this.k;
        String r2 = null;
        if (r0 == null) goto L16;
        r2 = r0.getContent();
        String r1 = this.k.getTitle();
        String r3 = this.k.getImageUrl();
        if (p1.G(r3) == false) goto L17;
        r3 = r3 + x1.v(w0.d(314.0f), w0.d(150.0f), true);
    L17:
        PushNotificationData r4 = new PushNotificationData(r8);
        if (p1.E(r2) == false) goto L21;
        r2 = r4.g();
    L21:
        if (p1.E(r1) == false) goto L24;
        r1 = r4.H();
    L24:
        if (p1.E(r3) == false) goto L28;
        r3 = r4.c();
        if (p1.G(r3) == false) goto L28;
        r3 = r3 + x1.v(w0.d(50.0f), w0.d(50.0f), true);
    L28:
        r4.c0(r2, r1, r3);
        this.p = r4;
        return;
    L16:
        r1 = null;
        r3 = null;
        goto L17
    L31:
        return;
    }

    private void m(Intent r4) {
        if (r4 != null) goto L5;
        finish();
        return;
    L5:
        l(r4);
        if (this.p != null) goto L9;
        finish();
        return;
    L9:
        RecycleImageView r5 = (RecycleImageView) findViewById(R.id.iv_push_avatar);
        TextView r0 = (TextView) findViewById(R.id.tv_float_push_tittle);
        TextView r1 = (TextView) findViewById(R.id.tv_float_push_content);
        g.Q(r5, this.p.c());
        r0.setText(this.p.H());
        r1.setText(this.p.g());
        this.n.setOnClickListener(new com.yy.hiyo.b(this));
        if (this.l == false) goto L13;
        u.Y(this.r);
        u.X(this.r, 5000);
        NotificationTrack.C(this, this.p);
        return;
    }

    private boolean n() {
        boolean r0 = ((PowerManager) getSystemService("power")).isScreenOn();
        m.l("NotificationViewManager", "isScreenOn:" + r0, new Object[0]);
        return r0;
    }

    private void o() {
        if (this.p == null) goto L5;
        Intent r0 = new Intent("android.intent.action.VIEW");
        r0.addCategory("android.intent.category.DEFAULT");
        r0.setComponent(new ComponentName("com.live.party", "com.yy.hiyo.MainActivity"));
        r0.putExtra("payload", this.p.x());
        r0.addFlags(270532608);
        startActivity(r0);
    L5:
        finish();
    }

    private /* synthetic */ void p(View r1) {
        if (this.p != null) goto L5;
        return;
    L5:
        u.Y(this.r);
        o();
    }

    private void q(Context r3) {
        m.l("NotificationViewManager", "registerScreenBroadcastReceiver", new Object[0]);
        ((com.yy.appbase.screen.a) HgRouter.g(com.yy.appbase.screen.a.class)).n3(k());
    }

    @Override // android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    protected void attachBaseContext(Context r1) {
        super.attachBaseContext(r1);
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(@Nullable Bundle r2) {
        super.onCreate(r2);
        requestWindowFeature(1);
        getWindow().setFlags(Segment.SHARE_MINIMUM, Segment.SHARE_MINIMUM);
        getWindow().setFlags(32, 32);
        getWindow().setFlags(262144, 262144);
        setContentView(R.layout.activity_float_window);
        this.n = (YYRelativeLayout) findViewById(R.id.fl_push_float);
        boolean r3 = n();
        this.l = r3;
        if (r3 == true) goto L5;
        YYRelativeLayout r4 = this.n;
        int r0 = 8;
    L6:
        r4.setVisibility(r0);
        m(getIntent());
        WindowManager.LayoutParams r5 = getWindow().getAttributes();
        r5.alpha = 1.0f;
        r5.width = -1;
        getWindow().setAttributes(r5);
        getWindow().setGravity(48);
        q(this);
        return;
    L5:
        r4 = this.n;
        r0 = 0;
        goto L6
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        u.Y(this.r);
        if (this.j == null) goto L6;
        ((com.yy.appbase.screen.a) HgRouter.g(com.yy.appbase.screen.a.class)).Gj(this.j);
        this.j = null;
        return;
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onNewIntent(Intent r1) {
        super.onNewIntent(r1);
        m(r1);
    }

    @Override // android.app.Activity
    @RequiresApi
    public boolean onTouchEvent(MotionEvent r3) {
        if (4 != r3.getAction()) goto L7;
        u.Y(this.r);
        finish();
        return true;
    L7:
        return super.onTouchEvent(r3);
    }
}
