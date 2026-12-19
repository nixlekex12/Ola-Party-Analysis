package com.yy.hiyo.channel.plugins.audiopk.pk.top;

import android.annotation.SuppressLint;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.lifecycle.n;
import androidx.lifecycle.t;
import com.live.party.R;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.plugins.audiopk.widget.theme.ThemeImageView;
import com.yy.hiyo.channel.plugins.audiopk.widget.theme.dialog.j;
import com.yy.hiyo.pk.base.audio.bean.k;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.channel.srv.roompk.TeamTheme;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SuppressLint({"ClassComment"})
@SourceDebugExtension
public class PkTopView extends YYConstraintLayout {

    @NotNull
    private final com.yy.framework.core.ui.dialog.frame.h d;
    private boolean f;

    @NotNull
    private final ThemeImageView g;

    @NotNull
    private final View h;

    @NotNull
    private final ImageView i;

    @NotNull
    private final ImageView j;

    @NotNull
    private final ImageView k;

    @NotNull
    private final View l;

    @NotNull
    private final YYTextView m;

    @NotNull
    private final YYTextView n;

    @NotNull
    private final YYTextView o;
    private int p;

    @Nullable
    private k q;
    private PkTopPresenter r;

    @Nullable
    private Runnable s;

    @Retention(RetentionPolicy.SOURCE)
    @kotlin.annotation.Retention
    public @interface ViewState {
    }

    public static final class a implements com.yy.hiyo.channel.plugins.audiopk.widget.theme.f {
        final /* synthetic */ PkTopView a;

        a(PkTopView r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.plugins.audiopk.widget.theme.f
        public void a(int r1, boolean r2, @Nullable com.yy.hiyo.dyres.inner.d r3, @Nullable Integer r4) {
            if (r4 == null) goto L10;
            r4.intValue();
            PkTopView.C3(this.a).setBackgroundResource(r4.intValue());
            this.a.getVoiceView().setBackgroundResource(r4.intValue());
            PkTopView.B3(this.a).setBackgroundResource(r4.intValue());
            if (r1 != TeamTheme.TEAM_THEME_ICE.getValue()) goto L8;
            YYTextView r5 = PkTopView.D3(this.a);
            int r6 = R.drawable.audio_pk_top_bg_ice;
        L6:
            r5.setBackgroundResource(r6);
            return;
        L8:
            if (r1 != TeamTheme.TEAM_THEME_FIRE.getValue()) goto L12;
            r5 = PkTopView.D3(this.a);
            r6 = R.drawable.audio_pk_top_bg_fire;
            goto L6
        L12:
            return;
        }
    }

    public PkTopView(@NotNull Context r4) {
        Intrinsics.checkNotNullParameter(r4, "context");
        super(r4);
        this.d = new com.yy.framework.core.ui.dialog.frame.h(r4);
        this.p = 1;
        View.inflate(r4, R.layout.layout_channel_audio_pk_top, this);
        setLayoutParams(new ViewGroup.LayoutParams(-1, w0.d(32.0f)));
        View r5 = findViewById(R.id.audio_pk_top_banner);
        Intrinsics.checkNotNullExpressionValue(r5, "findViewById(R.id.audio_pk_top_banner)");
        this.g = (ThemeImageView) r5;
        View r6 = findViewById(R.id.audio_pk_top_banner_text);
        Intrinsics.checkNotNullExpressionValue(r6, "findViewById(R.id.audio_pk_top_banner_text)");
        this.h = r6;
        View r7 = findViewById(R.id.audio_pk_top_surrender_iv);
        Intrinsics.checkNotNullExpressionValue(r7, "findViewById(R.id.audio_pk_top_surrender_iv)");
        this.i = (ImageView) r7;
        View r8 = findViewById(R.id.audio_pk_top_voice_iv);
        Intrinsics.checkNotNullExpressionValue(r8, "findViewById(R.id.audio_pk_top_voice_iv)");
        this.j = (ImageView) r8;
        View r9 = findViewById(R.id.audio_pk_top_help_iv);
        Intrinsics.checkNotNullExpressionValue(r9, "findViewById(R.id.audio_pk_top_help_iv)");
        this.k = (ImageView) r9;
        View r10 = findViewById(R.id.audio_pk_go_to_other_room);
        Intrinsics.checkNotNullExpressionValue(r10, "findViewById(R.id.audio_pk_go_to_other_room)");
        this.l = r10;
        View r11 = findViewById(R.id.audio_pk_my_room);
        Intrinsics.checkNotNullExpressionValue(r11, "findViewById(R.id.audio_pk_my_room)");
        this.m = (YYTextView) r11;
        View r12 = findViewById(R.id.audio_pk_other_room);
        Intrinsics.checkNotNullExpressionValue(r12, "findViewById(R.id.audio_pk_other_room)");
        this.n = (YYTextView) r12;
        View r13 = findViewById(R.id.audio_pk_top_alert_banner);
        Intrinsics.checkNotNullExpressionValue(r13, "findViewById(R.id.audio_pk_top_alert_banner)");
        this.o = (YYTextView) r13;
        this.f = true;
    }

    public static final /* synthetic */ ImageView B3(PkTopView r0) {
        return r0.k;
    }

    public static final /* synthetic */ ImageView C3(PkTopView r0) {
        return r0.i;
    }

    public static final /* synthetic */ YYTextView D3(PkTopView r0) {
        return r0.o;
    }

    private final void H3(k r2) {
        String r3 = r2.a();
        PkTopPresenter r0 = this.r;
        if (r0 != null) goto L6;
        Intrinsics.x("viewPresenter");
        r0 = null;
    L6:
        if (Intrinsics.c(r3, r0.e()) == false) goto L8;
        int r4 = R.string.top_tips_lost_alert;
    L9:
        K3(2, x0.k(r4));
        return;
    L8:
        r4 = R.string.top_tips_win_alert;
        goto L9
    }

    public static /* synthetic */ void L3(PkTopView r0, int r1, String r2, int r3, Object r4) {
        if (r4 != null) goto L9;
        if ((r3 & 2) == 0) goto L6;
        r2 = null;
    L6:
        r0.K3(r1, r2);
        return;
    L9:
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: changeState");
    }

    private final void M3(final k r6) {
        if (r6.d() > 0) goto L5;
        PkTopPresenter r2 = null;
        if (this.p == 2) goto L10;
    L32:
        L3(this, 1, null, 2, null);
        return;
    L10:
        if (r6.g() == 1) goto L32;
        if (this.s == null) goto L14;
        return;
    L14:
        if (r6.g() != 2) goto L23;
        String r0 = r6.a();
        PkTopPresenter r4 = this.r;
        if (r4 != null) goto L18;
        Intrinsics.x("viewPresenter");
    L20:
        if (Intrinsics.c(r0, r2.e()) == false) goto L22;
        int r1 = R.string.top_tips_alert_result_lost_succeed;
    L31:
        K3(2, x0.k(r1));
        Runnable r3 = new h(this, r6);
        this.s = r3;
        u.X(r3, 5000);
        return;
    L22:
        r1 = R.string.top_tips_alert_result_win_fail;
        goto L31
    L18:
        r2 = r4;
        goto L20
    L23:
        String r5 = r6.a();
        PkTopPresenter r7 = this.r;
        if (r7 != null) goto L26;
        Intrinsics.x("viewPresenter");
    L28:
        if (Intrinsics.c(r5, r2.e()) == false) goto L30;
        r1 = R.string.top_tips_alert_result_lost_fail;
        goto L31
    L30:
        r1 = R.string.top_tips_alert_result_win_succeed;
        goto L31
    L26:
        r2 = r7;
        goto L28
    L5:
        if (this.s != null) goto L34;
        H3(r6);
        return;
    }

    private static final void N3(PkTopView r6, k r7) {
        Intrinsics.checkNotNullParameter(r6, "this$0");
        Intrinsics.checkNotNullParameter(r7, "$info");
        k r0 = r6.q;
        if (r0 == null) goto L5;
        Long r1 = Long.valueOf(r0.d());
    L7:
        if (CommonExtensionsKt.p(r1) <= 0) goto L9;
        r6.H3(r7);
    L10:
        r6.s = null;
        return;
    L9:
        L3(r6, 1, null, 2, null);
        goto L10
    L5:
        r1 = null;
        goto L7
    }

    private static final void P3(PkTopView r2, k r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        PkTopPresenter r0 = r2.r;
        if (r0 != null) goto L6;
        Intrinsics.x("viewPresenter");
        r0 = null;
    L6:
        if (r0.isDestroyed() == false) goto L8;
        return;
    L8:
        r2.q = r3;
        if (r3 != null) goto L12;
        L3(r2, 1, null, 2, null);
        return;
    L12:
        r2.M3(r3);
    }

    private static final void Q3(PkTopPresenter r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "$presenter");
        r0.wf();
    }

    private static final void R3(PkTopView r1, Boolean r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        ImageView r3 = r1.i;
        Intrinsics.checkNotNullExpressionValue(r2, "show");
        if (r2.booleanValue() == false) goto L5;
        int r4 = 0;
    L6:
        r3.setVisibility(r4);
        return;
    L5:
        r4 = 8;
        goto L6
    }

    private static final void S3(PkTopPresenter r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "$presenter");
        r0.Af();
    }

    private static final void T3(PkTopView r2, Boolean r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        if (Intrinsics.c(r3, Boolean.valueOf(r2.f)) == false) goto L5;
        return;
    L5:
        Intrinsics.checkNotNullExpressionValue(r3, "enable");
        if (r3.booleanValue() == false) goto L8;
        int r0 = R.drawable.icon_pk_audio_sound_turn_on;
    L9:
        r2.j.setImageResource(r0);
        r2.f = r3.booleanValue();
        return;
    L8:
        r0 = R.drawable.icon_pk_audio_sound_turn_off;
        goto L9
    }

    private static final void V3(PkTopView r2, final PkTopPresenter r3, View r4) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        Intrinsics.checkNotNullParameter(r3, "$presenter");
        if (r2.f == false) goto L5;
        j r5 = new j(1);
        r5.m(x0.k(R.string.title_audio_pk_mute_voice));
        String r0 = x0.k(R.string.tips_audio_pk_mute_voice);
        Intrinsics.checkNotNullExpressionValue(r0, "getString(R.string.tips_audio_pk_mute_voice)");
        r5.s(r0);
        r5.u(x0.k(R.string.cancel));
        r5.w(x0.k(R.string.btn_confirm));
        r5.v(new PkTopView$setPresenter$8$surrenderConfirmDialog$1$1(r3));
        r5.l(r3.sf(), r3.tf());
        r2.d.y(r5);
        return;
    L5:
        r3.qf(true);
    }

    private static final void W3(PkTopPresenter r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "$presenter");
        r0.zf();
    }

    public static /* synthetic */ void r3(PkTopView r0, Boolean r1) {
        R3(r0, r1);
    }

    public static /* synthetic */ void s3(PkTopView r0, k r1) {
        P3(r0, r1);
    }

    public static /* synthetic */ void t3(PkTopPresenter r0, View r1) {
        S3(r0, r1);
    }

    public static /* synthetic */ void u3(PkTopPresenter r0, View r1) {
        W3(r0, r1);
    }

    public static /* synthetic */ void v3(PkTopView r0, k r1) {
        N3(r0, r1);
    }

    public static /* synthetic */ void w3(PkTopView r0, PkTopPresenter r1, View r2) {
        V3(r0, r1, r2);
    }

    public static /* synthetic */ void y3(PkTopPresenter r0, View r1) {
        Q3(r0, r1);
    }

    public static /* synthetic */ void z3(PkTopView r0, Boolean r1) {
        T3(r0, r1);
    }

    public final void J3() {
        L3(this, 1, null, 2, null);
        Runnable r0 = this.s;
        if (r0 == null) goto L6;
        u.Z(r0);
        this.s = null;
        return;
    }

    public void K3(int r4, @Nullable String r5) {
        this.p = r4;
        if (r4 != 2) goto L9;
        this.g.setVisibility(8);
        this.h.setVisibility(8);
        this.m.setVisibility(8);
        this.n.setVisibility(8);
        this.l.setVisibility(8);
        this.o.setVisibility(0);
        YYTextView r6 = this.o;
        if (r5 != null) goto L8;
        r5 = "";
    L8:
        r6.setText(r5);
        this.o.requestFocus();
        return;
    L9:
        this.g.setVisibility(0);
        this.h.setVisibility(0);
        this.m.setVisibility(0);
        this.n.setVisibility(0);
        this.l.setVisibility(0);
        this.o.setVisibility(8);
    }

    public final void O3(@NotNull n r4, @NotNull final PkTopPresenter r5) {
        Intrinsics.checkNotNullParameter(r4, "lifeCycleOwner");
        Intrinsics.checkNotNullParameter(r5, "presenter");
        this.r = r5;
        com.yy.hiyo.channel.plugins.audiopk.widget.theme.b r0 = com.yy.hiyo.channel.plugins.audiopk.widget.theme.b.a;
        com.yy.hiyo.channel.plugins.audiopk.widget.theme.e r1 = r0.F(r0.u(), r5.sf());
        this.g.setThemeBuilder(r1);
        r0.D(r0.v(), r5.sf()).a().a(new a(this));
        com.yy.hiyo.pk.base.audio.b r2 = r5.kf();
        if (r2 == null) goto L7;
        t<k> r3 = r2.c();
        if (r3 == null) goto L7;
        r3.j(r4, new com.yy.hiyo.channel.plugins.audiopk.pk.top.a(this));
    L7:
        this.l.setOnClickListener(new b(r5));
        r5.vf().j(r4, new c(this));
        this.i.setOnClickListener(new d(r5));
        r5.uf().j(r4, new e(this));
        this.j.setOnClickListener(new f(this, r5));
        this.k.setOnClickListener(new g(r5));
    }

    public final void destroy() {
        Runnable r0 = this.s;
        if (r0 == null) goto L6;
        u.Z(r0);
        this.s = null;
        return;
    }

    @NotNull
    protected final View getGotoOtherRoom() {
        return this.l;
    }

    @NotNull
    protected final YYTextView getOtherRoomTip() {
        return this.n;
    }

    @NotNull
    protected final YYTextView getOwnerRoomTip() {
        return this.m;
    }

    @NotNull
    protected final ImageView getVoiceView() {
        return this.j;
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }
}
