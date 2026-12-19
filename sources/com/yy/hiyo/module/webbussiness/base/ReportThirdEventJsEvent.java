package com.yy.hiyo.module.webbussiness.base;

import android.text.TextUtils;
import androidx.annotation.Keep;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.thirdreport.ThirdTrackEvent;
import com.yy.webservice.client.IWebBusinessHandler;
import com.yy.webservice.event.IJsEventCallback;
import com.yy.webservice.event.JsEvent;
import com.yy.webservice.event.JsMethod;
import com.yy.webservice.event.parqam.BaseJsParam;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class ReportThirdEventJsEvent implements JsEvent {

    @Keep
    private static final class Param {

        @NotNull
        private final String eventId;

        @NotNull
        private final Map<String, Object> map;
        private final int platform;

        public Param() {
            this.eventId = "";
            this.map = new LinkedHashMap();
        }

        @NotNull
        public final String getEventId() {
            return this.eventId;
        }

        @NotNull
        public final Map<String, Object> getMap() {
            return this.map;
        }

        public final int getPlatform() {
            return this.platform;
        }
    }

    @SourceDebugExtension
    public static final class a implements Runnable {
        final /* synthetic */ ReportThirdEventJsEvent a;
        final /* synthetic */ String b;
        final /* synthetic */ IJsEventCallback c;

        public a(ReportThirdEventJsEvent r1, String r2, IJsEventCallback r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ReportThirdEventJsEvent.a(this.a, this.b, this.c);
        }
    }

    public ReportThirdEventJsEvent() {
    }

    public static final /* synthetic */ void a(ReportThirdEventJsEvent r0, String r1, IJsEventCallback r2) {
        r0.b(r1, r2);
    }

    private final void b(String r4, IJsEventCallback r5) {
        Param r6 = (Param) com.yy.base.utils.json.a.j(r4, Param.class);
        if (r6 != null) goto L8;
        if (r5 == null) goto L23;
        r5.callJs(BaseJsParam.errorParam(-1, "illegal param"));
        return;
    L23:
        return;
    L8:
        if (kotlin.text.h.C(r6.getEventId()) == false) goto L12;
        if (r5 == null) goto L24;
        r5.callJs(BaseJsParam.errorParam(1, "eventId can not be empty"));
        return;
    L24:
        return;
    L12:
        int r0 = r6.getPlatform();
        if (r0 != 1) goto L15;
        ThirdTrackEvent.Platform r1 = ThirdTrackEvent.Platform.FIREBASE;
    L19:
        ThirdTrackEvent r2 = new ThirdTrackEvent(r6.getEventId(), r6.getMap());
        com.yy.appbase.thirdreport.h.a.g(r1, r2);
        if (r5 == null) goto L25;
        r5.callJs(BaseJsParam.successParam("success"));
        return;
    L25:
        return;
    L15:
        if (r0 == 2) goto L17;
        r1 = ThirdTrackEvent.Platform.All;
        goto L19
    L17:
        r1 = ThirdTrackEvent.Platform.AF;
        goto L19
    }

    @Override // com.yy.webservice.event.JsEvent
    public void jsCall(@NotNull IWebBusinessHandler r2, @NotNull String r3, @Nullable IJsEventCallback r4) {
        Intrinsics.checkNotNullParameter(r2, "webHandler");
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.MessageBody.PARAM);
        if (TextUtils.isEmpty(r3) == false) goto L9;
        com.yy.base.logger.m.d(com.yy.appbase.extensions.b.a(this), "param is empty.", new Object[0]);
        if (r4 == null) goto L13;
        r4.callJs(BaseJsParam.errorParam(-1, "paramJson is null"));
        return;
    L13:
        return;
    L9:
        if (com.yy.base.taskexecutor.u.O() == false) goto L11;
        com.yy.base.taskexecutor.u.S(new a(this, r3, r4));
        return;
    L11:
        a(this, r3, r4);
    }

    @Override // com.yy.webservice.event.JsEvent
    @NotNull
    public JsMethod method() {
        JsMethod r0 = com.yy.appbase.web.c.O;
        Intrinsics.checkNotNullExpressionValue(r0, "reportThirdEvent");
        return r0;
    }
}
