package com.yy.hiyo.screencapturelive.views;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYRelativeLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.weight.image.RoundConerImageView;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class StartLiveGuideView extends YYConstraintLayout {

    @Nullable
    private YYConstraintLayout d;

    @Nullable
    private RecycleImageView f;

    @Nullable
    private YYRelativeLayout g;

    @Nullable
    private RoundConerImageView h;

    @Nullable
    private YYTextView i;

    @Nullable
    private RecycleImageView j;

    @Nullable
    private c k;

    public StartLiveGuideView(@NotNull Context r2) {
        Intrinsics.checkNotNullParameter(r2, "context");
        this(r2, null);
    }

    public StartLiveGuideView(@NotNull Context r2, @Nullable AttributeSet r3) {
        Intrinsics.checkNotNullParameter(r2, "context");
        this(r2, r3, 0);
    }

    public StartLiveGuideView(@NotNull Context r2, @Nullable AttributeSet r3, int r4) {
        Intrinsics.checkNotNullParameter(r2, "context");
        super(r2, r3, r4);
        z3();
    }

    private static final void B3(View r0) {
    }

    private static final void C3(StartLiveGuideView r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        c r2 = r0.k;
        if (r2 == null) goto L6;
        r2.b();
        return;
    }

    private static final void D3(View r0) {
    }

    private static final void H3(StartLiveGuideView r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        c r2 = r0.k;
        if (r2 == null) goto L6;
        r2.b();
        return;
    }

    private static final void J3(StartLiveGuideView r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        c r2 = r0.k;
        if (r2 == null) goto L6;
        r2.a();
        return;
    }

    private static final void K3(StartLiveGuideView r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        c r2 = r0.k;
        if (r2 == null) goto L6;
        r2.c();
        return;
    }

    private static final void L3(StartLiveGuideView r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        c r2 = r0.k;
        if (r2 == null) goto L6;
        r2.a();
        return;
    }

    public static /* synthetic */ void r3(View r0) {
        D3(r0);
    }

    public static /* synthetic */ void s3(StartLiveGuideView r0, View r1) {
        H3(r0, r1);
    }

    public static /* synthetic */ void t3(StartLiveGuideView r0, View r1) {
        L3(r0, r1);
    }

    public static /* synthetic */ void u3(StartLiveGuideView r0, View r1) {
        K3(r0, r1);
    }

    public static /* synthetic */ void v3(StartLiveGuideView r0, View r1) {
        J3(r0, r1);
    }

    public static /* synthetic */ void w3(StartLiveGuideView r0, View r1) {
        C3(r0, r1);
    }

    public static /* synthetic */ void y3(View r0) {
        B3(r0);
    }

    private final void z3() {
        View.inflate(getContext(), R.layout.layout_start_capture_guide_view, this);
        setOnClickListener(new m());
        YYView r0 = (YYView) findViewById(R.id.v_empty);
        if (r0 == null) goto L5;
        r0.setOnClickListener(new n(this));
    L5:
        YYConstraintLayout r1 = (YYConstraintLayout) findViewById(R.id.cl_func);
        this.d = r1;
        if (r1 == null) goto L8;
        r1.setOnClickListener(new o());
    L8:
        RecycleImageView r2 = (RecycleImageView) findViewById(R.id.iv_close);
        this.f = r2;
        if (r2 == null) goto L11;
        r2.setOnClickListener(new p(this));
    L11:
        YYRelativeLayout r3 = (YYRelativeLayout) findViewById(R.id.rl_upload);
        this.g = r3;
        if (r3 == null) goto L14;
        r3.setOnClickListener(new q(this));
    L14:
        this.h = (RoundConerImageView) findViewById(R.id.iv_cover);
        YYTextView r4 = (YYTextView) findViewById(R.id.btn_submit);
        this.i = r4;
        if (r4 == null) goto L17;
        r4.setOnClickListener(new r(this));
    L17:
        RecycleImageView r5 = (RecycleImageView) findViewById(R.id.iv_change_photo);
        this.j = r5;
        if (r5 == null) goto L21;
        r5.setOnClickListener(new s(this));
        return;
    }

    public final void M3(boolean r1) {
        if (r1 == false) goto L6;
        RecycleImageView r2 = this.j;
        if (r2 == null) goto L10;
        com.yy.weight.extensions.k.Z(r2);
        return;
    L10:
        return;
    L6:
        RecycleImageView r3 = this.j;
        if (r3 == null) goto L12;
        com.yy.weight.extensions.k.F(r3);
        return;
    }

    public final void N3(boolean r2) {
        YYTextView r0 = this.i;
        if (r0 == null) goto L7;
        r0.setEnabled(r2);
        return;
    }

    public final void O3(@Nullable String r2) {
        com.yy.base.imageloader.g.Q(this.h, r2);
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void setOnGuideCallback(@Nullable c r1) {
        this.k = r1;
    }
}
