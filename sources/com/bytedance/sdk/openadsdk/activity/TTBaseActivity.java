package com.bytedance.sdk.openadsdk.activity;

import android.app.Activity;
import android.os.Build;
import com.bytedance.sdk.component.utils.Ju;
import java.lang.reflect.Field;

/* JADX INFO: loaded from: classes2.dex */
public class TTBaseActivity extends Activity {
    protected boolean yiw;

    public TTBaseActivity() {
    }

    @Override // android.app.Activity
    public void finish() {
        super.finish();     // Catch: Exception -> L4
        return;
    }

    @Override // android.app.Activity
    protected void onResume() {
        int r0 = Build.VERSION.SDK_INT;
        if (r0 <= 28) goto L5;
    L15:
        super.onResume();
        return;
    L5:
        if (r0 < 24) goto L15;
        super.onResume();     // Catch: IllegalArgumentException -> L8
        return;
    L8:
        e = move-exception;
        Ju.pvs("TTBaseActivity", "super.onResume() run fail", e);
        Field r1 = Activity.class.getDeclaredField("mCalled");     // Catch: Exception -> L12
        r1.setAccessible(true);     // Catch: Exception -> L12
        r1.set(this, Boolean.TRUE);     // Catch: Exception -> L12
        return;
    L12:
        e = move-exception;
        Ju.pvs("TTBaseActivity", "onResume set mCalled fail", e);
    }

    public void pvs(boolean r1) {
        this.yiw = r1;
    }
}
