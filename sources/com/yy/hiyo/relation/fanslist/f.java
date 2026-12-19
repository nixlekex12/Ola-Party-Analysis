package com.yy.hiyo.relation.fanslist;

import com.yy.appbase.data.n;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.ui.dialog.h0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public class f implements com.yy.hiyo.relation.base.fans.c {
    private long a;
    private com.yy.hiyo.relation.followlist.a b;
    private com.yy.hiyo.relation.base.friend.b c;

    public f(long r1, com.yy.hiyo.relation.base.friend.b r3) {
        this.a = r1;
        this.c = r3;
    }

    public static /* synthetic */ Unit d(f r0, boolean r1, com.yy.appbase.callback.b r2, List r3, Boolean r4, Long r5, Long r6) {
        return r0.k(r1, r2, r3, r4, r5, r6);
    }

    public static /* synthetic */ Unit e(f r0, com.yy.appbase.callback.b r1, List r2, Boolean r3, Long r4) {
        return r0.i(r1, r2, r3, r4);
    }

    public static /* synthetic */ Unit f(com.yy.appbase.callback.b r0, Long r1, String r2) {
        return l(r0, r1, r2);
    }

    public static /* synthetic */ Unit g(com.yy.appbase.callback.b r0, Long r1, String r2) {
        return j(r0, r1, r2);
    }

    private n<com.yy.hiyo.relation.base.fans.b> h(boolean r4, List<com.yy.hiyo.relation.base.fans.a> r5, boolean r6, long r7) {
        n<com.yy.hiyo.relation.base.fans.b> r0 = new n();
        if (r4 == false) goto L5;
        int r8 = 0;
    L6:
        r0.h(r8);
        r0.g(r6);
        ArrayList r9 = new ArrayList(r5.size());
        Iterator<com.yy.hiyo.relation.base.fans.a> r10 = r5.iterator();
    L8:
        if (r10.hasNext() == false) goto L10;
        com.yy.hiyo.relation.base.fans.a r11 = r10.next();
        com.yy.hiyo.relation.base.fans.b r1 = new com.yy.hiyo.relation.base.fans.b();
        r1.h(r11.b());
        r1.f(r11.c());
        r1.g(r11.a());
        r9.add(r1);
        goto L8
    L10:
        r0.f(r9);
        r0.i((int) r7);
        return r0;
    L5:
        r8 = 1;
        goto L6
    }

    private /* synthetic */ Unit i(com.yy.appbase.callback.b r7, List r8, Boolean r9, Long r10) {
        n<com.yy.hiyo.relation.base.fans.b> r11 = h(false, r8, r9.booleanValue(), r10.longValue());
        com.yy.hiyo.relation.proto.c.a.e(r7, r11, new Object[0]);
        return Unit.a;
    }

    private static /* synthetic */ Unit j(com.yy.appbase.callback.b r1, Long r2, String r3) {
        com.yy.hiyo.relation.proto.c.a.c(r1, r2.intValue(), r3);
        return Unit.a;
    }

    private /* synthetic */ Unit k(boolean r9, com.yy.appbase.callback.b r10, List r11, Boolean r12, Long r13, Long r14) {
        if (r9 == true) goto L4;
    L8:
        n<com.yy.hiyo.relation.base.fans.b> r15 = h(true, r11, r12.booleanValue(), r13.longValue());
        com.yy.hiyo.relation.proto.c.a.e(r10, r15, new Object[0]);
        return Unit.a;
    L4:
        if (r14.longValue() <= 0) goto L8;
        com.yy.hiyo.relation.base.friend.b r16 = this.c;
        if (r16 == null) goto L8;
        r16.e(r14.longValue());
        goto L8
    }

    private static /* synthetic */ Unit l(com.yy.appbase.callback.b r1, Long r2, String r3) {
        com.yy.hiyo.relation.proto.c.a.c(r1, r2.intValue(), r3);
        return Unit.a;
    }

    @Override // com.yy.hiyo.relation.base.fans.c
    public void a(final com.yy.appbase.callback.b<n<com.yy.hiyo.relation.base.fans.b>> r10, final boolean r11) {
        if (r11 == false) goto L4;
        long r0 = this.c.f();
    L5:
        long r5 = r0;
        ((com.yy.hiyo.relation.base.a) ServiceManagerProxy.getService(com.yy.hiyo.relation.base.a.class)).M9(this.a, r5, new d(this, r11, r10), new e(r10));
        return;
    L4:
        r0 = -1;
        goto L5
    }

    @Override // com.yy.hiyo.relation.base.fans.c
    public void b(final com.yy.appbase.callback.b<n<com.yy.hiyo.relation.base.fans.b>> r6) {
        ((com.yy.hiyo.relation.base.a) ServiceManagerProxy.getService(com.yy.hiyo.relation.base.a.class)).Jy(this.a, new b(this, r6), new c(r6));
    }

    @Override // com.yy.hiyo.relation.base.fans.c
    public void c(@NotNull com.yy.framework.core.ui.dialog.frame.h r2, @Nullable com.yy.hiyo.relation.base.fans.b r3, @Nullable h0 r4) {
        if (this.b != null) goto L5;
        this.b = new com.yy.hiyo.relation.followlist.a();
    L5:
        this.b.b(r2, r3, r4);
    }
}
