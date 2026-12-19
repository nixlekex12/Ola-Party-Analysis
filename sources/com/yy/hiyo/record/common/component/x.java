package com.yy.hiyo.record.common.component;

import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.DefaultWindow;
import com.yy.hiyo.record.common.effect.ExpressionPresenter;
import com.yy.hiyo.record.common.effect.PhotoExpressionPresenter;
import com.yy.hiyo.record.common.effect.VideoExpressionPresenter;
import com.yy.hiyo.record.common.filter.FilterPresenter;
import com.yy.hiyo.record.common.mtv.lyric.ClipLyricPresenter;
import com.yy.hiyo.record.data.MusicInfo;
import com.yy.hiyo.record.record.frame.FrameMainPresenter;
import com.yy.hiyo.record.record.page.RecordPagePresenter;
import com.yy.weight.bubble.BubbleStyle;
import com.yy.weight.bubble.BubbleTextView;
import java.io.File;
import java.lang.reflect.GenericDeclaration;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class x extends com.yy.hiyo.record.common.component.a {

    @NotNull
    public static final a o = null;

    @Nullable
    private RecycleImageView k;

    @Nullable
    private View l;

    @Nullable
    private View m;

    @Nullable
    private View n;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        o = new a(null);
    }

    public x() {
    }

    public static /* synthetic */ void A(x r0, com.yy.hiyo.record.data.h r1) {
        U(r0, r1);
    }

    public static /* synthetic */ void B(x r0, FilterPresenter r1, com.yy.hiyo.record.data.h r2) {
        V(r0, r1, r2);
    }

    public static /* synthetic */ void C(x r0, View r1) {
        S(r0, r1);
    }

    public static /* synthetic */ void D(FilterPresenter r0, x r1, Integer r2) {
        W(r0, r1, r2);
    }

    public static /* synthetic */ void E(x r0, View r1) {
        R(r0, r1);
    }

    public static /* synthetic */ void F(x r0, Integer r1) {
        X(r0, r1);
    }

    public static /* synthetic */ void G(x r0, int r1, boolean r2) {
        M(r0, r1, r2);
    }

    public static /* synthetic */ void H(x r0) {
        Z(r0);
    }

    public static /* synthetic */ void I(x r0, View r1) {
        Q(r0, r1);
    }

    public static /* synthetic */ void J(x r0, com.yy.hiyo.record.data.h r1) {
        T(r0, r1);
    }

    public static /* synthetic */ void K(x r0) {
        P(r0);
    }

    private final void L() {
        if (e() != 8) goto L5;
        final boolean r0 = true;
    L6:
        if (r0 == false) goto L8;
        float r1 = 20.0f;
    L9:
        final int r2 = w0.d(r1);
        com.yy.base.taskexecutor.u.W(new v(this, r2, r0));
        return;
    L8:
        r1 = 55.0f;
        goto L9
    L5:
        r0 = false;
        goto L6
    }

    private static final void M(x r5, int r6, boolean r7) {
        Intrinsics.checkNotNullParameter(r5, "this$0");
        View r0 = r5.m;
        Intrinsics.e(r0);
        ViewGroup.LayoutParams r1 = r0.getLayoutParams();
        if ((r1 instanceof ViewGroup.MarginLayoutParams) == false) goto L5;
        ((ViewGroup.MarginLayoutParams) r1).setMarginStart(r6);
    L5:
        View r8 = r5.m;
        Intrinsics.e(r8);
        r8.setLayoutParams(r1);
        if (r7 == false) goto L20;
        com.yy.hiyo.mvp.base.h r9 = r5.i();
        if (r9 == null) goto L12;
        RecordPagePresenter r10 = (RecordPagePresenter) r9.getPresenter(RecordPagePresenter.class);
        if (r10 == null) goto L12;
        Long r11 = Long.valueOf(r10.df());
    L14:
        if (r11 != null) goto L17;
    L19:
        com.yy.base.logger.m.l("MaskEntryComponent", "IMTMODE CHANGED", new Object[0]);
        View r12 = r5.l;
        Intrinsics.e(r12);
        r12.setVisibility(0);
        View r13 = r5.m;
        Intrinsics.e(r13);
        r13.setVisibility(0);
        View r14 = r5.n;
        Intrinsics.e(r14);
        r14.setVisibility(0);
        return;
    L17:
        if (r11.longValue() != 2) goto L19;
        View r15 = r5.l;
        Intrinsics.e(r15);
        r15.setVisibility(4);
        View r16 = r5.m;
        Intrinsics.e(r16);
        r16.setVisibility(4);
    L21:
        View r17 = r5.n;
        Intrinsics.e(r17);
        r17.setVisibility(4);
        return;
    L12:
        r11 = null;
        goto L14
    L20:
        View r18 = r5.l;
        Intrinsics.e(r18);
        r18.setVisibility(0);
        View r19 = r5.m;
        Intrinsics.e(r19);
        r19.setVisibility(0);
        goto L21
    }

    private final void O() {
        com.yy.hiyo.record.record.viewmodel.b r0 = j();
        if (r0 == null) goto L5;
        r0.L1();
    L5:
        com.yy.hiyo.record.record.viewmodel.b r1 = j();
        if (r1 == null) goto L8;
        r1.P3();
    L8:
        com.yy.base.taskexecutor.u.r(new n(this), 2000);
    }

    private static final void P(x r2) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        com.yy.hiyo.record.record.viewmodel.b r0 = r2.j();
        if (r0 == null) goto L5;
        r0.N5(0.3f);
    L5:
        com.yy.hiyo.record.record.viewmodel.b r3 = r2.j();
        if (r3 == null) goto L9;
        r3.Bb(0.5f);
        return;
    }

    private static final void Q(x r10, View r11) {
        GenericDeclaration r12 = VideoExpressionPresenter.class;
        Intrinsics.checkNotNullParameter(r10, "this$0");
        com.yy.hiyo.record.common.music.b0.a.t();
        com.yy.hiyo.mvp.base.h r0 = r10.i();
        Intrinsics.e(r0);
        DefaultWindow r1 = ((FrameMainPresenter) r0.getPresenter(FrameMainPresenter.class)).getWindow();
        if (r1 != null) goto L5;
        return;
    L5:
        long r2 = r10.e();
        if (r2 != 4) goto L9;
    L13:
        com.yy.hiyo.mvp.base.h r3 = r10.i();
        Intrinsics.e(r3);
        ExpressionPresenter r13 = (ExpressionPresenter) r3.getPresenter(r12);
        com.yy.hiyo.mvp.base.h r4 = r10.i();
        Intrinsics.e(r4);
        com.yy.hiyo.record.common.effect.k r5 = new com.yy.hiyo.record.common.effect.k(r4.getContext(), r13);
        r5.setPageSource(r10.g());
        r5.Ac(r1);
        com.yy.hiyo.videorecord.utils.a r14 = com.yy.hiyo.videorecord.utils.a.a;
        if (r2 != 4) goto L17;
        String r15 = "2";
    L23:
        r14.j(r15);
        return;
    L17:
        if (r2 != 2) goto L20;
        r15 = "1";
        goto L23
    L20:
        if (r2 != 8) goto L22;
        r15 = "3";
        goto L23
    L22:
        r15 = "";
        goto L23
    L9:
        if (r2 != 2) goto L12;
        r12 = PhotoExpressionPresenter.class;
        goto L13
    L12:
        if (r2 == 8) goto L13;
    }

    private static final void R(x r4, View r5) {
        Intrinsics.checkNotNullParameter(r4, "this$0");
        com.yy.hiyo.mvp.base.h r6 = r4.i();
        Intrinsics.e(r6);
        DefaultWindow r7 = ((FrameMainPresenter) r6.getPresenter(FrameMainPresenter.class)).getWindow();
        if (r7 != null) goto L5;
        return;
    L5:
        com.yy.hiyo.mvp.base.h r0 = r4.i();
        Intrinsics.e(r0);
        FilterPresenter r1 = (FilterPresenter) r0.getPresenter(FilterPresenter.class);
        com.yy.hiyo.mvp.base.h r2 = r4.i();
        Intrinsics.e(r2);
        new com.yy.hiyo.record.common.filter.h(r2.getContext(), r1).x(r7);
        com.yy.hiyo.videorecord.utils.a r8 = com.yy.hiyo.videorecord.utils.a.a;
        long r3 = r4.e();
        if (r3 != 4) goto L9;
        String r9 = "2";
    L15:
        r8.s(r9);
        return;
    L9:
        if (r3 != 2) goto L12;
        r9 = "1";
        goto L15
    L12:
        if (r3 != 8) goto L14;
        r9 = "3";
        goto L15
    L14:
        r9 = "";
        goto L15
    }

    private static final void S(x r10, View r11) {
        Intrinsics.checkNotNullParameter(r10, "this$0");
        l r12 = r10.k();
        MusicInfo r0 = null;
        if (r12 == null) goto L7;
        com.yy.appbase.safelivedata.a<MusicInfo> r13 = r12.getSelectMusicLiveData();
        if (r13 == null) goto L7;
        MusicInfo r14 = r13.f();
    L8:
        com.yy.hiyo.videorecord.utils.a.a.f("MTV_part_entrance_btn_click");
        if (r14 != null) goto L11;
    L37:
        com.yy.base.logger.m.l("MaskEntryComponent", "no lyric data, localLyric null", new Object[0]);
        com.yy.hiyo.mvp.base.h r15 = r10.i();
        Intrinsics.e(r15);
        ToastUtils.l(r15.getContext(), R.string.tip_no_lyric);
        return;
    L11:
        if (TextUtils.isEmpty(r14.getLocalLyric()) == true) goto L37;
        List<com.yy.hiyo.record.data.g> r4 = com.yy.hiyo.record.data.g.e(new File(r14.getLocalLyric()));
        if (r4 != null) goto L16;
    L30:
        long r5 = 0;
        if (r4 != null) goto L33;
    L35:
        com.yy.base.logger.m.l("MaskEntryComponent", "no lyric data, durationInSec: " + r14.getDurationInSec() + ", maxLyricTime: " + r5, new Object[0]);
        com.yy.hiyo.mvp.base.h r16 = r10.i();
        Intrinsics.e(r16);
        ToastUtils.l(r16.getContext(), R.string.tip_no_lyric);
        return;
    L33:
        if (r4.size() <= 0) goto L35;
        r5 = r4.get(r4.size() - 1).c();
        goto L35
    L16:
        if (r4.size() == 0) goto L30;
        if ((r14.getDurationInSec() * 1000) <= r4.get(r4.size() - 1).c()) goto L30;
        com.yy.hiyo.mvp.base.h r17 = r10.i();
        Intrinsics.e(r17);
        DefaultWindow r18 = ((FrameMainPresenter) r17.getPresenter(FrameMainPresenter.class)).getWindow();
        if (r18 != null) goto L23;
        return;
    L23:
        com.yy.hiyo.mvp.base.h r1 = r10.i();
        Intrinsics.e(r1);
        ClipLyricPresenter r2 = (ClipLyricPresenter) r1.getPresenter(ClipLyricPresenter.class);
        com.yy.hiyo.mvp.base.h r3 = r10.i();
        Intrinsics.e(r3);
        com.yy.hiyo.record.common.mtv.lyric.c r6 = new com.yy.hiyo.record.common.mtv.lyric.c(r3.getContext(), r2, r10.k());
        l r19 = r10.k();
        if (r19 == null) goto L28;
        com.yy.appbase.safelivedata.a<MusicInfo> r110 = r19.getSelectMusicLiveData();
        if (r110 == null) goto L28;
        r0 = r110.f();
    L28:
        r6.z3(r0).x(r18);
        return;
    L7:
        r14 = null;
        goto L8
    }

    private static final void T(x r5, com.yy.hiyo.record.data.h r6) {
        Intrinsics.checkNotNullParameter(r5, "this$0");
        long r0 = r5.e();
        if (r0 != 4) goto L5;
    L6:
        Intrinsics.checkNotNullExpressionValue(r6, "it");
        r5.a0(r6, r0);
        return;
    L5:
        if (r0 == 8) goto L6;
    }

    private static final void U(x r2, com.yy.hiyo.record.data.h r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        Intrinsics.checkNotNullExpressionValue(r3, "it");
        r2.a0(r3, 2);
    }

    private static final void V(x r1, FilterPresenter r2, com.yy.hiyo.record.data.h r3) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "$filterPresenter");
        if ((r3 instanceof com.yy.hiyo.record.data.b) == false) goto L6;
        com.yy.hiyo.record.record.viewmodel.b r4 = r1.j();
        Intrinsics.e(r4);
        r4.Z();
        return;
    L6:
        if ((r3 instanceof com.yy.hiyo.record.data.f) == false) goto L10;
        com.yy.hiyo.record.record.viewmodel.b r5 = r1.j();
        Intrinsics.e(r5);
        String r6 = ((com.yy.hiyo.record.data.f) r3).c();
        Integer r7 = r2.df().f();
        Intrinsics.e(r7);
        r5.N1(r6, r7.floatValue() / 100.0f);
        return;
    }

    private static final void W(FilterPresenter r1, x r2, Integer r3) {
        Intrinsics.checkNotNullParameter(r1, "$filterPresenter");
        Intrinsics.checkNotNullParameter(r2, "this$0");
        com.yy.hiyo.record.data.h r4 = r1.bf().f();
        if ((r4 instanceof com.yy.hiyo.record.data.f) == false) goto L6;
        com.yy.hiyo.record.record.viewmodel.b r5 = r2.j();
        Intrinsics.e(r5);
        r5.C1(((com.yy.hiyo.record.data.f) r4).c(), r3.intValue() / 100.0f);
        return;
    }

    private static final void X(x r1, Integer r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        if (r2 != null) goto L6;
        return;
    L6:
        if (r2.intValue() != 2) goto L9;
        r1.Y();
        return;
    }

    private final void Y() {
        RecycleImageView r0 = this.k;
        if (r0 == null) goto L7;
        Intrinsics.e(r0);
        if (r0.getVisibility() != 0) goto L7;
        View r1 = View.inflate(d(), R.layout.layout_bubble_text, null);
        BubbleTextView r2 = (BubbleTextView) r1.findViewById(R.id.bubble_tv);
        r2.setText(x0.k(R.string.record_mask_pop_tips));
        r2.setFillColor(com.yy.base.utils.i.e("#FFB717"));
        r2.setCornerRadius(w0.d(3.0f));
        com.yy.weight.bubble.g r3 = new com.yy.weight.bubble.g(r1, r2);
        r3.r(this.k, BubbleStyle.ArrowDirection.Down, w0.d(5.0f));
        r3.k(4000);
        r3.setOnDismissListener(new w(this));
        return;
    L7:
        com.yy.base.logger.m.w("MaskEntryComponent", "maskImage is null or unVisisable", new Object[0]);
    }

    private static final void Z(x r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        l r2 = r1.k();
        Intrinsics.e(r2);
        r2.l4();
    }

    private final void a0(com.yy.hiyo.record.data.h r5, long r6) {
        long r0 = e();
        if (r0 == r6) goto L7;
        com.yy.base.logger.m.l("", "Skip MarkEntry Changed! Except " + r0 + " But " + r6, new Object[0]);
        return;
    L7:
        if ((r5 instanceof com.yy.hiyo.record.data.b) == false) goto L16;
        RecycleImageView r7 = this.k;
        if (r7 == null) goto L11;
        r7.setBackgroundResource(R.drawable.icon_record_mask);
    L11:
        RecycleImageView r8 = this.k;
        if (r8 == null) goto L14;
        r8.setImageDrawable(null);
    L14:
        com.yy.hiyo.record.record.viewmodel.b r9 = j();
        Intrinsics.e(r9);
        r9.ie();
        return;
    L16:
        if ((r5 instanceof com.yy.hiyo.record.data.d) == false) goto L29;
        com.yy.hiyo.record.data.d r10 = (com.yy.hiyo.record.data.d) r5;
        String r1 = r10.e();
        if (r1.length() != 0) goto L20;
        boolean r2 = true;
    L21:
        if (r2 == false) goto L23;
        return;
    L23:
        com.yy.hiyo.videorecord.utils.a r3 = com.yy.hiyo.videorecord.utils.a.a;
        r3.k("mask_add_click", r3.a(r6), String.valueOf(r10.g()));
        com.yy.hiyo.record.record.viewmodel.b r11 = j();
        Intrinsics.e(r11);
        r11.I2(r10.g(), r1);
        RecycleImageView r12 = this.k;
        if (r12 == null) goto L26;
        r12.setBackgroundResource(R.drawable.record_select_expression_bg);
    L26:
        com.yy.base.imageloader.g.K(this.k, r10.f().thumb, 0);
        return;
    L20:
        r2 = false;
        goto L21
    }

    public final void N() {
        com.yy.base.logger.m.l("MaskEntryComponent", "autoPopLyricAndFuntionIcon===", new Object[0]);
        View r0 = this.n;
        if (r0 == null) goto L6;
        r0.performClick();
        return;
    }

    @Override // com.yy.hiyo.record.common.component.k
    public void N9() {
        View r0 = this.l;
        Intrinsics.e(r0);
        r0.setVisibility(0);
        View r1 = this.m;
        Intrinsics.e(r1);
        r1.setVisibility(0);
        if (e() != 8) goto L6;
        View r2 = this.n;
        Intrinsics.e(r2);
        r2.setVisibility(0);
        return;
    }

    @Override // com.yy.hiyo.record.common.component.a
    public void b(long r5) {
        GenericDeclaration r0 = VideoExpressionPresenter.class;
        super.b(r5);
        if (r5 != 4) goto L6;
    L12:
        if (r0 == null) goto L14;
        com.yy.hiyo.mvp.base.h r1 = i();
        Intrinsics.e(r1);
        ExpressionPresenter r2 = (ExpressionPresenter) r1.getPresenter(r0);
        com.yy.hiyo.record.data.h r3 = r2.m792if().f();
        Intrinsics.e(r3);
        a0(r3, r5);
        r2.uf(r5);
    L14:
        L();
        return;
    L6:
        if (r5 != 2) goto L9;
        r0 = PhotoExpressionPresenter.class;
        goto L12
    L9:
        if (r5 == 8) goto L12;
        r0 = null;
        goto L12
    }

    @Override // com.yy.hiyo.record.common.component.a
    @NotNull
    public String f() {
        return "MaskEntryComponent";
    }

    @Override // com.yy.hiyo.record.common.component.a
    public void o() {
        ViewGroup r0 = h();
        Intrinsics.e(r0);
        this.k = (RecycleImageView) r0.findViewById(R.id.mRecordExpression);
        ViewGroup r1 = h();
        Intrinsics.e(r1);
        this.l = r1.findViewById(R.id.layout_mask);
        ViewGroup r2 = h();
        Intrinsics.e(r2);
        this.m = r2.findViewById(R.id.layout_filter);
        ViewGroup r3 = h();
        Intrinsics.e(r3);
        this.n = r3.findViewById(R.id.layout_mtvLyricMode);
        View r4 = this.l;
        if (r4 == null) goto L5;
        r4.setOnClickListener(new m(this));
    L5:
        View r5 = this.m;
        if (r5 == null) goto L8;
        r5.setOnClickListener(new o(this));
    L8:
        View r6 = this.n;
        if (r6 == null) goto L11;
        r6.setOnClickListener(new p(this));
    L11:
        O();
    }

    @Override // com.yy.hiyo.record.common.component.a
    public void p() {
        com.yy.hiyo.mvp.base.h r0 = i();
        Intrinsics.e(r0);
        androidx.lifecycle.t<com.yy.hiyo.record.data.h> r1 = ((VideoExpressionPresenter) r0.getPresenter(VideoExpressionPresenter.class)).m792if();
        com.yy.hiyo.mvp.base.h r2 = i();
        Intrinsics.e(r2);
        r1.j(r2, new q(this));
        com.yy.hiyo.mvp.base.h r3 = i();
        Intrinsics.e(r3);
        androidx.lifecycle.t<com.yy.hiyo.record.data.h> r4 = ((PhotoExpressionPresenter) r3.getPresenter(PhotoExpressionPresenter.class)).m792if();
        com.yy.hiyo.mvp.base.h r5 = i();
        Intrinsics.e(r5);
        r4.j(r5, new r(this));
        com.yy.hiyo.mvp.base.h r6 = i();
        Intrinsics.e(r6);
        final FilterPresenter r7 = (FilterPresenter) r6.getPresenter(FilterPresenter.class);
        r7.rf(e());
        androidx.lifecycle.t<com.yy.hiyo.record.data.h> r8 = r7.bf();
        com.yy.hiyo.mvp.base.h r9 = i();
        Intrinsics.e(r9);
        r8.j(r9, new s(this, r7));
        androidx.lifecycle.t<Integer> r10 = r7.df();
        com.yy.hiyo.mvp.base.h r11 = i();
        Intrinsics.e(r11);
        r10.j(r11, new t(r7, this));
        l r12 = k();
        Intrinsics.e(r12);
        com.yy.appbase.safelivedata.a<Integer> r13 = r12.X1();
        com.yy.hiyo.mvp.base.h r14 = i();
        Intrinsics.e(r14);
        r13.j(r14, new u(this));
    }

    @Override // com.yy.hiyo.record.common.component.a
    public void r() {
        com.yy.base.logger.m.l("MaskEntryComponent", "mask onBgmLoadEnd", new Object[0]);
        View r1 = this.l;
        Intrinsics.e(r1);
        r1.setVisibility(0);
        View r2 = this.m;
        Intrinsics.e(r2);
        r2.setVisibility(0);
        if (e() != 8) goto L6;
        View r3 = this.n;
        Intrinsics.e(r3);
        r3.setVisibility(0);
        return;
    }

    @Override // com.yy.hiyo.record.common.component.a
    public void s() {
        com.yy.base.logger.m.l("MaskEntryComponent", "mask onBgmLoading", new Object[0]);
        View r0 = this.l;
        if (r0 == null) goto L6;
        r0.setVisibility(4);
    L6:
        View r1 = this.m;
        if (r1 == null) goto L10;
        r1.setVisibility(4);
    L10:
        View r2 = this.n;
        if (r2 == null) goto L15;
        r2.setVisibility(4);
        return;
    }

    @Override // com.yy.hiyo.record.common.component.a
    public void t() {
        View r0 = this.l;
        Intrinsics.e(r0);
        r0.setVisibility(0);
        View r1 = this.m;
        Intrinsics.e(r1);
        r1.setVisibility(0);
        if (e() != 8) goto L6;
        View r2 = this.n;
        Intrinsics.e(r2);
        r2.setVisibility(0);
        return;
    }

    @Override // com.yy.hiyo.record.common.component.a
    public void u() {
        View r0 = this.l;
        Intrinsics.e(r0);
        r0.setVisibility(4);
        View r1 = this.m;
        Intrinsics.e(r1);
        r1.setVisibility(4);
        View r2 = this.n;
        Intrinsics.e(r2);
        r2.setVisibility(4);
    }

    @Override // com.yy.hiyo.record.common.component.a
    public void v() {
        View r0 = this.l;
        if (r0 == null) goto L6;
        r0.setVisibility(4);
    L6:
        View r1 = this.m;
        if (r1 == null) goto L10;
        r1.setVisibility(4);
    L10:
        View r2 = this.n;
        if (r2 == null) goto L15;
        r2.setVisibility(4);
        return;
    }

    @Override // com.yy.hiyo.record.common.component.k
    public void ya() {
        View r0 = this.l;
        Intrinsics.e(r0);
        r0.setVisibility(4);
        View r1 = this.m;
        Intrinsics.e(r1);
        r1.setVisibility(4);
        View r2 = this.n;
        Intrinsics.e(r2);
        r2.setVisibility(4);
    }
}
