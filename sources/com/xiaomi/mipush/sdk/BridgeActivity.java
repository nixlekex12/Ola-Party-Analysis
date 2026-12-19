package com.xiaomi.mipush.sdk;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.Window;
import android.view.WindowManager;

/* JADX INFO: loaded from: classes4.dex */
public class BridgeActivity extends Activity {
    public BridgeActivity() {
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle r3) {
        super.onCreate(r3);
        Window r4 = getWindow();
        WindowManager.LayoutParams r0 = r4.getAttributes();
        r0.height = 1;
        r0.width = 1;
        r0.gravity = 51;
        r4.setAttributes(r0);
    }

    @Override // android.app.Activity
    protected void onResume() {
        super.onResume();
        Intent r0 = getIntent();     // Catch: Throwable -> L9 Exception -> L11
        if (r0 == null) goto L8;
        Intent r1 = (Intent) r0.getParcelableExtra("mipush_serviceIntent");     // Catch: Throwable -> L9 Exception -> L11
        if (r1 == null) goto L8;
        PushMessageHandler.a(getApplicationContext(), r1);     // Catch: Throwable -> L9 Exception -> L11
    L8:
        finish();
        return;
    L11:
        e = move-exception;
        com.xiaomi.channel.commonutils.logger.b.a(e);     // Catch: Throwable -> L9
    L9:
        th = move-exception;
        finish();
        throw th;
    }
}
