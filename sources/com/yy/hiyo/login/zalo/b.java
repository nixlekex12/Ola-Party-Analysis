package com.yy.hiyo.login.zalo;

import android.util.SparseArray;
import com.hiyo.grace.v1;
import com.yy.appbase.http.BaseResponseBean;
import com.yy.appbase.http.INetRespCallback;
import com.yy.appbase.service.model.NetCheckUpload;
import com.yy.base.logger.m;
import com.yy.base.utils.d1;
import com.yy.base.utils.p1;
import com.yy.hiyo.login.account.AccountInfo;
import com.yy.hiyo.login.i;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes8.dex */
public class b {

    class a implements INetRespCallback<NetCheckUpload> {
        a() {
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
        public /* synthetic */ boolean needToken() {
            return com.yy.appbase.http.f.c(this);
        }

        @Override // com.yy.appbase.http.INetRespCallback
        public void onError(com.hiyo.grace.g r1, Exception r2, int r3) {
        }

        @Override // com.yy.appbase.http.INetRespCallback
        public void onResponse(String r4, BaseResponseBean<NetCheckUpload> r5, int r6) {
            boolean r7 = false;
            m.l("ZaloBind", "checkUploadFriendList response = " + r4, new Object[0]);
            if (r5 == null) goto L13;
            NetCheckUpload r8 = r5.data;
            if (r8 != null) goto L7;
            return;
        L7:
            if (r8.need == true) goto L9;
            return;
        L9:
            if (r8.version > 0) goto L11;
            r7 = true;
        L11:
            b.a(r7);
            return;
        }
    }

    /* JADX INFO: renamed from: com.yy.hiyo.login.zalo.b$b, reason: collision with other inner class name */
    class C2072b implements com.yy.socialplatformbase.callback.g {
        final /* synthetic */ boolean a;

        /* JADX INFO: renamed from: com.yy.hiyo.login.zalo.b$b$a */
        class a implements INetRespCallback {
            final /* synthetic */ C2072b a;

            a(C2072b r1) {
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
            public /* synthetic */ boolean needToken() {
                return com.yy.appbase.http.f.c(this);
            }

            @Override // com.yy.appbase.http.INetRespCallback
            public void onError(com.hiyo.grace.g r1, Exception r2, int r3) {
            }

            @Override // com.yy.appbase.http.INetRespCallback
            public void onResponse(String r1, BaseResponseBean r2, int r3) {
                m.l("ZaloBind", "uploadZaloFriendList response = " + r1, new Object[0]);
                if (this.a.a == false) goto L6;
                i.e().i();
                return;
            }
        }

        C2072b(boolean r1) {
            this.a = r1;
        }

        @Override // com.yy.socialplatformbase.callback.g
        public void a(int r1, Exception r2) {
        }

        @Override // com.yy.socialplatformbase.callback.g
        public void b(ArrayList<com.yy.socialplatformbase.data.f> r4) {
            m.l("ZaloBind", "uploadZaloFriendList list = " + r4, new Object[0]);
            i.e().l(r4, new a(this));
        }
    }

    class c implements com.yy.hiyo.login.request.b {
        final /* synthetic */ AccountInfo a;
        final /* synthetic */ long b;
        final /* synthetic */ com.yy.hiyo.login.base.i c;

        c(AccountInfo r1, long r2, com.yy.hiyo.login.base.i r4) {
            this.a = r1;
            this.b = r2;
            this.c = r4;
        }

        @Override // com.yy.hiyo.login.request.b
        public void a(String r4, Throwable r5) {
            Object[] r0 = new Object[2];
            r0[0] = r4;
            if (r5 == null) goto L5;
            String r1 = r5.toString();
        L6:
            r0[1] = r1;
            m.d("ZaloBind", "get bind statu errored:%s %s", r0);
            com.yy.hiyo.login.base.i r2 = this.c;
            if (r2 == null) goto L10;
            r2.a(p1.N(r4), r5);
            return;
        L10:
            return;
        L5:
            r1 = "";
            goto L6
        }

        @Override // com.yy.hiyo.login.request.b
        public void b(SparseArray<String> r7) {
            m.l("ZaloBind", "getZaloBindStatu queryThirdParty onSuccess thirdPartyUserId = " + r7, new Object[0]);
            d1.u("key_zalo_has_check_bind" + this.a.uuid, true);
            if (r7 == null) goto L14;
            String r8 = r7.get(9);
            if (p1.G(r8) == false) goto L10;
            b.g(this.b, r8);
            com.yy.hiyo.login.base.i r0 = this.c;
            if (r0 == null) goto L9;
            r0.b(true, r8);
        L9:
            m.l("ZaloBind", "has binded! ", new Object[0]);
            return;
        L10:
            com.yy.hiyo.login.base.i r9 = this.c;
            if (r9 == null) goto L13;
            r9.b(false, "");
        L13:
            m.l("ZaloBind", "has not binded! ", new Object[0]);
            return;
        L14:
            com.yy.hiyo.login.base.i r10 = this.c;
            if (r10 == null) goto L20;
            r10.a(-1, new RuntimeException(""));
            m.d("ZaloBind", "get bind statu errored empty!", new Object[0]);
            return;
        }
    }

    static /* synthetic */ void a(boolean r0) {
        h(r0);
    }

    public static void b(ZaloLoginController r1, com.yy.hiyo.login.zalo.a r2) {
        if (f() == false) goto L7;
        if (r2 == null) goto L7;
        r2.b(com.yy.hiyo.login.account.m.q().n());
        return;
    L7:
        r1.aP(r2);
    }

    public static void c() {
        i.e().d(new a());
    }

    public static boolean d(com.yy.hiyo.login.base.i r10) {
        m.l("ZaloBind", "getZaloBindStatu start", new Object[0]);
        if (f() == false) goto L8;
        m.l("ZaloBind", "binded zalo Login!", new Object[0]);
        if (r10 == null) goto L7;
        r10.b(true, "");
    L7:
        return true;
    L8:
        AccountInfo r1 = com.yy.hiyo.login.account.m.q().n();
        if (r1 != null) goto L11;
    L13:
        boolean r5 = false;
    L14:
        m.l("ZaloBind", "getZaloBindStatu result = " + r5, new Object[0]);
        if (r5 == true) goto L18;
        if (r1 == null) goto L18;
        com.yy.hiyo.login.request.e.a().b(r1, new c(r1, r1.uuid, r10));
    L21:
        return r5;
    L18:
        m.l("ZaloBind", "has binded!", new Object[0]);
        if (r10 == null) goto L21;
        r10.b(true, "");
        goto L21
    L11:
        if (r1.uuid <= (-1)) goto L13;
        r5 = d1.g("key_zalo_accout_bind_" + r1.uuid, false);
        goto L14
    }

    public static boolean e() {
        AccountInfo r0 = com.yy.hiyo.login.account.m.q().n();
        if (r0 != null) goto L5;
        return false;
    L5:
        if (d1.g("key_zalo_accout_bind_" + r0.uuid, false) == false) goto L9;
        return true;
    L9:
        return false;
    }

    public static boolean f() {
        AccountInfo r0 = com.yy.hiyo.login.account.m.q().n();
        if (r0 != null) goto L5;
    L7:
        return false;
    L5:
        if (r0.loginType != 7) goto L7;
        return true;
    }

    public static void g(long r2, String r4) {
        d1.u("key_zalo_accout_bind_" + r2, true);
        d1.y("key_zalo_accout_bind_id" + r2, r4);
    }

    private static void h(boolean r2) {
        com.yy.socialplatformbase.a r0 = com.yy.socialplatformbase.c.c().d(9);
        if (r0 == null) goto L6;
        r0.d(new C2072b(r2));
        return;
    }
}
