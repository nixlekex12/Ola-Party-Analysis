package com.yy.hiyo.module.webbussiness.base;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.gson.annotations.SerializedName;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.service.IGameService;
import com.yy.webservice.client.IWebBusinessHandler;
import com.yy.webservice.event.IJsEventCallback;
import com.yy.webservice.event.JsEvent;
import com.yy.webservice.event.JsMethod;
import com.yy.webservice.event.parqam.BaseJsParam;

/* JADX INFO: loaded from: classes8.dex */
class n implements JsEvent {
    private final com.yy.appbase.web.b a;

    class a implements Runnable {
        final /* synthetic */ String a;
        final /* synthetic */ IJsEventCallback b;
        final /* synthetic */ n c;

        a(n r1, String r2, IJsEventCallback r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // java.lang.Runnable
        public void run() {
            n.a(this.c, this.a, this.b);
        }
    }

    static class b {

        @SerializedName("gameId")
        String a;

        @SerializedName("gameModel")
        int b;

        @SerializedName("activityId")
        String c;

        b() {
            this.a = "";
            this.c = "";
        }
    }

    n(@NonNull com.yy.appbase.web.b r1) {
        this.a = r1;
    }

    static /* synthetic */ void a(n r0, String r1, IJsEventCallback r2) {
        r0.b(r1, r2);
    }

    private void b(@NonNull String r4, @Nullable IJsEventCallback r5) {
        b r6 = (b) com.yy.base.utils.json.a.j(r4, b.class);
        if (r6 == null) goto L13;
        GameInfo r0 = ((com.yy.hiyo.game.service.i) this.a.getService().U(com.yy.hiyo.game.service.i.class)).getGameInfoByGid(r6.a);
        if (r0 != null) goto L9;
        c(r5, r6.a, r6.c, 3);
        return;
    L9:
        if (((IGameService) this.a.getService().U(IGameService.class)).ry(r0) == false) goto L11;
        String r1 = r6.a;
        String r7 = r6.c;
        int r2 = 1;
    L12:
        c(r5, r1, r7, r2);
        return;
    L11:
        r1 = r6.a;
        r7 = r6.c;
        r2 = 2;
        goto L12
    L13:
        if (r5 == null) goto L17;
        r5.callJs(BaseJsParam.errorParam(0, "paramJson is illegal"));
        return;
    }

    private void c(@Nullable IJsEventCallback r3, String r4, String r5, int r6) {
        if (r3 == null) goto L12;
        BaseJsParam.DataBuilder r7 = BaseJsParam.builder().put("gameId", r4).put("result", Integer.valueOf(r6));
        boolean r0 = true;
        if (1 == r6) goto L7;
        r0 = false;
    L7:
        BaseJsParam.DataBuilder r8 = r7.put("gameInstalled", Boolean.valueOf(r0));
        if (TextUtils.isEmpty(r5) == true) goto L10;
        r8.put("activityId", r5);
    L10:
        r3.callJs(r8.build());
        return;
    }

    @Override // com.yy.webservice.event.JsEvent
    public void jsCall(@NonNull IWebBusinessHandler r3, @NonNull String r4, @Nullable IJsEventCallback r5) {
        if (TextUtils.isEmpty(r4) == false) goto L8;
        com.yy.base.logger.m.d("GameIsInstallJsEvent", "param is empty", new Object[0]);
        if (r5 == null) goto L10;
        r5.callJs(BaseJsParam.errorParam(0, "paramJson is null"));
        return;
    L10:
        return;
    L8:
        com.yy.base.taskexecutor.u.q(new a(this, r4, r5));
    }

    @Override // com.yy.webservice.event.JsEvent
    @NonNull
    public JsMethod method() {
        return com.yy.appbase.web.c.k;
    }
}
