package com.yy.hiyo.user.profile;

import android.util.LruCache;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.envsetting.uriprovider.UriProvider;
import com.yy.appbase.http.BaseResponseBean;
import com.yy.appbase.http.HttpUtil;
import com.yy.appbase.http.INetOriginRespStringCallback;
import com.yy.appbase.http.INetRespCallback;
import com.yy.hiyo.user.profile.bean.InstagramPhotosBean;
import com.yy.hiyo.user.profile.instagram.InstagramMeidaBean;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes9.dex */
public class f {
    private static LruCache<Long, List<InstagramPhotosBean.InstagramPhotoItemBean>> b;
    List<InstagramPhotosBean.InstagramPhotoItemBean> a;

    class a implements INetRespCallback<InstagramPhotosBean> {
        final /* synthetic */ com.yy.appbase.service.callback.p a;
        final /* synthetic */ long b;
        final /* synthetic */ f c;

        a(f r1, com.yy.appbase.service.callback.p r2, long r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // com.yy.appbase.http.INetRespCallback
        public /* synthetic */ long getCacheEffectiveTime() {
            return com.yy.appbase.http.f.a(this);
        }

        @Override // com.yy.appbase.http.INetRespCallback
        public /* synthetic */ com.hiyo.grace.v1 getRetryStrategy() {
            return com.yy.appbase.http.f.b(this);
        }

        @Override // com.yy.appbase.http.INetRespCallback
        public /* synthetic */ boolean needToken() {
            return com.yy.appbase.http.f.c(this);
        }

        @Override // com.yy.appbase.http.INetRespCallback
        public void onError(com.hiyo.grace.g r1, Exception r2, int r3) {
            com.yy.base.logger.m.l("InstagramPhotoModel", "get Instagram photos err:" + r2.getMessage(), new Object[0]);
        }

        @Override // com.yy.appbase.http.INetRespCallback
        public void onResponse(String r3, BaseResponseBean<InstagramPhotosBean> r4, int r5) {
            com.yy.base.logger.m.l("InstagramPhotoModel", "get Instagram Photos resp:" + r3, new Object[0]);
            if (this.a == null) goto L14;
            InstagramPhotosBean r6 = r4.data;
            if (r6 == null) goto L12;
            List<InstagramPhotosBean.InstagramPhotoItemBean> r7 = r6.photos;
            if (r7 == null) goto L12;
            if (r7.isEmpty() == true) goto L12;
            f.a(this.c, this.b, r6.photos);
            f.b(this.c, r6.photos, this.a);
            return;
        L12:
            this.a.d(new ArrayList(), new ArrayList());
            return;
        }
    }

    class b implements INetOriginRespStringCallback {
        final /* synthetic */ com.yy.appbase.service.callback.q a;
        final /* synthetic */ f b;

        b(f r1, com.yy.appbase.service.callback.q r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.appbase.http.INetRespCallback
        public /* synthetic */ long getCacheEffectiveTime() {
            return com.yy.appbase.http.f.a(this);
        }

        @Override // com.yy.appbase.http.INetRespCallback
        public /* synthetic */ com.hiyo.grace.v1 getRetryStrategy() {
            return com.yy.appbase.http.f.b(this);
        }

        @Override // com.yy.appbase.http.INetRespCallback
        public /* synthetic */ boolean needToken() {
            return com.yy.appbase.http.f.c(this);
        }

        @Override // com.yy.appbase.http.INetRespCallback
        public void onError(com.hiyo.grace.g r1, Exception r2, int r3) {
            com.yy.base.logger.m.l("InstagramPhotoModel", "get Instagram bind status err:" + r2.getMessage(), new Object[0]);
        }

        @Override // com.yy.appbase.http.INetRespCallback
        public void onResponse(String r2, BaseResponseBean<String> r3, int r4) {
            com.yy.base.logger.m.l("InstagramPhotoModel", "get Instagram bind status resp:" + r2, new Object[0]);
            JSONObject r5 = com.yy.base.utils.json.a.f(r2).getJSONObject(RemoteMessageConst.DATA);     // Catch: JSONException -> L7
            boolean r6 = r5.getBoolean("is_bind");     // Catch: JSONException -> L7
            String r7 = r5.getString("nick");     // Catch: JSONException -> L7
            String r8 = r5.getString("token");     // Catch: JSONException -> L7
            com.yy.appbase.service.callback.q r0 = this.a;     // Catch: JSONException -> L7
            if (r0 == null) goto L12;
            r0.j(r8, r7, r6);     // Catch: JSONException -> L7
            return;
        L12:
            return;
        L7:
            e = move-exception;
            e.printStackTrace();
        }
    }

    class c implements Runnable {
        final /* synthetic */ List a;
        final /* synthetic */ INetRespCallback b;
        final /* synthetic */ f c;

        class a implements INetOriginRespStringCallback {
            final /* synthetic */ c a;

            a(c r1) {
                this.a = r1;
            }

            @Override // com.yy.appbase.http.INetRespCallback
            public /* synthetic */ long getCacheEffectiveTime() {
                return com.yy.appbase.http.f.a(this);
            }

            @Override // com.yy.appbase.http.INetRespCallback
            public /* synthetic */ com.hiyo.grace.v1 getRetryStrategy() {
                return com.yy.appbase.http.f.b(this);
            }

            @Override // com.yy.appbase.http.INetRespCallback
            public /* synthetic */ boolean needToken() {
                return com.yy.appbase.http.f.c(this);
            }

            @Override // com.yy.appbase.http.INetRespCallback
            public void onError(com.hiyo.grace.g r4, Exception r5, int r6) {
                com.yy.base.logger.m.l("InstagramPhotoModel", "Instagram bind err:" + r5.getMessage(), new Object[0]);
                INetRespCallback r0 = this.a.b;
                if (r0 == null) goto L6;
                r0.onError(r4, r5, r6);
                return;
            }

            @Override // com.yy.appbase.http.INetRespCallback
            public void onResponse(String r4, BaseResponseBean<String> r5, int r6) {
                com.yy.base.logger.m.l("InstagramPhotoModel", "Instagram bind resp:" + r4, new Object[0]);
                f.a(this.a.c, com.yy.appbase.account.b.n(), this.a.c.a);
                INetRespCallback r7 = this.a.b;
                if (r7 == null) goto L6;
                r7.onResponse(r4, null, r6);
                return;
            }
        }

        c(f r1, List r2, INetRespCallback r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // java.lang.Runnable
        public void run() {
            List r1 = this.a;
            if (r1.size() <= 50) goto L5;
            r1 = r1.subList(0, 50);
        L5:
            this.c.a = new ArrayList();
            com.google.gson.m r2 = new com.google.gson.m();
            com.google.gson.h r3 = new com.google.gson.h();
            r2.l("photos", r3);
            Iterator r4 = r1.iterator();
        L7:
            if (r4.hasNext() == false) goto L32;
            InstagramMeidaBean.InstagramMediaDataItem r5 = (InstagramMeidaBean.InstagramMediaDataItem) r4.next();
            if (r5 == null) goto L7;
            if (r5.images == null) goto L7;
            InstagramPhotosBean.InstagramPhotoItemBean r6 = new InstagramPhotosBean.InstagramPhotoItemBean();
            com.google.gson.m r7 = new com.google.gson.m();
            InstagramMeidaBean.InstagramMediaImage r8 = r5.images;
            if (r8 == null) goto L18;
            InstagramMeidaBean.InstagramMediaImageItem r9 = r8.lowResolution;
            if (r9 == null) goto L18;
            int r14 = r9.width;
            int r15 = r9.height;
            String r10 = r9.url;
            InstagramPhotosBean.InstagramPhotoItem r11 = new InstagramPhotosBean.InstagramPhotoItem();
            r11.height = r15;
            r11.width = r14;
            r11.url = r10;
            r6.low = r11;
            com.google.gson.m r12 = new com.google.gson.m();
            r12.n("width", Integer.valueOf(r14));
            r12.n("height", Integer.valueOf(r15));
            r12.o(RemoteMessageConst.Notification.URL, r10);
        L19:
            r7.l("low", r12);
            InstagramMeidaBean.InstagramMediaImage r13 = r5.images;
            if (r13 == null) goto L24;
            InstagramMeidaBean.InstagramMediaImageItem r16 = r13.standardResolution;
            if (r16 == null) goto L24;
            int r17 = r16.width;
            int r18 = r16.height;
            String r19 = r16.url;
            InstagramPhotosBean.InstagramPhotoItem r110 = new InstagramPhotosBean.InstagramPhotoItem();
            r110.height = r18;
            r110.width = r17;
            r110.url = r19;
            r6.standard = r110;
            com.google.gson.m r111 = new com.google.gson.m();
            r111.n("width", Integer.valueOf(r17));
            r111.n("height", Integer.valueOf(r18));
            r111.o(RemoteMessageConst.Notification.URL, r19);
            r7.l("standard", r111);
        L25:
            InstagramMeidaBean.InstagramMediaImage r20 = r5.images;
            if (r20 != null) goto L28;
        L30:
            com.google.gson.m r21 = new com.google.gson.m();
            r21.n("width", 0);
            r21.n("height", 0);
            r21.o(RemoteMessageConst.Notification.URL, "");
            r7.l("thumbnail", r21);
        L31:
            r3.l(r7);
            this.c.a.add(r6);
            r4 = r4;
            goto L7
        L28:
            if (r20.standardResolution == null) goto L30;
            InstagramMeidaBean.InstagramMediaImageItem r22 = r20.thumbnail;
            int r23 = r22.width;
            int r24 = r22.height;
            String r25 = r22.url;
            InstagramPhotosBean.InstagramPhotoItem r112 = new InstagramPhotosBean.InstagramPhotoItem();
            r112.height = r24;
            r112.width = r23;
            r112.url = r25;
            r6.thumbnail = r112;
            com.google.gson.m r113 = new com.google.gson.m();
            r113.n("width", Integer.valueOf(r23));
            r113.n("height", Integer.valueOf(r24));
            r113.o(RemoteMessageConst.Notification.URL, r25);
            r7.l("thumbnail", r113);
        L24:
            com.google.gson.m r26 = new com.google.gson.m();
            r26.n("width", 0);
            r26.n("height", 0);
            r26.o(RemoteMessageConst.Notification.URL, "");
            r7.l("standard", r26);
        L18:
            r12 = new com.google.gson.m();
            r12.n("width", 0);
            r12.n("height", 0);
            r12.o(RemoteMessageConst.Notification.URL, "");
            goto L19
        L32:
            HttpUtil.httpReqPostString(UriProvider.s0() + "/ualbum/ins_album/update", r2.toString(), null, new a(this));
        }
    }

    static {
        b = new LruCache(1000);
    }

    public f() {
    }

    static /* synthetic */ void a(f r0, long r1, List r3) {
        r0.h(r1, r3);
    }

    static /* synthetic */ void b(f r0, List r1, com.yy.appbase.service.callback.p r2) {
        r0.c(r1, r2);
    }

    private void c(List<InstagramPhotosBean.InstagramPhotoItemBean> r6, com.yy.appbase.service.callback.p r7) {
        ArrayList r0 = new ArrayList();
        ArrayList r1 = new ArrayList();
        int r2 = 0;
    L4:
        if (r2 >= r6.size()) goto L6;
        InstagramPhotosBean.InstagramPhotoItemBean r3 = r6.get(r2);
        r0.add(r3.thumbnail.url);
        r1.add(r3.standard.url);
        r2 = r2 + 1;
        goto L4
    L6:
        r7.d(r0, r1);
    }

    private List<InstagramPhotosBean.InstagramPhotoItemBean> e(long r2) {
        return b.get(Long.valueOf(r2));
    }

    private void h(long r2, List<InstagramPhotosBean.InstagramPhotoItemBean> r4) {
        if (r4 != null) goto L4;
        r4 = new ArrayList();
    L4:
        b.put(Long.valueOf(r2), r4);
    }

    public void d(long r2) {
        b.remove(Long.valueOf(r2));
    }

    public void f(com.yy.appbase.service.callback.q r4) {
        HttpUtil.httpReq(UriProvider.s0() + "/ualbum/ins_album/get_ins_status", null, 1, new b(this, r4));
    }

    public void g(long r5, com.yy.appbase.service.callback.p r7) {
        List<InstagramPhotosBean.InstagramPhotoItemBean> r0 = e(r5);
        if (r0 == null) goto L6;
        c(r0, r7);
        return;
    L6:
        com.google.gson.m r1 = new com.google.gson.m();
        r1.n("uid", Long.valueOf(r5));
        HashMap r2 = new HashMap();
        r2.put(RemoteMessageConst.DATA, r1.toString());
        HttpUtil.httpReq(UriProvider.s0() + "/ualbum/ins_album/get", r2, 1, new a(this, r7, r5));
    }

    public void i(List<InstagramMeidaBean.InstagramMediaDataItem> r2, INetRespCallback r3) {
        if (r2 != null) goto L4;
        return;
    L4:
        if (r2.isEmpty() == true) goto L8;
        com.yy.base.taskexecutor.u.q(new c(this, r2, r3));
        return;
    }
}
