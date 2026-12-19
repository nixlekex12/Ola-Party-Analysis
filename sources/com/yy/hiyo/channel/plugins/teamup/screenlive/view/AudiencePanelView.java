package com.yy.hiyo.channel.plugins.teamup.screenlive.view;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.x0;
import com.yy.hiyo.screenlive.base.g;
import com.yy.weight.extensions.k;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class AudiencePanelView extends YYConstraintLayout implements g {

    @NotNull
    public static final a m = null;

    @Nullable
    private com.yy.hiyo.channel.plugins.teamup.screenlive.c d;

    @Nullable
    private ViewGroup f;

    @Nullable
    private YYFrameLayout g;

    @Nullable
    private RecycleImageView h;

    @Nullable
    private RecycleImageView i;

    @Nullable
    private YYTextView j;

    @Nullable
    private ObjectAnimator k;
    private YYFrameLayout l;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        m = new a(null);
    }

    @JvmOverloads
    public AudiencePanelView(@NotNull Context r8, @Nullable AttributeSet r9) {
        Intrinsics.checkNotNullParameter(r8, "context");
        this(r8, r9, 0, 4, null);
    }

    @JvmOverloads
    public AudiencePanelView(@NotNull Context r2, @Nullable AttributeSet r3, int r4) {
        Intrinsics.checkNotNullParameter(r2, "context");
        super(r2, r3, r4);
        View.inflate(r2, R.layout.team_up_screen_live_audience_panel_view, this);
        C3();
    }

    public /* synthetic */ AudiencePanelView(Context r1, AttributeSet r2, int r3, int r4, DefaultConstructorMarker r5) {
        if ((r4 & 2) == 0) goto L6;
        r2 = null;
    L6:
        if ((r4 & 4) == 0) goto L8;
        r3 = 0;
    L8:
        this(r1, r2, r3);
    }

    private final void B3(ViewGroup r4) {
        this.f = r4;
        YYFrameLayout r0 = new YYFrameLayout(getContext());
        this.g = r0;
        r0.addView(r4, new FrameLayout.LayoutParams(-1, -1));
        YYFrameLayout r5 = this.l;
        if (r5 != null) goto L5;
        Intrinsics.x("mVideoContainer");
        r5 = null;
    L5:
        YYFrameLayout r1 = this.g;
        Intrinsics.e(r1);
        r5.addView(r1, new FrameLayout.LayoutParams(-1, -1));
    }

    private final void C3() {
        setBackground(x0.e(R.drawable.bg_screen_live_container));
        this.j = (YYTextView) findViewById(R.id.tv_title);
        this.i = (RecycleImageView) findViewById(R.id.iv_movie);
        View r0 = findViewById(R.id.video_container);
        Intrinsics.checkNotNullExpressionValue(r0, "findViewById(R.id.video_container)");
        this.l = (YYFrameLayout) r0;
        ObjectAnimator r1 = ObjectAnimator.ofFloat(this.i, View.ROTATION.getName(), new float[]{0.0f, 360.0f}).setDuration(10000);
        this.k = r1;
        if (r1 == null) goto L6;
        r1.setRepeatCount(-1);
    L6:
        ObjectAnimator r2 = this.k;
        if (r2 == null) goto L9;
        r2.start();
    L9:
        RecycleImageView r3 = (RecycleImageView) findViewById(R.id.btn_full);
        this.h = r3;
        if (r3 == null) goto L13;
        r3.setOnClickListener(new d(this));
        return;
    }

    private static final void D3(AudiencePanelView r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        com.yy.hiyo.channel.plugins.teamup.screenlive.c r2 = r0.d;
        if (r2 == null) goto L6;
        r2.a();
        return;
    }

    private static final void H3(AudiencePanelView r1, int r2, int r3) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.L3(r2, r3);
    }

    private final void K3(boolean r1) {
        if (r1 == false) goto L6;
        RecycleImageView r2 = this.h;
        if (r2 == null) goto L10;
        k.Z(r2);
        return;
    L10:
        return;
    L6:
        RecycleImageView r3 = this.h;
        if (r3 == null) goto L12;
        k.F(r3);
        return;
    }

    private final void L3(int r12, int r13) {
        YYFrameLayout r0 = this.l;
        YYFrameLayout r1 = null;
        if (r0 != null) goto L5;
        Intrinsics.x("mVideoContainer");
        r0 = null;
    L5:
        int r2 = r0.getWidth();
        YYFrameLayout r3 = this.l;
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
        m.l("AudiencePanelView", "w:" + r2 + ", h:" + r7 + ", vGap:" + r8, new Object[0]);
        YYFrameLayout r16 = this.g;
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
        m.l("AudiencePanelView", "w:" + r10 + ", h:" + r4 + ", hGap:" + r11 + ", " + r2 + 'x' + r4, new Object[0]);
        r16 = this.g;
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

    private final void M3(boolean r1, String r2) {
        if (r1 == false) goto L16;
        YYTextView r3 = this.j;
        if (r3 == null) goto L6;
        k.Z(r3);
    L6:
        YYTextView r4 = this.j;
        if (r4 == null) goto L10;
        r4.setText(r2);
    L10:
        RecycleImageView r5 = this.i;
        if (r5 == null) goto L13;
        k.Z(r5);
    L13:
        ObjectAnimator r6 = this.k;
        if (r6 == null) goto L26;
        r6.start();
        return;
    L26:
        return;
    L16:
        YYTextView r7 = this.j;
        if (r7 == null) goto L19;
        k.F(r7);
    L19:
        RecycleImageView r8 = this.i;
        if (r8 == null) goto L22;
        k.F(r8);
    L22:
        ObjectAnimator r9 = this.k;
        if (r9 == null) goto L28;
        r9.cancel();
        return;
    }

    static /* synthetic */ void N3(AudiencePanelView r0, boolean r1, String r2, int r3, Object r4) {
        if ((r3 & 2) == 0) goto L5;
        r2 = "";
    L5:
        r0.M3(r1, r2);
    }

    private final void O3(boolean r1) {
        if (r1 == false) goto L4;
        int r2 = R.drawable.bg_screen_live_black_4;
    L5:
        setBackground(x0.e(r2));
        return;
    L4:
        r2 = R.drawable.bg_screen_live_container;
        goto L5
    }

    public static /* synthetic */ void r3(AudiencePanelView r0, int r1, int r2) {
        H3(r0, r1, r2);
    }

    public static /* synthetic */ void s3(AudiencePanelView r0, View r1) {
        D3(r0, r1);
    }

    public static final /* synthetic */ void t3(AudiencePanelView r0, ViewGroup r1) {
        r0.B3(r1);
    }

    public static final /* synthetic */ ViewGroup u3(AudiencePanelView r0) {
        return r0.f;
    }

    public static final /* synthetic */ void v3(AudiencePanelView r0, boolean r1) {
        r0.K3(r1);
    }

    public static final /* synthetic */ void w3(AudiencePanelView r0, int r1, int r2) {
        r0.L3(r1, r2);
    }

    public static final /* synthetic */ void y3(AudiencePanelView r0, boolean r1, String r2) {
        r0.M3(r1, r2);
    }

    public static final /* synthetic */ void z3(AudiencePanelView r0, boolean r1) {
        r0.O3(r1);
    }

    public final void J3(@Nullable View r3) {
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
        m.e("removeSelfFromParent", e);
        if (com.yy.base.g.f == false) goto L20;
        throw e;
    L20:
        return;
    }

    @Nullable
    public ViewGroup getPlayContainer() {
        return this.f;
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.hiyo.screenlive.base.g
    public void onPause() {
        k.w(this, new AnonymousClass1(this));
    }

    @Override // com.yy.hiyo.screenlive.base.g
    public void onStop() {
        k.w(this, new C40231(this));
    }

    public final void setFullScreenListener(@Nullable com.yy.hiyo.channel.plugins.teamup.screenlive.c r1) {
        this.d = r1;
    }

    @Override // com.yy.hiyo.screenlive.base.g
    public void setPlayContainer(@NotNull final ViewGroup r2) {
        Intrinsics.checkNotNullParameter(r2, "container");
        k.w(this, new C40241(r2, this));
    }

    @Override // com.yy.hiyo.screenlive.base.g
    public void v() {
        k.w(this, new AudiencePanelView$onPlay$1(this));
    }

    @Override // com.yy.hiyo.screenlive.base.g
    public void w(final int r2, final int r3) {
        k.w(this, new AudiencePanelView$onVideoStart$1(this, r2, r3));
    }

    @Override // com.yy.hiyo.screenlive.base.g
    public void w2(final int r2, final int r3) {
        post(new e(this, r2, r3));
    }
}
