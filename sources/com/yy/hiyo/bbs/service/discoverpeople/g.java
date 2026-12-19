package com.yy.hiyo.bbs.service.discoverpeople;

import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.g0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.r;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.bbs.srv.mgr.DiscoverPeopleRes;
import net.ihago.bbs.srv.mgr.DiscoverUser;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class g extends com.yy.base.datamapper.a<DiscoverPeopleRes, DiscoverUser, com.yy.hiyo.bbs.base.bean.c> {
    public g() {
    }

    @Override // com.yy.base.datamapper.a
    @NotNull
    protected List<com.yy.base.datamapper.b<DiscoverUser, com.yy.hiyo.bbs.base.bean.c>> b() {
        return r.e(new com.yy.hiyo.bbs.bussiness.discoverpeople.homediscover.a());
    }

    @Override // com.yy.base.datamapper.a
    public /* bridge */ /* synthetic */ List<com.yy.hiyo.bbs.base.bean.c> c(DiscoverPeopleRes r1) {
        return d(r1);
    }

    @NotNull
    public List<com.yy.hiyo.bbs.base.bean.c> d(@NotNull DiscoverPeopleRes r5) {
        Intrinsics.checkNotNullParameter(r5, "res");
        ((g0) ServiceManagerProxy.getService(g0.class)).Dz(r5.users);
        ArrayList r0 = new ArrayList();
        Iterator<DiscoverUser> r6 = r5.users.iterator();
    L4:
        if (r6.hasNext() == false) goto L11;
        DiscoverUser r1 = r6.next();
        Intrinsics.checkNotNullExpressionValue(r1, "user");
        com.yy.base.datamapper.b<DiscoverUser, com.yy.hiyo.bbs.base.bean.c> r2 = a(r1);
        if (r2 == null) goto L4;
        com.yy.hiyo.bbs.base.bean.c r3 = r2.b(r1, new Object[0]);
        if (r3 == null) goto L4;
        r0.add(r3);
        goto L4
    L11:
        return r0;
    }
}
