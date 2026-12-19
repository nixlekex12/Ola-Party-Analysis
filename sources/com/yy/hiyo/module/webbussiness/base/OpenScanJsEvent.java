package com.yy.hiyo.module.webbussiness.base;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.yy.base.utils.DontProguardClass;
import com.yy.webservice.client.IWebBusinessHandler;
import com.yy.webservice.event.IJsEventCallback;
import com.yy.webservice.event.JsEvent;
import com.yy.webservice.event.JsMethod;
import com.yy.webservice.event.parqam.BaseJsParam;
import com.yy.webservice.event.parqam.IJsParam;

/* JADX INFO: loaded from: classes8.dex */
public class OpenScanJsEvent implements JsEvent {
    private final com.yy.appbase.web.b a;
    private IJsEventCallback b;

    @DontProguardClass
    static class OpenScanParam {
        String tips;

        OpenScanParam() {
        }
    }

    class a implements Runnable {
        final /* synthetic */ String a;
        final /* synthetic */ IJsEventCallback b;
        final /* synthetic */ OpenScanJsEvent c;

        a(OpenScanJsEvent r1, String r2, IJsEventCallback r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // java.lang.Runnable
        public void run() {
            OpenScanJsEvent.a(this.c, this.a, this.b);
        }
    }

    public OpenScanJsEvent(@NonNull com.yy.appbase.web.b r1) {
        this.a = r1;
    }

    static /* synthetic */ void a(OpenScanJsEvent r0, String r1, IJsEventCallback r2) {
        r0.b(r1, r2);
    }

    private void b(String r3, IJsEventCallback r4) {
        if (((OpenScanParam) com.yy.base.utils.json.a.j(r3, OpenScanParam.class)) != null) goto L9;
        BaseJsParam r5 = BaseJsParam.errorParam(0, "paramJson is not right");
        if (r4 == null) goto L7;
        r4.callJs(r5);
    L7:
        com.yy.base.featurelog.d.b("FTScan", "openScanView error, code:%s, msg:%s", new Object[]{Integer.valueOf(r5.code), r5.msg});
        return;
    L9:
        IJsParam r6 = BaseJsParam.errorParam(0, "ScanView not found");
        if (r4 == null) goto L13;
        r4.callJs(r6);
        return;
    }

    @Override // com.yy.webservice.event.JsEvent
    public void jsCall(@NonNull IWebBusinessHandler r3, @NonNull String r4, @Nullable IJsEventCallback r5) {
        if (TextUtils.isEmpty(r4) == false) goto L8;
        com.yy.base.featurelog.d.a("FTScan", "param is empty", new Object[0]);
        if (r5 == null) goto L10;
        r5.callJs(BaseJsParam.errorParam(0, "paramJson is null"));
        return;
    L10:
        return;
    L8:
        this.b = r5;
        com.yy.base.taskexecutor.u.q(new a(this, r4, r5));
    }

    @Override // com.yy.webservice.event.JsEvent
    @NonNull
    public JsMethod method() {
        return com.yy.appbase.web.c.z;
    }
}
