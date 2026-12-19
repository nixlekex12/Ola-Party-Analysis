package com.yy.hiyo.screencapturelive.views;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.x0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class ScreenCaptureAudienceContainer extends YYConstraintLayout implements com.yy.hiyo.screenlive.base.g {

    @Nullable
    private a d;

    @Nullable
    private com.yy.hiyo.screencapturelive.livehandler.i f;

    @Nullable
    private ViewGroup g;

    @Nullable
    private YYFrameLayout h;

    @Nullable
    private RecycleImageView i;

    @Nullable
    private RecycleImageView j;

    @Nullable
    private YYTextView k;

    @Nullable
    private ObjectAnimator l;
    private YYFrameLayout m;

    public interface a {
        void a();
    }

    public ScreenCaptureAudienceContainer(@NotNull Context r2) {
        Intrinsics.checkNotNullParameter(r2, "context");
        this(r2, null);
    }

    public ScreenCaptureAudienceContainer(@NotNull Context r2, @Nullable AttributeSet r3) {
        Intrinsics.checkNotNullParameter(r2, "context");
        this(r2, r3, 0);
    }

    public ScreenCaptureAudienceContainer(@NotNull Context r2, @Nullable AttributeSet r3, int r4) {
        Intrinsics.checkNotNullParameter(r2, "context");
        super(r2, r3, r4);
        u3();
    }

    public static /* synthetic */ void C3(ScreenCaptureAudienceContainer r0, boolean r1, String r2, int r3, Object r4) {
        if ((r3 & 2) == 0) goto L5;
        r2 = "";
    L5:
        r0.B3(r1, r2);
    }

    public static /* synthetic */ void r3(ScreenCaptureAudienceContainer r0, View r1) {
        v3(r0, r1);
    }

    public static final /* synthetic */ ViewGroup s3(ScreenCaptureAudienceContainer r0) {
        return r0.g;
    }

    private final void u3() {
        View.inflate(getContext(), R.layout.screen_capture_audience_container, this);
        setBackground(x0.e(R.drawable.bg_screen_capture_container));
        this.k = (YYTextView) findViewById(R.id.tv_title);
        RecycleImageView r0 = (RecycleImageView) findViewById(R.id.iv_movie);
        this.j = r0;
        ObjectAnimator r1 = ObjectAnimator.ofFloat(r0, View.ROTATION.getName(), new float[]{0.0f, 360.0f}).setDuration(10000);
        this.l = r1;
        if (r1 == null) goto L6;
        r1.setRepeatCount(-1);
    L6:
        ObjectAnimator r2 = this.l;
        if (r2 == null) goto L9;
        r2.start();
    L9:
        RecycleImageView r3 = (RecycleImageView) findViewById(R.id.btn_full);
        this.i = r3;
        if (r3 == null) goto L12;
        r3.setOnClickListener(new g(this));
    L12:
        View r4 = findViewById(R.id.video_containers);
        Intrinsics.checkNotNullExpressionValue(r4, "findViewById(R.id.video_containers)");
        this.m = (YYFrameLayout) r4;
    }

    private static final void v3(ScreenCaptureAudienceContainer r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        a r2 = r0.d;
        if (r2 == null) goto L5;
        r2.a();
    L5:
        com.yy.hiyo.screencapturelive.livehandler.i r3 = r0.f;
        if (r3 == null) goto L9;
        r3.a();
        return;
    }

    public final void B3(boolean r1, @Nullable String r2) {
        if (r1 == false) goto L16;
        YYTextView r3 = this.k;
        if (r3 == null) goto L6;
        com.yy.weight.extensions.k.Z(r3);
    L6:
        YYTextView r4 = this.k;
        if (r4 == null) goto L10;
        r4.setText(r2);
    L10:
        RecycleImageView r5 = this.j;
        if (r5 == null) goto L13;
        com.yy.weight.extensions.k.Z(r5);
    L13:
        ObjectAnimator r6 = this.l;
        if (r6 == null) goto L26;
        r6.start();
        return;
    L26:
        return;
    L16:
        YYTextView r7 = this.k;
        if (r7 == null) goto L19;
        com.yy.weight.extensions.k.F(r7);
    L19:
        RecycleImageView r8 = this.j;
        if (r8 == null) goto L22;
        com.yy.weight.extensions.k.F(r8);
    L22:
        ObjectAnimator r9 = this.l;
        if (r9 == null) goto L28;
        r9.cancel();
        return;
    }

    public final void D3(boolean r1) {
        if (r1 == false) goto L4;
        int r2 = R.drawable.bg_black_corner;
    L5:
        setBackground(x0.e(r2));
        return;
    L4:
        r2 = R.drawable.bg_screen_capture_container;
        goto L5
    }

    @Nullable
    public final a getListener() {
        return this.d;
    }

    @Nullable
    public ViewGroup getPlayContainer() {
        return this.g;
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.hiyo.screenlive.base.g
    public void onPause() {
        com.yy.weight.extensions.k.w(this, new AnonymousClass1(this));
    }

    @Override // com.yy.hiyo.screenlive.base.g
    public void onStop() {
        com.yy.weight.extensions.k.w(this, new C40401(this));
    }

    public final void setFullScreenListener(@Nullable com.yy.hiyo.screencapturelive.livehandler.i r1) {
        this.f = r1;
    }

    public final void setListener(@Nullable a r1) {
        this.d = r1;
    }

    @Override // com.yy.hiyo.screenlive.base.g
    public void setPlayContainer(@NotNull final ViewGroup r2) {
        Intrinsics.checkNotNullParameter(r2, "container");
        com.yy.weight.extensions.k.w(this, new C40411(r2, this));
    }

    public final void t3(@Nullable ViewGroup r4) {
        this.g = r4;
        YYFrameLayout r0 = new YYFrameLayout(getContext());
        this.h = r0;
        r0.addView(r4, new FrameLayout.LayoutParams(-1, -1));
        YYFrameLayout r5 = this.m;
        if (r5 != null) goto L5;
        Intrinsics.x("mVideoContainer");
        r5 = null;
    L5:
        YYFrameLayout r1 = this.h;
        Intrinsics.e(r1);
        r5.addView(r1, new FrameLayout.LayoutParams(-1, -1));
    }

    @Override // com.yy.hiyo.screenlive.base.g
    public void v() {
        com.yy.weight.extensions.k.w(this, new ScreenCaptureAudienceContainer$onPlay$1(this));
    }

    @Override // com.yy.hiyo.screenlive.base.g
    public void w(final int r2, final int r3) {
        com.yy.weight.extensions.k.w(this, new ScreenCaptureAudienceContainer$onVideoStart$1(this, r2, r3));
    }

    @Override // com.yy.hiyo.screenlive.base.g
    public void w2(final int r2, final int r3) {
        com.yy.weight.extensions.k.w(this, new ScreenCaptureAudienceContainer$onSurfaceSizeChanged$1(this, r2, r3));
    }

    public final void w3(@Nullable View r3) {
        if (r3 != null) goto L4;
        return;
    L4:
        if (r3.getParent() != null) goto L6;
        return;
    L6:
        if ((r3.getParent() instanceof ViewGroup) == false) goto L18;
        ViewParent r0 = r3.getParent();     // Catch: Exception -> L9
        Intrinsics.f(r0, "null cannot be cast to non-null type android.view.ViewGroup");     // Catch: Exception -> L9
        ((ViewGroup) r0).removeView(r3);     // Catch: Exception -> L9
        return;
    L9:
        e = move-exception;
        com.yy.base.logger.m.e("removeSelfFromParent", e);
        if (com.yy.base.g.f == false) goto L20;
        throw e;
    L20:
        return;
    }

    public final void y3(boolean r1) {
        if (r1 == false) goto L6;
        RecycleImageView r2 = this.i;
        if (r2 == null) goto L10;
        com.yy.weight.extensions.k.Z(r2);
        return;
    L10:
        return;
    L6:
        RecycleImageView r3 = this.i;
        if (r3 == null) goto L12;
        com.yy.weight.extensions.k.F(r3);
        return;
    }

    public final void z3(int r12, int r13) {
        YYFrameLayout r0 = this.m;
        YYFrameLayout r1 = null;
        if (r0 != null) goto L5;
        Intrinsics.x("mVideoContainer");
        r0 = null;
    L5:
        int r2 = r0.getWidth();
        YYFrameLayout r3 = this.m;
        if (r3 != null) goto L8;
        Intrinsics.x("mVideoContainer");
    L9:
        int r4 = r1.getHeight();
        float r14 = r12;
        float r5 = r2;
        float r15 = r13;
        float r6 = r4;
        if ((r14 / r5) <= (r15 / r6)) goto L15;
        float r7 = (r5 * r15) / r14;
        float r8 = (r6 - r7) / 2;
        com.yy.base.logger.m.l("lyy", "w:" + r2 + ", h:" + r7 + ", vGap:" + r8, new Object[0]);
        YYFrameLayout r16 = this.h;
        if (r16 == null) goto L21;
        FrameLayout.LayoutParams r17 = new FrameLayout.LayoutParams(r2, (int) r7);
        int r9 = (int) r8;
        r17.setMargins(0, r9, 0, r9);
    L19:
        r16.setLayoutParams(r17);
        return;
    L21:
        return;
    L15:
        float r10 = (r6 * r14) / r15;
        float r11 = (r5 - r10) / 2;
        com.yy.base.logger.m.l("lyy", "w:" + r10 + ", h:" + r4 + ", hGap:" + r11, new Object[0]);
        r16 = this.h;
        if (r16 == null) goto L22;
        r17 = new FrameLayout.LayoutParams((int) r10, r4);
        int r18 = (int) r11;
        r17.setMargins(r18, 0, r18, 0);
        goto L19
    L22:
        return;
    L8:
        r1 = r3;
        goto L9
    }
}
