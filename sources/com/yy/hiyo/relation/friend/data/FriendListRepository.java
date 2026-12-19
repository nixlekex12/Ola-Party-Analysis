package com.yy.hiyo.relation.friend.data;

import android.text.TextUtils;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.callback.t;
import com.yy.appbase.service.g0;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.g1;
import com.yy.hiyo.relation.base.data.DataSource;
import com.yy.hiyo.relation.base.data.LoadState;
import com.yy.hiyo.relation.base.data.LocalStorage;
import com.yy.hiyo.relation.base.friend.data.FriendInfoList;
import com.yy.hiyo.relation.base.friend.data.NewFriendsData;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Unit;
import kotlin.collections.r;
import kotlin.j;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.k;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class FriendListRepository implements com.yy.hiyo.relation.base.friend.data.b {

    @NotNull
    private final FriendInfoList a;

    @NotNull
    private final NewFriendsData b;

    @NotNull
    private final j c;

    @Nullable
    private LocalStorage<com.yy.hiyo.relation.friend.data.h> d;
    private boolean e;

    @SourceDebugExtension
    public static final class a implements Runnable {
        final /* synthetic */ FriendListRepository a;

        public a(FriendListRepository r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public final void run() {
            Iterator r0 = FriendListRepository.p(this.a).iterator();
        L4:
            if (r0.hasNext() == false) goto L6;
            ((Runnable) r0.next()).run();
            goto L4
        }
    }

    @SourceDebugExtension
    public static final class b implements Runnable {
        final /* synthetic */ Runnable a;

        public b(Runnable r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.a.run();
        }
    }

    @SourceDebugExtension
    public static final class c implements Runnable {
        final /* synthetic */ Ref$ObjectRef a;
        final /* synthetic */ FriendListRepository b;
        final /* synthetic */ com.yy.hiyo.relation.friend.data.h c;

        public c(Ref$ObjectRef r1, FriendListRepository r2, com.yy.hiyo.relation.friend.data.h r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ArrayList r0 = new ArrayList((Collection) this.a.element);
            g0 r1 = (g0) ServiceManagerProxy.getService(g0.class);
            ArrayList r2 = new ArrayList(r.w(r0, 10));
            Iterator r3 = r0.iterator();
        L4:
            if (r3.hasNext() == false) goto L6;
            Long r4 = (Long) r3.next();
            Intrinsics.checkNotNullExpressionValue(r4, "it");
            r2.add(r1.u3(r4.longValue()));
            goto L4
        L6:
            FriendListRepository.m(this.b, this.c, r2);
            r1.O6(r0, new d(this.b, this.c));
        }
    }

    public static final class d implements t {
        final /* synthetic */ FriendListRepository a;
        final /* synthetic */ com.yy.hiyo.relation.friend.data.h b;

        d(FriendListRepository r1, com.yy.hiyo.relation.friend.data.h r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.appbase.service.callback.t
        public void a(@Nullable String r3, long r4) {
            m.l("FriendListRepository", "load friends info fail " + r3 + ", " + r4 + ' ', new Object[0]);
            FriendListRepository.n(this.a).setLoadState(LoadState.FAIL);
            FriendInfoList r5 = FriendListRepository.n(this.a);
            if (r3 != null) goto L5;
            r3 = "";
        L5:
            r5.setFailStateMsg(new com.yy.hiyo.relation.base.data.b(-1, r3));
        }

        @Override // com.yy.appbase.service.callback.t
        public void b(@NotNull List<? extends UserInfoKS> r4) {
            Intrinsics.checkNotNullParameter(r4, "userInfo");
            m.l("FriendListRepository", "load friends info success, size = " + r4.size(), new Object[0]);
            FriendListRepository.m(this.a, this.b, r4);
        }
    }

    public static final class e implements com.yy.hiyo.relation.base.data.a<com.yy.hiyo.relation.friend.data.h> {
        final /* synthetic */ FriendListRepository a;

        e(FriendListRepository r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.relation.base.data.a
        public /* bridge */ /* synthetic */ void a(com.yy.hiyo.relation.friend.data.h r1) {
            b(r1);
        }

        public void b(@Nullable com.yy.hiyo.relation.friend.data.h r1) {
            FriendListRepository.r(this.a);
        }
    }

    @SourceDebugExtension
    public static final class f implements Runnable {
        final /* synthetic */ FriendListRepository a;

        public f(FriendListRepository r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public final void run() {
            com.yy.hiyo.relation.friend.data.h r0 = (com.yy.hiyo.relation.friend.data.h) FriendListRepository.o(this.a).i();
            if (r0 != null) goto L5;
            return;
        L5:
            if (FriendListRepository.n(this.a).getDataSource() != DataSource.NONE) goto L9;
            FriendListRepository.t(this.a, r0, DataSource.LOCAL);
            return;
        }
    }

    @SourceDebugExtension
    public static final class g implements Runnable {
        final /* synthetic */ FriendListRepository a;

        public g(FriendListRepository r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public final void run() {
            FriendListRepository.q(this.a);
            FriendListRepository.s(this.a);
        }
    }

    public static final class h extends com.google.gson.reflect.a<ArrayList<Long>> {
        h() {
        }
    }

    public FriendListRepository() {
        this.a = new FriendInfoList();
        this.b = new NewFriendsData();
        this.c = k.b(FriendListRepository$pendingTask$2.INSTANCE);
    }

    private final void A(Runnable r6) {
        if (com.yy.base.g.o == true) goto L5;
    L10:
        F().add(r6);
        return;
    L5:
        if (com.yy.appbase.account.b.n() <= 0) goto L10;
        if (u.O() == false) goto L9;
        u.S(new b(r6));
        return;
    L9:
        r6.run();
    }

    private static final void C(FriendListRepository r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.H();
        r1.e = false;
    }

    private final LocalStorage<com.yy.hiyo.relation.friend.data.h> D() {
        if (this.d != null) goto L5;
        String r2 = "friend_list.json";
        this.d = new LocalStorage(r2, com.yy.hiyo.relation.friend.data.h.class, false, false, 12, null);
    L5:
        LocalStorage<com.yy.hiyo.relation.friend.data.h> r0 = this.d;
        Intrinsics.e(r0);
        return r0;
    }

    private final CopyOnWriteArrayList<Runnable> F() {
        return (CopyOnWriteArrayList) this.c.getValue();
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [T, java.util.List] */
    /* JADX WARN: Type inference failed for: r1v12, types: [T, java.util.List] */
    private final void G(com.yy.hiyo.relation.friend.data.h r6) {
        Ref$ObjectRef r0 = new Ref$ObjectRef();
        ?? r1 = this.a.getUidList();
        r0.element = r1;
        if (((List) r1).isEmpty() == false) goto L8;
        if ((!r6.f().isEmpty()) == false) goto L8;
        ?? r2 = r6.f();
        r0.element = r2;
        this.a.setUidList((List) r2);
    L8:
        if (((List) r0.element).isEmpty() == false) goto L11;
        this.a.setLoadState(LoadState.SUCCESS);
        this.a.setFailStateMsg(null);
        this.a.setFriendList(new ArrayList());
        return;
    L11:
        m.l("FriendListRepository", "loadInfoWithUids size: %d", new Object[]{Integer.valueOf(((List) r0.element).size())});
        u.T(new c(r0, this, r6), 0, com.yy.weight.extensions.a.C2724a.b.a());
    }

    private final void H() {
        LoadState r0 = this.a.getLoadState();
        LoadState r1 = LoadState.LOADING;
        if (r0 != r1) goto L5;
        return;
    L5:
        this.a.setLoadState(r1);
        D().j(new e(this));
    }

    private final void J(com.yy.hiyo.relation.friend.data.h r1, DataSource r2) {
        G(r1);
    }

    private final void K() {
        if (u.O() == false) goto L5;
        u.S(new f(this));
        return;
    L5:
        com.yy.hiyo.relation.friend.data.h r0 = (com.yy.hiyo.relation.friend.data.h) o(this).i();
        if (r0 != null) goto L8;
        return;
    L8:
        if (n(this).getDataSource() != DataSource.NONE) goto L13;
        t(this, r0, DataSource.LOCAL);
        return;
    }

    private final void L() {
        u.q(new com.yy.hiyo.relation.friend.data.a(this));
    }

    private static final void M(FriendListRepository r4) {
        Intrinsics.checkNotNullParameter(r4, "this$0");
        String r0 = g1.d().getString("new_friends_uids_json", "");
        if (TextUtils.isEmpty(r0) == false) goto L5;
        return;
    L5:
        List<Long> r2 = null;
        r2 = (List) com.yy.base.utils.json.a.l(r0, new h().getType());     // Catch: Exception -> L8
    L9:
        if (r2 != null) goto L11;
        return;
    L11:
        r4.v(r2);
        return;
    L8:
        m.d("FriendListRepository", "parse new friends uid json error : " + r0, new Object[0]);
        goto L9
    }

    private static final void O(FriendListRepository r2) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        com.yy.hiyo.relation.friend.data.h r0 = r2.D().i();
        if (r0 == null) goto L6;
        r0.e(new ArrayList());
        r2.D().n();
        return;
    }

    private final void P() {
        u.q(new com.yy.hiyo.relation.friend.data.f(this));
    }

    private static final void Q(FriendListRepository r2) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        com.yy.base.event.kvo.list.a<Long> r0 = r2.b.mNewFriendsUids;
        Intrinsics.checkNotNullExpressionValue(r0, "newFindFriendsList.mNewFriendsUids");
        monitor-enter(r0);
        String r3 = com.yy.base.utils.json.a.o(r2.b.mNewFriendsUids);     // Catch: Throwable -> L8
        Unit r1 = Unit.a;     // Catch: Throwable -> L8
        monitor-exit(r0);
        g1.d().edit().putString("new_friends_uids_json", r3).apply();
        return;
    L8:
        th = move-exception;
        throw th;
    }

    private static final void S(long r5, com.yy.hiyo.relation.friend.data.h r7, FriendListRepository r8) {
        Intrinsics.checkNotNullParameter(r7, "$res");
        Intrinsics.checkNotNullParameter(r8, "this$0");
        m.l("FriendListRepository", "setFriendList lastVersion: " + r5 + ", res.version: " + r7.c() + ", friendInfoList.loadState: " + r8.a.getLoadState() + ", friendInfoList.uidList: " + r8.a.getUidList().size() + ", res.uidList: " + r7.f().size(), new Object[0]);
        if (r5 != r7.c()) goto L42;
        List<Long> r6 = r7.f();
        if (r6 != null) goto L7;
    L10:
        boolean r9 = true;
    L11:
        if (r9 == false) goto L16;
        if (r8.a.getFriendList().isEmpty() == true) goto L42;
    L16:
        if (r8.a.getLoadState() != LoadState.FAIL) goto L23;
        if ((!r8.a.getUidList().isEmpty()) == false) goto L23;
        if (r8.a.getFriendList().isEmpty() == false) goto L23;
        r8.J(r7, DataSource.NET);
    L43:
        r8.a.setLoadState(LoadState.SUCCESS);
        r8.a.setFailStateMsg(null);
        return;
    L23:
        if (r8.a.getFriendList().isEmpty() == false) goto L25;
    L28:
        r8.J(r7, DataSource.NET);
    L30:
        if (r7.d().isEmpty() == false) goto L43;
        if ((!r8.a.getFriendList().isEmpty()) == false) goto L43;
        CopyOnWriteArrayList r10 = new CopyOnWriteArrayList();
        Iterator<T> r11 = r8.a.getFriendList().iterator();
        boolean r12 = false;
    L35:
        if (r11.hasNext() == false) goto L40;
        com.yy.hiyo.relation.base.friend.data.a r2 = (com.yy.hiyo.relation.base.friend.data.a) r11.next();
        if (r2.b() == true) goto L38;
        r10.add(r2);
        goto L35
    L38:
        r10.add(new com.yy.hiyo.relation.base.friend.data.a(r2.a(), false));
        r12 = true;
        goto L35
    L40:
        if (r12 == false) goto L43;
        r8.a.setFriendList(new CopyOnWriteArrayList(r10));
        goto L43
    L25:
        if (r8.a.getFriendList().size() != r8.a.getUidList().size()) goto L28;
        if (r8.a.getFriendList().size() == r7.f().size()) goto L30;
    L7:
        if (r6.isEmpty() == true) goto L10;
        r9 = false;
    L42:
        r8.D().o(r7, true);
        r8.T(r7, DataSource.NET);
        goto L43
    }

    private final void T(com.yy.hiyo.relation.friend.data.h r4, DataSource r5) {
        this.a.setDataSource(r5);
        this.a.setUidList(r4.f());
        this.a.setTimestamp(r4.b());
        this.a.setFirst(r4.a());
        J(r4, r5);
    }

    public static /* synthetic */ void f(FriendListRepository r0, long r1) {
        w(r0, r1);
    }

    public static /* synthetic */ void g(FriendListRepository r0) {
        O(r0);
    }

    public static /* synthetic */ void h(FriendListRepository r0) {
        Q(r0);
    }

    public static /* synthetic */ void i(FriendListRepository r0) {
        C(r0);
    }

    public static /* synthetic */ void j(FriendListRepository r0) {
        M(r0);
    }

    public static /* synthetic */ void k(List r0, FriendListRepository r1) {
        x(r0, r1);
    }

    public static /* synthetic */ void l(long r0, com.yy.hiyo.relation.friend.data.h r2, FriendListRepository r3) {
        S(r0, r2, r3);
    }

    public static final /* synthetic */ void m(FriendListRepository r0, com.yy.hiyo.relation.friend.data.h r1, List r2) {
        r0.z(r1, r2);
    }

    public static final /* synthetic */ FriendInfoList n(FriendListRepository r0) {
        return r0.a;
    }

    public static final /* synthetic */ LocalStorage o(FriendListRepository r0) {
        return r0.D();
    }

    public static final /* synthetic */ CopyOnWriteArrayList p(FriendListRepository r0) {
        return r0.F();
    }

    public static final /* synthetic */ void q(FriendListRepository r0) {
        r0.H();
    }

    public static final /* synthetic */ void r(FriendListRepository r0) {
        r0.K();
    }

    public static final /* synthetic */ void s(FriendListRepository r0) {
        r0.L();
    }

    public static final /* synthetic */ void t(FriendListRepository r0, com.yy.hiyo.relation.friend.data.h r1, DataSource r2) {
        r0.T(r1, r2);
    }

    private final void v(final List<Long> r2) {
        if (r2 != null) goto L4;
        return;
    L4:
        u.W(new com.yy.hiyo.relation.friend.data.c(r2, this));
    }

    private static final void w(FriendListRepository r2, long r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        if (r2.b.mNewFriendsUids.contains(Long.valueOf(r3)) == true) goto L6;
        r2.b.mNewFriendsUids.add(Long.valueOf(r3));
        r2.P();
        return;
    }

    private static final void x(List r2, FriendListRepository r3) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        com.yy.base.event.kvo.list.a<Long> r0 = r3.b.mNewFriendsUids;
        Intrinsics.checkNotNullExpressionValue(r0, "newFindFriendsList.mNewFriendsUids");
        r2.removeAll(r0);
        r3.b.mNewFriendsUids.addAll(0, r2);
    }

    private final void y() {
        if (com.yy.base.g.o == true) goto L5;
        return;
    L5:
        if (com.yy.appbase.account.b.n() > 0) goto L7;
        return;
    L7:
        if (u.O() == false) goto L9;
        u.S(new a(this));
    L13:
        F().clear();
        return;
    L9:
        Iterator r0 = p(this).iterator();
    L11:
        if (r0.hasNext() == false) goto L13;
        ((Runnable) r0.next()).run();
        goto L11
    }

    private final void z(com.yy.hiyo.relation.friend.data.h r5, List<? extends UserInfoKS> r6) {
        List<Long> r7 = r5.d();
        if (r6 != null) goto L5;
        r6 = r.m();
    L5:
        ArrayList r0 = new ArrayList(r.w(r6, 10));
        Iterator<T> r8 = r6.iterator();
    L7:
        if (r8.hasNext() == false) goto L9;
        UserInfoKS r1 = (UserInfoKS) r8.next();
        r0.add(new com.yy.hiyo.relation.base.friend.data.a(r1, r7.contains(Long.valueOf(r1.uid))));
        goto L7
    L9:
        this.a.setLoadState(LoadState.SUCCESS);
        this.a.setFailStateMsg(null);
        this.a.setFriendList(new CopyOnWriteArrayList(r0));
    }

    @NotNull
    public FriendInfoList B() {
        if (this.a.getDataSource() != DataSource.NONE) goto L8;
        if (this.e == true) goto L8;
        this.e = true;
        A(new com.yy.hiyo.relation.friend.data.d(this));
    L8:
        return this.a;
    }

    @NotNull
    public final NewFriendsData E() {
        return this.b;
    }

    public final void I(@NotNull com.yy.hiyo.relation.base.data.a<com.yy.hiyo.relation.friend.data.h> r2) {
        Intrinsics.checkNotNullParameter(r2, "callback");
        D().j(r2);
    }

    public final void N() {
        A(new com.yy.hiyo.relation.friend.data.g(this));
    }

    public final void R(final long r2, @NotNull final com.yy.hiyo.relation.friend.data.h r4) {
        Intrinsics.checkNotNullParameter(r4, "res");
        A(new com.yy.hiyo.relation.friend.data.b(r2, r4, this));
    }

    @Override // com.yy.appbase.datacenter.c
    public void a() {
        com.yy.hiyo.relation.base.friend.data.b.a.b(this);
        y();
    }

    @Override // com.yy.appbase.datacenter.c
    public void b(boolean r1) {
        com.yy.hiyo.relation.base.friend.data.b.a.e(this, r1);
    }

    @Override // com.yy.appbase.datacenter.c
    public void c(long r1) {
        com.yy.hiyo.relation.base.friend.data.b.a.c(this, r1);
        D();
        y();
        u.U(new g(this));
    }

    @Override // com.yy.appbase.datacenter.c
    public void d(boolean r1) {
        com.yy.hiyo.relation.base.friend.data.b.a.f(this, r1);
    }

    @Override // com.yy.appbase.datacenter.c
    public void e(long r1) {
        com.yy.hiyo.relation.base.friend.data.b.a.d(this, r1);
        this.a.reset();
        this.d = null;
    }

    @Override // com.yy.appbase.datacenter.c
    public void onAppDestroy() {
        com.yy.hiyo.relation.base.friend.data.b.a.a(this);
    }

    public final void u(final long r2) {
        com.yy.base.thread.c.b(1, new com.yy.hiyo.relation.friend.data.e(this, r2));
    }
}
