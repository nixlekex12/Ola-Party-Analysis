package com.yy.hiyo.module.webbussiness.ui;

import android.os.Message;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.yy.hiyo.wallet.base.revenue.gift.param.ShowGiftPanelParam;
import com.yy.webservice.client.IWebBusinessHandler;
import com.yy.webservice.event.IJsEventCallback;
import com.yy.webservice.event.JsEvent;
import com.yy.webservice.event.JsMethod;
import com.yy.webservice.event.parqam.BaseJsParam;
import java.util.Collections;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public class e implements JsEvent {
    public e() {
    }

    private void a(int r4, boolean r5, @Nullable IJsEventCallback r6, long r7, String r9) {
        Message r0 = new Message();
        if (com.yy.base.env.l.v0() == false) goto L5;
        int r1 = com.yy.hiyo.voice.base.roomvoice.g.j;
    L6:
        r0.what = r1;
        ShowGiftPanelParam r2 = new ShowGiftPanelParam(3);
        r2.setPropId(r4);
        r2.setSelectPropPacketTab(r5);
        r2.setSelectedUid(Collections.singletonList(Long.valueOf(r7)));
        r2.setGiftTab(r9);
        r0.obj = r2;
        com.yy.framework.core.v.r().v(r0);
        if (r6 == null) goto L10;
        r6.callJs(BaseJsParam.successParam("open room gift panel successfully"));
        return;
    L10:
        return;
    L5:
        r1 = com.yy.hiyo.channel.b.y;
        goto L6
    }

    @Override // com.yy.webservice.event.JsEvent
    public void jsCall(@NonNull IWebBusinessHandler r13, @NonNull String r14, @Nullable IJsEventCallback r15) {
        long r0 = 0;
        JSONObject r2 = com.yy.base.utils.json.a.f(r14);     // Catch: Exception -> L7
        int r3 = r2.optInt("propId", 0);     // Catch: Exception -> L7
        r0 = r2.optLong("selectedUid", 0);     // Catch: Exception -> L13
        boolean r4 = r2.optBoolean("priority_packet", false);     // Catch: Exception -> L13
        String r16 = r2.optString("selectTab");     // Catch: Exception -> L12
    L10:
        int r6 = r3;
        boolean r7 = r4;
        a(r6, r7, r15, r0, r16);
        return;
    L9:
        com.yy.base.logger.m.d("GiftContributionJsEvent", "json解析异常: %s", new Object[]{r14});
        r16 = "";
    L8:
        r4 = false;
    L7:
        r3 = 0;
        goto L8
    }

    @Override // com.yy.webservice.event.JsEvent
    @NonNull
    public JsMethod method() {
        return com.yy.appbase.web.j.m;
    }
}
