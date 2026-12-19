package com.yy.hiyo.bbs.bussiness.tag.topicsquare.squares;

import androidx.annotation.MainThread;
import androidx.lifecycle.LiveData;
import co.touchlab.stately.collections.IsoMutableSet;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.squareup.wire.AndroidMessage;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.utils.x0;
import com.yy.hiyo.bbs.a1;
import com.yy.hiyo.bbs.base.bean.FromType;
import com.yy.hiyo.bbs.base.bean.b1;
import common.Page;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.bbs.srv.mgr.GetTagSquareReq;
import net.ihago.bbs.srv.mgr.GetTagSquareRes;
import net.ihago.bbs.srv.mgr.LabelTab;
import net.ihago.bbs.srv.mgr.TabType;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class TagSquareModel2 {

    @NotNull
    private final com.yy.appbase.safelivedata.a<List<k>> a;

    @NotNull
    private final Map<String, com.yy.appbase.safelivedata.a<Pair<com.yy.hiyo.bbs.bussiness.tag.bean.v, com.yy.architecture.c<List<Object>>>>> b;

    @NotNull
    private final Map<k, String> c;
    private b1 d;
    private int e;

    @NotNull
    private final com.yy.framework.core.t f;

    public static final class a implements androidx.lifecycle.u<Boolean> {
        final /* synthetic */ com.yy.hiyo.bbs.base.service.b a;
        final /* synthetic */ LiveData<Boolean> b;
        final /* synthetic */ List<k>[] c;
        final /* synthetic */ TagSquareModel2 d;

        a(com.yy.hiyo.bbs.base.service.b r1, LiveData<Boolean> r2, List<k>[] r3, TagSquareModel2 r4) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r4;
        }

        public void a(@Nullable Boolean r18) {
            if (com.yy.appbase.extension.a.a(r18) == false) goto L5;
            String r11 = x0.k(R.string.title_bbs_tag_square_hot);
            Intrinsics.checkNotNullExpressionValue(r11, "getString(R.string.title_bbs_tag_square_hot)");
            String r4 = x0.k(R.string.title_bbs_tag_square_new);
            Intrinsics.checkNotNullExpressionValue(r4, "getString(R.string.title_bbs_tag_square_new)");
            String r3 = x0.k(R.string.title_bbs_tag_square_followed);
            Intrinsics.checkNotNullExpressionValue(r3, "getString(R.string.title_bbs_tag_square_followed)");
            String r5 = x0.k(R.string.title_bbs_tag_square_created);
            Intrinsics.checkNotNullExpressionValue(r5, "getString(R.string.title_bbs_tag_square_created)");
            String r6 = x0.k(R.string.title_bbs_tag_square_recent_use);
            Intrinsics.checkNotNullExpressionValue(r6, "getString(R.string.title…bs_tag_square_recent_use)");
            List r1 = kotlin.collections.r.p(new k[]{new k("HOT", r11, TabType.TAB_TYPE_HOT.getValue(), ""), new k("NEW", r4, TabType.TAB_TYPE_NEW.getValue(), ""), new k("FOLLOWED", r3, TabType.TAB_TYPE_FOLLOW.getValue(), ""), new k("CREATED", r5, TabType.TAB_TYPE_MY_CREATE.getValue(), ""), new k("RECENT_USE", r6, TabType.TAB_TYPE_RECENTLY_USED.getValue(), "")});
        L13:
            TagSquareModel2.e(this.c, this.d, new com.yy.architecture.c.C0796c(r1), 0);
            this.b.o(this);
            return;
        L5:
            com.yy.hiyo.bbs.base.bean.b r2 = this.a.w1().f();
            if (r2 == null) goto L8;
            Boolean r7 = Boolean.valueOf(r2.A());
        L10:
            if (com.yy.appbase.extension.a.a(r7) == false) goto L12;
            String r13 = x0.k(R.string.title_bbs_tag_square_hot);
            Intrinsics.checkNotNullExpressionValue(r13, "getString(R.string.title_bbs_tag_square_hot)");
            String r8 = x0.k(R.string.title_bbs_tag_square_new);
            Intrinsics.checkNotNullExpressionValue(r8, "getString(R.string.title_bbs_tag_square_new)");
            String r9 = x0.k(R.string.title_bbs_tag_square_followed);
            Intrinsics.checkNotNullExpressionValue(r9, "getString(R.string.title_bbs_tag_square_followed)");
            String r10 = x0.k(R.string.title_bbs_tag_square_recent_use);
            Intrinsics.checkNotNullExpressionValue(r10, "getString(R.string.title…bs_tag_square_recent_use)");
            r1 = kotlin.collections.r.p(new k[]{new k("HOT", r13, TabType.TAB_TYPE_HOT.getValue(), ""), new k("NEW", r8, TabType.TAB_TYPE_NEW.getValue(), ""), new k("FOLLOWED", r9, TabType.TAB_TYPE_FOLLOW.getValue(), ""), new k("RECENT_USE", r10, TabType.TAB_TYPE_RECENTLY_USED.getValue(), "")});
            goto L13
        L12:
            String r12 = x0.k(R.string.title_bbs_tag_square_hot);
            Intrinsics.checkNotNullExpressionValue(r12, "getString(R.string.title_bbs_tag_square_hot)");
            String r14 = x0.k(R.string.title_bbs_tag_square_followed);
            Intrinsics.checkNotNullExpressionValue(r14, "getString(R.string.title_bbs_tag_square_followed)");
            String r15 = x0.k(R.string.title_bbs_tag_square_recent_use);
            Intrinsics.checkNotNullExpressionValue(r15, "getString(R.string.title…bs_tag_square_recent_use)");
            r1 = kotlin.collections.r.p(new k[]{new k("HOT", r12, TabType.TAB_TYPE_HOT.getValue(), ""), new k("FOLLOWED", r14, TabType.TAB_TYPE_FOLLOW.getValue(), ""), new k("RECENT_USE", r15, TabType.TAB_TYPE_RECENTLY_USED.getValue(), "")});
            goto L13
        L8:
            r7 = null;
            goto L10
        }

        @Override // androidx.lifecycle.u
        public /* bridge */ /* synthetic */ void onChanged(Boolean r1) {
            a(r1);
        }
    }

    @SourceDebugExtension
    public static final class b implements com.yy.appbase.callback.b<GetTagSquareRes> {
        final /* synthetic */ List<k>[] a;
        final /* synthetic */ TagSquareModel2 b;

        b(List<k>[] r1, TagSquareModel2 r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(GetTagSquareRes r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r3, @Nullable String r4, @NotNull Object... r5) {
            Intrinsics.checkNotNullParameter(r5, "ext");
            TagSquareModel2.e(this.a, this.b, new com.yy.architecture.c.a(new Exception(r4)), 1);
        }

        public void a(@Nullable GetTagSquareRes r6, @NotNull Object... r7) {
            Intrinsics.checkNotNullParameter(r7, "ext");
            if (r6 == null) goto L10;
            List<LabelTab> r8 = r6.label_tab_list;
            if (r8 == null) goto L10;
            Collection r9 = new ArrayList(kotlin.collections.r.w(r8, 10));
            Iterator<T> r10 = r8.iterator();
        L8:
            if (r10.hasNext() == false) goto L11;
            LabelTab r0 = (LabelTab) r10.next();
            String r1 = r0.name;
            String r2 = r0.label_id_1st;
            int r3 = TabType.TAB_TYPE_LABEL_TYPE.getValue();
            Intrinsics.checkNotNullExpressionValue(r1, "name");
            Intrinsics.checkNotNullExpressionValue(r2, "label_id_1st");
            r9.add(new k("EXT_TYPE", r1, r3, r2));
        L11:
            TagSquareModel2.e(this.a, this.b, new com.yy.architecture.c.C0796c(r9), 1);
            return;
        L10:
            r9 = kotlin.collections.r.m();
            goto L11
        }
    }

    public static final class c implements com.yy.appbase.callback.b<Pair<? extends com.yy.hiyo.bbs.bussiness.tag.bean.v, ? extends List<? extends Object>>> {
        final /* synthetic */ com.yy.appbase.safelivedata.a<Pair<com.yy.hiyo.bbs.bussiness.tag.bean.v, com.yy.architecture.c<List<Object>>>> a;
        final /* synthetic */ com.yy.hiyo.bbs.bussiness.tag.bean.v b;
        final /* synthetic */ k c;

        c(com.yy.appbase.safelivedata.a<Pair<com.yy.hiyo.bbs.bussiness.tag.bean.v, com.yy.architecture.c<List<Object>>>> r1, com.yy.hiyo.bbs.bussiness.tag.bean.v r2, k r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(Pair<? extends com.yy.hiyo.bbs.bussiness.tag.bean.v, ? extends List<? extends Object>> r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r7, @Nullable String r8, @NotNull Object... r9) {
            Intrinsics.checkNotNullParameter(r9, "ext");
            this.a.q(new Pair(this.b, new com.yy.architecture.c.a(new Exception("fetchTab " + this.c + ',' + r8 + ',' + r7))));
        }

        public void a(@Nullable Pair<com.yy.hiyo.bbs.bussiness.tag.bean.v, ? extends List<? extends Object>> r3, @NotNull Object... r4) {
            Intrinsics.checkNotNullParameter(r4, "ext");
            if (r3 == null) goto L5;
            Pair<com.yy.hiyo.bbs.bussiness.tag.bean.v, com.yy.architecture.c<List<Object>>> r5 = new Pair(r3.getFirst(), new com.yy.architecture.c.C0796c(r3.getSecond()));
        L6:
            this.a.q(r5);
            return;
        L5:
            r5 = new Pair(new com.yy.hiyo.bbs.bussiness.tag.bean.v(), new com.yy.architecture.c.C0796c(kotlin.collections.r.m()));
            goto L6
        }
    }

    @SourceDebugExtension
    public static final class d implements com.yy.appbase.callback.b<GetTagSquareRes> {
        final /* synthetic */ TagSquareModel2 a;

        d(TagSquareModel2 r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(GetTagSquareRes r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r1, @Nullable String r2, @NotNull Object... r3) {
            Intrinsics.checkNotNullParameter(r3, "ext");
        }

        public void a(@Nullable GetTagSquareRes r5, @NotNull Object... r6) {
            Intrinsics.checkNotNullParameter(r6, "ext");
            List r7 = (List) TagSquareModel2.f(this.a).f();
            androidx.lifecycle.t r0 = null;
            if (r7 == null) goto L14;
            Iterator r8 = r7.iterator();
        L6:
            if (r8.hasNext() == false) goto L10;
            Object r1 = r8.next();
            if (Intrinsics.c(((k) r1).a(), "FOLLOWED") == false) goto L6;
        L11:
            k r2 = (k) r1;
            if (r2 == null) goto L14;
            LiveData<Boolean> r9 = r2.c();
        L16:
            if ((r9 instanceof androidx.lifecycle.t) == false) goto L18;
            r0 = (androidx.lifecycle.t) r9;
        L18:
            if (r0 == null) goto L29;
            if (r5 == null) goto L23;
            Boolean r10 = r5.red_node;
            if (r10 == null) goto L23;
        L24:
            r0.q(r10);
            return;
        L23:
            r10 = Boolean.FALSE;
            goto L24
        L29:
            return;
        L10:
            r1 = null;
        L14:
            r9 = null;
            goto L16
        }
    }

    @SourceDebugExtension
    public static final class e implements com.yy.appbase.callback.b<GetTagSquareRes> {
        final /* synthetic */ TagSquareModel2 a;

        e(TagSquareModel2 r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(GetTagSquareRes r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r1, @Nullable String r2, @NotNull Object... r3) {
            Intrinsics.checkNotNullParameter(r3, "ext");
        }

        public void a(@Nullable GetTagSquareRes r5, @NotNull Object... r6) {
            Intrinsics.checkNotNullParameter(r6, "ext");
            List r7 = (List) TagSquareModel2.f(this.a).f();
            androidx.lifecycle.t r0 = null;
            if (r7 == null) goto L14;
            Iterator r8 = r7.iterator();
        L6:
            if (r8.hasNext() == false) goto L10;
            Object r1 = r8.next();
            if (Intrinsics.c(((k) r1).a(), "CREATED") == false) goto L6;
        L11:
            k r2 = (k) r1;
            if (r2 == null) goto L14;
            LiveData<Boolean> r9 = r2.c();
        L16:
            if ((r9 instanceof androidx.lifecycle.t) == false) goto L18;
            r0 = (androidx.lifecycle.t) r9;
        L18:
            if (r0 == null) goto L29;
            if (r5 == null) goto L23;
            Boolean r10 = r5.red_node;
            if (r10 == null) goto L23;
        L24:
            r0.q(r10);
            return;
        L23:
            r10 = Boolean.FALSE;
            goto L24
        L29:
            return;
        L10:
            r1 = null;
        L14:
            r9 = null;
            goto L16
        }
    }

    public static final class f extends com.yy.hiyo.proto.callback.k<GetTagSquareRes> {
        final /* synthetic */ com.yy.appbase.callback.b<GetTagSquareRes> g;

        f(com.yy.appbase.callback.b<GetTagSquareRes> r1) {
            this.g = r1;
            super("Bbs.TagSquare.Model");
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((GetTagSquareRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r5, int r6) {
            super.u(r5, r6);
            com.yy.base.logger.m.d("Bbs.TagSquare.Model", "fetchTypeTab error tab reason:" + r5 + ", code:" + r6, new Object[0]);
            this.g.W8(r6, r5, new Object[0]);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((GetTagSquareRes) r1, r2, r4);
        }

        public void x(@NotNull GetTagSquareRes r4, long r5, @Nullable String r7) {
            Intrinsics.checkNotNullParameter(r4, "res");
            super.w(r4, r5, r7);
            if (q(r5) == false) goto L5;
            this.g.O1(r4, new Object[0]);
            return;
        L5:
            com.yy.base.logger.m.d("Bbs.TagSquare.Model", "fetchTypeTab error tab reason:" + r7 + ", code:" + r5, new Object[0]);
            this.g.W8((int) r5, r7, new Object[0]);
        }
    }

    public TagSquareModel2() {
        this.a = new com.yy.appbase.safelivedata.a();
        this.b = new LinkedHashMap();
        this.c = new LinkedHashMap();
        com.yy.framework.core.t r0 = new p(this);
        this.f = r0;
        com.yy.framework.core.z.i().p(com.yy.framework.core.e.r, r0);
        com.yy.framework.core.z r1 = com.yy.framework.core.z.i();
        a1 r2 = a1.a;
        r1.p(r2.t(), r0);
        com.yy.framework.core.z.i().p(r2.u(), r0);
        com.yy.framework.core.z.i().p(r2.v(), r0);
    }

    private static final void A(com.yy.appbase.safelivedata.a r1, Boolean r2) {
        Intrinsics.checkNotNullParameter(r1, "$result");
        r1.n(r2);
    }

    private static final void B(com.yy.appbase.safelivedata.a r1, Boolean r2) {
        Intrinsics.checkNotNullParameter(r1, "$result");
        r1.n(r2);
    }

    public static /* synthetic */ void a(com.yy.appbase.safelivedata.a r0, Boolean r1) {
        A(r0, r1);
    }

    public static /* synthetic */ void b(TagSquareModel2 r0, com.yy.framework.core.y r1) {
        s(r0, r1);
    }

    public static /* synthetic */ void c(com.yy.hiyo.bbs.base.bean.b r0) {
        k(r0);
    }

    public static /* synthetic */ void d(com.yy.appbase.safelivedata.a r0, Boolean r1) {
        B(r0, r1);
    }

    public static final /* synthetic */ void e(List[] r0, TagSquareModel2 r1, com.yy.architecture.c r2, int r3) {
        j(r0, r1, r2, r3);
    }

    public static final /* synthetic */ com.yy.appbase.safelivedata.a f(TagSquareModel2 r0) {
        return r0.a;
    }

    public static final /* synthetic */ Map g(TagSquareModel2 r0) {
        return r0.c;
    }

    private final void h(final k r5, final com.yy.hiyo.bbs.bussiness.tag.bean.v r6, final com.yy.appbase.callback.b<Pair<com.yy.hiyo.bbs.bussiness.tag.bean.v, List<Object>>> r7) {
        int r0 = n(r5.a());
        if (Intrinsics.c(r5.a(), "EXT_TYPE") == false) goto L5;
        String r1 = r5.b();
    L6:
        GetTagSquareReq r2 = new GetTagSquareReq.Builder().tab_type(Integer.valueOf(r0)).label_id_1st(r1).scene(Integer.valueOf(this.e)).page(new Page.Builder().snap(Long.valueOf(r6.c())).offset(Long.valueOf(r6.b())).limit(10L).build()).build();
        com.yy.hiyo.proto.r.o().H(r2, new TagSquareModel2$fetchPage$1(r5, this, r7, r6));
        return;
    L5:
        r1 = "";
        goto L6
    }

    /* JADX WARN: Multi-variable type inference failed */
    @MainThread
    private static final void j(List<k>[] r1, TagSquareModel2 r2, com.yy.architecture.c<? extends List<k>> r3, int r4) {
        if ((r3 instanceof com.yy.architecture.c.C0796c) == false) goto L5;
        r1[r4] = ((com.yy.architecture.c.C0796c) r3).a();
    L6:
        IsoMutableSet r5 = r1[0];
        androidx.arch.core.internal.a r6 = r1[1];
        if (r5 == 0) goto L11;
        if (r6 == 0) goto L12;
        r2.a.q(kotlin.collections.r.A0(r5, r6));
        return;
    L12:
        return;
    L11:
        return;
    L5:
        r1[r4] = kotlin.collections.r.m();
        goto L6
    }

    private static final void k(com.yy.hiyo.bbs.base.bean.b r0) {
    }

    private final com.yy.hiyo.channel.base.service.j l(String r3) {
        com.yy.appbase.service.c0 r0 = ServiceManagerProxy.d();
        if (r0 == null) goto L7;
        com.yy.hiyo.channel.base.l r1 = (com.yy.hiyo.channel.base.l) r0.U(com.yy.hiyo.channel.base.l.class);
        if (r1 == null) goto L7;
        return r1.tm(r3);
    L7:
        return null;
    }

    private final int n(String r2) {
        switch(r2.hashCode()) {
            case -1014052168: goto L27;
            case 71725: goto L23;
            case 77184: goto L19;
            case 2402104: goto L17;
            case 836439427: goto L14;
            case 1084428304: goto L10;
            case 1746537160: goto L6;
            default: goto L30;
        };
    L17:
        r2.equals("NONE");
    L30:
        TabType r3 = TabType.TAB_TYPE_NONE;
    L32:
        return r3.getValue();
    L6:
        if (r2.equals("CREATED") == false) goto L30;
        r3 = TabType.TAB_TYPE_MY_CREATE;
        goto L32
    L10:
        if (r2.equals("FOLLOWED") == false) goto L30;
        r3 = TabType.TAB_TYPE_FOLLOW;
        goto L32
    L14:
        if (r2.equals("RECENT_USE") == false) goto L30;
        r3 = TabType.TAB_TYPE_RECENTLY_USED;
        goto L32
    L19:
        if (r2.equals("NEW") == false) goto L30;
        r3 = TabType.TAB_TYPE_NEW;
        goto L32
    L23:
        if (r2.equals("HOT") == false) goto L30;
        r3 = TabType.TAB_TYPE_HOT;
        goto L32
    L27:
        if (r2.equals("EXT_TYPE") == false) goto L30;
        r3 = TabType.TAB_TYPE_LABEL_TYPE;
        goto L32
    }

    private static final void s(TagSquareModel2 r1, com.yy.framework.core.y r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullExpressionValue(r2, "it");
        r1.u(r2);
    }

    private final void u(com.yy.framework.core.y r4) {
        int r5 = r4.a;
        a1 r0 = a1.a;
        if (r5 != r0.v()) goto L6;
        com.yy.appbase.callback.b<GetTagSquareRes> r6 = new d(this);
        String r1 = "FOLLOWED";
    L5:
        w(r1, r6);
        return;
    L6:
        boolean r2 = true;
        if (r5 != r0.u()) goto L10;
    L13:
        if (r2 == false) goto L16;
        r6 = new e(this);
        r1 = "CREATED";
        goto L5
    L16:
        if (r5 != com.yy.framework.core.e.r) goto L20;
        this.a.n(kotlin.collections.r.m());
        this.b.clear();
        this.c.clear();
        return;
    L20:
        return;
    L10:
        if (r5 == r0.t()) goto L13;
        r2 = false;
        goto L13
    }

    private final void w(String r4, com.yy.appbase.callback.b<GetTagSquareRes> r5) {
        GetTagSquareReq r6 = new GetTagSquareReq.Builder().tab_type(Integer.valueOf(n(r4))).scene(Integer.valueOf(this.e)).page(new Page.Builder().limit(1L).build()).build();
        com.yy.hiyo.proto.r.o().H(r6, new f(r5));
    }

    private final LiveData<Boolean> y(String r3, String r4) {
        com.yy.hiyo.channel.base.service.j r5 = l(r3);
        if (r5 == null) goto L16;
        final com.yy.appbase.safelivedata.a r0 = new com.yy.appbase.safelivedata.a();
        if (r4 != null) goto L7;
    L10:
        boolean r1 = true;
    L11:
        com.yy.hiyo.channel.base.service.y r6 = r5.x();
        if (r1 == false) goto L14;
        r6.v3(new r(r0));
    L15:
        return r0;
    L14:
        r6.O0(r4, new s(r0));
        goto L15
    L7:
        if (r4.length() == 0) goto L10;
        r1 = false;
        goto L11
    L16:
        com.yy.appbase.safelivedata.a r7 = new com.yy.appbase.safelivedata.a();
        r7.n(Boolean.FALSE);
        return r7;
    }

    static /* synthetic */ LiveData z(TagSquareModel2 r0, String r1, String r2, int r3, Object r4) {
        if ((r3 & 2) == 0) goto L6;
        r2 = null;
    L6:
        return r0.y(r1, r2);
    }

    public final void i() {
        com.yy.hiyo.bbs.base.service.g r1 = (com.yy.hiyo.bbs.base.service.g) ServiceManagerProxy.c().U(com.yy.hiyo.bbs.base.service.g.class);
        if (r1 == null) goto L7;
        LiveData<com.yy.hiyo.bbs.base.bean.b> r2 = r1.w1();
        if (r2 == null) goto L7;
        com.yy.hiyo.bbs.base.bean.b r3 = r2.f();
    L8:
        int r4 = 0;
        if (r3 != null) goto L11;
        com.yy.base.logger.m.l("Bbs.TagSquare.Model", "bbsConfig null, request config", new Object[0]);
        ((com.yy.hiyo.bbs.base.service.g) ServiceManagerProxy.c().U(com.yy.hiyo.bbs.base.service.g.class)).mc(new q(), true);
    L11:
        List[] r5 = new List[2];
    L12:
        if (r4 >= 2) goto L14;
        r5[r4] = null;
        r4 = r4 + 1;
        goto L12
    L14:
        com.yy.hiyo.bbs.base.service.b r0 = (com.yy.hiyo.bbs.base.service.b) ServiceManagerProxy.getService(com.yy.hiyo.bbs.base.service.b.class);
        LiveData<Boolean> r6 = r0.IE();
        r6.k(new a(r0, r6, r5, this));
        w("NONE", new b(r5, this));
        return;
    L7:
        r3 = null;
        goto L8
    }

    @NotNull
    public final LiveData<Pair<com.yy.hiyo.bbs.bussiness.tag.bean.v, com.yy.architecture.c<List<Object>>>> m(@NotNull k r4, @NotNull com.yy.hiyo.bbs.bussiness.tag.bean.v r5) {
        Intrinsics.checkNotNullParameter(r4, "tab");
        Intrinsics.checkNotNullParameter(r5, "paging");
        com.yy.base.logger.m.l("Bbs.TagSquare.Model", "fetchTab " + r4 + ", paging " + r5, new Object[0]);
        com.yy.appbase.safelivedata.a r0 = new com.yy.appbase.safelivedata.a();
        r0.q(new Pair(r5, com.yy.architecture.c.b.a));
        h(r4, r5, new c(r0, r5, r4));
        return r0;
    }

    @NotNull
    public final LiveData<List<k>> o() {
        return this.a;
    }

    public final void p(@NotNull String r3, @NotNull com.yy.hiyo.bbs.base.callback.g r4) {
        Intrinsics.checkNotNullParameter(r3, "tagId");
        Intrinsics.checkNotNullParameter(r4, "callback");
        com.yy.appbase.service.c0 r0 = ServiceManagerProxy.d();
        if (r0 == null) goto L8;
        com.yy.hiyo.bbs.base.service.j r1 = (com.yy.hiyo.bbs.base.service.j) r0.U(com.yy.hiyo.bbs.base.service.j.class);
        if (r1 == null) goto L9;
        r1.tD(r3, r4);
        return;
    L9:
        return;
    }

    @NotNull
    public final String q(@NotNull k r2) {
        Intrinsics.checkNotNullParameter(r2, "tab");
        String r3 = this.c.get(r2);
        if (r3 != null) goto L6;
        return "";
    L6:
        return r3;
    }

    @NotNull
    public final LiveData<Boolean> r(@NotNull String r2, @NotNull String r3) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.Notification.CHANNEL_ID);
        Intrinsics.checkNotNullParameter(r3, "tagId");
        return y(r2, r3);
    }

    public final void t(@NotNull b1 r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.MessageBody.PARAM);
        this.d = r2;
        if (r2.c() != FromType.POST_EDITOR) goto L5;
        int r3 = 1;
    L6:
        this.e = r3;
        return;
    L5:
        r3 = 0;
        goto L6
    }

    public final void v(int r2) {
        List<k> r0 = this.a.f();
        if (r0 == null) goto L8;
        k r3 = r0.get(r2);
        if (r3 == null) goto L9;
        LiveData<Boolean> r4 = r3.c();
        Intrinsics.f(r4, "null cannot be cast to non-null type androidx.lifecycle.MutableLiveData<kotlin.Boolean>");
        ((androidx.lifecycle.t) r4).q(Boolean.FALSE);
        return;
    L9:
        return;
    }

    @NotNull
    public final LiveData<Boolean> x(@NotNull String r3) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.Notification.CHANNEL_ID);
        return z(this, r3, null, 2, null);
    }
}
