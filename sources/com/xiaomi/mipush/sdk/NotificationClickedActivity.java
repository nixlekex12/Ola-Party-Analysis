package com.xiaomi.mipush.sdk;

import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;
import android.os.Handler;
import android.view.Window;
import android.view.WindowManager;

/* JADX INFO: loaded from: classes4.dex */
public final class NotificationClickedActivity extends Activity {
    private BroadcastReceiver a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private Handler f31a;

    public NotificationClickedActivity() {
    }

    private void a(Intent r4) {
        if (r4 == null) goto L12;
        Intent r5 = (Intent) r4.getParcelableExtra("mipush_serviceIntent");     // Catch: Exception -> L7
        if (r5 == null) goto L13;
        r5.setComponent(new ComponentName(getPackageName(), "com.xiaomi.mipush.sdk.PushMessageHandler"));     // Catch: Exception -> L7
        r5.putExtra("is_clicked_activity_call", true);     // Catch: Exception -> L7
        com.xiaomi.channel.commonutils.logger.b.b("clicked activity start service.");     // Catch: Exception -> L7
        startService(r5);     // Catch: Exception -> L7
        return;
    L13:
        return;
    L7:
        e = move-exception;
        com.xiaomi.channel.commonutils.logger.b.a(e);
        return;
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle r10) {
        super.onCreate(r10);
        Window r11 = getWindow();
        WindowManager.LayoutParams r0 = r11.getAttributes();
        r0.height = 1;
        r0.width = 1;
        r0.gravity = 8388659;
        r11.setAttributes(r0);
        Handler r12 = new Handler();
        this.f31a = r12;
        r12.postDelayed(new u(this), 3000);
        IntentFilter r5 = new IntentFilter();
        r5.addAction("action_clicked_activity_finish");
        v r4 = new v(this);
        this.a = r4;
        com.xiaomi.channel.commonutils.android.g.a(this, r4, r5, b.a(this), null, 4);     // Catch: Exception -> L5
        return;
    }

    @Override // android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        this.f31a.removeCallbacksAndMessages(null);
        unregisterReceiver(this.a);     // Catch: Exception -> L5
        return;
    }

    @Override // android.app.Activity
    protected void onNewIntent(Intent r1) {
        super.onNewIntent(r1);
        setIntent(r1);
    }

    @Override // android.app.Activity
    protected void onResume() {
        super.onResume();
        a(getIntent());
    }
}
