package com.yy.hiyo.videorecord.view;

import android.content.Context;
import android.graphics.Typeface;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.Group;
import com.live.party.R;
import com.yy.appbase.ui.dialog.m0;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.w0;
import com.yy.framework.core.ui.DefaultWindow;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class BasicVideoRecordWindow extends DefaultWindow {

    @NotNull
    private final com.yy.hiyo.videorecord.m a;
    private int b;
    private boolean c;

    @Nullable
    private m0 d;

    @NotNull
    private final com.yy.hiyo.videorecord.databinding.a f;

    public BasicVideoRecordWindow(@NotNull Context r4, @NotNull com.yy.hiyo.videorecord.m r5, @NotNull String r6) {
        Intrinsics.checkNotNullParameter(r4, "context");
        Intrinsics.checkNotNullParameter(r5, "listener");
        Intrinsics.checkNotNullParameter(r6, "name");
        super(r4, r5, r6);
        this.a = r5;
        ViewGroup r7 = getBaseLayer();
        Context r8 = getContext();
        Intrinsics.checkNotNullExpressionValue(r8, "context");
        LayoutInflater r1 = LayoutInflater.from(r8);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r1, "from(context)");     // Catch: Exception -> L5
        com.yy.hiyo.videorecord.databinding.a r9 = com.yy.hiyo.videorecord.databinding.a.c(r1, r7, true);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r9, "bindingInflate(baseLayer…eoRecordBinding::inflate)");
        this.f = r9;
        initView();
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r8, e);
        LayoutInflater r10 = LayoutInflater.from(r8);
        Intrinsics.checkNotNullExpressionValue(r10, "from(context)");
        r9 = com.yy.hiyo.videorecord.databinding.a.c(r10, r7, true);
        goto L7
    }

    public static /* synthetic */ void Ac(BasicVideoRecordWindow r0, View r1) {
        Uc(r0, r1);
    }

    public static /* synthetic */ void Bc(BasicVideoRecordWindow r0, View r1) {
        ad(r0, r1);
    }

    public static /* synthetic */ void Cc(BasicVideoRecordWindow r0, View r1) {
        Vc(r0, r1);
    }

    public static /* synthetic */ void Ec(BasicVideoRecordWindow r0, View r1) {
        Tc(r0, r1);
    }

    public static /* synthetic */ void Fc(BasicVideoRecordWindow r0, View r1) {
        Nc(r0, r1);
    }

    private final void Ic(boolean r9) {
        this.c = r9;
        androidx.constraintlayout.widget.b r6 = new androidx.constraintlayout.widget.b();
        r6.l(this.f.c);
        cd(R.id.mRecordVideo, r6);
        cd(R.id.mTakePhoto, r6);
        YYImageView r2 = this.f.h;
        if (r9 == false) goto L5;
        int r3 = R.drawable.record_video_but_record_mode;
    L6:
        r2.setImageResource(r3);
        if (r9 == false) goto L9;
        dd(r6, R.id.mRecordVideo);
        int r1 = R.id.mTakePhoto;
        int r4 = R.id.mRecordVideo;
        androidx.constraintlayout.widget.b r0 = r6;
        r0.o(R.id.mTakePhoto, 7, R.id.mRecordVideo, 6, w0.d(40.0f));
        int r5 = 2;
        int r7 = 1;
    L10:
        r0.o(r1, r5, r4, r7, w0.d(40.0f));
        r6.d(this.f.c);
        setViewEnable(r9);
        return;
    L9:
        dd(r6, R.id.mTakePhoto);
        r1 = R.id.mRecordVideo;
        r4 = R.id.mTakePhoto;
        r0 = r6;
        r0.o(R.id.mRecordVideo, 6, R.id.mTakePhoto, 7, w0.d(40.0f));
        r5 = 1;
        r7 = 2;
        goto L10
    L5:
        r3 = R.drawable.record_video_but;
        goto L6
    }

    private final void Jc(int r8) {
        if (r8 != 0) goto L5;
        YYTextView r9 = this.f.g;
        Intrinsics.checkNotNullExpressionValue(r9, "binding.mRecordVideo");
        if (r9.getVisibility() == 0) goto L36;
        r9.setVisibility(0);
    L36:
        Group r10 = this.f.d;
        Intrinsics.checkNotNullExpressionValue(r10, "binding.mRecordPreview");
        if (r10.getVisibility() == 0) goto L39;
        r10.setVisibility(0);
    L39:
        Group r11 = this.f.n;
        Intrinsics.checkNotNullExpressionValue(r11, "binding.mRecordVideoRecordingLayout");
        if (r11.getVisibility() == 8) goto L42;
        r11.setVisibility(8);
    L42:
        Group r12 = this.f.j;
        Intrinsics.checkNotNullExpressionValue(r12, "binding.mRecordVideoEndLayout");
        if (r12.getVisibility() == 8) goto L49;
    L32:
        r12.setVisibility(8);
        return;
    L49:
        return;
    L5:
        if (r8 != 1) goto L7;
        YYTextView r13 = this.f.g;
        Intrinsics.checkNotNullExpressionValue(r13, "binding.mRecordVideo");
        if (r13.getVisibility() == 8) goto L24;
        r13.setVisibility(8);
    L24:
        Group r14 = this.f.d;
        Intrinsics.checkNotNullExpressionValue(r14, "binding.mRecordPreview");
        if (r14.getVisibility() == 8) goto L27;
        r14.setVisibility(8);
    L27:
        Group r15 = this.f.n;
        Intrinsics.checkNotNullExpressionValue(r15, "binding.mRecordVideoRecordingLayout");
        if (r15.getVisibility() == 0) goto L30;
        r15.setVisibility(0);
    L30:
        Mc();
        r12 = this.f.j;
        Intrinsics.checkNotNullExpressionValue(r12, "binding.mRecordVideoEndLayout");
        if (r12.getVisibility() != 8) goto L32;
        return;
    L7:
        if (r8 != 2) goto L50;
        YYTextView r16 = this.f.g;
        Intrinsics.checkNotNullExpressionValue(r16, "binding.mRecordVideo");
        if (r16.getVisibility() == 8) goto L12;
        r16.setVisibility(8);
    L12:
        Group r17 = this.f.d;
        Intrinsics.checkNotNullExpressionValue(r17, "binding.mRecordPreview");
        if (r17.getVisibility() == 8) goto L15;
        r17.setVisibility(8);
    L15:
        Group r18 = this.f.n;
        Intrinsics.checkNotNullExpressionValue(r18, "binding.mRecordVideoRecordingLayout");
        if (r18.getVisibility() == 8) goto L18;
        r18.setVisibility(8);
    L18:
        Group r19 = this.f.j;
        Intrinsics.checkNotNullExpressionValue(r19, "binding.mRecordVideoEndLayout");
        if (r19.getVisibility() == 0) goto L45;
        r19.setVisibility(0);
        return;
    L45:
        return;
    }

    private final void Mc() {
        this.f.l.setProgress(0);
        this.f.p.setText("00:00");
    }

    private static final void Nc(BasicVideoRecordWindow r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.a.Wo();
    }

    private static final void Oc(BasicVideoRecordWindow r2, View r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        if (com.yy.base.utils.xml.a.e(800) == true) goto L8;
        r2.a.wA();
        if (r2.c == false) goto L9;
        r2.bd();
        return;
    L9:
        return;
    }

    private static final void Sc(BasicVideoRecordWindow r2, View r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        if (com.yy.base.utils.xml.a.e(800) == true) goto L6;
        r2.a.Ui();
        return;
    }

    private static final void Tc(BasicVideoRecordWindow r1, View r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.Ic(false);
        r1.a.Op(1, 0);
    }

    private static final void Uc(BasicVideoRecordWindow r1, View r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.Ic(true);
        r1.a.Op(0, 1);
    }

    private static final void Vc(BasicVideoRecordWindow r2, View r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        if (com.yy.base.utils.xml.a.e(800) == true) goto L6;
        r2.bd();
        r2.a.TI();
        return;
    }

    private static final void Yc(BasicVideoRecordWindow r2, View r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        if (com.yy.base.utils.xml.a.e(800) == true) goto L6;
        r2.bd();
        return;
    }

    private static final void ad(BasicVideoRecordWindow r2, View r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        if (com.yy.base.utils.xml.a.e(800) == true) goto L6;
        r2.a.Gc();
        return;
    }

    private final void bd() {
        int r0 = this.b + 1;
        this.b = r0;
        Jc(r0 % 3);
    }

    private final void cd(int r2, androidx.constraintlayout.widget.b r3) {
        r3.j(r2, 1);
        r3.j(r2, 6);
        r3.j(r2, 2);
        r3.j(r2, 7);
    }

    private final void dd(androidx.constraintlayout.widget.b r13, int r14) {
        r13.o(r14, 6, 0, 6, 0);
        r13.o(r14, 1, 0, 1, 0);
        r13.o(r14, 7, 0, 7, 0);
        r13.o(r14, 2, 0, 2, 0);
    }

    private final void initView() {
        this.f.m.setOnClickListener(new a(this));
        this.f.h.setOnClickListener(new b(this));
        this.f.f.setOnClickListener(new c(this));
        this.f.r.setOnClickListener(new d(this));
        this.f.g.setOnClickListener(new e(this));
        this.f.k.setOnClickListener(new f(this));
        this.f.o.setOnClickListener(new g(this));
        this.f.i.setOnClickListener(new h(this));
    }

    private final void setViewEnable(boolean r4) {
        if (r4 == false) goto L5;
        this.f.g.setTypeface(Typeface.defaultFromStyle(1));
        this.f.r.setTypeface(Typeface.defaultFromStyle(0));
        this.f.g.setEnabled(false);
        this.f.r.setEnabled(true);
        return;
    L5:
        this.f.r.setTypeface(Typeface.defaultFromStyle(1));
        this.f.g.setTypeface(Typeface.defaultFromStyle(0));
        this.f.g.setEnabled(true);
        this.f.r.setEnabled(false);
    }

    public static /* synthetic */ void uc(BasicVideoRecordWindow r0, View r1) {
        Oc(r0, r1);
    }

    public static /* synthetic */ void wc(BasicVideoRecordWindow r0, View r1) {
        Sc(r0, r1);
    }

    public static /* synthetic */ void xc(BasicVideoRecordWindow r0, View r1) {
        Yc(r0, r1);
    }

    public void Kc() {
        if (this.d == null) goto L6;
        getDialogLinkManager().a();
        return;
    }

    public void ed(float r5, int r6) {
        this.f.l.setProgress((int) r5);
        int r7 = r6 / 60;
        int r8 = r6 % 60;
        String r2 = "";
        if (r7 > 9) goto L5;
        r2 = "0";
    L5:
        String r9 = r2 + r7 + ':';
        if (r8 > 9) goto L8;
        r9 = r9 + '0';
    L8:
        this.f.p.setText(r9 + r8);
    }

    @NotNull
    public final com.yy.hiyo.videorecord.m getListener() {
        return this.a;
    }

    @NotNull
    public ViewGroup getVideoContiner() {
        YYFrameLayout r0 = this.f.b;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.mRecordContianer");
        return r0;
    }

    @Override // com.yy.framework.core.ui.r
    public void onHidden() {
        super.onHidden();
    }

    public void setMode(int r4) {
        if (r4 != 0) goto L5;
        YYTextView r5 = this.f.r;
        Intrinsics.checkNotNullExpressionValue(r5, "binding.mTakePhoto");
        if (r5.getVisibility() == 0) goto L14;
        r5.setVisibility(0);
    L14:
        YYTextView r6 = this.f.g;
        Intrinsics.checkNotNullExpressionValue(r6, "binding.mRecordVideo");
        if (r6.getVisibility() != 0) goto L16;
    L10:
        setViewEnable(false);
        return;
    L16:
        r6.setVisibility(0);
        goto L10
    L5:
        if (r4 != 1) goto L18;
        this.c = false;
        YYTextView r7 = this.f.g;
        Intrinsics.checkNotNullExpressionValue(r7, "binding.mRecordVideo");
        if (r7.getVisibility() == 8) goto L10;
        r7.setVisibility(8);
        goto L10
    }

    public void setShotState(int r2) {
        if (r2 != 2) goto L6;
        bd();
        return;
    }
}
