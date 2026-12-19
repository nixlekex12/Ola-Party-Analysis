package com.huawei.hms.api;

import android.app.Activity;
import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.Message;
import android.os.RemoteException;
import android.text.TextUtils;
import com.huawei.hms.common.api.ConnectionPostProcessor;
import com.huawei.hms.common.internal.AutoLifecycleFragment;
import com.huawei.hms.core.aidl.CodecLookup;
import com.huawei.hms.core.aidl.DataBuffer;
import com.huawei.hms.core.aidl.IAIDLCallback;
import com.huawei.hms.core.aidl.IAIDLInvoke;
import com.huawei.hms.core.aidl.IMessageEntity;
import com.huawei.hms.core.aidl.MessageCodec;
import com.huawei.hms.core.aidl.RequestHeader;
import com.huawei.hms.core.aidl.ResponseHeader;
import com.huawei.hms.support.api.PendingResultImpl;
import com.huawei.hms.support.api.ResolveResult;
import com.huawei.hms.support.api.client.ApiClient;
import com.huawei.hms.support.api.client.BundleResult;
import com.huawei.hms.support.api.client.InnerApiClient;
import com.huawei.hms.support.api.client.PendingResult;
import com.huawei.hms.support.api.client.Result;
import com.huawei.hms.support.api.client.ResultCallback;
import com.huawei.hms.support.api.client.Status;
import com.huawei.hms.support.api.client.SubAppInfo;
import com.huawei.hms.support.api.core.ConnectService;
import com.huawei.hms.support.api.entity.auth.PermissionInfo;
import com.huawei.hms.support.api.entity.auth.Scope;
import com.huawei.hms.support.api.entity.core.CheckConnectInfo;
import com.huawei.hms.support.api.entity.core.CommonCode;
import com.huawei.hms.support.api.entity.core.ConnectInfo;
import com.huawei.hms.support.api.entity.core.ConnectResp;
import com.huawei.hms.support.api.entity.core.DisconnectInfo;
import com.huawei.hms.support.api.entity.core.DisconnectResp;
import com.huawei.hms.support.api.entity.core.JosGetNoticeResp;
import com.huawei.hms.support.log.HMSLog;
import com.huawei.hms.utils.Checker;
import com.huawei.hms.utils.HMSPackageManager;
import com.huawei.hms.utils.PackageManagerHelper;
import com.huawei.hms.utils.UIUtil;
import com.huawei.hms.utils.Util;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: classes4.dex */
public class HuaweiApiClientImpl extends HuaweiApiClient implements InnerApiClient, ServiceConnection {
    private static final Object A = null;
    public static final String DEFAULT_ACCOUNT = "<<default account>>";
    public static final int SIGN_IN_MODE_OPTIONAL = 2;
    public static final int SIGN_IN_MODE_REQUIRED = 1;
    private static final Object z = null;
    private int a;
    private final Context b;
    private final String c;
    private String d;
    private String e;
    private volatile IAIDLInvoke f;
    private String g;
    private WeakReference<Activity> h;
    private WeakReference<Activity> i;
    private boolean j;
    private AtomicInteger k;
    private List<Scope> l;
    private List<PermissionInfo> m;
    private Map<Api<?>, Api.ApiOptions> n;
    private SubAppInfo o;
    private long p;
    private int q;
    private final Object r;
    private final ReentrantLock s;
    private final Condition t;
    private ConnectionResult u;
    private HuaweiApiClient.ConnectionCallbacks v;
    private HuaweiApiClient.OnConnectionFailedListener w;
    private Handler x;
    private Handler y;

    class a implements Handler.Callback {
        final /* synthetic */ HuaweiApiClientImpl a;

        a(HuaweiApiClientImpl r1) {
            this.a = r1;
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message r3) {
            if (r3 != null) goto L4;
            return false;
        L4:
            if (r3.what != 2) goto L12;
            HMSLog.e("HuaweiApiClientImpl", "In connect, bind core service time out");
            if (HuaweiApiClientImpl.a(this.a).get() != 5) goto L9;
            HuaweiApiClientImpl.a(this.a, 1);
            HuaweiApiClientImpl.b(this.a);
        L9:
            return true;
        L12:
            return false;
        }
    }

    class b implements Handler.Callback {
        final /* synthetic */ HuaweiApiClientImpl a;

        b(HuaweiApiClientImpl r1) {
            this.a = r1;
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message r3) {
            if (r3 != null) goto L4;
            return false;
        L4:
            if (r3.what != 3) goto L12;
            HMSLog.e("HuaweiApiClientImpl", "In connect, process time out");
            if (HuaweiApiClientImpl.a(this.a).get() != 2) goto L9;
            HuaweiApiClientImpl.a(this.a, 1);
            HuaweiApiClientImpl.b(this.a);
        L9:
            return true;
        L12:
            return false;
        }
    }

    class c extends IAIDLCallback.Stub {
        final /* synthetic */ ResultCallback a;

        c(HuaweiApiClientImpl r1, ResultCallback r2) {
            this.a = r2;
        }

        @Override // com.huawei.hms.core.aidl.IAIDLCallback
        public void call(DataBuffer r5) {
            if (r5 == null) goto L5;
            MessageCodec r1 = CodecLookup.find(r5.getProtocol());
            ResponseHeader r2 = new ResponseHeader();
            r1.decode(r5.header, r2);
            BundleResult r3 = new BundleResult(r2.getStatusCode(), r5.getBody());
            HMSLog.i("HuaweiApiClientImpl", "Exit asyncRequest onResult");
            this.a.onResult(r3);
            return;
        L5:
            HMSLog.i("HuaweiApiClientImpl", "Exit asyncRequest onResult -1");
            this.a.onResult(new BundleResult(-1, null));
        }
    }

    static class d extends PendingResultImpl<Status, IMessageEntity> {
        public d(ApiClient r1, String r2, IMessageEntity r3) {
            super(r1, r2, r3);
        }

        @Override // com.huawei.hms.support.api.PendingResultImpl
        public /* bridge */ /* synthetic */ Result onComplete(IMessageEntity r1) {
            return onComplete(r1);
        }

        @Override // com.huawei.hms.support.api.PendingResultImpl
        public Status onComplete(IMessageEntity r2) {
            return new Status(0);
        }
    }

    private class e implements ResultCallback<ResolveResult<ConnectResp>> {
        final /* synthetic */ HuaweiApiClientImpl a;

        class a implements Runnable {
            final /* synthetic */ ResolveResult a;
            final /* synthetic */ e b;

            a(e r1, ResolveResult r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // java.lang.Runnable
            public void run() {
                HuaweiApiClientImpl.b(this.b.a, this.a);
            }
        }

        private e(HuaweiApiClientImpl r1) {
            this.a = r1;
        }

        /* synthetic */ e(HuaweiApiClientImpl r1, a r2) {
            this(r1);
        }

        public void a(ResolveResult<ConnectResp> r3) {
            new Handler(Looper.getMainLooper()).post(new a(this, r3));
        }

        @Override // com.huawei.hms.support.api.client.ResultCallback
        public /* bridge */ /* synthetic */ void onResult(ResolveResult<ConnectResp> r1) {
            a(r1);
        }
    }

    private class f implements ResultCallback<ResolveResult<DisconnectResp>> {
        final /* synthetic */ HuaweiApiClientImpl a;

        class a implements Runnable {
            final /* synthetic */ ResolveResult a;
            final /* synthetic */ f b;

            a(f r1, ResolveResult r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // java.lang.Runnable
            public void run() {
                HuaweiApiClientImpl.a(this.b.a, this.a);
            }
        }

        private f(HuaweiApiClientImpl r1) {
            this.a = r1;
        }

        /* synthetic */ f(HuaweiApiClientImpl r1, a r2) {
            this(r1);
        }

        public void a(ResolveResult<DisconnectResp> r3) {
            new Handler(Looper.getMainLooper()).post(new a(this, r3));
        }

        @Override // com.huawei.hms.support.api.client.ResultCallback
        public /* bridge */ /* synthetic */ void onResult(ResolveResult<DisconnectResp> r1) {
            a(r1);
        }
    }

    private class g implements ResultCallback<ResolveResult<JosGetNoticeResp>> {
        final /* synthetic */ HuaweiApiClientImpl a;

        private g(HuaweiApiClientImpl r1) {
            this.a = r1;
        }

        /* synthetic */ g(HuaweiApiClientImpl r1, a r2) {
            this(r1);
        }

        public void a(ResolveResult<JosGetNoticeResp> r4) {
            if (r4 != null) goto L4;
            return;
        L4:
            if (r4.getStatus().isSuccess() == false) goto L16;
            JosGetNoticeResp r5 = r4.getValue();
            Intent r0 = r5.getNoticeIntent();
            if (r0 != null) goto L8;
            return;
        L8:
            if (r5.getStatusCode() != 0) goto L18;
            HMSLog.i("HuaweiApiClientImpl", "get notice has intent.");
            Activity r1 = Util.getValidActivity((Activity) HuaweiApiClientImpl.c(this.a).get(), this.a.getTopActivity());
            if (r1 != null) goto L13;
            HMSLog.e("HuaweiApiClientImpl", "showNotice no valid activity!");
            return;
        L13:
            HuaweiApiClientImpl.a(this.a, true);
            r1.startActivity(r0);
            return;
        L18:
            return;
        }

        @Override // com.huawei.hms.support.api.client.ResultCallback
        public /* bridge */ /* synthetic */ void onResult(ResolveResult<JosGetNoticeResp> r1) {
            a(r1);
        }
    }

    static {
        z = new Object();
        A = new Object();
    }

    public HuaweiApiClientImpl(Context r4) {
        this.a = -1;
        this.j = false;
        this.k = new AtomicInteger(1);
        this.p = 0;
        this.q = 0;
        this.r = new Object();
        ReentrantLock r0 = new ReentrantLock();
        this.s = r0;
        this.t = r0.newCondition();
        this.x = null;
        this.y = null;
        this.b = r4;
        String r1 = Util.getAppId(r4);
        this.c = r1;
        this.d = r1;
        this.e = Util.getCpId(r4);
    }

    static /* synthetic */ AtomicInteger a(HuaweiApiClientImpl r0) {
        return r0.k;
    }

    private void a() {
        Intent r1 = new Intent(HMSPackageManager.getInstance(this.b).getServiceAction());
        HMSPackageManager.getInstance(this.b).refreshForMultiService();
        r1.setPackage(HMSPackageManager.getInstance(this.b).getHMSPackageNameForMultiService());
        Object r0 = z;
        monitor-enter(r0);
    L12:
        th = move-exception;
        throw th;
    L5:
        if (this.b.bindService(r1, this, 1) == false) goto L9;
        h();     // Catch: Throwable -> L12
        monitor-exit(r0);     // Catch: Throwable -> L12
        return;
    L9:
        monitor-exit(r0);     // Catch: Throwable -> L12
        c(1);
        HMSLog.e("HuaweiApiClientImpl", "In connect, bind core service fail");
        b();
    }

    private void a(int r5) {
        if (r5 != 2) goto L15;
        Object r2 = z;
        monitor-enter(r2);
        Handler r3 = this.x;     // Catch: Throwable -> L11
        if (r3 == null) goto L9;
        r3.removeMessages(r5);     // Catch: Throwable -> L11
        this.x = null;     // Catch: Throwable -> L11
    L9:
        monitor-exit(r2);     // Catch: Throwable -> L11
    L11:
        th = move-exception;
        throw th;
    L15:
        if (r5 != 3) goto L26;
        Object r4 = A;
        monitor-enter(r4);
        Handler r6 = this.y;     // Catch: Throwable -> L23
        if (r6 == null) goto L21;
        r6.removeMessages(r5);     // Catch: Throwable -> L23
        this.y = null;     // Catch: Throwable -> L23
    L21:
        monitor-exit(r4);     // Catch: Throwable -> L23
    L23:
        th = move-exception;
        throw th;
    L26:
        Object r7 = z;
        monitor-enter(r7);
        Handler r8 = this.x;     // Catch: Throwable -> L33
        if (r8 == null) goto L31;
        r8.removeMessages(2);     // Catch: Throwable -> L33
        this.x = null;     // Catch: Throwable -> L33
    L31:
        monitor-exit(r7);     // Catch: Throwable -> L33
        return;
    L33:
        th = move-exception;
        throw th;
    }

    static /* synthetic */ void a(HuaweiApiClientImpl r0, int r1) {
        r0.c(r1);
    }

    static /* synthetic */ void a(HuaweiApiClientImpl r0, ResolveResult r1) {
        r0.b(r1);
    }

    private void a(ResolveResult<ConnectResp> r7) {
        HMSLog.i("HuaweiApiClientImpl", "Enter onConnectionResult");
        if (this.f != null) goto L5;
    L36:
        HMSLog.e("HuaweiApiClientImpl", "Invalid onConnectionResult");
        return;
    L5:
        if (this.k.get() != 2) goto L36;
        a(3);
        ConnectResp r2 = r7.getValue();
        if (r2 == null) goto L10;
        this.g = r2.sessionId;
    L10:
        SubAppInfo r3 = this.o;
        PendingIntent r4 = null;
        if (r3 != null) goto L13;
        String r5 = null;
    L15:
        if (TextUtils.isEmpty(r5) == true) goto L17;
        this.d = r5;
    L17:
        int r6 = r7.getStatus().getStatusCode();
        HMSLog.i("HuaweiApiClientImpl", "Enter onConnectionResult, connect to server result: " + r6);
        if (Status.SUCCESS.equals(r7.getStatus()) == false) goto L21;
        c(r7);
        return;
    L21:
        if (r7.getStatus() != null) goto L23;
    L27:
        n();
        c(1);
        if (this.w == null) goto L41;
        WeakReference<Activity> r8 = this.h;
        if (r8 != null) goto L32;
    L34:
        ConnectionResult r9 = new ConnectionResult(r6, r4);
        this.w.onConnectionFailed(r9);
        this.u = r9;
        return;
    L32:
        if (r8.get() == null) goto L34;
        r4 = HuaweiApiAvailability.getInstance().getResolveErrorPendingIntent(this.h.get(), r6);
        goto L34
    L41:
        return;
    L23:
        if (r7.getStatus().getStatusCode() != 1001) goto L27;
        n();
        c(1);
        HuaweiApiClient.ConnectionCallbacks r10 = this.v;
        if (r10 == null) goto L39;
        r10.onConnectionSuspended(3);
        return;
    L39:
        return;
    L13:
        r5 = r3.getSubAppID();
        goto L15
    }

    static /* synthetic */ boolean a(HuaweiApiClientImpl r0, boolean r1) {
        r0.j = r1;
        return r1;
    }

    private void b() {
        n();
        if (this.w != null) goto L5;
        return;
    L5:
        if (UIUtil.isBackground(this.b) == false) goto L7;
        int r0 = 7;
    L8:
        PendingIntent r1 = null;
        WeakReference<Activity> r2 = this.h;
        if (r2 != null) goto L11;
    L13:
        ConnectionResult r3 = new ConnectionResult(r0, r1);
        this.w.onConnectionFailed(r3);
        this.u = r3;
        return;
    L11:
        if (r2.get() == null) goto L13;
        r1 = HuaweiApiAvailability.getInstance().getResolveErrorPendingIntent(this.h.get(), r0);
        goto L13
    L7:
        r0 = 6;
        goto L8
    }

    private void b(int r4) {
        WeakReference<Activity> r0 = this.h;
        if (r0 != null) goto L5;
    L7:
        PendingIntent r1 = null;
    L8:
        ConnectionResult r2 = new ConnectionResult(r4, r1);
        this.w.onConnectionFailed(r2);
        this.u = r2;
        return;
    L5:
        if (r0.get() == null) goto L7;
        r1 = HuaweiApiAvailability.getInstance().getResolveErrorPendingIntent(this.h.get(), r4);
        HMSLog.i("HuaweiApiClientImpl", "connect 2.0 fail: " + r4);
        goto L8
    }

    static /* synthetic */ void b(HuaweiApiClientImpl r0) {
        r0.b();
    }

    static /* synthetic */ void b(HuaweiApiClientImpl r0, ResolveResult r1) {
        r0.a(r1);
    }

    private void b(ResolveResult<DisconnectResp> r3) {
        HMSLog.i("HuaweiApiClientImpl", "Enter onDisconnectionResult, disconnect from server result: " + r3.getStatus().getStatusCode());
        n();
        c(1);
    }

    private ConnectInfo c() {
        String r0 = new PackageManagerHelper(this.b).getPackageSignature(this.b.getPackageName());
        if (r0 != null) goto L5;
        r0 = "";
    L5:
        SubAppInfo r1 = this.o;
        if (r1 != null) goto L8;
        String r2 = null;
    L10:
        return new ConnectInfo(getApiNameList(), this.l, r0, r2);
    L8:
        r2 = r1.getSubAppID();
        goto L10
    }

    static /* synthetic */ WeakReference c(HuaweiApiClientImpl r0) {
        return r0.h;
    }

    private void c(int r2) {
        this.k.set(r2);
        if (r2 != 1) goto L5;
    L8:
        this.s.lock();
        this.t.signalAll();     // Catch: Throwable -> L12
        this.s.unlock();
        return;
    L12:
        th = move-exception;
        this.s.unlock();
        throw th;
    L5:
        if (r2 == 3) goto L8;
        if (r2 == 2) goto L8;
    }

    private void c(ResolveResult<ConnectResp> r5) {
        if (r5.getValue() == null) goto L5;
        ProtocolNegotiate.getInstance().negotiate(r5.getValue().protocolVersion);
    L5:
        c(3);
        this.u = null;
        HuaweiApiClient.ConnectionCallbacks r6 = this.v;
        if (r6 == null) goto L9;
        r6.onConnected();
    L9:
        if (this.h == null) goto L11;
        m();
    L11:
        Iterator<Map.Entry<Api<?>, Api.ApiOptions>> r7 = getApiMap().entrySet().iterator();
    L13:
        if (r7.hasNext() == false) goto L22;
        Map.Entry<Api<?>, Api.ApiOptions> r0 = r7.next();
        if (r0.getKey().getmConnetctPostList() == null) goto L13;
        if (r0.getKey().getmConnetctPostList().isEmpty() == true) goto L13;
        HMSLog.i("HuaweiApiClientImpl", "Enter onConnectionResult, get the ConnetctPostList ");
        Iterator<ConnectionPostProcessor> r1 = r0.getKey().getmConnetctPostList().iterator();
    L20:
        if (r1.hasNext() == false) goto L13;
        ConnectionPostProcessor r2 = r1.next();
        HMSLog.i("HuaweiApiClientImpl", "Enter onConnectionResult, processor.run");
        r2.run(this, this.h);
        goto L20
    }

    private DisconnectInfo d() {
        ArrayList r0 = new ArrayList();
        Map<Api<?>, Api.ApiOptions> r1 = this.n;
        if (r1 == null) goto L9;
        Iterator<Api<?>> r2 = r1.keySet().iterator();
    L6:
        if (r2.hasNext() == false) goto L9;
        r0.add(r2.next().getApiName());
    L9:
        return new DisconnectInfo(this.l, r0);
    }

    private int e() {
        int r0 = Util.getHmsVersion(this.b);
        if (r0 == 0) goto L7;
        if (r0 < 20503000) goto L7;
        return r0;
    L7:
        int r1 = f();
        if (g() == false) goto L14;
        if (r1 >= 20503000) goto L12;
        return 20503000;
    L12:
        return r1;
    L14:
        if (r1 >= 20600000) goto L18;
        return 20600000;
    L18:
        return r1;
    }

    private int f() {
        Map<Api<?>, Api.ApiOptions> r0 = getApiMap();
        int r1 = 0;
        if (r0 != null) goto L5;
        return 0;
    L5:
        Iterator<Api<?>> r2 = r0.keySet().iterator();
    L7:
        if (r2.hasNext() == false) goto L15;
        String r3 = r2.next().getApiName();
        if (TextUtils.isEmpty(r3) == true) goto L7;
        Integer r4 = HuaweiApiAvailability.getApiMap().get(r3);
        if (r4 == null) goto L7;
        int r5 = r4.intValue();
        if (r5 <= r1) goto L7;
        r1 = r5;
        goto L7
    L15:
        return r1;
    }

    private boolean g() {
        Map<Api<?>, Api.ApiOptions> r0 = this.n;
        if (r0 == null) goto L11;
        Iterator<Api<?>> r1 = r0.keySet().iterator();
    L6:
        if (r1.hasNext() == false) goto L16;
        if (HuaweiApiAvailability.HMS_API_NAME_GAME.equals(r1.next().getApiName()) == false) goto L6;
        return true;
    L16:
        return false;
    L11:
        return false;
    }

    private void h() {
        Handler r0 = this.x;
        if (r0 == null) goto L5;
        r0.removeMessages(2);
    L6:
        this.x.sendEmptyMessageDelayed(2, 5000);
        return;
    L5:
        this.x = new Handler(Looper.getMainLooper(), new a(this));
        goto L6
    }

    private void i() {
        Object r0 = A;
        monitor-enter(r0);
        Handler r1 = this.y;     // Catch: Throwable -> L13
        if (r1 == null) goto L7;
        r1.removeMessages(3);     // Catch: Throwable -> L13
    L10:
        HMSLog.d("HuaweiApiClientImpl", "sendEmptyMessageDelayed for onConnectionResult 3 seconds. the result is : " + this.y.sendEmptyMessageDelayed(3, 3000));     // Catch: Throwable -> L13
        monitor-exit(r0);     // Catch: Throwable -> L13
        return;
    L7:
        this.y = new Handler(Looper.getMainLooper(), new b(this));     // Catch: Throwable -> L13
    L13:
        th = move-exception;
        throw th;
    }

    private void j() {
        HMSLog.i("HuaweiApiClientImpl", "Enter sendConnectApiServceRequest.");
        ConnectService.connect(this, c()).setResultCallback(new e(this, null));
    }

    private void k() {
        ConnectService.disconnect(this, d()).setResultCallback(new f(this, null));
    }

    private void l() {
        HMSLog.i("HuaweiApiClientImpl", "Enter sendForceConnectApiServceRequest.");
        ConnectService.forceConnect(this, c()).setResultCallback(new e(this, null));
    }

    private void m() {
        if (this.j == false) goto L7;
        HMSLog.i("HuaweiApiClientImpl", "Connect notice has been shown.");
        return;
    L7:
        if (HuaweiApiAvailability.getInstance().isHuaweiMobileNoticeAvailable(this.b) != 0) goto L10;
        ConnectService.getNotice(this, 0, "6.5.0.300").setResultCallback(new g(this, null));
        return;
    }

    private void n() {
        Util.unBindServiceCatchException(this.b, this);
        this.f = null;
    }

    public int asyncRequest(Bundle r6, String r7, int r8, ResultCallback<BundleResult> r9) {
        HMSLog.i("HuaweiApiClientImpl", "Enter asyncRequest.");
        if (r9 == null) goto L18;
        if (r7 == null) goto L18;
        if (r6 == null) goto L18;
        if (innerIsConnected() == true) goto L11;
        HMSLog.e("HuaweiApiClientImpl", "client is unConnect.");
        return CommonCode.ErrorCode.CLIENT_API_INVALID;
    L11:
        DataBuffer r1 = new DataBuffer(r7, r8);
        MessageCodec r10 = CodecLookup.find(r1.getProtocol());
        r1.addBody(r6);
        RequestHeader r11 = new RequestHeader(getAppID(), getPackageName(), 60500300, getSessionId());
        r11.setApiNameList(getApiNameList());
        r1.header = r10.encode(r11, new Bundle());
        getService().asyncCall(r1, new c(this, r9));     // Catch: RemoteException -> L15
        return 0;
    L15:
        e = move-exception;
        HMSLog.e("HuaweiApiClientImpl", "remote exception:" + e.getMessage());
        return CommonCode.ErrorCode.INTERNAL_ERROR;
    L18:
        HMSLog.e("HuaweiApiClientImpl", "arguments is invalid.");
        return CommonCode.ErrorCode.ARGUMENTS_INVALID;
    }

    @Override // com.huawei.hms.api.HuaweiApiClient
    public void checkUpdate(Activity r1, CheckUpdatelistener r2) {
        if (r2 != null) goto L5;
        HMSLog.e("HuaweiApiClientImpl", "listener is null!");
        return;
    L5:
        r2.onResult(-1);
    }

    @Override // com.huawei.hms.api.HuaweiApiClient
    public void connect(int r1) {
        connect(null);
    }

    @Override // com.huawei.hms.api.HuaweiApiClient
    public void connect(Activity r6) {
        HMSLog.i("HuaweiApiClientImpl", "====== HMSSDK version: 60500300 ======");
        int r1 = this.k.get();
        HMSLog.i("HuaweiApiClientImpl", "Enter connect, Connection Status: " + r1);
        if (r1 != 3) goto L5;
        return;
    L5:
        if (r1 != 5) goto L7;
        return;
    L7:
        if (r1 != 2) goto L9;
        return;
    L9:
        if (r1 == 4) goto L33;
        if (r6 == null) goto L14;
        this.h = new WeakReference(r6);
        this.i = new WeakReference(r6);
    L14:
        if (TextUtils.isEmpty(this.c) == false) goto L16;
        String r7 = Util.getAppId(this.b);
    L17:
        this.d = r7;
        int r8 = e();
        HMSLog.i("HuaweiApiClientImpl", "connect minVersion:" + r8);
        HuaweiApiAvailability.setServicesVersionCode(r8);
        int r9 = HuaweiMobileServicesUtil.isHuaweiMobileServicesAvailable(this.b, r8);
        HMSLog.i("HuaweiApiClientImpl", "In connect, isHuaweiMobileServicesAvailable result: " + r9);
        this.q = HMSPackageManager.getInstance(this.b).getHmsMultiServiceVersion();
        if (r9 != 0) goto L24;
        c(5);
        if (this.f != null) goto L22;
        a();
        return;
    L22:
        c(2);
        j();
        i();
        return;
    L24:
        if (this.w == null) goto L32;
        b(r9);
        return;
    L32:
        return;
    L16:
        r7 = this.c;
        goto L17
    }

    @Override // com.huawei.hms.api.HuaweiApiClient
    public void connectForeground() {
        HMSLog.i("HuaweiApiClientImpl", "====== HMSSDK version: 60500300 ======");
        int r1 = this.k.get();
        HMSLog.i("HuaweiApiClientImpl", "Enter forceConnect, Connection Status: " + r1);
        if (r1 != 3) goto L5;
        return;
    L5:
        if (r1 != 5) goto L7;
        return;
    L7:
        if (r1 != 2) goto L9;
        return;
    L9:
        if (r1 != 4) goto L12;
        return;
    L12:
        if (TextUtils.isEmpty(this.c) == false) goto L14;
        String r0 = Util.getAppId(this.b);
    L15:
        this.d = r0;
        l();
        return;
    L14:
        r0 = this.c;
        goto L15
    }

    @Override // com.huawei.hms.api.HuaweiApiClient
    public void disableLifeCycleManagement(Activity r2) {
        if (this.a < 0) goto L7;
        AutoLifecycleFragment.getInstance(r2).stopAutoManage(this.a);
        return;
    L7:
        throw new IllegalStateException("disableLifeCycleManagement failed");
    }

    @Override // com.huawei.hms.api.HuaweiApiClient
    public PendingResult<Status> discardAndReconnect() {
        return new d(this, null, null);
    }

    @Override // com.huawei.hms.api.HuaweiApiClient
    public void disconnect() {
        int r0 = this.k.get();
        HMSLog.i("HuaweiApiClientImpl", "Enter disconnect, Connection Status: " + r0);
        if (r0 != 2) goto L5;
    L11:
        c(4);
        return;
    L5:
        if (r0 != 3) goto L7;
        c(4);
        k();
        return;
    L7:
        if (r0 != 5) goto L14;
        a(2);
        goto L11
    }

    @Override // com.huawei.hms.api.HuaweiApiClient
    public Map<Api<?>, Api.ApiOptions> getApiMap() {
        return this.n;
    }

    @Override // com.huawei.hms.support.api.client.AidlApiClient
    public List<String> getApiNameList() {
        ArrayList r0 = new ArrayList();
        Map<Api<?>, Api.ApiOptions> r1 = this.n;
        if (r1 == null) goto L8;
        Iterator<Api<?>> r2 = r1.keySet().iterator();
    L6:
        if (r2.hasNext() == false) goto L8;
        r0.add(r2.next().getApiName());
    L8:
        return r0;
    }

    @Override // com.huawei.hms.support.api.client.ApiClient
    public String getAppID() {
        return this.d;
    }

    @Override // com.huawei.hms.api.HuaweiApiClient
    public ConnectionResult getConnectionResult(Api<?> r3) {
        if (isConnected() == false) goto L6;
        this.u = null;
        return new ConnectionResult(0, null);
    L6:
        ConnectionResult r4 = this.u;
        if (r4 == null) goto L10;
        return r4;
    L10:
        return new ConnectionResult(13, null);
    }

    @Override // com.huawei.hms.support.api.client.ApiClient
    public Context getContext() {
        return this.b;
    }

    @Override // com.huawei.hms.support.api.client.ApiClient
    public String getCpID() {
        return this.e;
    }

    @Override // com.huawei.hms.support.api.client.ApiClient
    public String getPackageName() {
        return this.b.getPackageName();
    }

    @Override // com.huawei.hms.api.HuaweiApiClient
    public List<PermissionInfo> getPermissionInfos() {
        return this.m;
    }

    @Override // com.huawei.hms.api.HuaweiApiClient
    public List<Scope> getScopes() {
        return this.l;
    }

    @Override // com.huawei.hms.support.api.client.AidlApiClient
    public IAIDLInvoke getService() {
        return this.f;
    }

    @Override // com.huawei.hms.support.api.client.ApiClient
    public String getSessionId() {
        return this.g;
    }

    @Override // com.huawei.hms.support.api.client.ApiClient
    public final SubAppInfo getSubAppInfo() {
        return this.o;
    }

    @Override // com.huawei.hms.api.HuaweiApiClient
    public Activity getTopActivity() {
        WeakReference<Activity> r0 = this.i;
        if (r0 != null) goto L7;
        return null;
    L7:
        return r0.get();
    }

    @Override // com.huawei.hms.support.api.client.ApiClient
    public String getTransportName() {
        return IPCTransport.class.getName();
    }

    @Override // com.huawei.hms.api.HuaweiApiClient
    public boolean hasConnectedApi(Api<?> r1) {
        return isConnected();
    }

    @Override // com.huawei.hms.api.HuaweiApiClient
    public boolean hasConnectionFailureListener(HuaweiApiClient.OnConnectionFailedListener r3) {
        Checker.checkNonNull(r3, "onConnectionFailedListener should not be null");
        Object r0 = this.r;
        monitor-enter(r0);
    L12:
        th = move-exception;
        throw th;
    L5:
        if (this.w == r3) goto L7;
        monitor-exit(r0);     // Catch: Throwable -> L12
        return false;
    L7:
        monitor-exit(r0);     // Catch: Throwable -> L12
        return true;
    }

    @Override // com.huawei.hms.api.HuaweiApiClient
    public boolean hasConnectionSuccessListener(HuaweiApiClient.ConnectionCallbacks r3) {
        Checker.checkNonNull(r3, "connectionCallbacksListener should not be null");
        Object r0 = this.r;
        monitor-enter(r0);
    L12:
        th = move-exception;
        throw th;
    L5:
        if (this.v == r3) goto L7;
        monitor-exit(r0);     // Catch: Throwable -> L12
        return false;
    L7:
        monitor-exit(r0);     // Catch: Throwable -> L12
        return true;
    }

    @Override // com.huawei.hms.api.HuaweiApiClient
    public ConnectionResult holdUpConnect() {
        if (Looper.myLooper() == Looper.getMainLooper()) goto L25;
        this.s.lock();
        connect(null);     // Catch: Throwable -> L21
    L7:
        if (isConnecting() == false) goto L14;
        this.t.await();     // Catch: InterruptedException -> L10 Throwable -> L21
    L10:
        Thread.currentThread().interrupt();     // Catch: Throwable -> L21
        ConnectionResult r1 = new ConnectionResult(15, null);     // Catch: Throwable -> L21
    L11:
        this.s.unlock();
        return r1;
    L14:
        if (isConnected() == false) goto L16;
        this.u = null;     // Catch: Throwable -> L21
        r1 = new ConnectionResult(0, null);     // Catch: Throwable -> L21
        goto L11
    L16:
        r1 = this.u;     // Catch: Throwable -> L21
        if (r1 != null) goto L11;
        r1 = new ConnectionResult(13, null);     // Catch: Throwable -> L21
    L21:
        th = move-exception;
        this.s.unlock();
        throw th;
    L25:
        throw new IllegalStateException("blockingConnect must not be called on the UI thread");
    }

    @Override // com.huawei.hms.api.HuaweiApiClient
    public ConnectionResult holdUpConnect(long r4, TimeUnit r6) {
        if (Looper.myLooper() == Looper.getMainLooper()) goto L28;
        this.s.lock();
        connect(null);     // Catch: Throwable -> L24
        long r5 = r6.toNanos(r4);     // Catch: Throwable -> L24
    L7:
        if (isConnecting() == false) goto L17;
        if (r5 <= 0) goto L10;
        r5 = this.t.awaitNanos(r5);     // Catch: InterruptedException -> L15 Throwable -> L24
    L15:
        Thread.currentThread().interrupt();     // Catch: Throwable -> L24
        ConnectionResult r7 = new ConnectionResult(15, null);     // Catch: Throwable -> L24
    L11:
        this.s.unlock();
        return r7;
    L10:
        disconnect();     // Catch: Throwable -> L24
        r7 = new ConnectionResult(14, null);     // Catch: Throwable -> L24
        goto L11
    L17:
        if (isConnected() == false) goto L19;
        this.u = null;     // Catch: Throwable -> L24
        r7 = new ConnectionResult(0, null);     // Catch: Throwable -> L24
        goto L11
    L19:
        r7 = this.u;     // Catch: Throwable -> L24
        if (r7 != null) goto L11;
        r7 = new ConnectionResult(13, null);     // Catch: Throwable -> L24
    L24:
        th = move-exception;
        this.s.unlock();
        throw th;
    L28:
        throw new IllegalStateException("blockingConnect must not be called on the UI thread");
    }

    @Override // com.huawei.hms.support.api.client.InnerApiClient
    public boolean innerIsConnected() {
        if (this.k.get() != 3) goto L5;
    L8:
        return true;
    L5:
        if (this.k.get() == 4) goto L8;
        return false;
    }

    @Override // com.huawei.hms.api.HuaweiApiClient, com.huawei.hms.support.api.client.ApiClient
    public boolean isConnected() {
        if (this.q != 0) goto L6;
        this.q = HMSPackageManager.getInstance(this.b).getHmsMultiServiceVersion();
    L6:
        if (this.q >= 20504000) goto L25;
        long r0 = System.currentTimeMillis() - this.p;
        if (r0 <= 0) goto L14;
        if (r0 >= 300000) goto L14;
        return innerIsConnected();
    L14:
        if (innerIsConnected() == false) goto L26;
        Status r1 = ((ResolveResult) ConnectService.checkconnect(this, new CheckConnectInfo()).awaitOnAnyThread(2000, TimeUnit.MILLISECONDS)).getStatus();
        if (r1.isSuccess() == false) goto L19;
        this.p = System.currentTimeMillis();
        return true;
    L19:
        int r2 = r1.getStatusCode();
        HMSLog.i("HuaweiApiClientImpl", "isConnected is false, statuscode:" + r2);
        if (r2 == 907135004) goto L27;
        n();
        c(1);
        this.p = System.currentTimeMillis();
        return false;
    L27:
        return false;
    L26:
        return false;
    L25:
        return innerIsConnected();
    }

    @Override // com.huawei.hms.api.HuaweiApiClient
    public boolean isConnecting() {
        int r0 = this.k.get();
        if (r0 != 2) goto L5;
    L8:
        return true;
    L5:
        if (r0 == 5) goto L8;
        return false;
    }

    @Override // com.huawei.hms.api.HuaweiApiClient
    public void onPause(Activity r2) {
        HMSLog.i("HuaweiApiClientImpl", "onPause");
    }

    @Override // com.huawei.hms.api.HuaweiApiClient
    public void onResume(Activity r3) {
        if (r3 == null) goto L5;
        HMSLog.i("HuaweiApiClientImpl", "onResume");
        this.i = new WeakReference(r3);
        return;
    }

    @Override // android.content.ServiceConnection
    public void onServiceConnected(ComponentName r2, IBinder r3) {
        HMSLog.i("HuaweiApiClientImpl", "HuaweiApiClientImpl Enter onServiceConnected.");
        a(2);
        this.f = IAIDLInvoke.Stub.asInterface(r3);
        if (this.f != null) goto L14;
        HMSLog.e("HuaweiApiClientImpl", "In onServiceConnected, mCoreService must not be null.");
        n();
        c(1);
        if (this.w == null) goto L20;
        PendingIntent r4 = null;
        WeakReference<Activity> r5 = this.h;
        if (r5 != null) goto L9;
    L11:
        ConnectionResult r6 = new ConnectionResult(10, r4);
        this.w.onConnectionFailed(r6);
        this.u = r6;
        return;
    L9:
        if (r5.get() == null) goto L11;
        r4 = HuaweiApiAvailability.getInstance().getResolveErrorPendingIntent(this.h.get(), 10);
        goto L11
    L20:
        return;
    L14:
        if (this.k.get() != 5) goto L17;
        c(2);
        j();
        i();
        return;
    L17:
        if (this.k.get() == 3) goto L22;
        n();
        return;
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName r2) {
        HMSLog.i("HuaweiApiClientImpl", "Enter onServiceDisconnected.");
        this.f = null;
        c(1);
        HuaweiApiClient.ConnectionCallbacks r0 = this.v;
        if (r0 == null) goto L6;
        r0.onConnectionSuspended(1);
        return;
    }

    @Override // com.huawei.hms.api.HuaweiApiClient
    public void print(String r1, FileDescriptor r2, PrintWriter r3, String[] r4) {
    }

    @Override // com.huawei.hms.api.HuaweiApiClient
    public void reconnect() {
        disconnect();
        connect(null);
    }

    @Override // com.huawei.hms.api.HuaweiApiClient
    public void removeConnectionFailureListener(HuaweiApiClient.OnConnectionFailedListener r3) {
        Checker.checkNonNull(r3, "onConnectionFailedListener should not be null");
        Object r0 = this.r;
        monitor-enter(r0);
    L10:
        th = move-exception;
        throw th;
    L5:
        if (this.w == r3) goto L7;
        HMSLog.w("HuaweiApiClientImpl", "unregisterConnectionFailedListener: this onConnectionFailedListener has not been registered");     // Catch: Throwable -> L10
    L8:
        monitor-exit(r0);     // Catch: Throwable -> L10
        return;
    L7:
        this.w = null;     // Catch: Throwable -> L10
        goto L8
    }

    @Override // com.huawei.hms.api.HuaweiApiClient
    public void removeConnectionSuccessListener(HuaweiApiClient.ConnectionCallbacks r3) {
        Checker.checkNonNull(r3, "connectionCallbacksListener should not be null");
        Object r0 = this.r;
        monitor-enter(r0);
    L10:
        th = move-exception;
        throw th;
    L5:
        if (this.v == r3) goto L7;
        HMSLog.w("HuaweiApiClientImpl", "unregisterConnectionCallback: this connectionCallbacksListener has not been registered");     // Catch: Throwable -> L10
    L8:
        monitor-exit(r0);     // Catch: Throwable -> L10
        return;
    L7:
        this.v = null;     // Catch: Throwable -> L10
        goto L8
    }

    public void setApiMap(Map<Api<?>, Api.ApiOptions> r1) {
        this.n = r1;
    }

    protected void setAutoLifecycleClientId(int r1) {
        this.a = r1;
    }

    @Override // com.huawei.hms.api.HuaweiApiClient
    public void setConnectionCallbacks(HuaweiApiClient.ConnectionCallbacks r1) {
        this.v = r1;
    }

    @Override // com.huawei.hms.api.HuaweiApiClient
    public void setConnectionFailedListener(HuaweiApiClient.OnConnectionFailedListener r1) {
        this.w = r1;
    }

    public void setHasShowNotice(boolean r1) {
        this.j = r1;
    }

    public void setPermissionInfos(List<PermissionInfo> r1) {
        this.m = r1;
    }

    public void setScopes(List<Scope> r1) {
        this.l = r1;
    }

    @Override // com.huawei.hms.api.HuaweiApiClient
    public boolean setSubAppInfo(SubAppInfo r5) {
        HMSLog.i("HuaweiApiClientImpl", "Enter setSubAppInfo");
        if (r5 != null) goto L7;
        String r6 = "subAppInfo is null";
    L5:
        HMSLog.e("HuaweiApiClientImpl", r6);
        return false;
    L7:
        String r2 = r5.getSubAppID();
        if (TextUtils.isEmpty(r2) == false) goto L11;
        r6 = "subAppId is empty";
        goto L5
    L11:
        if (TextUtils.isEmpty(this.c) == false) goto L13;
        String r3 = Util.getAppId(this.b);
    L15:
        if (r2.equals(r3) == false) goto L17;
        r6 = "subAppId is host appid";
        goto L5
    L17:
        this.o = new SubAppInfo(r5);
        return true;
    L13:
        r3 = this.c;
        goto L15
    }
}
