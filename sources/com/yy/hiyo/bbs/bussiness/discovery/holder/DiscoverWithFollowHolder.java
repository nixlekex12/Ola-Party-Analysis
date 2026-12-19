package com.yy.hiyo.bbs.bussiness.discovery.holder;

import android.view.ViewGroup;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.data.relation.RelationInfo;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.hiyo.bbs.base.bean.c;
import com.yy.hiyo.bbs.base.bean.discoverpeople.DiscoverPeopleModuleData;
import com.yy.hiyo.bbs.bussiness.discovery.FollowActionView;
import com.yy.hiyo.user.base.profilesource.ProfileReportBean;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public abstract class DiscoverWithFollowHolder<DATA extends com.yy.hiyo.bbs.base.bean.c> extends BaseDiscoverHolder<DATA> {

    @NotNull
    private final com.yy.base.event.kvo.helper.a A;
    private final int y;

    @NotNull
    private final kotlin.j z;

    public DiscoverWithFollowHolder(@NotNull final ViewGroup r2, int r3, boolean r4) {
        Intrinsics.checkNotNullParameter(r2, "parent");
        super(r2, r3, r4);
        this.y = r3;
        this.z = kotlin.k.a(LazyThreadSafetyMode.NONE, new DiscoverWithFollowHolder$followActionView$2(r2, this));
        this.A = new com.yy.base.event.kvo.helper.a(this);
    }

    public /* synthetic */ DiscoverWithFollowHolder(ViewGroup r1, int r2, boolean r3, int r4, DefaultConstructorMarker r5) {
        if ((r4 & 4) == 0) goto L5;
        r3 = false;
    L5:
        this(r1, r2, r3);
    }

    public static final /* synthetic */ void Q(DiscoverWithFollowHolder r0) {
        r0.U();
    }

    public static final /* synthetic */ void R(DiscoverWithFollowHolder r0) {
        r0.V();
    }

    private final void S(long r2) {
        com.yy.hiyo.relation.base.a r0 = (com.yy.hiyo.relation.base.a) ServiceManagerProxy.getService(com.yy.hiyo.relation.base.a.class);
        if (r0 == null) goto L8;
        RelationInfo r3 = r0.zE(r2);
        if (r3 == null) goto L9;
        this.A.d(r3);
        return;
    L9:
        return;
    }

    private final FollowActionView T() {
        return (FollowActionView) this.z.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void U() {
        long r10 = ((com.yy.hiyo.bbs.base.bean.c) getData()).h().uid;
        com.yy.hiyo.relation.base.a r1 = (com.yy.hiyo.relation.base.a) ServiceManagerProxy.getService(com.yy.hiyo.relation.base.a.class);
        String r0 = "36";
        if (r1 == null) goto L5;
        com.yy.hiyo.relation.base.a.C2277a.b(r1, r10, com.yy.hiyo.relation.base.follow.c.a.b("36"), null, null, 12, null);
    L5:
        com.yy.hiyo.bbs.base.service.f r2 = (com.yy.hiyo.bbs.base.service.f) ServiceManagerProxy.getService(com.yy.hiyo.bbs.base.service.f.class);
        if (r2 == null) goto L10;
        DiscoverPeopleModuleData r3 = r2.M();
        if (r3 == null) goto L10;
        r3.setValue("hasFollowAction", Boolean.TRUE);
    L10:
        int r4 = this.y;
        if (r4 != 6) goto L13;
        int r13 = 29;
    L14:
        if (r4 != 6) goto L16;
        int r9 = 8;
    L18:
        if (r4 != 2) goto L20;
    L27:
        com.yy.hiyo.bbs.bussiness.discovery.hiido.b.a.h(r10, ((com.yy.hiyo.bbs.base.bean.c) getData()).f(), this.y);
        return;
    L20:
        if (r4 == 3) goto L27;
        if (r4 == 4) goto L27;
        com.yy.hiyo.bbs.bussiness.discovery.hiido.b r14 = com.yy.hiyo.bbs.bussiness.discovery.hiido.b.a;
        int r5 = r13;
        r14.g(r5, ((com.yy.hiyo.bbs.base.bean.c) getData()).g(), r10, ((com.yy.hiyo.bbs.base.bean.c) getData()).f(), this.y, r9);
        String r6 = ((com.yy.hiyo.bbs.base.bean.c) getData()).f();
        int r7 = this.y;
        if (r7 != 6) goto L26;
        r0 = "45";
    L26:
        int r8 = r13;
        r14.q(r8, r10, r6, r7, r0);
        return;
    L16:
        r9 = 36;
        goto L18
    L13:
        r13 = 23;
        goto L14
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void V() {
        if (this.y != 2) goto L5;
        int r0 = ProfileReportBean.ShowSource.b();
    L6:
        P(r0);
        if (this.y != 6) goto L9;
        int r2 = 29;
    L10:
        com.yy.hiyo.bbs.bussiness.discovery.hiido.b.a.d(r2, ((com.yy.hiyo.bbs.base.bean.c) getData()).g(), ((com.yy.hiyo.bbs.base.bean.c) getData()).h().uid, ((com.yy.hiyo.bbs.base.bean.c) getData()).f(), this.y);
        return;
    L9:
        r2 = 23;
        goto L10
    L5:
        r0 = ProfileReportBean.ShowSource.o();
        goto L6
    }

    @Override // com.yy.hiyo.bbs.bussiness.discovery.holder.BaseDiscoverHolder
    public void O(@NotNull DATA r3) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.DATA);
        super.O(r3);
        N(T());
        T().setVisibility(0);
        S(r3.h().uid);
    }

    @KvoMethodAnnotation(name = "relation", sourceClass = RelationInfo.class, thread = 1)
    public void onFollowStatusUpdate(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, "event");
        com.yy.base.event.kvo.e r3 = r2.t();
        Intrinsics.checkNotNullExpressionValue(r3, "event.source<RelationInfo>()");
        T().s(((RelationInfo) r3).isFollow());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public void onViewAttach() {
        super.onViewAttach();
        if (getData() != 0) goto L5;
        return;
    L5:
        S(((com.yy.hiyo.bbs.base.bean.c) getData()).h().uid);
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public void onViewDetach() {
        super.onViewDetach();
        this.A.a();
    }

    @Override // com.yy.hiyo.bbs.bussiness.discovery.holder.BaseDiscoverHolder, com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        O((com.yy.hiyo.bbs.base.bean.c) r1);
    }
}
