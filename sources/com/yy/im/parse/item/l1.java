package com.yy.im.parse.item;

import com.google.android.gms.location.LocationRequest;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class l1 extends com.yy.im.parse.a {
    public l1(@Nullable com.yy.im.parse.b r1) {
    }

    private final void b(com.yy.hiyo.im.base.data.f r5, d r6) {
        r5.k(r6.a());
        r5.y(r6.b());
        Iterator<T> r7 = r6.c().iterator();
        int r0 = 0;
    L4:
        if (r7.hasNext() == false) goto L19;
        Object r1 = r7.next();
        int r2 = r0 + 1;
        if (r0 >= 0) goto L8;
        kotlin.collections.r.v();
    L8:
        d.a r3 = (d.a) r1;
        if (r0 != 0) goto L11;
        r5.i0(r3.b()).j0(r3.c()).J0(r3.a());
    L18:
        r0 = r2;
        goto L4
    L11:
        if (r0 != 1) goto L13;
        r5.H0(r3.b()).G0(r3.c()).e0(r3.a());
        goto L18
    L13:
        if (r0 != 2) goto L18;
        r5.Y(r3.b()).Z(r3.c()).c0(r3.a());
        goto L18
    }

    @Override // com.yy.im.parse.a
    @Nullable
    protected com.yy.hiyo.im.base.data.f a(@NotNull com.yy.hiyo.im.base.o r8) {
        Intrinsics.checkNotNullParameter(r8, "item");
        JSONObject r0 = (JSONObject) com.yy.hiyo.im.p.c(r8).first;
        com.yy.hiyo.im.base.data.f r1 = com.yy.hiyo.im.base.data.f.F();
        if (r0 == null) goto L10;
        String r2 = r0.optString("txt", "");
        Intrinsics.checkNotNullExpressionValue(r2, "contentJson");
        if (r2.length() <= 0) goto L7;
        boolean r3 = true;
    L8:
        if (r3 == false) goto L10;
        d r4 = (d) com.yy.base.utils.json.a.j(r2, d.class);
        r1.j(r8.l()).z0(r8.l()).y0(false).D(com.yy.base.utils.p1.P(r8.m())).B0(r8.n()).l(1).K0(r8.b()).E(LocationRequest.PRIORITY_BALANCED_POWER_ACCURACY);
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
