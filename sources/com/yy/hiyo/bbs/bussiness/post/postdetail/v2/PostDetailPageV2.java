package com.yy.hiyo.bbs.bussiness.post.postdetail.v2;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.SeekBar;
import androidx.core.widget.NestedScrollView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.appbase.unifyconfig.config.b9;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.a1;
import com.yy.framework.core.t;
import com.yy.framework.core.ui.StatusBarManager;
import com.yy.framework.core.ui.e0;
import com.yy.hiyo.bbs.b1;
import com.yy.hiyo.bbs.base.bean.ChannelPostInfo;
import com.yy.hiyo.bbs.base.bean.TagBean;
import com.yy.hiyo.bbs.base.bean.c1;
import com.yy.hiyo.bbs.base.bean.d0;
import com.yy.hiyo.bbs.base.bean.p0;
import com.yy.hiyo.bbs.base.bean.postinfo.BackFlowInfo;
import com.yy.hiyo.bbs.base.bean.postinfo.BasePostInfo;
import com.yy.hiyo.bbs.base.bean.postinfo.PostDetailNotVideoTypeItemInfo;
import com.yy.hiyo.bbs.base.bean.postinfo.PostDetailVideoTypeItemInfo;
import com.yy.hiyo.bbs.base.bean.postinfo.UnknowPostInfo;
import com.yy.hiyo.bbs.base.bean.sectioninfo.VideoSectionInfo;
import com.yy.hiyo.bbs.base.bean.sectioninfo.o;
import com.yy.hiyo.bbs.bussiness.common.a0;
import com.yy.hiyo.bbs.bussiness.common.c0;
import com.yy.hiyo.bbs.bussiness.common.v;
import com.yy.hiyo.bbs.bussiness.common.w;
import com.yy.hiyo.bbs.bussiness.common.y;
import com.yy.hiyo.bbs.bussiness.post.postdetail.v2.presenters.PostDetailEventPresenter;
import com.yy.hiyo.bbs.bussiness.post.postdetail.v2.presenters.PostListPresenter;
import com.yy.hiyo.bbs.bussiness.post.postdetail.v2.widget.PostDetailBottomView;
import com.yy.hiyo.bbs.bussiness.post.postdetail.v2.widget.PostDetailTopAnimationView;
import com.yy.hiyo.bbs.bussiness.post.postdetail.widget.PostDetailGuideView;
import com.yy.hiyo.bbs.databinding.j1;
import com.yy.hiyo.mvp.base.PageMvpContext;
import com.yy.hiyo.videorecord.IPlayerStateUpdateListener;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.r;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class PostDetailPageV2 extends YYFrameLayout implements com.yy.hiyo.bbs.bussiness.post.postdetail.b, com.yy.hiyo.bbs.bussiness.post.postdetail.a, com.yy.hiyo.bbs.bussiness.post.postdetail.viewholder.post.callback.b, View.OnClickListener, com.yy.hiyo.bbs.bussiness.post.postdetail.f.b, t, com.yy.hiyo.bbs.bussiness.post.postdetail.v2.interfaces.b, IPlayerStateUpdateListener {

    @NotNull
    public static final a x = null;

    @Nullable
    private final e0 a;

    @NotNull
    private final com.yy.hiyo.bbs.bussiness.post.postdetail.c b;

    @NotNull
    private final j1 c;

    @NotNull
    private final PageMvpContext d;

    @NotNull
    private final PostListPresenter f;

    @NotNull
    private final PostDetailEventPresenter g;

    @NotNull
    private final ArrayList<BasePostInfo> h;

    @NotNull
    private final me.drakeet.multitype.f i;

    @NotNull
    private final LinearLayoutManager j;
    private int k;

    @Nullable
    private com.yy.hiyo.bbs.bussiness.post.postdetail.v2.holder.a<?> l;

    @Nullable
    private f m;
    private int n;
    private int o;

    @Nullable
    private com.yy.hiyo.bbs.bussiness.post.postdetail.v2.interfaces.a p;

    @Nullable
    private ChannelPostInfo q;
    private boolean r;

    @Nullable
    private c1 s;
    private int t;
    private boolean u;
    private int v;
    private long w;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b extends RecyclerView.q {
        private int a;
        private int b;
        final /* synthetic */ PostDetailPageV2 c;

        b(PostDetailPageV2 r1) {
            this.c = r1;
        }

        public static /* synthetic */ void d(PostDetailPageV2 r0) {
            e(r0);
        }

        private static final void e(PostDetailPageV2 r1) {
            Intrinsics.checkNotNullParameter(r1, "this$0");
            PostDetailPageV2.xc(r1, PostDetailPageV2.uc(r1).findFirstCompletelyVisibleItemPosition());
        }

        @Override // androidx.recyclerview.widget.RecyclerView.q
        public void onScrollStateChanged(@NotNull RecyclerView r2, int r3) {
            Intrinsics.checkNotNullParameter(r2, "recyclerView");
            if (r3 != 0) goto L5;
            PostDetailGuideView r4 = PostDetailPageV2.pc(this.c).o;
            Intrinsics.checkNotNullExpressionValue(r4, "binding.postGuideView");
            com.yy.weight.extensions.k.E(r4);
            PostDetailPageV2 r5 = this.c;
            PostDetailPageV2.xc(r5, PostDetailPageV2.uc(r5).findFirstCompletelyVisibleItemPosition());
            this.a = 0;
        L5:
            this.b = r3;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.q
        public void onScrolled(@NotNull RecyclerView r2, int r3, int r4) {
            Intrinsics.checkNotNullParameter(r2, "recyclerView");
            super.onScrolled(r2, r3, r4);
            if (r3 != 0) goto L9;
            if (r4 != 0) goto L9;
            if (r2.getScrollState() != 0) goto L9;
            final PostDetailPageV2 r5 = this.c;
            u.W(new l(r5));
            com.yy.base.logger.m.l("NewPostDetailPage", "Auto Scrolled " + r4, new Object[0]);
            return;
        L9:
            int r6 = this.a + r4;
            this.a = r6;
            float r7 = r6 / r2.getHeight();
            if (r7 <= 0.1f) goto L13;
            PostDetailGuideView r8 = PostDetailPageV2.pc(this.c).o;
            Intrinsics.checkNotNullExpressionValue(r8, "binding.postGuideView");
            com.yy.weight.extensions.k.E(r8);
        L13:
            if (Math.abs(r7) <= 0.99f) goto L15;
            PostDetailPageV2.pc(this.c).p.setAllowStopScrollWhenTouch(true);
        L15:
            PostDetailPageV2.pc(this.c).k.setProgress(r7);
        }
    }

    public static final class c extends com.scwang.smartrefresh.layout.impl.d {
        final /* synthetic */ PostDetailPageV2 d;

        c(PostDetailPageV2 r1) {
            this.d = r1;
        }

        @Override // com.scwang.smartrefresh.layout.impl.d, com.scwang.smartrefresh.layout.api.j
        public boolean a(@NotNull View r4) {
            Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.Notification.CONTENT);
            NestedScrollView r0 = PostDetailPageV2.pc(this.d).p.getCurScrollView();
            if (com.scwang.smartrefresh.layout.util.d.a(r4, this.a, this.c) == false) goto L8;
            if (r0 != null) goto L6;
        L7:
            return true;
        L6:
            if (com.scwang.smartrefresh.layout.util.d.a(r0, this.a, this.c) == true) goto L7;
        L8:
            return false;
        }
    }

    public static final class d implements SeekBar.OnSeekBarChangeListener {
        final /* synthetic */ PostDetailPageV2 a;

        d(PostDetailPageV2 r1) {
            this.a = r1;
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onProgressChanged(@Nullable SeekBar r1, int r2, boolean r3) {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStartTrackingTouch(@Nullable SeekBar r2) {
            PostDetailBottomView r3 = PostDetailPageV2.pc(this.a).d;
            Intrinsics.checkNotNullExpressionValue(r3, "binding.postDetailBottomView");
            com.yy.weight.extensions.k.J(r3);
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStopTrackingTouch(@Nullable SeekBar r2) {
            PostDetailBottomView r3 = PostDetailPageV2.pc(this.a).d;
            Intrinsics.checkNotNullExpressionValue(r3, "binding.postDetailBottomView");
            com.yy.weight.extensions.k.Y(r3);
        }
    }

    static {
        x = new a(null);
    }

    public PostDetailPageV2(@Nullable Context r4, @Nullable e0 r5, @NotNull com.yy.hiyo.bbs.bussiness.post.postdetail.c r6) {
        Intrinsics.checkNotNullParameter(r6, "uiCallback");
        super(r4);
        this.a = r5;
        this.b = r6;
        Context r7 = getContext();
        Intrinsics.checkNotNullExpressionValue(r7, "context");
        LayoutInflater r1 = LayoutInflater.from(r7);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r1, "from(context)");     // Catch: Exception -> L5
        j1 r8 = j1.c(r1, this, true);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r8, "bindingInflate(this, Lay…DetailV2Binding::inflate)");
        this.c = r8;
        PageMvpContext r9 = PageMvpContext.k.c(this);
        this.d = r9;
        this.f = (PostListPresenter) r9.getPresenter(PostListPresenter.class);
        this.g = (PostDetailEventPresenter) r9.getPresenter(PostDetailEventPresenter.class);
        ArrayList<BasePostInfo> r10 = new ArrayList();
        this.h = r10;
        this.i = new me.drakeet.multitype.f(r10);
        this.j = new LinearLayoutManager(r4, 1, false);
        this.k = -1;
        this.n = -1;
        this.o = -1;
        com.yy.base.logger.m.l("NewPostDetailPage", "Init Start", new Object[0]);
        initView();
        com.yy.base.logger.m.l("NewPostDetailPage", "Init View Finish", new Object[0]);
        Oc();
        com.yy.base.logger.m.l("NewPostDetailPage", "Init ViewModel Finish", new Object[0]);
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r7, e);
        LayoutInflater r11 = LayoutInflater.from(r7);
        Intrinsics.checkNotNullExpressionValue(r11, "from(context)");
        r8 = j1.c(r11, this, true);
        goto L7
    }

    private final void Ac(BasePostInfo r7) {
        if (r7 != null) goto L4;
        return;
    L4:
        Iterator<T> r0 = this.h.iterator();
        int r2 = 0;
    L6:
        if (r0.hasNext() == false) goto L14;
        Object r3 = r0.next();
        int r4 = r2 + 1;
        if (r2 >= 0) goto L11;
        r.v();
    L11:
        if (Intrinsics.c(r7, (BasePostInfo) r3) == false) goto L13;
        this.j.scrollToPosition(r2);
        com.yy.base.logger.m.l("NewPostDetailPage", "autoScrollToEnterPos " + r2, new Object[0]);
    L13:
        r2 = r4;
        goto L6
    }

    private final void Bc() {
        if (this.f.df() == true) goto L6;
        ToastUtils.l(com.yy.base.g.b, R.string.no_more);
        return;
    }

    private final void Cc() {
        if (this.k == 0) goto L5;
        Fc();
        return;
    L5:
        if (Vc() == false) goto L9;
        Ec();
        return;
    }

    private final void Ec() {
        boolean r2 = false;
        if (com.yy.hiyo.bbs.base.e.a().getInt("bbs_detail_had_guided_slide_up_new", 0) != 0) goto L5;
        r2 = true;
    L5:
        PostDetailGuideView r0 = this.c.o;
        if (r2 == false) goto L8;
        r0.A(1);
        com.yy.hiyo.bbs.base.e.a().edit().putInt("bbs_detail_had_guided_slide_up_new", 1).apply();
        return;
    L8:
        r0.hide();
    }

    private final void Fc() {
        if (com.yy.hiyo.bbs.base.e.a().getInt("guide_swipe_left", 0) != 0) goto L5;
        boolean r0 = true;
    L6:
        if (r0 == false) goto L8;
        this.c.o.A(0);
        com.yy.hiyo.bbs.base.e.a().edit().putInt("guide_swipe_left", 1).apply();
        return;
    L8:
        this.c.o.hide();
        return;
    L5:
        r0 = false;
        goto L6
    }

    private final void Ic() {
        com.yy.hiyo.bbs.bussiness.post.postdetail.v2.holder.a<?> r0 = this.l;
        if (r0 != null) goto L6;
        return;
    L6:
        if ((r0 instanceof com.yy.hiyo.bbs.bussiness.post.postdetail.v2.holder.j) == false) goto L9;
        ((com.yy.hiyo.bbs.bussiness.post.postdetail.v2.holder.j) r0).W();
        return;
    }

    private final String Jc(int r1, int r2) {
        if (r1 <= r2) goto L5;
        return "1";
    L5:
        if (this.u == false) goto L7;
        return "2";
    L7:
        return "3";
    }

    private final void Kc() {
        this.c.p.setLayoutManager(this.j);
        this.c.p.setHasFixedSize(true);
        this.c.p.setItemViewCacheSize(2);
        this.c.p.setNestedScrollingEnabled(true);
        me.drakeet.multitype.f r0 = this.i;
        com.yy.hiyo.bbs.bussiness.post.postdetail.v2.holder.c.b r2 = com.yy.hiyo.bbs.bussiness.post.postdetail.v2.holder.c.p;
        r0.w(PostDetailNotVideoTypeItemInfo.class, r2.a(this.g));
        this.i.w(UnknowPostInfo.class, r2.a(this.g));
        this.i.w(PostDetailVideoTypeItemInfo.class, com.yy.hiyo.bbs.bussiness.post.postdetail.v2.holder.j.z.a(this.g));
        this.c.p.setOnFindSnapPositionListener(new PostDetailPageV2$initRecyclerView$1(this));
        this.c.p.addOnScrollListener(new b(this));
        this.c.p.setAdapter(this.i);
    }

    private final void Mc() {
        this.c.c.R(new g(this));
        this.c.c.J(true);
        this.c.c.Z(new c(this));
    }

    private static final void Nc(PostDetailPageV2 r1, com.scwang.smartrefresh.layout.api.i r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "it");
        r1.f.loadMore();
    }

    private final void Oc() {
        this.f.cf().j(this.d, new i(this));
    }

    private static final void Sc(final PostDetailPageV2 r6, c0 r7) {
        Intrinsics.checkNotNullParameter(r6, "this$0");
        if ((r7 instanceof com.yy.hiyo.bbs.bussiness.common.a) == false) goto L13;
        if (r6.f.bf().size() <= r6.h.size()) goto L11;
        int r0 = r6.h.size();
        List<BasePostInfo> r3 = r6.f.bf().subList(r6.h.size(), r6.f.bf().size());
        Intrinsics.checkNotNullExpressionValue(r3, "mPostListPresenter.mPost…ize\n                    )");
        r6.h.addAll(r3);
        r6.i.notifyItemRangeInserted(r0, r6.h.size() - r0);     // Catch: Exception -> L9
    L9:
        e = move-exception;
        com.yy.base.logger.m.d("NewPostDetailPage", "initViewModel " + e, new Object[0]);
    L11:
        r6.c.q.showContent();
        r6.c.c.t(100, true, !((com.yy.hiyo.bbs.bussiness.common.a) r7).b());
        return;
    L13:
        if ((r7 instanceof w) == false) goto L18;
        PostListPresenter r1 = r6.f;
        com.yy.hiyo.bbs.base.bean.e0 r8 = ((w) r7).a();
        Intrinsics.f(r8, "null cannot be cast to non-null type com.yy.hiyo.bbs.base.bean.postinfo.BasePostInfo");
        int r9 = r1.af((BasePostInfo) r8);
        if (r9 < 0) goto L39;
        r6.i.notifyItemChanged(r9, 0);
        return;
    L39:
        return;
    L18:
        if ((r7 instanceof com.yy.hiyo.bbs.bussiness.common.u) == false) goto L23;
        PostListPresenter r2 = r6.f;
        com.yy.hiyo.bbs.bussiness.common.u r10 = (com.yy.hiyo.bbs.bussiness.common.u) r7;
        com.yy.hiyo.bbs.base.bean.e0 r4 = r10.a();
        Intrinsics.f(r4, "null cannot be cast to non-null type com.yy.hiyo.bbs.base.bean.postinfo.BasePostInfo");
        int r5 = r2.af((BasePostInfo) r4);
        if (r5 < 0) goto L41;
        r6.i.notifyItemChanged(r5, Integer.valueOf(r10.b()));
        return;
    L41:
        return;
    L23:
        if ((r7 instanceof v) == false) goto L34;
        PostListPresenter r11 = r6.f;
        v r12 = (v) r7;
        com.yy.hiyo.bbs.base.bean.e0 r13 = r12.a();
        Intrinsics.f(r13, "null cannot be cast to non-null type com.yy.hiyo.bbs.base.bean.postinfo.BasePostInfo");
        int r14 = r11.af((BasePostInfo) r13);
        if (r14 < 0) goto L43;
        r6.h.remove(r14);
        r6.f.m713if((BasePostInfo) r12.a());
        r6.i.notifyItemRemoved(r14);
        if (r6.h.isEmpty() == false) goto L32;
        com.yy.hiyo.bbs.bussiness.post.postdetail.c r15 = r6.b;
        String r16 = ((BasePostInfo) r12.a()).getPostId();
        if (r16 != null) goto L31;
        r16 = "";
    L31:
        r15.postDeleted(r16);
    L33:
        com.yy.base.logger.m.l("NewPostDetailPage", "Remove Item " + r14 + ' ' + r6.h.size(), new Object[0]);
        return;
    L32:
        u.W(new k(r6));
        goto L33
    L43:
        return;
    L34:
        r6.c.c.u(false);
    }

    private static final void Tc(PostDetailPageV2 r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.pd(r1.j.findFirstCompletelyVisibleItemPosition());
    }

    private final boolean Uc() {
        c1 r0 = this.s;
        Boolean r1 = null;
        if (r0 == null) goto L5;
        Boolean r2 = Boolean.valueOf(r0.b());
    L7:
        if (com.yy.appbase.extension.a.a(r2) == false) goto L14;
        c1 r3 = this.s;
        if (r3 == null) goto L12;
        r1 = Boolean.valueOf(r3.a());
    L12:
        if (com.yy.appbase.extension.a.a(r1) == false) goto L14;
        return true;
    L14:
        return false;
    L5:
        r2 = null;
        goto L7
    }

    private final boolean Vc() {
        c1 r0 = this.s;
        if (r0 == null) goto L5;
        Boolean r1 = Boolean.valueOf(r0.b());
    L7:
        return com.yy.appbase.extension.a.a(r1);
    L5:
        r1 = null;
        goto L7
    }

    private final void Yc(com.yy.hiyo.bbs.bussiness.post.postdetail.v2.holder.a<?> r2) {
        if ((r2 instanceof com.yy.hiyo.bbs.bussiness.post.postdetail.v2.holder.c) == false) goto L5;
        ((com.yy.hiyo.bbs.bussiness.post.postdetail.v2.holder.c) r2).F(null);
        this.p = null;
    L5:
        dd();
    }

    private final void ad(com.yy.hiyo.bbs.bussiness.post.postdetail.v2.holder.a<?> r14) {
        BasePostInfo r2 = (BasePostInfo) r14.getData();
        PostDetailBottomView r0 = this.c.d;
        Intrinsics.checkNotNullExpressionValue(r2, "postInfo");
        r0.setData(r2);
        kd(r2);
        Cc();
        if ((r14 instanceof com.yy.hiyo.bbs.bussiness.post.postdetail.v2.holder.j) == false) goto L8;
        com.yy.hiyo.bbs.bussiness.post.postdetail.v2.holder.j r1 = (com.yy.hiyo.bbs.bussiness.post.postdetail.v2.holder.j) r14;
        r1.a0(new d(this));
        if (Uc() == false) goto L11;
        r1.e0(this);
    L11:
        if (this.c.g.getBackground() == null) goto L13;
        u.X(new h(this), 1000);
    L13:
        b1.n0(b1.a, r2, 1, String.valueOf(r14.getAdapterPosition() + 1), "", "", "", "", getPostDetailFrom(), null, 256, null);
        this.g.sf();
        this.w = System.currentTimeMillis();
        return;
    L8:
        if ((r14 instanceof com.yy.hiyo.bbs.bussiness.post.postdetail.v2.holder.c) == false) goto L11;
        this.p = ((com.yy.hiyo.bbs.bussiness.post.postdetail.v2.holder.c) r14).F(this);
        goto L11
    }

    private static final void bd(PostDetailPageV2 r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.c.g.setBackground(null);
    }

    private final void cd(BasePostInfo r5) {
        com.yy.yylite.commonbase.hiido.a r0 = com.yy.yylite.commonbase.hiido.a.o().d("20036879").p("function_id", "post_detail_comment_more_click");
        if (r5 == null) goto L5;
        String r1 = r5.getPostId();
    L6:
        com.yy.yylite.commonbase.hiido.i.O(r0.p("post_id", r1).p("post_pg_source", com.yy.hiyo.bbs.base.d.a.b(1)).p("post_person_active", "1"));
        b1 r2 = b1.a;
        if (r5 != null) goto L9;
        r5 = new BasePostInfo();
    L9:
        r2.g0(1, r5, -1, getPostDetailFrom());
        return;
    L5:
        r1 = null;
        goto L6
    }

    private final void dd() {
        BasePostInfo r0 = (BasePostInfo) r.k0(this.h, this.k);
        if (r0 != null) goto L5;
        return;
    L5:
        if (this.w < 1) goto L10;
        long r8 = System.currentTimeMillis() - this.w;
        b1 r10 = b1.a;
        r10.H0(r0, 1, r8, getPostDetailFrom());
        r10.M0(r0, 1, r8, getPostDetailFrom(), this.k);
        r10.r0(1, r8, getPostDetailFrom(), r0);
        this.w = 0;
        return;
    }

    private static final void ed(PostDetailPageV2 r1, int r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.b.requestPostDetail();
        r1.c.q.showLoading();
        com.yy.base.logger.m.l("NewPostDetailPage", "Post Load Failed Retry", new Object[0]);
    }

    public static /* synthetic */ void gc(PostDetailPageV2 r0) {
        bd(r0);
    }

    private final void gd(int r4) {
        YYTextView r0 = this.c.s;
        if (r0 == null) goto L6;
        r0.setVisibility(8);
    L6:
        if (r4 >= 0) goto L8;
        return;
    L8:
        if (r4 >= this.h.size()) goto L22;
        BasePostInfo r5 = this.h.get(r4);
        Intrinsics.checkNotNullExpressionValue(r5, "mPostDataList[curPos]");
        ArrayList<TagBean> r6 = r5.getMTags();
        if (r6 == null) goto L15;
        TagBean r7 = r6.get(0);
        if (r7 == null) goto L15;
        String r8 = r7.getMTvName();
        if (r8 == null) goto L15;
    L17:
        if (com.yy.base.utils.r.e(r8) == false) goto L19;
        this.c.r.setVisibility(8);
        return;
    L19:
        this.c.r.setText(r8);
        this.c.r.setVisibility(0);
        return;
    L15:
        r8 = "";
        goto L17
    }

    private final com.yy.hiyo.bbs.bussiness.post.postdetail.v2.holder.j<?> getCurrentVideoHolder() {
        int r0 = this.j.findFirstCompletelyVisibleItemPosition();
        if (r0 == (-1)) goto L12;
        View r1 = this.j.findViewByPosition(r0);
        if (r1 == null) goto L7;
        RecyclerView.a0 r2 = this.c.p.getChildViewHolder(r1);
    L9:
        if ((r2 instanceof com.yy.hiyo.bbs.bussiness.post.postdetail.v2.holder.j) == true) goto L11;
        return null;
    L11:
        return (com.yy.hiyo.bbs.bussiness.post.postdetail.v2.holder.j) r2;
    L7:
        r2 = null;
        goto L9
    L12:
        return null;
    }

    public static /* synthetic */ void hc(PostDetailPageV2 r0) {
        Tc(r0);
    }

    private final void hd(int r4) {
        YYTextView r0 = this.c.r;
        if (r0 == null) goto L6;
        r0.setVisibility(8);
    L6:
        if (r4 >= 0) goto L8;
        return;
    L8:
        if (r4 >= this.h.size()) goto L22;
        BasePostInfo r5 = this.h.get(r4);
        Intrinsics.checkNotNullExpressionValue(r5, "mPostDataList[curPos]");
        ArrayList<TagBean> r6 = r5.getMTags();
        if (r6 == null) goto L15;
        TagBean r7 = r6.get(0);
        if (r7 == null) goto L15;
        String r8 = r7.getMTvName();
        if (r8 == null) goto L15;
    L17:
        if (com.yy.base.utils.r.e(r8) == false) goto L19;
        this.c.s.setVisibility(8);
        return;
    L19:
        this.c.s.setText(r8);
        this.c.s.setVisibility(0);
        return;
    L15:
        r8 = "";
        goto L17
    }

    private final void id(BasePostInfo r5) {
        if (this.a != null) goto L6;
        return;
    L6:
        if (this.m != null) goto L8;
        Context r1 = getContext();
        Intrinsics.checkNotNullExpressionValue(r1, "context");
        f r0 = new f(r1, this.b, this.o);
        r0.setPostDetailFrom(getPostDetailFrom());
        r0.setPanelMaxHeight((a1.f().i() * 3) / 5);
        r0.setPanelSlideListener(new PostDetailPageV2$showLikeAndCommentPanel$1$1(this));
        r0.setPanelStateListener(new PostDetailPageV2$showLikeAndCommentPanel$1$2(this));
        this.m = r0;
    L8:
        f r2 = this.m;
        if (r2 == null) goto L12;
        r2.Oc(this.a, r5);
        return;
    }

    private final void initView() {
        Kc();
        Mc();
        ViewGroup.LayoutParams r0 = this.c.j.getLayoutParams();
        r0.height = StatusBarManager.INSTANCE.getStatusBarHeightWithDefault(getContext());
        this.c.j.setLayoutParams(r0);
        this.c.b.setOnClickListener(this);
        this.c.f.setOnClickListener(this);
        this.c.k.setViewListener(this.g);
        PostDetailTopAnimationView r1 = this.c.k;
        Intrinsics.checkNotNullExpressionValue(r1, "binding.postDetailTopView");
        com.yy.weight.extensions.k.E(r1);
        this.g.vf(this);
        this.g.uf(this);
        this.c.d.setViewEventListener(this.g);
    }

    public static /* synthetic */ void jc(PostDetailPageV2 r0, c0 r1) {
        Sc(r0, r1);
    }

    private final void kd(BasePostInfo r4) {
        if (o.i(r4) != null) goto L5;
        this.c.b.setImageResource(R.drawable.nav_back_black);
        this.c.j.setVisibility(0);
        com.yy.appbase.service.c0 r5 = ServiceManagerProxy.d();
        Intrinsics.e(r5);
        ((com.yy.appbase.service.h) r5.U(com.yy.appbase.service.h.class)).mN().n0().g(true);
        YYFrameLayout r6 = this.c.h;
        int r0 = R.drawable.bbs_detail_normal_shadow_top;
    L6:
        r6.setBackgroundResource(r0);
        return;
    L5:
        this.c.b.setImageResource(R.drawable.nav_back_white);
        this.c.j.setVisibility(4);
        com.yy.appbase.service.c0 r7 = ServiceManagerProxy.d();
        Intrinsics.e(r7);
        ((com.yy.appbase.service.h) r7.U(com.yy.appbase.service.h.class)).mN().n0().g(false);
        r6 = this.c.h;
        r0 = R.drawable.bbs_detail_video_shadow_top;
        goto L6
    }

    public static /* synthetic */ void lc(PostDetailPageV2 r0, int r1) {
        ed(r0, r1);
    }

    public static /* synthetic */ void mc(PostDetailPageV2 r0, com.scwang.smartrefresh.layout.api.i r1) {
        Nc(r0, r1);
    }

    private final void od(int r7) {
        if (r7 < 0) goto L23;
        if (r7 >= this.h.size()) goto L23;
        this.f.jf(r7);
        this.g.tf(this.h.get(r7));
        com.yy.hiyo.bbs.bussiness.post.postdetail.v2.holder.a.c.b(r7);
        com.yy.hiyo.bbs.bussiness.post.postdetail.v2.holder.a<?> r0 = this.l;
        RecyclerView.a0 r1 = this.c.p.findViewHolderForAdapterPosition(r7);
        int r2 = this.k;
        if (r2 != r7) goto L8;
    L13:
        if (r0 != null) goto L15;
    L17:
        this.k = r7;
        this.u = false;
        rd();
        if ((r1 instanceof com.yy.hiyo.bbs.bussiness.post.postdetail.v2.holder.a) == false) goto L23;
        if (Intrinsics.c(r0, r1) == true) goto L23;
        com.yy.hiyo.bbs.bussiness.post.postdetail.v2.holder.a<?> r3 = (com.yy.hiyo.bbs.bussiness.post.postdetail.v2.holder.a) r1;
        r3.x();
        ad(r3);
        this.l = r3;
        goto L23
    L15:
        if (Intrinsics.c(r0, r1) == true) goto L17;
        r0.v();
        Yc(r0);
        goto L17
    L8:
        if (r2 == (-1)) goto L13;
        b1 r4 = b1.a;
        String r5 = this.h.get(r7).getPostId();
        if (r5 != null) goto L12;
        r5 = "";
    L12:
        r4.p0(r5, getPostDetailFrom(), Jc(this.k, r7));
    L23:
        if ((!this.h.isEmpty()) == true) goto L25;
        return;
    L25:
        if (this.h.size() > 1) goto L27;
        return;
    L27:
        if (r7 < (this.h.size() - 1)) goto L32;
        Bc();
        return;
    }

    public static final /* synthetic */ j1 pc(PostDetailPageV2 r0) {
        return r0.c;
    }

    private final void pd(int r7) {
        int r0 = this.j.findFirstVisibleItemPosition();
        int r1 = this.j.findLastVisibleItemPosition();
        boolean r3 = false;
        com.yy.base.logger.m.l("NewPostDetailPage", "updateCurVisibleItem " + r0 + ' ' + r1 + ' ' + r7, new Object[0]);
        if (r7 >= 0) goto L6;
        if (r0 != r1) goto L6;
        r7 = r0;
    L6:
        if (r7 < 0) goto L8;
        od(r7);
    L8:
        qd();
        if (this.r == false) goto L17;
        PostDetailTopAnimationView r8 = this.c.k;
        Intrinsics.checkNotNullExpressionValue(r8, "binding.postDetailTopView");
        if (r8.getVisibility() != 8) goto L13;
        r3 = true;
    L13:
        if (r3 == false) goto L15;
        gd(r0);
        return;
    L15:
        hd(r0);
        return;
    }

    public static final /* synthetic */ com.yy.hiyo.bbs.bussiness.post.postdetail.v2.holder.j qc(PostDetailPageV2 r0) {
        return r0.getCurrentVideoHolder();
    }

    private final void qd() {
        int r1 = 0;
        this.c.f.setVisibility(0);
        if (this.g.hf() == 17) goto L5;
        return;
    L5:
        if (getCurPostInfo() == null) goto L48;
        ChannelPostInfo r0 = this.q;
        if (r0 == null) goto L49;
        Intrinsics.e(r0);
        if (r0.getMyChannelRole() == null) goto L15;
        ChannelPostInfo r2 = this.q;
        Intrinsics.e(r2);
        Integer r3 = r2.getMyChannelRole();
        if (r3 == null) goto L15;
        if (r3.intValue() != 15) goto L15;
    L44:
        RecycleImageView r4 = this.c.f;
    L45:
        r4.setVisibility(r1);
        return;
    L15:
        ChannelPostInfo r5 = this.q;
        Intrinsics.e(r5);
        boolean r6 = true;
        if (r5.getMyChannelRole() == null) goto L29;
        ChannelPostInfo r7 = this.q;
        Intrinsics.e(r7);
        Integer r8 = r7.getMyChannelRole();
        if (r8 == null) goto L29;
        if (r8.intValue() != 10) goto L29;
        ChannelPostInfo r9 = this.q;
        Intrinsics.e(r9);
        if (r9.getMyChannelPostOper() == null) goto L29;
        ChannelPostInfo r10 = this.q;
        Intrinsics.e(r10);
        Integer r11 = r10.getMyChannelPostOper();
        if (r11 == null) goto L29;
        if (r11.intValue() == 1) goto L44;
    L29:
        BasePostInfo r12 = getCurPostInfo();
        if (r12 == null) goto L32;
        Long r13 = r12.getCreatorUid();
    L33:
        if (r13 == null) goto L46;
        BasePostInfo r14 = getCurPostInfo();
        if (r14 == null) goto L42;
        Long r15 = r14.getCreatorUid();
        long r16 = com.yy.appbase.account.b.n();
        if (r15 == null) goto L42;
        if (r15.longValue() != r16) goto L42;
    L43:
        if (r6 == true) goto L46;
    L42:
        r6 = false;
    L46:
        r4 = this.c.f;
        r1 = 8;
        goto L45
    L32:
        r13 = null;
        goto L33
    L49:
        return;
    }

    private final void rd() {
        BasePostInfo r0 = (BasePostInfo) r.k0(this.h, this.k);
        this.c.k.u((BasePostInfo) r.k0(this.h, this.k - 1), r0, (BasePostInfo) r.k0(this.h, this.k + 1));
    }

    public static final /* synthetic */ LinearLayoutManager uc(PostDetailPageV2 r0) {
        return r0.j;
    }

    public static final /* synthetic */ void wc(PostDetailPageV2 r0, int r1) {
        r0.od(r1);
    }

    public static final /* synthetic */ void xc(PostDetailPageV2 r0, int r1) {
        r0.pd(r1);
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postdetail.v2.interfaces.b
    public void A2(@NotNull BasePostInfo r2) {
        Intrinsics.checkNotNullParameter(r2, "postInfo");
        this.f.mb(r2);
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postdetail.b
    public void C2(@Nullable BasePostInfo r5) {
        com.yy.base.logger.m.l("NewPostDetailPage", "addTopViewInfo Start", new Object[0]);
        VideoSectionInfo r3 = null;
        this.c.k.u(null, r5, null);
        if (r5 == null) goto L5;
        kd(r5);
        Ac(r5);
        this.c.d.setData(r5);
    L5:
        if (r5 == null) goto L7;
        r3 = o.i(r5);
    L7:
        YYConstraintLayout r6 = this.c.g;
        if (r3 != null) goto L10;
        int r1 = -1;
    L11:
        r6.setBackgroundColor(r1);
        com.yy.base.logger.m.l("NewPostDetailPage", "addTopViewInfo Finish", new Object[0]);
        return;
    L10:
        r1 = -16777216;
        goto L11
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postdetail.b
    public void C6(@Nullable BasePostInfo r5, @NotNull List<? extends BasePostInfo> r6, @Nullable com.yy.hiyo.bbs.bussiness.post.postdetail.v2.interfaces.d r7, @Nullable c1 r8) {
        Intrinsics.checkNotNullParameter(r6, "postList");
        com.yy.base.logger.m.l("NewPostDetailPage", "setPostListData Start", new Object[0]);
        if (r5 == null) goto L11;
        BasePostInfo r1 = this.g.gf();
        if (r1 == null) goto L7;
        String r2 = r1.getPostId();
    L9:
        if (Intrinsics.c(r2, r5.getPostId()) == false) goto L11;
        BasePostInfo r9 = this.g.gf();
        Intrinsics.e(r9);
        r9.setLikeCnt(r5.getLikeCnt());
        BasePostInfo r10 = this.g.gf();
        Intrinsics.e(r10);
        r10.setReplyCnt(r5.getReplyCnt());
        BasePostInfo r11 = this.g.gf();
        Intrinsics.e(r11);
        r11.setReplys(r5.getReplys());
        return;
    L7:
        r2 = null;
    L11:
        this.s = r8;
        j1 r3 = this.c;
        if (r5 != null) goto L14;
        r3.q.showLoading();
    L15:
        this.f.ef(r6, r7, Vc());
        if (r7 == null) goto L18;
        r7.a(this.f);
    L18:
        this.g.tf(r5);
        Ac(r5);
        if (this.o == (-1)) goto L21;
    L22:
        Ic();
        id(r5);
        this.v = 0;
    L23:
        com.yy.base.logger.m.l("NewPostDetailPage", "setPostListData Post= " + r5 + ", postList: " + r6.size() + ", Loader= " + r7, new Object[0]);
        StringBuilder r12 = new StringBuilder();
        r12.append("videoConf = ");
        r12.append(r8);
        com.yy.base.logger.m.l("NewPostDetailPage", r12.toString(), new Object[0]);
        return;
    L21:
        if (this.v != 2) goto L23;
    L14:
        PostDetailBottomView r4 = r3.d;
        Intrinsics.checkNotNullExpressionValue(r4, "binding.postDetailBottomView");
        com.yy.weight.extensions.k.Y(r4);
        goto L15
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postdetail.b
    public void Da() {
        dd();
        com.yy.hiyo.bbs.bussiness.post.postdetail.v2.holder.a<?> r0 = this.l;
        if (r0 != null) goto L6;
        return;
    L6:
        if ((r0 instanceof com.yy.hiyo.bbs.bussiness.post.postdetail.v2.holder.j) == false) goto L9;
        ((com.yy.hiyo.bbs.bussiness.post.postdetail.v2.holder.j) r0).j0("Page Pause");
        return;
    }

    @Override // com.yy.hiyo.videorecord.IPlayerStateUpdateListener
    public void G7(int r5) {
        if (r5 != 6) goto L29;
        boolean r6 = false;
        com.yy.base.logger.m.l("NewPostDetailPage", "onPlayerStateUpdate state = end", new Object[0]);
        com.yy.appbase.unifyconfig.config.a r0 = UnifyConfig.INSTANCE.getConfigData(BssCode.POST_VIDEO_DETAIL_CONFIG);
        if ((r0 instanceof b9) == false) goto L7;
        b9 r1 = (b9) r0;
    L8:
        if (r1 == null) goto L10;
        int r2 = r1.a();
    L12:
        if (Uc() == false) goto L30;
        int r3 = this.k;
        if (r3 >= 0) goto L16;
        return;
    L16:
        if (r3 < (this.h.size() - 1)) goto L18;
        return;
    L18:
        if (this.t >= r2) goto L33;
        e0 r4 = this.a;
        if (r4 != null) goto L22;
    L24:
        if (r6 == false) goto L26;
        return;
    L26:
        if (com.yy.framework.core.ui.dialog.frame.h.n() == true) goto L35;
        this.c.p.smoothScrollToPosition(this.k + 1);
        this.t++;
        this.u = true;
        return;
    L35:
        return;
    L22:
        if (r4.hc() != true) goto L24;
        r6 = true;
        goto L24
    L33:
        return;
    L30:
        return;
    L10:
        r2 = 5;
        goto L12
    L7:
        r1 = null;
        goto L8
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postdetail.b
    public void Ib(@NotNull d0 r2) {
        Intrinsics.checkNotNullParameter(r2, "pageData");
        f r0 = this.m;
        if (r0 == null) goto L6;
        r0.Ib(r2);
        return;
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postdetail.b
    public void K0(@Nullable UserInfoKS r4, @Nullable p0 r5, @Nullable BasePostInfo r6) {
        com.yy.hiyo.bbs.bussiness.post.postdetail.v2.interfaces.a r0 = this.p;
        if (r0 == null) goto L5;
        r0.K0(r4, r5, r6);
    L5:
        f r1 = this.m;
        boolean r2 = true;
        if (r1 != null) goto L8;
    L13:
        r2 = false;
    L14:
        if (r2 == false) goto L19;
        f r3 = this.m;
        if (r3 == null) goto L20;
        r3.K0(r4, r5, r6);
        return;
    L20:
        return;
    L19:
        return;
    L8:
        if (r1.getVisibility() != 0) goto L10;
        boolean r7 = true;
    L11:
        if (r7 != true) goto L13;
    L10:
        r7 = false;
        goto L11
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postdetail.b
    public void K7(@Nullable String r4, @Nullable com.yy.hiyo.proto.r.d r5, @Nullable List<? extends BasePostInfo> r6) {
        f r0 = this.m;
        boolean r1 = true;
        if (r0 != null) goto L5;
    L10:
        r1 = false;
    L11:
        if (r1 == false) goto L16;
        f r2 = this.m;
        if (r2 == null) goto L17;
        r2.K7(r4, r5, r6);
        return;
    L17:
        return;
    L16:
        return;
    L5:
        if (r0.getVisibility() != 0) goto L7;
        boolean r3 = true;
    L8:
        if (r3 != true) goto L10;
    L7:
        r3 = false;
        goto L8
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postdetail.b
    public void P(@NotNull com.yy.hiyo.share.base.bean.c r3, boolean r4) {
        Intrinsics.checkNotNullParameter(r3, "bean");
        this.c.d.w0(r3, getCurPostInfo(), r4);
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postdetail.b
    public void P8(@Nullable BasePostInfo r1) {
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postdetail.b
    public void T8(long r9, @NotNull String r11, int r12, @Nullable CharSequence r13) {
        Intrinsics.checkNotNullParameter(r11, "atNick");
        f r0 = this.m;
        boolean r1 = true;
        if (r0 != null) goto L5;
    L10:
        r1 = false;
    L11:
        if (r1 == false) goto L16;
        f r2 = this.m;
        if (r2 == null) goto L17;
        r2.T8(r9, r11, r12, r13);
        return;
    L17:
        return;
    L16:
        return;
    L5:
        if (r0.getVisibility() != 0) goto L7;
        boolean r3 = true;
    L8:
        if (r3 != true) goto L10;
    L7:
        r3 = false;
        goto L8
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postdetail.b
    public void U0(@Nullable y r2) {
        f r0 = this.m;
        if (r0 == null) goto L5;
        r0.U0(r2);
    L5:
        com.yy.hiyo.bbs.bussiness.post.postdetail.v2.interfaces.a r1 = this.p;
        if (r1 == null) goto L9;
        r1.U0(r2);
        return;
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postdetail.b
    public void Y7(@NotNull com.yy.framework.core.ui.t r2) {
        Intrinsics.checkNotNullParameter(r2, "deviceManager");
        r2.z();
        com.yy.hiyo.bbs.bussiness.post.postdetail.v2.holder.a<?> r0 = this.l;
        if (r0 == null) goto L7;
        BasePostInfo r1 = (BasePostInfo) r0.getData();
        if (r1 == null) goto L7;
        VideoSectionInfo r3 = o.i(r1);
    L8:
        if (r3 != null) goto L10;
        boolean r4 = true;
    L11:
        r2.g(r4);
        return;
    L10:
        r4 = false;
    L7:
        r3 = null;
        goto L8
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postdetail.b
    public void Zb(@Nullable BasePostInfo r1, @Nullable BasePostInfo r2, @Nullable BasePostInfo r3) {
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postdetail.b
    public void a4(int r2) {
        f r0 = this.m;
        if (r0 == null) goto L6;
        r0.a4(r2);
        return;
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postdetail.f.b
    public void a7(@NotNull com.yy.hiyo.bbs.bussiness.post.postdetail.bean.c r2) {
        Intrinsics.checkNotNullParameter(r2, "tab");
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postdetail.v2.interfaces.b
    public void c0() {
        Ic();
        id(getCurPostInfo());
        cd(getCurPostInfo());
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postdetail.b
    public void c2(long r10, @Nullable String r12, int r13, @Nullable BasePostInfo r14, @Nullable CharSequence r15) {
        f r0 = this.m;
        boolean r1 = true;
        if (r0 != null) goto L5;
    L10:
        r1 = false;
    L11:
        if (r1 == false) goto L16;
        f r2 = this.m;
        if (r2 == null) goto L17;
        r2.c2(r10, r12, r13, r14, r15);
        return;
    L17:
        return;
    L16:
        return;
    L5:
        if (r0.getVisibility() != 0) goto L7;
        boolean r3 = true;
    L8:
        if (r3 != true) goto L10;
    L7:
        r3 = false;
        goto L8
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postdetail.b
    public void d(@Nullable String r4) {
        com.yy.hiyo.bbs.bussiness.post.postdetail.v2.interfaces.a r0 = this.p;
        if (r0 == null) goto L5;
        r0.d(r4);
    L5:
        f r1 = this.m;
        boolean r2 = true;
        if (r1 != null) goto L8;
    L13:
        r2 = false;
    L14:
        if (r2 == false) goto L19;
        f r3 = this.m;
        if (r3 == null) goto L20;
        r3.d(r4);
        return;
    L20:
        return;
    L19:
        return;
    L8:
        if (r1.getVisibility() != 0) goto L10;
        boolean r5 = true;
    L11:
        if (r5 != true) goto L13;
    L10:
        r5 = false;
        goto L11
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postdetail.b
    public void da(@Nullable BasePostInfo r1, boolean r2, @Nullable BackFlowInfo r3) {
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postdetail.b
    public void e6(@Nullable a0 r2) {
        f r0 = this.m;
        if (r0 == null) goto L6;
        r0.e6(r2);
        return;
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postdetail.b
    public void f() {
        this.c.p.setAdapter(null);
        this.v = 0;
        com.yy.base.logger.m.l("NewPostDetailPage", "Recycle RecyclerView", new Object[0]);
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postdetail.b
    public void f5(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "postId");
        f r0 = this.m;
        if (r0 == null) goto L6;
        r0.f5(r2);
        return;
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postdetail.b
    @Nullable
    public BasePostInfo getCurPostInfo() {
        return (BasePostInfo) r.k0(this.h, this.k);
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postdetail.viewholder.post.callback.b
    public int getDefaultImageIndex() {
        return com.yy.hiyo.bbs.bussiness.post.postdetail.viewholder.post.callback.b.a.a(this);
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postdetail.b
    public int getDetailFrom() {
        return this.g.getPostDetailFrom();
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postdetail.viewholder.post.callback.b
    public void getFullText(@NotNull String r2, @Nullable com.yy.hiyo.bbs.bussiness.post.postdetail.viewholder.post.callback.a r3) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.Notification.URL);
        this.b.getFullText(r2, r3);
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postdetail.viewholder.post.callback.b
    public int getPostDetailFrom() {
        return this.g.hf();
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postdetail.v2.interfaces.b
    @Nullable
    public com.yy.hiyo.bbs.bussiness.post.postdetail.c getUiCallback() {
        return this.b;
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postdetail.v2.interfaces.b
    public void h0(boolean r2, long r3, @NotNull List<String> r5) {
        Intrinsics.checkNotNullParameter(r5, "likedAvatarUrls");
        this.c.d.k0(r2, true, Long.valueOf(r3), r.m());
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postdetail.a
    public void k7(@NotNull BasePostInfo r1, @Nullable BasePostInfo r2) {
        Intrinsics.checkNotNullParameter(r1, "postInfo");
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postdetail.v2.interfaces.b
    public void l0(boolean r2, long r3, @NotNull List<String> r5) {
        Intrinsics.checkNotNullParameter(r5, "likedAvatarUrls");
        this.c.d.k0(r2, false, Long.valueOf(r3), r.m());
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postdetail.v2.interfaces.b
    public void m0(@NotNull com.yy.hiyo.bbs.base.bean.a1 r2) {
        Intrinsics.checkNotNullParameter(r2, "topicInfo");
        this.c.d.z0(r2);
    }

    @Override // com.yy.framework.core.t
    public void notify(@NotNull com.yy.framework.core.y r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.NOTIFICATION);
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postdetail.v2.interfaces.b
    public void o0(long r2) {
        this.c.d.U(Long.valueOf(r2));
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postdetail.b
    public void onBack() {
        f r0 = this.m;
        boolean r1 = true;
        if (r0 != null) goto L5;
    L10:
        r1 = false;
    L11:
        if (r1 == false) goto L15;
        f r2 = this.m;
        if (r2 == null) goto L19;
        r2.onBack();
        return;
    L19:
        return;
    L15:
        com.yy.hiyo.bbs.bussiness.post.postdetail.v2.interfaces.a r3 = this.p;
        if (r3 == null) goto L21;
        r3.onBack();
        return;
    L21:
        return;
    L5:
        if (r0.getVisibility() != 0) goto L7;
        boolean r4 = true;
    L8:
        if (r4 != true) goto L10;
    L7:
        r4 = false;
        goto L8
    }

    @Override // android.view.View.OnClickListener
    public void onClick(@Nullable View r4) {
        if (r4 == null) goto L4;
        Integer r5 = Integer.valueOf(r4.getId());
    L6:
        if (r5 == null) goto L19;
        if (r5.intValue() != R.id.postDetailMore) goto L19;
        com.yy.hiyo.bbs.bussiness.post.channelpost.track.a r6 = com.yy.hiyo.bbs.bussiness.post.channelpost.track.a.a;
        ChannelPostInfo r0 = this.q;
        if (r0 == null) goto L14;
        String r1 = r0.getMyChannelId();
        if (r1 == null) goto L14;
    L15:
        r6.m("2", r1);
        BasePostInfo r7 = (BasePostInfo) r.k0(this.h, this.k);
        if (r7 == null) goto L25;
        com.yy.base.logger.m.l("NewPostDetailPage", "More: " + r7.getPostId(), new Object[0]);
        this.b.clickMore(r7);
        return;
    L25:
        return;
    L14:
        r1 = "";
    L19:
        if (r5 != null) goto L22;
        return;
    L22:
        if (r5.intValue() != R.id.backIv) goto L27;
        this.b.clickBack();
        return;
    L27:
        return;
    L4:
        r5 = null;
        goto L6
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postdetail.b
    public void onHidden() {
        int r0 = this.j.findFirstCompletelyVisibleItemPosition();
        if (r0 != 0) goto L14;
        View r1 = this.j.findViewByPosition(r0);
        com.yy.hiyo.bbs.bussiness.post.postdetail.v2.holder.j r2 = null;
        if (r1 == null) goto L7;
        RecyclerView.a0 r3 = this.c.p.getChildViewHolder(r1);
    L9:
        if ((r3 instanceof com.yy.hiyo.bbs.bussiness.post.postdetail.v2.holder.j) == false) goto L11;
        r2 = (com.yy.hiyo.bbs.bussiness.post.postdetail.v2.holder.j) r3;
    L11:
        if (r2 == null) goto L15;
        r2.d0();
        return;
    L15:
        return;
    L7:
        r3 = null;
        goto L9
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postdetail.b
    public void onShown() {
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postdetail.viewholder.post.callback.b
    public void postDeleted(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "postId");
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postdetail.b
    public void q7(boolean r1) {
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postdetail.b
    public void s1() {
        f r0 = this.m;
        boolean r1 = true;
        if (r0 != null) goto L5;
    L10:
        r1 = false;
    L11:
        if (r1 == false) goto L16;
        f r2 = this.m;
        if (r2 == null) goto L17;
        r2.s1();
        return;
    L17:
        return;
    L16:
        return;
    L5:
        if (r0.getVisibility() != 0) goto L7;
        boolean r3 = true;
    L8:
        if (r3 != true) goto L10;
    L7:
        r3 = false;
        goto L8
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postdetail.b
    public void sb() {
        this.w = System.currentTimeMillis();
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postdetail.b
    public void setBehavior(int r4) {
        com.yy.base.logger.m.l("NewPostDetailPage", "behavior action: " + r4, new Object[0]);
        this.v = r4;
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postdetail.b
    public void setChannelPostInfo(@NotNull ChannelPostInfo r2) {
        Intrinsics.checkNotNullParameter(r2, "info");
        this.q = r2;
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postdetail.b
    public void setDefaultTab(int r1) {
        this.o = r1;
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postdetail.b
    public void setEnterDetailFromPage(int r2) {
        this.g.wf(r2);
        this.c.k.setPostDetailFrom(r2);
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postdetail.b
    public void setFromHagoTv(boolean r2) {
        this.r = r2;
        this.g.xf(r2);
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postdetail.b
    public void setImageDefaultIndex(int r1) {
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postdetail.v2.interfaces.b
    public void setKtvPlayView(boolean r3) {
        com.yy.hiyo.bbs.bussiness.post.postdetail.v2.interfaces.b.a.a(this, r3);
        RecyclerView.a0 r0 = this.c.p.findViewHolderForAdapterPosition(this.k);
        if ((r0 instanceof com.yy.hiyo.bbs.bussiness.post.postdetail.v2.holder.c) == false) goto L6;
        ((com.yy.hiyo.bbs.bussiness.post.postdetail.v2.holder.c) r0).E(r3);
        return;
    }

    public void setWindowHeight(int r1) {
        this.n = r1;
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postdetail.b
    public void showError() {
        if (this.h.isEmpty() == false) goto L6;
        this.c.q.showError();
        this.c.q.setRequestCallback(new j(this));
        PostDetailBottomView r0 = this.c.d;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.postDetailBottomView");
        com.yy.weight.extensions.k.E(r0);
        return;
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postdetail.v2.interfaces.b
    public boolean w0() {
        return this.c.d.g0();
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postdetail.b
    public void w6(@Nullable String r2, long r3) {
        f r0 = this.m;
        if (r0 == null) goto L6;
        r0.w6(r2, r3);
        return;
    }
}
