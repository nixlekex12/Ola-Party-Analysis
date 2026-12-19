package com.yy.appbase.config;

import com.hiyo.grace.v1;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.envsetting.uriprovider.UriProvider;
import com.yy.appbase.http.BaseResponseBean;
import com.yy.appbase.http.HttpUtil;
import com.yy.appbase.http.INetRespOriginJsonParseCallback;
import com.yy.appbase.http.f;
import com.yy.appbase.service.i;
import com.yy.base.env.l;
import com.yy.base.g;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.DontProguardClass;
import com.yy.base.utils.p1;
import com.yy.framework.core.k;
import java.lang.reflect.Type;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class BossConfigService extends k implements i {

    @DontProguardClass
    private static class BossConfigBean<D> {
        public int code;
        public D data;
        public String message;

        private BossConfigBean() {
        }
    }

    @DontProguardClass
    public static abstract class ConfigCallback<R> {
        public ConfigCallback() {
        }

        public abstract void onError(Exception r1);

        public abstract void onSuccess(R r1);
    }

    class a implements INetRespOriginJsonParseCallback<Object> {
        final /* synthetic */ ConfigCallback a;
        final /* synthetic */ Type b;
        final /* synthetic */ String c;
        final /* synthetic */ BossConfigService d;

        a(BossConfigService r1, ConfigCallback r2, Type r3, String r4) {
            this.d = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
        }

        public static /* synthetic */ void a(ConfigCallback r0, Object r1) {
            c(r0, r1);
        }

        public static /* synthetic */ void b(String r0, Type r1, String r2, ConfigCallback r3, BaseResponseBean r4) {
            d(r0, r1, r2, r3, r4);
        }

        private static /* synthetic */ void c(ConfigCallback r0, Object r1) {
            r0.onSuccess(r1);
        }

        private static /* synthetic */ void d(String r5, Type r6, String r7, final ConfigCallback r8, BaseResponseBean r9) {
            JSONObject r2 = com.yy.base.utils.json.a.f(r5);     // Catch: JSONException -> L17
            if (r2.has(RemoteMessageConst.DATA) == false) goto L12;
            JSONObject r10 = r2.getJSONObject(RemoteMessageConst.DATA);     // Catch: JSONException -> L17
            if (r10.has("soundConfig") == false) goto L21;
            String r11 = r10.getJSONObject("soundConfig").getString("value");     // Catch: JSONException -> L17
            final Object r12 = com.yy.base.utils.json.a.l(r11, r6);     // Catch: JSONException -> L17
            if (g.f == false) goto L10;
            m.l("BossConfigService", "data = " + r12 + "  \ngetBossConfig key = " + r7 + "  value = " + r11, new Object[0]);     // Catch: JSONException -> L17
        L10:
            u.W(new b(r8, r12));     // Catch: JSONException -> L17
            return;
        L21:
            return;
        L12:
            if (r5 != null) goto L14;
            String r13 = p1.p("获取配置失败，key: %s", new Object[]{r7});     // Catch: JSONException -> L17
        L15:
            r8.onError(new Exception(r13));     // Catch: JSONException -> L17
            return;
        L14:
            r13 = r9.message;     // Catch: JSONException -> L17
        L17:
            e = move-exception;
            e.printStackTrace();
        }

        @Override // com.yy.appbase.http.INetRespCallback
        public /* synthetic */ long getCacheEffectiveTime() {
            return f.a(this);
        }

        @Override // com.yy.appbase.http.INetRespCallback
        public /* synthetic */ v1 getRetryStrategy() {
            return f.b(this);
        }

        @Override // com.yy.appbase.http.INetRespCallback
        public boolean needToken() {
            return false;
        }

        @Override // com.yy.appbase.http.INetRespCallback
        public void onError(com.hiyo.grace.g r2, Exception r3, int r4) {
            m.c("BossConfigService", "getBossConfig onError", r3, new Object[0]);
            ConfigCallback r5 = this.a;
            if (r5 == null) goto L6;
            r5.onError(r3);
            return;
        }

        @Override // com.yy.appbase.http.INetRespCallback
        public void onResponse(final String r9, final BaseResponseBean<Object> r10, int r11) {
            if (l.E() == false) goto L5;
            m.l("BossConfigService", "getBossConfig onResponse id: " + r11 + "  BaseResponseBean = " + r9, new Object[0]);
        L5:
            final ConfigCallback r6 = this.a;
            if (r6 != null) goto L8;
            return;
        L8:
            final Type r4 = this.b;
            final String r5 = this.c;
            u.q(new com.yy.appbase.config.a(r9, r4, r5, r6, r10));
        }
    }

    public BossConfigService(com.yy.framework.core.m r1) {
        super(r1);
    }

    private Map<String, String> uO() {
        HashMap r0 = new HashMap();
        r0.put("app", "olaparty");
        if (l.J() == false) goto L5;
        r0.put("X-Last-Config-App-Ver", l.t());
    L5:
        return r0;
    }

    @Override // com.yy.appbase.service.i
    public <T> void Em(String r5, Type r6, ConfigCallback<T> r7) {
        m.o();
        HashMap r0 = new HashMap();
        r0.put("key", r5);
        HttpUtil.httpReq(tO(), r0, 1, new a(this, r7, r6, r5), uO());
    }

    public String tO() {
        return UriProvider.v();
    }
}
