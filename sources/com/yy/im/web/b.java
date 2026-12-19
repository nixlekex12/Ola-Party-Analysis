package com.yy.im.web;

import android.text.TextUtils;
import android.util.Pair;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.gson.annotations.SerializedName;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.data.ImMessageDBBean;
import com.yy.appbase.data.f;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.g0;
import com.yy.appbase.unifyconfig.config.m6;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.r;
import com.yy.hiyo.channel.base.bean.plugins.ChannelPluginData;
import com.yy.hiyo.channel.base.l;
import com.yy.hiyo.im.base.s;
import com.yy.hiyo.im.n;
import com.yy.webservice.client.IWebBusinessHandler;
import com.yy.webservice.event.IJsEventCallback;
import com.yy.webservice.event.JsEvent;
import com.yy.webservice.event.JsMethod;
import com.yy.webservice.event.parqam.BaseJsParam;
import ikxd.msg.MsgInnerType;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes9.dex */
public class b implements JsEvent {
    private final com.yy.appbase.web.b a;

    class a implements Runnable {
        final /* synthetic */ String a;
        final /* synthetic */ IJsEventCallback b;
        final /* synthetic */ b c;

        a(b r1, String r2, IJsEventCallback r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // java.lang.Runnable
        public void run() {
            b.a(this.c, this.a, this.b);
        }
    }

    /* JADX INFO: renamed from: com.yy.im.web.b$b, reason: collision with other inner class name */
    class C2639b implements com.yy.hiyo.im.base.d<s> {
        final /* synthetic */ IJsEventCallback a;
        final /* synthetic */ b b;

        C2639b(b r1, IJsEventCallback r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.hiyo.im.base.d
        public void a(long r6, String r8) {
            m.d("SendImMsgJsEvent", "sendMsgAsync onFailed code: %d, reason: %s", new Object[]{Long.valueOf(r6), r8});
            b.b(this.b, this.a, 0, "send msg fail, code: " + r6 + " , reason: " + r8);
        }

        @Override // com.yy.hiyo.im.base.d
        public /* bridge */ /* synthetic */ void b(s r1) {
            c(r1);
        }

        public void c(s r4) {
            m.l("SendImMsgJsEvent", "sendMsgAsync onSucceed message: %s", new Object[]{r4});
            if (r4 != null) goto L5;
            return;
        L5:
            if (this.a == null) goto L9;
            this.a.callJs(BaseJsParam.dataParam(f.e().f("send_time", Long.valueOf(r4.c)).a()));
            return;
        }
    }

    private static class c {

        @SerializedName("fromUid")
        long a;

        @SerializedName("toUid")
        long b;

        @SerializedName(RemoteMessageConst.MessageBody.MSG)
        String c;

        @SerializedName("msgType")
        long d;

        @SerializedName("msgInnertype")
        long e;

        @SerializedName("pushTitle")
        String f;

        @SerializedName("pushContent")
        String g;

        @SerializedName("pushPayload")
        String h;

        @SerializedName("nopush")
        boolean i;

        @SerializedName("extend")
        String j;

        @SerializedName("showInSender")
        boolean k;

        private c() {
            this.f = "";
            this.g = "";
            this.h = "";
            this.k = true;
        }
    }

    public b(@NonNull com.yy.appbase.web.b r1) {
        this.a = r1;
    }

    static /* synthetic */ void a(b r0, String r1, IJsEventCallback r2) {
        r0.e(r1, r2);
    }

    static /* synthetic */ void b(b r0, IJsEventCallback r1, int r2, String r3) {
        r0.d(r1, r2, r3);
    }

    private static void c(c r6) {
        JSONObject r1 = new JSONObject(r6.c);     // Catch: Exception -> L8
        JSONObject r2 = r1.optJSONObject("vchat");     // Catch: Exception -> L8
        String r3 = r2.optString("roomid");     // Catch: Exception -> L8
        ChannelPluginData r4 = ((l) ServiceManagerProxy.getService(l.class)).tm(r3).R2().yf();     // Catch: Exception -> L8
        r2.put("isPaidLive", r4.isPaidLive());     // Catch: Exception -> L8
        if (r.e(r2.optString("gid")) == false) goto L6;
        r2.put("gid", r4.getPluginId());     // Catch: Exception -> L8
    L6:
        r6.c = r1.toString();     // Catch: Exception -> L8
        return;
    L8:
        e = move-exception;
        m.c("SendImMsgJsEvent", "addPaidLiveInfo error", e, new Object[0]);
    }

    private void d(@Nullable IJsEventCallback r1, int r2, String r3) {
        if (r1 == null) goto L5;
        r1.callJs(BaseJsParam.errorParam(r2, r3));
        return;
    }

    private void e(@NonNull String r18, @Nullable IJsEventCallback r19) {
        c r5 = (c) com.yy.base.utils.json.a.j(r18, c.class);     // Catch: Exception -> L49
        c(r5);
        if (r5 == null) goto L47;
        long r6 = r5.a;
        if (r6 > 0) goto L9;
        r6 = com.yy.appbase.account.b.n();
    L9:
        com.yy.hiyo.im.base.m.b r4 = com.yy.hiyo.im.base.m.o().p(r6).A(r5.b).s(r5.d).q(r5.e).r(r5.c).w(r5.f).u(r5.g).v(r5.h).t(r5.i);
        String r8 = r5.j;
        if (r8 == null) goto L12;
        r4.x("jsExtend", r8);
    L12:
        Pair<com.yy.hiyo.im.base.m, ImMessageDBBean> r9 = null;
        if (r5.e != MsgInnerType.kMsgInnerIMTxtPic.getValue()) goto L16;
        r9 = n.a.n(r4.o());
    L41:
        C2639b r0 = new C2639b(this, r19);
        if (ServiceManagerProxy.d() == null) goto L56;
        com.yy.hiyo.im.l r2 = ((com.yy.hiyo.im.r) ServiceManagerProxy.d().U(com.yy.hiyo.im.r.class)).wx();
        com.yy.hiyo.im.base.m r3 = r4.o();
        if (r9 == null) goto L46;
        r2.c(r3, (ImMessageDBBean) r9.second, r0);
        return;
    L46:
        r2.a(r3, r0);
        return;
    L56:
        return;
    L16:
        if (r5.e != MsgInnerType.kMsgInnerBigEmoji.getValue()) goto L19;
        r9 = n.a.g(r5.b, "");
        goto L41
    L19:
        if (r5.e != MsgInnerType.kMsginnerShareSmallCard.getValue()) goto L26;
        if (r6 != com.yy.appbase.account.b.n()) goto L41;
        if (m6.b.a() == false) goto L41;
        r9 = n.a.l(r4.o());
        goto L41
    L26:
        if (r5.e != MsgInnerType.kMsgInnerTxt.getValue()) goto L41;
        if (r6 != com.yy.appbase.account.b.n()) goto L41;
        if (r5.k == false) goto L41;
        if (ServiceManagerProxy.d() == null) goto L41;
        UserInfoKS r7 = ((g0) ServiceManagerProxy.d().U(g0.class)).u3(r5.b);
        JSONObject r10 = com.yy.base.utils.json.a.f(r5.c).optJSONObject("txt");     // Catch: JSONException -> L38
        if (r10 == null) goto L41;
        r9 = n.a.J(r10.optString("txt"), r5.b, r7.avatar, r7.nick, null, false);     // Catch: JSONException -> L38
    L38:
        e = move-exception;
        throw new RuntimeException(e);
    L47:
        d(r19, 0, "paramJson is illegal");
        return;
    L49:
        e = move-exception;
        m.c("SendImMsgJsEvent", "param is illegal", e, new Object[0]);
        d(r19, 0, "paramJson is illegal errorMsg: " + e.getMessage());
    }

    @Override // com.yy.webservice.event.JsEvent
    public void jsCall(@NonNull IWebBusinessHandler r3, @NonNull String r4, @Nullable IJsEventCallback r5) {
        m.o();
        if (TextUtils.isEmpty(r4) == false) goto L6;
        m.d("SendImMsgJsEvent", "param is empty", new Object[0]);
        d(r5, 0, "paramJson is null");
        return;
    L6:
        u.q(new a(this, r4, r5));
    }

    @Override // com.yy.webservice.event.JsEvent
    @NonNull
    public JsMethod method() {
        return com.yy.appbase.web.f.e;
    }
}
