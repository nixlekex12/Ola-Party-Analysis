package com.yy.hiyo.channel.plugins.audiopk.pk.result;

import android.annotation.SuppressLint;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.animation.OvershootInterpolator;
import android.widget.TextView;
import androidx.core.view.ViewCompat;
import androidx.core.view.f3;
import androidx.lifecycle.Lifecycle;
import com.live.party.R;
import com.opensource.svgaplayer.SVGAImageView;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.FontUtils;
import com.yy.base.utils.p1;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.plugins.audiopk.pk.AudioPkReportTrack;
import com.yy.hiyo.channel.plugins.audiopk.widget.theme.ThemeImageView;
import com.yy.hiyo.dyres.api.DyResLoader;
import com.yy.hiyo.mvp.base.x;
import com.yy.weight.extensions.k;
import com.yy.weight.image.CircleImageView;
import com.yy.weight.span.ChainSpan;
import java.math.RoundingMode;
import java.text.NumberFormat;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.r;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.channel.srv.roompk.TeamTheme;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SuppressLint({"ClassComment"})
@SourceDebugExtension
public class PkResultView extends YYConstraintLayout {

    @NotNull
    private final x d;

    @NotNull
    private ThemeImageView f;

    @NotNull
    private final YYTextView g;

    @NotNull
    private final SVGAImageView h;

    @NotNull
    private final YYTextView i;

    @NotNull
    private final RecycleImageView j;

    @NotNull
    private final CircleImageView k;

    @NotNull
    private final YYTextView l;

    @NotNull
    private final RecycleImageView m;

    @NotNull
    private final CircleImageView n;

    @NotNull
    private final YYTextView o;

    @NotNull
    private final RecycleImageView p;

    @NotNull
    private final CircleImageView q;

    @NotNull
    private final YYTextView r;

    @SourceDebugExtension
    public static final class a implements f3 {
        final /* synthetic */ PkResultView a;

        a(PkResultView r1) {
            this.a = r1;
        }

        @Override // androidx.core.view.f3
        public void a(@NotNull View r2) {
            Intrinsics.checkNotNullParameter(r2, "view");
        }

        @Override // androidx.core.view.f3
        public void b(@NotNull View r3) {
            Intrinsics.checkNotNullParameter(r3, "view");
            k.E(this.a);
            PkResultView r4 = this.a;
            if (r4.getParent() != null) goto L5;
            return;
        L5:
            if ((r4.getParent() instanceof ViewGroup) == false) goto L16;
            ViewParent r0 = r4.getParent();     // Catch: Exception -> L8
            Intrinsics.f(r0, "null cannot be cast to non-null type android.view.ViewGroup");     // Catch: Exception -> L8
            ((ViewGroup) r0).removeView(r4);     // Catch: Exception -> L8
            return;
        L8:
            e = move-exception;
            m.e("removeSelfFromParent", e);
            if (com.yy.base.g.f == false) goto L18;
            throw e;
        L18:
            return;
        }

        @Override // androidx.core.view.f3
        public void c(@NotNull View r2) {
            Intrinsics.checkNotNullParameter(r2, "view");
        }
    }

    @JvmOverloads
    public PkResultView(@NotNull Context r8, @Nullable AttributeSet r9) {
        Intrinsics.checkNotNullParameter(r8, "context");
        this(r8, r9, 0, 4, null);
    }

    @JvmOverloads
    public PkResultView(@NotNull Context r2, @Nullable AttributeSet r3, int r4) {
        Intrinsics.checkNotNullParameter(r2, "context");
        super(r2, r3, r4);
        x r5 = new x(null, 1, null);
        this.d = r5;
        View.inflate(r2, getLayout(), this);
        View r6 = findViewById(R.id.userWinNumber);
        Intrinsics.checkNotNullExpressionValue(r6, "findViewById(R.id.userWinNumber)");
        YYTextView r7 = (YYTextView) r6;
        this.g = r7;
        View r8 = findViewById(R.id.resultIcon);
        Intrinsics.checkNotNullExpressionValue(r8, "findViewById(R.id.resultIcon)");
        this.h = (SVGAImageView) r8;
        View r9 = findViewById(R.id.emptyText);
        Intrinsics.checkNotNullExpressionValue(r9, "findViewById(R.id.emptyText)");
        this.i = (YYTextView) r9;
        View r10 = findViewById(R.id.avatarBgA);
        Intrinsics.checkNotNullExpressionValue(r10, "findViewById(R.id.avatarBgA)");
        this.j = (RecycleImageView) r10;
        View r11 = findViewById(R.id.avatarIconA);
        Intrinsics.checkNotNullExpressionValue(r11, "findViewById(R.id.avatarIconA)");
        this.k = (CircleImageView) r11;
        View r12 = findViewById(R.id.charmTextA);
        Intrinsics.checkNotNullExpressionValue(r12, "findViewById(R.id.charmTextA)");
        this.l = (YYTextView) r12;
        View r13 = findViewById(R.id.avatarBgB);
        Intrinsics.checkNotNullExpressionValue(r13, "findViewById(R.id.avatarBgB)");
        this.m = (RecycleImageView) r13;
        View r14 = findViewById(R.id.avatarIconB);
        Intrinsics.checkNotNullExpressionValue(r14, "findViewById(R.id.avatarIconB)");
        this.n = (CircleImageView) r14;
        View r15 = findViewById(R.id.charmTextB);
        Intrinsics.checkNotNullExpressionValue(r15, "findViewById(R.id.charmTextB)");
        this.o = (YYTextView) r15;
        View r16 = findViewById(R.id.avatarBgC);
        Intrinsics.checkNotNullExpressionValue(r16, "findViewById(R.id.avatarBgC)");
        this.p = (RecycleImageView) r16;
        View r17 = findViewById(R.id.avatarIconC);
        Intrinsics.checkNotNullExpressionValue(r17, "findViewById(R.id.avatarIconC)");
        this.q = (CircleImageView) r17;
        View r18 = findViewById(R.id.charmTextC);
        Intrinsics.checkNotNullExpressionValue(r18, "findViewById(R.id.charmTextC)");
        this.r = (YYTextView) r18;
        k.E(this);
        View r19 = findViewById(R.id.resultBg);
        Intrinsics.checkNotNullExpressionValue(r19, "findViewById(R.id.resultBg)");
        this.f = (ThemeImageView) r19;
        r5.E0(Lifecycle.Event.ON_RESUME);
        r7.setTypeface(FontUtils.b(FontUtils.FontType.HagoTitle));
    }

    public /* synthetic */ PkResultView(Context r1, AttributeSet r2, int r3, int r4, DefaultConstructorMarker r5) {
        if ((r4 & 2) == 0) goto L6;
        r2 = null;
    L6:
        if ((r4 & 4) == 0) goto L8;
        r3 = 0;
    L8:
        this(r1, r2, r3);
    }

    private static final void B3(PkResultViewModel r5, PkResultView r6, b r7) {
        Intrinsics.checkNotNullParameter(r5, "$this_with");
        Intrinsics.checkNotNullParameter(r6, "this$0");
        b r0 = r5.uf().f();
        i r1 = i.a;
        if (Intrinsics.c(r0, r1) == false) goto L7;
        r6.setWinNumber(0);
        String r8 = "1";
    L5:
        r6.w3(r8);
    L12:
        DyResLoader r9 = DyResLoader.a;
        SVGAImageView r10 = r6.h;
        if ((r7 instanceof j) == false) goto L16;
        com.yy.hiyo.dyres.inner.d r11 = com.yy.hiyo.channel.plugins.audiopk.b.w;
    L21:
        Intrinsics.checkNotNullExpressionValue(r11, "when (it) {\n            …          }\n            }");
        r9.m(r10, r11, true);
        return;
    L16:
        if (Intrinsics.c(r7, com.yy.hiyo.channel.plugins.audiopk.pk.result.a.a) == false) goto L19;
        r11 = com.yy.hiyo.channel.plugins.audiopk.b.s;
        goto L21
    L19:
        if (Intrinsics.c(r7, r1) == false) goto L24;
        r11 = com.yy.hiyo.channel.plugins.audiopk.b.u;
        goto L21
    L24:
        throw new NoWhenBranchMatchedException();
    L7:
        if ((r0 instanceof j) == false) goto L10;
        b r12 = r5.uf().f();
        Intrinsics.f(r12, "null cannot be cast to non-null type com.yy.hiyo.channel.plugins.audiopk.pk.result.PkWin");
        r6.setWinNumber(((j) r12).a());
        r8 = "2";
        goto L5
    L10:
        if (Intrinsics.c(r0, com.yy.hiyo.channel.plugins.audiopk.pk.result.a.a) == false) goto L12;
        r6.setWinNumber(0);
        r8 = "3";
        goto L5
    }

    private static final void C3(PkResultView r10, List r11) {
        Intrinsics.checkNotNullParameter(r10, "this$0");
        Intrinsics.checkNotNullExpressionValue(r11, "users");
        if ((r11 instanceof Collection) == true) goto L5;
    L7:
        Iterator r0 = r11.iterator();
    L9:
        if (r0.hasNext() == false) goto L6;
        com.yy.hiyo.pk.base.audio.bean.a r3 = (com.yy.hiyo.pk.base.audio.bean.a) r0.next();
        if (r3 == null) goto L13;
        Long r4 = Long.valueOf(r3.e());
    L15:
        if (CommonExtensionsKt.p(r4) <= 0) goto L17;
        boolean r5 = true;
    L18:
        if (r5 == false) goto L9;
        boolean r1 = false;
    L20:
        if (r1 == false) goto L22;
        k.Y(r10.i);
        return;
    L22:
        com.yy.hiyo.pk.base.audio.bean.a r2 = (com.yy.hiyo.pk.base.audio.bean.a) r.k0(r11, 0);
        if (r2 == null) goto L25;
        DyResLoader r6 = DyResLoader.a;
        RecycleImageView r7 = r10.j;
        com.yy.hiyo.dyres.inner.d r8 = com.yy.hiyo.channel.plugins.audiopk.b.n;
        Intrinsics.checkNotNullExpressionValue(r8, "audio_pk_result_avatar_bg_1");
        r6.f(r7, r8);
        k.t(r10.k, CommonExtensionsKt.C(r2.a(), 60, 0, false, 6, null), R.drawable.yylite_launcher);
        r10.l.setBackgroundResource(R.drawable.audio_pk_result_charm_bg_1);
        r10.y3(r10.l, r2.c());
    L25:
        com.yy.hiyo.pk.base.audio.bean.a r9 = (com.yy.hiyo.pk.base.audio.bean.a) r.k0(r11, 1);
        if (r9 == null) goto L28;
        DyResLoader r12 = DyResLoader.a;
        RecycleImageView r13 = r10.m;
        com.yy.hiyo.dyres.inner.d r14 = com.yy.hiyo.channel.plugins.audiopk.b.o;
        Intrinsics.checkNotNullExpressionValue(r14, "audio_pk_result_avatar_bg_2");
        r12.f(r13, r14);
        k.t(r10.n, CommonExtensionsKt.C(r9.a(), 60, 0, false, 6, null), R.drawable.yylite_launcher);
        r10.o.setBackgroundResource(R.drawable.audio_pk_result_charm_bg_2);
        r10.y3(r10.o, r9.c());
    L28:
        com.yy.hiyo.pk.base.audio.bean.a r15 = (com.yy.hiyo.pk.base.audio.bean.a) r.k0(r11, 2);
        if (r15 == null) goto L38;
        DyResLoader r16 = DyResLoader.a;
        RecycleImageView r17 = r10.p;
        com.yy.hiyo.dyres.inner.d r18 = com.yy.hiyo.channel.plugins.audiopk.b.p;
        Intrinsics.checkNotNullExpressionValue(r18, "audio_pk_result_avatar_bg_3");
        r16.f(r17, r18);
        k.t(r10.q, CommonExtensionsKt.C(r15.a(), 60, 0, false, 6, null), R.drawable.yylite_launcher);
        r10.r.setBackgroundResource(R.drawable.audio_pk_result_charm_bg_3);
        r10.y3(r10.r, r15.c());
        return;
    L38:
        return;
    L17:
        r5 = false;
        goto L18
    L13:
        r4 = null;
    L6:
        r1 = true;
        goto L20
    L5:
        if (r11.isEmpty() == false) goto L7;
        goto L6
    }

    private static final void D3(PkResultViewModel r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "$vm");
        r0.xf();
    }

    private final void H3() {
        k.J(this);
        setAlpha(0.0f);
        setScaleX(0.5f);
        setScaleY(0.5f);
        ViewCompat.e(this).b(1.0f).g(1.0f).h(1.0f).j(new OvershootInterpolator()).o();
        k.Y(this);
    }

    public static /* synthetic */ void r3(PkResultView r0, List r1) {
        C3(r0, r1);
    }

    public static /* synthetic */ void s3(PkResultView r0, Boolean r1) {
        z3(r0, r1);
    }

    private final void setWinNumber(long r5) {
        if (r5 <= 1) goto L5;
        this.g.setText(p1.o(x0.k(R.string.short_summary_streak_win_share), new Object[]{String.valueOf(r5)}));
        k.Y(this.g);
        return;
    L5:
        k.E(this.g);
    }

    public static /* synthetic */ void t3(PkResultViewModel r0, View r1) {
        D3(r0, r1);
    }

    public static /* synthetic */ void u3(PkResultViewModel r0, PkResultView r1, b r2) {
        B3(r0, r1, r2);
    }

    private final void v3() {
        ViewCompat.e(this).k(new a(this)).b(0.0f).o();
        this.d.E0(Lifecycle.Event.ON_DESTROY);
    }

    private final void y3(final TextView r6, long r7) {
        NumberFormat r0 = p1.y(2);
        r0.setRoundingMode(RoundingMode.DOWN);
        ChainSpan.b.c(ChainSpan.h, null, 1, null).q(R.drawable.icon_charm_value, com.yy.weight.span.d.a(CommonExtensionsKt.d(12).intValue(), CommonExtensionsKt.d(12).intValue()), com.yy.weight.span.c.f().h(CommonExtensionsKt.d(4).intValue())).append(p1.u(r7, r0)).h(new PkResultView$setCharmText$1(r6));
    }

    private static final void z3(PkResultView r1, Boolean r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        if (com.yy.appbase.extension.a.a(r2) == false) goto L6;
        r1.H3();
        return;
    L6:
        if (r1.getVisibility() != 0) goto L10;
        r1.v3();
        return;
    }

    public int getLayout() {
        return R.layout.channel_audio_pk_result;
    }

    @NotNull
    public final ThemeImageView getResultBg() {
        return this.f;
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public void setBg(@NotNull PkResultViewModel r4) {
        Intrinsics.checkNotNullParameter(r4, "vm");
        ThemeImageView r0 = this.f;
        com.yy.hiyo.channel.plugins.audiopk.widget.theme.b r1 = com.yy.hiyo.channel.plugins.audiopk.widget.theme.b.a;
        int r2 = r1.r();
        com.yy.hiyo.pk.base.audio.bean.m r5 = r4.jf().getOwnTeam();
        if (r5 == null) goto L5;
        int r6 = r5.d();
    L6:
        r0.setThemeBuilder(r1.A(r2, r6));
        return;
    L5:
        r6 = TeamTheme.TEAM_THEME_NONE.getValue();
        goto L6
    }

    public final void setResultBg(@NotNull ThemeImageView r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.f = r2;
    }

    public final void setViewModel(@NotNull final PkResultViewModel r4) {
        Intrinsics.checkNotNullParameter(r4, "vm");
        setBg(r4);
        r4.yf().j(this.d, new c(this));
        r4.uf().j(this.d, new d(r4, this));
        r4.tf().j(this.d, new e(this));
        setOnClickListener(new f(r4));
    }

    public void w3(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "resultType");
        AudioPkReportTrack.a.A(r2);
    }
}
