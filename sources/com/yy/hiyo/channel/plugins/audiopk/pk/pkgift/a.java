package com.yy.hiyo.channel.plugins.audiopk.pk.pkgift;

import android.content.Context;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Shader;
import android.view.LayoutInflater;
import com.live.party.R;
import com.yy.base.g;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.framework.core.ui.svga.YYSvgaImageView;
import com.yy.hiyo.channel.plugins.audiopk.databinding.p;
import com.yy.hiyo.pk.base.gift.PkGiftActionType;
import com.yy.hiyo.pk.base.ui.view.AbsPKGiftContainer;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.channel.srv.roompk.TeamTheme;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class a extends AbsPKGiftContainer {

    @NotNull
    private final f h;

    @NotNull
    private final p i;

    @Nullable
    private com.yy.hiyo.channel.plugins.audiopk.widget.theme.a j;
    private int k;

    @NotNull
    private com.yy.hiyo.dyres.inner.d l;

    @NotNull
    private com.yy.hiyo.dyres.inner.d m;

    /* JADX INFO: renamed from: com.yy.hiyo.channel.plugins.audiopk.pk.pkgift.a$a, reason: collision with other inner class name */
    public static final class C1548a implements com.yy.hiyo.channel.plugins.audiopk.widget.theme.f {
        final /* synthetic */ a a;

        C1548a(a r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.plugins.audiopk.widget.theme.f
        public void a(int r3, boolean r4, @Nullable com.yy.hiyo.dyres.inner.d r5, @Nullable Integer r6) {
            if (r3 != a.H3(this.a)) goto L5;
            return;
        L5:
            a.J3(this.a, r3);
            if (r3 != TeamTheme.TEAM_THEME_ICE.getValue()) goto L10;
            a r7 = this.a;
            com.yy.hiyo.dyres.inner.d r8 = com.yy.hiyo.pk.base.a.n;
            Intrinsics.checkNotNullExpressionValue(r8, "pk_progress_bg_blue");
            com.yy.hiyo.dyres.inner.d r1 = com.yy.hiyo.pk.base.a.d;
            Intrinsics.checkNotNullExpressionValue(r1, "low_pk_progress_bg_blue");
            a.K3(r7, a.D3(r7, r8, r1));
            a r9 = this.a;
            com.yy.hiyo.dyres.inner.d r10 = com.yy.hiyo.pk.base.a.o;
            Intrinsics.checkNotNullExpressionValue(r10, "pk_progress_bg_red");
            com.yy.hiyo.dyres.inner.d r11 = com.yy.hiyo.pk.base.a.e;
            Intrinsics.checkNotNullExpressionValue(r11, "low_pk_progress_bg_red");
            com.yy.hiyo.dyres.inner.d r12 = a.D3(r9, r10, r11);
        L8:
            a.L3(r9, r12);
            return;
        L10:
            if (r3 != TeamTheme.TEAM_THEME_FIRE.getValue()) goto L13;
            a r13 = this.a;
            com.yy.hiyo.dyres.inner.d r14 = com.yy.hiyo.pk.base.a.o;
            Intrinsics.checkNotNullExpressionValue(r14, "pk_progress_bg_red");
            com.yy.hiyo.dyres.inner.d r15 = com.yy.hiyo.pk.base.a.e;
            Intrinsics.checkNotNullExpressionValue(r15, "low_pk_progress_bg_red");
            a.K3(r13, a.D3(r13, r14, r15));
            r9 = this.a;
            com.yy.hiyo.dyres.inner.d r16 = com.yy.hiyo.pk.base.a.n;
            Intrinsics.checkNotNullExpressionValue(r16, "pk_progress_bg_blue");
            com.yy.hiyo.dyres.inner.d r17 = com.yy.hiyo.pk.base.a.d;
            Intrinsics.checkNotNullExpressionValue(r17, "low_pk_progress_bg_blue");
            r12 = a.D3(r9, r16, r17);
            goto L8
        }
    }

    public a(@NotNull Context r5, @NotNull f r6) {
        Intrinsics.checkNotNullParameter(r5, "context");
        Intrinsics.checkNotNullParameter(r6, "onGiftAnimFinishCallback");
        super(r5);
        this.h = r6;
        Context r7 = getContext();
        Intrinsics.checkNotNullExpressionValue(r7, "context");
        LayoutInflater r8 = LayoutInflater.from(r7);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r8, "from(context)");     // Catch: Exception -> L5
        p r9 = p.b(r8, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r9, "bindingInflate(this, Lay…atBgSvgaBinding::inflate)");
        this.i = r9;
        this.k = TeamTheme.TEAM_THEME_NONE.getValue();
        com.yy.hiyo.dyres.inner.d r10 = com.yy.hiyo.pk.base.a.n;
        Intrinsics.checkNotNullExpressionValue(r10, "pk_progress_bg_blue");
        this.l = r10;
        com.yy.hiyo.dyres.inner.d r1 = com.yy.hiyo.pk.base.a.o;
        Intrinsics.checkNotNullExpressionValue(r1, "pk_progress_bg_red");
        this.m = r1;
        Intrinsics.checkNotNullExpressionValue(r10, "pk_progress_bg_blue");
        com.yy.hiyo.dyres.inner.d r0 = com.yy.hiyo.pk.base.a.d;
        Intrinsics.checkNotNullExpressionValue(r0, "low_pk_progress_bg_blue");
        this.l = M3(r10, r0);
        Intrinsics.checkNotNullExpressionValue(r1, "pk_progress_bg_red");
        com.yy.hiyo.dyres.inner.d r11 = com.yy.hiyo.pk.base.a.e;
        Intrinsics.checkNotNullExpressionValue(r11, "low_pk_progress_bg_red");
        this.m = M3(r1, r11);
        YYTextView r12 = r9.c;
        Intrinsics.checkNotNullExpressionValue(r12, "binding.leftGiftPropActionTv");
        setTextStyle(r12);
        YYTextView r13 = r9.j;
        Intrinsics.checkNotNullExpressionValue(r13, "binding.rightGiftPropActionTv");
        setTextStyle(r13);
        YYTextView r14 = r9.b;
        Intrinsics.checkNotNullExpressionValue(r14, "binding.leftGiftPropActionShadowTv");
        setTextStyle(r14);
        YYTextView r15 = r9.i;
        Intrinsics.checkNotNullExpressionValue(r15, "binding.rightGiftPropActionShadowTv");
        setTextStyle(r15);
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r7, e);
        LayoutInflater r16 = LayoutInflater.from(r7);
        Intrinsics.checkNotNullExpressionValue(r16, "from(context)");
        r9 = p.b(r16, this);
        goto L7
    }

    public static final /* synthetic */ com.yy.hiyo.dyres.inner.d D3(a r0, com.yy.hiyo.dyres.inner.d r1, com.yy.hiyo.dyres.inner.d r2) {
        return r0.M3(r1, r2);
    }

    public static final /* synthetic */ int H3(a r0) {
        return r0.k;
    }

    public static final /* synthetic */ void J3(a r0, int r1) {
        r0.k = r1;
    }

    public static final /* synthetic */ void K3(a r0, com.yy.hiyo.dyres.inner.d r1) {
        r0.l = r1;
    }

    public static final /* synthetic */ void L3(a r0, com.yy.hiyo.dyres.inner.d r1) {
        r0.m = r1;
    }

    private final com.yy.hiyo.dyres.inner.d M3(com.yy.hiyo.dyres.inner.d r3, com.yy.hiyo.dyres.inner.d r4) {
        if (g.e < 2) goto L6;
        return r3;
    L6:
        return r4;
    }

    private final void T3() {
        if (this.i.d.m() == false) goto L6;
        this.i.d.I();
        return;
    }

    private final void V3() {
        if (this.i.g.m() == false) goto L5;
        this.i.g.I();
    L5:
        this.i.g.setVisibility(4);
        T3();
    }

    private final void W3() {
        if (this.i.h.m() == false) goto L5;
        this.i.h.I();
    L5:
        this.i.h.setVisibility(4);
    }

    private final void setTextStyle(YYTextView r10) {
        r10.getPaint().setShader(new LinearGradient(0.0f, 0.0f, 0.0f, r10.getLineHeight(), Color.parseColor("#ed0f00"), Color.parseColor("#e7a300"), Shader.TileMode.CLAMP));
    }

    public void N3() {
        int r0 = getCurLeftGiftType();
        PkGiftActionType r1 = PkGiftActionType.ACTION_TYPE_NONE;
        if (r0 != r1.getValue()) goto L5;
        return;
    L5:
        setCurLeftGiftType(r1.getValue());
        this.h.b();
        V3();
        this.i.c.clearAnimation();
        this.i.b.clearAnimation();
    }

    public void O3() {
        int r0 = getCurRightGiftType();
        PkGiftActionType r1 = PkGiftActionType.ACTION_TYPE_NONE;
        if (r0 != r1.getValue()) goto L5;
        return;
    L5:
        setCurRightGiftType(r1.getValue());
        this.h.a();
        W3();
        this.i.j.clearAnimation();
        this.i.i.clearAnimation();
    }

    public void P3(boolean r7, @NotNull Function0<Unit> r8) {
        Intrinsics.checkNotNullParameter(r8, "callback");
        if (r7 == false) goto L5;
        YYSvgaImageView r1 = this.i.g;
        Intrinsics.checkNotNullExpressionValue(r1, "binding.pkGiftLeftBgSvga");
        YYSvgaImageView r2 = this.i.d;
        Intrinsics.checkNotNullExpressionValue(r2, "binding.leftGiftSvga");
        com.yy.hiyo.dyres.inner.d r3 = this.l;
        com.yy.hiyo.dyres.inner.d r4 = com.yy.hiyo.pk.base.a.k;
        Intrinsics.checkNotNullExpressionValue(r4, "pk_add_gift");
        super.u3(r1, r2, r3, r4, r8);
        return;
    L5:
        YYSvgaImageView r9 = this.i.h;
        Intrinsics.checkNotNullExpressionValue(r9, "binding.pkGiftRightBgSvga");
        super.w3(r9, this.m);
    }

    public void Q3(boolean r9, @NotNull Function0<Unit> r10) {
        Intrinsics.checkNotNullParameter(r10, "callback");
        p r0 = this.i;
        if (r9 == false) goto L5;
        YYSvgaImageView r1 = r0.g;
    L6:
        YYSvgaImageView r2 = r1;
        Intrinsics.checkNotNullExpressionValue(r2, "if (isOwnerRoom) {\n     …GiftRightBgSvga\n        }");
        p r3 = this.i;
        if (r9 == false) goto L9;
        YYSvgaImageView r4 = r3.d;
    L10:
        YYSvgaImageView r5 = r4;
        Intrinsics.checkNotNullExpressionValue(r5, "if (isOwnerRoom) {\n     …g.rightGiftSvga\n        }");
        com.yy.hiyo.dyres.inner.d r6 = com.yy.hiyo.pk.base.a.k;
        Intrinsics.checkNotNullExpressionValue(r6, "pk_add_gift");
        super.t3(r2, r5, r6, R.drawable.icon_videopk_gift_freeze, r9, r10);
        return;
    L9:
        r4 = r3.k;
        goto L10
    L5:
        r1 = r0.h;
        goto L6
    }

    public void R3(boolean r11, float r12) {
        p r0 = this.i;
        if (r11 == false) goto L5;
        YYSvgaImageView r1 = r0.g;
    L6:
        YYSvgaImageView r5 = r1;
        Intrinsics.checkNotNullExpressionValue(r5, "if (isOwnerRoom) {\n     …GiftRightBgSvga\n        }");
        p r2 = this.i;
        if (r11 == false) goto L9;
        YYSvgaImageView r3 = r2.d;
    L10:
        YYSvgaImageView r6 = r3;
        Intrinsics.checkNotNullExpressionValue(r6, "if (isOwnerRoom) {\n     …g.rightGiftSvga\n        }");
        p r4 = this.i;
        if (r11 == false) goto L13;
        YYTextView r7 = r4.c;
    L14:
        YYTextView r8 = r7;
        Intrinsics.checkNotNullExpressionValue(r8, "if (isOwnerRoom) {\n     …iftPropActionTv\n        }");
        p r9 = this.i;
        if (r11 == false) goto L17;
        YYTextView r10 = r9.b;
    L18:
        YYTextView r13 = r10;
        Intrinsics.checkNotNullExpressionValue(r13, "if (isOwnerRoom) {\n     …pActionShadowTv\n        }");
        com.yy.hiyo.dyres.inner.d r14 = com.yy.hiyo.pk.base.a.k;
        Intrinsics.checkNotNullExpressionValue(r14, "pk_add_gift");
        super.v3(r11, r12, R.drawable.icon_videopk_gift_reduce, r5, r6, r14, r8, r13);
        return;
    L17:
        r10 = r9.i;
        goto L18
    L13:
        r7 = r4.j;
        goto L14
    L9:
        r3 = r2.k;
        goto L10
    L5:
        r1 = r0.h;
        goto L6
    }

    public void S3(boolean r9, @NotNull Function0<Unit> r10) {
        Intrinsics.checkNotNullParameter(r10, "callback");
        p r0 = this.i;
        if (r9 == false) goto L5;
        YYSvgaImageView r1 = r0.d;
    L6:
        YYSvgaImageView r3 = r1;
        Intrinsics.checkNotNullExpressionValue(r3, "if (isOwnerRoom) {\n     …g.rightGiftSvga\n        }");
        p r2 = this.i;
        if (r9 == false) goto L9;
        YYSvgaImageView r4 = r2.g;
    L10:
        YYSvgaImageView r5 = r4;
        Intrinsics.checkNotNullExpressionValue(r5, "if (isOwnerRoom) {\n     …GiftRightBgSvga\n        }");
        com.yy.hiyo.dyres.inner.d r6 = com.yy.hiyo.pk.base.a.k;
        Intrinsics.checkNotNullExpressionValue(r6, "pk_add_gift");
        super.y3(r5, r3, r6, R.drawable.icon_videopk_gift_thaw, r9, r10);
        return;
    L9:
        r4 = r2.h;
        goto L10
    L5:
        r1 = r0.k;
        goto L6
    }

    public void X3(@NotNull com.yy.hiyo.pk.base.gift.a r9, @NotNull Function0<Unit> r10) {
        Intrinsics.checkNotNullParameter(r9, "propAction");
        Intrinsics.checkNotNullParameter(r10, "callback");
        int r0 = r9.d();
        PkGiftActionType r1 = PkGiftActionType.ACTION_TYPE_BONUS;
        if (r0 != r1.getValue()) goto L16;
        r10.invoke();
        if (r9.c() > 0) goto L7;
    L15:
        O3();
    L41:
        setCurRightGiftType(r9.d());
        return;
    L7:
        if (getCurRightGiftType() != r1.getValue()) goto L9;
    L11:
        this.h.d(r9.c(), r9.e(), r9.d());
        if (getCurRightGiftType() != r9.d()) goto L14;
        return;
    L14:
        P3(false, r10);
        goto L41
    L9:
        if (getCurRightGiftType() == PkGiftActionType.ACTION_TYPE_NONE.getValue()) goto L11;
        this.h.a();
        goto L11
    L16:
        PkGiftActionType r2 = PkGiftActionType.ACTION_TYPE_FREEZE;
        if (r0 != r2.getValue()) goto L32;
        if (r9.c() > 0) goto L21;
        r10.invoke();
        goto L15
    L21:
        if (getCurRightGiftType() != r2.getValue()) goto L23;
    L25:
        this.h.d(r9.c(), r9.e(), r9.d());
        if (getCurRightGiftType() != r9.d()) goto L29;
        r10.invoke();
        return;
    L29:
        Q3(false, r10);
        goto L41
    L23:
        if (getCurRightGiftType() == PkGiftActionType.ACTION_TYPE_NONE.getValue()) goto L25;
        this.h.a();
        goto L25
    L32:
        if (r0 != PkGiftActionType.ACTION_TYPE_THAW.getValue()) goto L39;
        if (getCurRightGiftType() != r9.d()) goto L37;
        r10.invoke();
        return;
    L37:
        S3(false, r10);
        goto L41
    L39:
        if (r0 != PkGiftActionType.ACTION_TYPE_REDUCTION.getValue()) goto L41;
        R3(false, r9.e());
        goto L41
    }

    public void Y3(@NotNull com.yy.hiyo.pk.base.gift.a r9, @NotNull Function0<Unit> r10) {
        Intrinsics.checkNotNullParameter(r9, "propAction");
        Intrinsics.checkNotNullParameter(r10, "callback");
        int r0 = r9.d();
        PkGiftActionType r1 = PkGiftActionType.ACTION_TYPE_BONUS;
        if (r0 == r1.getValue()) goto L5;
        PkGiftActionType r2 = PkGiftActionType.ACTION_TYPE_FREEZE;
        if (r0 != r2.getValue()) goto L32;
        if (r9.c() > 0) goto L22;
    L16:
        N3();
        r10.invoke();
    L41:
        setCurLeftGiftType(r9.d());
        return;
    L22:
        if (getCurLeftGiftType() != r2.getValue()) goto L24;
    L26:
        this.h.c(r9.c(), r9.e(), r9.d());
        if (getCurLeftGiftType() != r9.d()) goto L30;
        r10.invoke();
        return;
    L30:
        Q3(true, r10);
        goto L41
    L24:
        if (getCurLeftGiftType() == PkGiftActionType.ACTION_TYPE_NONE.getValue()) goto L26;
        this.h.b();
        goto L26
    L32:
        if (r0 != PkGiftActionType.ACTION_TYPE_THAW.getValue()) goto L39;
        if (getCurLeftGiftType() != r9.d()) goto L37;
        r10.invoke();
        return;
    L37:
        S3(true, r10);
        goto L41
    L39:
        if (r0 != PkGiftActionType.ACTION_TYPE_REDUCTION.getValue()) goto L41;
        R3(true, r9.e());
        goto L41
    L5:
        if (r9.c() <= 0) goto L16;
        if (getCurLeftGiftType() != r1.getValue()) goto L9;
    L11:
        this.h.c(r9.c(), r9.e(), r9.d());
        if (getCurLeftGiftType() != r9.d()) goto L15;
        r10.invoke();
        return;
    L15:
        P3(true, r10);
        goto L41
    L9:
        if (getCurLeftGiftType() == PkGiftActionType.ACTION_TYPE_NONE.getValue()) goto L11;
        this.h.b();
        goto L11
    }

    public void destroy() {
        W3();
        V3();
        T3();
    }

    @Override // com.yy.hiyo.pk.base.ui.view.AbsPKGiftContainer, com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void setThemeBuilder(@NotNull com.yy.hiyo.channel.plugins.audiopk.widget.theme.e r2) {
        Intrinsics.checkNotNullParameter(r2, "builder");
        com.yy.hiyo.channel.plugins.audiopk.widget.theme.a r3 = r2.a();
        this.j = r3;
        Intrinsics.e(r3);
        r3.a(new C1548a(this));
    }
}
