package com.yy.hiyo.bbs.bussiness.tag.tagdetail.tab;

import androidx.lifecycle.t;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.hiyo.bbs.base.bean.TagBean;
import com.yy.hiyo.bbs.base.bean.e0;
import com.yy.hiyo.bbs.base.bean.postinfo.BasePostInfo;
import com.yy.hiyo.bbs.bussiness.tag.bean.u;
import com.yy.hiyo.bbs.bussiness.tag.bean.v;
import com.yy.hiyo.bbs.bussiness.tag.tagdetail.filter.PostFilterParam;
import com.yy.hiyo.bbs.bussiness.tag.tagdetail.filter.SexOption;
import com.yy.hiyo.bbs.bussiness.tag.tagdetail.g0;
import com.yy.hiyo.bbs.bussiness.tag.tagdetail.j0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.collections.r;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.bbs.srv.mgr.Contributor;
import net.ihago.bbs.srv.mgr.GetTagPageRes;
import net.ihago.bbs.srv.mgr.PostInfo;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public class TagDetailTabModel {
    private final int a;

    @Nullable
    private final TagBean b;

    @NotNull
    private final kotlin.j c;
    private v d;

    @NotNull
    private String e;
    private boolean f;

    @Nullable
    private UserInfoKS g;

    @Nullable
    private PostFilterParam h;

    @NotNull
    private final CopyOnWriteArrayList<BasePostInfo> i;

    @NotNull
    private final t<u<e0>> j;

    @NotNull
    private final t<u<e0>> k;

    @NotNull
    private final t<j0> l;

    @NotNull
    private final t<Integer> m;

    @NotNull
    private final List<String> n;

    @NotNull
    private final t<List<String>> o;
    private long p;
    private long q;

    @SourceDebugExtension
    public static final class a implements com.yy.appbase.callback.b<GetTagPageRes> {
        final /* synthetic */ int a;
        final /* synthetic */ TagDetailTabModel b;
        final /* synthetic */ String c;
        final /* synthetic */ boolean d;

        /* JADX INFO: renamed from: com.yy.hiyo.bbs.bussiness.tag.tagdetail.tab.TagDetailTabModel$a$a, reason: collision with other inner class name */
        @SourceDebugExtension
        public static final class RunnableC1130a implements Runnable {
            final /* synthetic */ GetTagPageRes a;
            final /* synthetic */ TagDetailTabModel b;
            final /* synthetic */ boolean c;

            public RunnableC1130a(GetTagPageRes r1, TagDetailTabModel r2, boolean r3) {
                this.a = r1;
                this.b = r2;
                this.c = r3;
            }

            @Override // java.lang.Runnable
            public final void run() {
                ArrayList r0 = new ArrayList();
                r0.addAll(com.yy.hiyo.bbs.bussiness.tag.tagdetail.k.c(com.yy.hiyo.bbs.bussiness.tag.tagdetail.k.a, this.a, TagDetailTabModel.g(this.b), this.b.o(), TagDetailTabModel.b(this.b), null, 16, null));
                v r2 = null;
                if (this.c == false) goto L13;
                if (TagDetailTabModel.e(this.b) == 0) goto L7;
                com.yy.hiyo.bbs.base.a r1 = com.yy.hiyo.bbs.base.a.a;
                long r8 = TagDetailTabModel.e(this.b);
                String r10 = this.a.token;
                Intrinsics.checkNotNullExpressionValue(r10, "it.token");
                r1.h(3, r8, r10);
                TagDetailTabModel.j(this.b, 0);
            L7:
                com.yy.base.logger.m.l("TagDetailTabModel", "getTagPageInfo load more data size=" + r0.size(), new Object[0]);
                t r3 = TagDetailTabModel.d(this.b);
                v r6 = TagDetailTabModel.f(this.b);
                if (r6 != null) goto L10;
                Intrinsics.x("pageInfo");
            L11:
                String r4 = this.a.token;
                Intrinsics.checkNotNullExpressionValue(r4, "it.token");
                u r5 = new u(r0, r2, r4);
            L20:
                r3.n(r5);
                return;
            L10:
                r2 = r6;
                goto L11
            L13:
                if (TagDetailTabModel.h(this.b) == 0) goto L15;
                com.yy.hiyo.bbs.base.a r7 = com.yy.hiyo.bbs.base.a.a;
                long r9 = TagDetailTabModel.h(this.b);
                String r11 = this.a.token;
                Intrinsics.checkNotNullExpressionValue(r11, "it.token");
                r7.j(3, r9, r11);
                TagDetailTabModel.k(this.b, 0);
            L15:
                r3 = TagDetailTabModel.i(this.b);
                v r12 = TagDetailTabModel.f(this.b);
                if (r12 != null) goto L18;
                Intrinsics.x("pageInfo");
            L19:
                String r13 = this.a.token;
                Intrinsics.checkNotNullExpressionValue(r13, "it.token");
                r5 = new u(r0, r2, r13);
                goto L20
            L18:
                r2 = r12;
                goto L19
            }
        }

        a(int r1, TagDetailTabModel r2, String r3, boolean r4) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r4;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(GetTagPageRes r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r7, @Nullable String r8, @NotNull Object... r9) {
            Intrinsics.checkNotNullParameter(r9, "ext");
            com.yy.base.logger.m.l("TagDetailTabModel", "getTagPageInfo onFail=" + r7 + ", " + r8 + ", tagId=" + this.c, new Object[0]);
            if (this.d == false) goto L5;
            TagDetailTabModel.j(this.b, 0);
            TagDetailTabModel.d(this.b).n(new u(r.m(), new v(), null, 4, null));
            return;
        L5:
            TagDetailTabModel.k(this.b, 0);
            TagDetailTabModel.c(this.b).n(Integer.valueOf(r7));
        }

        public void a(@Nullable GetTagPageRes r9, @NotNull Object... r10) {
            Intrinsics.checkNotNullParameter(r10, "ext");
            if (r9 == null) goto L13;
            int r11 = this.a;
            TagDetailTabModel r0 = this.b;
            String r1 = this.c;
            boolean r2 = this.d;
            StringBuilder r3 = new StringBuilder();
            r3.append("getTagPageInfo tagPageTabType=");
            r3.append(r11);
            r3.append(", offset=");
            v r12 = TagDetailTabModel.f(r0);
            v r4 = null;
            if (r12 != null) goto L7;
            Intrinsics.x("pageInfo");
            r12 = null;
        L7:
            r3.append(r12.b());
            r3.append(",tagId= ");
            r3.append(r1);
            com.yy.base.logger.m.l("TagDetailTabModel", r3.toString(), new Object[0]);
            v r13 = TagDetailTabModel.f(r0);
            if (r13 != null) goto L10;
            Intrinsics.x("pageInfo");
        L11:
            Long r14 = r9.page.offset;
            Intrinsics.checkNotNullExpressionValue(r14, "it.page.offset");
            r4.g(r14.longValue());
            Long r15 = r9.page.total;
            Intrinsics.checkNotNullExpressionValue(r15, "it.page.total");
            r4.i(r15.longValue());
            Long r16 = r9.page.snap;
            Intrinsics.checkNotNullExpressionValue(r16, "it.page.snap");
            r4.h(r16.longValue());
            TagDetailTabModel.a(r0, r9);
            com.yy.base.taskexecutor.u.T(new RunnableC1130a(r9, r0, r2), 0, com.yy.weight.extensions.a.C2724a.b.a());
            return;
        L10:
            r4 = r13;
            goto L11
        }
    }

    public TagDetailTabModel(int r1, @Nullable TagBean r2) {
        this.a = r1;
        this.b = r2;
        this.c = kotlin.k.b(TagDetailTabModel$tagPageService$2.INSTANCE);
        this.e = "";
        this.f = true;
        this.i = new CopyOnWriteArrayList();
        this.j = new t();
        this.k = new t();
        this.l = new t();
        this.m = new t();
        this.n = new ArrayList();
        this.o = new t();
    }

    public static final /* synthetic */ void a(TagDetailTabModel r0, GetTagPageRes r1) {
        r0.l(r1);
    }

    public static final /* synthetic */ String b(TagDetailTabModel r0) {
        return r0.e;
    }

    public static final /* synthetic */ t c(TagDetailTabModel r0) {
        return r0.m;
    }

    public static final /* synthetic */ t d(TagDetailTabModel r0) {
        return r0.k;
    }

    public static final /* synthetic */ long e(TagDetailTabModel r2) {
        return r2.q;
    }

    public static final /* synthetic */ v f(TagDetailTabModel r0) {
        return r0.d;
    }

    public static final /* synthetic */ CopyOnWriteArrayList g(TagDetailTabModel r0) {
        return r0.i;
    }

    public static final /* synthetic */ long h(TagDetailTabModel r2) {
        return r2.p;
    }

    public static final /* synthetic */ t i(TagDetailTabModel r0) {
        return r0.j;
    }

    public static final /* synthetic */ void j(TagDetailTabModel r0, long r1) {
        r0.q = r1;
    }

    public static final /* synthetic */ void k(TagDetailTabModel r0, long r1) {
        r0.p = r1;
    }

    private final void l(GetTagPageRes r4) {
        if (this.a != 2) goto L15;
        List<Contributor> r5 = r4.contributors;
        if (r5 != null) goto L7;
        return;
    L7:
        if (r5.size() <= 0) goto L17;
        this.n.clear();
        Iterator<T> r6 = r5.iterator();
    L10:
        if (r6.hasNext() == false) goto L12;
        Contributor r0 = (Contributor) r6.next();
        List<String> r1 = this.n;
        String r2 = r0.user.avatar;
        Intrinsics.checkNotNullExpressionValue(r2, "it.user.avatar");
        r1.add(r2);
        com.yy.base.logger.m.l("TagDetailTabModel", "buildContributorListData", new Object[0]);
        goto L10
    L12:
        this.o.q(this.n);
        return;
    L17:
        return;
    }

    private final void r(String r13, PostInfo r14, boolean r15, int r16, UserInfoKS r17, PostFilterParam r18) {
        if (r15 == true) goto L5;
        this.i.clear();
    L5:
        g0 r3 = u();
        v r2 = this.d;
        if (r2 != null) goto L8;
        Intrinsics.x("pageInfo");
        r2 = null;
    L8:
        r3.a(r13, r14, r2, this.f, r16, r17, r18, new a(r16, this, r13, r15));
    }

    public static /* synthetic */ void t(TagDetailTabModel r0, String r1, boolean r2, int r3, Object r4) {
        if (r4 != null) goto L9;
        if ((r3 & 2) == 0) goto L6;
        r2 = false;
    L6:
        r0.s(r1, r2);
        return;
    L9:
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getTagPageInfo");
    }

    private final g0 u() {
        return (g0) this.c.getValue();
    }

    public final void A(@Nullable UserInfoKS r1) {
        this.g = r1;
    }

    @NotNull
    public final t<List<String>> m() {
        return this.o;
    }

    @NotNull
    public final t<u<e0>> n() {
        return this.k;
    }

    @Nullable
    public final TagBean o() {
        return this.b;
    }

    @NotNull
    public final t<u<e0>> p() {
        return this.j;
    }

    @NotNull
    public final t<j0> q() {
        return this.l;
    }

    public final void s(@NotNull String r8, boolean r9) {
        Intrinsics.checkNotNullParameter(r8, "tagId");
        if (r9 == false) goto L5;
        long r0 = System.currentTimeMillis();
        this.p = r0;
        com.yy.hiyo.bbs.base.a.a.i(3, r0);
    L5:
        w(r8);
        this.d = new v();
        r(r8, null, false, this.a, this.g, this.h);
    }

    public final void v() {
        long r0 = System.currentTimeMillis();
        this.q = r0;
        com.yy.hiyo.bbs.base.a.a.g(3, r0);
        r(this.e, null, true, this.a, this.g, this.h);
    }

    public final void w(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "tagId");
        this.e = r2;
    }

    public final void x(boolean r1) {
        this.f = r1;
    }

    public final void y(@NotNull v r6) {
        Intrinsics.checkNotNullParameter(r6, "info");
        v r0 = new v();
        this.d = r0;
        r0.g(r6.b());
        v r1 = this.d;
        v r2 = null;
        if (r1 != null) goto L5;
        Intrinsics.x("pageInfo");
        r1 = null;
    L5:
        r1.i(r6.d());
        v r3 = this.d;
        if (r3 != null) goto L8;
        Intrinsics.x("pageInfo");
    L9:
        r2.h(r6.c());
        return;
    L8:
        r2 = r3;
        goto L9
    }

    public final void z(@NotNull PostFilterParam r3) {
        Intrinsics.checkNotNullParameter(r3, "filterParam");
        if (r3.d() == false) goto L5;
    L17:
        this.h = r3;
        return;
    L5:
        if (r3.c() != SexOption.ALL) goto L17;
        Integer r0 = (Integer) r3.b().c();
        int r1 = PostFilterParam.f;
        if (r0 == null) goto L17;
        if (r0.intValue() != r1) goto L17;
        Integer r2 = (Integer) r3.b().d();
        int r4 = PostFilterParam.g;
        if (r2 == null) goto L17;
        if (r2.intValue() != r4) goto L17;
        r3 = null;
        goto L17
    }
}
