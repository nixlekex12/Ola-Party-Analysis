package com.yy.hiyo.bbs.bussiness.post.postitem.view.basic;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.text.style.TextAppearanceSpan;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.ScaleAnimation;
import android.widget.LinearLayout;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.opensource.svgaplayer.SVGAImageView;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.widget.MultiAvatarView;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.FontUtils;
import com.yy.base.utils.d1;
import com.yy.base.utils.p1;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.base.utils.x1;
import com.yy.hiyo.bbs.a1;
import com.yy.hiyo.bbs.b1;
import com.yy.hiyo.bbs.base.bean.postinfo.BasePostInfo;
import com.yy.hiyo.bbs.e1;
import com.yy.hiyo.channel.base.bean.ChannelDetailInfo;
import com.yy.hiyo.channel.base.bean.ChannelInfo;
import com.yy.hiyo.dyres.api.DyResLoader;
import com.yy.weight.bubble.BubbleStyle;
import com.yy.weight.bubble.BubbleTextView;
import com.yy.weight.image.CircleImageView;
import com.yy.weight.image.RoundImageView;
import com.yy.weight.span.ChainSpan;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public class BottomView extends BaseBasicView implements View.OnClickListener {

    @NotNull
    public static final a H = null;

    @NotNull
    private final kotlin.j A;
    private int B;

    @Nullable
    private BasePostInfo C;

    @Nullable
    private BasePostInfo D;

    @Nullable
    private com.yy.hiyo.share.base.bean.c E;

    @NotNull
    private final kotlin.j F;

    @NotNull
    private String G;
    protected YYTextView b;
    private YYTextView c;
    protected YYTextView d;
    protected RecycleImageView f;
    protected MultiAvatarView g;
    protected YYTextView h;
    protected RecycleImageView i;
    private SVGAImageView j;
    private CircleImageView k;
    protected RecycleImageView l;
    protected YYTextView m;
    private YYConstraintLayout n;
    private RoundImageView o;
    private YYLinearLayout p;
    private YYTextView q;

    @Nullable
    private ScaleAnimation r;

    @Nullable
    private ScaleAnimation s;
    private boolean t;

    @Nullable
    private ScaleAnimation u;

    @Nullable
    private ScaleAnimation v;
    private boolean w;

    @NotNull
    private final kotlin.j x;

    @NotNull
    private final kotlin.j y;

    @NotNull
    private final kotlin.j z;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements Animation.AnimationListener {
        final /* synthetic */ BottomView a;
        final /* synthetic */ com.yy.hiyo.share.base.bean.c b;

        b(BottomView r1, com.yy.hiyo.share.base.bean.c r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(@Nullable Animation r3) {
            if (BottomView.L(this.a) == true) goto L13;
            this.a.getShareIcon().clearAnimation();
            com.yy.weight.extensions.k.E(this.a.getShareIcon());
            BottomView.O(this.a, this.b);
            CircleImageView r4 = BottomView.M(this.a);
            CircleImageView r0 = null;
            if (r4 != null) goto L7;
            Intrinsics.x("shareAvatar");
            r4 = null;
        L7:
            com.yy.weight.extensions.k.J(r4);
            CircleImageView r5 = BottomView.M(this.a);
            if (r5 != null) goto L10;
            Intrinsics.x("shareAvatar");
        L11:
            r0.startAnimation(BottomView.F(this.a));
            return;
        L10:
            r0 = r5;
            goto L11
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(@Nullable Animation r1) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(@Nullable Animation r1) {
        }
    }

    @SourceDebugExtension
    public static final class c implements Animation.AnimationListener {
        final /* synthetic */ BottomView a;

        c(BottomView r1) {
            this.a = r1;
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(@Nullable Animation r3) {
            CircleImageView r4 = BottomView.M(this.a);
            CircleImageView r0 = null;
            if (r4 != null) goto L5;
            Intrinsics.x("shareAvatar");
            r4 = null;
        L5:
            r4.clearAnimation();
            if (BottomView.L(this.a) == true) goto L18;
            CircleImageView r5 = BottomView.M(this.a);
            if (r5 != null) goto L10;
            Intrinsics.x("shareAvatar");
        L12:
            if (r0.getVisibility() != 0) goto L14;
            boolean r6 = true;
        L15:
            if (r6 == false) goto L19;
            com.yy.base.taskexecutor.u.W(BottomView.J(this.a));
            return;
        L19:
            return;
        L14:
            r6 = false;
            goto L15
        L10:
            r0 = r5;
            goto L12
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(@Nullable Animation r1) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(@Nullable Animation r1) {
        }
    }

    public static final class d implements Animation.AnimationListener {
        final /* synthetic */ BottomView a;
        final /* synthetic */ com.yy.hiyo.share.base.bean.c b;

        d(BottomView r1, com.yy.hiyo.share.base.bean.c r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(@Nullable Animation r4) {
            CircleImageView r5 = BottomView.M(this.a);
            if (r5 != null) goto L5;
            Intrinsics.x("shareAvatar");
            r5 = null;
        L5:
            r5.clearAnimation();
            if (BottomView.L(this.a) == true) goto L9;
            com.yy.base.taskexecutor.u.W(BottomView.J(this.a));
        L9:
            if (this.a.getAttachPage() != 1) goto L12;
            String r6 = "2";
        L15:
            b1.a.e1(BottomView.D(this.a), this.b, r6);
            return;
        L12:
            if (this.a.getAttachPage() != 3) goto L14;
            r6 = "3";
            goto L15
        L14:
            r6 = "1";
            goto L15
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(@Nullable Animation r1) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(@Nullable Animation r1) {
            CircleImageView r2 = BottomView.M(this.a);
            if (r2 != null) goto L5;
            Intrinsics.x("shareAvatar");
            r2 = null;
        L5:
            com.yy.weight.extensions.k.Y(r2);
        }
    }

    @SourceDebugExtension
    public static final class e implements Animation.AnimationListener {
        final /* synthetic */ BottomView a;

        e(BottomView r1) {
            this.a = r1;
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(@Nullable Animation r3) {
            CircleImageView r4 = BottomView.M(this.a);
            CircleImageView r0 = null;
            if (r4 != null) goto L5;
            Intrinsics.x("shareAvatar");
            r4 = null;
        L5:
            r4.clearAnimation();
            if (BottomView.L(this.a) == true) goto L21;
            CircleImageView r5 = BottomView.M(this.a);
            if (r5 != null) goto L11;
            Intrinsics.x("shareAvatar");
            r5 = null;
        L11:
            if (r5.getVisibility() != 0) goto L13;
            boolean r6 = true;
        L14:
            if (r6 == false) goto L22;
            BottomView.N(this.a);
            CircleImageView r7 = BottomView.M(this.a);
            if (r7 != null) goto L18;
            Intrinsics.x("shareAvatar");
        L19:
            r0.startAnimation(BottomView.E(this.a));
            return;
        L18:
            r0 = r7;
            goto L19
        L22:
            return;
        L13:
            r6 = false;
            goto L14
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(@Nullable Animation r1) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(@Nullable Animation r1) {
        }
    }

    public static final class f implements com.yy.framework.core.ui.svga.a {
        final /* synthetic */ BottomView a;

        public static final class a implements com.opensource.svgaplayer.e {
            final /* synthetic */ BottomView a;

            a(BottomView r1) {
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
                SVGAImageView r0 = BottomView.C(this.a);
                if (r0 != null) goto L5;
                Intrinsics.x("likeSvga");
                r0 = null;
            L5:
                r0.setVisibility(8);
            }

            @Override // com.opensource.svgaplayer.e
            public void onPause() {
            }
        }

        f(BottomView r1) {
            this.a = r1;
        }

        public static /* synthetic */ void a(View r0) {
            b(r0);
        }

        private static final void b(View r0) {
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFailed(@Nullable Exception r1) {
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFinished(@Nullable com.opensource.svgaplayer.z r5) {
            com.yy.hiyo.bbs.base.f.a.i(this.a.getContext());
            SVGAImageView r6 = BottomView.C(this.a);
            SVGAImageView r0 = null;
            if (r6 != null) goto L5;
            Intrinsics.x("likeSvga");
            r6 = null;
        L5:
            r6.setVisibility(0);
            SVGAImageView r7 = BottomView.C(this.a);
            if (r7 != null) goto L8;
            Intrinsics.x("likeSvga");
            r7 = null;
        L8:
            r7.A();
            SVGAImageView r8 = BottomView.C(this.a);
            if (r8 != null) goto L11;
            Intrinsics.x("likeSvga");
            r8 = null;
        L11:
            r8.setCallback(new a(this.a));
            SVGAImageView r9 = BottomView.C(this.a);
            if (r9 != null) goto L14;
            Intrinsics.x("likeSvga");
        L15:
            r0.setOnClickListener(new com.yy.hiyo.bbs.bussiness.post.postitem.view.basic.e());
            return;
        L14:
            r0 = r9;
            goto L15
        }
    }

    public static final class g implements com.yy.framework.core.ui.svga.a {
        final /* synthetic */ BottomView a;
        final /* synthetic */ boolean b;

        public static final class a implements com.opensource.svgaplayer.e {
            final /* synthetic */ BottomView a;
            final /* synthetic */ boolean b;

            a(BottomView r1, boolean r2) {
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
                SVGAImageView r0 = BottomView.C(this.a);
                String r1 = null;
                if (r0 != null) goto L5;
                Intrinsics.x("likeSvga");
                r0 = null;
            L5:
                r0.setVisibility(8);
                this.a.getLikeIv().setVisibility(0);
                String r2 = BottomView.B(this.a);
                BasePostInfo r3 = BottomView.K(this.a);
                if (r3 == null) goto L9;
                r1 = r3.getPostId();
            L9:
                if (Intrinsics.c(r2, r1) == false) goto L11;
                this.a.getLikeIv().setSelected(this.b);
            L11:
                BottomView.T(this.a, 2);
            }

            @Override // com.opensource.svgaplayer.e
            public void onPause() {
            }
        }

        g(BottomView r1, boolean r2) {
            this.a = r1;
            this.b = r2;
        }

        public static /* synthetic */ void a(View r0) {
            b(r0);
        }

        private static final void b(View r0) {
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFailed(@Nullable Exception r3) {
            SVGAImageView r4 = BottomView.C(this.a);
            String r0 = null;
            if (r4 != null) goto L5;
            Intrinsics.x("likeSvga");
            r4 = null;
        L5:
            r4.setVisibility(8);
            this.a.getLikeIv().setVisibility(0);
            String r5 = BottomView.B(this.a);
            BasePostInfo r1 = BottomView.K(this.a);
            if (r1 == null) goto L9;
            r0 = r1.getPostId();
        L9:
            if (Intrinsics.c(r5, r0) == false) goto L12;
            this.a.getLikeIv().setSelected(this.b);
            return;
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFinished(@Nullable com.opensource.svgaplayer.z r6) {
            com.yy.hiyo.bbs.base.f.a.i(this.a.getContext());
            this.a.getLikeIv().setVisibility(4);
            SVGAImageView r7 = BottomView.C(this.a);
            SVGAImageView r0 = null;
            if (r7 != null) goto L5;
            Intrinsics.x("likeSvga");
            r7 = null;
        L5:
            r7.setVisibility(0);
            SVGAImageView r8 = BottomView.C(this.a);
            if (r8 != null) goto L8;
            Intrinsics.x("likeSvga");
            r8 = null;
        L8:
            r8.A();
            SVGAImageView r9 = BottomView.C(this.a);
            if (r9 != null) goto L11;
            Intrinsics.x("likeSvga");
            r9 = null;
        L11:
            r9.setCallback(new a(this.a, this.b));
            SVGAImageView r10 = BottomView.C(this.a);
            if (r10 != null) goto L14;
            Intrinsics.x("likeSvga");
        L15:
            r0.setOnClickListener(new com.yy.hiyo.bbs.bussiness.post.postitem.view.basic.g());
            return;
        L14:
            r0 = r10;
            goto L15
        }
    }

    static {
        H = new a(null);
    }

    public BottomView(@NotNull Context r2, @NotNull AttributeSet r3) {
        Intrinsics.checkNotNullParameter(r2, "context");
        Intrinsics.checkNotNullParameter(r3, "attrs");
        super(r2, r3);
        this.x = kotlin.k.b(BottomView$dP40$2.INSTANCE);
        this.y = kotlin.k.b(BottomView$dP46$2.INSTANCE);
        this.z = kotlin.k.b(BottomView$dP12$2.INSTANCE);
        this.A = kotlin.k.b(BottomView$dP8$2.INSTANCE);
        this.F = kotlin.k.b(new BottomView$mShareAvatarRunnable$2(this));
        this.G = "";
        initView();
    }

    public BottomView(@NotNull Context r2, @NotNull AttributeSet r3, int r4) {
        Intrinsics.checkNotNullParameter(r2, "context");
        Intrinsics.checkNotNullParameter(r3, "attrs");
        super(r2, r3, r4);
        this.x = kotlin.k.b(BottomView$dP40$2.INSTANCE);
        this.y = kotlin.k.b(BottomView$dP46$2.INSTANCE);
        this.z = kotlin.k.b(BottomView$dP12$2.INSTANCE);
        this.A = kotlin.k.b(BottomView$dP8$2.INSTANCE);
        this.F = kotlin.k.b(new BottomView$mShareAvatarRunnable$2(this));
        this.G = "";
        initView();
    }

    public static /* synthetic */ void A(com.yy.weight.bubble.g r0, View r1) {
        u0(r0, r1);
    }

    private final void A0(int r4) {
        int r5 = r4 | this.B;
        this.B = r5;
        if (r5 == 3) goto L6;
        return;
    L6:
        if (this.t == false) goto L8;
        return;
    L8:
        com.yy.hiyo.share.base.bean.c r6 = this.E;
        if (r6 != null) goto L11;
        return;
    L11:
        CircleImageView r1 = null;
        if (r6.b() <= 0) goto L18;
        CircleImageView r0 = this.k;
        if (r0 != null) goto L16;
        Intrinsics.x("shareAvatar");
    L17:
        r1.setImageResource(getSharePlatformIcon());
    L23:
        Y(r6);
        RecycleImageView r7 = getShareIcon();
        if (r7 == null) goto L27;
        r7.startAnimation(this.r);
        return;
    L27:
        return;
    L16:
        r1 = r0;
        goto L17
    L18:
        CircleImageView r2 = this.k;
        if (r2 != null) goto L21;
        Intrinsics.x("shareAvatar");
    L22:
        com.yy.base.imageloader.g.R(r1, r6.a() + x1.r(), R.drawable.icon_avatar_default_female);
        goto L23
    L21:
        r1 = r2;
        goto L22
    }

    public static final /* synthetic */ String B(BottomView r0) {
        return r0.G;
    }

    public static final /* synthetic */ SVGAImageView C(BottomView r0) {
        return r0.j;
    }

    public static final /* synthetic */ BasePostInfo D(BottomView r0) {
        return r0.C;
    }

    public static final /* synthetic */ ScaleAnimation E(BottomView r0) {
        return r0.u;
    }

    public static final /* synthetic */ ScaleAnimation F(BottomView r0) {
        return r0.s;
    }

    public static final /* synthetic */ ScaleAnimation H(BottomView r0) {
        return r0.v;
    }

    public static final /* synthetic */ Runnable J(BottomView r0) {
        return r0.getMShareAvatarRunnable();
    }

    public static final /* synthetic */ BasePostInfo K(BottomView r0) {
        return r0.D;
    }

    public static final /* synthetic */ boolean L(BottomView r0) {
        return r0.t;
    }

    public static final /* synthetic */ CircleImageView M(BottomView r0) {
        return r0.k;
    }

    public static final /* synthetic */ void N(BottomView r0) {
        r0.b0();
    }

    public static final /* synthetic */ void O(BottomView r0, com.yy.hiyo.share.base.bean.c r1) {
        r0.c0(r1);
    }

    public static final /* synthetic */ void P(BottomView r0) {
        r0.d0();
    }

    public static final /* synthetic */ void T(BottomView r0, int r1) {
        r0.A0(r1);
    }

    private final void V() {
        YYConstraintLayout r3 = null;
        if (r() == false) goto L16;
        YYLinearLayout r0 = this.p;
        if (r0 != null) goto L8;
        Intrinsics.x("topicLayout");
        r0 = null;
    L8:
        if (r0.getVisibility() == 0) goto L16;
        YYConstraintLayout r1 = this.n;
        if (r1 != null) goto L13;
        Intrinsics.x("toolsLayout");
    L14:
        r3.setVisibility(8);
        getTimeTv().setVisibility(8);
        ViewGroup.LayoutParams r2 = getBottomTv().getLayoutParams();
        Intrinsics.f(r2, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ((ViewGroup.MarginLayoutParams) r2).topMargin = getDP8();
        return;
    L13:
        r3 = r1;
    L16:
        YYConstraintLayout r4 = this.n;
        if (r4 != null) goto L19;
        Intrinsics.x("toolsLayout");
    L20:
        r3.setVisibility(0);
        ViewGroup.LayoutParams r5 = getBottomTv().getLayoutParams();
        Intrinsics.f(r5, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ((ViewGroup.MarginLayoutParams) r5).topMargin = 0;
        return;
    L19:
        r3 = r4;
        goto L20
    }

    private final void X(BasePostInfo r6) {
        if (com.yy.base.utils.r.e(r6.getViewCnt()) == false) goto L5;
    L8:
        getBottomTv().setVisibility(8);
        return;
    L5:
        if (com.yy.base.utils.r.k(r6.getCreatorUid(), Long.valueOf(com.yy.appbase.account.b.n())) == false) goto L8;
        getBottomTv().setVisibility(0);
        String r7 = x0.l(R.string.tips_post_views, new Object[]{r6.getViewCnt()});
        TextAppearanceSpan r0 = com.yy.weight.span.f.d().e(12).c(com.yy.base.utils.i.e("#999999")).b();
        ChainSpan r3 = ChainSpan.b.c(ChainSpan.h, null, 1, null);
        Intrinsics.checkNotNullExpressionValue(r0, "textSpan");
        r3.w(r7, new Object[]{r0}).a(new BottomView$initBottomTv$1(this)).build();
    }

    private final void Y(com.yy.hiyo.share.base.bean.c r11) {
        if (this.r != null) goto L6;
        ScaleAnimation r0 = new ScaleAnimation(1.0f, 0.0f, 1.0f, 0.0f, 1, 0.5f, 1, 0.5f);
        this.r = r0;
        r0.setAnimationListener(new b(this, r11));
        r0.setFillAfter(true);
        r0.setDuration(200);
        return;
    }

    private final void b0() {
        if (this.u != null) goto L6;
        ScaleAnimation r0 = new ScaleAnimation(0.8f, 1.0f, 0.8f, 1.0f, 1, 0.5f, 1, 0.5f);
        this.u = r0;
        r0.setAnimationListener(new c(this));
        r0.setFillAfter(true);
        r0.setDuration(500);
        return;
    }

    private final void c0(com.yy.hiyo.share.base.bean.c r11) {
        if (this.s != null) goto L6;
        ScaleAnimation r0 = new ScaleAnimation(0.0f, 1.0f, 0.0f, 1.0f, 1, 0.5f, 1, 0.5f);
        this.s = r0;
        r0.setAnimationListener(new d(this, r11));
        r0.setFillAfter(true);
        r0.setDuration(200);
        return;
    }

    private final void d0() {
        if (this.v != null) goto L6;
        ScaleAnimation r0 = new ScaleAnimation(1.0f, 0.8f, 1.0f, 0.8f, 1, 0.5f, 1, 0.5f);
        this.v = r0;
        r0.setAnimationListener(new e(this));
        r0.setFillAfter(true);
        r0.setDuration(500);
        return;
    }

    private final void e0(BasePostInfo r9) {
        YYTextView r0 = getTimeTv();
        com.yy.hiyo.bbs.base.f r1 = com.yy.hiyo.bbs.base.f.a;
        r0.setText(r1.b(r9.getModifyTime()));
        Integer r2 = r9.getPublishStatus();
        if (r2 != null) goto L6;
    L8:
        if (r2 != null) goto L11;
    L13:
        getTimeTv().setVisibility(0);
    L14:
        int r3 = r9.getVisibility();
        if (r3 == 1) goto L25;
        if (r3 != 2) goto L18;
        getTimeTv().setText(r1.b(r9.getModifyTime()) + "  | ");
        int r10 = R.drawable.icon_publish_sync_fans;
    L26:
        Drawable r11 = x0.e(r10);
        r11.setBounds(0, 0, getDP12(), getDP12());
        r11.setAlpha(153);
        getTimeTv().setCompoundDrawables(null, null, r11, null);
        return;
    L18:
        if (r3 != 3) goto L20;
        getTimeTv().setText(r1.b(r9.getModifyTime()) + "  | ");
        r10 = R.drawable.icon_publish_sync_friend;
        goto L26
    L20:
        if (r3 == 4) goto L22;
        getTimeTv().setCompoundDrawables(null, null, null, null);
        return;
    L22:
        getTimeTv().setText(r1.b(r9.getModifyTime()) + "  | ");
        r10 = R.drawable.icon_publish_sync_group;
        goto L26
    L25:
        getTimeTv().setText(r1.b(r9.getModifyTime()) + "  | ");
        r10 = R.drawable.icon_publish_just_me;
        goto L26
    L11:
        if (r2.intValue() != 2) goto L13;
    L7:
        getTimeTv().setVisibility(8);
        goto L14
    L6:
        if (r2.intValue() != 1) goto L8;
        goto L7
    }

    private final boolean f0() {
        if (com.yy.base.utils.network.g.N(getContext()) == true) goto L9;
        com.yy.appbase.ui.toast.h.c(x0.k(R.string.network_error), 0);
        DyResLoader r0 = DyResLoader.a;
        SVGAImageView r1 = this.j;
        if (r1 != null) goto L7;
        Intrinsics.x("likeSvga");
        r1 = null;
    L7:
        com.yy.hiyo.dyres.inner.d r2 = e1.b;
        Intrinsics.checkNotNullExpressionValue(r2, "bbs_post_like");
        r0.k(r1, r2, new f(this));
        return true;
    L9:
        return false;
    }

    private final int getDP12() {
        return ((Number) this.z.getValue()).intValue();
    }

    private final int getDP40() {
        return ((Number) this.x.getValue()).intValue();
    }

    private final int getDP46() {
        return ((Number) this.y.getValue()).intValue();
    }

    private final int getDP8() {
        return ((Number) this.A.getValue()).intValue();
    }

    private final String getFamilyId() {
        com.yy.hiyo.bbs.bussiness.post.channelpost.a.C1092a r0 = com.yy.hiyo.bbs.bussiness.post.channelpost.a.c;
        if (p1.G(r0.a()) == true) goto L12;
        ChannelDetailInfo r1 = com.yy.hiyo.bbs.bussiness.family.d.d;
        if (r1 == null) goto L10;
        ChannelInfo r2 = r1.baseInfo;
        if (r2 == null) goto L10;
        return r2.gid;
    L10:
        return null;
    L12:
        return r0.a();
    }

    private final Runnable getMShareAvatarRunnable() {
        return (Runnable) this.F.getValue();
    }

    private final int getSharePlatformIcon() {
        com.yy.hiyo.share.base.bean.c r0 = this.E;
        Intrinsics.e(r0);
        int r1 = r0.b();
        if (r1 != 1) goto L5;
        return R.drawable.ico_share_line;
    L5:
        if (r1 != 2) goto L7;
        return R.drawable.ico_share_whatsapp;
    L7:
        if (r1 != 3) goto L9;
        return R.drawable.ico_share_ins;
    L9:
        if (r1 != 5) goto L11;
        return R.drawable.ico_share_facebook;
    L11:
        if (r1 == 6) goto L13;
        return R.drawable.icon_avatar_default_female;
    L13:
        return R.drawable.ico_share_messenger;
    }

    private final void initView() {
        View.inflate(getContext(), h0(), this);
        setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        setOrientation(1);
        setPadding(0, 0, 0, w0.d(3.0f));
        View r0 = findViewById(R.id.bottomTv);
        Intrinsics.checkNotNullExpressionValue(r0, "findViewById(R.id.bottomTv)");
        setBottomTv((YYTextView) r0);
        View r1 = findViewById(R.id.chatTv);
        Intrinsics.checkNotNullExpressionValue(r1, "findViewById(R.id.chatTv)");
        this.c = (YYTextView) r1;
        View r2 = findViewById(R.id.commentCntTv);
        Intrinsics.checkNotNullExpressionValue(r2, "findViewById(R.id.commentCntTv)");
        setCommentCntTv((YYTextView) r2);
        View r3 = findViewById(R.id.commentIv);
        Intrinsics.checkNotNullExpressionValue(r3, "findViewById(R.id.commentIv)");
        setCommentIv((RecycleImageView) r3);
        View r4 = findViewById(R.id.likeAvatars);
        Intrinsics.checkNotNullExpressionValue(r4, "findViewById(R.id.likeAvatars)");
        setLikeAvatars((MultiAvatarView) r4);
        View r5 = findViewById(R.id.likeCntTv);
        Intrinsics.checkNotNullExpressionValue(r5, "findViewById(R.id.likeCntTv)");
        setLikeCntTv((YYTextView) r5);
        View r6 = findViewById(R.id.likeIv);
        Intrinsics.checkNotNullExpressionValue(r6, "findViewById(R.id.likeIv)");
        setLikeIv((RecycleImageView) r6);
        View r7 = findViewById(R.id.likeSvga);
        Intrinsics.checkNotNullExpressionValue(r7, "findViewById(R.id.likeSvga)");
        this.j = (SVGAImageView) r7;
        View r8 = findViewById(R.id.shareAvatar);
        Intrinsics.checkNotNullExpressionValue(r8, "findViewById(R.id.shareAvatar)");
        this.k = (CircleImageView) r8;
        View r9 = findViewById(R.id.shareIcon);
        Intrinsics.checkNotNullExpressionValue(r9, "findViewById(R.id.shareIcon)");
        setShareIcon((RecycleImageView) r9);
        View r10 = findViewById(R.id.timeTv);
        Intrinsics.checkNotNullExpressionValue(r10, "findViewById(R.id.timeTv)");
        setTimeTv((YYTextView) r10);
        View r11 = findViewById(R.id.toolsLayout);
        Intrinsics.checkNotNullExpressionValue(r11, "findViewById(R.id.toolsLayout)");
        this.n = (YYConstraintLayout) r11;
        View r12 = findViewById(R.id.topicIv);
        Intrinsics.checkNotNullExpressionValue(r12, "findViewById(R.id.topicIv)");
        this.o = (RoundImageView) r12;
        View r13 = findViewById(R.id.topicLayout);
        Intrinsics.checkNotNullExpressionValue(r13, "findViewById(R.id.topicLayout)");
        this.p = (YYLinearLayout) r13;
        View r14 = findViewById(R.id.topicTv);
        Intrinsics.checkNotNullExpressionValue(r14, "findViewById(R.id.topicTv)");
        this.q = (YYTextView) r14;
        getLikeIv().setOnClickListener(this);
        getLikeCntTv().setOnClickListener(this);
        getCommentIv().setOnClickListener(this);
        getCommentCntTv().setOnClickListener(this);
        getShareIcon().setOnClickListener(this);
        CircleImageView r15 = this.k;
        if (r15 != null) goto L5;
        Intrinsics.x("shareAvatar");
        r15 = null;
    L5:
        r15.setOnClickListener(this);
        YYTextView r16 = getLikeCntTv();
        FontUtils.FontType r17 = FontUtils.FontType.DINMittelschriftAlternate;
        FontUtils.d(r16, FontUtils.b(r17));
        FontUtils.d(getCommentCntTv(), FontUtils.b(r17));
        getLikeAvatars().setOnClickListener(this);
    }

    private final void m0() {
        if (com.yy.hiyo.login.base.utils.a.a(30) == false) goto L6;
        return;
    L6:
        if (com.yy.hiyo.bbs.bussiness.family.d.c == false) goto L10;
        if (com.yy.hiyo.bbs.bussiness.family.d.f >= 5) goto L10;
    L11:
        new com.yy.hiyo.bbs.bussiness.family.c(getContext(), getFamilyId()).show();
        return;
    L10:
        if (com.yy.hiyo.bbs.bussiness.post.channelpost.a.c.b() == true) goto L11;
        com.yy.framework.core.z.i().l(com.yy.framework.core.y.a(a1.a.o()));
        com.yy.hiyo.bbs.bussiness.post.postitem.view.a r0 = getMViewEventListener();
        if (r0 == null) goto L17;
        r0.n6();
    L17:
        if (l0() == false) goto L20;
        s0();
        return;
    }

    private static final void o0(BottomView r2, View r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        com.yy.hiyo.bbs.bussiness.post.postitem.view.a r4 = r2.getMViewEventListener();
        if (r4 == null) goto L5;
        r4.Ua();
    L5:
        BasePostInfo r5 = r2.C;
        if (r5 == null) goto L13;
        b1 r0 = b1.a;
        int r1 = r2.getAttachPage();
        com.yy.hiyo.bbs.bussiness.post.postitem.view.a r6 = r2.getMViewEventListener();
        if (r6 == null) goto L10;
        int r7 = r6.getPostDetailFrom();
    L11:
        r0.t(r1, r5, r7);
        return;
    L10:
        r7 = -1;
        goto L11
    }

    private final void r0(boolean r4, boolean r5) {
        if (r4 == false) goto L15;
        if (r5 == false) goto L15;
        BasePostInfo r6 = this.D;
        SVGAImageView r0 = null;
        if (r6 == null) goto L7;
        String r7 = r6.getPostId();
    L8:
        if (r7 != null) goto L10;
        r7 = "";
    L10:
        this.G = r7;
        DyResLoader r8 = DyResLoader.a;
        SVGAImageView r1 = this.j;
        if (r1 != null) goto L13;
        Intrinsics.x("likeSvga");
    L14:
        com.yy.hiyo.dyres.inner.d r2 = e1.b;
        Intrinsics.checkNotNullExpressionValue(r2, "bbs_post_like");
        r8.k(r0, r2, new g(this, r4));
    L18:
        getLikeCntTv().setSelected(r4);
        return;
    L13:
        r0 = r1;
        goto L14
    L7:
        r7 = null;
    L15:
        getLikeIv().setSelected(r4);
        if (r4 == false) goto L18;
        com.yy.base.taskexecutor.u.X(new com.yy.hiyo.bbs.bussiness.post.postitem.view.basic.d(this), 1000);
        goto L18
    }

    public static /* synthetic */ void s(BottomView r0, View r1) {
        o0(r0, r1);
    }

    private final void s0() {
        View r0 = View.inflate(getContext(), R.layout.dialog_bbs_square_like_guide, null);
        BubbleTextView r1 = (BubbleTextView) r0.findViewById(R.id.create_bubble_tv);
        r1.setText(x0.k(R.string.tips_like_in_square_guide));
        r1.setFillColor(Color.parseColor("#59cb31"));
        r1.setCornerRadius(w0.d(3.0f));
        final com.yy.weight.bubble.g r2 = new com.yy.weight.bubble.g(r0, r1);
        r0.setOnClickListener(new com.yy.hiyo.bbs.bussiness.post.postitem.view.basic.a(r2));
        r2.r(getLikeIv(), BubbleStyle.ArrowDirection.Up, w0.d(5.0f));
        com.yy.base.taskexecutor.u.X(new com.yy.hiyo.bbs.bussiness.post.postitem.view.basic.b(r2), 5000);
    }

    private static final void setLikeView$lambda$3(BottomView r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.A0(2);
    }

    public static /* synthetic */ void u(com.yy.weight.bubble.g r0) {
        v0(r0);
    }

    private static final void u0(com.yy.weight.bubble.g r1, View r2) {
        Intrinsics.checkNotNullParameter(r1, "$bubbleWindow");
        r1.dismiss();
        com.yy.framework.core.v.r().b(com.yy.appbase.a.t.a, 2);
    }

    private static final void v0(com.yy.weight.bubble.g r1) {
        Intrinsics.checkNotNullParameter(r1, "$bubbleWindow");
        r1.dismiss();
    }

    public static /* synthetic */ void z(BottomView r0) {
        setLikeView$lambda$3(r0);
    }

    public final void U(@Nullable Long r2) {
        String r3 = com.yy.hiyo.bbs.base.f.a.a(r2);
        if (com.yy.base.utils.r.k(r3, "0") == false) goto L5;
        getCommentCntTv().setText("");
        return;
    L5:
        getCommentCntTv().setText(r3);
    }

    public final boolean g0() {
        CircleImageView r0 = this.k;
        if (r0 != null) goto L6;
        Intrinsics.x("shareAvatar");
        r0 = null;
    L6:
        if (r0.getVisibility() != 0) goto L8;
        return true;
    L8:
        return false;
    }

    @NotNull
    protected final YYTextView getBottomTv() {
        YYTextView r0 = this.b;
        if (r0 == null) goto L5;
        return r0;
    L5:
        Intrinsics.x("bottomTv");
        return null;
    }

    @NotNull
    protected final YYTextView getCommentCntTv() {
        YYTextView r0 = this.d;
        if (r0 == null) goto L5;
        return r0;
    L5:
        Intrinsics.x("commentCntTv");
        return null;
    }

    @NotNull
    protected final RecycleImageView getCommentIv() {
        RecycleImageView r0 = this.f;
        if (r0 == null) goto L5;
        return r0;
    L5:
        Intrinsics.x("commentIv");
        return null;
    }

    @NotNull
    protected final MultiAvatarView getLikeAvatars() {
        MultiAvatarView r0 = this.g;
        if (r0 == null) goto L5;
        return r0;
    L5:
        Intrinsics.x("likeAvatars");
        return null;
    }

    @NotNull
    protected final YYTextView getLikeCntTv() {
        YYTextView r0 = this.h;
        if (r0 == null) goto L5;
        return r0;
    L5:
        Intrinsics.x("likeCntTv");
        return null;
    }

    @NotNull
    protected final RecycleImageView getLikeIv() {
        RecycleImageView r0 = this.i;
        if (r0 == null) goto L5;
        return r0;
    L5:
        Intrinsics.x("likeIv");
        return null;
    }

    @NotNull
    protected final RecycleImageView getShareIcon() {
        RecycleImageView r0 = this.l;
        if (r0 == null) goto L5;
        return r0;
    L5:
        Intrinsics.x("shareIcon");
        return null;
    }

    @NotNull
    protected final YYTextView getTimeTv() {
        YYTextView r0 = this.m;
        if (r0 == null) goto L5;
        return r0;
    L5:
        Intrinsics.x("timeTv");
        return null;
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postitem.view.basic.BaseBasicView, com.yy.hiyo.bbs.bussiness.post.postitem.view.BaseView, com.yy.base.memoryrecycle.views.YYLinearLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public int h0() {
        return R.layout.view_post_bottom;
    }

    public final void j0() {
        com.yy.hiyo.bbs.bussiness.post.postitem.view.a r0 = getMViewEventListener();
        if (r0 == null) goto L5;
        r0.l3();
    L5:
        l0();
    }

    public final void k0(boolean r2, boolean r3, @Nullable Long r4, @NotNull List<String> r5) {
        Intrinsics.checkNotNullParameter(r5, "likedAvatarUrls");
        String r6 = com.yy.hiyo.bbs.base.f.a.a(r4);
        if (com.yy.base.utils.r.k(r6, "0") == false) goto L5;
        getLikeCntTv().setText("");
    L6:
        r0(r2, r3);
        r5.isEmpty();
        getLikeAvatars().setVisibility(8);
        return;
    L5:
        getLikeCntTv().setText(r6);
        goto L6
    }

    public final boolean l0() {
        if (d1.g("bbs_square_like_guide" + com.yy.appbase.account.b.n(), true) == false) goto L6;
        d1.u("bbs_square_like_guide" + com.yy.appbase.account.b.n(), false);
        return true;
    L6:
        return false;
    }

    @Override // com.yy.base.memoryrecycle.views.YYLinearLayout, android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.t = false;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(@Nullable View r4) {
        if (com.yy.hiyo.bbs.bussiness.family.d.c == false) goto L7;
        if (com.yy.hiyo.bbs.bussiness.family.d.f >= 5) goto L7;
    L8:
        new com.yy.hiyo.bbs.bussiness.family.c(getContext(), getFamilyId()).show();
        return;
    L7:
        if (com.yy.hiyo.bbs.bussiness.post.channelpost.a.c.b() == true) goto L8;
        CircleImageView r0 = null;
        if (r4 == null) goto L13;
        Integer r5 = Integer.valueOf(r4.getId());
    L15:
        if (r5 == null) goto L23;
        if (r5.intValue() != R.id.likeIv) goto L23;
        if (f0() == true) goto L91;
        m0();
        return;
    L91:
        return;
    L23:
        if (r5 == null) goto L33;
        if (r5.intValue() != R.id.likeCntTv) goto L33;
        if (f0() == true) goto L93;
        com.yy.hiyo.bbs.bussiness.post.postitem.view.a r6 = getMViewEventListener();
        if (r6 == null) goto L94;
        r6.n6();
        return;
    L94:
        return;
    L93:
        return;
    L33:
        if (r5 == null) goto L41;
        if (r5.intValue() != R.id.commentIv) goto L41;
        com.yy.hiyo.bbs.bussiness.post.postitem.view.a r7 = getMViewEventListener();
        if (r7 == null) goto L96;
    L39:
        r7.c0();
        return;
    L96:
        return;
    L41:
        if (r5 == null) goto L49;
        if (r5.intValue() != R.id.commentCntTv) goto L49;
        r7 = getMViewEventListener();
        if (r7 != null) goto L39;
        return;
    L49:
        if (r5 == null) goto L57;
        if (r5.intValue() != R.id.likeAvatars) goto L57;
        com.yy.hiyo.bbs.bussiness.post.postitem.view.a r8 = getMViewEventListener();
        if (r8 == null) goto L99;
        r8.hb();
        return;
    L99:
        return;
    L57:
        if (r5 == null) goto L65;
        if (r5.intValue() != R.id.shareIcon) goto L65;
        com.yy.hiyo.bbs.bussiness.post.postitem.view.a r9 = getMViewEventListener();
        if (r9 == null) goto L101;
        r9.u7();
        return;
    L101:
        return;
    L65:
        if (r5 != null) goto L68;
        return;
    L68:
        if (r5.intValue() != R.id.shareAvatar) goto L103;
        com.yy.hiyo.share.base.bean.c r10 = this.E;
        Intrinsics.e(r10);
        if (r10.b() <= 0) goto L79;
        com.yy.appbase.service.c0 r11 = ServiceManagerProxy.c();
        Intrinsics.e(r11);
        com.yy.hiyo.share.base.c r12 = (com.yy.hiyo.share.base.c) r11.U(com.yy.hiyo.share.base.c.class);
        com.yy.hiyo.share.base.bean.c r1 = this.E;
        Intrinsics.e(r1);
        if (r12.HF(r1.b()) == false) goto L76;
        com.yy.hiyo.bbs.bussiness.post.postitem.view.a r13 = getMViewEventListener();
        if (r13 == null) goto L82;
        r13.da();
    L82:
        com.yy.base.taskexecutor.u.Z(getMShareAvatarRunnable());
        CircleImageView r14 = this.k;
        if (r14 != null) goto L85;
        Intrinsics.x("shareAvatar");
        r14 = null;
    L85:
        r14.clearAnimation();
        CircleImageView r15 = this.k;
        if (r15 != null) goto L88;
        Intrinsics.x("shareAvatar");
    L89:
        com.yy.weight.extensions.k.E(r0);
        com.yy.weight.extensions.k.Y(getShareIcon());
        return;
    L88:
        r0 = r15;
        goto L89
    L76:
        com.yy.hiyo.bbs.bussiness.post.postitem.view.a r16 = getMViewEventListener();
        if (r16 == null) goto L82;
        r16.u7();
        goto L82
    L79:
        com.yy.hiyo.bbs.bussiness.post.postitem.view.a r17 = getMViewEventListener();
        if (r17 == null) goto L82;
        r17.A2();
        goto L82
    L103:
        return;
    L13:
        r5 = null;
        goto L15
    }

    @Override // com.yy.base.memoryrecycle.views.YYLinearLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        boolean r0 = true;
        this.t = true;
        CircleImageView r1 = this.k;
        CircleImageView r2 = null;
        if (r1 != null) goto L6;
        Intrinsics.x("shareAvatar");
        r1 = null;
    L6:
        if (r1.getVisibility() == 0) goto L9;
        r0 = false;
    L9:
        if (r0 == false) goto L15;
        CircleImageView r3 = this.k;
        if (r3 != null) goto L13;
        Intrinsics.x("shareAvatar");
    L14:
        com.yy.weight.extensions.k.E(r2);
        com.yy.weight.extensions.k.Y(getShareIcon());
        goto L15
    L13:
        r2 = r3;
    L15:
        com.yy.base.taskexecutor.u.Z(getMShareAvatarRunnable());
    }

    protected final void setBottomTv(@NotNull YYTextView r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.b = r2;
    }

    protected final void setCommentCntTv(@NotNull YYTextView r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.d = r2;
    }

    protected final void setCommentIv(@NotNull RecycleImageView r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.f = r2;
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postitem.view.basic.BaseBasicView
    public void setData(@NotNull BasePostInfo r12) {
        Intrinsics.checkNotNullParameter(r12, RemoteMessageConst.DATA);
        this.D = r12;
        boolean r2 = true;
        CircleImageView r6 = null;
        if (r() == false) goto L14;
        YYConstraintLayout r0 = this.n;
        if (r0 != null) goto L7;
        Intrinsics.x("toolsLayout");
        r0 = null;
    L7:
        ViewGroup.LayoutParams r1 = r0.getLayoutParams();
        r1.height = getDP40();
        YYConstraintLayout r7 = this.n;
        if (r7 != null) goto L10;
        Intrinsics.x("toolsLayout");
        r7 = null;
    L10:
        r7.setLayoutParams(r1);
        getLikeIv().setVisibility(8);
        getCommentIv().setVisibility(8);
        SVGAImageView r3 = this.j;
        if (r3 != null) goto L13;
        Intrinsics.x("likeSvga");
        r3 = null;
    L13:
        r3.setVisibility(8);
        getLikeCntTv().setVisibility(8);
        getCommentCntTv().setVisibility(8);
        getLikeAvatars().setVisibility(8);
        V();
        X(r12);
    L62:
        com.yy.hiyo.bbs.bussiness.post.postitem.view.a r4 = getMViewEventListener();
        if (r4 != null) goto L65;
    L67:
        boolean r5 = false;
    L69:
        if (r5 == true) goto L77;
        com.yy.hiyo.bbs.bussiness.post.postitem.view.a r8 = getMViewEventListener();
        if (r8 != null) goto L73;
    L75:
        r2 = false;
    L76:
        if (r2 == true) goto L77;
    L89:
        YYTextView r13 = this.c;
        if (r13 != null) goto L92;
        Intrinsics.x("chatTv");
        r13 = null;
    L92:
        r13.setVisibility(8);
    L93:
        com.yy.weight.extensions.k.Y(getShareIcon());
        CircleImageView r14 = this.k;
        if (r14 != null) goto L96;
        Intrinsics.x("shareAvatar");
        r14 = null;
    L96:
        r14.clearAnimation();
        CircleImageView r15 = this.k;
        if (r15 != null) goto L99;
        Intrinsics.x("shareAvatar");
    L100:
        com.yy.weight.extensions.k.E(r6);
        this.B = 0;
        return;
    L99:
        r6 = r15;
        goto L100
    L73:
        if (r8.Md() != 32) goto L75;
    L77:
        Long r16 = r12.getCreatorUid();
        long r9 = com.yy.appbase.account.b.n();
        if (r16 != null) goto L81;
    L82:
        YYTextView r17 = this.c;
        if (r17 != null) goto L85;
        Intrinsics.x("chatTv");
        r17 = null;
    L85:
        r17.setVisibility(0);
        YYTextView r18 = this.c;
        if (r18 != null) goto L88;
        Intrinsics.x("chatTv");
        r18 = null;
    L88:
        r18.setOnClickListener(new com.yy.hiyo.bbs.bussiness.post.postitem.view.basic.c(this));
        goto L93
    L81:
        if (r16.longValue() == r9) goto L89;
    L65:
        if (r4.Md() != 10) goto L67;
        r5 = true;
        goto L69
    L14:
        YYConstraintLayout r10 = this.n;
        if (r10 != null) goto L17;
        Intrinsics.x("toolsLayout");
        r10 = null;
    L17:
        ViewGroup.LayoutParams r11 = r10.getLayoutParams();
        r11.height = getDP46();
        YYConstraintLayout r19 = this.n;
        if (r19 != null) goto L20;
        Intrinsics.x("toolsLayout");
        r19 = null;
    L20:
        r19.setLayoutParams(r11);
        getBottomTv().setVisibility(8);
        getLikeIv().setVisibility(0);
        getCommentIv().setVisibility(0);
        getLikeCntTv().setVisibility(0);
        getCommentCntTv().setVisibility(0);
        boolean r20 = r12.getLiked();
        Long r21 = r12.getLikeCnt();
        List<UserInfoKS> r22 = r12.getLikedUsers();
        if (r22 == null) goto L28;
        List r23 = kotlin.collections.r.N0(r22, 3);
        if (r23 == null) goto L28;
        List<String> r24 = new ArrayList(kotlin.collections.r.w(r23, 10));
        Iterator r25 = r23.iterator();
    L26:
        if (r25.hasNext() == false) goto L29;
        r24.add(((UserInfoKS) r25.next()).avatar);
    L29:
        k0(r20, false, r21, r24);
        U(r12.getReplyCnt());
        Integer r26 = r12.getPublishStatus();
        if (r26 != null) goto L33;
    L34:
        Integer r27 = r12.getPublishStatus();
        if (r27 != null) goto L38;
    L40:
        RecycleImageView r28 = getLikeIv();
        float r29 = 1.0f;
    L42:
        r28.setAlpha(r29);
        getCommentIv().setAlpha(r29);
        if (this.w == false) goto L45;
        e0(r12);
    L45:
        YYTextView r30 = getTimeTv();
        if (r30 != null) goto L48;
    L55:
        YYConstraintLayout r31 = this.n;
        if (r31 != null) goto L58;
        Intrinsics.x("toolsLayout");
        r31 = null;
    L58:
        ViewGroup.LayoutParams r32 = r31.getLayoutParams();
        r32.height = w0.d(36.0f);
        YYConstraintLayout r33 = this.n;
        if (r33 != null) goto L61;
        Intrinsics.x("toolsLayout");
        r33 = null;
    L61:
        r33.setLayoutParams(r32);
        goto L62
    L48:
        if (this.w == false) goto L53;
        if (r30.getVisibility() == 0) goto L55;
        r30.setVisibility(0);
        goto L55
    L53:
        if (r30.getVisibility() == 8) goto L55;
        r30.setVisibility(8);
        goto L55
    L38:
        if (r27.intValue() != 2) goto L40;
    L41:
        r28 = getLikeIv();
        r29 = 0.2f;
        goto L42
    L33:
        if (r26.intValue() == 1) goto L41;
    L28:
        r24 = kotlin.collections.r.m();
        goto L29
    }

    protected final void setLikeAvatars(@NotNull MultiAvatarView r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.g = r2;
    }

    protected final void setLikeCntTv(@NotNull YYTextView r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.h = r2;
    }

    protected final void setLikeIv(@NotNull RecycleImageView r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.i = r2;
    }

    protected final void setShareIcon(@NotNull RecycleImageView r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.l = r2;
    }

    protected final void setTimeTv(@NotNull YYTextView r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.m = r2;
    }

    public final void w0(@NotNull com.yy.hiyo.share.base.bean.c r3, @Nullable BasePostInfo r4, boolean r5) {
        Intrinsics.checkNotNullParameter(r3, "bean");
        CircleImageView r0 = this.k;
        if (r0 != null) goto L5;
        Intrinsics.x("shareAvatar");
        r0 = null;
    L5:
        int r1 = 1;
        if (r0.getVisibility() != 0) goto L8;
        boolean r2 = true;
    L9:
        if (r2 == false) goto L11;
        return;
    L11:
        this.C = r4;
        this.E = r3;
        if (r5 == false) goto L14;
        r1 = 3;
    L14:
        A0(r1);
        return;
    L8:
        r2 = false;
        goto L9
    }

    public final void y0(boolean r3) {
        this.w = r3;
        if (r3 == false) goto L7;
        BasePostInfo r0 = this.D;
        if (r0 == null) goto L7;
        Intrinsics.e(r0);
        e0(r0);
    L7:
        YYTextView r1 = getTimeTv();
        if (r1 == null) goto L17;
        if (r3 == false) goto L14;
        if (r1.getVisibility() == 0) goto L18;
        r1.setVisibility(0);
        return;
    L18:
        return;
    L14:
        if (r1.getVisibility() == 8) goto L20;
        r1.setVisibility(8);
        return;
    L20:
        return;
    }

    public final void z0(@NotNull com.yy.hiyo.bbs.base.bean.a1 r4) {
        Intrinsics.checkNotNullParameter(r4, "topicInfo");
        YYLinearLayout r0 = this.p;
        RoundImageView r1 = null;
        if (r0 != null) goto L5;
        Intrinsics.x("topicLayout");
        r0 = null;
    L5:
        r0.setVisibility(0);
        YYTextView r2 = this.q;
        if (r2 != null) goto L8;
        Intrinsics.x("topicTv");
        r2 = null;
    L8:
        r2.setText(r4.c());
        RoundImageView r3 = this.o;
        if (r3 != null) goto L11;
        Intrinsics.x("topicIv");
    L12:
        com.yy.base.imageloader.g.Q(r1, r4.b());
        V();
        return;
    L11:
        r1 = r3;
        goto L12
    }
}
