package com.yy.hiyo.record.common.component;

import android.animation.ObjectAnimator;
import android.view.View;
import android.view.ViewGroup;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.hiyo.record.common.mtv.presenter.MtvPagePresenter;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class r0 extends com.yy.hiyo.record.common.component.a {

    @NotNull
    public static final a q = null;

    @Nullable
    private YYImageView k;

    @Nullable
    private YYTextView l;

    @Nullable
    private YYImageView m;

    @Nullable
    private ObjectAnimator n;

    @Nullable
    private YYLinearLayout o;
    private long p;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        q = new a(null);
    }

    public r0() {
    }

    public static /* synthetic */ void A(r0 r0, long r1) {
        G(r0, r1);
    }

    public static /* synthetic */ void B(r0 r0, View r1) {
        M(r0, r1);
    }

    public static /* synthetic */ void C(r0 r0) {
        I(r0);
    }

    public static /* synthetic */ void D(r0 r0, View r1) {
        K(r0, r1);
    }

    public static /* synthetic */ void E(r0 r0, View r1) {
        L(r0, r1);
    }

    public static /* synthetic */ void F(r0 r0) {
        H(r0);
    }

    private static final void G(r0 r3, long r4) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        YYLinearLayout r0 = r3.o;
        if (r0 == null) goto L6;
        r0.setVisibility(8);
    L6:
        YYImageView r5 = r3.m;
        if (8 != r4) goto L10;
        if (r5 == null) goto L14;
        int r6 = R.drawable.icon_white_back;
    L12:
        r5.setImageResource(r6);
        return;
    L14:
        return;
    L10:
        if (r5 == null) goto L15;
        r6 = R.drawable.icon_exitrecord_white;
        goto L12
    }

    private static final void H(r0 r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        YYLinearLayout r2 = r1.o;
        if (r2 == null) goto L7;
        r2.setVisibility(0);
        return;
    }

    private static final void I(r0 r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        YYLinearLayout r2 = r1.o;
        if (r2 == null) goto L7;
        r2.setVisibility(8);
        return;
    }

    private static final void K(r0 r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.N();
    }

    private static final void L(r0 r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.N();
    }

    private static final void M(r0 r4, View r5) {
        Intrinsics.checkNotNullParameter(r4, "this$0");
        if (r4.e() != 8) goto L7;
        com.yy.hiyo.mvp.base.h r6 = r4.i();
        Intrinsics.e(r6);
        if (((MtvPagePresenter) r6.getPresenter(MtvPagePresenter.class)).Ye() == false) goto L7;
        return;
    L7:
        com.yy.framework.core.v.r().b(com.yy.appbase.a.I, 1000);
    }

    private final void N() {
        l r0 = k();
        if (r0 == null) goto L6;
        r0.switchCamera();
    L6:
        if (this.n != null) goto L10;
        YYImageView r1 = this.k;
        Intrinsics.e(r1);
        ObjectAnimator r2 = com.yy.base.ani.g.b(r1, "rotation", new float[]{0.0f, 180.0f});
        this.n = r2;
        if (r2 == null) goto L10;
        r2.setDuration(200);
    L10:
        ObjectAnimator r3 = this.n;
        if (r3 == null) goto L13;
        r3.start();
    L13:
        com.yy.hiyo.videorecord.utils.a.a.g("turn_camera", e());
    }

    @Override // com.yy.hiyo.record.common.component.a
    public void G5(int r8) {
        super.G5(r8);
        long r0 = System.currentTimeMillis();
        if ((r0 - this.p) > 200) goto L5;
        return;
    L5:
        this.p = r0;
        if (r8 != 2) goto L8;
        Runnable r9 = new l0(this);
    L9:
        com.yy.base.taskexecutor.u.W(r9);
        return;
    L8:
        r9 = new m0(this);
        goto L9
    }

    @Nullable
    public final YYImageView J() {
        return this.m;
    }

    @Override // com.yy.hiyo.record.common.component.k
    public void N9() {
        YYImageView r0 = this.k;
        if (r0 == null) goto L6;
        r0.setVisibility(0);
    L6:
        YYTextView r1 = this.l;
        if (r1 == null) goto L10;
        r1.setVisibility(0);
    L10:
        YYImageView r2 = this.m;
        if (r2 == null) goto L15;
        r2.setVisibility(0);
        return;
    }

    @Override // com.yy.hiyo.record.common.component.a
    public void b(final long r2) {
        com.yy.base.taskexecutor.u.W(new q0(this, r2));
    }

    @Override // com.yy.hiyo.record.common.component.a
    @NotNull
    public String f() {
        return "TopFunctionComponent";
    }

    @Override // com.yy.hiyo.record.common.component.a
    public void o() {
        ViewGroup r0 = h();
        Intrinsics.e(r0);
        this.k = (YYImageView) r0.findViewById(R.id.mRecordSwitchCamera);
        ViewGroup r1 = h();
        Intrinsics.e(r1);
        this.l = (YYTextView) r1.findViewById(R.id.switch_txt);
        ViewGroup r2 = h();
        Intrinsics.e(r2);
        this.m = (YYImageView) r2.findViewById(R.id.mRecordCloseBtn);
        ViewGroup r3 = h();
        Intrinsics.e(r3);
        this.o = (YYLinearLayout) r3.findViewById(R.id.record_face_area);
        YYImageView r4 = this.k;
        if (r4 == null) goto L5;
        r4.setOnClickListener(new n0(this));
    L5:
        YYTextView r5 = this.l;
        if (r5 == null) goto L8;
        r5.setOnClickListener(new o0(this));
    L8:
        YYImageView r6 = this.m;
        if (r6 == null) goto L12;
        r6.setOnClickListener(new p0(this));
        return;
    }

    @Override // com.yy.hiyo.record.common.component.a
    public void p() {
    }

    @Override // com.yy.hiyo.record.common.component.a
    public void t() {
        YYImageView r0 = this.k;
        if (r0 == null) goto L6;
        r0.setVisibility(0);
    L6:
        YYTextView r1 = this.l;
        if (r1 == null) goto L10;
        r1.setVisibility(0);
    L10:
        YYImageView r2 = this.k;
        if (r2 == null) goto L14;
        r2.setEnabled(true);
    L14:
        YYTextView r3 = this.l;
        if (r3 == null) goto L19;
        r3.setEnabled(true);
        return;
    }

    @Override // com.yy.hiyo.record.common.component.a
    public void u() {
        YYImageView r0 = this.k;
        if (r0 == null) goto L6;
        r0.setVisibility(4);
    L6:
        YYTextView r1 = this.l;
        if (r1 == null) goto L10;
        r1.setVisibility(4);
    L10:
        YYImageView r2 = this.m;
        if (r2 == null) goto L15;
        r2.setVisibility(4);
        return;
    }

    @Override // com.yy.hiyo.record.common.component.a
    public void v() {
        YYImageView r0 = this.k;
        if (r0 == null) goto L6;
        r0.setEnabled(false);
    L6:
        YYTextView r1 = this.l;
        if (r1 == null) goto L11;
        r1.setEnabled(false);
        return;
    }

    @Override // com.yy.hiyo.record.common.component.a
    public void w() {
        YYImageView r0 = this.k;
        if (r0 == null) goto L6;
        r0.setEnabled(true);
    L6:
        YYTextView r1 = this.l;
        if (r1 == null) goto L11;
        r1.setEnabled(true);
        return;
    }

    @Override // com.yy.hiyo.record.common.component.k
    public void ya() {
        YYImageView r0 = this.k;
        if (r0 == null) goto L6;
        r0.setVisibility(4);
    L6:
        YYTextView r1 = this.l;
        if (r1 == null) goto L10;
        r1.setVisibility(4);
    L10:
        YYImageView r2 = this.m;
        if (r2 == null) goto L15;
        r2.setVisibility(4);
        return;
    }
}
