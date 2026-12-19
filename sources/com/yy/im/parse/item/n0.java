package com.yy.im.parse.item;

import com.yy.appbase.data.ImMessageDBBean;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes9.dex */
public final class n0 extends com.yy.im.parse.a {

    @NotNull
    private final com.yy.im.parse.b a;

    public n0(@NotNull com.yy.im.parse.b r2) {
        Intrinsics.checkNotNullParameter(r2, "ctlCallback");
        this.a = r2;
    }

    private final void b(ImMessageDBBean r3) {
        com.yy.appbase.data.j r0 = ((com.yy.appbase.service.o) this.a.getServiceManager().U(com.yy.appbase.service.o.class)).Pk(ImMessageDBBean.class);
        if ((r0 instanceof com.yy.appbase.data.j) == true) goto L6;
        r0 = null;
    L6:
        if (r0 == null) goto L9;
        r0.U(r3, true);
        return;
    }

    private final com.yy.hiyo.im.base.data.f c(com.yy.hiyo.im.base.o r9, b r10) {
        long r0 = r9.b();
        long r2 = r9.p();
        com.yy.hiyo.im.base.data.f r4 = com.yy.hiyo.im.base.data.f.F();
        long r5 = r9.l();
        com.yy.hiyo.im.base.data.f r11 = r4.B0(r9.n()).z0(r5).j(r5).k(r9.d()).D(com.yy.base.utils.p1.P(r9.m())).E(92).l(20).E0(0).K0(r0).I0(r2);
        b.a r6 = r10.d();
        String r7 = null;
        if (r6 == null) goto L5;
        String r8 = r6.b();
    L6:
        com.yy.hiyo.im.base.data.f r12 = r11.f0(r8);
        b.a r13 = r10.d();
        if (r13 == null) goto L9;
        String r14 = r13.a();
    L10:
        com.yy.hiyo.im.base.data.f r15 = r12.g0(r14);
        b.a r16 = r10.d();
        if (r16 == null) goto L13;
        String r17 = r16.c();
    L14:
        com.yy.hiyo.im.base.data.f r18 = r15.h0(r17).i0(r10.c()).o0(r10.b()).p0(r10.a()).q0(0);
        b.a r19 = r10.d();
        if (r19 == null) goto L17;
        r7 = r19.d();
    L17:
        r18.r0(Intrinsics.c(r7, "full") ? 1 : 0).S(false);
        if (r0 != com.yy.appbase.account.b.n()) goto L20;
        r4.y0(true).S(true);
        r4.B0(com.yy.hiyo.im.v.e(com.yy.appbase.account.b.n(), r2));
        ImMessageDBBean r20 = r4.g();
        Intrinsics.checkNotNullExpressionValue(r20, "imMessage");
        b(r20);
    L20:
        return r4;
    L13:
        r17 = null;
        goto L14
    L9:
        r14 = null;
        goto L10
    L5:
        r8 = null;
        goto L6
    }

    @Override // com.yy.im.parse.a
    @Nullable
    protected com.yy.hiyo.im.base.data.f a(@NotNull com.yy.hiyo.im.base.o r7) {
        Intrinsics.checkNotNullParameter(r7, "item");
        com.yy.base.logger.m.o();
        JSONObject r0 = (JSONObject) com.yy.hiyo.im.p.c(r7).first;
        if (r0 == null) goto L20;
        String r2 = r0.optString("gift", "");
        Intrinsics.checkNotNullExpressionValue(r2, "contentJson");
        boolean r4 = true;
        if (r2.length() <= 0) goto L7;
        boolean r3 = true;
    L8:
        if (r3 == false) goto L20;
        if (r2.length() > 0) goto L13;
        r4 = false;
    L13:
        if (r4 == false) goto L20;
        b r5 = (b) com.yy.base.utils.json.a.j(r2, b.class);
        if (r5 != null) goto L19;
        com.yy.base.logger.m.d("IImMsgParse", "parse kMsgInnerGift msg error, " + r0, new Object[0]);
        return null;
    L19:
        return c(r7, r5);
    L7:
        r3 = false;
    L20:
        return null;
    }
}
