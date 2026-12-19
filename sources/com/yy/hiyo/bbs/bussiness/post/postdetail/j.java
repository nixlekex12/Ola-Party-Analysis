package com.yy.hiyo.bbs.bussiness.post.postdetail;

import android.content.Context;
import android.text.Spannable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.ScaleAnimation;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.live.party.R;
import com.opensource.svgaplayer.SVGAImageView;
import com.opensource.svgaplayer.z;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.g0;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.appbase.ui.widget.status.CommonStatusLayout;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.base.utils.x1;
import com.yy.framework.core.ui.StatusBarManager;
import com.yy.framework.core.ui.e0;
import com.yy.hiyo.bbs.a1;
import com.yy.hiyo.bbs.b1;
import com.yy.hiyo.bbs.base.bean.ChannelPostInfo;
import com.yy.hiyo.bbs.base.bean.c0;
import com.yy.hiyo.bbs.base.bean.c1;
import com.yy.hiyo.bbs.base.bean.d0;
import com.yy.hiyo.bbs.base.bean.m0;
import com.yy.hiyo.bbs.base.bean.p0;
import com.yy.hiyo.bbs.base.bean.postinfo.BackFlowInfo;
import com.yy.hiyo.bbs.base.bean.postinfo.BasePostInfo;
import com.yy.hiyo.bbs.base.bean.postinfo.CommentLikePostInfo;
import com.yy.hiyo.bbs.base.bean.postinfo.CommentTextPostInfo;
import com.yy.hiyo.bbs.base.bean.postinfo.CommonPostItemInfo;
import com.yy.hiyo.bbs.base.bean.postinfo.DetailEnterPostInfo;
import com.yy.hiyo.bbs.base.bean.postinfo.UnknowPostInfo;
import com.yy.hiyo.bbs.bussiness.common.a0;
import com.yy.hiyo.bbs.bussiness.common.y;
import com.yy.hiyo.bbs.bussiness.post.postdetail.bean.LikeAndComment;
import com.yy.hiyo.bbs.bussiness.post.postdetail.v2.presenters.PostDetailEventPresenter;
import com.yy.hiyo.bbs.bussiness.post.postdetail.widget.ParentRecyclerView;
import com.yy.hiyo.bbs.bussiness.post.postitem.view.basic.ShowStyle;
import com.yy.hiyo.bbs.bussiness.post.postitem.view.basic.TopView;
import com.yy.hiyo.bbs.e1;
import com.yy.hiyo.bbs.widget.BbsEditText;
import com.yy.hiyo.dyres.api.DyResLoader;
import com.yy.hiyo.mvp.base.PageMvpContext;
import java.util.ArrayList;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public class j extends YYFrameLayout implements com.yy.hiyo.bbs.bussiness.post.postdetail.b, com.yy.hiyo.bbs.bussiness.post.postdetail.a, com.yy.hiyo.bbs.bussiness.post.postdetail.viewholder.post.callback.b, com.yy.hiyo.bbs.bussiness.post.postdetail.f.b, com.yy.framework.core.t {
    public static int e0;
    private com.yy.hiyo.bbs.bussiness.post.postdetail.like.b A;
    private com.yy.hiyo.bbs.bussiness.post.postdetail.bean.a B;
    private com.yy.hiyo.bbs.bussiness.post.postdetail.comment.d C;
    private com.yy.hiyo.bbs.bussiness.post.postdetail.f D;
    private LikeAndComment E;
    private TopView F;
    private boolean G;
    private int H;
    private ChannelPostInfo I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private int f912J;
    private int K;
    private boolean L;
    private Context M;
    private PageMvpContext N;
    private PostDetailEventPresenter O;
    private YYTextView P;
    private YYTextView Q;
    private View R;
    private RecycleImageView S;
    private RecycleImageView T;
    private int U;
    private com.yy.hiyo.share.base.bean.c V;
    private int W;
    private ScaleAnimation a;
    private ShowStyle a0;
    private ScaleAnimation b;
    private com.yy.hiyo.bbs.widget.i.a b0;
    private ScaleAnimation c;
    private Runnable c0;
    private ScaleAnimation d;
    private long d0;
    private com.yy.hiyo.bbs.bussiness.post.postdetail.c f;
    private com.yy.hiyo.bbs.widget.i g;
    private me.drakeet.multitype.f h;
    private List<BasePostInfo> i;
    private com.yy.hiyo.bbs.bussiness.share.d j;
    private BasePostInfo k;
    private CommonStatusLayout l;
    private SmartRefreshLayout m;
    private ParentRecyclerView n;
    private int o;
    private RecycleImageView p;
    private RecycleImageView q;
    private RecycleImageView r;
    private RecycleImageView s;
    private ConstraintLayout t;
    private SVGAImageView u;
    private YYTextView v;
    private RecycleImageView w;
    private int x;
    private com.yy.framework.core.ui.dialog.frame.h y;
    private com.yy.hiyo.bbs.bussiness.post.postdetail.bean.b z;

    class a extends BaseItemBinder<UnknowPostInfo, com.yy.hiyo.bbs.bussiness.post.postdetail.viewholder.c> {
        final /* synthetic */ j b;

        a(j r1) {
            this.b = r1;
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
        @NonNull
        protected /* bridge */ /* synthetic */ RecyclerView.a0 f(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
            return q(r1, r2);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder
        @NonNull
        protected /* bridge */ /* synthetic */ BaseItemBinder.ViewHolder n(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
            return q(r1, r2);
        }

        @NonNull
        protected com.yy.hiyo.bbs.bussiness.post.postdetail.viewholder.c q(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
            com.yy.hiyo.bbs.bussiness.post.postitem.posttype.unknownpost.b r3 = new com.yy.hiyo.bbs.bussiness.post.postitem.posttype.unknownpost.b(this.b.getContext());
            r3.setBackgroundResource(R.color.white);
            com.yy.hiyo.bbs.bussiness.post.postdetail.viewholder.c r4 = new com.yy.hiyo.bbs.bussiness.post.postdetail.viewholder.c(r3);
            r4.v(this.b);
            return r4;
        }
    }

    class b extends BaseItemBinder<DetailEnterPostInfo, com.yy.hiyo.bbs.bussiness.post.postdetail.viewholder.postdetail.k> {
        final /* synthetic */ j b;

        class a implements com.yy.hiyo.bbs.bussiness.post.postdetail.viewholder.postdetail.k.b {
            final /* synthetic */ b a;

            a(b r1) {
                this.a = r1;
            }

            @Override // com.yy.hiyo.bbs.bussiness.post.postdetail.viewholder.postdetail.k.b
            public void a(String r2) {
                if (j.cd(this.a.b) == null) goto L6;
                j.cd(this.a.b).jumpDetail(r2);
                return;
            }
        }

        b(j r1) {
            this.b = r1;
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
        @NonNull
        protected /* bridge */ /* synthetic */ RecyclerView.a0 f(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
            return q(r1, r2);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder
        @NonNull
        protected /* bridge */ /* synthetic */ BaseItemBinder.ViewHolder n(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
            return q(r1, r2);
        }

        @NonNull
        protected com.yy.hiyo.bbs.bussiness.post.postdetail.viewholder.postdetail.k q(@NonNull LayoutInflater r3, @NonNull ViewGroup r4) {
            com.yy.hiyo.bbs.bussiness.post.postdetail.viewholder.postdetail.k r5 = new com.yy.hiyo.bbs.bussiness.post.postdetail.viewholder.postdetail.k(LayoutInflater.from(this.b.getContext()).inflate(R.layout.item_detail_enter, r4, false));
            r5.u(new a(this));
            return r5;
        }
    }

    class c extends BaseItemBinder<BackFlowInfo, com.yy.hiyo.bbs.bussiness.post.postdetail.viewholder.postdetail.l> {
        final /* synthetic */ j b;

        c(j r1) {
            this.b = r1;
        }

        public static /* synthetic */ void q(c r0, BackFlowInfo r1, View r2) {
            r0.r(r1, r2);
        }

        private /* synthetic */ void r(BackFlowInfo r1, View r2) {
            if (j.cd(this.b) == null) goto L6;
            j.cd(this.b).goToHagoSquare(r1);
            return;
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
        protected /* bridge */ /* synthetic */ void d(@NonNull RecyclerView.a0 r1, @NonNull Object r2) {
            s((com.yy.hiyo.bbs.bussiness.post.postdetail.viewholder.postdetail.l) r1, (BackFlowInfo) r2);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
        @NonNull
        protected /* bridge */ /* synthetic */ RecyclerView.a0 f(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
            return t(r1, r2);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder
        protected /* bridge */ /* synthetic */ void l(@NonNull BaseItemBinder.ViewHolder r1, @NonNull BackFlowInfo r2) {
            s((com.yy.hiyo.bbs.bussiness.post.postdetail.viewholder.postdetail.l) r1, r2);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder
        @NonNull
        protected /* bridge */ /* synthetic */ BaseItemBinder.ViewHolder n(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
            return t(r1, r2);
        }

        protected void s(@NonNull com.yy.hiyo.bbs.bussiness.post.postdetail.viewholder.postdetail.l r2, @NonNull final BackFlowInfo r3) {
            super.l(r2, r3);
            r2.itemView.setOnClickListener(new com.yy.hiyo.bbs.bussiness.post.postdetail.k(this, r3));
        }

        @NonNull
        protected com.yy.hiyo.bbs.bussiness.post.postdetail.viewholder.postdetail.l t(@NonNull LayoutInflater r3, @NonNull ViewGroup r4) {
            return new com.yy.hiyo.bbs.bussiness.post.postdetail.viewholder.postdetail.l(r3.inflate(R.layout.item_hago_square, r4, false));
        }
    }

    class d extends BaseItemBinder<CommentLikePostInfo, com.yy.hiyo.bbs.bussiness.post.postdetail.viewholder.postdetail.j<CommentLikePostInfo>> {
        final /* synthetic */ j b;

        d(j r1) {
            this.b = r1;
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
        @NonNull
        protected /* bridge */ /* synthetic */ RecyclerView.a0 f(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
            return q(r1, r2);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder
        @NonNull
        protected /* bridge */ /* synthetic */ BaseItemBinder.ViewHolder n(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
            return q(r1, r2);
        }

        @NonNull
        protected com.yy.hiyo.bbs.bussiness.post.postdetail.viewholder.postdetail.j<CommentLikePostInfo> q(@NonNull LayoutInflater r3, @NonNull ViewGroup r4) {
            return new com.yy.hiyo.bbs.bussiness.post.postdetail.viewholder.postdetail.j(LayoutInflater.from(this.b.getContext()).inflate(R.layout.item_detail_like, r4, false));
        }
    }

    class e extends BaseItemBinder<LikeAndComment, com.yy.hiyo.bbs.bussiness.post.postdetail.viewholder.b> {
        final /* synthetic */ j b;

        e(j r1) {
            this.b = r1;
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
        @NonNull
        protected /* bridge */ /* synthetic */ RecyclerView.a0 f(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
            return q(r1, r2);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder
        @NonNull
        protected /* bridge */ /* synthetic */ BaseItemBinder.ViewHolder n(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
            return q(r1, r2);
        }

        @NonNull
        protected com.yy.hiyo.bbs.bussiness.post.postdetail.viewholder.b q(@NonNull LayoutInflater r3, @NonNull ViewGroup r4) {
            com.yy.hiyo.bbs.bussiness.post.postdetail.viewholder.b r5 = new com.yy.hiyo.bbs.bussiness.post.postdetail.viewholder.b(j.ed(this.b));
            RecyclerView.LayoutParams r0 = new RecyclerView.LayoutParams(-1, j.Ac(this.b) - w0.d(125.0f));
            j.ed(this.b).setLayoutParams(r0);
            return r5;
        }
    }

    class f implements com.yy.framework.core.ui.svga.a {
        final /* synthetic */ j a;

        class a implements com.opensource.svgaplayer.e {
            final /* synthetic */ f a;

            a(f r1) {
                this.a = r1;
            }

            @Override // com.opensource.svgaplayer.e
            public void b(int r1, double r2) {
            }

            @Override // com.opensource.svgaplayer.e
            public void d() {
            }

            @Override // com.opensource.svgaplayer.e
            public void onFinished() {
                if (j.Bc(this.a.a) == null) goto L6;
                j.Bc(this.a.a).setVisibility(0);
            L6:
                if (j.Cc(this.a.a) == null) goto L8;
                j.Cc(this.a.a).setVisibility(8);
            L8:
                j r0 = this.a.a;
                j.Fc(r0, j.Ec(r0) | 2);
                j.qc(this.a.a).Bf(false);
            }

            @Override // com.opensource.svgaplayer.e
            public void onPause() {
            }
        }

        f(j r1) {
            this.a = r1;
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFailed(Exception r4) {
            com.yy.base.logger.m.l("NewPostDetailPage", "showLikeAnimation fail:%s", new Object[]{r4.toString()});
            if (j.Bc(this.a) == null) goto L6;
            j.Bc(this.a).setVisibility(0);
        L6:
            if (j.Cc(this.a) == null) goto L9;
            j.Cc(this.a).setVisibility(8);
            return;
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFinished(z r2) {
            com.yy.hiyo.bbs.base.f.a.i(this.a.getContext());
            j.Bc(this.a).setVisibility(4);
            j.Cc(this.a).setVisibility(0);
            j.Cc(this.a).A();
            j.Cc(this.a).setCallback(new a(this));
        }
    }

    class g implements com.yy.hiyo.bbs.widget.i.a {
        final /* synthetic */ j a;

        g(j r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.bbs.widget.i.a
        public void k() {
        }

        @Override // com.yy.hiyo.bbs.widget.i.a
        public void o(boolean r1, @NotNull com.yy.appbase.service.q r2) {
        }

        @Override // com.yy.hiyo.bbs.widget.i.a
        public void openAtWindow(int r2, int r3, @Nullable BasePostInfo r4, CharSequence r5) {
            if (j.cd(this.a) == null) goto L6;
            j.cd(this.a).openAtWindow(2, r3, r4, r5);
            return;
        }

        @Override // com.yy.hiyo.bbs.widget.i.a
        public void p0(@NotNull String r2) {
            if (TextUtils.isEmpty(r2) == false) goto L5;
            j.Ic(this.a).setText(R.string.tips_bbs_quick_reply_hint);
            return;
        L5:
            j.Ic(this.a).setText(r2);
        }

        @Override // com.yy.hiyo.bbs.widget.i.a
        public void q0(BasePostInfo r1, BasePostInfo r2, @Nullable String r3, int r4, List<com.yy.hiyo.bbs.base.bean.a> r5) {
            if (r1 != null) goto L4;
            return;
        L4:
            if (j.cd(this.a) == null) goto L8;
            j.cd(this.a).sendReply(r1, r2, r3, r5);
            return;
        }
    }

    class h implements Runnable {
        final /* synthetic */ j a;

        h(j r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (j.Kc(this.a) == null) goto L6;
            j.Kc(this.a).showLoading();
            return;
        }
    }

    class i implements Animation.AnimationListener {
        final /* synthetic */ com.yy.hiyo.share.base.bean.c a;
        final /* synthetic */ j b;

        i(j r1, com.yy.hiyo.share.base.bean.c r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation r3) {
            j.wc(this.b).clearAnimation();
            j.wc(this.b).setVisibility(4);
            if (j.Mc(this.b) == false) goto L6;
            j.Nc(this.b, this.a);
            j.uc(this.b).setVisibility(4);
            j.uc(this.b).startAnimation(j.Oc(this.b));
            return;
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation r1) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation r1) {
        }
    }

    /* JADX INFO: renamed from: com.yy.hiyo.bbs.bussiness.post.postdetail.j$j, reason: collision with other inner class name */
    class AnimationAnimationListenerC1098j implements Animation.AnimationListener {
        final /* synthetic */ com.yy.hiyo.share.base.bean.c a;
        final /* synthetic */ j b;

        AnimationAnimationListenerC1098j(j r1, com.yy.hiyo.share.base.bean.c r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation r4) {
            j.uc(this.b).clearAnimation();
            if (j.Mc(this.b) == true) goto L5;
        L7:
            b1.a.e1(j.mc(this.b), this.a, "2");
            return;
        L5:
            if (j.uc(this.b).getVisibility() != 0) goto L7;
            j.Sc(this.b);
            j.uc(this.b).startAnimation(j.Tc(this.b));
            goto L7
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation r1) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation r2) {
            j.uc(this.b).setVisibility(0);
        }
    }

    class k implements View.OnClickListener {
        final /* synthetic */ j a;

        k(j r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r5) {
            j.lc(this.a, null);
            if (j.mc(this.a) == null) goto L5;
            BasePostInfo r6 = j.mc(this.a);
        L6:
            b1.a.g0(1, r6, -1, this.a.getPostDetailFrom());
            return;
        L5:
            r6 = new BasePostInfo();
            goto L6
        }
    }

    class l implements Animation.AnimationListener {
        final /* synthetic */ j a;

        l(j r1) {
            this.a = r1;
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation r2) {
            j.uc(this.a).clearAnimation();
            if (j.Mc(this.a) == true) goto L5;
            return;
        L5:
            if (j.uc(this.a).getVisibility() != 0) goto L9;
            j.Uc(this.a);
            j.uc(this.a).startAnimation(j.Vc(this.a));
            return;
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation r1) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation r1) {
        }
    }

    class m implements Animation.AnimationListener {
        final /* synthetic */ j a;

        m(j r1) {
            this.a = r1;
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation r2) {
            j.uc(this.a).clearAnimation();
            if (j.Mc(this.a) == true) goto L5;
            return;
        L5:
            if (j.uc(this.a).getVisibility() != 0) goto L9;
            j.Sc(this.a);
            j.uc(this.a).startAnimation(j.Tc(this.a));
            return;
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation r1) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation r1) {
        }
    }

    class n implements View.OnClickListener {
        final /* synthetic */ j a;

        n(j r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r2) {
            j.Jc(this.a).b(this.a.getContext());
        }
    }

    class o extends RecyclerView.q {
        final /* synthetic */ j a;

        o(j r1) {
            this.a = r1;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.q
        public void onScrollStateChanged(@NonNull RecyclerView r1, int r2) {
            if (r2 == 0) goto L4;
            return;
        L4:
            if (j.Yc(this.a).l() == true) goto L6;
        L8:
            SmartRefreshLayout r3 = j.bd(this.a);
            boolean r4 = false;
        L9:
            r3.L(r4);
            return;
        L6:
            if (j.ad(this.a) == false) goto L8;
            r3 = j.bd(this.a);
            r4 = true;
            goto L9
        }
    }

    class p implements com.scwang.smartrefresh.layout.listener.d {
        final /* synthetic */ j a;

        p(j r1) {
            this.a = r1;
        }

        @Override // com.scwang.smartrefresh.layout.listener.d
        public void v0(@NonNull com.scwang.smartrefresh.layout.api.i r2) {
            if (j.mc(this.a) != null) goto L5;
            return;
        L5:
            if (j.cd(this.a) == null) goto L9;
            j.cd(this.a).refresh(j.mc(this.a).getPostId());
            return;
        }
    }

    class q implements View.OnClickListener {
        final /* synthetic */ j a;

        q(j r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r8) {
            if (j.mc(this.a) == null) goto L6;
            b1.a.s0(1, j.mc(this.a), 0, !j.mc(this.a).getLiked(), this.a.getPostDetailFrom());
        L6:
            if (j.cd(this.a) != null) goto L8;
            return;
        L8:
            if (j.mc(this.a) == null) goto L12;
            m0 r9 = new m0();
            r9.j(j.mc(this.a).getToken());
            r9.f(1);
            j.cd(this.a).like(j.mc(this.a).getPostId(), true ^ j.mc(this.a).getLiked(), r9);
            return;
        }
    }

    class r implements View.OnClickListener {
        final /* synthetic */ j a;

        r(j r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r5) {
            j.dd(this.a);
            if (j.mc(this.a) == null) goto L5;
            BasePostInfo r6 = j.mc(this.a);
        L6:
            b1.a.g0(1, r6, -1, this.a.getPostDetailFrom());
            if (j.ed(this.a) == null) goto L10;
            j.ed(this.a).B3(j.gd(this.a), false);
            return;
        L10:
            return;
        L5:
            r6 = new BasePostInfo();
            goto L6
        }
    }

    class s implements View.OnClickListener {
        final /* synthetic */ j a;

        s(j r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r5) {
            if (j.cd(this.a) != null) goto L5;
            return;
        L5:
            if (j.mc(this.a) == null) goto L9;
            j.cd(this.a).openAtWindow(1, 2, j.mc(this.a), "");
            return;
        }
    }

    class t implements View.OnClickListener {
        final /* synthetic */ j a;

        t(j r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r2) {
            if (j.pc(this.a).b() > 0) goto L5;
            j.qc(this.a).A2();
        L11:
            j.uc(this.a).clearAnimation();
            j.uc(this.a).setVisibility(8);
            j.wc(this.a).setVisibility(0);
            return;
        L5:
            if (((com.yy.hiyo.share.base.c) ServiceManagerProxy.c().U(com.yy.hiyo.share.base.c.class)).HF(j.pc(this.a).b()) == false) goto L8;
            j.qc(this.a).da();
            goto L11
        L8:
            if (j.mc(this.a) == null) goto L11;
            j.cd(this.a).clickShare(j.mc(this.a));
            goto L11
        }
    }

    class u extends BaseItemBinder<CommonPostItemInfo, com.yy.hiyo.bbs.bussiness.post.postdetail.viewholder.a> {
        final /* synthetic */ j b;

        u(j r1) {
            this.b = r1;
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
        @NonNull
        protected /* bridge */ /* synthetic */ RecyclerView.a0 f(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
            return q(r1, r2);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder
        @NonNull
        protected /* bridge */ /* synthetic */ BaseItemBinder.ViewHolder n(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
            return q(r1, r2);
        }

        @NonNull
        protected com.yy.hiyo.bbs.bussiness.post.postdetail.viewholder.a q(@NonNull LayoutInflater r2, @NonNull ViewGroup r3) {
            com.yy.hiyo.bbs.bussiness.post.postitem.posttype.k r4 = new com.yy.hiyo.bbs.bussiness.post.postitem.posttype.k(this.b.getContext());
            r4.setShowRecommendSwitch(j.xc(this.b));
            if (r4.getCurTopView() == null) goto L5;
            r4.getCurTopView().setMPostDetailFrom(this.b.getPostDetailFrom());
        L5:
            r4.setBackgroundResource(R.color.white);
            com.yy.hiyo.bbs.bussiness.post.postdetail.viewholder.a r5 = new com.yy.hiyo.bbs.bussiness.post.postdetail.viewholder.a(r4);
            r5.v(this.b);
            return r5;
        }
    }

    public j(Context r4, e0 r5, com.yy.hiyo.bbs.bussiness.post.postdetail.c r6) {
        super(r4);
        this.i = new ArrayList();
        this.o = 150;
        this.x = -1;
        this.G = true;
        this.f912J = 1;
        this.K = 0;
        this.L = false;
        PageMvpContext r1 = PageMvpContext.f(this);
        this.N = r1;
        this.O = (PostDetailEventPresenter) r1.getPresenter(PostDetailEventPresenter.class);
        this.U = 0;
        this.V = null;
        this.W = 0;
        this.a0 = ShowStyle.NORMAL;
        this.b0 = new g(this);
        this.c0 = new h(this);
        this.j = new com.yy.hiyo.bbs.bussiness.share.d(r5);
        this.f = r6;
        this.y = new com.yy.framework.core.ui.dialog.frame.h(r4);
        this.M = r4;
        this.O.uf(this);
        initView();
        Bd();
    }

    static /* synthetic */ int Ac(j r0) {
        return r0.x;
    }

    static /* synthetic */ RecycleImageView Bc(j r0) {
        return r0.p;
    }

    private void Bd() {
        com.yy.framework.core.z.i().p(a1.a.l(), this);
    }

    static /* synthetic */ SVGAImageView Cc(j r0) {
        return r0.u;
    }

    private void Cd() {
        me.drakeet.multitype.f r0 = this.h;
        if (r0 != null) goto L5;
        return;
    L5:
        r0.w(CommonPostItemInfo.class, new u(this));
        this.h.w(UnknowPostInfo.class, new a(this));
        this.h.w(DetailEnterPostInfo.class, new b(this));
        this.h.w(BackFlowInfo.class, new c(this));
        this.h.w(CommentLikePostInfo.class, new d(this));
        this.h.w(LikeAndComment.class, new e(this));
    }

    private void Dd() {
        LikeAndComment r0 = this.E;
        if (r0 != null) goto L5;
        return;
    L5:
        int r1 = this.i.indexOf(r0);
        if (r1 < 0) goto L9;
        this.n.scrollToPosition(r1);
        return;
    }

    static /* synthetic */ int Ec(j r0) {
        return r0.U;
    }

    static /* synthetic */ int Fc(j r0, int r1) {
        r0.U = r1;
        return r1;
    }

    private void Fd(@Nullable Spannable r4) {
        if (com.yy.hiyo.bbs.base.f.a.h() == false) goto L6;
        return;
    L6:
        if (this.k != null) goto L10;
        com.yy.base.logger.m.l("NewPostDetailPage", "clickReply postInfo null", new Object[0]);
        return;
    L10:
        if (this.g != null) goto L12;
        com.yy.hiyo.bbs.widget.i r0 = new com.yy.hiyo.bbs.widget.i(getContext());
        this.g = r0;
        r0.n0(this.o);
        this.g.o0(this.b0);
    L12:
        this.g.q0(2);
        this.g.v0(false, r4);
        this.g.h0(this.k);
    }

    private void Gd() {
        SVGAImageView r0 = this.u;
        if (r0 != null) goto L5;
        return;
    L5:
        if (this.p == null) goto L9;
        DyResLoader.a.k(r0, e1.b, new f(this));
        return;
    }

    static /* synthetic */ YYTextView Ic(j r0) {
        return r0.v;
    }

    static /* synthetic */ com.yy.hiyo.bbs.bussiness.share.d Jc(j r0) {
        return r0.j;
    }

    static /* synthetic */ CommonStatusLayout Kc(j r0) {
        return r0.l;
    }

    private void Kd(int r4) {
        int r5 = r4 | this.U;
        this.U = r5;
        if (r5 == 3) goto L6;
        return;
    L6:
        if (this.L == true) goto L8;
        return;
    L8:
        com.yy.hiyo.share.base.bean.c r6 = this.V;
        if (r6.b() <= 0) goto L11;
        this.T.setImageResource(getSharePlatformIcon());
    L12:
        pd(r6);
        this.S.startAnimation(this.a);
        return;
    L11:
        com.yy.base.imageloader.g.R(this.T, r6.a() + x1.r(), R.drawable.icon_avatar_default_female);
        goto L12
    }

    static /* synthetic */ boolean Mc(j r0) {
        return r0.L;
    }

    static /* synthetic */ void Nc(j r0, com.yy.hiyo.share.base.bean.c r1) {
        r0.rd(r1);
    }

    static /* synthetic */ ScaleAnimation Oc(j r0) {
        return r0.b;
    }

    static /* synthetic */ void Sc(j r0) {
        r0.sd();
    }

    static /* synthetic */ ScaleAnimation Tc(j r0) {
        return r0.d;
    }

    static /* synthetic */ void Uc(j r0) {
        r0.qd();
    }

    static /* synthetic */ ScaleAnimation Vc(j r0) {
        return r0.c;
    }

    static /* synthetic */ ParentRecyclerView Yc(j r0) {
        return r0.n;
    }

    static /* synthetic */ boolean ad(j r0) {
        return r0.G;
    }

    static /* synthetic */ SmartRefreshLayout bd(j r0) {
        return r0.m;
    }

    static /* synthetic */ com.yy.hiyo.bbs.bussiness.post.postdetail.c cd(j r0) {
        return r0.f;
    }

    static /* synthetic */ void dd(j r0) {
        r0.Dd();
    }

    static /* synthetic */ com.yy.hiyo.bbs.bussiness.post.postdetail.f ed(j r0) {
        return r0.D;
    }

    public static /* synthetic */ void gc(j r0, View r1) {
        r0.zd(r1);
    }

    static /* synthetic */ com.yy.hiyo.bbs.bussiness.post.postdetail.bean.a gd(j r0) {
        return r0.B;
    }

    private int getSharePlatformIcon() {
        int r0 = this.V.b();
        if (r0 != 1) goto L5;
        return R.drawable.ico_share_line;
    L5:
        if (r0 != 2) goto L7;
        return R.drawable.ico_share_whatsapp;
    L7:
        if (r0 != 3) goto L9;
        return R.drawable.ico_share_ins;
    L9:
        if (r0 != 5) goto L11;
        return R.drawable.ico_share_facebook;
    L11:
        if (r0 == 6) goto L13;
        return R.drawable.icon_avatar_default_female;
    L13:
        return R.drawable.ico_share_messenger;
    }

    public static /* synthetic */ void hc(j r0, View r1) {
        r0.xd(r1);
    }

    private void hd(boolean r4, long r5) {
        RecycleImageView r0 = this.p;
        if (r0 == null) goto L5;
        r0.setSelected(r4);
    L5:
        com.yy.hiyo.bbs.bussiness.post.postdetail.bean.b r6 = this.z;
        if (r6 != null) goto L8;
    L10:
        YYTextView r7 = this.P;
        if (r7 != null) goto L13;
    L15:
        String r8 = " ";
    L16:
        r7.setText(r8);
        return;
    L13:
        if (r5 <= 0) goto L15;
        r8 = com.yy.hiyo.bbs.base.f.a.a(Long.valueOf(r5));
        goto L16
    L8:
        if (this.D == null) goto L10;
        r6.c(r5);
        this.D.H3(this.z);
        goto L10
    }

    private void id(int r6, boolean r7) {
        if (this.D != null) goto L15;
        ArrayList r0 = new ArrayList(2);
        if (r7 == true) goto L7;
        this.A = new com.yy.hiyo.bbs.bussiness.post.postdetail.like.b(getContext(), this.f, this.y);
        com.yy.hiyo.bbs.bussiness.post.postdetail.bean.b r1 = new com.yy.hiyo.bbs.bussiness.post.postdetail.bean.b(x0.k(R.string.title_post_like_list), this.A);
        this.z = r1;
        r0.add(r1);
    L7:
        this.C = new com.yy.hiyo.bbs.bussiness.post.postdetail.comment.d(getContext(), this.f, this, this.y);
        com.yy.hiyo.bbs.bussiness.post.postdetail.bean.a r2 = new com.yy.hiyo.bbs.bussiness.post.postdetail.bean.a(x0.k(R.string.title_post_comment_list), this.C);
        this.B = r2;
        r0.add(r2);
        int r3 = this.f912J;
        if (r3 != 1) goto L11;
        Object r4 = this.B;
    L10:
        int r5 = r0.indexOf(r4);
    L14:
        com.yy.hiyo.bbs.bussiness.post.postdetail.f r8 = new com.yy.hiyo.bbs.bussiness.post.postdetail.f(getContext(), r0, r5, this);
        this.D = r8;
        r8.setTabLayoutVisibility(!r7);
        goto L15
    L11:
        if (r3 != 0) goto L13;
        r4 = this.z;
        goto L10
    L13:
        r5 = 0;
    L15:
        LikeAndComment r9 = new LikeAndComment();
        this.E = r9;
        this.i.add(r6, r9);
    }

    private void initView() {
        View r0 = LayoutInflater.from(getContext()).inflate(R.layout.layout_post_detail_v1, this);
        this.r = (RecycleImageView) r0.findViewById(R.id.backIv);
        this.w = (RecycleImageView) r0.findViewById(R.id.iv_at);
        this.t = (ConstraintLayout) r0.findViewById(R.id.ll_reply_input);
        this.s = (RecycleImageView) r0.findViewById(R.id.moreIv);
        this.u = (SVGAImageView) r0.findViewById(R.id.likeSvga);
        this.v = (YYTextView) r0.findViewById(R.id.tv_detail_reply);
        this.m = (SmartRefreshLayout) r0.findViewById(R.id.srl_reply);
        this.l = (CommonStatusLayout) r0.findViewById(R.id.ly_status);
        this.F = (TopView) r0.findViewById(R.id.topView);
        com.yy.base.taskexecutor.u.X(this.c0, 300);
        View r1 = r0.findViewById(R.id.postDetailStatusBar);
        this.R = r1;
        ConstraintLayout.LayoutParams r2 = (ConstraintLayout.LayoutParams) r1.getLayoutParams();
        ((ViewGroup.MarginLayoutParams) r2).height = StatusBarManager.INSTANCE.getStatusBarHeightWithDefault(this.M);
        this.R.setLayoutParams(r2);
        this.P = (YYTextView) r0.findViewById(R.id.detail_like_num);
        this.Q = (YYTextView) r0.findViewById(R.id.detail_comment_num);
        this.r.setOnClickListener(new com.yy.hiyo.bbs.bussiness.post.postdetail.g(this));
        this.v.setOnClickListener(new k(this));
        r0.findViewById(R.id.rv_detail_share).setOnClickListener(new n(this));
        this.n = (ParentRecyclerView) r0.findViewById(R.id.rv_reply);
        this.h = new me.drakeet.multitype.f(this.i);
        Cd();
        this.n.setAdapter(this.h);
        this.n.addOnScrollListener(new com.yy.hiyo.bbs.bussiness.post.postdetail.t());
        this.n.addOnScrollListener(new o(this));
        this.m.K(false);
        this.m.L(true);
        this.m.T(new p(this));
        RecycleImageView r3 = (RecycleImageView) r0.findViewById(R.id.rv_detail_like);
        this.p = r3;
        r3.setOnClickListener(new q(this));
        RecycleImageView r4 = (RecycleImageView) r0.findViewById(R.id.rv_detail_comment);
        this.q = r4;
        r4.setOnClickListener(new r(this));
        this.w.setOnClickListener(new s(this));
        RecycleImageView r5 = (RecycleImageView) findViewById(R.id.shareIcon);
        this.S = r5;
        r5.setOnClickListener(new com.yy.hiyo.bbs.bussiness.post.postdetail.h(this));
        RecycleImageView r6 = (RecycleImageView) r0.findViewById(R.id.shareAvatar);
        this.T = r6;
        r6.setOnClickListener(new t(this));
        this.F.setViewEventListener(this.O);
    }

    public static /* synthetic */ void jc(j r0, View r1) {
        r0.yd(r1);
    }

    private void kd(int r2, List<BasePostInfo> r3) {
        r3.add(r2, new CommentLikePostInfo());
    }

    static /* synthetic */ void lc(j r0, Spannable r1) {
        r0.Fd(r1);
    }

    static /* synthetic */ BasePostInfo mc(j r0) {
        return r0.k;
    }

    private void od() {
        BasePostInfo r0 = this.k;
        if (r0 != null) goto L5;
    L22:
        com.yy.base.logger.m.d("NewPostDetailPage", "CURRPOST IS NULL OR LOCAL POST" + this.k.getPublishStatus(), new Object[0]);
        return;
    L5:
        if (com.yy.base.utils.r.e(r0.getPostId()) == true) goto L22;
        com.yy.base.logger.m.l("NewPostDetailPage", "size = " + this.k.getReplyCnt() + " " + this.k.getLikeCnt(), new Object[0]);
        if (this.Q == null) goto L15;
        if (this.k.getReplyCnt() == null) goto L15;
        if (this.k.getReplyCnt().longValue() <= 0) goto L13;
        this.Q.setText(com.yy.hiyo.bbs.base.f.a.a(this.k.getReplyCnt()));
        goto L15
    L13:
        this.Q.setText(" ");
    L15:
        if (this.P != null) goto L17;
        return;
    L17:
        if (this.k.getLikeCnt() != null) goto L19;
        return;
    L19:
        if (this.k.getLikeCnt().longValue() <= 0) goto L21;
        this.P.setText(com.yy.hiyo.bbs.base.f.a.a(this.k.getLikeCnt()));
        return;
    L21:
        this.P.setText(" ");
    }

    static /* synthetic */ com.yy.hiyo.share.base.bean.c pc(j r0) {
        return r0.V;
    }

    private void pd(com.yy.hiyo.share.base.bean.c r11) {
        if (this.a != null) goto L6;
        ScaleAnimation r0 = new ScaleAnimation(1.0f, 0.0f, 1.0f, 0.0f, 1, 0.5f, 1, 0.5f);
        this.a = r0;
        r0.setAnimationListener(new i(this, r11));
        this.a.setFillAfter(true);
        this.a.setDuration(200);
        return;
    }

    static /* synthetic */ PostDetailEventPresenter qc(j r0) {
        return r0.O;
    }

    private void qd() {
        if (this.c != null) goto L6;
        ScaleAnimation r0 = new ScaleAnimation(0.8f, 1.0f, 0.8f, 1.0f, 1, 0.5f, 1, 0.5f);
        this.c = r0;
        r0.setAnimationListener(new m(this));
        this.c.setFillAfter(true);
        this.c.setDuration(200);
        return;
    }

    private void rd(com.yy.hiyo.share.base.bean.c r11) {
        if (this.b != null) goto L6;
        ScaleAnimation r0 = new ScaleAnimation(0.0f, 1.0f, 0.0f, 1.0f, 1, 0.5f, 1, 0.5f);
        this.b = r0;
        r0.setAnimationListener(new AnimationAnimationListenerC1098j(this, r11));
        this.b.setFillAfter(true);
        this.b.setDuration(200);
        return;
    }

    private void sd() {
        if (this.d != null) goto L6;
        ScaleAnimation r0 = new ScaleAnimation(1.0f, 0.8f, 1.0f, 0.8f, 1, 0.5f, 1, 0.5f);
        this.d = r0;
        r0.setAnimationListener(new l(this));
        this.d.setFillAfter(true);
        this.d.setDuration(200);
        return;
    }

    static /* synthetic */ RecycleImageView uc(j r0) {
        return r0.T;
    }

    private void vd() {
        this.s.setVisibility(0);
        if (this.H == 17) goto L5;
    L26:
        this.s.setOnClickListener(new com.yy.hiyo.bbs.bussiness.post.postdetail.i(this));
        BasePostInfo r0 = this.k;
        if (r0 != null) goto L29;
    L36:
        q7(false);
    L37:
        com.yy.hiyo.bbs.bussiness.post.postdetail.c r1 = this.f;
        if (r1 == null) goto L43;
        BasePostInfo r2 = this.k;
        if (r2 == null) goto L44;
        r1.topViewInited(r2);
        return;
    L44:
        return;
    L43:
        return;
    L29:
        if (r0.getCreatorUid() == null) goto L36;
        if (this.k.getCreatorUid().longValue() == com.yy.appbase.account.b.n()) goto L36;
        if (this.k.getRelation() == null) goto L36;
        q7(!this.k.getRelation().isFollow());
        goto L37
    L5:
        if (this.k == null) goto L26;
        ChannelPostInfo r3 = this.I;
        if (r3 == null) goto L26;
        if (r3.getMyChannelRole() == null) goto L13;
        if (this.I.getMyChannelRole().intValue() != 15) goto L13;
    L24:
        this.s.setVisibility(0);
    L13:
        if (this.I.getMyChannelRole() == null) goto L21;
        if (this.I.getMyChannelRole().intValue() != 10) goto L21;
        if (this.I.getMyChannelPostOper() == null) goto L21;
        if (this.I.getMyChannelPostOper().intValue() == 1) goto L24;
    L21:
        if (this.k.getCreatorUid() != null) goto L23;
    L25:
        this.s.setVisibility(8);
        goto L26
    L23:
        if (this.k.getCreatorUid().longValue() == com.yy.appbase.account.b.n()) goto L25;
        goto L24
    }

    static /* synthetic */ RecycleImageView wc(j r0) {
        return r0.S;
    }

    private boolean wd() {
        if (getDetailFrom() != 3) goto L5;
        return false;
    L5:
        BasePostInfo r0 = this.k;
        if (r0 == null) goto L11;
        if (r0.getCreatorUid().longValue() != com.yy.appbase.account.b.n()) goto L11;
        return false;
    L11:
        if (com.yy.appbase.util.a.a(((g0) ServiceManagerProxy.getService(g0.class)).u3(com.yy.appbase.account.b.n()).birthday) > 15) goto L13;
        return false;
    L13:
        return true;
    }

    static /* synthetic */ boolean xc(j r0) {
        return r0.wd();
    }

    private /* synthetic */ void xd(View r3) {
        ChannelPostInfo r4 = this.I;
        if (r4 != null) goto L5;
    L8:
        String r5 = "";
    L9:
        com.yy.hiyo.bbs.bussiness.post.channelpost.track.a.a.m("2", r5);
        com.yy.hiyo.bbs.bussiness.post.postdetail.c r6 = this.f;
        if (r6 == null) goto L15;
        BasePostInfo r0 = this.k;
        if (r0 == null) goto L16;
        r6.clickMore(r0);
        return;
    L16:
        return;
    L15:
        return;
    L5:
        if (r4.getMyChannelId() == null) goto L8;
        r5 = this.I.getMyChannelId();
        goto L9
    }

    private /* synthetic */ void yd(View r1) {
        com.yy.hiyo.bbs.bussiness.post.postdetail.c r2 = this.f;
        if (r2 == null) goto L6;
        r2.clickBack();
        return;
    }

    private /* synthetic */ void zd(View r2) {
        BasePostInfo r3 = this.k;
        if (r3 == null) goto L6;
        this.f.clickShare(r3);
        return;
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postdetail.b
    public void C2(@Nullable BasePostInfo r5) {
        SmartRefreshLayout r0 = this.m;
        if (r0 == null) goto L5;
        r0.w();
    L5:
        com.yy.base.taskexecutor.u.Y(this.c0);
        CommonStatusLayout r1 = this.l;
        if (r1 == null) goto L8;
        r1.hideLoading();
    L8:
        if (r5 == null) goto L11;
        com.yy.base.logger.m.l("NewPostDetailPage", "addTopViewInfo, info:%s", new Object[]{r5});
        this.k = r5;
        this.F.setVisibility(0);
        this.F.setData(r5);
        this.O.tf(r5);
        this.F.setMPostDetailFrom(getPostDetailFrom());
        vd();
        od();
        return;
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postdetail.b
    public void C6(@Nullable BasePostInfo r1, @NotNull List<? extends BasePostInfo> r2, @Nullable com.yy.hiyo.bbs.bussiness.post.postdetail.v2.interfaces.d r3, c1 r4) {
        C2(r1);
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postdetail.b
    public void Da() {
        if (this.k != null) goto L5;
        return;
    L5:
        if (this.d0 <= 0) goto L9;
        long r0 = System.currentTimeMillis() - this.d0;
        b1 r2 = b1.a;
        r2.H0(this.k, 1, r0, getPostDetailFrom());
        r2.M0(this.k, 1, r0, getPostDetailFrom(), -1);
        r2.r0(1, r0, getPostDetailFrom(), this.k);
        return;
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postdetail.b
    public void Ib(@NotNull d0 r2) {
        com.yy.hiyo.bbs.bussiness.post.postdetail.like.b r0 = this.A;
        if (r0 == null) goto L6;
        r0.y3(r2);
        return;
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postdetail.b
    public void K0(UserInfoKS r3, p0 r4, BasePostInfo r5) {
        com.yy.hiyo.bbs.widget.i r0 = this.g;
        if (r0 == null) goto L5;
        r0.S(r5.getParentId());
    L5:
        this.v.setText(R.string.tips_bbs_quick_reply_hint);
        com.yy.hiyo.bbs.bussiness.post.postdetail.comment.d r1 = this.C;
        if (r1 == null) goto L9;
        r1.K0(r3, r4, r5);
        return;
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postdetail.b
    public void K7(String r2, com.yy.hiyo.proto.r.d r3, List<? extends BasePostInfo> r4) {
        com.yy.hiyo.bbs.bussiness.post.postdetail.comment.d r0 = this.C;
        if (r0 == null) goto L6;
        r0.v4(r2, r3, r4);
        return;
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postdetail.b
    public void P(@NotNull com.yy.hiyo.share.base.bean.c r2, boolean r3) {
        if (this.T.getVisibility() != 0) goto L5;
        return;
    L5:
        this.V = r2;
        if (r3 == false) goto L8;
        int r4 = 3;
    L9:
        Kd(r4);
        return;
    L8:
        r4 = 1;
        goto L9
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postdetail.b
    public void P8(BasePostInfo r12) {
        if (r12 != null) goto L5;
        return;
    L5:
        if (this.k == r12) goto L12;
        this.k = r12;
        if (this.i.size() <= 0) goto L9;
        this.i.set(0, this.k);
    L10:
        this.h.notifyDataSetChanged();
    L14:
        vd();
        if (this.k.getReplyCnt() != null) goto L17;
    L21:
        b1.a.h1(r12.getTagId(), "" + r12.getPostId(), "2", "" + r12.getToken(), 1, getPostDetailFrom());
        return;
    L17:
        if (this.k.getPostId() == null) goto L21;
        com.yy.hiyo.bbs.bussiness.post.postdetail.c r0 = this.f;
        if (r0 == null) goto L21;
        r0.commentChanged(this.k.getPostId(), this.k.getReplyCnt().longValue());
        goto L21
    L9:
        this.i.add(0, this.k);
        goto L10
    L12:
        if (this.i.size() <= 0) goto L14;
        this.h.notifyItemChanged(0);
        goto L14
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postdetail.b
    public void T8(long r7, @NotNull String r9, int r10, CharSequence r11) {
        if (r11 != null) goto L4;
        r11 = "";
    L4:
        CharSequence r1 = r11;
        BbsEditText.a r0 = BbsEditText.h;
        if (r10 != 2) goto L7;
        boolean r5 = true;
    L8:
        Fd(r0.a(r1, r9, r7, r5));
        return;
    L7:
        r5 = false;
        goto L8
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postdetail.b
    public void U0(y r6) {
        com.yy.hiyo.bbs.bussiness.post.postdetail.bean.a r0 = this.B;
        if (r0 == null) goto L8;
        if (this.D == null) goto L8;
        r0.c(r6.a());
        this.D.H3(this.B);
    L8:
        if (this.Q != null) goto L10;
        return;
    L10:
        if (r6.a() <= 0) goto L12;
        this.Q.setText(com.yy.hiyo.bbs.base.f.a.a(Long.valueOf(r6.a())));
        return;
    L12:
        this.Q.setText(" ");
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postdetail.b
    public void Y7(@NotNull com.yy.framework.core.ui.t r2) {
        r2.z();
        r2.g(true);
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postdetail.b
    public void Zb(BasePostInfo r13, BasePostInfo r14, BasePostInfo r15) {
        com.yy.base.taskexecutor.u.Y(this.c0);
        CommonStatusLayout r0 = this.l;
        if (r0 == null) goto L6;
        r0.hideLoading();
    L6:
        if (r14.getPostType().intValue() == 3) goto L33;
        if (r14.getPostType().intValue() == 4) goto L33;
        if (r14.getPostType().intValue() != 2) goto L45;
        this.i.clear();
        this.k = r13;
        this.i.add(0, r13);
        DetailEnterPostInfo r16 = new DetailEnterPostInfo();
        r16.setPostId(this.k.getPostId());
        this.i.add(1, r16);
        kd(2, this.i);
        vd();
        id(3, true);
        this.C.setFromNotice(true);
        this.C.setMainPostInfo(r13);
        ArrayList r17 = new ArrayList();
        r17.add(0, r14);
        this.C.setLocalData(r17);
        this.h.notifyDataSetChanged();
        this.G = false;
        SmartRefreshLayout r18 = this.m;
        if (r18 == null) goto L15;
        r18.L(false);
    L15:
        ArrayList<BasePostInfo> r19 = r14.getReplys();
        if (r19 == null) goto L21;
        if (r19.size() <= 0) goto L21;
        this.C.t4(r19, r14, r13.getPostId());
    L21:
        if (this.k.getLikeCnt() == null) goto L23;
        long r110 = this.k.getLikeCnt().longValue();
    L24:
        hd(this.k.getLiked(), r110);
        if (this.k.getPostId() != null) goto L27;
    L31:
        b1.a.l0(this.k, 1, "", "", "", "", "", getPostDetailFrom(), "");
        return;
    L27:
        if (this.k.getReplyCnt() == null) goto L31;
        com.yy.hiyo.bbs.bussiness.post.postdetail.c r111 = this.f;
        if (r111 == null) goto L31;
        r111.commentChanged(this.k.getPostId(), this.k.getReplyCnt().longValue());
        goto L31
    L23:
        r110 = 0;
        goto L24
    L45:
        return;
    L33:
        if (r13.getPostType().intValue() != 2) goto L43;
        this.i.clear();
        id(0, true);
        this.C.setFromNotice(true);
        List<BasePostInfo> r1 = new ArrayList();
        CommentTextPostInfo r112 = (CommentTextPostInfo) r13;
        r112.isShowOrigin = true;
        r1.add(0, r112);
        kd(1, r1);
        r1.add(2, r14);
        if (r15 == null) goto L37;
        r1.add(3, r15);
    L37:
        this.C.setLocalData(r1);
        this.h.notifyDataSetChanged();
        ConstraintLayout r113 = this.t;
        if (r113 == null) goto L40;
        r113.setVisibility(8);
    L40:
        this.G = false;
        SmartRefreshLayout r114 = this.m;
        if (r114 == null) goto L47;
        r114.L(false);
        return;
    L47:
        return;
    L43:
        r13.getPostType().intValue();
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postdetail.b
    public void a4(int r2) {
        this.o = r2;
        com.yy.hiyo.bbs.widget.i r0 = this.g;
        if (r0 == null) goto L6;
        r0.n0(r2);
        return;
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postdetail.f.b
    public void a7(@NotNull com.yy.hiyo.bbs.bussiness.post.postdetail.bean.c r3) {
        BasePostInfo r0 = this.k;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.getToken() == null) goto L7;
        String r1 = this.k.getToken();
    L9:
        if ((r3 instanceof com.yy.hiyo.bbs.bussiness.post.postdetail.bean.a) == false) goto L13;
        b1 r4 = b1.a;
        String r2 = "1";
    L11:
        r4.q0(r2, r1);
        return;
    L13:
        if ((r3 instanceof com.yy.hiyo.bbs.bussiness.post.postdetail.bean.b) == false) goto L17;
        r4 = b1.a;
        r2 = "2";
        goto L11
    L17:
        return;
    L7:
        r1 = "";
        goto L9
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postdetail.b
    public void c2(long r8, String r10, int r11, BasePostInfo r12, CharSequence r13) {
        this.g.h0(r12);
        this.g.q0(3);
        BbsEditText.a r1 = BbsEditText.h;
        if (r11 != 2) goto L5;
        boolean r6 = true;
    L6:
        SpannableStringBuilder r9 = r1.a(r13, r10, r8, r6);
        this.g.r0(r9);
        this.g.show();
        this.g.x0(false);
        return;
    L5:
        r6 = false;
        goto L6
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postdetail.b
    public void d(String r2) {
        com.yy.hiyo.bbs.bussiness.post.postdetail.comment.d r0 = this.C;
        if (r0 == null) goto L6;
        r0.d(r2);
        return;
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postdetail.b
    public void da(BasePostInfo r18, boolean r19, BackFlowInfo r20) {
        SmartRefreshLayout r3 = this.m;
        if (r3 == null) goto L5;
        r3.w();
    L5:
        com.yy.base.taskexecutor.u.Y(this.c0);
        CommonStatusLayout r4 = this.l;
        if (r4 == null) goto L8;
        r4.hideLoading();
    L8:
        this.G = true;
        if (r18 == null) goto L45;
        com.yy.base.logger.m.l("NewPostDetailPage", "addPostInfo, info:%s, showTme:%s", new Object[]{r18, Boolean.valueOf(r19)});
        if (r19 == false) goto L13;
        k7(r18, null);
        this.g.k0(x0.k(R.string.tips_bbs_quick_reply_hint));
    L13:
        this.i.clear();
        this.k = r18;
        this.i.add(0, r18);
        C2(r18);
        vd();
        if (r20 == null) goto L16;
        this.i.add(1, r20);
    L17:
        id(2, false);
        this.C.setMainPostInfo(r18);
        this.C.setFromNotice(false);
        this.C.j4();
        com.yy.hiyo.bbs.bussiness.post.postdetail.like.b r2 = this.A;
        if (r2 == null) goto L20;
        r2.setMainPost(r18);
        this.A.C3();
    L20:
        this.h.notifyDataSetChanged();
        if (this.k.getLikeCnt() == null) goto L23;
        long r5 = this.k.getLikeCnt().longValue();
    L24:
        hd(this.k.getLiked(), r5);
        if (this.f == null) goto L34;
        if (r18.getRootId() == null) goto L34;
        if (r18.getCreatorUid() == null) goto L34;
        if (r18.getCreatorUid().longValue() == com.yy.appbase.account.b.n()) goto L34;
        this.f.postShown(r18.getRootId());
    L34:
        if (r18.getPostId() == null) goto L41;
        if (r18.getReplyCnt() == null) goto L41;
        com.yy.hiyo.bbs.bussiness.post.postdetail.c r6 = this.f;
        if (r6 == null) goto L41;
        r6.commentChanged(r18.getPostId(), r18.getReplyCnt().longValue());
    L41:
        if (this.W != 1) goto L43;
        Dd();
        this.W = 0;
    L43:
        b1.a.l0(this.k, 1, "", "", "", "", "", getPostDetailFrom(), "");
        return;
    L23:
        r5 = 0;
        goto L24
    L16:
        kd(1, this.i);
        goto L17
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postdetail.b
    public void e6(a0 r4) {
        if (r4 != null) goto L5;
        return;
    L5:
        if (this.p == null) goto L8;
        hd(r4.b(), r4.c());
        return;
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postdetail.b
    public void f() {
        this.n.setAdapter(null);
        this.W = 0;
        com.yy.base.logger.m.l("NewPostDetailPage", "Recycle RecyclerView", new Object[0]);
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postdetail.b
    public void f5(@NotNull String r2) {
        com.yy.hiyo.bbs.bussiness.post.postdetail.like.b r0 = this.A;
        if (r0 == null) goto L6;
        r0.w3(r2);
        return;
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postdetail.b
    @Nullable
    public BasePostInfo getCurPostInfo() {
        return this.k;
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postdetail.viewholder.post.callback.b
    public int getDefaultImageIndex() {
        return this.K;
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postdetail.b
    public int getDetailFrom() {
        return this.H;
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postdetail.viewholder.post.callback.b
    public void getFullText(@NonNull String r2, com.yy.hiyo.bbs.bussiness.post.postdetail.viewholder.post.callback.a r3) {
        com.yy.hiyo.bbs.bussiness.post.postdetail.c r0 = this.f;
        if (r0 == null) goto L6;
        r0.getFullText(r2, r3);
        return;
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postdetail.viewholder.post.callback.b
    public int getPostDetailFrom() {
        com.yy.hiyo.bbs.bussiness.post.postdetail.c r0 = this.f;
        if (r0 != null) goto L5;
        return -1;
    L5:
        return r0.getPostDetaiFrom();
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postdetail.a
    public void k7(BasePostInfo r6, BasePostInfo r7) {
        if (com.yy.hiyo.bbs.base.f.a.h() == false) goto L6;
        return;
    L6:
        if (this.g != null) goto L8;
        com.yy.hiyo.bbs.widget.i r0 = new com.yy.hiyo.bbs.widget.i(getContext());
        this.g = r0;
        r0.n0(this.o);
        this.g.o0(this.b0);
    L8:
        this.g.q0(3);
        this.g.k0(x0.l(R.string.tips_reply_reply_hint, new Object[]{r6.getCreatorNick()}));
        this.g.p0(r6);
        this.g.m0(r7);
        this.g.show();
        this.g.x0(false);
    }

    @Override // com.yy.framework.core.t
    public void notify(com.yy.framework.core.y r4) {
        if (r4.a != a1.a.l()) goto L8;
        UserInfoKS r5 = ((g0) ServiceManagerProxy.c().U(g0.class)).u3(com.yy.appbase.account.b.n());
        com.yy.hiyo.bbs.bussiness.post.postdetail.like.b r0 = this.A;
        if (r0 == null) goto L9;
        r0.u3(new c0(r5, true));
        return;
    L9:
        return;
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postdetail.b
    public void onBack() {
        com.yy.hiyo.bbs.widget.i r0 = this.g;
        if (r0 == null) goto L6;
        r0.j0();
        return;
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        com.yy.base.taskexecutor.u.Y(this.c0);
        com.yy.framework.core.z.i().t(a1.a.l(), this);
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postdetail.b
    public void onHidden() {
        this.L = false;
        this.T.clearAnimation();
        this.T.setVisibility(8);
        this.S.clearAnimation();
        this.S.setVisibility(0);
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postdetail.b
    public void onShown() {
        this.L = true;
        this.O.sf();
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postdetail.viewholder.post.callback.b
    public void postDeleted(@NotNull String r2) {
        com.yy.hiyo.bbs.bussiness.post.postdetail.c r0 = this.f;
        if (r0 == null) goto L6;
        r0.postDeleted(r2);
        return;
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postdetail.b
    public void q7(boolean r1) {
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postdetail.b
    public void s1() {
        com.yy.hiyo.bbs.bussiness.post.postdetail.comment.d r0 = this.C;
        if (r0 == null) goto L6;
        r0.u4();
        return;
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postdetail.b
    public void sb() {
        this.d0 = System.currentTimeMillis();
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postdetail.b
    public void setBehavior(int r4) {
        com.yy.base.logger.m.l("NewPostDetailPage", "behavior action: %s", new Object[]{Integer.valueOf(r4)});
        this.W = r4;
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postdetail.b
    public void setChannelPostInfo(@NotNull ChannelPostInfo r1) {
        this.I = r1;
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postdetail.b
    public void setDefaultTab(int r1) {
        this.f912J = r1;
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postdetail.b
    public void setEnterDetailFromPage(int r2) {
        this.H = r2;
        this.O.wf(r2);
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postdetail.b
    public void setFromHagoTv(boolean r1) {
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postdetail.b
    public void setImageDefaultIndex(int r4) {
        com.yy.base.logger.m.l("NewPostDetailPage", "===setImageDefaultIndex" + r4, new Object[0]);
        this.K = r4;
    }

    public void setWindowHeight(int r1) {
        this.x = r1;
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postdetail.b
    public void showError() {
        SmartRefreshLayout r0 = this.m;
        if (r0 == null) goto L6;
        r0.w();
        return;
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postdetail.b
    public void w6(String r4, long r5) {
        if (com.yy.base.utils.r.e(r4) == true) goto L19;
        BasePostInfo r0 = this.k;
        if (r0 == null) goto L19;
        if (r0.getPostId().equals(r4) == false) goto L19;
        if (this.k.getLiked() == true) goto L11;
        Gd();
    L11:
        boolean r1 = this.k.getLiked();
        this.k.setLiked(!r1);
        com.yy.hiyo.bbs.bussiness.post.postdetail.c r2 = this.f;
        if (r2 == null) goto L14;
        r2.likeChanged(r4, this.k.getLiked(), r5);
    L14:
        com.yy.hiyo.bbs.bussiness.post.postdetail.like.b r6 = this.A;
        if (r6 == null) goto L23;
        if (r1 == false) goto L18;
        r6.B3(com.yy.appbase.account.b.n());
        return;
    L18:
        this.A.u3(new c0(((g0) ServiceManagerProxy.c().U(g0.class)).u3(com.yy.appbase.account.b.n()), true));
        return;
    L23:
        return;
    L19:
        com.yy.hiyo.bbs.bussiness.post.postdetail.comment.d r3 = this.C;
        if (r3 == null) goto L26;
        r3.Y3(r4, r5);
        return;
    }
}
