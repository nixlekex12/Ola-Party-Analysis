package com.yy.mobile.framework.revenuesdk.gift;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.yy.mobile.framework.revenuesdk.gift.callbackresult.GetPropsPartsResult;
import com.yy.mobile.framework.revenuesdk.gift.protocol.p;
import com.yy.mobile.framework.revenuesdk.gift.protocol.q;
import com.yy.mobile.framework.revenuesdk.gift.protocol.r;
import com.yy.mobile.framework.revenuesdk.gift.protocol.s;
import com.yy.mobile.framework.revenuesdk.gift.protocol.t;
import com.yy.mobile.framework.revenuesdk.gift.protocol.u;
import com.yy.mobile.framework.revenuesdk.gift.protocol.v;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes10.dex */
public class l implements IGiftService, com.yy.mobile.framework.revenuesdk.baseapi.data.b {
    private final int a;
    private final int b;
    private int c;
    private final Context d;
    private final Handler e;
    private final com.yy.mobile.framework.revenuesdk.baseapi.data.c f;
    private com.yy.mobile.framework.revenuesdk.gift.reporter.b g;
    private final n h;
    private final String i;
    private final List<m> j;

    public l(int r1, int r2, String r3, String r4, String r5, String r6, boolean r7, com.yy.mobile.framework.revenuesdk.baseapi.data.c r8, Context r9, com.yy.mobile.framework.revenuesdk.baseapi.reporter.b r10, com.yy.mobile.framework.revenuesdk.baseapi.config.a r11, String r12, @Nullable com.yy.mobile.framework.revenuesdk.baseapi.reporter.c r13) {
        this.e = new Handler(Looper.getMainLooper());
        this.j = new ArrayList();
        this.a = r1;
        this.b = r2;
        this.d = r9;
        this.g = new com.yy.mobile.framework.revenuesdk.gift.reporter.a(r10, r4, r3);
        this.f = r8;
        this.i = r12;
        GiftListControlV2 r14 = GiftListControlV2.a;
        this.h = r14;
        r14.e(r9, r8, r11, r1);
        if (r13 == null) goto L6;
        com.yy.mobile.framework.revenuesdk.gift.trace.a.a(r13);
        return;
    }

    public static /* synthetic */ void a(l r0, com.yy.mobile.framework.revenuesdk.gift.requestparam.g r1, o r2, boolean r3) {
        r0.f(r1, r2, r3);
    }

    public static /* synthetic */ void c(l r0, com.yy.mobile.framework.revenuesdk.gift.requestparam.f r1, o r2, boolean r3) {
        r0.g(r1, r2, r3);
    }

    @Nullable
    private com.yy.mobile.framework.revenuesdk.gift.bean.f e(int r8, int r9) {
        com.yy.mobile.framework.revenuesdk.gift.callbackresult.e r10 = this.h.c(r8, r9, 0, 0, this.i, Collections.singletonList(GiftListFrom.MEMORY));
        if (r10 != null) goto L5;
        return null;
    L5:
        return r10.a();
    }

    private /* synthetic */ void f(com.yy.mobile.framework.revenuesdk.gift.requestparam.g r3, o r4, boolean r5) {
        this.h.a(r3, r4, null, r5);
    }

    private /* synthetic */ void g(com.yy.mobile.framework.revenuesdk.gift.requestparam.f r3, o r4, boolean r5) {
        this.h.a(r3, null, r4, r5);
    }

    private void h(@NonNull com.yy.mobile.framework.revenuesdk.gift.protocol.d r4) {
        if (r4.e() == true) goto L6;
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.g("GiftServiceImpl", "onGetClientChannelMappingResponse fail: message = %s", new Object[]{r4.b()});
        c.c().f(r4.d(), r4.c(), r4.b());
        return;
    L6:
        c.c().g(r4.d(), r4.a());
    }

    private void i(com.yy.mobile.framework.revenuesdk.gift.protocol.e r5) {
        if (r5.i() != 1) goto L5;
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.f("GiftServiceImpl", "onGetGiftBagResponse success");
        com.yy.mobile.framework.revenuesdk.gift.callbackresult.b r0 = new com.yy.mobile.framework.revenuesdk.gift.callbackresult.b();
        r0.a = r5.d();
        r0.b = r5.f();
        r0.c = r5.h();
        r0.d = r5.e();
        r0.e = r5.a();
        r0.f = r5.c();
        r0.g = r5.b();
        c.c().g(r5.j(), r0);
        return;
    L5:
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.e("GiftServiceImpl", "onGetGiftBagResponse fail reason = %s", new Object[]{r5.g()});
        c.c().f(r5.j(), r5.i(), r5.g());
    }

    private void j(@NonNull com.yy.mobile.framework.revenuesdk.gift.protocol.k r4) {
        if (r4.e() == true) goto L6;
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.g("GiftServiceImpl", "onGetPropsPartsResponse fail: message = %s", new Object[]{r4.b()});
        c.c().f(r4.d(), r4.c(), r4.b());
        return;
    L6:
        c.c().g(r4.d(), r4.a());
    }

    private void k(com.yy.mobile.framework.revenuesdk.gift.protocol.n r4) {
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.g("GiftServiceImpl", "onGetUserCouponStoreResponse: uid = %d, appId = %d, result = %d, message = %s", new Object[]{Long.valueOf(r4.f()), Integer.valueOf(r4.a()), Integer.valueOf(r4.c()), r4.b()});
        if (r4.g() == false) goto L5;
        c.c().g(r4.e(), r4.d());
        return;
    L5:
        c.c().f(r4.e(), r4.c(), r4.b());
    }

    private void l(com.yy.mobile.framework.revenuesdk.gift.protocol.o r9) {
        com.yy.mobile.framework.revenuesdk.baseapi.reporter.a.c r0 = new com.yy.mobile.framework.revenuesdk.baseapi.reporter.a.c();
        r0.d = r9.e();
        if (r9.c() != 1) goto L15;
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.g("GiftServiceImpl", "onGetUserPropsResponse: uid = %d, appId = %d, usedChannel = %d", new Object[]{Long.valueOf(r9.e()), Integer.valueOf(r9.a()), Integer.valueOf(r9.f())});
        ArrayList r1 = new ArrayList();
        if (r9.g().b == null) goto L12;
        Iterator<com.yy.mobile.framework.revenuesdk.gift.bean.k.a> r3 = r9.g().b.iterator();
    L8:
        if (r3.hasNext() == false) goto L12;
        com.yy.mobile.framework.revenuesdk.gift.bean.k.a r4 = r3.next();
        com.yy.mobile.framework.revenuesdk.gift.bean.f r5 = e(r4.a, r9.f());
        if (r5 == null) goto L8;
        r1.add(new com.yy.mobile.framework.revenuesdk.gift.bean.g(r5, r4.b, r4.c));
    L12:
        com.yy.mobile.framework.revenuesdk.gift.callbackresult.g r6 = new com.yy.mobile.framework.revenuesdk.gift.callbackresult.g();
        r6.a = this.a;
        r6.b = this.b;
        r6.c = r1;
        c.c().g(r9.d(), r6);
        if (this.g == null) goto L25;
        r0.a = "36";
        r0.i = "拉取包裹礼物成功";
        StringBuilder r2 = new StringBuilder();
    L18:
        r2.append(r9.c());
        r2.append("");
        r0.b = r2.toString();
        r0.c = r9.b();
        this.g.a(r0);
        return;
    L25:
        return;
    L15:
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.e("GiftServiceImpl", "onGetUserPropsResponse fail reason = %s", new Object[]{r9.b()});
        c.c().f(r9.d(), r9.c(), r9.b());
        if (this.g == null) goto L26;
        r0.a = "37";
        r0.i = "拉取包裹礼物失败";
        r2 = new StringBuilder();
        goto L18
    }

    private void m(p r7) {
        if (r7.d() != 1) goto L5;
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.g("GiftServiceImpl", "onGetUserReceivePropsAmountResponse: uid = %d, appId = %d, usedChannel = %d", new Object[]{Long.valueOf(r7.f()), Integer.valueOf(r7.a()), Integer.valueOf(r7.g())});
        com.yy.mobile.framework.revenuesdk.gift.callbackresult.h r0 = new com.yy.mobile.framework.revenuesdk.gift.callbackresult.h();
        r0.a = this.a;
        r0.b = this.b;
        r0.c = r7.c();
        c.c().g(r7.e(), r0);
        return;
    L5:
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.e("GiftServiceImpl", "onGetUserReceivePropsAmountResponse fail reason = %s", new Object[]{r7.b()});
        c.c().f(r7.e(), r7.d(), r7.b());
    }

    private void n(@NonNull r r4) {
        if (r4.e() == true) goto L6;
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.g("GiftServiceImpl", "onPropsDynamicResourceResponse fail: message = %s", new Object[]{r4.b()});
        c.c().f(r4.d(), r4.c(), r4.b());
        return;
    L6:
        c.c().g(r4.d(), r4.a());
    }

    private void o(s r5) {
        if (r5.c() != 1) goto L5;
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.f("GiftServiceImpl", "onRankEntranceResponse success");
        c.c().g(r5.d(), new com.yy.mobile.framework.revenuesdk.gift.callbackresult.k(r5.b()));
        return;
    L5:
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.e("GiftServiceImpl", "onGetUserPropsResponse fail reason = %s", new Object[]{r5.a()});
        c.c().f(r5.d(), r5.c(), r5.a());
    }

    private void p(t r9) {
        com.yy.mobile.framework.revenuesdk.baseapi.reporter.a.c r0 = new com.yy.mobile.framework.revenuesdk.baseapi.reporter.a.c();
        r0.d = r9.k();
        String r1 = r9.j();
        int r2 = r9.g();
        String r3 = r9.e();
        com.yy.mobile.framework.revenuesdk.gift.bean.j r4 = new com.yy.mobile.framework.revenuesdk.gift.bean.j();
        r4.a = r9.f();
        r4.b = r9.c();
        r4.c = r9.a();
        r4.d = r9.h();
        r4.e = r9.i();
        r4.l = r9.d();
        r4.j = r9.b();
        if (r2 != 1) goto L5;
    L11:
        com.yy.mobile.framework.revenuesdk.gift.callbackresult.l r6 = new com.yy.mobile.framework.revenuesdk.gift.callbackresult.l();
        r6.a = this.a;
        r6.b = this.b;
        r6.c = r4;
        c.c().g(r1, r6);
        if (this.g == null) goto L16;
        r0.a = "32";
        r0.i = "赠送礼物给多个用户成功";
        r0.b = r2 + "";
        r0.c = r3;
        this.g.b(r0);
        String r5 = "202";
    L10:
        r0.a = r5;
        r0.i = "赠送礼物给多人成功";
        this.g.d(r0);
        return;
    L16:
        return;
    L5:
        if (r2 == (-10)) goto L11;
        c.c().f(r1, r2, r3);
        if (this.g == null) goto L14;
        r0.a = "33";
        r0.i = "赠送礼物给多个用户失败";
        r0.b = r2 + "";
        r0.c = r3;
        this.g.b(r0);
        r5 = "203";
        goto L10
    }

    private void q(u r9) {
        if (r9.e() != 1) goto L5;
        c.c().g(r9.f(), new com.yy.mobile.framework.revenuesdk.gift.callbackresult.m(r9.a(), r9.g(), r9.b(), r9.d()));
        return;
    L5:
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.e("GiftServiceImpl", "onToInfoResponse fail reason = %s", new Object[]{r9.c()});
        c.c().f(r9.f(), r9.e(), r9.c());
    }

    private void r(v r9) {
        com.yy.mobile.framework.revenuesdk.baseapi.reporter.a.c r0 = new com.yy.mobile.framework.revenuesdk.baseapi.reporter.a.c();
        r0.d = r9.p();
        String r1 = r9.o();
        int r2 = r9.l();
        String r3 = r9.f();
        com.yy.mobile.framework.revenuesdk.gift.bean.j r4 = new com.yy.mobile.framework.revenuesdk.gift.bean.j();
        r4.a = r9.g();
        r4.b = r9.d();
        r4.c = r9.a();
        r4.d = r9.m();
        r4.e = r9.n();
        r4.f = r9.k();
        r4.g = r9.j();
        r4.h = r9.i();
        r4.i = r9.h();
        r4.l = r9.e();
        r4.j = r9.c();
        r4.k = r9.b();
        if (r2 != 1) goto L5;
    L11:
        com.yy.mobile.framework.revenuesdk.gift.callbackresult.l r6 = new com.yy.mobile.framework.revenuesdk.gift.callbackresult.l();
        r6.a = this.a;
        r6.b = this.b;
        r6.c = r4;
        c.c().g(r1, r6);
        if (this.g == null) goto L16;
        r0.a = "30";
        r0.i = "赠送礼物给单个用户成功";
        r0.b = r2 + "";
        r0.c = r3;
        this.g.c(r0);
        String r5 = "200";
    L10:
        r0.a = r5;
        r0.i = "赠送礼物给个人成功";
        this.g.d(r0);
        return;
    L16:
        return;
    L5:
        if (r2 == (-10)) goto L11;
        c.c().f(r1, r2, r3);
        if (this.g == null) goto L14;
        r0.a = "31";
        r0.i = "赠送礼物给单个用户失败";
        r0.b = r2 + "";
        r0.c = r3;
        this.g.c(r0);
        r5 = "201";
        goto L10
    }

    private void s(String r8, com.yy.mobile.framework.revenuesdk.baseapi.protocolbase.a r9, ArrayList<Integer> r10, o r11) {
        if (this.f == null) goto L9;
        HashMap r5 = new HashMap();
        r5.put("pageid", com.yy.mobile.framework.revenuesdk.baseapi.reporter.trace.b.b.d());
        if (r11 == null) goto L7;
        c.c().h(r8, r11);
    L7:
        this.f.e(this.a, r8, r10, r5, r9.b());
        return;
    }

    @Override // com.yy.mobile.framework.revenuesdk.gift.IGiftService
    public void addGiftEventCallback(@NonNull m r2) {
        if (this.j.contains(r2) == true) goto L6;
        this.j.add(r2);
        return;
    }

    @Override // com.yy.mobile.framework.revenuesdk.baseapi.data.b
    public void b(int r10, com.yy.mobile.framework.revenuesdk.baseapi.protocolbase.c r11) {
        if (r11.d != 2010) goto L5;
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.g("GiftServiceImpl", "onResponseData: appId = %d, cmd = %d, result = %d, version = %d", new Object[]{Integer.valueOf(r10), Integer.valueOf(r11.d), Integer.valueOf(r11.c), Integer.valueOf(r11.f)});
    L6:
        int r0 = r11.d;
        if (r0 != 2001) goto L9;
        q(new u(r11.g));
        return;
    L9:
        if (r0 != 2012) goto L11;
        l(new com.yy.mobile.framework.revenuesdk.gift.protocol.o(r11.g));
        return;
    L11:
        if (r0 != 2042) goto L13;
        p(new t(r11.g));
        return;
    L13:
        if (r0 != 2086) goto L15;
        n(new r(r11.g));
        return;
    L15:
        if (r0 != 2006) goto L17;
        m(new p(r11.g));
        return;
    L17:
        if (r0 != 2007) goto L19;
    L30:
        r(new v(r11.g));
        return;
    L19:
        if (r0 == 2009) goto L30;
        if (r0 == 2010) goto L29;
        switch(r0) {
            case 2047: goto L28;
            case 2048: goto L27;
            case 2049: goto L26;
            default: goto L22;
        };
    L22:
        switch(r0) {
            case 2080: goto L25;
            case 2081: goto L29;
            case 2082: goto L29;
            case 2083: goto L24;
            default: goto L48;
        };
    L24:
        j(new com.yy.mobile.framework.revenuesdk.gift.protocol.k(r11.g));
        return;
    L25:
        h(new com.yy.mobile.framework.revenuesdk.gift.protocol.d(r11.g));
        return;
    L48:
        return;
    L26:
        i(new com.yy.mobile.framework.revenuesdk.gift.protocol.e(r11.g));
        return;
    L27:
        o(new s(r11.g));
        return;
    L28:
        k(new com.yy.mobile.framework.revenuesdk.gift.protocol.n(r11.g));
        return;
    L29:
        this.h.b(r10, r11);
        c.c().i(r11.h);
        return;
    L5:
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.g("GiftServiceImpl", "onResponseData: appId = %d, cmd = %d, result = %d, version = %d, jsonMsg = %s", new Object[]{Integer.valueOf(r10), Integer.valueOf(r11.d), Integer.valueOf(r11.c), Integer.valueOf(r11.f), r11.g});
        goto L6
    }

    @Override // com.yy.mobile.framework.revenuesdk.baseapi.data.b
    public void d(int r1, String r2, int r3, @NonNull com.yy.mobile.framework.revenuesdk.baseapi.data.j r4) {
        c.c().f(r2, r4.a(), r4.b());
    }

    @Override // com.yy.mobile.framework.revenuesdk.gift.IGiftService
    public void getClientChannelMapping(@NonNull com.yy.mobile.framework.revenuesdk.gift.requestparam.a r4, @NonNull o<com.yy.mobile.framework.revenuesdk.gift.callbackresult.a> r5) {
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.g("GiftServiceImpl", "getClientChannelMapping param = %s", new Object[]{r4.toString()});
        String r0 = com.yy.mobile.framework.revenuesdk.baseapi.utils.d.a();
        int r1 = r4.a();
        if (r1 != 0) goto L5;
        r1 = this.a;
    L5:
        s(r0, new com.yy.mobile.framework.revenuesdk.gift.protocol.c(r4, r1, r0), null, r5);
    }

    @Override // com.yy.mobile.framework.revenuesdk.gift.IGiftService
    public void getGiftBagInfo(@NonNull com.yy.mobile.framework.revenuesdk.gift.requestparam.b r2, @NonNull o<com.yy.mobile.framework.revenuesdk.gift.callbackresult.b> r3) {
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.g("GiftServiceImpl", "getGiftBagInfo: appId = %d, usedChannel = %d", new Object[]{Integer.valueOf(this.a), Integer.valueOf(this.b)});
        throw null;
    }

    @Override // com.yy.mobile.framework.revenuesdk.gift.IGiftService
    public void getPropsDynamicResource(@NonNull com.yy.mobile.framework.revenuesdk.gift.requestparam.l r4, @NonNull o<com.yy.mobile.framework.revenuesdk.gift.callbackresult.i> r5) {
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.g("GiftServiceImpl", "getPropsDynamicResource param = %s", new Object[]{r4.toString()});
        String r0 = com.yy.mobile.framework.revenuesdk.baseapi.utils.d.a();
        s(r0, new q(r4, this.a, r0), null, r5);
    }

    @Override // com.yy.mobile.framework.revenuesdk.gift.IGiftService
    public void getPropsParts(@NonNull com.yy.mobile.framework.revenuesdk.gift.requestparam.c r4, @NonNull o<GetPropsPartsResult> r5) {
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.g("GiftServiceImpl", "getPropsParts param = %s", new Object[]{r4.toString()});
        String r0 = com.yy.mobile.framework.revenuesdk.baseapi.utils.d.a();
        s(r0, new com.yy.mobile.framework.revenuesdk.gift.protocol.j(r4, this.a, r0), null, r5);
    }

    @Override // com.yy.mobile.framework.revenuesdk.gift.IGiftService
    public void getRankEntranceInfo(@NonNull com.yy.mobile.framework.revenuesdk.gift.requestparam.n r1, @NonNull o<com.yy.mobile.framework.revenuesdk.gift.callbackresult.k> r2) {
        throw null;
    }

    @Override // com.yy.mobile.framework.revenuesdk.gift.IGiftService
    public void getToInfo(@NonNull com.yy.mobile.framework.revenuesdk.gift.requestparam.d r1, @NonNull o<com.yy.mobile.framework.revenuesdk.gift.callbackresult.m> r2) {
        throw null;
    }

    @Override // com.yy.mobile.framework.revenuesdk.gift.IGiftService
    public void loadAllGift(@NonNull final com.yy.mobile.framework.revenuesdk.gift.requestparam.g r4, @NonNull final o<com.yy.mobile.framework.revenuesdk.gift.callbackresult.d> r5, final boolean r6) {
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.g("GiftServiceImpl", "loadAllGift: appId = %d, usedChannel = %d, uid = %d, liveCategoryId = %d", new Object[]{Integer.valueOf(r4.a), Integer.valueOf(r4.b), Long.valueOf(r4.d), Integer.valueOf(r4.j)});
        if (r4.a != 0) goto L6;
        r4.a = this.a;
    L6:
        if (r4.b != 0) goto L9;
        r4.b = this.b;
    L9:
        if (TextUtils.isEmpty(r4.p) == false) goto L12;
        r4.p = this.i;
    L12:
        if (Looper.getMainLooper() != Looper.myLooper()) goto L14;
        this.h.a(r4, r5, null, r6);
        return;
    L14:
        com.yy.mobile.framework.revenuesdk.baseapi.utils.f.b().c().execute(new k(this, r4, r5, r6));
    }

    @Override // com.yy.mobile.framework.revenuesdk.gift.IGiftService
    @NonNull
    public com.yy.mobile.framework.revenuesdk.gift.callbackresult.d loadAllGiftFromCache(@NonNull com.yy.mobile.framework.revenuesdk.gift.requestparam.e r10) {
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.g("GiftServiceImpl", "loadAllGiftFromCache param = %s", new Object[]{r10});
        n r3 = this.h;
        int r4 = r10.a();
        int r6 = r10.b();
        if (TextUtils.isEmpty(r10.d()) == false) goto L5;
        String r0 = this.i;
    L7:
        return r3.d(r4, 0, r6, r0, r10.c());
    L5:
        r0 = r10.d();
        goto L7
    }

    @Override // com.yy.mobile.framework.revenuesdk.gift.IGiftService
    public void loadAllGiftJsonData(@NonNull final com.yy.mobile.framework.revenuesdk.gift.requestparam.f r4, @NonNull final o<String> r5, final boolean r6) {
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.g("GiftServiceImpl", "loadAllGiftJsonData: appId = %d, usedChannel = %d, uid = %d, liveCategoryId = %d", new Object[]{Integer.valueOf(r4.a), Integer.valueOf(r4.b), Long.valueOf(r4.d), Integer.valueOf(r4.j)});
        if (r4.a != 0) goto L6;
        r4.a = this.a;
    L6:
        if (r4.b != 0) goto L9;
        r4.b = this.b;
    L9:
        if (Looper.getMainLooper() != Looper.myLooper()) goto L11;
        this.h.a(r4, null, r5, r6);
        return;
    L11:
        com.yy.mobile.framework.revenuesdk.baseapi.utils.f.b().c().execute(new j(this, r4, r5, r6));
    }

    @Override // com.yy.mobile.framework.revenuesdk.gift.IGiftService
    @Nullable
    public com.yy.mobile.framework.revenuesdk.gift.callbackresult.e loadGiftFromCache(@NonNull com.yy.mobile.framework.revenuesdk.gift.requestparam.h r3) {
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.g("GiftServiceImpl", "loadGiftFromCache param = %s", new Object[]{r3});
        throw null;
    }

    @Override // com.yy.mobile.framework.revenuesdk.gift.IGiftService
    public void loadGiftFromIdList(@NonNull com.yy.mobile.framework.revenuesdk.gift.requestparam.i r4, @NonNull o<com.yy.mobile.framework.revenuesdk.gift.callbackresult.f> r5) {
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.g("GiftServiceImpl", "loadGiftFromIdList: param = %s", new Object[]{r4});
        if (r4.e().isEmpty() == false) goto L7;
        r5.onFail(-1, "propsIdList cannot be empty");
        return;
    L7:
        if (TextUtils.isEmpty(r4.d()) == false) goto L9;
        r4.g(this.i);
    L9:
        this.h.loadGiftFromIdList(r4, r5);
    }

    @Override // com.yy.mobile.framework.revenuesdk.gift.IGiftService
    public void loadPackageGift(@NonNull com.yy.mobile.framework.revenuesdk.gift.requestparam.j r1, @NonNull o<com.yy.mobile.framework.revenuesdk.gift.callbackresult.g> r2) {
        throw null;
    }

    @Override // com.yy.mobile.framework.revenuesdk.gift.IGiftService
    public void loadReceiveGiftAmount(@NonNull com.yy.mobile.framework.revenuesdk.gift.requestparam.k r1, @NonNull o<com.yy.mobile.framework.revenuesdk.gift.callbackresult.h> r2) {
        throw null;
    }

    @Override // com.yy.mobile.framework.revenuesdk.gift.IGiftService
    public void queryUserCouponStore(@NonNull com.yy.mobile.framework.revenuesdk.gift.requestparam.m r3, @NonNull o<com.yy.mobile.framework.revenuesdk.gift.callbackresult.j> r4) {
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.g("GiftServiceImpl", "queryUserCouponStore: appId = %d, usedChannel = %d", new Object[]{Integer.valueOf(this.a), Integer.valueOf(this.b)});
        com.yy.mobile.framework.revenuesdk.baseapi.utils.d.a();
        new com.yy.mobile.framework.revenuesdk.gift.protocol.m(r3);
        throw null;
    }

    @Override // com.yy.mobile.framework.revenuesdk.gift.IGiftService
    public void removeGiftEventCallback(@NonNull m r2) {
        if (this.j.contains(r2) == false) goto L6;
        this.j.remove(r2);
        return;
    }

    @Override // com.yy.mobile.framework.revenuesdk.gift.IGiftService
    public void sendGiftToMultiUser(@NonNull com.yy.mobile.framework.revenuesdk.gift.requestparam.p r1, @NonNull o<com.yy.mobile.framework.revenuesdk.gift.callbackresult.l> r2) {
        throw null;
    }

    @Override // com.yy.mobile.framework.revenuesdk.gift.IGiftService
    public void sendGiftToUser(@NonNull com.yy.mobile.framework.revenuesdk.gift.requestparam.o r1, @NonNull o<com.yy.mobile.framework.revenuesdk.gift.callbackresult.l> r2) {
        throw null;
    }

    @Override // com.yy.mobile.framework.revenuesdk.gift.IGiftService
    public void setCountryCode(String r1) {
    }

    @Override // com.yy.mobile.framework.revenuesdk.gift.IGiftService
    public void setCurrentUsedChannel(int r1) {
        this.c = r1;
    }
}
