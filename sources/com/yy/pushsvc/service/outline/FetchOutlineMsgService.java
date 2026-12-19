package com.yy.pushsvc.service.outline;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import android.os.SystemClock;
import android.util.Log;
import com.google.firebase.messaging.FirebaseMessaging;
import com.huawei.hms.framework.common.ContainerUtils;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.pushsvc.aidl.IPushSvcInterface;
import com.yy.pushsvc.aidl.IPushUnreadCallback;
import com.yy.pushsvc.aidl.PushUnreadMsg;
import com.yy.pushsvc.apm.ApmReportTools;
import com.yy.pushsvc.report.PushReporter;
import com.yy.pushsvc.simplify.AppPushInfo;
import com.yy.pushsvc.util.PushHttpUtil;
import com.yy.pushsvc.util.PushLog;
import com.yy.pushsvc.util.StringUtil;
import com.yy.pushsvc.util.YYPushConsts;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.Iterator;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes10.dex */
public class FetchOutlineMsgService extends Service {
    IPushUnreadCallback fetchCallback;
    IPushSvcInterface.Stub iPushSvcInterface;
    boolean isEnable;
    boolean isHttp;
    boolean isStart;
    boolean isTestEvn;
    long lastDelaySec;
    LoopRunner loopRunner;
    String urlHost;

    public FetchOutlineMsgService() {
        this.lastDelaySec = 15;
        this.iPushSvcInterface = new AnonymousClass3(this);
    }

    static /* synthetic */ void access$000(FetchOutlineMsgService r0) {
        r0.runnerBody();
    }

    private String requestParams(final long r8) {
        StringBuilder r0 = new StringBuilder();
        IPushUnreadCallback r1 = this.fetchCallback;     // Catch: Throwable -> L15
        if (r1 == null) goto L6;
        final boolean r2 = r1.isActivityFrontGround();     // Catch: Throwable -> L15
    L7:
        HashMap<String, String> r3 = new AnonymousClass2(this, r8, r2);     // Catch: Throwable -> L15
        Iterator<String> r9 = r3.keySet().iterator();     // Catch: Throwable -> L15
        int r10 = 0;
    L8:
        if (r9.hasNext() == false) goto L18;
        String r4 = r9.next();     // Catch: Throwable -> L15
        if (r10 <= 0) goto L13;
        r0.append(ContainerUtils.FIELD_DELIMITER);     // Catch: Throwable -> L15
    L13:
        r0.append(String.format("%s=%s", new Object[]{r4, URLEncoder.encode(r3.get(r4), "utf-8")}));     // Catch: Throwable -> L15
        r10 = r10 + 1;
    L18:
        return r0.toString();
    L6:
        r2 = false;
    L15:
        th = move-exception;
        PushLog.inst().log("requestParams failed!" + Log.getStackTraceString(th));
        goto L18
    }

    private synchronized void runnerBody() {
        monitor-enter(this);
        String r0 = requestParams(this.lastDelaySec);     // Catch: Throwable -> L63
        PushLog.inst().log("FetchOutlineMsgService runnerBody reqParams: " + r0);     // Catch: Throwable -> L63
        long r1 = SystemClock.uptimeMillis();     // Catch: Throwable -> L63
        String r2 = YYPushConsts.getPullMsgUrl(this.isTestEvn, this.urlHost) + "?" + r0;     // Catch: Throwable -> L63
        if (this.isHttp == false) goto L6;
        PushHttpUtil.PushHttpResp r3 = PushHttpUtil.get(r2, this.isTestEvn);     // Catch: Throwable -> L63
    L7:
        String r4 = r3.getReason();     // Catch: Throwable -> L63
        ApmReportTools.reportOutLine(SystemClock.uptimeMillis() - r1, r3.getStatusCode() + "");     // Catch: Throwable -> L63
        boolean r5 = true;
        boolean r6 = false;
        long r7 = 300;
    L42:
        th = move-exception;
        Throwable th = th;
        r5 = false;
    L55:
        if (r5 == true) goto L61;
        long r9 = this.lastDelaySec;     // Catch: Throwable -> L63
        if (r9 >= 300) goto L60;
        r7 = r9 * 2;     // Catch: Throwable -> L63
    L60:
        this.lastDelaySec = r7;     // Catch: Throwable -> L63
    L61:
        this.loopRunner.onUpdate(this.lastDelaySec);     // Catch: Throwable -> L63
        PushReporter.getInstance().statHttpResponse(getApplicationContext(), r2, r6, r4);     // Catch: Throwable -> L63
        throw th;     // Catch: Throwable -> L63
    L44:
        e = e;
        r5 = false;
    L76:
        String r8 = e.getMessage();     // Catch: Throwable -> L54
        if (r5 == true) goto L53;
        long r10 = this.lastDelaySec;     // Catch: Throwable -> L63
        if (r10 >= 300) goto L52;
        r7 = r10 * 2;     // Catch: Throwable -> L63
    L52:
        this.lastDelaySec = r7;     // Catch: Throwable -> L63
    L53:
        this.loopRunner.onUpdate(this.lastDelaySec);     // Catch: Throwable -> L63
        PushReporter.getInstance().statHttpResponse(getApplicationContext(), r2, false, r8);     // Catch: Throwable -> L63
    L65:
        monitor-exit(this);
        return;
    L54:
        th = th;
        goto L55
    L10:
        if (r3.isSucceed() == false) goto L29;
        if (StringUtil.isNullOrEmpty(r3.getResult()) == true) goto L29;
        JSONObject r11 = new JSONObject(r3.getResult()).optJSONObject(RemoteMessageConst.DATA);     // Catch: Throwable -> L25 Exception -> L44
        if (r11 != null) goto L79;
    L34:
        if (r6 == true) goto L40;
        long r12 = this.lastDelaySec;     // Catch: Throwable -> L63
        if (r12 >= 300) goto L39;
        r7 = r12 * 2;     // Catch: Throwable -> L63
    L39:
        this.lastDelaySec = r7;     // Catch: Throwable -> L63
    L40:
        this.loopRunner.onUpdate(this.lastDelaySec);     // Catch: Throwable -> L63
        PushReporter.getInstance().statHttpResponse(getApplicationContext(), r2, r5, r4);     // Catch: Throwable -> L63
        goto L65
    L79:
        this.lastDelaySec = r11.optLong("delaySec", 15);     // Catch: Throwable -> L21 Exception -> L23
        String r13 = r11.optString("msgs", "");     // Catch: Throwable -> L21 Exception -> L23
        if (StringUtil.isNullOrEmpty(r13) == true) goto L20;
        IPushUnreadCallback r14 = this.fetchCallback;     // Catch: Throwable -> L21 Exception -> L23
        if (r14 == null) goto L20;
        r14.callback(new PushUnreadMsg(FirebaseMessaging.INSTANCE_ID_SCOPE, r13));     // Catch: Throwable -> L21 Exception -> L23
    L20:
        r6 = true;
    L23:
        e = e;
    L21:
        th = move-exception;
        th = th;
    L27:
        r6 = true;
    L25:
        th = th;
        r5 = false;
    L29:
        if (r3.isSucceed() == false) goto L33;
        if (StringUtil.isNullOrEmpty(r3.getResult()) == false) goto L33;
        r4 = "response content is null";
    L33:
        r5 = false;
        goto L34
    L6:
        r3 = PushHttpUtil.quic(getApplicationContext(), r2, this.isTestEvn);     // Catch: Throwable -> L63
    L63:
        th = move-exception;
        PushLog.inst().log("FetchOutlineMsgService runnerBody " + Log.getStackTraceString(th));     // Catch: Throwable -> L67
    L67:
        th = move-exception;
        throw th;
    }

    private void start(Intent r3) {
        if (r3 == null) goto L4;
        this.isEnable = r3.getBooleanExtra("isEnable", false);
        this.isHttp = r3.getBooleanExtra("isHttp", false);
        this.isTestEvn = r3.getBooleanExtra("isTestEnv", false);
        this.urlHost = r3.getStringExtra("host");
    L4:
        PushLog.inst().log("FetchOutlineMsgService start " + this.isEnable + ", isTestEvn=" + this.isTestEvn + ", host: " + this.urlHost);
        if (this.isEnable == true) goto L7;
        return;
    L7:
        if (this.isStart == true) goto L11;
        this.isStart = true;
        this.loopRunner.onStart();
        return;
    }

    @Override // android.app.Service
    public IBinder onBind(Intent r1) {
        start(r1);
        return this.iPushSvcInterface;
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        AppPushInfo.preload(getApplicationContext());
        PushLog.inst().log("FetchOutlineMsgService onCreate");
        this.loopRunner = new LoopRunner(new AnonymousClass1(this));
    }

    @Override // android.app.Service
    public void onDestroy() {
        super.onDestroy();
        PushLog.inst().log("FetchOutlineMsgService onDestroy");
        if (this.isEnable == false) goto L6;
        this.loopRunner.onStop();
        return;
    }

    @Override // android.app.Service
    public int onStartCommand(Intent r1, int r2, int r3) {
        start(r1);
        return super.onStartCommand(r1, r2, r3);
    }
}
