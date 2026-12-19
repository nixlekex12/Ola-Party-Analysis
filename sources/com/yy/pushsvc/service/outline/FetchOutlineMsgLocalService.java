package com.yy.pushsvc.service.outline;

import android.app.Service;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import com.yy.pushsvc.aidl.IPushSvcInterface;
import com.yy.pushsvc.aidl.IPushUnreadCallback;
import com.yy.pushsvc.report.PushReporter;
import com.yy.pushsvc.simplify.AppPushInfo;
import com.yy.pushsvc.util.ActivityLifecycleHelper;
import com.yy.pushsvc.util.PushLog;
import com.yy.pushsvc.util.PushThreadPool;

/* JADX INFO: loaded from: classes10.dex */
public class FetchOutlineMsgLocalService extends Service {
    ServiceConnection conn;
    private boolean mStart;
    IPushSvcInterface pushSvcInterface;
    IPushUnreadCallback.Stub unreadCallback;

    public FetchOutlineMsgLocalService() {
        this.conn = new AnonymousClass1(this);
        this.unreadCallback = new AnonymousClass2(this);
    }

    public static /* synthetic */ void a(FetchOutlineMsgLocalService r0, Intent r1) {
        r0.lambda$startOutlineMsgService$0(r1);
    }

    private /* synthetic */ void lambda$startOutlineMsgService$0(Intent r3) {
        bindService(r3, this.conn, 1);
    }

    private void startOutlineMsgService() {
        if (this.mStart == true) goto L10;
        this.mStart = true;
        PushLog.inst().log("FetchOutlineMsgLocalService start remote service");
        boolean r1 = AppPushInfo.isEnableFetchOutlineMsg();
        int r2 = AppPushInfo.getSDKVersion();
        if (r1 == true) goto L7;
        return;
    L7:
        if (r2 <= 22) goto L12;
        final Intent r3 = new Intent(this, FetchOutlineMsgService.class);
        r3.putExtra("isEnable", true);
        r3.putExtra("isTestEnv", AppPushInfo.isTestEnv());
        r3.putExtra("isHttp", AppPushInfo.isUseHttpFetchOutlineMsg());
        r3.putExtra("host", AppPushInfo.getPushDomain());
        PushThreadPool.getPool().execute(new a(this, r3));
        return;
    L12:
        return;
    }

    @Override // android.app.Service
    public IBinder onBind(Intent r2) {
        PushLog.inst().log("FetchOutlineMsgLocalService onBind");
        startOutlineMsgService();
        return null;
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        PushReporter.getInstance().statOutlineServiceSuccess(getApplicationContext());
    }

    @Override // android.app.Service
    public void onDestroy() {
        if (ActivityLifecycleHelper.isDestroy() == true) goto L10;
        PushReporter.getInstance().statOutlineServiceDestroy(getApplicationContext());
    L10:
        unbindService(this.conn);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        PushLog.inst().log("FetchOutlineMsgLocalService//unbindService//Throwable= " + th);
    }

    @Override // android.app.Service
    public int onStartCommand(Intent r3, int r4, int r5) {
        PushLog.inst().log("FetchOutlineMsgLocalService onStartCommand");
        startOutlineMsgService();
        return super.onStartCommand(r3, r4, r5);
    }
}
