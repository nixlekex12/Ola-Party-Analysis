package com.yy.hiyo.teamup.activityentrance;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.graphics.Paint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.google.android.material.shape.MaterialShapeDrawable;
import com.google.android.material.shape.RoundedCornerTreatment;
import com.google.android.material.shape.ShapeAppearanceModel;
import com.live.party.R;
import com.opensource.svgaplayer.SVGAImageView;
import com.opensource.svgaplayer.z;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.appbase.unifyconfig.config.wd;
import com.yy.base.g;
import com.yy.base.memoryrecycle.views.YYRelativeLayout;
import com.yy.base.memoryrecycle.views.e;
import com.yy.base.utils.w0;
import com.yy.framework.core.ui.svga.i;
import com.yy.hiyo.dyres.api.DyResLoader;
import com.yy.hiyo.dyres.inner.d;
import kotlin.LazyThreadSafetyMode;
import kotlin.j;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.k;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class TeamUpWelfareCenterEntranceView extends YYRelativeLayout implements com.yy.hiyo.teamup.list.base.a.InterfaceC2350a {

    @NotNull
    private final j a;

    @NotNull
    private final j b;
    private boolean c;
    private boolean d;
    private boolean f;

    @Nullable
    private final String g;
    private final int h;
    private final int i;

    @Nullable
    private final String j;

    public static final class a implements com.yy.framework.core.ui.svga.a {
        final /* synthetic */ TeamUpWelfareCenterEntranceView a;

        a(TeamUpWelfareCenterEntranceView r1) {
            this.a = r1;
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFailed(@Nullable Exception r2) {
            SVGAImageView r3 = TeamUpWelfareCenterEntranceView.S(this.a);
            if (r3 == null) goto L6;
            TeamUpWelfareCenterEntranceView.U(this.a, r3);
            return;
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFinished(@Nullable z r2) {
            TeamUpWelfareCenterEntranceView.V(this.a, true);
            TeamUpWelfareCenterEntranceView.W(this.a, true);
            if (TeamUpWelfareCenterEntranceView.T(this.a) == false) goto L5;
            TeamUpWelfareCenterEntranceView.S(this.a).A();
            return;
        L5:
            this.a.b0();
        }
    }

    public static final class b implements com.yy.framework.core.ui.svga.a {
        final /* synthetic */ TeamUpWelfareCenterEntranceView a;
        final /* synthetic */ SVGAImageView b;

        b(TeamUpWelfareCenterEntranceView r1, SVGAImageView r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFailed(@NotNull Exception r2) {
            Intrinsics.checkNotNullParameter(r2, "e");
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFinished(@NotNull z r2) {
            Intrinsics.checkNotNullParameter(r2, "svgaVideoEntity");
            TeamUpWelfareCenterEntranceView.V(this.a, true);
            TeamUpWelfareCenterEntranceView.W(this.a, true);
            if (TeamUpWelfareCenterEntranceView.T(this.a) == false) goto L5;
            this.b.A();
            return;
        L5:
            this.a.b0();
        }
    }

    public TeamUpWelfareCenterEntranceView(@Nullable Context r9, @Nullable AttributeSet r10) {
        super(r9, r10);
        LazyThreadSafetyMode r11 = LazyThreadSafetyMode.NONE;
        this.a = k.a(r11, new TeamUpWelfareCenterEntranceView$tvIcon$2(this));
        this.b = k.a(r11, new TeamUpWelfareCenterEntranceView$tvTitle$2(this));
        UnifyConfig r12 = UnifyConfig.INSTANCE;
        BssCode r13 = BssCode.WELFARE_CENTER_CONFIG;
        wd r0 = (wd) r12.getConfigDataBySpecifiedType(r13);
        String r1 = null;
        if (r0 == null) goto L5;
        String r2 = r0.b();
    L6:
        this.g = r2;
        wd r3 = (wd) r12.getConfigDataBySpecifiedType(r13);
        if (r3 == null) goto L9;
        int r4 = r3.a();
    L10:
        this.h = r4;
        wd r5 = (wd) r12.getConfigDataBySpecifiedType(r13);
        if (r5 == null) goto L13;
        int r6 = r5.d();
    L14:
        this.i = r6;
        wd r14 = (wd) r12.getConfigDataBySpecifiedType(r13);
        if (r14 == null) goto L17;
        r1 = r14.c();
    L17:
        this.j = r1;
        View.inflate(getContext(), R.layout.mlbb_welfare_center_entrance_view, this);
        TextView r15 = (TextView) findViewById(R.id.tvTitle);
        MaterialShapeDrawable r16 = new MaterialShapeDrawable();
        r16.setShapeAppearanceModel(ShapeAppearanceModel.builder().setAllCorners(new RoundedCornerTreatment()).setAllCornerSizes(w0.d(50)).build());
        if (r4 != (-1)) goto L20;
        r4 = Color.parseColor("#FFEBED");
    L20:
        r16.setTint(r4);
        r16.setPaintStyle(Paint.Style.FILL_AND_STROKE);
        r16.setStrokeWidth(w0.d((float) 0.5d));
        r16.setStrokeColor(ContextCompat.getColorStateList(g.b, R.color.white));
        r16.setStrokeColor(ColorStateList.valueOf(Color.parseColor("#08000000")));
        r15.setBackground(r16);
        if (r6 != (-1)) goto L23;
        r6 = Color.parseColor("#F43A3A");
    L23:
        r15.setTextColor(r6);
        String r17 = CommonExtensionsKt.h(r1);
        if (r17 == null) goto L27;
        r15.setText(r17);
        return;
    L27:
        return;
    L13:
        r6 = Color.parseColor("#F43A3A");
        goto L14
    L9:
        r4 = Color.parseColor("#FFEBED");
        goto L10
    L5:
        r2 = null;
        goto L6
    }

    public TeamUpWelfareCenterEntranceView(@Nullable Context r8, @Nullable AttributeSet r9, int r10) {
        super(r8, r9, r10);
        LazyThreadSafetyMode r11 = LazyThreadSafetyMode.NONE;
        this.a = k.a(r11, new TeamUpWelfareCenterEntranceView$tvIcon$2(this));
        this.b = k.a(r11, new TeamUpWelfareCenterEntranceView$tvTitle$2(this));
        UnifyConfig r12 = UnifyConfig.INSTANCE;
        BssCode r13 = BssCode.WELFARE_CENTER_CONFIG;
        wd r14 = (wd) r12.getConfigDataBySpecifiedType(r13);
        String r0 = null;
        if (r14 == null) goto L5;
        String r15 = r14.b();
    L6:
        this.g = r15;
        wd r16 = (wd) r12.getConfigDataBySpecifiedType(r13);
        if (r16 == null) goto L9;
        int r17 = r16.a();
    L10:
        this.h = r17;
        wd r2 = (wd) r12.getConfigDataBySpecifiedType(r13);
        if (r2 == null) goto L13;
        int r3 = r2.d();
    L14:
        this.i = r3;
        wd r18 = (wd) r12.getConfigDataBySpecifiedType(r13);
        if (r18 == null) goto L17;
        r0 = r18.c();
    L17:
        this.j = r0;
        View.inflate(getContext(), R.layout.mlbb_welfare_center_entrance_view, this);
        TextView r19 = (TextView) findViewById(R.id.tvTitle);
        MaterialShapeDrawable r20 = new MaterialShapeDrawable();
        r20.setShapeAppearanceModel(ShapeAppearanceModel.builder().setAllCorners(new RoundedCornerTreatment()).setAllCornerSizes(w0.d(50)).build());
        if (r17 != (-1)) goto L20;
        r17 = Color.parseColor("#FFEBED");
    L20:
        r20.setTint(r17);
        r20.setPaintStyle(Paint.Style.FILL_AND_STROKE);
        r20.setStrokeWidth(w0.d((float) 0.5d));
        r20.setStrokeColor(ContextCompat.getColorStateList(g.b, R.color.white));
        r20.setStrokeColor(ColorStateList.valueOf(Color.parseColor("#08000000")));
        r19.setBackground(r20);
        if (r3 != (-1)) goto L23;
        r3 = Color.parseColor("#F43A3A");
    L23:
        r19.setTextColor(r3);
        String r21 = CommonExtensionsKt.h(r0);
        if (r21 == null) goto L27;
        r19.setText(r21);
        return;
    L27:
        return;
    L13:
        r3 = Color.parseColor("#F43A3A");
        goto L14
    L9:
        r17 = Color.parseColor("#FFEBED");
        goto L10
    L5:
        r15 = null;
        goto L6
    }

    public static final /* synthetic */ SVGAImageView S(TeamUpWelfareCenterEntranceView r0) {
        return r0.getTvIcon();
    }

    public static final /* synthetic */ boolean T(TeamUpWelfareCenterEntranceView r0) {
        return r0.d;
    }

    public static final /* synthetic */ void U(TeamUpWelfareCenterEntranceView r0, SVGAImageView r1) {
        r0.Z(r1);
    }

    public static final /* synthetic */ void V(TeamUpWelfareCenterEntranceView r0, boolean r1) {
        r0.c = r1;
    }

    public static final /* synthetic */ void W(TeamUpWelfareCenterEntranceView r0, boolean r1) {
        r0.f = r1;
    }

    private final void X() {
        if (this.f == false) goto L6;
        return;
    L6:
        if (TextUtils.isEmpty(this.g) == true) goto L8;
        getTvIcon().setFillMode(SVGAImageView.FillMode.Forward);
        i.l(getTvIcon(), this.g, new a(this));
        return;
    L8:
        SVGAImageView r0 = getTvIcon();
        Intrinsics.checkNotNullExpressionValue(r0, "tvIcon");
        Z(r0);
    }

    private final void Z(SVGAImageView r4) {
        DyResLoader r0 = DyResLoader.a;
        d r1 = com.yy.hiyo.teamup.list.a.b;
        Intrinsics.checkNotNullExpressionValue(r1, "welfare_center_entrance");
        r0.k(r4, r1, new b(this, r4));
    }

    private final SVGAImageView getTvIcon() {
        return (SVGAImageView) this.a.getValue();
    }

    private final TextView getTvTitle() {
        return (TextView) this.b.getValue();
    }

    public void Y() {
        TextView r0 = getTvTitle();
        Intrinsics.checkNotNullExpressionValue(r0, "tvTitle");
        com.yy.weight.extensions.k.J(r0);
        SVGAImageView r1 = getTvIcon();
        Intrinsics.checkNotNullExpressionValue(r1, "tvIcon");
        com.yy.weight.extensions.k.J(r1);
    }

    public final void b0() {
        X();
        getTvIcon().H(1.0d, false);
    }

    public void c0() {
        TextView r0 = getTvTitle();
        Intrinsics.checkNotNullExpressionValue(r0, "tvTitle");
        com.yy.weight.extensions.k.Y(r0);
        SVGAImageView r1 = getTvIcon();
        Intrinsics.checkNotNullExpressionValue(r1, "tvIcon");
        com.yy.weight.extensions.k.Y(r1);
    }

    public final void d0() {
        X();
        this.d = true;
        if (this.c == false) goto L5;
        getTvIcon().A();
        return;
    L5:
        b0();
    }

    @SuppressLint({"WrongViewCast"})
    @NotNull
    public final View getEntranceView() {
        View r0 = findViewById(R.id.clickLayout);
        Intrinsics.checkNotNullExpressionValue(r0, "findViewById<View>(R.id.clickLayout)");
        return r0;
    }

    @Override // com.yy.base.memoryrecycle.views.YYRelativeLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    @Override // com.yy.base.memoryrecycle.views.YYRelativeLayout, android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        com.yy.hiyo.teamup.activityentrance.b.a.h(this);
    }

    @Override // com.yy.base.memoryrecycle.views.YYRelativeLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        com.yy.hiyo.teamup.activityentrance.b.a.i(this);
    }
}
