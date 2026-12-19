package com.yy.hiyo.bbs.bussiness.tag.tagdetail;

import android.text.TextUtils;
import biz.UserInfo;
import com.live.party.R;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.utils.ToastUtils;
import com.yy.hiyo.bbs.a1;
import com.yy.hiyo.bbs.base.bean.ActivityBean;
import com.yy.hiyo.bbs.base.bean.TagBean;
import com.yy.hiyo.bbs.base.bean.postinfo.BasePostInfo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.base.tag.Tag;
import net.ihago.bbs.srv.game.UserData;
import net.ihago.bbs.srv.mgr.Contributor;
import net.ihago.bbs.srv.mgr.GetTagPageRes;
import net.ihago.bbs.srv.mgr.PostInfo;
import net.ihago.bbs.srv.mgr.TagDynamic;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class TagDetailPageVM {

    @NotNull
    public static final a u = null;

    @NotNull
    private final kotlin.j a;

    @NotNull
    private final kotlin.j b;
    private com.yy.hiyo.bbs.bussiness.tag.bean.v c;

    @NotNull
    private final androidx.lifecycle.t<com.yy.hiyo.bbs.bussiness.tag.bean.u<com.yy.hiyo.bbs.base.bean.e0>> d;

    @NotNull
    private final androidx.lifecycle.t<com.yy.hiyo.bbs.bussiness.tag.bean.u<com.yy.hiyo.bbs.base.bean.e0>> e;

    @NotNull
    private final androidx.lifecycle.t<j0> f;

    @NotNull
    private final androidx.lifecycle.t<Integer> g;

    @NotNull
    private final androidx.lifecycle.t<Triple<UserInfoKS, TagBean, String>> h;

    @NotNull
    private final androidx.lifecycle.t<FollowState> i;

    @NotNull
    private final androidx.lifecycle.t<Boolean> j;

    @NotNull
    private String k;

    @Nullable
    private TagBean l;

    @NotNull
    private final CopyOnWriteArrayList<BasePostInfo> m;
    private boolean n;

    @Nullable
    private UserInfoKS o;
    private int p;

    @Nullable
    private com.yy.hiyo.bbs.bussiness.tag.bean.u<com.yy.hiyo.bbs.base.bean.e0> q;

    @NotNull
    private final List<String> r;

    @NotNull
    private final androidx.lifecycle.t<List<String>> s;

    @Nullable
    private BasePostInfo t;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements com.yy.appbase.service.callback.t {
        final /* synthetic */ TagDetailPageVM a;
        final /* synthetic */ TagBean b;
        final /* synthetic */ String c;
        final /* synthetic */ j0 d;

        b(TagDetailPageVM r1, TagBean r2, String r3, j0 r4) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r4;
        }

        @Override // com.yy.appbase.service.callback.t
        public void a(@NotNull String r3, long r4) {
            Intrinsics.checkNotNullParameter(r3, "reason");
            TagDetailPageVM.h(this.a).q(new Triple(null, this.b, this.c));
            TagDetailPageVM.n(this.a).q(this.d);
        }

        @Override // com.yy.appbase.service.callback.t
        public void b(@NotNull List<? extends UserInfoKS> r8) {
            Intrinsics.checkNotNullParameter(r8, "userInfo");
            Object r0 = kotlin.collections.r.j0(r8);
            TagDetailPageVM r1 = this.a;
            TagBean r2 = this.b;
            String r3 = this.c;
            j0 r4 = this.d;
            UserInfoKS r5 = (UserInfoKS) r0;
            TagDetailPageVM.h(r1).q(new Triple(r8.get(0), r2, r3));
            TagDetailPageVM.n(r1).q(r4);
        }
    }

    public static final class c implements com.yy.appbase.callback.b<Unit> {
        c() {
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(Unit r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r1, @Nullable String r2, @NotNull Object... r3) {
            Intrinsics.checkNotNullParameter(r3, "ext");
            ToastUtils.l(com.yy.base.g.b, R.string.check_network_and_retry);
        }

        public void a(@Nullable Unit r1, @NotNull Object... r2) {
            Intrinsics.checkNotNullParameter(r2, "ext");
        }
    }

    public static final class d implements com.yy.appbase.callback.b<Unit> {
        d() {
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(Unit r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r1, @Nullable String r2, @NotNull Object... r3) {
            Intrinsics.checkNotNullParameter(r3, "ext");
            ToastUtils.l(com.yy.base.g.b, R.string.check_network_and_retry);
        }

        public void a(@Nullable Unit r1, @NotNull Object... r2) {
            Intrinsics.checkNotNullParameter(r2, "ext");
        }
    }

    public static final class e implements com.yy.appbase.callback.b<Unit> {
        final /* synthetic */ TagDetailPageVM a;
        final /* synthetic */ boolean b;

        e(TagDetailPageVM r1, boolean r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(Unit r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r1, @Nullable String r2, @NotNull Object... r3) {
            Intrinsics.checkNotNullParameter(r3, "ext");
            ToastUtils.l(com.yy.base.g.b, R.string.tip_bbs_failed_to_follow);
            androidx.lifecycle.t r4 = TagDetailPageVM.i(this.a);
            if (this.b == false) goto L5;
            FollowState r5 = FollowState.UNFOLLOW;
        L6:
            r4.n(r5);
            return;
        L5:
            r5 = FollowState.FOLLOWING;
            goto L6
        }

        public void a(@Nullable Unit r3, @NotNull Object... r4) {
            Intrinsics.checkNotNullParameter(r4, "ext");
            androidx.lifecycle.t r5 = TagDetailPageVM.i(this.a);
            if (this.b == false) goto L5;
            FollowState r6 = FollowState.FOLLOWING;
        L6:
            r5.n(r6);
            com.yy.framework.core.y r7 = com.yy.framework.core.y.a(a1.a.v());
            r7.b = new Pair(TagDetailPageVM.e(this.a), Boolean.valueOf(this.b));
            com.yy.framework.core.z.i().l(r7);
            return;
        L5:
            r6 = FollowState.UNFOLLOW;
            goto L6
        }
    }

    @SourceDebugExtension
    public static final class f implements com.yy.appbase.callback.b<GetTagPageRes> {
        final /* synthetic */ TagDetailPageVM a;
        final /* synthetic */ boolean b;
        final /* synthetic */ int c;
        final /* synthetic */ String d;

        f(TagDetailPageVM r1, boolean r2, int r3, String r4) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r4;
        }

        public static /* synthetic */ void a(boolean r0, int r1, TagDetailPageVM r2, List r3, GetTagPageRes r4) {
            d(r0, r1, r2, r3, r4);
        }

        public static /* synthetic */ void b(boolean r0, TagDetailPageVM r1, List r2, GetTagPageRes r3, GetTagPageRes r4, String r5) {
            e(r0, r1, r2, r3, r4, r5);
        }

        private static final void d(boolean r7, int r8, TagDetailPageVM r9, List r10, GetTagPageRes r11) {
            Intrinsics.checkNotNullParameter(r9, "this$0");
            Intrinsics.checkNotNullParameter(r10, "$dataList");
            Intrinsics.checkNotNullParameter(r11, "$it");
            if (r7 == true) goto L6;
            if (r8 != 0) goto L6;
            BasePostInfo r6 = r9.D();
        L7:
            r10.addAll(k.a.b(r11, TagDetailPageVM.l(r9), TagDetailPageVM.g(r9), TagDetailPageVM.e(r9), r6));
            r9.R(null);
            return;
        L6:
            r6 = null;
            goto L7
        }

        private static final void e(boolean r7, TagDetailPageVM r8, List r9, GetTagPageRes r10, GetTagPageRes r11, String r12) {
            Intrinsics.checkNotNullParameter(r8, "this$0");
            Intrinsics.checkNotNullParameter(r9, "$dataList");
            Intrinsics.checkNotNullParameter(r10, "$it");
            Intrinsics.checkNotNullParameter(r12, "$tagId");
            if (r7 == true) goto L8;
            com.yy.hiyo.bbs.bussiness.tag.bean.v r0 = TagDetailPageVM.k(r8);
            if (r0 != null) goto L7;
            Intrinsics.x("pageInfo");
            r0 = null;
        L7:
            TagDetailPageVM.o(r8, new com.yy.hiyo.bbs.bussiness.tag.bean.u(r9, r0, null, 4, null));
        L8:
            j0 r13 = TagDetailPageVM.c(r8, r10);
            if (r13 == null) goto L11;
            TagDetailPageVM.a(r8, r13.e(), r13.f(), r13);
        L11:
            TagDetailPageVM.b(r8, r11);
            List<UserInfo> r14 = r10.admins;
            if (r14 != null) goto L14;
        L17:
            boolean r15 = true;
        L18:
            if (r15 == false) goto L22;
            com.yy.hiyo.bbs.base.service.j r16 = TagDetailPageVM.m(r8);
            if (r16 == null) goto L33;
            r16.Ij(r12);
            return;
        L33:
            return;
        L22:
            List<UserInfo> r17 = r10.admins;
            if (r17 == null) goto L35;
            ArrayList r18 = new ArrayList();
            Iterator<T> r19 = r17.iterator();
        L26:
            if (r19.hasNext() == false) goto L28;
            UserInfo r110 = (UserInfo) r19.next();
            Intrinsics.checkNotNullExpressionValue(r110, "info");
            r18.add(TagDetailPageVM.d(r8, r110));
            goto L26
        L28:
            ((com.yy.appbase.service.g0) ServiceManagerProxy.getService(com.yy.appbase.service.g0.class)).fv(r18);
            com.yy.hiyo.bbs.base.service.j r20 = TagDetailPageVM.m(r8);
            if (r20 == null) goto L36;
            r20.Jf(r12, r18);
            return;
        L36:
            return;
        L35:
            return;
        L14:
            if (r14.isEmpty() == true) goto L17;
            r15 = false;
            goto L18
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(GetTagPageRes r1, Object[] r2) {
            c(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r1, @Nullable String r2, @NotNull Object... r3) {
            Intrinsics.checkNotNullParameter(r3, "ext");
            TagDetailPageVM.f(this.a).n(Integer.valueOf(r1));
        }

        public void c(@Nullable final GetTagPageRes r12, @NotNull Object... r13) {
            Intrinsics.checkNotNullParameter(r13, "ext");
            if (r12 == null) goto L9;
            final TagDetailPageVM r14 = this.a;
            final boolean r0 = this.b;
            final int r3 = this.c;
            final String r7 = this.d;
            com.yy.hiyo.bbs.bussiness.tag.bean.v r1 = TagDetailPageVM.k(r14);
            if (r1 != null) goto L7;
            Intrinsics.x("pageInfo");
            r1 = null;
        L7:
            Long r2 = r12.page.offset;
            Intrinsics.checkNotNullExpressionValue(r2, "it.page.offset");
            r1.g(r2.longValue());
            Long r4 = r12.page.total;
            Intrinsics.checkNotNullExpressionValue(r4, "it.page.total");
            r1.i(r4.longValue());
            Long r5 = r12.page.snap;
            Intrinsics.checkNotNullExpressionValue(r5, "it.page.snap");
            r1.h(r5.longValue());
            final ArrayList r8 = new ArrayList();
            com.yy.base.taskexecutor.u.t(new h0(r0, r3, r14, r8, r12), new i0(r0, r14, r8, r12, r12, r7));
            return;
        }
    }

    public static final class g implements com.yy.appbase.callback.b<Unit> {
        final /* synthetic */ TagDetailPageVM a;

        g(TagDetailPageVM r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(Unit r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r1, @Nullable String r2, @NotNull Object... r3) {
            Intrinsics.checkNotNullParameter(r3, "ext");
            TagDetailPageVM.j(this.a).n(Boolean.FALSE);
        }

        public void a(@Nullable Unit r1, @NotNull Object... r2) {
            Intrinsics.checkNotNullParameter(r2, "ext");
            TagDetailPageVM.j(this.a).n(Boolean.TRUE);
        }
    }

    static {
        u = new a(null);
    }

    public TagDetailPageVM() {
        this.a = kotlin.k.b(TagDetailPageVM$tagPageService$2.INSTANCE);
        this.b = kotlin.k.b(TagDetailPageVM$tagInfoService$2.INSTANCE);
        this.d = new androidx.lifecycle.t();
        this.e = new androidx.lifecycle.t();
        this.f = new androidx.lifecycle.t();
        this.g = new androidx.lifecycle.t();
        this.h = new androidx.lifecycle.t();
        this.i = new androidx.lifecycle.t();
        this.j = new androidx.lifecycle.t();
        this.k = "";
        this.m = new CopyOnWriteArrayList();
        this.n = true;
        this.r = new ArrayList();
        this.s = new androidx.lifecycle.t();
    }

    private final com.yy.hiyo.bbs.base.service.j G() {
        return (com.yy.hiyo.bbs.base.service.j) this.b.getValue();
    }

    private final void J(String r11, PostInfo r12, boolean r13, int r14) {
        if (r13 == true) goto L4;
        this.m.clear();
    L4:
        g0 r1 = K();
        com.yy.hiyo.bbs.bussiness.tag.bean.v r0 = this.c;
        if (r0 != null) goto L7;
        Intrinsics.x("pageInfo");
        r0 = null;
    L7:
        r1.a(r11, r12, r0, this.n, r14, this.o, null, new f(this, r13, r14, r11));
    }

    private final g0 K() {
        return (g0) this.a.getValue();
    }

    public static final /* synthetic */ void a(TagDetailPageVM r0, TagBean r1, String r2, j0 r3) {
        r0.p(r1, r2, r3);
    }

    public static final /* synthetic */ void b(TagDetailPageVM r0, GetTagPageRes r1) {
        r0.q(r1);
    }

    public static final /* synthetic */ j0 c(TagDetailPageVM r0, GetTagPageRes r1) {
        return r0.r(r1);
    }

    public static final /* synthetic */ UserInfoKS d(TagDetailPageVM r0, UserInfo r1) {
        return r0.s(r1);
    }

    public static final /* synthetic */ String e(TagDetailPageVM r0) {
        return r0.k;
    }

    public static final /* synthetic */ androidx.lifecycle.t f(TagDetailPageVM r0) {
        return r0.g;
    }

    public static final /* synthetic */ TagBean g(TagDetailPageVM r0) {
        return r0.l;
    }

    public static final /* synthetic */ androidx.lifecycle.t h(TagDetailPageVM r0) {
        return r0.h;
    }

    public static final /* synthetic */ androidx.lifecycle.t i(TagDetailPageVM r0) {
        return r0.i;
    }

    public static final /* synthetic */ androidx.lifecycle.t j(TagDetailPageVM r0) {
        return r0.j;
    }

    public static final /* synthetic */ com.yy.hiyo.bbs.bussiness.tag.bean.v k(TagDetailPageVM r0) {
        return r0.c;
    }

    public static final /* synthetic */ CopyOnWriteArrayList l(TagDetailPageVM r0) {
        return r0.m;
    }

    public static final /* synthetic */ com.yy.hiyo.bbs.base.service.j m(TagDetailPageVM r0) {
        return r0.G();
    }

    public static final /* synthetic */ androidx.lifecycle.t n(TagDetailPageVM r0) {
        return r0.f;
    }

    public static final /* synthetic */ void o(TagDetailPageVM r0, com.yy.hiyo.bbs.bussiness.tag.bean.u r1) {
        r0.q = r1;
    }

    private final void p(TagBean r5, String r6, j0 r7) {
        ((com.yy.appbase.service.g0) ServiceManagerProxy.getService(com.yy.appbase.service.g0.class)).EB(r5.getMCreator(), new b(this, r5, r6, r7));
        this.l = r5;
    }

    private final void q(GetTagPageRes r4) {
        List<Contributor> r5 = r4.contributors;
        if (r5 != null) goto L5;
        return;
    L5:
        if (r5.size() <= 0) goto L14;
        this.r.clear();
        Iterator<T> r6 = r5.iterator();
    L8:
        if (r6.hasNext() == false) goto L10;
        Contributor r0 = (Contributor) r6.next();
        List<String> r1 = this.r;
        String r2 = r0.user.avatar;
        Intrinsics.checkNotNullExpressionValue(r2, "it.user.avatar");
        r1.add(r2);
        com.yy.base.logger.m.l("TagDetailPageVM", "buildContributorListData", new Object[0]);
        goto L8
    L10:
        this.s.q(this.r);
        return;
    }

    private final j0 r(GetTagPageRes r15) {
        Tag r0 = r15.tag;
        Long r1 = null;
        if (r0 == null) goto L32;
        TagBean r8 = com.yy.hiyo.bbs.bussiness.common.r.t(com.yy.hiyo.bbs.bussiness.common.r.a, r0, null, 2, null);
        ArrayList r7 = new ArrayList();
        ArrayList r10 = new ArrayList();
        ArrayList r13 = new ArrayList();
        TagDynamic r2 = r15.dynamic;
        if (r2 == null) goto L12;
        List<UserInfo> r3 = r2.users;
        if (r3 == null) goto L12;
        Intrinsics.checkNotNullExpressionValue(r3, "users");
        Iterator<UserInfo> r4 = r3.iterator();
    L10:
        if (r4.hasNext() == false) goto L12;
        String r5 = r4.next().avatar;
        Intrinsics.checkNotNullExpressionValue(r5, "user.avatar");
        r7.add(r5);
    L12:
        List<UserData> r6 = r15.game_rank;
        if (r6 == null) goto L18;
        Intrinsics.checkNotNullExpressionValue(r6, "game_rank");
        Iterator<UserData> r9 = r6.iterator();
    L16:
        if (r9.hasNext() == false) goto L18;
        UserData r11 = r9.next();
        com.yy.hiyo.bbs.bussiness.videolist.g.a r12 = new com.yy.hiyo.bbs.bussiness.videolist.g.a();
        String r14 = r11.avatar;
        Intrinsics.checkNotNullExpressionValue(r14, "user.avatar");
        r12.b(r14);
        r10.add(r12);
    L18:
        List<Integer> r16 = r15.tag_types;
        if (r16 == null) goto L24;
        Intrinsics.checkNotNullExpressionValue(r16, "tag_types");
        Iterator<Integer> r17 = r16.iterator();
    L22:
        if (r17.hasNext() == false) goto L24;
        Integer r18 = r17.next();
        Intrinsics.checkNotNullExpressionValue(r18, "type");
        r13.add(r18);
    L24:
        ActivityBean r19 = com.yy.hiyo.bbs.bussiness.common.r.a.c(r15.activity_info);
        TagDynamic r20 = r15.dynamic;
        if (r20 == null) goto L27;
        r1 = r20.joined;
    L27:
        if (r1 != null) goto L29;
        long r21 = 0;
    L30:
        String r110 = r15.token;
        Intrinsics.checkNotNullExpressionValue(r110, "data.token");
        return new j0(r21, r7, r8, r19, r10, r110, null, r13);
    L29:
        Intrinsics.checkNotNullExpressionValue(r1, "data.dynamic?.joined ?: 0L");
        r21 = r1.longValue();
        goto L30
    L32:
        return null;
    }

    private final UserInfoKS s(UserInfo r4) {
        com.yy.appbase.service.g0 r0 = (com.yy.appbase.service.g0) ServiceManagerProxy.getService(com.yy.appbase.service.g0.class);
        Long r1 = r4.uid;
        Intrinsics.checkNotNullExpressionValue(r1, "bean.uid");
        UserInfoKS r2 = r0.u3(r1.longValue());
        Intrinsics.checkNotNullExpressionValue(r2, "getService(IUserInfoServ…   .getUserInfo(bean.uid)");
        r2.setValue("nick", r4.nick);
        r2.setValue("avatar", r4.avatar);
        r2.setValue("sex", Integer.valueOf((int) r4.sex.longValue()));
        r2.setValue("birthday", r4.birthday);
        if (TextUtils.isEmpty(r4.country) == true) goto L6;
        r2.setValue("country", r4.country);
    L6:
        if (TextUtils.isEmpty(r4.region) == true) goto L8;
        r2.setValue("region", r4.region);
    L8:
        return r2;
    }

    @Nullable
    public final com.yy.hiyo.bbs.bussiness.tag.bean.u<com.yy.hiyo.bbs.base.bean.e0> A() {
        return this.q;
    }

    @NotNull
    public final androidx.lifecycle.t<com.yy.hiyo.bbs.bussiness.tag.bean.u<com.yy.hiyo.bbs.base.bean.e0>> B() {
        return this.e;
    }

    @NotNull
    public final androidx.lifecycle.t<com.yy.hiyo.bbs.bussiness.tag.bean.u<com.yy.hiyo.bbs.base.bean.e0>> C() {
        return this.d;
    }

    @Nullable
    public final BasePostInfo D() {
        return this.t;
    }

    @NotNull
    public final androidx.lifecycle.t<FollowState> E() {
        return this.i;
    }

    @NotNull
    public final androidx.lifecycle.t<Triple<UserInfoKS, TagBean, String>> F() {
        return this.h;
    }

    @NotNull
    public final androidx.lifecycle.t<j0> H() {
        return this.f;
    }

    public final void I(@NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, "tagId");
        P(r4);
        this.c = new com.yy.hiyo.bbs.bussiness.tag.bean.v();
        J(r4, null, false, this.p);
    }

    @NotNull
    public final androidx.lifecycle.t<Boolean> L() {
        return this.j;
    }

    @Nullable
    public final UserInfoKS M() {
        return this.o;
    }

    public final void N() {
        J(this.k, null, true, this.p);
    }

    public final void O() {
        Triple<UserInfoKS, TagBean, String> r0 = this.h.f();
        if (r0 == null) goto L24;
        com.yy.hiyo.bbs.base.service.j r1 = G();
        if (r1 == null) goto L25;
        UserInfoKS r2 = r0.getFirst();
        if (r2 == null) goto L9;
        long r3 = r2.uid;
    L10:
        UserInfoKS r4 = r0.getFirst();
        String r5 = "";
        if (r4 == null) goto L14;
        String r6 = r4.nick;
        if (r6 == null) goto L14;
    L15:
        Intrinsics.checkNotNullExpressionValue(r6, "tagData.first?.nick ?: \"\"");
        UserInfoKS r7 = r0.getFirst();
        if (r7 == null) goto L18;
        String r8 = r7.avatar;
    L19:
        if (r8 == null) goto L22;
        Intrinsics.checkNotNullExpressionValue(r8, "tagData.first?.avatar ?: \"\"");
        r5 = r8;
    L22:
        r1.iC(r3, r6, r5, r0.getSecond(), new g(this));
        return;
    L18:
        r8 = null;
    L14:
        r6 = "";
        goto L15
    L9:
        r3 = 0;
        goto L10
    L25:
        return;
    }

    public final void P(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "tagId");
        this.k = r2;
    }

    public final void Q(boolean r1) {
        this.n = r1;
    }

    public final void R(@Nullable BasePostInfo r1) {
        this.t = r1;
    }

    public final void S(@Nullable UserInfoKS r1) {
        this.o = r1;
    }

    public final void t() {
        com.yy.hiyo.bbs.base.service.j r0 = G();
        if (r0 == null) goto L6;
        r0.eI(this.k, new c());
        return;
    }

    public final void u() {
        com.yy.hiyo.bbs.base.service.j r0 = G();
        if (r0 == null) goto L6;
        r0.iL(this.k, new d());
        return;
    }

    public final void v(boolean r5) {
        this.i.n(FollowState.LOADING);
        com.yy.hiyo.bbs.base.service.j r0 = G();
        if (r0 == null) goto L6;
        r0.Fy(this.k, !r5, new e(this, r5));
        return;
    }

    @NotNull
    public final androidx.lifecycle.t<List<String>> w() {
        return this.s;
    }

    @NotNull
    public final String x() {
        return this.k;
    }

    @Nullable
    public final TagBean y() {
        return this.l;
    }

    @NotNull
    public final androidx.lifecycle.t<Integer> z() {
        return this.g;
    }
}
