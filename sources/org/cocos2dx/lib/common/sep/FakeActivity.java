package org.cocos2dx.lib.common.sep;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.pm.ApplicationInfo;
import android.util.Log;
import android.view.Window;
import java.lang.reflect.Field;

/* JADX INFO: loaded from: classes12.dex */
public class FakeActivity extends Activity {
    private FakeWindow fakeWindow;
    private final ContextWrapper mContextWrapper;

    public FakeActivity(ContextWrapper r2) {
        this.mContextWrapper = r2;
        super.attachBaseContext(r2);
        this.fakeWindow = new FakeWindow(r2);
        replaceApplication();
    }

    private void replaceApplication() {
        Field r0 = RefUtils.getFiled(Activity.class, "mApplication");     // Catch: Throwable -> L4
        r0.setAccessible(true);     // Catch: Throwable -> L4
        r0.set(this, this.mContextWrapper.getApplicationContext());     // Catch: Throwable -> L4
        return;
    L4:
        th = move-exception;
        Log.e("GameAct", "ref error", th);
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Context getApplicationContext() {
        return this.mContextWrapper.getApplicationContext();
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public ApplicationInfo getApplicationInfo() {
        return this.mContextWrapper.getApplicationInfo();
    }

    @Override // android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public Object getSystemService(String r2) {
        return this.mContextWrapper.getSystemService(r2);
    }

    @Override // android.app.Activity
    public Window getWindow() {
        return this.fakeWindow;
    }
}
