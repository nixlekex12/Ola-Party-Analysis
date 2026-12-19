package com.yy.hiyo.module.webbussiness.ui;

import android.os.Bundle;
import android.os.Message;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.webservice.client.IWebBusinessHandler;
import com.yy.webservice.event.IJsEventCallback;
import com.yy.webservice.event.JsEvent;
import com.yy.webservice.event.JsMethod;
import com.yy.webservice.event.parqam.BaseJsParam;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public class b0 implements JsEvent {
    public b0() {
    }

    private void a(@Nullable IJsEventCallback r1, int r2, String r3) {
        if (r1 == null) goto L5;
        r1.callJs(BaseJsParam.errorParam(r2, r3));
        return;
    }

    public void b(String r5, int r6, boolean r7, String r8, String r9, @Nullable IJsEventCallback r10, boolean r11, String r12) {
        Message r0 = Message.obtain();
        Bundle r1 = new Bundle();
        r1.putString("roomId", r5);
        if (TextUtils.isEmpty(r5) == true) goto L7;
        com.yy.hiyo.channel.base.service.j r13 = ((com.yy.hiyo.channel.base.l) ServiceManagerProxy.d().U(com.yy.hiyo.channel.base.l.class)).tm(r5);
        if (r13 == null) goto L7;
        r1.putInt("plugin_type", r13.R2().yf().mode);
        r1.putBoolean("is_on_seat", r13.T2().W8());
    L7:
        r1.putInt("fromType", 1000);
        r1.putInt("recharge_dialog_act_type", r6);
        r1.putBoolean("onlyNativeRecharge", r7);
        r1.putBoolean("crystal_tab", r11);
        r1.putString("actId", r8);
        r1.putString("pageId", r9);
        r1.putString("gameId", r12);
        r0.setData(r1);
        r0.what = com.yy.appbase.a.a;
        com.yy.framework.core.v.r().v(r0);
        if (r10 == null) goto L11;
        r10.callJs(BaseJsParam.successParam("open recharge dialog successfully"));
        return;
    }

    @Override // com.yy.webservice.event.JsEvent
    public void jsCall(@NonNull IWebBusinessHandler r14, @NonNull String r15, @Nullable IJsEventCallback r16) {
        String r0 = "";
        if (TextUtils.isEmpty(r15) == false) goto L36;
        com.yy.base.logger.m.d("OpenRechargeDialogJsEvent", "param is empty", new Object[0]);
        a(r16, 0, "paramJson is null");
        return;
    L36:
        JSONObject r4 = com.yy.base.utils.json.a.f(r15);     // Catch: Exception -> L19
        String r5 = r4.optString("roomId");     // Catch: Exception -> L19
        int r6 = r4.optInt("activityType");     // Catch: Exception -> L18
        boolean r7 = r4.optBoolean("onlyNativeRecharge");     // Catch: Exception -> L17
        String r8 = r4.optString("actId");     // Catch: Exception -> L16
        String r9 = r4.optString("pageId");     // Catch: Exception -> L15
        boolean r11 = r4.optBoolean("crystalTab");     // Catch: Exception -> L27
        r0 = r4.optString("gid");     // Catch: Exception -> L26
    L24:
        b(r5, r6, r7, r8, r9, r16, r11, r0);
        return;
    L23:
        com.yy.base.logger.m.d("OpenRechargeDialogJsEvent", "json解析异常", new Object[0]);
    L22:
        r11 = false;
    L15:
        r9 = "";
    L16:
        r8 = "";
        r9 = r8;
    L17:
        r8 = "";
        r9 = r8;
    L21:
        r7 = false;
    L18:
        r8 = "";
    L20:
        r9 = r8;
        r6 = 0;
    L19:
        r5 = "";
        r8 = r5;
        goto L20
    }

    @Override // com.yy.webservice.event.JsEvent
    @NonNull
    public JsMethod method() {
        return com.yy.appbase.web.j.o;
    }
}
