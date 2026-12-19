package com.yy.hiyo.wallet.moneyfloating;

import android.content.Context;
import android.util.AttributeSet;
import com.opensource.svgaplayer.SVGAImageView;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYRelativeLayout;
import com.yy.base.utils.i;
import com.yy.base.utils.p1;
import com.yy.hiyo.dyres.api.DyResLoader;
import com.yy.weight.CircleProgressView;
import com.yy.weight.image.CircleImageView;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.h;
import net.ihago.money.api.floatingwindow.EBodyType;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public class BaseMoneyFloatingView extends YYRelativeLayout {

    @NotNull
    public static final a i = null;

    @Nullable
    private SVGAImageView a;

    @Nullable
    private com.yy.hiyo.channel.base.bean.bean.b b;

    @Nullable
    private CircleImageView c;

    @Nullable
    private CircleImageView d;

    @Nullable
    private SVGAImageView f;

    @Nullable
    private CircleProgressView g;

    @Nullable
    private com.yy.hiyo.channel.base.bean.bean.b h;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    @SourceDebugExtension
    public static final class b implements com.opensource.svgaplayer.e {
        final /* synthetic */ BaseMoneyFloatingView a;

        b(BaseMoneyFloatingView r1) {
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
            SVGAImageView r0 = this.a.getTransitionSvga();
            if (r0 == null) goto L7;
            r0.setVisibility(8);
            return;
        }

        @Override // com.opensource.svgaplayer.e
        public void onPause() {
        }
    }

    static {
        i = new a(null);
    }

    public BaseMoneyFloatingView(@NotNull Context r2, @Nullable AttributeSet r3, int r4) {
        Intrinsics.checkNotNullParameter(r2, "context");
        super(r2, r3, r4);
    }

    private final void S(com.yy.hiyo.channel.base.bean.bean.b r10) {
        if (Intrinsics.c(this.h, r10) == false) goto L6;
        m.l("BaseMoneyFloatingView", "updateView same item", new Object[0]);
        return;
    L6:
        this.h = r10;
        CircleProgressView r0 = this.g;
        if (r0 == null) goto L9;
        r0.d();
    L9:
        CircleImageView r1 = this.c;
        if (r1 == null) goto L13;
        com.yy.base.imageloader.g.Q(r1, r10.b());
    L13:
        if (r10.c() != EBodyType.EBodyTypePic.getValue()) goto L26;
        CircleImageView r2 = this.d;
        if (r2 == null) goto L18;
        r2.setVisibility(0);
    L18:
        SVGAImageView r3 = this.f;
        if (r3 == null) goto L22;
        r3.setVisibility(8);
    L22:
        CircleImageView r4 = this.d;
        if (r4 == null) goto L40;
        com.yy.base.imageloader.g.Q(r4, r10.d());
    L40:
        CircleProgressView r5 = this.g;
        if (r5 == null) goto L44;
        r5.setVisibility(8);
    L44:
        com.yy.hiyo.channel.base.bean.bean.a r11 = r10.f();
        if (r11 != null) goto L47;
        return;
    L47:
        if (r11.e() > 0) goto L49;
        return;
    L49:
        if (r11.d() <= 0) goto L82;
        CircleProgressView r6 = this.g;
        if (r6 == null) goto L55;
        r6.setVisibility(0);
    L55:
        CircleProgressView r7 = this.g;
        if (r7 == null) goto L60;
        r7.setProgress(1);
    L60:
        if (p1.E(r11.a()) == false) goto L62;
    L67:
        CircleProgressView r8 = this.g;
        if (r8 == null) goto L72;
        int r9 = i.e("#00fffe");
    L71:
        r8.setReachBarColor(r9);
    L72:
        m.l("BaseMoneyFloatingView", "cur=%s, total=%s, stepSeconds=%s, stepCnt=%s, color=%s", new Object[]{Integer.valueOf(r11.b()), Integer.valueOf(r11.e()), Integer.valueOf(r11.d()), Integer.valueOf(r11.c()), r11.a()});
        int r12 = (r11.e() / (r11.c() / r11.d())) * 1000;
        float r13 = r11.b() / r11.e();
        long r14 = (long) ((1 - r13) * r12);
        if (r14 <= 0) goto L80;
        CircleProgressView r15 = this.g;
        if (r15 == null) goto L81;
        r15.i((int) (r13 * 100), 100, r14, (r11.d() * 100) / r11.e());
        return;
    L81:
        return;
    L80:
        return;
    L62:
        if (h.P(r11.a(), "#", false, 2, null) == false) goto L67;
        r8 = this.g;
        if (r8 == null) goto L72;
        r9 = i.f(r11.a(), i.e("#00fffe"));
        goto L71
    L82:
        return;
    L26:
        if (r10.c() != EBodyType.EBodyTypeSvga.getValue()) goto L40;
        CircleImageView r16 = this.d;
        if (r16 == null) goto L31;
        r16.setVisibility(8);
    L31:
        SVGAImageView r17 = this.f;
        if (r17 == null) goto L36;
        r17.setVisibility(0);
    L36:
        if (p1.E(r10.d()) == true) goto L40;
        SVGAImageView r18 = this.f;
        if (r18 == null) goto L40;
        com.yy.framework.core.ui.svga.i.m(r18, r10.d(), true);
        goto L40
    }

    @Nullable
    public final CircleImageView getBgIv() {
        return this.c;
    }

    @Nullable
    public final CircleImageView getBodyIv() {
        return this.d;
    }

    @Nullable
    public final SVGAImageView getBodySvga() {
        return this.f;
    }

    @Nullable
    public final com.yy.hiyo.channel.base.bean.bean.b getMMsgItem() {
        return this.b;
    }

    @Nullable
    public final CircleProgressView getProgressView() {
        return this.g;
    }

    @Nullable
    public final SVGAImageView getTransitionSvga() {
        return this.a;
    }

    @Override // com.yy.base.memoryrecycle.views.YYRelativeLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.base.memoryrecycle.views.YYRelativeLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.h = null;
        CircleProgressView r0 = this.g;
        if (r0 == null) goto L6;
        r0.d();
        return;
    }

    public final void setBgIv(@Nullable CircleImageView r1) {
        this.c = r1;
    }

    public final void setBodyIv(@Nullable CircleImageView r1) {
        this.d = r1;
    }

    public final void setBodySvga(@Nullable SVGAImageView r1) {
        this.f = r1;
    }

    public void setData(@NotNull com.yy.hiyo.channel.base.bean.bean.b r5) {
        Intrinsics.checkNotNullParameter(r5, "msgItem");
        this.b = r5;
        SVGAImageView r0 = this.a;
        if (r0 == null) goto L5;
        r0.I();
    L5:
        SVGAImageView r1 = this.a;
        if (r1 == null) goto L9;
        r1.setVisibility(0);
    L9:
        DyResLoader r2 = DyResLoader.a;
        SVGAImageView r3 = this.a;
        com.yy.hiyo.dyres.inner.d r4 = com.yy.hiyo.wallet.a.d;
        Intrinsics.checkNotNullExpressionValue(r4, "floating_window_transition");
        r2.m(r3, r4, true);
        S(r5);
        SVGAImageView r6 = this.a;
        if (r6 == null) goto L14;
        r6.setCallback(new b(this));
        return;
    }

    public final void setMMsgItem(@Nullable com.yy.hiyo.channel.base.bean.bean.b r1) {
        this.b = r1;
    }

    public final void setProgressView(@Nullable CircleProgressView r1) {
        this.g = r1;
    }

    public final void setTransitionSvga(@Nullable SVGAImageView r1) {
        this.a = r1;
    }
}
