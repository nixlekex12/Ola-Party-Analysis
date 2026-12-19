package com.yy.hiyo.login;

import com.hiyo.grace.v1;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.inmobi.commons.core.configs.AdConfig;
import com.yy.appbase.envsetting.uriprovider.UriProvider;
import com.yy.appbase.http.BaseResponseBean;
import com.yy.appbase.http.HttpUtil;
import com.yy.appbase.http.INetOriginRespStringCallback;
import com.yy.appbase.http.INetRespCallback;
import com.yy.appbase.service.model.NetCheckUpload;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes8.dex */
public class i {
    private static i a;

    class a implements INetRespCallback<NetCheckUpload> {
        final /* synthetic */ INetRespCallback a;
        final /* synthetic */ i b;

        a(i r1, INetRespCallback r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.appbase.http.INetRespCallback
        public /* synthetic */ long getCacheEffectiveTime() {
            return com.yy.appbase.http.f.a(this);
        }

        @Override // com.yy.appbase.http.INetRespCallback
        public /* synthetic */ v1 getRetryStrategy() {
            return com.yy.appbase.http.f.b(this);
        }

        @Override // com.yy.appbase.http.INetRespCallback
        public boolean needToken() {
            return false;
        }

        @Override // com.yy.appbase.http.INetRespCallback
        public void onError(com.hiyo.grace.g r4, Exception r5, int r6) {
            com.yy.base.logger.m.l("LoginApi", "uploadFacebookFriends err:" + r5.getMessage(), new Object[0]);
            INetRespCallback r0 = this.a;
            if (r0 == null) goto L6;
            r0.onError(r4, r5, r6);
            return;
        }

        @Override // com.yy.appbase.http.INetRespCallback
        public void onResponse(String r4, BaseResponseBean<NetCheckUpload> r5, int r6) {
            com.yy.base.logger.m.l("LoginApi", "uploadFacebookFriends resp:" + r4, new Object[0]);
            INetRespCallback r0 = this.a;
            if (r0 == null) goto L6;
            r0.onResponse(r4, r5, r6);
            return;
        }
    }

    class b implements INetRespCallback<NetCheckUpload> {
        final /* synthetic */ INetRespCallback a;
        final /* synthetic */ i b;

        b(i r1, INetRespCallback r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.appbase.http.INetRespCallback
        public /* synthetic */ long getCacheEffectiveTime() {
            return com.yy.appbase.http.f.a(this);
        }

        @Override // com.yy.appbase.http.INetRespCallback
        public /* synthetic */ v1 getRetryStrategy() {
            return com.yy.appbase.http.f.b(this);
        }

        @Override // com.yy.appbase.http.INetRespCallback
        public boolean needToken() {
            return false;
        }

        @Override // com.yy.appbase.http.INetRespCallback
        public void onError(com.hiyo.grace.g r4, Exception r5, int r6) {
            com.yy.base.logger.m.l("LoginApi", "checkUpload err:" + r5.getMessage(), new Object[0]);
            INetRespCallback r0 = this.a;
            if (r0 == null) goto L6;
            r0.onError(r4, r5, r6);
            return;
        }

        @Override // com.yy.appbase.http.INetRespCallback
        public void onResponse(String r4, BaseResponseBean<NetCheckUpload> r5, int r6) {
            com.yy.base.logger.m.l("LoginApi", "checkUpload resp:" + r4, new Object[0]);
            INetRespCallback r0 = this.a;
            if (r0 == null) goto L6;
            r0.onResponse(r4, r5, r6);
            return;
        }
    }

    class c implements INetOriginRespStringCallback {
        final /* synthetic */ i a;

        c(i r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.http.INetRespCallback
        public /* synthetic */ long getCacheEffectiveTime() {
            return com.yy.appbase.http.f.a(this);
        }

        @Override // com.yy.appbase.http.INetRespCallback
        public /* synthetic */ v1 getRetryStrategy() {
            return com.yy.appbase.http.f.b(this);
        }

        @Override // com.yy.appbase.http.INetRespCallback
        public boolean needToken() {
            return false;
        }

        @Override // com.yy.appbase.http.INetRespCallback
        public void onError(com.hiyo.grace.g r1, Exception r2, int r3) {
            com.yy.base.logger.m.o();
        }

        @Override // com.yy.appbase.http.INetRespCallback
        public void onResponse(String r1, BaseResponseBean<String> r2, int r3) {
            if (com.yy.base.g.f == false) goto L6;
            com.yy.base.logger.m.l("LoginApi", "sendRegisterPushMsg =" + r1, new Object[0]);
            return;
        }
    }

    static {
        a = new i();
    }

    public i() {
    }

    public static /* synthetic */ void a(i r0, Map r1, com.google.gson.m r2, String r3, INetRespCallback r4) {
        r0.f(r1, r2, r3, r4);
    }

    private void b(INetRespCallback r3, String r4) {
        HttpUtil.httpReq(UriProvider.s0() + r4, null, 1, new b(this, r3));
    }

    public static i e() {
        return a;
    }

    private /* synthetic */ void f(Map r2, com.google.gson.m r3, String r4, INetRespCallback r5) {
        r2.put(RemoteMessageConst.DATA, r3.toString());
        HttpUtil.httpReq(UriProvider.s0() + r4, r2, 2, new a(this, r5));
    }

    private void h(String r4) {
        if (com.yy.base.g.f == false) goto L5;
        com.yy.base.logger.m.l("LoginApi", "sendRegisterPushMsg url=" + r4, new Object[0]);
    L5:
        HttpUtil.httpReq(r4, null, 2, new c(this));
    }

    private void k(ArrayList<com.yy.socialplatformbase.data.f> r7, final INetRespCallback r8, final String r9, String r10) {
        if (r7 != null) goto L4;
        return;
    L4:
        if (r7.isEmpty() == false) goto L6;
        return;
    L6:
        if (r7.size() <= 5000) goto L8;
        r7 = (ArrayList) r7.subList(0, AdConfig.DEFAULT_AD_QUALITY_RETRY_INTERVAL);
    L8:
        final com.google.gson.m r3 = new com.google.gson.m();
        com.google.gson.h r0 = new com.google.gson.h();
        r3.l("list", r0);
        Iterator<com.yy.socialplatformbase.data.f> r11 = r7.iterator();
    L10:
        if (r11.hasNext() == false) goto L12;
        com.yy.socialplatformbase.data.f r1 = r11.next();
        com.google.gson.m r2 = new com.google.gson.m();
        r2.o(r10, r1.c());
        r2.o("nick", r1.b());
        r0.l(r2);
        goto L10
    L12:
        final HashMap r4 = new HashMap();
        com.yy.base.taskexecutor.u.q(new h(this, r4, r3, r9, r8));
    }

    public void c(INetRespCallback<NetCheckUpload> r2) {
        b(r2, "/addrlist/fb_check");
    }

    public void d(INetRespCallback<NetCheckUpload> r2) {
        b(r2, "/addrlist/zalo_check");
    }

    public void g() {
        h(UriProvider.s0() + "/addrlist/fb_push");
    }

    public void i() {
        h(UriProvider.s0() + "/addrlist/zalo_push");
    }

    public void j(ArrayList<com.yy.socialplatformbase.data.f> r3, INetRespCallback<?> r4) {
        k(r3, r4, "/addrlist/fb_upload", "fid");
    }

    public void l(ArrayList<com.yy.socialplatformbase.data.f> r3, INetRespCallback r4) {
        k(r3, r4, "/addrlist/zalo_upload", "zid");
    }
}
