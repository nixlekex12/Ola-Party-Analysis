package com.yy.hiyo.bbs.service.discoverpeople;

import com.yy.hiyo.bbs.base.bean.o;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.r;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.base.srv.strategy.EDiscoverType;
import net.ihago.bbs.srv.mgr.DiscoverPeopleRes;
import net.ihago.bbs.srv.mgr.DiscoverUser;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class h extends com.yy.base.datamapper.a<DiscoverPeopleRes, DiscoverUser, o> {
    public h() {
    }

    @Override // com.yy.base.datamapper.a
    @NotNull
    protected List<com.yy.base.datamapper.b<DiscoverUser, o>> b() {
        return r.p(new com.yy.base.datamapper.b[]{new com.yy.hiyo.bbs.bussiness.discoverpeople.homerecommend.a(), new com.yy.hiyo.bbs.bussiness.discoverpeople.homerecommend.b(), new com.yy.hiyo.bbs.bussiness.discoverpeople.homerecommend.d(), new com.yy.hiyo.bbs.bussiness.discoverpeople.homerecommend.c()});
    }

    @Override // com.yy.base.datamapper.a
    public /* bridge */ /* synthetic */ List<o> c(DiscoverPeopleRes r1) {
        return d(r1);
    }

    @NotNull
    public List<o> d(@NotNull DiscoverPeopleRes r10) {
        Intrinsics.checkNotNullParameter(r10, "res");
        ArrayList r0 = new ArrayList();
        String r1 = r10.token;
        if (r1 != null) goto L5;
        r1 = "";
    L5:
        Iterator<DiscoverUser> r11 = r10.users.iterator();
    L7:
        if (r11.hasNext() == false) goto L14;
        DiscoverUser r2 = r11.next();
        Intrinsics.checkNotNullExpressionValue(r2, "user");
        com.yy.base.datamapper.b<DiscoverUser, o> r4 = a(r2);
        if (r4 == null) goto L11;
        o r3 = r4.b(r2, new Object[]{r1});
    L12:
        if (r3 == null) goto L7;
        r0.add(r3);
        goto L7
    L11:
        r3 = null;
        goto L12
    L14:
        ArrayList r12 = new ArrayList();
        ArrayList r5 = new ArrayList();
        Iterator r6 = r0.iterator();
    L16:
        if (r6.hasNext() == false) goto L23;
        o r7 = (o) r6.next();
        if (r7.getType() != EDiscoverType.DiscoverAddr.getValue()) goto L22;
        if (r12.size() >= 3) goto L22;
        r12.add(r7);
    L22:
        r5.add(r7);
        goto L16
    L23:
        r5.addAll(0, r12);
        return r5;
    }
}
