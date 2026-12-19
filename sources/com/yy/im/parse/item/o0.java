package com.yy.im.parse.item;

import com.huawei.hms.push.constant.RemoteMessageConst;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class o0 extends com.yy.im.parse.a {
    public o0(@Nullable com.yy.im.parse.b r1) {
    }

    private final void b(com.yy.hiyo.im.base.data.f r7, c r8) {
        r7.k(r8.b()).s(r8.d());
        Iterator<T> r0 = r8.a().iterator();
        int r1 = 0;
        int r2 = 0;
    L4:
        if (r0.hasNext() == false) goto L15;
        Object r3 = r0.next();
        int r5 = r2 + 1;
        if (r2 >= 0) goto L8;
        kotlin.collections.r.v();
    L8:
        c.a r4 = (c.a) r3;
        if (r2 == 0) goto L13;
        if (r2 != 1) goto L14;
        r7.g0(r4.a()).h0(r4.c()).I0(r4.d());
    L14:
        r2 = r5;
        goto L4
    L13:
        r7.f0(r4.a()).y(r4.b());
        goto L14
    L15:
        Iterator<T> r9 = r8.c().iterator();
    L17:
        if (r9.hasNext() == false) goto L31;
        Object r6 = r9.next();
        int r10 = r1 + 1;
        if (r1 >= 0) goto L21;
        kotlin.collections.r.v();
    L21:
        c.b r11 = (c.b) r6;
        if (r1 == 0) goto L29;
        if (r1 != 1) goto L25;
        r7.H0(r11.b()).G0(r11.c()).e0(r11.a());
    L30:
        r1 = r10;
        goto L17
    L25:
        if (r1 != 2) goto L30;
        r7.Y(r11.b()).Z(r11.c()).c0(r11.a());
        goto L30
    L29:
        r7.i0(r11.b()).j0(r11.c()).J0(r11.a());
        goto L30
    }

    @Override // com.yy.im.parse.a
    @Nullable
    protected com.yy.hiyo.im.base.data.f a(@NotNull com.yy.hiyo.im.base.o r8) {
        Intrinsics.checkNotNullParameter(r8, "item");
        JSONObject r0 = (JSONObject) com.yy.hiyo.im.p.c(r8).first;
        com.yy.hiyo.im.base.data.f r1 = com.yy.hiyo.im.base.data.f.F();
        if (r0 == null) goto L10;
        String r2 = r0.optString("giftwall", "");
        Intrinsics.checkNotNullExpressionValue(r2, "contentJson");
        if (r2.length() <= 0) goto L7;
        boolean r3 = true;
    L8:
        if (r3 == false) goto L10;
        c r4 = (c) com.yy.base.utils.json.a.j(r2, c.class);
        r1.j(r8.l()).z0(r8.l()).y0(false).D(com.yy.base.utils.p1.P(r8.m())).B0(r8.n()).l(1).K0(r8.b()).E(75);
        Intrinsics.checkNotNullExpressionValue(r1, "messageBuilder");
        Intrinsics.checkNotNullExpressionValue(r4, RemoteMessageConst.DATA);
        b(r1, r4);
        goto L10
    L7:
        r3 = false;
    L10:
        return r1;
    }
}
