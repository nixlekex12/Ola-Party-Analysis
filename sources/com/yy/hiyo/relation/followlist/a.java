package com.yy.hiyo.relation.followlist;

import com.yy.appbase.data.relation.RelationInfo;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.appbase.ui.dialog.h0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class a {

    @NotNull
    public static final C2304a a = null;

    /* JADX INFO: renamed from: com.yy.hiyo.relation.followlist.a$a, reason: collision with other inner class name */
    public static final class C2304a {
        private C2304a() {
        }

        public /* synthetic */ C2304a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        a = new C2304a(null);
    }

    public a() {
    }

    private final void a(RelationInfo r10) {
        if (r10 != null) goto L4;
        return;
    L4:
        c0 r0 = ServiceManagerProxy.d();
        if (r0 == null) goto L10;
        com.yy.hiyo.relation.base.a r1 = (com.yy.hiyo.relation.base.a) r0.U(com.yy.hiyo.relation.base.a.class);
        if (r1 == null) goto L11;
        com.yy.hiyo.relation.base.a.C2277a.b(r1, r10.getUid(), com.yy.hiyo.relation.base.follow.c.a.b("3"), null, null, 12, null);
        return;
    L11:
        return;
    }

    private final void c(RelationInfo r9) {
        if (r9 != null) goto L4;
        return;
    L4:
        c0 r0 = ServiceManagerProxy.d();
        if (r0 == null) goto L10;
        com.yy.hiyo.relation.base.a r1 = (com.yy.hiyo.relation.base.a) r0.U(com.yy.hiyo.relation.base.a.class);
        if (r1 == null) goto L11;
        com.yy.hiyo.relation.base.a.C2277a.f(r1, r9.getUid(), null, null, 6, null);
        return;
    L11:
        return;
    }

    public final void b(@NotNull com.yy.framework.core.ui.dialog.frame.h r3, @Nullable com.yy.hiyo.relation.base.fans.b r4, @Nullable h0 r5) {
        Intrinsics.checkNotNullParameter(r3, "dialogLinkManager");
        if (r4 != null) goto L6;
        return;
    L6:
        if (r4.c() != null) goto L8;
        return;
    L8:
        c0 r6 = ServiceManagerProxy.d();
        if (r6 == null) goto L13;
        com.yy.hiyo.relation.base.a r7 = (com.yy.hiyo.relation.base.a) r6.U(com.yy.hiyo.relation.base.a.class);
        if (r7 == null) goto L13;
        RelationInfo r8 = r7.zE(r4.c().uid);
    L14:
        boolean r9 = true;
        if (r8 != null) goto L17;
    L19:
        r9 = false;
    L20:
        if (r9 == false) goto L24;
        c(r8);
        if (r5 == null) goto L26;
        r5.onOk();
        return;
    L26:
        return;
    L24:
        a(r8);
        return;
    L17:
        if (r8.isFollow() != true) goto L19;
    L13:
        r8 = null;
        goto L14
    }
}
