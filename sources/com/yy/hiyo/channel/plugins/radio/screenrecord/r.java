package com.yy.hiyo.channel.plugins.radio.screenrecord;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.os.Build;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.TextView;
import com.live.party.R;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.ToastUtils;
import com.yy.framework.core.ui.StatusBarManager;
import com.yy.hiyo.channel.cbase.AbsChannelWindow;
import com.yy.weight.CircleProgressView;
import com.yy.weight.YYPlaceHolderView;
import java.io.File;
import kotlin.jvm.internal.Intrinsics;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class r implements b {

    @NotNull
    private final AbsChannelWindow a;

    @NotNull
    private final View b;

    @Nullable
    private a c;

    @Nullable
    private YYPlaceHolderView d;

    @Nullable
    private View f;

    @Nullable
    private YYImageView g;

    @Nullable
    private CircleProgressView h;

    @Nullable
    private TextView i;

    @Nullable
    private TextView j;

    @Nullable
    private YYTextView k;

    @Nullable
    private YYTextView l;

    @Nullable
    private a0 m;
    private int n;
    private int o;

    public r(@NotNull AbsChannelWindow r2, @NotNull View r3) {
        Intrinsics.checkNotNullParameter(r2, "window");
        Intrinsics.checkNotNullParameter(r3, "pageView");
        this.a = r2;
        this.b = r3;
        View r4 = r3.findViewById(R.id.captureScreenHolder);
        if ((r4 instanceof YYPlaceHolderView) == false) goto L5;
        this.d = (YYPlaceHolderView) r4;
    L6:
        this.o = -1;
        return;
    L5:
        this.f = r4;
        d();
        goto L6
    }

    public static /* synthetic */ void a(r r0, View r1) {
        e(r0, r1);
    }

    public static /* synthetic */ void b(r r0, View r1) {
        f(r0, r1);
    }

    private final void c() {
        View r0 = this.b.findViewById(R.id.topLeftActivityHolder);
        if (r0 == null) goto L5;
        com.yy.weight.extensions.k.J(r0);
    L5:
        View r1 = this.b.findViewById(R.id.bottomHolder);
        if (r1 == null) goto L8;
        com.yy.weight.extensions.k.J(r1);
    L8:
        View r2 = this.b.findViewById(R.id.clTopContainer);
        if (r2 == null) goto L11;
        com.yy.weight.extensions.k.J(r2);
    L11:
        View r3 = this.b.findViewById(R.id.btn_back);
        if (r3 == null) goto L14;
        com.yy.weight.extensions.k.J(r3);
    L14:
        View r4 = this.b.findViewById(R.id.ktvContainerHolder);
        if (r4 == null) goto L17;
        com.yy.weight.extensions.k.J(r4);
    L17:
        View r5 = this.b.findViewById(R.id.debugHolder);
        if (r5 == null) goto L20;
        com.yy.weight.extensions.k.J(r5);
    L20:
        View r6 = this.b.findViewById(R.id.activityHolder);
        if (r6 == null) goto L23;
        com.yy.weight.extensions.k.J(r6);
    L23:
        View r7 = this.b.findViewById(R.id.paid_live_top_rank_entry);
        if (r7 == null) goto L27;
        com.yy.weight.extensions.k.J(r7);
        return;
    }

    private final void d() {
        View r0 = this.f;
        String r1 = null;
        if (r0 == null) goto L5;
        YYImageView r2 = (YYImageView) r0.findViewById(R.id.stopCaptureScreenIv);
    L6:
        this.g = r2;
        View r3 = this.f;
        if (r3 == null) goto L9;
        CircleProgressView r4 = (CircleProgressView) r3.findViewById(R.id.recordProgress);
    L10:
        this.h = r4;
        View r5 = this.f;
        if (r5 == null) goto L13;
        TextView r6 = (TextView) r5.findViewById(R.id.captureScreenCountDownTv);
    L14:
        this.i = r6;
        View r7 = this.f;
        if (r7 == null) goto L17;
        TextView r8 = (TextView) r7.findViewById(R.id.cancelCaptureScreenTv);
    L18:
        this.j = r8;
        View r9 = this.f;
        if (r9 == null) goto L21;
        YYTextView r10 = (YYTextView) r9.findViewById(R.id.captureScreenHagoId);
    L22:
        this.k = r10;
        View r11 = this.f;
        if (r11 == null) goto L25;
        YYTextView r12 = (YYTextView) r11.findViewById(R.id.captureScreenOwner);
    L26:
        this.l = r12;
        TextView r13 = this.j;
        if (r13 == null) goto L29;
        r13.setOnClickListener(new p(this));
    L29:
        YYImageView r14 = this.g;
        if (r14 == null) goto L32;
        r14.setOnClickListener(new q(this));
    L32:
        a r15 = this.c;
        if (r15 == null) goto L35;
        UserInfoKS r16 = r15.Zc();
    L36:
        View r17 = this.f;
        if (r17 == null) goto L39;
        View r18 = r17.findViewById(R.id.captureScreenWaterMaskLayout);
    L40:
        if (r16 != null) goto L42;
    L69:
        if (r18 == null) goto L73;
        com.yy.weight.extensions.k.E(r18);
        return;
    L73:
        return;
    L42:
        if (r16.ver <= 0) goto L69;
        View r19 = this.f;
        if (r19 == null) goto L47;
        View r20 = r19.findViewById(R.id.status_bar_layout);
    L48:
        if (r20 == null) goto L50;
        ViewGroup.LayoutParams r21 = r20.getLayoutParams();
    L51:
        if (r21 == null) goto L54;
        r21.height = StatusBarManager.INSTANCE.getStatusBarHeightWithDefault(this.b.getContext());
    L54:
        if (r20 == null) goto L57;
        r20.setLayoutParams(r21);
    L57:
        YYTextView r22 = this.k;
        if (r22 == null) goto L65;
        if (r22 == null) goto L64;
        Resources r23 = r22.getResources();
        if (r23 == null) goto L64;
        r1 = r23.getString(R.string.title_channel_id_pre, new Object[]{String.valueOf(r16.vid)});
    L64:
        r22.setText(r1);
    L65:
        YYTextView r24 = this.l;
        if (r24 == null) goto L74;
        r24.setText(r16.nick);
        return;
    L74:
        return;
    L50:
        r21 = null;
        goto L51
    L47:
        r20 = null;
        goto L48
    L39:
        r18 = null;
        goto L40
    L35:
        r16 = null;
        goto L36
    L25:
        r12 = null;
        goto L26
    L21:
        r10 = null;
        goto L22
    L17:
        r8 = null;
        goto L18
    L13:
        r6 = null;
        goto L14
    L9:
        r4 = null;
        goto L10
    L5:
        r2 = null;
        goto L6
    }

    private static final void e(r r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        a r2 = r0.c;
        if (r2 == null) goto L6;
        r2.cancelRecord();
        return;
    }

    private static final void f(r r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        a r2 = r0.c;
        if (r2 == null) goto L6;
        r2.stopRecord();
        return;
    }

    private final void g() {
        View r0 = this.b.findViewById(R.id.topLeftActivityHolder);
        if (r0 == null) goto L5;
        com.yy.weight.extensions.k.Y(r0);
    L5:
        View r1 = this.b.findViewById(R.id.bottomHolder);
        if (r1 == null) goto L8;
        com.yy.weight.extensions.k.Y(r1);
    L8:
        View r2 = this.b.findViewById(R.id.clTopContainer);
        if (r2 == null) goto L11;
        com.yy.weight.extensions.k.Y(r2);
    L11:
        View r3 = this.b.findViewById(R.id.btn_back);
        if (r3 == null) goto L14;
        com.yy.weight.extensions.k.Y(r3);
    L14:
        View r4 = this.b.findViewById(R.id.activityHolder);
        if (r4 == null) goto L17;
        com.yy.weight.extensions.k.Y(r4);
    L17:
        View r5 = this.b.findViewById(R.id.ktvContainerHolder);
        if (r5 == null) goto L20;
        com.yy.weight.extensions.k.Y(r5);
    L20:
        View r6 = this.b.findViewById(R.id.debugHolder);
        if (r6 == null) goto L23;
        com.yy.weight.extensions.k.Y(r6);
    L23:
        View r7 = this.b.findViewById(R.id.paid_live_top_rank_entry);
        if (r7 == null) goto L27;
        com.yy.weight.extensions.k.Y(r7);
        return;
    }

    private final void h() {
        if ((this.b.getContext() instanceof Activity) == true) goto L5;
        return;
    L5:
        Context r0 = this.b.getContext();
        Intrinsics.f(r0, "null cannot be cast to non-null type android.app.Activity");
        Window r1 = ((Activity) r0).getWindow();
        Intrinsics.checkNotNullExpressionValue(r1, "pageView.context as Activity).window");
        r1.getDecorView().setSystemUiVisibility(this.n);
        if (Build.VERSION.SDK_INT >= 28) goto L8;
        return;
    L8:
        if (this.o <= 0) goto L12;
        WindowManager.LayoutParams r2 = r1.getAttributes();
        Intrinsics.checkNotNullExpressionValue(r2, "window.attributes");
        r2.layoutInDisplayCutoutMode = this.o;
        r1.setAttributes(r2);
        this.o = -1;
        return;
    }

    private final void j() {
        if ((this.b.getContext() instanceof Activity) == true) goto L5;
        return;
    L5:
        Context r0 = this.b.getContext();
        Intrinsics.f(r0, "null cannot be cast to non-null type android.app.Activity");
        Window r1 = ((Activity) r0).getWindow();
        Intrinsics.checkNotNullExpressionValue(r1, "pageView.context as Activity).window");
        this.n = r1.getDecorView().getSystemUiVisibility();
        r1.getDecorView().setSystemUiVisibility(((((this.n | 4) | Segment.SHARE_MINIMUM) | 2) | 256) | 4096);
        if (Build.VERSION.SDK_INT < 28) goto L9;
        WindowManager.LayoutParams r2 = r1.getAttributes();
        Intrinsics.checkNotNullExpressionValue(r2, "window.attributes");
        this.o = r2.layoutInDisplayCutoutMode;
        r2.layoutInDisplayCutoutMode = 1;
        r1.setAttributes(r2);
        return;
    }

    private final void k() {
        View r0 = this.f;
        if (r0 == null) goto L6;
        if (r0 == null) goto L15;
        com.yy.weight.extensions.k.Y(r0);
        return;
    L15:
        return;
    L6:
        YYPlaceHolderView r1 = this.d;
        if (r1 == null) goto L9;
        Context r2 = r1.getContext();
    L10:
        View r3 = LayoutInflater.from(r2).inflate(R.layout.channel_page_radio_capture_screen, null);
        YYPlaceHolderView r4 = this.d;
        if (r4 == null) goto L13;
        Intrinsics.checkNotNullExpressionValue(r3, "contentView");
        r4.c(r3);
    L13:
        this.f = r3;
        d();
        return;
    L9:
        r2 = null;
        goto L10
    }

    @Override // com.yy.hiyo.channel.plugins.radio.screenrecord.b
    public void K6(int r3) {
        YYImageView r0 = this.g;
        if (r0 != null) goto L6;
    L10:
        int r4 = (r3 * 100) / 60;
        CircleProgressView r1 = this.h;
        if (r1 == null) goto L15;
        r1.setProgress(r4);
        return;
    L15:
        return;
    L6:
        if (r3 < 3) goto L8;
        boolean r2 = true;
    L9:
        r0.setEnabled(r2);
        goto L10
    L8:
        r2 = false;
        goto L9
    }

    @Override // com.yy.hiyo.channel.plugins.radio.screenrecord.b
    public void S8(int r2) {
        TextView r0 = this.i;
        if (r0 == null) goto L5;
        com.yy.weight.extensions.k.Y(r0);
    L5:
        YYImageView r1 = this.g;
        if (r1 == null) goto L8;
        com.yy.weight.extensions.k.E(r1);
    L8:
        TextView r3 = this.j;
        if (r3 == null) goto L11;
        com.yy.weight.extensions.k.Y(r3);
    L11:
        CircleProgressView r4 = this.h;
        if (r4 == null) goto L14;
        com.yy.weight.extensions.k.E(r4);
    L14:
        TextView r5 = this.i;
        if (r5 == null) goto L19;
        r5.setText(String.valueOf(r2));
        return;
    }

    @Override // com.yy.hiyo.channel.plugins.radio.screenrecord.b
    public void W1() {
        View r0 = this.f;
        if (r0 == null) goto L5;
        com.yy.weight.extensions.k.E(r0);
    L5:
        g();
        h();
    }

    @Override // com.yy.hiyo.channel.plugins.radio.screenrecord.b
    public void W4() {
        TextView r0 = this.i;
        if (r0 == null) goto L5;
        com.yy.weight.extensions.k.E(r0);
    L5:
        YYImageView r1 = this.g;
        if (r1 == null) goto L8;
        com.yy.weight.extensions.k.Y(r1);
    L8:
        YYImageView r2 = this.g;
        if (r2 == null) goto L12;
        r2.setEnabled(false);
    L12:
        CircleProgressView r3 = this.h;
        if (r3 == null) goto L16;
        com.yy.weight.extensions.k.Y(r3);
        return;
    }

    @Override // com.yy.hiyo.channel.plugins.radio.screenrecord.b
    public void b5(@NotNull File r5) {
        Intrinsics.checkNotNullParameter(r5, "file");
        W1();
        if (this.a.getCurWindowShow() == false) goto L13;
        Context r2 = this.b.getContext();
        a r3 = this.c;
        Intrinsics.e(r3);
        a0 r0 = new a0(r2, r3);
        r0.setVideoPath(r5);
        r0.x(this.a);
        this.m = r0;
        com.yy.hiyo.channel.cbase.channelhiido.f r6 = com.yy.hiyo.channel.cbase.channelhiido.f.a;
        a r1 = this.c;
        if ((r1 instanceof CaptureScreenPresenter) == false) goto L7;
        CaptureScreenPresenter r4 = (CaptureScreenPresenter) r1;
    L8:
        if (r4 == null) goto L11;
        String r7 = r4.e();
        if (r7 == null) goto L11;
    L12:
        r6.o0(r7);
        ToastUtils.q(this.b.getContext(), "Record Success", 0);
        return;
    L11:
        r7 = "";
        goto L12
    L7:
        r4 = null;
        goto L8
    L13:
        com.yy.base.logger.m.l("CaptureScreenView", "not show cur window", new Object[0]);
    }

    public void i(@NotNull a r2) {
        Intrinsics.checkNotNullParameter(r2, "presenter");
        this.c = r2;
    }

    @Override // com.yy.hiyo.channel.plugins.radio.screenrecord.b
    public void ka() {
        c();
        k();
        j();
    }

    @Override // com.yy.hiyo.channel.plugins.radio.screenrecord.b
    public void r6() {
        a0 r0 = this.m;
        if (r0 == null) goto L6;
        r0.B3();
        return;
    }

    @Override // com.yy.hiyo.mvp.base.g
    public /* bridge */ /* synthetic */ void setPresenter(com.yy.hiyo.mvp.base.e r1) {
        i((a) r1);
    }

    @Override // com.yy.hiyo.mvp.base.g
    public /* synthetic */ void setViewModel(com.yy.hiyo.mvp.base.e r1) {
        com.yy.hiyo.mvp.base.f.b(this, r1);
    }
}
