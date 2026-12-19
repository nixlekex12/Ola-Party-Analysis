package com.huawei.hms.api;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.Message;
import android.view.KeyEvent;
import com.huawei.hms.activity.BridgeActivity;
import com.huawei.hms.activity.IBridgeActivityDelegate;
import com.huawei.hms.common.internal.BindResolveClients;
import com.huawei.hms.support.log.HMSLog;
import com.huawei.hms.ui.AbstractDialog;
import com.huawei.hms.ui.AbstractPromptDialog;
import com.huawei.hms.utils.HMSPackageManager;
import com.huawei.hms.utils.ResourceLoaderUtil;
import com.huawei.hms.utils.UIUtil;
import com.huawei.hms.utils.Util;

/* JADX INFO: loaded from: classes4.dex */
public class BindingFailedResolution implements IBridgeActivityDelegate, ServiceConnection {
    private static final Object LOCK_CONNECT_TIMEOUT_HANDLER = null;
    private static final int MSG_CONN_TIMEOUT = 2;
    private static final int MSG_SELF_DESTROY_TIMEOUT = 3;
    private static final int REQUEST_CODE = 2003;
    private static final String TAG = "BindingFailedResolution";
    private FailedBinderCallBack.BinderCallBack callBack;
    private Activity curActivity;
    private boolean isStarting;
    private Handler mConnectTimeoutHandler;
    private d promptdlg;
    private Handler selfDestroyHandler;

    class a implements Handler.Callback {
        final /* synthetic */ BindingFailedResolution a;

        a(BindingFailedResolution r1) {
            this.a = r1;
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message r2) {
            if (r2 != null) goto L4;
            return false;
        L4:
            if (r2.what != 3) goto L10;
            BindingFailedResolution.access$000(this.a, 8);
            return true;
        L10:
            return false;
        }
    }

    class b implements Handler.Callback {
        final /* synthetic */ BindingFailedResolution a;

        b(BindingFailedResolution r1) {
            this.a = r1;
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message r3) {
            if (r3 != null) goto L5;
        L9:
            return false;
        L5:
            if (r3.what != 2) goto L9;
            HMSLog.e(BindingFailedResolution.TAG, "In connect, bind core try timeout");
            BindingFailedResolution.access$100(this.a, false);
            return true;
        }
    }

    class c implements AbstractDialog.Callback {
        final /* synthetic */ BindingFailedResolution a;

        c(BindingFailedResolution r1) {
            this.a = r1;
        }

        @Override // com.huawei.hms.ui.AbstractDialog.Callback
        public void onCancel(AbstractDialog r2) {
            BindingFailedResolution.access$302(this.a, null);
            BindResolveClients.getInstance().unRegisterAll();
            BindingFailedResolution.access$000(this.a, 8);
        }

        @Override // com.huawei.hms.ui.AbstractDialog.Callback
        public void onDoWork(AbstractDialog r2) {
            BindingFailedResolution.access$302(this.a, null);
            BindResolveClients.getInstance().unRegisterAll();
            BindingFailedResolution.access$000(this.a, 8);
        }
    }

    private static class d extends AbstractPromptDialog {
        private d() {
        }

        /* synthetic */ d(a r1) {
            this();
        }

        @Override // com.huawei.hms.ui.AbstractDialog
        public String onGetMessageString(Context r4) {
            return ResourceLoaderUtil.getString("hms_bindfaildlg_message", new Object[]{Util.getAppName(r4, null), Util.getAppName(r4, HMSPackageManager.getInstance(r4).getHMSPackageNameForMultiService())});
        }

        @Override // com.huawei.hms.ui.AbstractDialog
        public String onGetPositiveButtonString(Context r1) {
            return ResourceLoaderUtil.getString("hms_confirm");
        }
    }

    static {
        LOCK_CONNECT_TIMEOUT_HANDLER = new Object();
    }

    public BindingFailedResolution() {
        this.isStarting = true;
        this.mConnectTimeoutHandler = null;
        this.selfDestroyHandler = null;
    }

    static /* synthetic */ void access$000(BindingFailedResolution r0, int r1) {
        r0.finishBridgeActivity(r1);
    }

    static /* synthetic */ void access$100(BindingFailedResolution r0, boolean r1) {
        r0.fireStartResult(r1);
    }

    static /* synthetic */ d access$302(BindingFailedResolution r0, d r1) {
        r0.promptdlg = r1;
        return r1;
    }

    private void bindCoreService(boolean r7) {
        Activity r0 = getActivity();
        if (r0 != null) goto L6;
    L4:
        HMSLog.e(TAG, "In connect, bind core try fail");
        fireStartResult(false);
        noticeBindResult(r7, 8);
        return;
    L6:
        Intent r3 = new Intent(HMSPackageManager.getInstance(r0.getApplicationContext()).getServiceAction());
        r3.setPackage(HMSPackageManager.getInstance(r0.getApplicationContext()).getHMSPackageNameForMultiService());
        Object r4 = LOCK_CONNECT_TIMEOUT_HANDLER;
        monitor-enter(r4);
    L16:
        th = move-exception;
        throw th;
    L10:
        if (r0.bindService(r3, this, 1) == false) goto L14;
        postConnDelayHandle();     // Catch: Throwable -> L16
        monitor-exit(r4);     // Catch: Throwable -> L16
        return;
    L14:
        monitor-exit(r4);     // Catch: Throwable -> L16
        goto L4
    }

    private void cancelConnDelayHandle() {
        Object r0 = LOCK_CONNECT_TIMEOUT_HANDLER;
        monitor-enter(r0);
        Handler r1 = this.mConnectTimeoutHandler;     // Catch: Throwable -> L9
        if (r1 == null) goto L7;
        r1.removeMessages(2);     // Catch: Throwable -> L9
        this.mConnectTimeoutHandler = null;     // Catch: Throwable -> L9
    L7:
        monitor-exit(r0);     // Catch: Throwable -> L9
        return;
    L9:
        th = move-exception;
        throw th;
    }

    private void finishBridgeActivity(int r4) {
        Activity r0 = getActivity();
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.isFinishing() == true) goto L10;
        HMSLog.i(TAG, "finishBridgeActivity：" + r4);
        Intent r1 = new Intent();
        r1.putExtra(BridgeActivity.EXTRA_RESULT, r4);
        r0.setResult(-1, r1);
        Util.unBindServiceCatchException(r0, this);
        r0.finish();
        return;
    }

    private void fireStartResult(boolean r2) {
        if (this.isStarting == false) goto L6;
        this.isStarting = false;
        onStartResult(r2);
        return;
    }

    private void noticeBindResult(boolean r1, int r2) {
        if (r1 == false) goto L7;
        FailedBinderCallBack.BinderCallBack r3 = this.callBack;
        if (r3 == null) goto L8;
        r3.binderCallBack(r2);
        return;
    L8:
        return;
    }

    private void postConnDelayHandle() {
        Handler r0 = this.mConnectTimeoutHandler;
        if (r0 == null) goto L5;
        r0.removeMessages(2);
    L6:
        this.mConnectTimeoutHandler.sendEmptyMessageDelayed(2, 5000);
        return;
    L5:
        this.mConnectTimeoutHandler = new Handler(Looper.getMainLooper(), new b(this));
        goto L6
    }

    private void selfDestroyHandle() {
        Handler r0 = this.selfDestroyHandler;
        if (r0 == null) goto L5;
        r0.removeMessages(3);
    L6:
        this.selfDestroyHandler.sendEmptyMessageDelayed(3, 4000);
        return;
    L5:
        this.selfDestroyHandler = new Handler(Looper.getMainLooper(), new a(this));
        goto L6
    }

    private void showPromptdlg() {
        Activity r0 = getActivity();
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.isFinishing() == true) goto L14;
        d r1 = this.promptdlg;
        if (r1 != null) goto L10;
        this.promptdlg = new d(null);
    L11:
        HMSLog.i(TAG, "showPromptdlg to resolve conn error");
        this.promptdlg.show(r0, new c(this));
        return;
    L10:
        r1.dismiss();
        goto L11
    }

    private void tryStartHmsActivity(Activity r4) {
        Intent r0 = new Intent();
        r0.putExtra(BridgeActivity.EXTRA_IS_FULLSCREEN, UIUtil.isActivityFullscreen(r4));
        r0.setClassName(HMSPackageManager.getInstance(r4.getApplicationContext()).getHMSPackageNameForMultiService(), HuaweiApiAvailability.ACTIVITY_NAME);
        HMSLog.i(TAG, "onBridgeActivityCreate：try to start HMS");
        r4.startActivityForResult(r0, getRequestCode());     // Catch: Throwable -> L5
        return;
    L5:
        th = move-exception;
        HMSLog.e(TAG, "ActivityNotFoundException：" + th.getMessage());
        Handler r5 = this.selfDestroyHandler;
        if (r5 == null) goto L9;
        r5.removeMessages(3);
        this.selfDestroyHandler = null;
    L9:
        bindCoreService(false);
    }

    protected Activity getActivity() {
        return this.curActivity;
    }

    @Override // com.huawei.hms.activity.IBridgeActivityDelegate
    public int getRequestCode() {
        return 2003;
    }

    @Override // com.huawei.hms.activity.IBridgeActivityDelegate
    public void onBridgeActivityCreate(Activity r5) {
        Intent r0 = r5.getIntent();
        if (r0 != null) goto L5;
    L7:
        this.curActivity = r5;
        com.huawei.hms.api.a.b.a(r5);
        selfDestroyHandle();
        tryStartHmsActivity(r5);
        return;
    L5:
        if (r0.hasExtra(FailedBinderCallBack.CALLER_ID) == false) goto L7;
        long r1 = r0.getLongExtra(FailedBinderCallBack.CALLER_ID, 0);
        this.callBack = FailedBinderCallBack.getInstance().getCallBack(Long.valueOf(r1));
        goto L7
    }

    @Override // com.huawei.hms.activity.IBridgeActivityDelegate
    public void onBridgeActivityDestroy() {
        cancelConnDelayHandle();
        com.huawei.hms.api.a.b.b(this.curActivity);
        this.curActivity = null;
    }

    @Override // com.huawei.hms.activity.IBridgeActivityDelegate
    public boolean onBridgeActivityResult(int r1, int r2, Intent r3) {
        if (r1 == getRequestCode()) goto L6;
        return false;
    L6:
        HMSLog.i(TAG, "onBridgeActivityResult");
        Handler r4 = this.selfDestroyHandler;
        if (r4 == null) goto L9;
        r4.removeMessages(3);
        this.selfDestroyHandler = null;
    L9:
        bindCoreService(true);
        return true;
    }

    @Override // com.huawei.hms.activity.IBridgeActivityDelegate
    public void onBridgeConfigurationChanged() {
        if (this.promptdlg != null) goto L5;
        return;
    L5:
        HMSLog.i(TAG, "re show prompt dialog");
        showPromptdlg();
    }

    @Override // com.huawei.hms.activity.IBridgeActivityDelegate
    public void onKeyUp(int r1, KeyEvent r2) {
        HMSLog.i(TAG, "On key up when resolve conn error");
    }

    @Override // android.content.ServiceConnection
    public void onServiceConnected(ComponentName r1, IBinder r2) {
        cancelConnDelayHandle();
        fireStartResult(true);
        if (getActivity() != null) goto L5;
        return;
    L5:
        HMSLog.i(TAG, "test connect success, try to reConnect and reply message");
        BindResolveClients.getInstance().notifyClientReconnect();
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName r1) {
    }

    protected void onStartResult(boolean r2) {
        if (getActivity() != null) goto L5;
        return;
    L5:
        if (r2 == false) goto L8;
        finishBridgeActivity(0);
        return;
    L8:
        showPromptdlg();
    }
}
