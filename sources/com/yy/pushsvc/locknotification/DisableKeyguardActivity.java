package com.yy.pushsvc.locknotification;

import android.app.KeyguardManager;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.view.Window;
import android.view.WindowManager;
import androidx.fragment.app.FragmentActivity;
import com.live.party.R;
import com.yy.pushsvc.util.RomUtils;

/* JADX INFO: loaded from: classes10.dex */
public class DisableKeyguardActivity extends FragmentActivity {
    public DisableKeyguardActivity() {
    }

    public static void launch(Context r2) {
        Intent r0 = new Intent(r2, DisableKeyguardActivity.class);
        r0.addFlags(276824064);
        r2.startActivity(r0);
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle r4) {
        super.onCreate(r4);
        Window r5 = getWindow();
        r5.addFlags(6291584);
        r5.setFlags(32, 32);
        r5.setFlags(262144, 262144);
        KeyguardManager r0 = (KeyguardManager) getSystemService("keyguard");
        if (r0 == null) goto L8;
        if (Build.VERSION.SDK_INT < 26) goto L8;
        a.a(r0, this, null);
    L8:
        if (RomUtils.isXiaomi() == false) goto L13;
        if (Build.VERSION.SDK_INT >= 26) goto L13;
        r5.addFlags(4194304);
    L13:
        if (Build.VERSION.SDK_INT < 27) goto L15;
        setTurnScreenOn(true);
    L15:
        setContentView(R.layout.activity_disable_keyguard);
        WindowManager.LayoutParams r1 = r5.getAttributes();
        r1.alpha = 1.0f;
        r5.setAttributes(r1);
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        if (Build.VERSION.SDK_INT >= 26) goto L5;
    L7:
        long r0 = 500;
    L8:
        findViewById(R.id.fl).postDelayed(new AnonymousClass1(this), r0);
        return;
    L5:
        if (RomUtils.isOppo() == true) goto L7;
        r0 = 0;
        goto L8
    }
}
