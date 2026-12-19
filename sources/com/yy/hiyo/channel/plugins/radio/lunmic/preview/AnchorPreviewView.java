package com.yy.hiyo.channel.plugins.radio.lunmic.preview;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.p1;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.plugins.radio.RadioPresenter;
import com.yy.hiyo.channel.plugins.radio.lunmic.utils.LoopMicReportTrack;
import com.yy.hiyo.mvp.base.i;
import com.yy.mediaservice.d0;
import com.yy.weight.extensions.k;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class AnchorPreviewView extends YYConstraintLayout implements com.yy.hiyo.channel.cbase.context.pagelifecycle.d {

    @NotNull
    private final YYTextView d;

    @NotNull
    private final YYTextView f;

    @NotNull
    private final View g;

    @NotNull
    private final View h;

    @NotNull
    private final YYImageView i;

    @NotNull
    private final View j;

    @NotNull
    private final YYFrameLayout k;
    private boolean l;
    private boolean m;

    @Nullable
    private AnchorPreviewPresenter n;

    @JvmOverloads
    public AnchorPreviewView(@NotNull Context r8, @Nullable AttributeSet r9) {
        Intrinsics.checkNotNullParameter(r8, "context");
        this(r8, r9, 0, 4, null);
    }

    @JvmOverloads
    public AnchorPreviewView(@NotNull Context r4, @Nullable AttributeSet r5, int r6) {
        Intrinsics.checkNotNullParameter(r4, "context");
        super(r4, r5, r6);
        View.inflate(r4, R.layout.layout_loop_mic_anchor_preview, this);
        View r7 = findViewById(R.id.preview_tips_title_tv);
        Intrinsics.checkNotNullExpressionValue(r7, "findViewById(R.id.preview_tips_title_tv)");
        this.d = (YYTextView) r7;
        View r8 = findViewById(R.id.preview_tips_content_tv);
        Intrinsics.checkNotNullExpressionValue(r8, "findViewById(R.id.preview_tips_content_tv)");
        this.f = (YYTextView) r8;
        View r9 = findViewById(R.id.previewMaskIv);
        Intrinsics.checkNotNullExpressionValue(r9, "findViewById(R.id.previewMaskIv)");
        this.g = r9;
        View r10 = findViewById(R.id.previewThinFaceIv);
        Intrinsics.checkNotNullExpressionValue(r10, "findViewById(R.id.previewThinFaceIv)");
        this.h = r10;
        View r11 = findViewById(R.id.create_btn_room_create);
        Intrinsics.checkNotNullExpressionValue(r11, "findViewById(R.id.create_btn_room_create)");
        YYImageView r12 = (YYImageView) r11;
        this.i = r12;
        View r0 = findViewById(R.id.icon_back_iv_room_create);
        Intrinsics.checkNotNullExpressionValue(r0, "findViewById(R.id.icon_back_iv_room_create)");
        this.j = r0;
        View r1 = findViewById(R.id.mVideoPreviewView);
        Intrinsics.checkNotNullExpressionValue(r1, "findViewById(R.id.mVideoPreviewView)");
        this.k = (YYFrameLayout) r1;
        r12.setOnClickListener(new c(this));
        r0.setOnClickListener(new d(this));
        r9.setOnClickListener(new e(this));
        r10.setOnClickListener(new f(this));
    }

    public /* synthetic */ AnchorPreviewView(Context r1, AttributeSet r2, int r3, int r4, DefaultConstructorMarker r5) {
        if ((r4 & 2) == 0) goto L6;
        r2 = null;
    L6:
        if ((r4 & 4) == 0) goto L8;
        r3 = 0;
    L8:
        this(r1, r2, r3);
    }

    private static final void B3(AnchorPreviewView r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        AnchorPreviewPresenter r2 = r0.n;
        if (r2 == null) goto L6;
        r2.Ff();
        LoopMicReportTrack.a.q(r2.getChannel());
        return;
    }

    private static final void D3(AnchorPreviewView r1, Boolean r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullExpressionValue(r2, "it");
        if (r2.booleanValue() == false) goto L5;
        r1.H3();
        return;
    L5:
        r1.J3();
    }

    private final void H3() {
        k.Y(this);
        this.k.setVisibility(0);
        AnchorPreviewPresenter r0 = this.n;
        if (r0 == null) goto L10;
        if (r0.isDestroyed() == true) goto L10;
        RadioPresenter r1 = (RadioPresenter) r0.getPresenter(RadioPresenter.class);
        if (r1 == null) goto L10;
        r1.Wf(false);
    L10:
        if (this.m == false) goto L12;
        return;
    L12:
        this.m = true;
        boolean r2 = com.yy.hiyo.voice.base.channelvoice.c.a.b().getBoolean("CAMERA_TYPE", true);
        c0 r3 = ServiceManagerProxy.d();
        if (r3 == null) goto L18;
        d0 r4 = (d0) r3.U(d0.class);
        if (r4 == null) goto L19;
        r4.Tv(this.k, r2, false, true);
        return;
    L19:
        return;
    }

    private final void J3() {
        if (this.m == false) goto L10;
        this.m = false;
        c0 r0 = ServiceManagerProxy.d();
        if (r0 == null) goto L9;
        d0 r1 = (d0) r0.U(d0.class);
        if (r1 == null) goto L9;
        r1.stopPreview();
    L9:
        this.k.removeAllViews();
    L10:
        AnchorPreviewPresenter r2 = this.n;
        if (r2 != null) goto L13;
    L17:
        k.E(this);
        return;
    L13:
        if (r2.isDestroyed() == true) goto L17;
        RadioPresenter r3 = (RadioPresenter) r2.getPresenter(RadioPresenter.class);
        if (r3 == null) goto L17;
        r3.Wf(true);
        goto L17
    }

    public static /* synthetic */ void r3(AnchorPreviewView r0, View r1) {
        w3(r0, r1);
    }

    public static /* synthetic */ void s3(AnchorPreviewView r0, Boolean r1) {
        D3(r0, r1);
    }

    public static /* synthetic */ void t3(AnchorPreviewView r0, View r1) {
        z3(r0, r1);
    }

    public static /* synthetic */ void u3(AnchorPreviewView r0, View r1) {
        y3(r0, r1);
    }

    public static /* synthetic */ void v3(AnchorPreviewView r0, View r1) {
        B3(r0, r1);
    }

    private static final void w3(AnchorPreviewView r1, View r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        if (r1.l == true) goto L6;
        ToastUtils.m(com.yy.base.g.b, R.string.radio_room_loop_mic_preview_waiting_tips, 0);
        return;
    L6:
        AnchorPreviewPresenter r3 = r1.n;
        if (r3 == null) goto L10;
        r3.Hf();
        return;
    }

    private static final void y3(AnchorPreviewView r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.J3();
    }

    private static final void z3(AnchorPreviewView r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        AnchorPreviewPresenter r2 = r0.n;
        if (r2 == null) goto L6;
        r2.Gf();
        LoopMicReportTrack.a.o(r2.getChannel());
        return;
    }

    public final void C3(@NotNull AnchorPreviewPresenter r2, @NotNull i r3) {
        Intrinsics.checkNotNullParameter(r2, "presenter");
        Intrinsics.checkNotNullParameter(r3, "owner");
        this.n = r2;
        r2.sf().j(r3, new g(this));
    }

    public final void K3(int r5) {
        if (r5 != 0) goto L5;
        this.l = true;
        this.d.setText(x0.k(R.string.radio_room_loop_mic_preview));
        this.f.setText(x0.k(R.string.radio_room_loop_mic_preview_info));
        YYImageView r6 = this.i;
        int r0 = R.drawable.icon_radio_start_btn;
    L6:
        r6.setImageResource(r0);
        return;
    L5:
        this.l = false;
        this.d.setText(x0.k(R.string.radio_room_loop_mic_preview_waiting));
        this.f.setText(p1.o(x0.k(R.string.radio_room_loop_mic_preview_waiting_info), new Object[]{Integer.valueOf(r5)}));
        r6 = this.i;
        r0 = R.drawable.icon_radio_start_btn_unable;
        goto L6
    }

    @Override // com.yy.hiyo.channel.cbase.context.pagelifecycle.d
    public void ec() {
        this.n = null;
        this.l = false;
        this.m = false;
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }
}
