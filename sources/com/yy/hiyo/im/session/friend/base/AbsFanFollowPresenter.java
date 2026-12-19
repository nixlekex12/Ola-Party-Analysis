package com.yy.hiyo.im.session.friend.base;

import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.MainThread;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.u;
import com.live.party.R;
import com.yy.appbase.data.UserOnlineDBBean;
import com.yy.appbase.data.n;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.g0;
import com.yy.appbase.util.w;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.d1;
import com.yy.base.utils.m;
import com.yy.base.utils.r;
import com.yy.base.utils.x0;
import com.yy.hiyo.relation.base.RelationNumInfo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.z;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public abstract class AbsFanFollowPresenter implements k {
    static final /* synthetic */ kotlin.reflect.l<Object>[] n = null;
    private final boolean a;

    @Nullable
    private j b;

    @Nullable
    private com.yy.hiyo.im.session.friend.base.b c;
    private boolean d;

    @Nullable
    private com.yy.hiyo.im.session.follow.a e;

    @NotNull
    private final List<com.yy.hiyo.im.session.friend.bean.a> f;

    @NotNull
    private final w g;

    @NotNull
    private final Set<Long> h;

    @Nullable
    private LiveData<Map<Long, UserOnlineDBBean>> i;
    private boolean j;

    @NotNull
    private final u<Map<Long, UserOnlineDBBean>> k;

    @NotNull
    private final kotlin.j l;

    @NotNull
    private final com.yy.base.event.kvo.helper.a m;

    public static final class a implements com.yy.appbase.callback.b<n<com.yy.hiyo.relation.base.fans.b>> {
        final /* synthetic */ AbsFanFollowPresenter a;

        a(AbsFanFollowPresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(n<com.yy.hiyo.relation.base.fans.b> r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r1, @Nullable String r2, @NotNull Object... r3) {
            Intrinsics.checkNotNullParameter(r3, "ext");
            com.yy.hiyo.im.session.friend.base.b r4 = AbsFanFollowPresenter.m(this.a);
            if (r4 == null) goto L6;
            r4.wc();
            r4.mc(false);
            return;
        }

        public void a(@Nullable n<com.yy.hiyo.relation.base.fans.b> r3, @NotNull Object... r4) {
            Intrinsics.checkNotNullParameter(r4, "ext");
            com.yy.hiyo.im.session.friend.base.b r5 = AbsFanFollowPresenter.m(this.a);
            if (r5 == null) goto L5;
            r5.wc();
        L5:
            if (r3 == null) goto L12;
            AbsFanFollowPresenter r6 = this.a;
            com.yy.hiyo.im.session.friend.base.b r0 = AbsFanFollowPresenter.m(r6);
            if (r0 == null) goto L13;
            r0.mc(r3.e());
            if (r.f(r3.a()) == true) goto L14;
            List<com.yy.hiyo.relation.base.fans.b> r7 = r3.a();
            Intrinsics.checkNotNullExpressionValue(r7, "it.data");
            r0.hc(AbsFanFollowPresenter.k(r6, r7));
            return;
        L14:
            return;
        L13:
            return;
        }
    }

    public static final class b implements com.yy.appbase.callback.b<n<com.yy.hiyo.relation.base.fans.b>> {
        final /* synthetic */ AbsFanFollowPresenter a;

        b(AbsFanFollowPresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(n<com.yy.hiyo.relation.base.fans.b> r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r1, @Nullable String r2, @NotNull Object... r3) {
            Intrinsics.checkNotNullParameter(r3, "ext");
            com.yy.hiyo.im.session.friend.base.b r4 = AbsFanFollowPresenter.m(this.a);
            if (r4 == null) goto L6;
            r4.l5();
            r4.mc(false);
            return;
        }

        public void a(@Nullable n<com.yy.hiyo.relation.base.fans.b> r7, @NotNull Object... r8) {
            Intrinsics.checkNotNullParameter(r8, "ext");
            if (r7 != null) goto L5;
        L30:
            com.yy.hiyo.im.session.friend.base.b r9 = AbsFanFollowPresenter.m(this.a);
            if (r9 == null) goto L37;
            r9.xc();
            return;
        L37:
            return;
        L5:
            if (r.f(r7.a()) == true) goto L30;
            com.yy.hiyo.im.session.friend.base.b r10 = AbsFanFollowPresenter.m(this.a);
            if (r10 == null) goto L10;
            r10.qc();
        L10:
            com.yy.hiyo.im.session.friend.base.b r11 = AbsFanFollowPresenter.m(this.a);
            if (r11 == null) goto L13;
            r11.uc();
        L13:
            List<com.yy.hiyo.relation.base.fans.b> r12 = r7.a();
            Intrinsics.checkNotNullExpressionValue(r12, "data.data");
            if ((!r12.isEmpty()) == true) goto L16;
            com.yy.hiyo.im.session.friend.base.b r13 = AbsFanFollowPresenter.m(this.a);
            if (r13 == null) goto L36;
            AbsFanFollowPresenter r14 = this.a;
            String r15 = x0.l(r14.C(), new Object[]{Integer.valueOf(r14.B())});
            Intrinsics.checkNotNullExpressionValue(r15, "getString(titleCountText(), titleCount())");
            r13.setCount(r15);
            r13.mc(false);
            r13.xc();
            return;
        L36:
            return;
        L16:
            if (d1.e(this.a.u()) == true) goto L20;
            d1.u(this.a.u(), true);
            j r16 = AbsFanFollowPresenter.l(this.a);
            if (r16 == null) goto L20;
            r16.a(this.a.A());
        L20:
            AbsFanFollowPresenter.n(this.a, true);
            com.yy.hiyo.im.session.friend.base.b r17 = AbsFanFollowPresenter.m(this.a);
            if (r17 == null) goto L34;
            AbsFanFollowPresenter r3 = this.a;
            int r4 = r3.B();
            if (r4 >= r7.c()) goto L25;
            r4 = r7.c();
        L25:
            String r1 = x0.l(r3.C(), new Object[]{Integer.valueOf(r4)});
            Intrinsics.checkNotNullExpressionValue(r1, "getString(titleCountText(), count)");
            r17.setCount(r1);
            r17.mc(r7.e());
            List<com.yy.hiyo.relation.base.fans.b> r18 = r7.a();
            Intrinsics.checkNotNullExpressionValue(r18, "data.data");
            r17.setData(AbsFanFollowPresenter.k(r3, r18));
            return;
        }
    }

    static {
        n = new kotlin.reflect.l[]{z.i(new PropertyReference1Impl(AbsFanFollowPresenter.class, "userInfoService", "getUserInfoService()Lcom/yy/appbase/service/IUserInfoService;", 0))};
    }

    public AbsFanFollowPresenter(boolean r2) {
        this.a = r2;
        this.f = new ArrayList();
        this.g = new w(g0.class);
        this.h = new LinkedHashSet();
        this.k = new d(this);
        this.l = kotlin.k.b(AbsFanFollowPresenter$relationNum$2.INSTANCE);
        this.m = new com.yy.base.event.kvo.helper.a(this);
    }

    private static final void E(AbsFanFollowPresenter r1, Map r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullExpressionValue(r2, "it");
        r1.F(r2);
    }

    public static /* synthetic */ void i(List r0, com.yy.hiyo.relation.base.potential.a r1, Integer r2) {
        z(r0, r1, r2);
    }

    public static /* synthetic */ void j(AbsFanFollowPresenter r0, Map r1) {
        E(r0, r1);
    }

    public static final /* synthetic */ List k(AbsFanFollowPresenter r0, List r1) {
        return r0.p(r1);
    }

    public static final /* synthetic */ j l(AbsFanFollowPresenter r0) {
        return r0.b;
    }

    public static final /* synthetic */ com.yy.hiyo.im.session.friend.base.b m(AbsFanFollowPresenter r0) {
        return r0.c;
    }

    public static final /* synthetic */ void n(AbsFanFollowPresenter r0, boolean r1) {
        r0.d = r1;
    }

    private final void o() {
        this.m.d(s());
    }

    @MainThread
    private final List<com.yy.hiyo.im.session.friend.bean.a> p(List<? extends com.yy.hiyo.relation.base.fans.b> r7) {
        ArrayList r0 = new ArrayList();
        Iterator<T> r1 = r7.iterator();
    L4:
        if (r1.hasNext() == false) goto L8;
        com.yy.hiyo.im.session.friend.bean.a r2 = q((com.yy.hiyo.relation.base.fans.b) r1.next());
        if (r2 == null) goto L4;
        r0.add(r2);
        this.h.add(Long.valueOf(r2.i()));
        goto L4
    L8:
        LiveData<Map<Long, UserOnlineDBBean>> r3 = this.i;
        if (r3 == null) goto L11;
        r3.o(this.k);
    L11:
        g0 r4 = t();
        if (r4 == null) goto L14;
        LiveData<Map<Long, UserOnlineDBBean>> r5 = r4.r5(kotlin.collections.r.U0(this.h), true);
    L15:
        this.i = r5;
        if (this.j == true) goto L19;
        if (r5 == null) goto L19;
        r5.k(this.k);
    L19:
        y(r0);
        ArrayList r6 = new ArrayList();
        Iterator<T> r8 = r7.iterator();
    L21:
        if (r8.hasNext() == false) goto L28;
        UserInfoKS r9 = ((com.yy.hiyo.relation.base.fans.b) r8.next()).c();
        if (r9 == null) goto L25;
        Long r10 = Long.valueOf(r9.uid);
    L26:
        if (r10 == null) goto L21;
        r6.add(r10);
        goto L21
    L25:
        r10 = null;
        goto L26
    L28:
        x(r6);
        return r0;
    L14:
        r5 = null;
        goto L15
    }

    private final com.yy.hiyo.im.session.friend.bean.a q(com.yy.hiyo.relation.base.fans.b r22) {
        Boolean r1 = null;
        if (r22.c() == null) goto L5;
    L7:
        UserInfoKS r0 = r22.c();
        if (r0 != null) goto L10;
    L12:
        boolean r2 = false;
    L14:
        if (r2 == true) goto L24;
        UserInfoKS r3 = r22.c();
        if (r3 == null) goto L18;
        String r4 = r3.lastLoginLocation;
    L20:
        if (TextUtils.isEmpty(r4) == true) goto L22;
        String r5 = r22.c().lastLoginLocation;
        String r6 = "{\n                    us…ocation\n                }";
    L23:
        Intrinsics.checkNotNullExpressionValue(r5, r6);
        String r12 = r5;
    L25:
        UserInfoKS r7 = r22.c();
        if (r7 == null) goto L28;
        long r8 = r7.uid;
    L29:
        long r9 = r8;
        UserInfoKS r10 = r22.c();
        if (r10 == null) goto L35;
        String r11 = r10.nick;
        if (r11 == null) goto L35;
        String r13 = r11;
    L36:
        UserInfoKS r14 = r22.c();
        if (r14 == null) goto L39;
        String r15 = r14.avatar;
    L40:
        if (r15 != null) goto L42;
        String r16 = "";
    L43:
        UserInfoKS r17 = r22.c();
        if (r17 == null) goto L46;
        int r18 = r17.sex;
    L47:
        UserInfoKS r19 = r22.c();
        if (r19 == null) goto L50;
        String r20 = r19.birthday;
    L51:
        if (r20 != null) goto L53;
        String r110 = "";
    L54:
        UserInfoKS r21 = r22.c();
        if (r21 == null) goto L57;
        String r23 = r21.birthday;
    L58:
        int r111 = m.e(r23);
        boolean r112 = r22.d();
        int r113 = r22.b();
        UserInfoKS r24 = r22.c();
        if (r24 == null) goto L61;
        Intrinsics.checkNotNullExpressionValue(r24, "userInfoKS");
        Boolean r25 = Boolean.valueOf(com.yy.appbase.extensions.f.n(r24, false, 1, null));
    L62:
        boolean r114 = com.yy.appbase.extension.a.a(r25);
        UserInfoKS r26 = r22.c();
        if (r26 == null) goto L65;
        Intrinsics.checkNotNullExpressionValue(r26, "userInfoKS");
        r1 = Boolean.valueOf(com.yy.appbase.extensions.f.l(r26, false, 1, null));
    L65:
        boolean r27 = com.yy.appbase.extension.a.a(r1);
        Intrinsics.checkNotNullExpressionValue(r13, "userInfoKS?.nick ?: \"\"");
        com.yy.hiyo.im.session.friend.bean.a r28 = new com.yy.hiyo.im.session.friend.bean.a(r9, r13, r16, r18, r110, r12, 0, r112, r111, r113, null, r114, r27);
        r28.l(r22.a());
        return r28;
    L61:
        r25 = null;
        goto L62
    L57:
        r23 = null;
        goto L58
    L53:
        Intrinsics.checkNotNullExpressionValue(r20, "userInfoKS?.birthday ?: \"\"");
        r110 = r20;
        goto L54
    L50:
        r20 = null;
        goto L51
    L46:
        r18 = 0;
        goto L47
    L42:
        Intrinsics.checkNotNullExpressionValue(r15, "userInfoKS?.avatar ?: \"\"");
        r16 = r15;
        goto L43
    L39:
        r15 = null;
    L35:
        r13 = "";
        goto L36
    L28:
        r8 = 0;
        goto L29
    L22:
        r5 = x0.k(R.string.profile_no_location);
        r6 = "{\n                    Re…cation)\n                }";
        goto L23
    L18:
        r4 = null;
        goto L20
    L24:
        r12 = "";
        goto L25
    L10:
        if (r0.hideLocation != 1) goto L12;
        r2 = true;
        goto L14
    L5:
        if (r22.a() != null) goto L7;
        return null;
    }

    private final g0 t() {
        return (g0) this.g.a(this, n[0]);
    }

    private final void x(List<Long> r4) {
        com.yy.hiyo.relation.base.symbol.c.a.b((com.yy.hiyo.relation.base.symbol.c) ServiceManagerProxy.getService(com.yy.hiyo.relation.base.symbol.c.class), r4, null, 2, null);
    }

    private final void y(final List<com.yy.hiyo.im.session.friend.bean.a> r3) {
        final com.yy.hiyo.relation.base.potential.a r0 = (com.yy.hiyo.relation.base.potential.a) ServiceManagerProxy.getService(com.yy.hiyo.relation.base.potential.a.class);
        r0.Qj(new c(r3, r0));
    }

    private static final void z(List r2, com.yy.hiyo.relation.base.potential.a r3, Integer r4) {
        Intrinsics.checkNotNullParameter(r2, "$list");
        Intrinsics.checkNotNullExpressionValue(r4, "dataType");
        if (r4.intValue() <= 0) goto L11;
        ArrayList r5 = new ArrayList();
        Iterator r6 = r2.iterator();
    L6:
        if (r6.hasNext() == false) goto L8;
        r5.add(Long.valueOf(((com.yy.hiyo.im.session.friend.bean.a) r6.next()).i()));
        goto L6
    L8:
        r3.FM(r5);
        return;
    }

    public abstract int A();

    public abstract int B();

    public abstract int C();

    protected final void D() {
        com.yy.hiyo.im.session.friend.base.b r0 = this.c;
        if (r0 == null) goto L6;
        String r1 = x0.l(C(), new Object[]{Integer.valueOf(B())});
        Intrinsics.checkNotNullExpressionValue(r1, "getString(titleCountText(), titleCount())");
        r0.setCount(r1);
        return;
    }

    @MainThread
    public final void F(@NotNull Map<Long, UserOnlineDBBean> r2) {
        Intrinsics.checkNotNullParameter(r2, "map");
        com.yy.hiyo.im.session.friend.base.b r0 = this.c;
        if (r0 == null) goto L6;
        r0.Jc(r2);
        return;
    }

    @Override // com.yy.hiyo.im.session.friend.base.k
    public void a() {
        this.j = true;
        LiveData<Map<Long, UserOnlineDBBean>> r0 = this.i;
        if (r0 == null) goto L6;
        r0.o(this.k);
        return;
    }

    @Override // com.yy.hiyo.im.session.friend.base.k
    public void d() {
        ((com.yy.hiyo.relation.base.a) ServiceManagerProxy.c().U(com.yy.hiyo.relation.base.a.class)).Eq(com.yy.appbase.account.b.n());
    }

    @Override // com.yy.hiyo.im.session.friend.base.k
    @NotNull
    public com.yy.hiyo.im.session.friend.base.b e(@NotNull Context r2, boolean r3) {
        Intrinsics.checkNotNullParameter(r2, "context");
        this.c = w(r2, r3);
        o();
        com.yy.hiyo.im.session.friend.base.b r4 = this.c;
        Intrinsics.e(r4);
        return r4;
    }

    @Override // com.yy.hiyo.im.session.friend.base.k
    public void g(@NotNull j r2) {
        Intrinsics.checkNotNullParameter(r2, "callback");
        this.b = r2;
    }

    @Override // com.yy.hiyo.im.session.friend.base.k
    public void h() {
        this.j = false;
        LiveData<Map<Long, UserOnlineDBBean>> r0 = this.i;
        if (r0 == null) goto L6;
        r0.k(this.k);
        return;
    }

    @Override // com.yy.hiyo.im.session.friend.base.k
    public void loadMore() {
        if (com.yy.base.utils.network.g.N(com.yy.base.g.b) == true) goto L6;
        ToastUtils.q(com.yy.base.g.b, x0.k(R.string.network_error), 0);
        return;
    L6:
        v().b(new a(this));
    }

    @NotNull
    public final com.yy.hiyo.im.session.follow.a r(@NotNull Context r3) {
        Intrinsics.checkNotNullParameter(r3, "context");
        if (this.e != null) goto L5;
        this.e = new com.yy.hiyo.im.session.follow.a(new com.yy.framework.core.ui.dialog.frame.h(r3), v());
    L5:
        com.yy.hiyo.im.session.follow.a r4 = this.e;
        Intrinsics.e(r4);
        return r4;
    }

    @Override // com.yy.hiyo.im.session.friend.base.k
    public void request() {
        if (com.yy.base.utils.network.g.N(com.yy.base.g.b) == true) goto L12;
        if (this.d == false) goto L7;
        ToastUtils.q(com.yy.base.g.b, x0.k(R.string.network_error), 0);
        return;
    L7:
        com.yy.hiyo.im.session.friend.base.b r0 = this.c;
        if (r0 == null) goto L19;
        r0.Ac();
        return;
    L19:
        return;
    L12:
        if (this.d == true) goto L16;
        com.yy.hiyo.im.session.friend.base.b r1 = this.c;
        if (r1 == null) goto L16;
        r1.O6();
    L16:
        v().a(new b(this), this.a);
    }

    @NotNull
    protected final RelationNumInfo s() {
        return (RelationNumInfo) this.l.getValue();
    }

    @NotNull
    public abstract String u();

    @NotNull
    public abstract com.yy.hiyo.relation.base.fans.c v();

    @NotNull
    public abstract com.yy.hiyo.im.session.friend.base.b w(@NotNull Context r1, boolean r2);
}
