package com.yy.hiyo.channel.module.js.event;

import android.os.Message;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.utils.ToastUtils;
import com.yy.hiyo.channel.base.bean.ChannelDetailInfo;
import com.yy.hiyo.channel.base.service.d1;
import com.yy.webservice.client.IWebBusinessHandler;
import com.yy.webservice.event.IJsEventCallback;
import com.yy.webservice.event.JsEvent;
import com.yy.webservice.event.JsMethod;
import com.yy.webservice.event.parqam.BaseJsParam;
import org.json.JSONException;

/* JADX INFO: loaded from: classes7.dex */
public class h0 implements JsEvent {

    class a implements Runnable {
        final /* synthetic */ String a;
        final /* synthetic */ IJsEventCallback b;
        final /* synthetic */ h0 c;

        a(h0 r1, String r2, IJsEventCallback r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // java.lang.Runnable
        public void run() {
            h0.a(this.c, this.a, this.b);
        }
    }

    class b implements com.yy.hiyo.channel.base.service.y.c {
        final /* synthetic */ String a;
        final /* synthetic */ IJsEventCallback b;
        final /* synthetic */ h0 c;

        class a implements d1.f {
            final /* synthetic */ ChannelDetailInfo a;
            final /* synthetic */ b b;

            a(b r1, ChannelDetailInfo r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // com.yy.hiyo.channel.base.service.d1.f
            public void a(String r2, int r3, String r4, Exception r5) {
                com.yy.base.logger.m.d("OpenMyFamilyJsEvent", "getRoleService error : " + r3 + ", msg: " + r4 + ", channelId: " + r2, new Object[0]);
                ToastUtils.l(com.yy.base.g.b, R.string.get_my_family_failed);
            }

            @Override // com.yy.hiyo.channel.base.service.d1.f
            public void onSuccess(String r2, int r3) {
                Message r4 = Message.obtain();
                r4.what = com.yy.appbase.a.d.s;
                r4.obj = this.a;
                r4.arg1 = r3;
                r4.arg2 = 1;
                com.yy.framework.core.v.r().v(r4);
                if (this.b.b == null) goto L6;
                BaseJsParam r5 = BaseJsParam.codeParam(1, "go to profile success");
                this.b.b.callJs(r5);
                return;
            }
        }

        b(h0 r1, String r2, IJsEventCallback r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // com.yy.hiyo.channel.base.service.y.c
        public void a(String r2, int r3, String r4, Exception r5) {
            com.yy.base.logger.m.d("OpenMyFamilyJsEvent", "getChannelDetailInfo error : " + r3 + ", msg: " + r4 + ", channelId: " + r2, new Object[0]);
            ToastUtils.l(com.yy.base.g.b, R.string.get_my_family_failed);
        }

        @Override // com.yy.hiyo.channel.base.service.y.c
        public void b(String r3, ChannelDetailInfo r4) {
            com.yy.base.logger.m.l("OpenMyFamilyJsEvent", "getChannelDetailInfo: " + r4.toString(), new Object[0]);
            ((com.yy.hiyo.channel.base.l) ServiceManagerProxy.d().U(com.yy.hiyo.channel.base.l.class)).tm(this.a).t3().wd(new a(this, r4));
        }
    }

    public h0() {
    }

    static /* synthetic */ void a(h0 r0, String r1, IJsEventCallback r2) {
        r0.b(r1, r2);
    }

    private void b(@NonNull String r5, @Nullable IJsEventCallback r6) {
        String r7 = com.yy.base.utils.json.a.f(r5).optString("gid");     // Catch: JSONException -> L9
        if (TextUtils.isEmpty(r7) == false) goto L7;
        if (r6 == null) goto L13;
        r6.callJs(BaseJsParam.errorParam(0, "paramJson is illegal"));     // Catch: JSONException -> L9
    L13:
        return;
    L7:
        ((com.yy.hiyo.channel.base.l) ServiceManagerProxy.d().U(com.yy.hiyo.channel.base.l.class)).tm(r7).x().zb(new b(this, r7, r6));     // Catch: JSONException -> L9
    L10:
        if (r6 == null) goto L17;
        r6.callJs(BaseJsParam.errorParam(0, "paramJson is illegal"));
        return;
    }

    @Override // com.yy.webservice.event.JsEvent
    public void jsCall(@NonNull IWebBusinessHandler r3, @NonNull String r4, @Nullable IJsEventCallback r5) {
        if (TextUtils.isEmpty(r4) == false) goto L8;
        com.yy.base.logger.m.d("OpenMyFamilyJsEvent", "param is empty", new Object[0]);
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
        return com.yy.appbase.web.d.c;
    }
}
