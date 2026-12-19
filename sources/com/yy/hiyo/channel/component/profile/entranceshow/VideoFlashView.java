package com.yy.hiyo.channel.component.profile.entranceshow;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.w0;
import com.yy.base.utils.x1;
import com.yy.framework.core.ui.svga.YYSvgaImageView;
import com.yy.hiyo.channel.base.bean.UserTagLocation;
import com.yy.hiyo.channel.base.bean.e2;
import com.yy.hiyo.channel.base.bean.h0;
import com.yy.hiyo.channel.base.widget.UserTagsLayout;
import com.yy.hiyo.channel.databinding.t2;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class VideoFlashView extends YYFrameLayout {

    @NotNull
    private final t2 a;

    @Nullable
    private AnimatorSet b;

    @Nullable
    private AnimatorSet c;

    @JvmOverloads
    public VideoFlashView(@NotNull Context r8) {
        Intrinsics.checkNotNullParameter(r8, "context");
        this(r8, null, 0, 6, null);
    }

    @JvmOverloads
    public VideoFlashView(@NotNull Context r8, @Nullable AttributeSet r9) {
        Intrinsics.checkNotNullParameter(r8, "context");
        this(r8, r9, 0, 4, null);
    }

    @JvmOverloads
    public VideoFlashView(@NotNull Context r3, @Nullable AttributeSet r4, int r5) {
        Intrinsics.checkNotNullParameter(r3, "context");
        super(r3, r4, r5);
        Context r6 = getContext();
        Intrinsics.checkNotNullExpressionValue(r6, "context");
        LayoutInflater r7 = LayoutInflater.from(r6);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r7, "from(context)");     // Catch: Exception -> L5
        t2 r8 = t2.b(r7, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r8, "bindingInflate(this, Lay…deoFlashBinding::inflate)");
        this.a = r8;
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r6, e);
        LayoutInflater r9 = LayoutInflater.from(r6);
        Intrinsics.checkNotNullExpressionValue(r9, "from(context)");
        r8 = t2.b(r9, this);
        goto L7
    }

    public /* synthetic */ VideoFlashView(Context r1, AttributeSet r2, int r3, int r4, DefaultConstructorMarker r5) {
        if ((r4 & 2) == 0) goto L6;
        r2 = null;
    L6:
        if ((r4 & 4) == 0) goto L8;
        r3 = 0;
    L8:
        this(r1, r2, r3);
    }

    private final h0 hc(int r2) {
        com.yy.hiyo.channel.base.service.l r0 = (com.yy.hiyo.channel.base.service.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.service.l.class);
        if (r0 != null) goto L7;
        return null;
    L7:
        return r0.Si(r2);
    }

    private final List<e2> jc(com.yy.hiyo.channel.component.profile.entranceshow.data.a r2) {
        if (ServiceManagerProxy.d() != null) goto L6;
        return null;
    L6:
        return ((com.yy.hiyo.channel.base.service.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.service.l.class)).OE(r2.h);
    }

    private final void mc(List<e2> r8, long r9) {
        if (r8 != null) goto L6;
        UserTagsLayout r10 = this.a.g;
        if (r10 == null) goto L13;
        com.yy.weight.extensions.k.E(r10);
        return;
    L13:
        return;
    L6:
        UserTagsLayout r0 = this.a.g;
        if (r0 == null) goto L9;
        com.yy.weight.extensions.k.Y(r0);
    L9:
        UserTagsLayout r1 = this.a.g;
        if (r1 == null) goto L15;
        r1.t(r8, UserTagLocation.LOCATION_INSHOW.getLocation(), r9, com.yy.appbase.f.r);
        return;
    }

    private final void pc(String r5) {
        if (kotlin.text.h.y(r5, ".svga", false, 2, null) == false) goto L15;
        RecycleImageView r0 = this.a.c;
        if (r0 != null) goto L7;
    L9:
        YYSvgaImageView r1 = this.a.d;
        if (r1 != null) goto L12;
    L14:
        com.yy.framework.core.ui.svga.i.k(this.a.d, r5);
        return;
    L12:
        if (r1.getVisibility() == 0) goto L14;
        r1.setVisibility(0);
        goto L14
    L7:
        if (r0.getVisibility() == 8) goto L9;
        r0.setVisibility(8);
        goto L9
    L15:
        RecycleImageView r2 = this.a.c;
        if (r2 != null) goto L18;
    L20:
        YYSvgaImageView r3 = this.a.d;
        if (r3 != null) goto L23;
    L25:
        com.yy.base.imageloader.g.Q(this.a.c, r5);
        return;
    L23:
        if (r3.getVisibility() == 8) goto L25;
        r3.setVisibility(8);
        goto L25
    L18:
        if (r2.getVisibility() == 0) goto L20;
        r2.setVisibility(0);
        goto L20
    }

    public final void gc() {
        AnimatorSet r0 = com.yy.base.ani.f.a();
        this.c = r0;
        com.yy.base.ani.a.c(r0, this, "");
        ObjectAnimator r1 = com.yy.base.ani.g.b(this, "alpha", new float[]{1.0f, 0.0f});
        AnimatorSet r2 = this.c;
        Intrinsics.e(r2);
        r2.play(r1);
        r2.setDuration(500);
        r2.start();
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void lc(@NotNull com.yy.hiyo.channel.component.profile.entranceshow.data.a r5, @Nullable String r6) {
        Intrinsics.checkNotNullParameter(r5, "notify");
        if (com.yy.appbase.util.u.j(this) == false) goto L5;
        return;
    L5:
        Unit r0 = null;
        if (r6 != null) goto L8;
    L16:
        if (r0 != null) goto L18;
        com.yy.base.logger.m.d("VideoFlashView", "bgUrl is null %d", new Object[]{Integer.valueOf(r5.d)});
    L18:
        com.yy.base.imageloader.g.Q(this.a.b, r5.c + x1.s(75));
        h0 r7 = hc(r5.e);
        if (r7 != null) goto L25;
        RecycleImageView r8 = this.a.f;
        if (r8 != null) goto L23;
    L32:
        mc(jc(r5), r5.a);
        YYTextView r9 = this.a.h;
        if (r9 == null) goto L37;
        r9.setText(r5.b);
        return;
    L37:
        return;
    L23:
        if (r8.getVisibility() == 8) goto L32;
        r8.setVisibility(8);
        goto L32
    L25:
        RecycleImageView r1 = this.a.f;
        if (r1 != null) goto L28;
    L31:
        com.yy.base.imageloader.g.Q(this.a.f, r7.g());
        goto L32
    L28:
        if (r1.getVisibility() == 0) goto L30;
        r1.setVisibility(0);
    L30:
        ViewGroup.LayoutParams r2 = r1.getLayoutParams();
        Intrinsics.f(r2, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
        LinearLayout.LayoutParams r3 = (LinearLayout.LayoutParams) r2;
        r3.height = w0.d(r7.c() >> 1);
        r3.width = w0.d(r7.h() >> 1);
        r1.setLayoutParams(r3);
        goto L31
    L8:
        if (r6.length() <= 0) goto L10;
        boolean r4 = true;
    L11:
        if (r4 == false) goto L13;
        String r10 = r6;
    L14:
        if (r10 == null) goto L16;
        pc(r6);
        r0 = Unit.a;
        goto L16
    L13:
        r10 = null;
        goto L14
    L10:
        r4 = false;
        goto L11
    }

    public final void startAnim() {
        AnimatorSet r0 = com.yy.base.ani.f.a();
        this.b = r0;
        com.yy.base.ani.a.c(r0, this, "");
        ObjectAnimator r1 = com.yy.base.ani.g.b(this, "alpha", new float[]{0.0f, 1.0f});
        AnimatorSet r2 = this.b;
        Intrinsics.e(r2);
        r2.play(r1);
        r2.setDuration(500);
        r2.start();
    }
}
