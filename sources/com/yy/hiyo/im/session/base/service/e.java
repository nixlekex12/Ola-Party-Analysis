package com.yy.hiyo.im.session.base.service;

import android.webkit.ValueCallback;
import com.hiyo.grace.g;
import com.hiyo.grace.v1;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.envsetting.uriprovider.UriProvider;
import com.yy.appbase.http.BaseResponseBean;
import com.yy.appbase.http.HttpUtil;
import com.yy.appbase.http.INetOriginRespStringCallback;
import com.yy.appbase.http.INetRespCallback;
import com.yy.appbase.http.f;
import com.yy.appbase.service.model.NetCheckUpload;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public class e {

    class a implements Runnable {
        final /* synthetic */ Map a;
        final /* synthetic */ JSONObject b;
        final /* synthetic */ INetRespCallback c;

        a(Map r1, JSONObject r2, INetRespCallback r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.a.put(RemoteMessageConst.DATA, this.b.toString());
            HttpUtil.httpReq(e.a("/ikxd_search/friend_list"), this.a, 1, this.c);
        }
    }

    class b implements INetRespCallback<NetCheckUpload> {
        final /* synthetic */ com.yy.appbase.service.callback.a a;

        class a implements Runnable {
            final /* synthetic */ String a;
            final /* synthetic */ b b;

            a(b r1, String r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // java.lang.Runnable
            public void run() {
                com.yy.appbase.service.callback.a r0 = this.b.a;
                if (r0 == null) goto L6;
                r0.onError(1, this.a);
                return;
            }
        }

        /* JADX INFO: renamed from: com.yy.hiyo.im.session.base.service.e$b$b, reason: collision with other inner class name */
        class RunnableC1949b implements Runnable {
            final /* synthetic */ BaseResponseBean a;
            final /* synthetic */ b b;

            RunnableC1949b(b r1, BaseResponseBean r2) {
                this.b = r1;
                this.a = r2;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.lang.Runnable
            public void run() {
                BaseResponseBean r0 = this.a;
                if (r0 != null) goto L5;
            L9:
                com.yy.appbase.service.callback.a r1 = this.b.a;
                if (r1 == null) goto L22;
                BaseResponseBean r2 = this.a;
                if (r2 == null) goto L14;
                int r3 = r2.code;
            L15:
                if (r2 == null) goto L17;
                String r4 = r2.message;
            L18:
                r1.onError(r3, r4);
                return;
            L17:
                r4 = "res is null";
                goto L18
            L14:
                r3 = 0;
                goto L15
            L22:
                return;
            L5:
                if (r0.isSuccess() == false) goto L9;
                com.yy.appbase.service.callback.a r5 = this.b.a;
                if (r5 == null) goto L20;
                r5.a((NetCheckUpload) this.a.data);
                return;
            }
        }

        b(com.yy.appbase.service.callback.a r1) {
            this.a = r1;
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
        public /* synthetic */ boolean needToken() {
            return f.c(this);
        }

        @Override // com.yy.appbase.http.INetRespCallback
        public void onError(g r2, Exception r3, int r4) {
            if (r3 == null) goto L4;
            String r5 = r3.getMessage();
        L5:
            m.l("ImRepository", "check upload contact err:" + r5, new Object[0]);
            u.W(new a(this, r5));
            return;
        L4:
            r5 = "on response error";
            goto L5
        }

        @Override // com.yy.appbase.http.INetRespCallback
        public void onResponse(String r2, BaseResponseBean<NetCheckUpload> r3, int r4) {
            m.l("ImRepository", "check upload contact resp:" + r2, new Object[0]);
            u.W(new RunnableC1949b(this, r3));
        }
    }

    class c implements INetOriginRespStringCallback {
        final /* synthetic */ ValueCallback a;

        c(ValueCallback r1) {
            this.a = r1;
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
        public /* synthetic */ boolean needToken() {
            return f.c(this);
        }

        @Override // com.yy.appbase.http.INetRespCallback
        public void onError(g r1, Exception r2, int r3) {
            ValueCallback r4 = this.a;
            if (r4 == null) goto L6;
            r4.onReceiveValue(Boolean.FALSE);
            return;
        }

        @Override // com.yy.appbase.http.INetRespCallback
        public void onResponse(String r1, BaseResponseBean<String> r2, int r3) {
            JSONObject r4 = com.yy.base.utils.json.a.f(r1);     // Catch: JSONException -> L4
        L6:
            boolean r5 = true;
            if (r4 != null) goto L9;
        L11:
            r5 = false;
        L12:
            ValueCallback r6 = this.a;
            if (r6 == null) goto L18;
            r6.onReceiveValue(Boolean.valueOf(r5));
            return;
        L18:
            return;
        L9:
            if (r4.optInt("code") != 1) goto L11;
        L4:
            e = move-exception;
            e.printStackTrace();
            r4 = null;
            goto L6
        }
    }

    static /* synthetic */ String a(String r0) {
        return c(r0);
    }

    public static void b(com.yy.appbase.service.callback.a r3) {
        HttpUtil.httpReq(d(), null, 1, new b(r3));
    }

    private static String c(String r2) {
        return UriProvider.s0() + r2;
    }

    private static String d() {
        return UriProvider.s0() + "/addrlist/check";
    }

    private static String e() {
        return UriProvider.s0() + "/addrlist/upload";
    }

    public static <T> void f(String r2, int r3, int r4, INetRespCallback<T> r5) {
        JSONObject r0 = com.yy.base.utils.json.a.e();
        r0.put("nick", r2);     // Catch: JSONException -> L5
        r0.put(RemoteMessageConst.FROM, r3);     // Catch: JSONException -> L5
        r0.put("size", r4);     // Catch: JSONException -> L5
    L7:
        u.q(new a(new HashMap(), r0, r5));
        return;
    L5:
        e = move-exception;
        e.printStackTrace();
        goto L7
    }

    public static void g(String r2, ValueCallback<Boolean> r3) {
        HashMap r0 = new HashMap();
        r0.put(RemoteMessageConst.DATA, r2);
        HttpUtil.httpReq(e(), r0, 2, new c(r3));
    }
}
