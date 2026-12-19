package com.tradplus.ads.base.util.oaid;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.RemoteException;
import android.util.Log;

/* JADX INFO: loaded from: classes4.dex */
public class HWOaidAidlUtil {
    private OaidCallback mCallback;
    private Context mContext;
    private HWIdentifierService mService;
    private ServiceConnection mServiceConnection;

    /* JADX INFO: renamed from: com.tradplus.ads.base.util.oaid.HWOaidAidlUtil$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    private final class IdentifierServiceConnection implements ServiceConnection {
        final /* synthetic */ HWOaidAidlUtil this$0;

        private IdentifierServiceConnection(HWOaidAidlUtil r1) {
            this.this$0 = r1;
        }

        /* synthetic */ IdentifierServiceConnection(HWOaidAidlUtil r1, AnonymousClass1 r2) {
            this(r1);
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName r3, IBinder r4) {
            Log.i("OaidAidlUtil", "onServiceConnected");
            HWOaidAidlUtil.access$102(this.this$0, HWIdentifierService.Stub.asInterface(r4));
            if (HWOaidAidlUtil.access$100(this.this$0) != null) goto L25;
            return;
        L25:
        L15:
            e = e;
            Log.e("OaidAidlUtil", "getChannelInfo RemoteException");     // Catch: Throwable -> L8
            if (HWOaidAidlUtil.access$200(this.this$0) == null) goto L20;
            OaidCallback r5 = HWOaidAidlUtil.access$200(this.this$0);     // Catch: Throwable -> L8
        L19:
            r5.onFail(e.getMessage());     // Catch: Throwable -> L8
        L20:
            HWOaidAidlUtil.access$300(this.this$0);
            return;
        L10:
            e = e;
            Log.e("OaidAidlUtil", "getChannelInfo Excepition");     // Catch: Throwable -> L8
            if (HWOaidAidlUtil.access$200(this.this$0) == null) goto L20;
            r5 = HWOaidAidlUtil.access$200(this.this$0);     // Catch: Throwable -> L8
            goto L19
        L5:
            if (HWOaidAidlUtil.access$200(this.this$0) == null) goto L20;
            HWOaidAidlUtil.access$200(this.this$0).onSuccuss(HWOaidAidlUtil.access$100(this.this$0).getOaid(), HWOaidAidlUtil.access$100(this.this$0).isOaidTrackLimited());     // Catch: Throwable -> L8 Exception -> L10 RemoteException -> L15
        L8:
            th = move-exception;
            HWOaidAidlUtil.access$300(this.this$0);
            throw th;
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName r2) {
            Log.i("OaidAidlUtil", "onServiceDisconnected");
            HWOaidAidlUtil.access$102(this.this$0, null);
        }
    }

    public HWOaidAidlUtil(Context r1) {
        this.mContext = r1;
    }

    static /* synthetic */ HWIdentifierService access$100(HWOaidAidlUtil r0) {
        return r0.mService;
    }

    static /* synthetic */ HWIdentifierService access$102(HWOaidAidlUtil r0, HWIdentifierService r1) {
        r0.mService = r1;
        return r1;
    }

    static /* synthetic */ OaidCallback access$200(HWOaidAidlUtil r0) {
        return r0.mCallback;
    }

    static /* synthetic */ void access$300(HWOaidAidlUtil r0) {
        r0.unbindService();
    }

    private boolean bindService() {
        if (this.mContext != null) goto L6;
        Log.e("OaidAidlUtil", "context is null");
        return false;
    L6:
        this.mServiceConnection = new IdentifierServiceConnection(this, null);
        Intent r0 = new Intent("com.uodis.opendevice.OPENIDS_SERVICE");
        r0.setPackage("com.huawei.hwid");
        boolean r1 = this.mContext.bindService(r0, this.mServiceConnection, 1);
        Log.i("OaidAidlUtil", "bindService result: " + r1);
        return r1;
    }

    private void unbindService() {
        Log.i("OaidAidlUtil", "unbindService");
        Context r1 = this.mContext;
        if (r1 != null) goto L6;
        Log.e("OaidAidlUtil", "context is null");
        return;
    L6:
        ServiceConnection r0 = this.mServiceConnection;
        if (r0 == null) goto L10;
        r1.unbindService(r0);
        this.mService = null;
        this.mContext = null;
        this.mCallback = null;
        return;
    }

    public void getOaid(OaidCallback r2) {
        if (r2 != null) goto L5;
        Log.e("OaidAidlUtil", "callback is null");
        return;
    L5:
        this.mCallback = r2;
        bindService();
    }
}
