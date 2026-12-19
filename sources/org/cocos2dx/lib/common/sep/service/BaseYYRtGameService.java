package org.cocos2dx.lib.common.sep.service;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import com.yy.hiyo.aab.aop.a;
import com.yy.webgame.runtime.GameLauncher;
import org.cocos2dx.lib.Log;
import org.cocos2dx.lib.common.sep.FakeActivity;
import org.cocos2dx.lib.common.sep.GameProcessProxy;

/* JADX INFO: loaded from: classes12.dex */
public class BaseYYRtGameService extends Service {
    public FakeActivity activity;

    public BaseYYRtGameService() {
    }

    private void initConfigFromIntent(Intent r3) {
        if (r3 != null) goto L4;
        return;
    L4:
        if (r3.hasExtra("mPId") == false) goto L8;
        YYRtServiceHelper.mainPid = r3.getIntExtra("mPId", -1);
        return;
    }

    @Override // android.app.Service
    public IBinder onBind(Intent r3) {
        Log.i("YYRuntimeGameService", "onBind");
        initConfigFromIntent(r3);
        return new GameProcessProxy(this.activity);
    }

    @Override // android.app.Service
    public void onCreate() {
        Log.i("YYRuntimeGameService", "onCreate");
        super.onCreate();
        this.activity = new FakeActivity(this);
        a.d("yyruntime");
        YYRtServiceHelper.initContext(this);
        GameLauncher.initScriptVM(getAssets());
    }

    @Override // android.app.Service
    public void onDestroy() {
        super.onDestroy();
        Log.i("YYRuntimeGameService", "onDestroy");
    }

    @Override // android.app.Service
    public void onRebind(Intent r3) {
        Log.i("YYRuntimeGameService", "onRebind");
        super.onRebind(r3);
    }

    @Override // android.app.Service
    public int onStartCommand(Intent r1, int r2, int r3) {
        initConfigFromIntent(r1);
        return 2;
    }

    @Override // android.app.Service
    public boolean onUnbind(Intent r3) {
        boolean r4 = YYRtServiceHelper.isMainProcessAlive(this, YYRtServiceHelper.mainPid);
        Log.i("YYRuntimeGameService", "onUnbind service:" + r4);
        if (r4 == true) goto L7;
        YYRtServiceHelper.killProcess();
        return true;
    L7:
        return true;
    }
}
