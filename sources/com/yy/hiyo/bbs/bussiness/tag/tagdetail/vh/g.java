package com.yy.hiyo.bbs.bussiness.tag.tagdetail.vh;

import android.content.Context;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.load.DataSource;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.opensource.svgaplayer.SVGADynamicEntity;
import com.opensource.svgaplayer.SVGAImageView;
import com.opensource.svgaplayer.z;
import com.yy.appbase.common.vh.BaseVH;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.j0;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.appbase.ui.widget.headframe.HeadFrameImageView;
import com.yy.base.imageloader.k;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.base.utils.w0;
import com.yy.base.utils.x1;
import com.yy.framework.core.t;
import com.yy.framework.core.y;
import com.yy.hiyo.bbs.a1;
import com.yy.hiyo.bbs.b1;
import com.yy.hiyo.bbs.base.bean.m0;
import com.yy.hiyo.bbs.base.bean.postinfo.BasePostInfo;
import com.yy.hiyo.bbs.base.bean.sectioninfo.VideoSectionInfo;
import com.yy.hiyo.bbs.base.bean.sectioninfo.l;
import com.yy.hiyo.bbs.bussiness.common.a0;
import com.yy.hiyo.bbs.e1;
import com.yy.hiyo.bbs.widget.DoubleClickToLikeRelativeLayout;
import com.yy.hiyo.dyres.api.DyResLoader;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.r;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class g extends BaseVH<BasePostInfo> {

    @NotNull
    public static final b s = null;

    @Nullable
    private final com.yy.hiyo.bbs.bussiness.tag.tagdetail.tab.video.a d;

    @NotNull
    private RecycleImageView f;

    @NotNull
    private HeadFrameImageView g;

    @NotNull
    private SVGAImageView h;

    @NotNull
    private YYView i;

    @NotNull
    private YYTextView j;

    @NotNull
    private RecycleImageView k;

    @NotNull
    private SVGAImageView l;

    @NotNull
    private TextView m;

    @NotNull
    private final String n;

    @NotNull
    private final DoubleClickToLikeRelativeLayout o;
    private final int p;
    private final int q;

    @NotNull
    private final t r;

    public static final class a implements DoubleClickToLikeRelativeLayout.b {
        final /* synthetic */ g a;

        a(g r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.bbs.widget.DoubleClickToLikeRelativeLayout.b
        public void onDoubleClick() {
            BasePostInfo r0 = this.a.getData();
            if (r0 == null) goto L5;
            Boolean r1 = Boolean.valueOf(r0.getLiked());
        L6:
            Intrinsics.e(r1);
            if (r1.booleanValue() == true) goto L9;
            g.H(this.a);
        L9:
            b1.a.o1(1);
            return;
        L5:
            r1 = null;
            goto L6
        }
    }

    public static final class b {

        public static final class a extends BaseItemBinder<BasePostInfo, g> {
            final /* synthetic */ com.yy.hiyo.bbs.bussiness.tag.tagdetail.tab.video.a b;

            a(com.yy.hiyo.bbs.bussiness.tag.tagdetail.tab.video.a r1) {
                this.b = r1;
            }

            @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
            public /* bridge */ /* synthetic */ RecyclerView.a0 f(LayoutInflater r1, ViewGroup r2) {
                return q(r1, r2);
            }

            @Override // com.yy.appbase.ui.adapter.BaseItemBinder
            public /* bridge */ /* synthetic */ BaseItemBinder.ViewHolder n(LayoutInflater r1, ViewGroup r2) {
                return q(r1, r2);
            }

            @NotNull
            protected g q(@NotNull LayoutInflater r3, @NotNull ViewGroup r4) {
                Intrinsics.checkNotNullParameter(r3, "inflater");
                Intrinsics.checkNotNullParameter(r4, "parent");
                View r5 = r3.inflate(R.layout.item_tag_video, r4, false);
                Intrinsics.checkNotNullExpressionValue(r5, "itemView");
                return new g(r5, this.b);
            }
        }

        private b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final BaseItemBinder<BasePostInfo, g> a(@Nullable com.yy.hiyo.bbs.bussiness.tag.tagdetail.tab.video.a r2) {
            return new a(r2);
        }
    }

    public static final class c implements com.yy.framework.core.ui.svga.a {
        final /* synthetic */ g a;
        final /* synthetic */ BasePostInfo b;

        public static final class a implements com.yy.base.imageloader.g.d {
            final /* synthetic */ g a;
            final /* synthetic */ z b;

            a(g r1, z r2) {
                this.a = r1;
                this.b = r2;
            }

            private final void a(Bitmap r4) {
                g.K(this.a).setVisibility(4);
                SVGADynamicEntity r0 = new SVGADynamicEntity();
                if (r4 == null) goto L5;
                r0.n(r4, "img_56");
            L5:
                com.opensource.svgaplayer.h r5 = new com.opensource.svgaplayer.h(this.b, r0);
                g.K(this.a).setImageDrawable(r5);
                g.K(this.a).A();
                g.K(this.a).setVisibility(0);
                g.J(this.a).setVisibility(4);
            }

            @Override // com.hiyo.hgimage.api.g
            public void onLoadFailed(@NotNull Exception r2) {
                Intrinsics.checkNotNullParameter(r2, "e");
                a(null);
            }

            @Override // com.yy.base.imageloader.g.d
            public void onResourceReady(@Nullable Bitmap r1) {
                a(r1);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.yy.base.imageloader.g.d
            public /* synthetic */ void onResourceReady(Bitmap r1, boolean r2, DataSource r3) {
                k.a(this, r1, r2, r3);
            }

            @Override // com.hiyo.hgimage.api.g
            public /* bridge */ /* synthetic */ void onResourceReady(Bitmap r1, boolean r2, DataSource r3) {
                k.b(this, r1, r2, r3);
            }
        }

        c(g r1, BasePostInfo r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFailed(@Nullable Exception r1) {
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFinished(@Nullable z r5) {
            if (r5 == null) goto L9;
            Context r0 = this.a.itemView.getContext();
            StringBuilder r1 = new StringBuilder();
            BasePostInfo r2 = this.b;
            if (r2 == null) goto L6;
            String r3 = r2.getCreatorAvatar();
        L7:
            r1.append(r3);
            r1.append(g.I(this.a));
            com.yy.base.imageloader.g.H(r0, r1.toString(), new a(this.a, r5));
            return;
        L6:
            r3 = null;
            goto L7
        }
    }

    public static final class d implements j0 {
        final /* synthetic */ g a;
        final /* synthetic */ BasePostInfo b;

        d(g r1, BasePostInfo r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.appbase.service.j0
        public void n(@Nullable List<Integer> r6) {
            long r0 = g.J(this.a).getUid();
            Long r2 = this.b.getCreatorUid();
            if (r2 != null) goto L6;
            return;
        L6:
            if (r0 == r2.longValue()) goto L8;
            return;
        L8:
            if (r6 == null) goto L10;
            Integer r7 = (Integer) r.j0(r6);
        L11:
            g r1 = this.a;
            if (r7 == null) goto L16;
            g.J(r1).setHeadFrame(((com.yy.appbase.service.t) ServiceManagerProxy.getService(com.yy.appbase.service.t.class)).JD(r7.intValue()));
            return;
        L16:
            return;
        L10:
            r7 = null;
            goto L11
        }
    }

    public static final class e implements com.yy.framework.core.ui.svga.a {
        final /* synthetic */ g a;
        final /* synthetic */ boolean b;

        public static final class a implements com.opensource.svgaplayer.e {
            final /* synthetic */ g a;
            final /* synthetic */ boolean b;

            a(g r1, boolean r2) {
                this.a = r1;
                this.b = r2;
            }

            @Override // com.opensource.svgaplayer.e
            public void b(int r1, double r2) {
            }

            @Override // com.opensource.svgaplayer.e
            public void d() {
            }

            @Override // com.opensource.svgaplayer.e
            public void onFinished() {
                g.M(this.a).setVisibility(8);
                g.L(this.a).setVisibility(0);
                g.L(this.a).setSelected(this.b);
            }

            @Override // com.opensource.svgaplayer.e
            public void onPause() {
            }
        }

        e(g r1, boolean r2) {
            this.a = r1;
            this.b = r2;
        }

        public static /* synthetic */ void a(View r0) {
            b(r0);
        }

        private static final void b(View r0) {
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFailed(@Nullable Exception r2) {
            g.M(this.a).setVisibility(8);
            g.L(this.a).setVisibility(0);
            g.L(this.a).setSelected(this.b);
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFinished(@Nullable z r4) {
            com.yy.hiyo.bbs.base.f.a.i(this.a.itemView.getContext());
            g.L(this.a).setVisibility(4);
            g.M(this.a).setVisibility(0);
            g.M(this.a).A();
            g.M(this.a).setCallback(new a(this.a, this.b));
            g.M(this.a).setOnClickListener(new h());
        }
    }

    static {
        s = new b(null);
    }

    public g(@NotNull View r5, @Nullable com.yy.hiyo.bbs.bussiness.tag.tagdetail.tab.video.a r6) {
        Intrinsics.checkNotNullParameter(r5, "itemView");
        super(r5, null, 2, null);
        this.d = r6;
        View r7 = r5.findViewById(R.id.coverIv);
        Intrinsics.checkNotNullExpressionValue(r7, "itemView.findViewById(R.id.coverIv)");
        this.f = (RecycleImageView) r7;
        View r8 = r5.findViewById(R.id.avatarIv);
        Intrinsics.checkNotNullExpressionValue(r8, "itemView.findViewById(R.id.avatarIv)");
        this.g = (HeadFrameImageView) r8;
        View r9 = r5.findViewById(R.id.avatarSvga);
        Intrinsics.checkNotNullExpressionValue(r9, "itemView.findViewById(R.id.avatarSvga)");
        this.h = (SVGAImageView) r9;
        View r10 = r5.findViewById(R.id.viewOnline);
        Intrinsics.checkNotNullExpressionValue(r10, "itemView.findViewById(R.id.viewOnline)");
        this.i = (YYView) r10;
        View r11 = r5.findViewById(R.id.likeCount);
        Intrinsics.checkNotNullExpressionValue(r11, "itemView.findViewById(R.id.likeCount)");
        this.j = (YYTextView) r11;
        View r12 = r5.findViewById(R.id.likeIv);
        Intrinsics.checkNotNullExpressionValue(r12, "itemView.findViewById(R.id.likeIv)");
        this.k = (RecycleImageView) r12;
        View r13 = r5.findViewById(R.id.likeSvga);
        Intrinsics.checkNotNullExpressionValue(r13, "itemView.findViewById(R.id.likeSvga)");
        this.l = (SVGAImageView) r13;
        View r14 = r5.findViewById(R.id.digestView);
        Intrinsics.checkNotNullExpressionValue(r14, "itemView.findViewById(R.id.digestView)");
        this.m = (TextView) r14;
        String r15 = x1.j(75);
        Intrinsics.checkNotNullExpressionValue(r15, "getCircleThumbnailPostfi…ils.THUMBNAIL_SMALL_SIZE)");
        this.n = r15;
        View r16 = r5.findViewById(R.id.doubleClickToGiveLiveView);
        Intrinsics.checkNotNullExpressionValue(r16, "itemView.findViewById(R.…oubleClickToGiveLiveView)");
        DoubleClickToLikeRelativeLayout r17 = (DoubleClickToLikeRelativeLayout) r16;
        this.o = r17;
        int r0 = w0.j(com.yy.base.g.b) / 2;
        this.p = r0;
        this.q = (int) (((double) r0) * 1.33d);
        t r1 = new com.yy.hiyo.bbs.bussiness.tag.tagdetail.vh.a(this);
        this.r = r1;
        com.yy.framework.core.z.i().p(a1.a.l(), r1);
        this.k.setOnClickListener(new com.yy.hiyo.bbs.bussiness.tag.tagdetail.vh.b(this));
        this.j.setOnClickListener(new com.yy.hiyo.bbs.bussiness.tag.tagdetail.vh.c(this));
        r5.setOnClickListener(new com.yy.hiyo.bbs.bussiness.tag.tagdetail.vh.d(this));
        this.g.setOnClickListener(new com.yy.hiyo.bbs.bussiness.tag.tagdetail.vh.e(this));
        this.h.setOnClickListener(new f(this));
        r17.setMOnClickBack(new a(this));
    }

    public static /* synthetic */ void A(g r0, View r1) {
        C(r0, r1);
    }

    public static /* synthetic */ void B(g r0, View r1) {
        D(r0, r1);
    }

    private static final void C(g r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.N();
    }

    private static final void D(g r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.N();
    }

    private static final void E(g r1, View r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        com.yy.hiyo.bbs.bussiness.tag.tagdetail.tab.video.a r3 = r1.d;
        if (r3 == null) goto L6;
        BasePostInfo r4 = r1.getData();
        Intrinsics.checkNotNullExpressionValue(r4, RemoteMessageConst.DATA);
        r3.a(r4);
        return;
    }

    private static final void F(g r1, View r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        com.yy.hiyo.bbs.bussiness.tag.tagdetail.tab.video.a r3 = r1.d;
        if (r3 == null) goto L6;
        BasePostInfo r4 = r1.getData();
        Intrinsics.checkNotNullExpressionValue(r4, RemoteMessageConst.DATA);
        r3.b(r4);
        return;
    }

    private static final void G(g r1, View r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        com.yy.hiyo.bbs.bussiness.tag.tagdetail.tab.video.a r3 = r1.d;
        if (r3 == null) goto L6;
        BasePostInfo r4 = r1.getData();
        Intrinsics.checkNotNullExpressionValue(r4, RemoteMessageConst.DATA);
        r3.b(r4);
        return;
    }

    public static final /* synthetic */ void H(g r0) {
        r0.N();
    }

    public static final /* synthetic */ String I(g r0) {
        return r0.n;
    }

    public static final /* synthetic */ HeadFrameImageView J(g r0) {
        return r0.g;
    }

    public static final /* synthetic */ SVGAImageView K(g r0) {
        return r0.h;
    }

    public static final /* synthetic */ RecycleImageView L(g r0) {
        return r0.k;
    }

    public static final /* synthetic */ SVGAImageView M(g r0) {
        return r0.l;
    }

    private final void N() {
        if (getData() != null) goto L5;
        return;
    L5:
        if (com.yy.base.utils.r.e(getData().getPostId()) == true) goto L11;
        com.yy.hiyo.bbs.bussiness.tag.tagdetail.tab.video.a r0 = this.d;
        if (r0 == null) goto L12;
        String r1 = getData().getPostId();
        Intrinsics.e(r1);
        boolean r2 = !getData().getLiked();
        m0 r3 = new m0();
        r3.j(getData().getToken());
        r3.f(3);
        Unit r4 = Unit.a;
        r0.like(r1, r2, r3);
        return;
    L12:
        return;
    }

    private static final void P(g r5, y r6) {
        Intrinsics.checkNotNullParameter(r5, "this$0");
        if (r6 != null) goto L5;
    L7:
        boolean r2 = false;
    L8:
        if (r2 == true) goto L10;
        return;
    L10:
        if (r5.getData() != null) goto L12;
        return;
    L12:
        Object r7 = r6.b;
        if ((r7 instanceof a0) == false) goto L22;
        a0 r8 = (a0) r7;
        if (com.yy.base.utils.r.k(r5.getData().getRootId(), r8.d()) == false) goto L23;
        r5.getData().setLiked(r8.b());
        r5.getData().setLikeCnt(Long.valueOf(r8.c()));
        if (r8.e() == false) goto L19;
        r5.O(r8.b(), true, Long.valueOf(r8.c()));
        return;
    L19:
        r5.O(r8.b(), false, Long.valueOf(r8.c()));
        return;
    L23:
        return;
    L22:
        return;
    L5:
        if (r6.a != a1.a.l()) goto L7;
        r2 = true;
        goto L8
    }

    private final void R(boolean r4, boolean r5) {
        if (r4 == false) goto L5;
        if (r5 == false) goto L5;
        DyResLoader r6 = DyResLoader.a;
        SVGAImageView r0 = this.l;
        com.yy.hiyo.dyres.inner.d r1 = e1.b;
        Intrinsics.checkNotNullExpressionValue(r1, "bbs_post_like");
        r6.k(r0, r1, new e(this, r4));
    L6:
        this.j.setSelected(r4);
        return;
    L5:
        this.k.setSelected(r4);
        goto L6
    }

    public static /* synthetic */ void w(g r0, View r1) {
        G(r0, r1);
    }

    public static /* synthetic */ void x(g r0, y r1) {
        P(r0, r1);
    }

    public static /* synthetic */ void y(g r0, View r1) {
        F(r0, r1);
    }

    public static /* synthetic */ void z(g r0, View r1) {
        E(r0, r1);
    }

    public final void O(boolean r3, boolean r4, @Nullable Long r5) {
        String r6 = com.yy.hiyo.bbs.base.f.a.a(r5);
        ViewGroup.LayoutParams r0 = this.k.getLayoutParams();
        Intrinsics.f(r0, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        ConstraintLayout.LayoutParams r1 = (ConstraintLayout.LayoutParams) r0;
        if (com.yy.base.utils.r.k(r6, "0") == false) goto L5;
        com.yy.weight.extensions.k.E(this.j);
        int r7 = 10;
    L6:
        r1.setMarginEnd(CommonExtensionsKt.d(Integer.valueOf(r7)).intValue());
        this.k.setLayoutParams(r1);
        R(r3, r4);
        return;
    L5:
        this.j.setText(r6);
        com.yy.weight.extensions.k.Y(this.j);
        r7 = 4;
        goto L6
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void Q(@NotNull BasePostInfo r8) {
        Intrinsics.checkNotNullParameter(r8, RemoteMessageConst.DATA);
        super.setData(r8);
        ViewGroup.LayoutParams r0 = this.f.getLayoutParams();
        r0.width = this.p;
        r0.height = this.q;
        boolean r2 = true;
        if ((r8 instanceof l) == false) goto L20;
        l r1 = (l) r8;
        if (r1.getVideoSectionInfo() == null) goto L20;
        VideoSectionInfo r3 = r1.getVideoSectionInfo();
        if (r3 != null) goto L9;
    L15:
        StringBuilder r4 = new StringBuilder();
        VideoSectionInfo r5 = r1.getVideoSectionInfo();
        if (r5 == null) goto L18;
        String r6 = r5.getMSnap();
    L19:
        r4.append(r6);
        r4.append(x1.v(r0.width, r0.height, true));
        String r7 = r4.toString();
    L21:
        this.f.setLayoutParams(r0);
        com.yy.base.imageloader.g.Q(this.f, r7);
        com.yy.base.imageloader.g.R(this.g.getCircleImageView(), r8.getCreatorAvatar() + this.n, R.drawable.icon_avatar_default_male);
        this.g.setHeadFrame("");
        HeadFrameImageView r9 = this.g;
        Long r10 = r8.getCreatorUid();
        long r11 = 0;
        if (r10 == null) goto L24;
        long r12 = r10.longValue();
    L25:
        r9.setUid(r12);
        com.yy.appbase.service.t r13 = (com.yy.appbase.service.t) ServiceManagerProxy.getService(com.yy.appbase.service.t.class);
        if (r13 == null) goto L31;
        Long r14 = r8.getCreatorUid();
        if (r14 == null) goto L30;
        r11 = r14.longValue();
    L30:
        r13.at(r11, new d(this, r8));
    L31:
        String r15 = r8.getCid();
        if (r15 != null) goto L34;
    L37:
        boolean r16 = true;
    L39:
        if (r16 == false) goto L48;
        BasePostInfo.a r17 = r8.getExtUserData();
        if (r17 != null) goto L43;
    L45:
        boolean r18 = false;
    L46:
        if (r18 == false) goto L48;
        this.i.setVisibility(0);
    L49:
        BasePostInfo.b r19 = r8.getExtData();
        if (r19 != null) goto L52;
    L54:
        r2 = false;
    L55:
        TextView r20 = this.m;
        if (r2 == false) goto L58;
        r20.setVisibility(0);
    L59:
        O(r8.getLiked(), false, r8.getLikeCnt());
        return;
    L58:
        r20.setVisibility(8);
        goto L59
    L52:
        if (r19.e() != true) goto L54;
    L43:
        if (r17.a() != true) goto L45;
        r18 = true;
    L48:
        this.i.setVisibility(8);
        goto L49
    L34:
        if (r15.length() == 0) goto L37;
        r16 = false;
        goto L39
    L24:
        r12 = 0;
        goto L25
    L18:
        r6 = null;
        goto L19
    L9:
        if (r3.getMHeight() == null) goto L15;
        if (r3.getMWidth() == null) goto L15;
        Integer r21 = r3.getMHeight();
        Intrinsics.e(r21);
        int r22 = r21.intValue();
        Integer r23 = r3.getMWidth();
        Intrinsics.e(r23);
        if (r22 > r23.intValue()) goto L15;
        r0.height = this.p;
    L20:
        r7 = r8.getCreatorAvatar() + x1.v(r0.width, r0.height, true);
        goto L21
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public void onViewAttach() {
        super.onViewAttach();
        BasePostInfo r0 = getData();
        if (r0 == null) goto L5;
        String r1 = r0.getCid();
    L7:
        if (TextUtils.isEmpty(r1) == false) goto L9;
        this.h.setVisibility(8);
        this.g.setVisibility(0);
        return;
    L9:
        BasePostInfo r2 = getData();
        DyResLoader r3 = DyResLoader.a;
        SVGAImageView r4 = this.h;
        com.yy.hiyo.dyres.inner.d r5 = com.yy.hiyo.channel.base.h.a;
        Intrinsics.checkNotNullExpressionValue(r5, "avatar_in_channel_wave");
        r3.k(r4, r5, new c(this, r2));
        this.h.setVisibility(0);
        return;
    L5:
        r1 = null;
        goto L7
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public void onViewDetach() {
        super.onViewDetach();
        this.g.clearAnimation();
        com.yy.framework.core.z.i().t(a1.a.l(), this.r);
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        Q((BasePostInfo) r1);
    }
}
