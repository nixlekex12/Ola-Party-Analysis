package com.yy.hiyo.bbs.bussiness.post.postdetail.v2.holder;

import android.content.Context;
import android.graphics.Typeface;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.widget.NestedScrollView;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.framework.core.ui.StatusBarManager;
import com.yy.hiyo.bbs.base.bean.TagBean;
import com.yy.hiyo.bbs.base.bean.postinfo.BasePostInfo;
import com.yy.hiyo.bbs.base.bean.sectioninfo.KtvSectionInfo;
import com.yy.hiyo.bbs.base.bean.sectioninfo.n;
import com.yy.hiyo.bbs.base.bean.sectioninfo.o;
import com.yy.hiyo.bbs.bussiness.post.postdetail.comment.ExplicitCommentListView;
import com.yy.hiyo.bbs.bussiness.post.postdetail.v2.widget.BbsDetailScrollView;
import com.yy.hiyo.bbs.bussiness.post.postitem.view.basic.NewPostDetailBottomView;
import com.yy.hiyo.bbs.bussiness.post.postitem.view.basic.TagView;
import com.yy.hiyo.bbs.bussiness.post.postitem.view.basic.TagViewNewStyle;
import com.yy.hiyo.bbs.bussiness.post.postitem.view.section.BannerSectionView;
import com.yy.hiyo.bbs.bussiness.post.postitem.view.section.ImageListViewPagerSectionView;
import com.yy.hiyo.bbs.bussiness.post.postitem.view.section.KtvSectionView;
import com.yy.hiyo.bbs.bussiness.post.postitem.view.section.TextSectionView;
import com.yy.hiyo.bbs.databinding.h1;
import com.yy.hiyo.bbs.widget.DoubleClickToLikeRelativeLayout;
import com.yy.hiyo.bbs.widget.PostTextView;
import com.yy.weight.extensions.k;
import java.util.ArrayList;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class c<T extends BasePostInfo> extends com.yy.hiyo.bbs.bussiness.post.postdetail.v2.holder.a<T> {

    @NotNull
    public static final b p = null;

    @NotNull
    private final h1 f;

    @NotNull
    private final TextSectionView g;

    @NotNull
    private final TagView h;

    @NotNull
    private final ImageListViewPagerSectionView i;

    @NotNull
    private final NewPostDetailBottomView j;

    @NotNull
    private final KtvSectionView k;

    @NotNull
    private final ExplicitCommentListView l;

    @NotNull
    private final DoubleClickToLikeRelativeLayout m;

    @NotNull
    private final BannerSectionView n;

    @NotNull
    private final TagViewNewStyle o;

    public static final class a implements DoubleClickToLikeRelativeLayout.b {
        final /* synthetic */ c<T> a;

        a(c<T> r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.bbs.widget.DoubleClickToLikeRelativeLayout.b
        public void onDoubleClick() {
            com.yy.hiyo.bbs.bussiness.post.postitem.view.a r0 = this.a.u();
            if (r0 == null) goto L6;
            r0.l3();
            return;
        }
    }

    public static final class b {

        @SourceDebugExtension
        public static final class a extends me.drakeet.multitype.d<T, c<T>> {
            final /* synthetic */ com.yy.hiyo.bbs.bussiness.post.postitem.view.a b;

            a(com.yy.hiyo.bbs.bussiness.post.postitem.view.a r1) {
                this.b = r1;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // me.drakeet.multitype.d
            public /* bridge */ /* synthetic */ void d(RecyclerView.a0 r1, Object r2) {
                k((c) r1, (BasePostInfo) r2);
            }

            @Override // me.drakeet.multitype.d
            public /* bridge */ /* synthetic */ RecyclerView.a0 f(LayoutInflater r1, ViewGroup r2) {
                return l(r1, r2);
            }

            protected void k(@NotNull c<T> r2, @NotNull T r3) {
                Intrinsics.checkNotNullParameter(r2, "holder");
                Intrinsics.checkNotNullParameter(r3, "postInfo");
                r2.B(r3);
            }

            @NotNull
            protected c<T> l(@NotNull LayoutInflater r5, @NotNull ViewGroup r6) {
                Intrinsics.checkNotNullParameter(r5, "inflater");
                Intrinsics.checkNotNullParameter(r6, "parent");
                Context r7 = r6.getContext();
                Intrinsics.checkNotNullExpressionValue(r7, "parent.context");
                LayoutInflater r2 = LayoutInflater.from(r7);     // Catch: Exception -> L5
                Intrinsics.checkNotNullExpressionValue(r2, "from(context)");     // Catch: Exception -> L5
                h1 r8 = h1.c(r2, r6, false);     // Catch: Exception -> L5
            L7:
                Intrinsics.checkNotNullExpressionValue(r8, "bindingInflate(\n        …ate\n                    )");
                c<T> r9 = new c(r8);
                r9.C(this.b);
                return r9;
            L5:
                e = move-exception;
                com.yy.framework.extension.c.b.a(r7, e);
                LayoutInflater r10 = LayoutInflater.from(r7);
                Intrinsics.checkNotNullExpressionValue(r10, "from(context)");
                r8 = h1.c(r10, r6, false);
                goto L7
            }
        }

        private b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final <T extends BasePostInfo> me.drakeet.multitype.d<T, c<T>> a(@NotNull com.yy.hiyo.bbs.bussiness.post.postitem.view.a r2) {
            Intrinsics.checkNotNullParameter(r2, "eventListener");
            return new a(r2);
        }
    }

    static {
        p = new b(null);
    }

    public c(@NotNull h1 r6) {
        Intrinsics.checkNotNullParameter(r6, "binding");
        BbsDetailScrollView r0 = r6.b();
        Intrinsics.checkNotNullExpressionValue(r0, "binding.root");
        super(r0);
        this.f = r6;
        TextSectionView r1 = r6.n;
        Intrinsics.checkNotNullExpressionValue(r1, "binding.textSectionView");
        this.g = r1;
        TagView r2 = r6.m;
        Intrinsics.checkNotNullExpressionValue(r2, "binding.tagView");
        this.h = r2;
        ImageListViewPagerSectionView r3 = r6.f;
        Intrinsics.checkNotNullExpressionValue(r3, "binding.imageListViewPagerSectionView");
        this.i = r3;
        NewPostDetailBottomView r4 = r6.i;
        Intrinsics.checkNotNullExpressionValue(r4, "binding.postDetailBottom");
        this.j = r4;
        KtvSectionView r5 = r6.h;
        Intrinsics.checkNotNullExpressionValue(r5, "binding.ktvSectionView");
        this.k = r5;
        ExplicitCommentListView r7 = r6.d;
        Intrinsics.checkNotNullExpressionValue(r7, "binding.explicitCommentList");
        this.l = r7;
        DoubleClickToLikeRelativeLayout r8 = r6.c;
        Intrinsics.checkNotNullExpressionValue(r8, "binding.doubleClickLayout");
        this.m = r8;
        BannerSectionView r9 = r6.b;
        Intrinsics.checkNotNullExpressionValue(r9, "binding.bannerSectionView");
        this.n = r9;
        TagViewNewStyle r10 = r6.l;
        Intrinsics.checkNotNullExpressionValue(r10, "binding.tagNewStyleView");
        this.o = r10;
        ViewGroup.LayoutParams r11 = this.itemView.findViewById(R.id.itemBlank).getLayoutParams();
        r11.height = StatusBarManager.INSTANCE.getStatusBarHeightWithDefault(this.itemView.getContext()) + this.itemView.getContext().getResources().getDimensionPixelOffset(R.dimen.dist_48dp);
        r8.setMOnClickBack(new a(this));
        ((PostTextView) r1.findViewById(R.id.contentTv)).setTypeface(Typeface.defaultFromStyle(1));
    }

    private final void D() {
        if (getAdapterPosition() >= com.yy.hiyo.bbs.bussiness.post.postdetail.v2.holder.a.c.a()) goto L5;
        View r0 = this.itemView;
        Intrinsics.f(r0, "null cannot be cast to non-null type androidx.core.widget.NestedScrollView");
        ((NestedScrollView) r0).p(130);
        return;
    L5:
        View r1 = this.itemView;
        Intrinsics.f(r1, "null cannot be cast to non-null type androidx.core.widget.NestedScrollView");
        ((NestedScrollView) r1).scrollTo(0, 0);
    }

    private final void G() {
        T r0 = getData();
        Intrinsics.checkNotNullExpressionValue(r0, RemoteMessageConst.DATA);
        KtvSectionInfo r1 = o.e(r0);
        if (r1 != null) goto L5;
        return;
    L5:
        c0 r2 = ServiceManagerProxy.c();
        if (r2 == null) goto L8;
        com.yy.appbase.service.audioplay.g r3 = (com.yy.appbase.service.audioplay.g) r2.U(com.yy.appbase.service.audioplay.g.class);
    L9:
        if (r3 != null) goto L12;
        return;
    L12:
        if (r3.isPlaying() == true) goto L14;
        return;
    L14:
        if (Intrinsics.c(r3.zf(), r1.getMAudioUrl()) == false) goto L18;
        this.k.setKtvPlayView(true);
        return;
    L18:
        return;
    L8:
        r3 = null;
        goto L9
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void H(com.yy.hiyo.bbs.base.view.b r2, com.yy.hiyo.bbs.base.bean.sectioninfo.b r3) {
        Intrinsics.f(r2, "null cannot be cast to non-null type android.view.View");
        if (r3 != null) goto L5;
        k.E((View) r2);
        return;
    L5:
        k.Y((View) r2);
        r2.setData(r3);
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postdetail.v2.holder.a
    public void B(@NotNull T r5) {
        Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.DATA);
        super.B(r5);
        this.g.setViewEventListener(u());
        this.h.setViewEventListener(u());
        this.o.setViewEventListener(u());
        this.i.setViewEventListener(u());
        this.j.setViewEventListener(u());
        this.k.setViewEventListener(u());
        this.n.setViewEventListener(u());
        n r0 = o.f(r5);
        View r1 = this.itemView;
        Intrinsics.f(r1, "null cannot be cast to non-null type androidx.core.widget.NestedScrollView");
        ((NestedScrollView) r1).scrollTo(0, 0);
        H(this.g, o.h(r5));
        H(this.h, r0);
        H(this.o, r0);
        H(this.i, o.d(r5));
        H(this.j, r0);
        H(this.k, o.e(r5));
        this.l.setLocalData(r5);
        G();
        ArrayList<TagBean> r6 = r5.getMTags();
        if (r6 != null) goto L5;
    L9:
        D();
        return;
    L5:
        if (r6.size() <= 0) goto L9;
        TagBean r7 = r6.get(0);
        Intrinsics.checkNotNullExpressionValue(r7, "it[0]");
        if (r7.getMType() != 8) goto L9;
        this.h.setVisibility(8);
        this.o.setVisibility(8);
        goto L9
    }

    public final void E(boolean r3) {
        T r0 = getData();
        Intrinsics.checkNotNullExpressionValue(r0, RemoteMessageConst.DATA);
        if (o.e(r0) == null) goto L6;
        this.k.setKtvPlayView(r3);
        return;
    }

    @NotNull
    public final com.yy.hiyo.bbs.bussiness.post.postdetail.v2.interfaces.a F(@Nullable com.yy.hiyo.bbs.bussiness.post.postdetail.v2.interfaces.b r2) {
        this.l.setPostDetailView(r2);
        ExplicitCommentListView r3 = this.l;
        Intrinsics.f(r3, "null cannot be cast to non-null type com.yy.hiyo.bbs.bussiness.post.postdetail.v2.interfaces.IExplicitCommentCallback");
        return r3;
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postdetail.v2.holder.a, com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        B((BasePostInfo) r1);
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postdetail.v2.holder.a
    public void v() {
        super.v();
        T r0 = getData();
        Intrinsics.checkNotNullExpressionValue(r0, RemoteMessageConst.DATA);
        if (o.e(r0) == null) goto L10;
        c0 r1 = ServiceManagerProxy.c();
        if (r1 == null) goto L9;
        com.yy.appbase.service.audioplay.g r2 = (com.yy.appbase.service.audioplay.g) r1.U(com.yy.appbase.service.audioplay.g.class);
        if (r2 == null) goto L9;
        r2.pause();
    L9:
        this.k.setKtvPlayView(false);
    L10:
        T r3 = getData();
        Intrinsics.checkNotNullExpressionValue(r3, RemoteMessageConst.DATA);
        if (o.d(r3) == null) goto L14;
        this.i.A();
        return;
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postdetail.v2.holder.a
    public void y(@NotNull T r3) {
        Intrinsics.checkNotNullParameter(r3, "item");
        TagView r4 = this.h;
        T r0 = getData();
        Intrinsics.checkNotNullExpressionValue(r0, RemoteMessageConst.DATA);
        H(r4, o.f(r0));
        TagViewNewStyle r5 = this.o;
        T r1 = getData();
        Intrinsics.checkNotNullExpressionValue(r1, RemoteMessageConst.DATA);
        H(r5, o.f(r1));
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postdetail.v2.holder.a
    public void z(@NotNull T r3) {
        Intrinsics.checkNotNullParameter(r3, "item");
        TextSectionView r4 = this.g;
        T r0 = getData();
        Intrinsics.checkNotNullExpressionValue(r0, RemoteMessageConst.DATA);
        H(r4, o.h(r0));
    }
}
