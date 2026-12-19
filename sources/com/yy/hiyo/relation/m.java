package com.yy.hiyo.relation;

import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.hiyo.relation.findfriend.v2.FindFriendService;
import com.yy.hiyo.relation.friend.FriendService;
import com.yy.hiyo.relation.friend.data.FriendListRepository;
import com.yy.hiyo.relation.potential.HighPotentialService;
import com.yy.hiyo.relation.symbol.FriendSymbolService;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class m extends com.yy.appbase.core.a {

    public static final class a implements com.yy.appbase.datacenter.d<com.yy.hiyo.relation.base.friend.data.b> {
        a() {
        }

        @Override // com.yy.appbase.datacenter.d
        public /* bridge */ /* synthetic */ com.yy.appbase.datacenter.c a() {
            return b();
        }

        @NotNull
        public com.yy.hiyo.relation.base.friend.data.b b() {
            return new FriendListRepository();
        }
    }

    public m() {
    }

    private final void A() {
        ((com.yy.framework.service.d) ServiceManagerProxy.getService(com.yy.framework.service.d.class)).a0(new int[]{com.yy.hiyo.relation.base.follow.a.b}, null, com.yy.hiyo.relation.fanslist.a.class, new i());
    }

    private static final com.yy.hiyo.relation.fanslist.a B(com.yy.framework.core.m r1) {
        return new com.yy.hiyo.relation.fanslist.a(r1);
    }

    private final void C() {
        ((com.yy.framework.service.d) ServiceManagerProxy.getService(com.yy.framework.service.d.class)).a0(new int[]{com.yy.hiyo.relation.base.follow.a.a}, null, com.yy.hiyo.relation.followlist.b.class, new d());
    }

    private static final com.yy.hiyo.relation.followlist.b D(com.yy.framework.core.m r1) {
        return new com.yy.hiyo.relation.followlist.b(r1);
    }

    private static final com.yy.hiyo.relation.findfriend.a E(com.yy.framework.core.m r1) {
        Intrinsics.checkNotNullParameter(r1, "env");
        return new com.yy.hiyo.relation.findfriend.a(r1);
    }

    private final void F() {
        ServiceManagerProxy.c().a(com.yy.hiyo.relation.base.symbol.c.class, new f());
    }

    private static final com.yy.hiyo.relation.base.symbol.c G(com.yy.framework.core.m r0, c0 r1) {
        return new FriendSymbolService();
    }

    private final void H() {
        ((com.yy.framework.service.d) ServiceManagerProxy.getService(com.yy.framework.service.d.class)).a0(new int[]{com.yy.hiyo.relation.base.addfriend.a.c}, null, com.yy.hiyo.relation.addfriend.detail.c.class, new k());
    }

    private static final com.yy.hiyo.relation.addfriend.detail.c I(com.yy.framework.core.m r1) {
        Intrinsics.e(r1);
        return new com.yy.hiyo.relation.addfriend.detail.c(r1);
    }

    private final void J() {
        ((com.yy.framework.service.d) ServiceManagerProxy.getService(com.yy.framework.service.d.class)).a0(new int[]{com.yy.hiyo.relation.base.addfriend.a.b}, null, com.yy.hiyo.relation.addfriend.f.class, new com.yy.hiyo.relation.a());
    }

    private static final com.yy.hiyo.relation.addfriend.f K(com.yy.framework.core.m r1) {
        Intrinsics.e(r1);
        return new com.yy.hiyo.relation.addfriend.f(r1);
    }

    public static /* synthetic */ com.yy.hiyo.relation.addfriend.detail.c g(com.yy.framework.core.m r0) {
        return I(r0);
    }

    public static /* synthetic */ com.yy.hiyo.relation.findfriend.v2.c h(com.yy.framework.core.m r0, c0 r1) {
        return v(r0, r1);
    }

    public static /* synthetic */ com.yy.hiyo.relation.blacklist.ui.e i(com.yy.framework.core.m r0) {
        return z(r0);
    }

    public static /* synthetic */ com.yy.hiyo.relation.base.friend.a j(com.yy.framework.core.m r0, c0 r1) {
        return t(r0, r1);
    }

    public static /* synthetic */ com.yy.hiyo.relation.base.a k(com.yy.framework.core.m r0, c0 r1) {
        return s(r0, r1);
    }

    public static /* synthetic */ com.yy.hiyo.relation.base.potential.a l(com.yy.framework.core.m r0, c0 r1) {
        return x(r0, r1);
    }

    public static /* synthetic */ com.yy.hiyo.relation.base.symbol.c m(com.yy.framework.core.m r0, c0 r1) {
        return G(r0, r1);
    }

    public static /* synthetic */ com.yy.hiyo.relation.followlist.b n(com.yy.framework.core.m r0) {
        return D(r0);
    }

    public static /* synthetic */ com.yy.hiyo.relation.findfriend.a o(com.yy.framework.core.m r0) {
        return E(r0);
    }

    public static /* synthetic */ com.yy.hiyo.relation.addfriend.f p(com.yy.framework.core.m r0) {
        return K(r0);
    }

    public static /* synthetic */ com.yy.hiyo.relation.base.addfriend.c q(com.yy.framework.core.m r0, c0 r1) {
        return u(r0, r1);
    }

    public static /* synthetic */ com.yy.hiyo.relation.fanslist.a r(com.yy.framework.core.m r0) {
        return B(r0);
    }

    private final void registerFindFriendManagerController() {
        ((com.yy.framework.service.d) ServiceManagerProxy.getService(com.yy.framework.service.d.class)).a0(new int[]{com.yy.hiyo.im.m.k}, null, com.yy.hiyo.relation.findfriend.a.class, new c());
    }

    private static final com.yy.hiyo.relation.base.a s(com.yy.framework.core.m r0, c0 r1) {
        return new RelationService(r0);
    }

    private static final com.yy.hiyo.relation.base.friend.a t(com.yy.framework.core.m r0, c0 r1) {
        return new FriendService();
    }

    private static final com.yy.hiyo.relation.base.addfriend.c u(com.yy.framework.core.m r1, c0 r2) {
        Intrinsics.checkNotNullExpressionValue(r1, "env");
        return new com.yy.hiyo.relation.addfriend.a(r1);
    }

    private static final com.yy.hiyo.relation.findfriend.v2.c v(com.yy.framework.core.m r0, c0 r1) {
        return new FindFriendService();
    }

    private final void w() {
        ServiceManagerProxy.c().a(com.yy.hiyo.relation.base.potential.a.class, new e());
        com.yy.hiyo.relation.base.potential.a r0 = (com.yy.hiyo.relation.base.potential.a) ServiceManagerProxy.c().U(com.yy.hiyo.relation.base.potential.a.class);
        if (r0 == null) goto L6;
        r0.Qj(null);
        return;
    }

    private static final com.yy.hiyo.relation.base.potential.a x(com.yy.framework.core.m r0, c0 r1) {
        return new HighPotentialService();
    }

    private final void y() {
        ((com.yy.framework.service.d) ServiceManagerProxy.getService(com.yy.framework.service.d.class)).a0(new int[]{com.yy.hiyo.user.base.e.a, com.yy.hiyo.user.base.e.b}, null, com.yy.hiyo.relation.blacklist.ui.e.class, new j());
    }

    private static final com.yy.hiyo.relation.blacklist.ui.e z(com.yy.framework.core.m r1) {
        return new com.yy.hiyo.relation.blacklist.ui.e(r1);
    }

    @Override // com.yy.appbase.core.a
    public void afterEnvInit() {
        super.afterEnvInit();
        com.yy.appbase.datacenter.a.a.h(com.yy.hiyo.relation.base.friend.data.b.class, new a());
        ServiceManagerProxy.c().a(com.yy.hiyo.relation.base.a.class, new g());
        ServiceManagerProxy.c().a(com.yy.hiyo.relation.base.friend.a.class, new h());
        registerFindFriendManagerController();
    }

    @Override // com.yy.appbase.core.b
    public void afterStartupFiveSecond() {
        super.afterStartupFiveSecond();
        ((com.yy.hiyo.relation.base.a) ServiceManagerProxy.c().U(com.yy.hiyo.relation.base.a.class)).preload();
        ServiceManagerProxy.getService(com.yy.hiyo.relation.base.symbol.c.class);
    }

    @Override // com.yy.appbase.core.e
    public void afterStartupOneSecond() {
        super.afterStartupOneSecond();
        ServiceManagerProxy.c().a(com.yy.hiyo.relation.base.addfriend.c.class, new l());
        ServiceManagerProxy.c().a(com.yy.hiyo.relation.findfriend.v2.c.class, new b());
    }

    @Override // com.yy.appbase.core.b
    public void afterStartupTenSecond() {
        super.afterStartupTenSecond();
        A();
        C();
        y();
    }

    @Override // com.yy.appbase.core.b
    public void afterStartupThreeSecond() {
        super.afterStartupThreeSecond();
        J();
        H();
        w();
        F();
    }
}
