package com.yy.hiyo.pk.video.business.pkgift;

import android.content.Context;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Shader;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.FontUtils;
import com.yy.framework.core.ui.svga.YYSvgaImageView;
import com.yy.hiyo.pk.base.gift.PkGiftActionType;
import com.yy.hiyo.pk.base.ui.view.AbsPKGiftContainer;
import com.yy.weight.extensions.k;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.show.api.pk.ActionType;
import net.ihago.show.api.pk.GetAnchorEntranceRes;
import net.ihago.show.api.pk.PKAnchorEntranceNotify;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class f extends AbsPKGiftContainer {

    @NotNull
    private final d h;
    private boolean i;

    @NotNull
    private PkDoubleTimeView j;

    @NotNull
    private YYTextView k;

    @NotNull
    private PkDoubleTimeView l;

    @NotNull
    private YYTextView m;

    @NotNull
    private final com.yy.hiyo.pk.databinding.i n;

    public f(@NotNull Context r4, @NotNull d r5) {
        Intrinsics.checkNotNullParameter(r4, "context");
        Intrinsics.checkNotNullParameter(r5, "pkCallback");
        super(r4);
        this.h = r5;
        this.i = true;
        Context r6 = getContext();
        Intrinsics.checkNotNullExpressionValue(r6, "context");
        LayoutInflater r7 = LayoutInflater.from(r6);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r7, "from(context)");     // Catch: Exception -> L5
        com.yy.hiyo.pk.databinding.i r8 = com.yy.hiyo.pk.databinding.i.b(r7, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r8, "bindingInflate(this, Lay…ontainerBinding::inflate)");
        this.n = r8;
        View r9 = r8.getRoot().findViewById(R.id.pk_gift_left_flag);
        Intrinsics.checkNotNullExpressionValue(r9, "binding.root.findViewById(R.id.pk_gift_left_flag)");
        this.j = (PkDoubleTimeView) r9;
        View r10 = r8.getRoot().findViewById(R.id.pkGiftLeftTv);
        Intrinsics.checkNotNullExpressionValue(r10, "binding.root.findViewById(R.id.pkGiftLeftTv)");
        this.k = (YYTextView) r10;
        View r11 = r8.getRoot().findViewById(R.id.pk_gift_right_flag);
        Intrinsics.checkNotNullExpressionValue(r11, "binding.root.findViewById(R.id.pk_gift_right_flag)");
        this.l = (PkDoubleTimeView) r11;
        View r12 = r8.getRoot().findViewById(R.id.pkGiftRightTv);
        Intrinsics.checkNotNullExpressionValue(r12, "binding.root.findViewById(R.id.pkGiftRightTv)");
        this.m = (YYTextView) r12;
        YYTextView r13 = this.k;
        FontUtils.FontType r0 = FontUtils.FontType.HagoNumber;
        r13.setTypeface(FontUtils.b(r0));
        this.m.setTypeface(FontUtils.b(r0));
        r8.g.setCallback(this.h);
        r8.d.setTypeface(FontUtils.b(r0));
        r8.p.setTypeface(FontUtils.b(r0));
        r8.c.setTypeface(FontUtils.b(r0));
        r8.o.setTypeface(FontUtils.b(r0));
        YYTextView r14 = r8.d;
        Intrinsics.checkNotNullExpressionValue(r14, "binding.leftGiftPropActionTv");
        setTextStyle(r14);
        YYTextView r15 = r8.p;
        Intrinsics.checkNotNullExpressionValue(r15, "binding.rightGiftPropActionTv");
        setTextStyle(r15);
        YYTextView r16 = r8.c;
        Intrinsics.checkNotNullExpressionValue(r16, "binding.leftGiftPropActionShadowTv");
        setTextStyle(r16);
        YYTextView r17 = r8.o;
        Intrinsics.checkNotNullExpressionValue(r17, "binding.rightGiftPropActionShadowTv");
        setTextStyle(r17);
        r8.h.setOnClickListener(new e(this));
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r6, e);
        LayoutInflater r18 = LayoutInflater.from(r6);
        Intrinsics.checkNotNullExpressionValue(r18, "from(context)");
        r8 = com.yy.hiyo.pk.databinding.i.b(r18, this);
        goto L7
    }

    public static /* synthetic */ void D3(f r0, View r1) {
        H3(r0, r1);
    }

    private static final void H3(f r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.h.onMuteAudioClick(!r0.i);
    }

    private final void L3() {
        this.l.setVisibility(4);
        this.l.jc();
        this.m.setVisibility(4);
    }

    private final void M3() {
        this.j.setVisibility(4);
        this.j.jc();
        this.k.setVisibility(4);
    }

    private final void R3(long r5, float r7, int r8) {
        PkDoubleTimeView r0 = this.l;
        r0.setVisibility(0);
        r0.lc(r5 * ((long) 1000), r8);
        if (r8 != ActionType.ACTION_TYPE_BONUS.getValue()) goto L6;
        int r6 = (int) (r7 * 100);
        YYTextView r9 = this.m;
        StringBuilder r10 = new StringBuilder();
        r10.append('+');
        r10.append(r6);
        r10.append('%');
        r9.setText(r10.toString());
        this.m.setVisibility(0);
        return;
    }

    private final void S3(long r4, float r6, int r7) {
        this.j.lc(r4 * ((long) 1000), r7);
        ActionType r5 = ActionType.ACTION_TYPE_BONUS;
        if (r7 != r5.getValue()) goto L6;
        int r8 = (int) (r6 * 100);
        YYTextView r9 = this.k;
        StringBuilder r0 = new StringBuilder();
        r0.append('+');
        r0.append(r8);
        r0.append('%');
        r9.setText(r0.toString());
    L6:
        if (this.j.getVisibility() == 0) goto L11;
        this.k.setVisibility(0);
        this.j.setVisibility(0);
        if (r7 != r5.getValue()) goto L12;
        this.k.setVisibility(0);
        this.h.onDoubleTimeShow();
        return;
    L12:
        return;
    }

    private final void T3() {
        if (this.n.f.m() == false) goto L6;
        this.n.f.I();
        return;
    }

    private final void V3() {
        if (this.n.i.m() == false) goto L5;
        this.n.i.I();
    L5:
        this.n.i.setVisibility(4);
        T3();
    }

    private final void W3() {
        if (this.n.l.m() == false) goto L5;
        this.n.l.I();
    L5:
        this.n.l.setVisibility(4);
    }

    private final void setTextStyle(YYTextView r10) {
        r10.getPaint().setShader(new LinearGradient(0.0f, 0.0f, 0.0f, r10.getLineHeight(), Color.parseColor("#ed0f00"), Color.parseColor("#e7a300"), Shader.TileMode.CLAMP));
    }

    public void J3() {
        setCurLeftGiftType(PkGiftActionType.ACTION_TYPE_NONE.getValue());
        M3();
        V3();
        this.n.d.clearAnimation();
        this.n.c.clearAnimation();
    }

    public void K3() {
        setCurRightGiftType(PkGiftActionType.ACTION_TYPE_NONE.getValue());
        L3();
        W3();
        this.n.p.clearAnimation();
        this.n.o.clearAnimation();
    }

    public void N3(boolean r8, @NotNull Function0<Unit> r9) {
        Intrinsics.checkNotNullParameter(r9, "callback");
        if (r8 == false) goto L10;
        if (com.yy.base.g.e <= 2) goto L7;
        com.yy.hiyo.dyres.inner.d r10 = com.yy.hiyo.pk.base.a.n;
    L8:
        com.yy.hiyo.dyres.inner.d r4 = r10;
        YYSvgaImageView r2 = this.n.i;
        Intrinsics.checkNotNullExpressionValue(r2, "binding.pkGiftLeftBgSvga");
        YYSvgaImageView r3 = this.n.f;
        Intrinsics.checkNotNullExpressionValue(r3, "binding.leftGiftSvga");
        Intrinsics.checkNotNullExpressionValue(r4, "bgResource");
        com.yy.hiyo.dyres.inner.d r5 = com.yy.hiyo.pk.base.a.k;
        Intrinsics.checkNotNullExpressionValue(r5, "pk_add_gift");
        super.u3(r2, r3, r4, r5, r9);
        return;
    L7:
        r10 = com.yy.hiyo.pk.base.a.d;
        goto L8
    L10:
        if (com.yy.base.g.e <= 2) goto L12;
        com.yy.hiyo.dyres.inner.d r11 = com.yy.hiyo.pk.base.a.o;
    L13:
        YYSvgaImageView r12 = this.n.l;
        Intrinsics.checkNotNullExpressionValue(r12, "binding.pkGiftRightBgSvga");
        Intrinsics.checkNotNullExpressionValue(r11, "bgResource");
        super.w3(r12, r11);
        return;
    L12:
        r11 = com.yy.hiyo.pk.base.a.e;
        goto L13
    }

    public void O3(boolean r9, @NotNull Function0<Unit> r10) {
        Intrinsics.checkNotNullParameter(r10, "callback");
        com.yy.hiyo.pk.databinding.i r0 = this.n;
        if (r9 == false) goto L5;
        YYSvgaImageView r1 = r0.i;
    L6:
        YYSvgaImageView r2 = r1;
        Intrinsics.checkNotNullExpressionValue(r2, "if (isOwnerRoom) {\n     …GiftRightBgSvga\n        }");
        com.yy.hiyo.pk.databinding.i r3 = this.n;
        if (r9 == false) goto L9;
        YYSvgaImageView r4 = r3.f;
    L10:
        YYSvgaImageView r5 = r4;
        Intrinsics.checkNotNullExpressionValue(r5, "if (isOwnerRoom) {\n     …g.rightGiftSvga\n        }");
        com.yy.hiyo.dyres.inner.d r6 = com.yy.hiyo.pk.base.a.k;
        Intrinsics.checkNotNullExpressionValue(r6, "pk_add_gift");
        super.t3(r2, r5, r6, R.drawable.icon_videopk_gift_freeze, r9, r10);
        return;
    L9:
        r4 = r3.q;
        goto L10
    L5:
        r1 = r0.l;
        goto L6
    }

    public void P3(boolean r11, float r12) {
        com.yy.hiyo.pk.databinding.i r0 = this.n;
        if (r11 == false) goto L5;
        YYSvgaImageView r1 = r0.i;
    L6:
        YYSvgaImageView r5 = r1;
        Intrinsics.checkNotNullExpressionValue(r5, "if (isOwnerRoom) {\n     …GiftRightBgSvga\n        }");
        com.yy.hiyo.pk.databinding.i r2 = this.n;
        if (r11 == false) goto L9;
        YYSvgaImageView r3 = r2.f;
    L10:
        YYSvgaImageView r6 = r3;
        Intrinsics.checkNotNullExpressionValue(r6, "if (isOwnerRoom) {\n     …g.rightGiftSvga\n        }");
        com.yy.hiyo.pk.databinding.i r4 = this.n;
        if (r11 == false) goto L13;
        YYTextView r7 = r4.d;
    L14:
        YYTextView r8 = r7;
        Intrinsics.checkNotNullExpressionValue(r8, "if (isOwnerRoom) {\n     …iftPropActionTv\n        }");
        com.yy.hiyo.pk.databinding.i r9 = this.n;
        if (r11 == false) goto L17;
        YYTextView r10 = r9.c;
    L18:
        YYTextView r13 = r10;
        Intrinsics.checkNotNullExpressionValue(r13, "if (isOwnerRoom) {\n     …pActionShadowTv\n        }");
        com.yy.hiyo.dyres.inner.d r14 = com.yy.hiyo.pk.base.a.k;
        Intrinsics.checkNotNullExpressionValue(r14, "pk_add_gift");
        super.v3(r11, r12, R.drawable.icon_videopk_gift_reduce, r5, r6, r14, r8, r13);
        return;
    L17:
        r10 = r9.o;
        goto L18
    L13:
        r7 = r4.p;
        goto L14
    L9:
        r3 = r2.q;
        goto L10
    L5:
        r1 = r0.l;
        goto L6
    }

    public void Q3(boolean r9, @NotNull Function0<Unit> r10) {
        Intrinsics.checkNotNullParameter(r10, "callback");
        com.yy.hiyo.pk.databinding.i r0 = this.n;
        if (r9 == false) goto L5;
        YYSvgaImageView r1 = r0.f;
    L6:
        YYSvgaImageView r3 = r1;
        Intrinsics.checkNotNullExpressionValue(r3, "if (isOwnerRoom) {\n     …g.rightGiftSvga\n        }");
        com.yy.hiyo.pk.databinding.i r2 = this.n;
        if (r9 == false) goto L9;
        YYSvgaImageView r4 = r2.i;
    L10:
        YYSvgaImageView r5 = r4;
        Intrinsics.checkNotNullExpressionValue(r5, "if (isOwnerRoom) {\n     …GiftRightBgSvga\n        }");
        com.yy.hiyo.dyres.inner.d r6 = com.yy.hiyo.pk.base.a.k;
        Intrinsics.checkNotNullExpressionValue(r6, "pk_add_gift");
        super.y3(r5, r3, r6, R.drawable.icon_videopk_gift_thaw, r9, r10);
        return;
    L9:
        r4 = r2.l;
        goto L10
    L5:
        r1 = r0.q;
        goto L6
    }

    public final void X3(@NotNull PKAnchorEntranceNotify r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
        this.n.g.C3(r2);
    }

    public void Y3(@NotNull com.yy.hiyo.pk.base.gift.a r9, @NotNull Function0<Unit> r10) {
        Intrinsics.checkNotNullParameter(r9, "propAction");
        Intrinsics.checkNotNullParameter(r10, "callback");
        int r0 = r9.d();
        PkGiftActionType r1 = PkGiftActionType.ACTION_TYPE_BONUS;
        if (r0 == r1.getValue()) goto L5;
        PkGiftActionType r2 = PkGiftActionType.ACTION_TYPE_FREEZE;
        if (r0 != r2.getValue()) goto L33;
        if (r9.c() > 0) goto L22;
        r10.invoke();
        K3();
    L42:
        setCurRightGiftType(r9.d());
        return;
    L22:
        if (getCurRightGiftType() != r2.getValue()) goto L24;
    L26:
        R3(r9.c(), r9.e(), r9.d());
        if (getCurRightGiftType() != r9.d()) goto L30;
        r10.invoke();
        return;
    L30:
        O3(false, r10);
        goto L42
    L24:
        if (getCurRightGiftType() == PkGiftActionType.ACTION_TYPE_NONE.getValue()) goto L26;
        L3();
        goto L26
    L33:
        if (r0 != PkGiftActionType.ACTION_TYPE_THAW.getValue()) goto L40;
        if (getCurRightGiftType() != r9.d()) goto L38;
        r10.invoke();
        return;
    L38:
        Q3(false, r10);
        goto L42
    L40:
        if (r0 != PkGiftActionType.ACTION_TYPE_REDUCTION.getValue()) goto L42;
        L3();
        P3(false, r9.e());
        goto L42
    L5:
        if (r9.c() > 0) goto L7;
        K3();
    L16:
        r10.invoke();
        goto L42
    L7:
        if (getCurRightGiftType() != r1.getValue()) goto L9;
    L11:
        R3(r9.c(), r9.e(), r9.d());
        if (getCurRightGiftType() != r9.d()) goto L14;
        return;
    L14:
        N3(false, r10);
        goto L16
    L9:
        if (getCurRightGiftType() == PkGiftActionType.ACTION_TYPE_NONE.getValue()) goto L11;
        L3();
        goto L11
    }

    public void a4(@NotNull com.yy.hiyo.pk.base.gift.a r9, @NotNull Function0<Unit> r10) {
        Intrinsics.checkNotNullParameter(r9, "propAction");
        Intrinsics.checkNotNullParameter(r10, "callback");
        int r0 = r9.d();
        PkGiftActionType r1 = PkGiftActionType.ACTION_TYPE_BONUS;
        if (r0 == r1.getValue()) goto L5;
        PkGiftActionType r2 = PkGiftActionType.ACTION_TYPE_FREEZE;
        if (r0 != r2.getValue()) goto L32;
        if (r9.c() > 0) goto L22;
    L16:
        J3();
        r10.invoke();
    L41:
        setCurLeftGiftType(r9.d());
        return;
    L22:
        if (getCurLeftGiftType() != r2.getValue()) goto L24;
    L26:
        S3(r9.c(), r9.e(), r9.d());
        if (getCurLeftGiftType() != r9.d()) goto L30;
        r10.invoke();
        return;
    L30:
        O3(true, r10);
        goto L41
    L24:
        if (getCurLeftGiftType() == PkGiftActionType.ACTION_TYPE_NONE.getValue()) goto L26;
        M3();
        goto L26
    L32:
        if (r0 != PkGiftActionType.ACTION_TYPE_THAW.getValue()) goto L39;
        if (getCurLeftGiftType() != r9.d()) goto L37;
        r10.invoke();
        return;
    L37:
        Q3(true, r10);
        goto L41
    L39:
        if (r0 != PkGiftActionType.ACTION_TYPE_REDUCTION.getValue()) goto L41;
        M3();
        P3(true, r9.e());
        goto L41
    L5:
        if (r9.c() <= 0) goto L16;
        if (getCurLeftGiftType() != r1.getValue()) goto L9;
    L11:
        S3(r9.c(), r9.e(), r9.d());
        if (getCurLeftGiftType() != r9.d()) goto L15;
        r10.invoke();
        return;
    L15:
        N3(true, r10);
        goto L41
    L9:
        if (getCurLeftGiftType() == PkGiftActionType.ACTION_TYPE_NONE.getValue()) goto L11;
        M3();
        goto L11
    }

    public final void c4(boolean r6) {
        YYImageView r0 = this.n.h;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.pkAudioMuteIv");
        if (r0.getVisibility() != 0) goto L5;
        boolean r1 = true;
    L6:
        if (r6 != r1) goto L8;
        return;
    L8:
        PkDoubleTimeView r2 = this.j;
        if (r2.getParent() != null) goto L11;
    L19:
        YYTextView r3 = this.k;
        if (r3.getParent() != null) goto L22;
    L30:
        PkDoubleTimeView r4 = this.l;
        if (r4.getParent() != null) goto L33;
    L41:
        YYTextView r5 = this.m;
        if (r5.getParent() != null) goto L44;
    L52:
        if (r6 == false) goto L54;
        YYImageView r7 = this.n.h;
        Intrinsics.checkNotNullExpressionValue(r7, "binding.pkAudioMuteIv");
        k.Y(r7);
        this.n.j.addView(this.j);
        this.n.j.addView(this.k);
        this.n.m.addView(this.l);
        YYLinearLayout r8 = this.n.m;
    L55:
        r8.addView(this.m);
        return;
    L54:
        YYImageView r9 = this.n.h;
        Intrinsics.checkNotNullExpressionValue(r9, "binding.pkAudioMuteIv");
        k.E(r9);
        this.n.k.addView(this.j);
        this.n.k.addView(this.k);
        this.n.n.addView(this.l);
        r8 = this.n.n;
        goto L55
    L44:
        if ((r5.getParent() instanceof ViewGroup) == false) goto L52;
        ViewParent r10 = r5.getParent();     // Catch: Exception -> L47
        Intrinsics.f(r10, "null cannot be cast to non-null type android.view.ViewGroup");     // Catch: Exception -> L47
        ((ViewGroup) r10).removeView(r5);     // Catch: Exception -> L47
    L47:
        e = move-exception;
        m.e("removeSelfFromParent", e);
        if (com.yy.base.g.f == false) goto L52;
        throw e;
    L33:
        if ((r4.getParent() instanceof ViewGroup) == false) goto L41;
        ViewParent r11 = r4.getParent();     // Catch: Exception -> L36
        Intrinsics.f(r11, "null cannot be cast to non-null type android.view.ViewGroup");     // Catch: Exception -> L36
        ((ViewGroup) r11).removeView(r4);     // Catch: Exception -> L36
    L36:
        e = move-exception;
        m.e("removeSelfFromParent", e);
        if (com.yy.base.g.f == false) goto L41;
        throw e;
    L22:
        if ((r3.getParent() instanceof ViewGroup) == false) goto L30;
        ViewParent r12 = r3.getParent();     // Catch: Exception -> L25
        Intrinsics.f(r12, "null cannot be cast to non-null type android.view.ViewGroup");     // Catch: Exception -> L25
        ((ViewGroup) r12).removeView(r3);     // Catch: Exception -> L25
    L25:
        e = move-exception;
        m.e("removeSelfFromParent", e);
        if (com.yy.base.g.f == false) goto L30;
        throw e;
    L11:
        if ((r2.getParent() instanceof ViewGroup) == false) goto L19;
        ViewParent r13 = r2.getParent();     // Catch: Exception -> L14
        Intrinsics.f(r13, "null cannot be cast to non-null type android.view.ViewGroup");     // Catch: Exception -> L14
        ((ViewGroup) r13).removeView(r2);     // Catch: Exception -> L14
    L14:
        e = move-exception;
        m.e("removeSelfFromParent", e);
        if (com.yy.base.g.f == false) goto L19;
        throw e;
    L5:
        r1 = false;
        goto L6
    }

    public void destroy() {
        W3();
        V3();
        T3();
    }

    @NotNull
    public final d getPkCallback() {
        return this.h;
    }

    @Override // com.yy.hiyo.pk.base.ui.view.AbsPKGiftContainer, com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void setAudioMuteUi(boolean r2) {
        this.i = r2;
        if (r2 == false) goto L5;
        YYImageView r3 = this.n.h;
        int r0 = R.drawable.icon_pk_audio_mute;
    L6:
        r3.setImageResource(r0);
        return;
    L5:
        r3 = this.n.h;
        r0 = R.drawable.icon_pk_audio_muted;
        goto L6
    }

    public final void setAudioMuteVisible(boolean r2) {
        if (r2 == false) goto L5;
        YYImageView r3 = this.n.h;
        Intrinsics.checkNotNullExpressionValue(r3, "binding.pkAudioMuteIv");
        k.Y(r3);
        return;
    L5:
        YYImageView r4 = this.n.h;
        Intrinsics.checkNotNullExpressionValue(r4, "binding.pkAudioMuteIv");
        k.E(r4);
    }

    public final void setData(@NotNull GetAnchorEntranceRes r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
        this.n.g.setPkAnchor(r2);
    }
}
