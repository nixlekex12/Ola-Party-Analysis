package com.yy.hiyo.user.profile.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import com.live.party.R;
import com.opensource.svgaplayer.z;
import com.yy.appbase.util.v;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYRelativeLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.FontUtils;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.svga.YYSvgaImageView;
import com.yy.hiyo.dyres.api.DyResLoader;
import com.yy.hiyo.user.base.moduledata.UserProfileData;
import com.yy.hiyo.user.databinding.l;
import com.yy.hiyo.user.profile.k2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.k;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class LikeLayout extends YYRelativeLayout {

    @NotNull
    private final String a;
    private boolean b;
    private int c;
    private int d;

    @Nullable
    private Animation f;

    @Nullable
    private Animation g;
    private boolean h;
    private boolean i;
    private long j;

    @NotNull
    private final com.yy.base.event.kvo.helper.a k;

    @NotNull
    private final kotlin.j l;

    @NotNull
    private final l m;

    public static final class a extends com.yy.weight.advance.a {
        final /* synthetic */ LikeLayout a;

        a(LikeLayout r1) {
            this.a = r1;
        }

        @Override // com.yy.weight.advance.a, android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(@Nullable Animation r2) {
            LikeLayout.T(this.a).b.setBackgroundResource(R.drawable.user_profile_icon_like);
            LikeLayout.T(this.a).b.startAnimation(LikeLayout.U(this.a));
        }
    }

    public static final class b implements com.yy.framework.core.ui.svga.a {
        final /* synthetic */ LikeLayout a;

        b(LikeLayout r1) {
            this.a = r1;
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFailed(@NotNull Exception r2) {
            Intrinsics.checkNotNullParameter(r2, "e");
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFinished(@NotNull z r2) {
            Intrinsics.checkNotNullParameter(r2, "svgaVideoEntity");
            LikeLayout.T(this.a).f.A();
        }
    }

    public static final class c implements com.yy.framework.core.ui.svga.a {
        final /* synthetic */ LikeLayout a;

        c(LikeLayout r1) {
            this.a = r1;
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFailed(@NotNull Exception r4) {
            Intrinsics.checkNotNullParameter(r4, "e");
            m.c(LikeLayout.V(this.a), "playLikeSvgaAnimation Failed", r4, new Object[0]);
            YYSvgaImageView r5 = LikeLayout.T(this.a).c;
            if (r5 == null) goto L7;
            r5.setVisibility(8);
            return;
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFinished(@NotNull z r2) {
            Intrinsics.checkNotNullParameter(r2, "svgaVideoEntity");
            YYSvgaImageView r0 = LikeLayout.T(this.a).c;
            if (r0 == null) goto L5;
            r0.setVideoItem(r2);
        L5:
            YYSvgaImageView r3 = LikeLayout.T(this.a).c;
            if (r3 == null) goto L9;
            r3.A();
            return;
        }
    }

    public static final class d extends com.yy.appbase.callback.g {
        final /* synthetic */ LikeLayout a;

        d(LikeLayout r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.callback.g, com.opensource.svgaplayer.e
        public void onFinished() {
            YYSvgaImageView r0 = LikeLayout.T(this.a).c;
            if (r0 == null) goto L7;
            r0.setVisibility(8);
            return;
        }
    }

    public LikeLayout(@NotNull Context r4, @Nullable AttributeSet r5) {
        Intrinsics.checkNotNullParameter(r4, "context");
        super(r4, r5);
        this.a = "LikeLayout";
        this.k = new com.yy.base.event.kvo.helper.a(this);
        this.l = k.b(LikeLayout$profileService$2.INSTANCE);
        Context r6 = getContext();
        Intrinsics.checkNotNullExpressionValue(r6, "context");
        LayoutInflater r1 = LayoutInflater.from(r6);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r1, "from(context)");     // Catch: Exception -> L5
        l r7 = l.c(r1, this, true);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r7, "bindingInflate(this, Lay…keLayoutBinding::inflate)");
        this.m = r7;
        r7.g.setTypeface(FontUtils.b(FontUtils.FontType.HagoNumber));
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r6, e);
        LayoutInflater r8 = LayoutInflater.from(r6);
        Intrinsics.checkNotNullExpressionValue(r8, "from(context)");
        r7 = l.c(r8, this, true);
        goto L7
    }

    public LikeLayout(@NotNull Context r3, @Nullable AttributeSet r4, int r5) {
        Intrinsics.checkNotNullParameter(r3, "context");
        super(r3, r4, r5);
        this.a = "LikeLayout";
        this.k = new com.yy.base.event.kvo.helper.a(this);
        this.l = k.b(LikeLayout$profileService$2.INSTANCE);
        Context r6 = getContext();
        Intrinsics.checkNotNullExpressionValue(r6, "context");
        LayoutInflater r7 = LayoutInflater.from(r6);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r7, "from(context)");     // Catch: Exception -> L5
        l r8 = l.c(r7, this, true);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r8, "bindingInflate(this, Lay…keLayoutBinding::inflate)");
        this.m = r8;
        r8.g.setTypeface(FontUtils.b(FontUtils.FontType.HagoNumber));
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r6, e);
        LayoutInflater r9 = LayoutInflater.from(r6);
        Intrinsics.checkNotNullExpressionValue(r9, "from(context)");
        r8 = l.c(r9, this, true);
        goto L7
    }

    public static /* synthetic */ void S(LikeLayout r0, com.yy.hiyo.user.profile.widget.c r1, View r2) {
        f0(r0, r1, r2);
    }

    public static final /* synthetic */ l T(LikeLayout r0) {
        return r0.m;
    }

    public static final /* synthetic */ Animation U(LikeLayout r0) {
        return r0.f;
    }

    public static final /* synthetic */ String V(LikeLayout r0) {
        return r0.a;
    }

    private final void X() {
        if (this.f != null) goto L6;
        this.f = AnimationUtils.loadAnimation(getContext(), R.anim.scale_in_like);
    L6:
        if (this.g != null) goto L11;
        Animation r0 = AnimationUtils.loadAnimation(getContext(), R.anim.scale_out_like);
        this.g = r0;
        if (r0 == null) goto L12;
        r0.setAnimationListener(new a(this));
        return;
    L12:
        return;
    }

    private final void b0() {
        YYSvgaImageView r0 = this.m.c;
        if (r0 == null) goto L6;
        r0.setVisibility(0);
    L6:
        DyResLoader r1 = DyResLoader.a;
        YYSvgaImageView r2 = this.m.c;
        com.yy.hiyo.dyres.inner.d r3 = com.yy.hiyo.user.a.o;
        Intrinsics.checkNotNullExpressionValue(r3, "user_profile_like_new");
        r1.k(r2, r3, new c(this));
        YYSvgaImageView r4 = this.m.c;
        if (r4 == null) goto L11;
        r4.setCallback(new d(this));
        return;
    }

    private static final void f0(LikeLayout r4, com.yy.hiyo.user.profile.widget.c r5, View r6) {
        Intrinsics.checkNotNullParameter(r4, "this$0");
        Intrinsics.checkNotNullParameter(r5, "$callback");
        if (v.a() == true) goto L6;
        return;
    L6:
        if (com.yy.base.utils.network.g.N(r4.getContext()) == true) goto L10;
        com.yy.appbase.ui.toast.h.c(x0.k(R.string.network_error), 0);
        return;
    L10:
        if (com.yy.hiyo.login.base.utils.a.a(29) == false) goto L13;
        return;
    L13:
        if (com.yy.appbase.account.b.n() != r5.getUid()) goto L15;
        com.yy.framework.core.v.r().a(com.yy.framework.core.d.OPEN_NEW_MY_VISITORS_LIST);
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20036879").p("function_id", "profile_liked_click"));
        return;
    L15:
        r5.a(r4.b);
        if (r4.b == true) goto L20;
        k2.l("top_photo_like_click", Long.valueOf(r5.getUid()));
        return;
    }

    private final com.yy.hiyo.user.base.service.a getProfileService() {
        return (com.yy.hiyo.user.base.service.a) this.l.getValue();
    }

    private final void j0(long r2) {
        if (this.h == true) goto L5;
        return;
    L5:
        if (this.i == true) goto L8;
        return;
    L8:
        if (this.b == false) goto L10;
        View r3 = this.m.b;
        int r4 = R.drawable.user_profile_icon_like;
    L11:
        r3.setBackgroundResource(r4);
        this.m.g.setText(String.valueOf(this.c));
        YYTextView r5 = this.m.d;
        if (this.d <= 0) goto L14;
        StringBuilder r6 = new StringBuilder();
        r6.append('+');
        r6.append(this.d);
        String r7 = r6.toString();
    L15:
        r5.setText(r7);
        return;
    L14:
        r7 = "";
        goto L15
    L10:
        r3 = this.m.b;
        r4 = R.drawable.user_profile_icon_unlike;
        goto L11
    }

    public final void W(long r3) {
        int r0 = this.c + 1;
        this.c = r0;
        h0(r0, this.d, r3);
    }

    public final void Y() {
        X();
        this.m.b.startAnimation(this.g);
        b0();
    }

    public final void Z() {
        DyResLoader r0 = DyResLoader.a;
        YYSvgaImageView r1 = this.m.f;
        com.yy.hiyo.dyres.inner.d r2 = com.yy.hiyo.user.a.i;
        Intrinsics.checkNotNullExpressionValue(r2, "profile_like");
        r0.k(r1, r2, new b(this));
    }

    public final void c0(long r3) {
        int r0 = this.c - 1;
        this.c = r0;
        h0(r0, this.d, r3);
    }

    public final void d0(long r3) {
        this.j = r3;
        this.k.d(getProfileService().YL(r3));
    }

    public final void g0() {
        this.k.a();
    }

    @Override // com.yy.base.memoryrecycle.views.YYRelativeLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void h0(int r1, int r2, long r3) {
        this.c = r1;
        this.d = r2;
        this.i = true;
        j0(r3);
    }

    public final void i0(boolean r1, long r2) {
        this.b = r1;
        this.h = true;
        j0(r2);
    }

    public final void k0(long r5) {
        YYTextView r0 = this.m.d;
        FontUtils.FontType r1 = FontUtils.FontType.HagoNumber;
        r0.setTypeface(FontUtils.b(r1));
        long r2 = com.yy.appbase.account.b.n();
        YYTextView r6 = this.m.d;
        if (r5 != r2) goto L5;
        r6.setTypeface(FontUtils.b(r1));
        return;
    L5:
        r6.setVisibility(8);
    }

    @KvoMethodAnnotation(name = "kvo_like_visible", sourceClass = UserProfileData.class)
    public final void likeVisibleUpdate(@Nullable com.yy.base.event.kvo.b r3) {
        if (getProfileService().YL(this.j).getLikeVisible() == false) goto L5;
        int r4 = 0;
    L6:
        setVisibility(r4);
        return;
    L5:
        r4 = 8;
        goto L6
    }

    public final void setLikeBtnClickListener(@NotNull final com.yy.hiyo.user.profile.widget.c r3) {
        Intrinsics.checkNotNullParameter(r3, "callback");
        this.m.h.setOnClickListener(new com.yy.hiyo.user.profile.widget.d(this, r3));
    }
}
