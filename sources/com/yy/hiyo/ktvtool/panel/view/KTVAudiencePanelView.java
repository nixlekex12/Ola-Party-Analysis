package com.yy.hiyo.ktvtool.panel.view;

import android.content.Context;
import android.graphics.Color;
import android.graphics.Point;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.live.party.R;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYRelativeLayout;
import com.yy.base.utils.w0;
import com.yy.framework.core.ui.svga.YYSvgaImageView;
import com.yy.hiyo.dyres.api.DyResLoader;
import com.yy.hiyo.ktvtool.widget.KTVPanelAvatarView;
import com.yy.hiyo.ktvtool.widget.lyric.KTVLyricView;
import java.io.File;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class KTVAudiencePanelView extends YYRelativeLayout implements com.yy.hiyo.ktvtool.panel.view.a {

    @NotNull
    private final LinearLayout a;

    @NotNull
    private final TextView b;

    @NotNull
    private final TextView c;

    @NotNull
    private final KTVPanelAvatarView d;

    @NotNull
    private final KTVLyricView f;

    @NotNull
    private final ProgressBar g;
    private boolean h;
    private boolean i;

    @Nullable
    private a j;
    private long k;
    private boolean l;

    @NotNull
    private final com.yy.hiyo.ktvtool.databinding.g m;

    public interface a extends b {
        void a(long r1);

        boolean x();

        void y();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @JvmOverloads
    public KTVAudiencePanelView(@NotNull Context r3) {
        Intrinsics.checkNotNullParameter(r3, "context");
        this(r3, null, 2, 0 == true ? 1 : 0);
    }

    @JvmOverloads
    public KTVAudiencePanelView(@NotNull Context r4, @Nullable AttributeSet r5) {
        Intrinsics.checkNotNullParameter(r4, "context");
        super(r4, r5);
        Context r6 = getContext();
        Intrinsics.checkNotNullExpressionValue(r6, "context");
        LayoutInflater r1 = LayoutInflater.from(r6);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r1, "from(context)");     // Catch: Exception -> L5
        com.yy.hiyo.ktvtool.databinding.g r7 = com.yy.hiyo.ktvtool.databinding.g.c(r1, this, true);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r7, "bindingInflate(this, Lay…lChannelBinding::inflate)");
        this.m = r7;
        View r8 = r7.b().findViewById(R.id.tv_song_name);
        Intrinsics.checkNotNullExpressionValue(r8, "binding.root.findViewById(R.id.tv_song_name)");
        this.b = (TextView) r8;
        View r9 = r7.b().findViewById(R.id.tv_singer_name);
        Intrinsics.checkNotNullExpressionValue(r9, "binding.root.findViewById(R.id.tv_singer_name)");
        this.c = (TextView) r9;
        View r10 = r7.b().findViewById(R.id.layout_avatar);
        Intrinsics.checkNotNullExpressionValue(r10, "binding.root.findViewById(R.id.layout_avatar)");
        KTVPanelAvatarView r11 = (KTVPanelAvatarView) r10;
        this.d = r11;
        View r0 = r7.b().findViewById(R.id.ktv_audience_lyric);
        Intrinsics.checkNotNullExpressionValue(r0, "binding.root.findViewById(R.id.ktv_audience_lyric)");
        this.f = (KTVLyricView) r0;
        View r2 = r7.b().findViewById(R.id.song_name_layout);
        Intrinsics.checkNotNullExpressionValue(r2, "binding.root.findViewById(R.id.song_name_layout)");
        this.a = (LinearLayout) r2;
        View r12 = r7.b().findViewById(R.id.ktv_progress_bar);
        Intrinsics.checkNotNullExpressionValue(r12, "binding.root.findViewById(R.id.ktv_progress_bar)");
        this.g = (ProgressBar) r12;
        r11.setOnClickListener(new c(this));
        Z();
        setOnClickListener(new d(this));
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r6, e);
        LayoutInflater r13 = LayoutInflater.from(r6);
        Intrinsics.checkNotNullExpressionValue(r13, "from(context)");
        r7 = com.yy.hiyo.ktvtool.databinding.g.c(r13, this, true);
        goto L7
    }

    public /* synthetic */ KTVAudiencePanelView(Context r1, AttributeSet r2, int r3, DefaultConstructorMarker r4) {
        if ((r3 & 2) == 0) goto L5;
        r2 = null;
    L5:
        this(r1, r2);
    }

    public static /* synthetic */ void S(KTVAudiencePanelView r0, View r1) {
        W(r0, r1);
    }

    public static /* synthetic */ void T(KTVAudiencePanelView r0, View r1) {
        X(r0, r1);
    }

    public static /* synthetic */ void U(KTVAudiencePanelView r0) {
        h0(r0);
    }

    public static /* synthetic */ void V(KTVAudiencePanelView r0) {
        o0(r0);
    }

    private static final void W(KTVAudiencePanelView r2, View r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        a r4 = r2.j;
        if (r4 == null) goto L6;
        r4.a(r2.k);
        return;
    }

    private static final void X(KTVAudiencePanelView r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.l = !r0.l;
        r0.k0();
        a r2 = r0.j;
        if (r2 == null) goto L6;
        r2.y();
        return;
    }

    private final void Z() {
        KTVLyricView r0 = this.f;
        Intrinsics.e(r0);
        r0.setCurrentColor(Color.parseColor("#00FFFE"));
        this.f.setLrcCurrentTextSize(w0.d(14.0f));
        this.f.setNormalColor(Color.parseColor("#ffffff"));
        this.f.setLrcNormalTextSize(w0.d(12.0f));
        this.f.C();
        this.f.setShowLineCount(1);
    }

    private static final void h0(KTVAudiencePanelView r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        a r2 = r1.j;
        if (r2 == null) goto L6;
        r2.n();
        return;
    }

    private final void i0(boolean r4) {
        if (r4 == false) goto L4;
        DyResLoader r5 = DyResLoader.a;
        YYSvgaImageView r0 = this.m.i;
        com.yy.hiyo.dyres.inner.d r1 = com.yy.hiyo.ktvtool.a.j;
        Intrinsics.checkNotNullExpressionValue(r1, "ktv_sound_note");
        r5.m(r0, r1, true);
        return;
    L4:
        this.m.i.I();
    }

    private final void k0() {
        a r0 = this.j;
        if (r0 == null) goto L5;
        Boolean r1 = Boolean.valueOf(r0.x());
    L7:
        if (com.yy.appbase.extension.a.a(r1) == false) goto L9;
        return;
    L9:
        ViewGroup.LayoutParams r2 = this.f.getLayoutParams();
        Intrinsics.f(r2, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        ConstraintLayout.LayoutParams r3 = (ConstraintLayout.LayoutParams) r2;
        if (this.l == true) goto L16;
        this.g.setVisibility(8);
        this.d.setVisibility(0);
        if (this.h == false) goto L14;
        this.d.hc();
        i0(false);
    L15:
        com.yy.weight.extensions.k.Y(this.a);
        com.yy.weight.extensions.k.Y(this.c);
        this.f.setShowLineCount(1);
        ((ViewGroup.MarginLayoutParams) r3).height = CommonExtensionsKt.d(38).intValue();
        ((ViewGroup.MarginLayoutParams) r3).topMargin = 0;
        YYLinearLayout r4 = this.m.g;
        Intrinsics.checkNotNullExpressionValue(r4, "binding.lrcModeSongName");
        com.yy.weight.extensions.k.E(r4);
        setBackgroundDrawable(null);
        return;
    L14:
        this.d.mc();
        i0(true);
        goto L15
    L16:
        this.g.setVisibility(0);
        this.d.hc();
        this.d.setVisibility(8);
        i0(false);
        com.yy.weight.extensions.k.E(this.a);
        com.yy.weight.extensions.k.E(this.c);
        this.f.setShowLineCount(3);
        ((ViewGroup.MarginLayoutParams) r3).height = -1;
        ((ViewGroup.MarginLayoutParams) r3).topMargin = CommonExtensionsKt.d(30).intValue();
        YYLinearLayout r5 = this.m.g;
        Intrinsics.checkNotNullExpressionValue(r5, "binding.lrcModeSongName");
        com.yy.weight.extensions.k.Y(r5);
        setBackgroundResource(R.drawable.shape_ktv_panel_bg);
        return;
    L5:
        r1 = null;
        goto L7
    }

    private final void n0(boolean r4) {
        ViewGroup.LayoutParams r0 = this.f.getLayoutParams();
        Intrinsics.f(r0, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        ConstraintLayout.LayoutParams r1 = (ConstraintLayout.LayoutParams) r0;
        if (r4 == false) goto L5;
        this.d.hc();
        this.d.setVisibility(8);
        i0(false);
        com.yy.weight.extensions.k.E(this.a);
        com.yy.weight.extensions.k.E(this.c);
        this.f.setShowLineCount(1);
        ((ViewGroup.MarginLayoutParams) r1).height = CommonExtensionsKt.d(38).intValue();
        ((ViewGroup.MarginLayoutParams) r1).topMargin = 0;
        YYLinearLayout r5 = this.m.g;
        Intrinsics.checkNotNullExpressionValue(r5, "binding.lrcModeSongName");
        com.yy.weight.extensions.k.E(r5);
        setBackgroundDrawable(null);
        com.yy.weight.extensions.k.E(this.g);
        return;
    L5:
        k0();
        post(new f(this));
    }

    private static final void o0(KTVAudiencePanelView r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        a r2 = r1.j;
        if (r2 == null) goto L6;
        r2.n();
        return;
    }

    public final boolean Y() {
        KTVLyricView r0 = this.f;
        Intrinsics.e(r0);
        return r0.n();
    }

    public final boolean b0() {
        return this.l;
    }

    public final void c0(@NotNull String r3) {
        Intrinsics.checkNotNullParameter(r3, "filePath");
        if (TextUtils.isEmpty(r3) == true) goto L6;
        KTVLyricView r0 = this.f;
        Intrinsics.e(r0);
        r0.u(new File(r3));
        return;
    }

    public final void d0(@NotNull String r2, @NotNull String r3, @NotNull String r4, long r5) {
        Intrinsics.checkNotNullParameter(r2, "songName");
        Intrinsics.checkNotNullParameter(r3, "singerName");
        Intrinsics.checkNotNullParameter(r4, "avatarUrl");
        this.b.setText(r2);
        this.m.j.setText(r2);
        this.c.setText(r3);
        this.d.gc(r4);
        this.k = r5;
    }

    public final void destroy() {
        this.d.destroy();
    }

    public final void f0(boolean r1) {
        n0(r1);
    }

    public void g0(boolean r2, boolean r3) {
        this.i = true;
        this.h = r3;
        this.d.jc();
        KTVLyricView r4 = this.f;
        Intrinsics.e(r4);
        r4.setIsPause(this.h);
        if (this.h == true) goto L12;
        a r5 = this.j;
        if (r5 == null) goto L7;
        Boolean r6 = Boolean.valueOf(r5.x());
    L9:
        if (com.yy.appbase.extension.a.a(r6) == true) goto L12;
        this.d.mc();
        this.d.setVisibility(0);
        i0(true);
    L13:
        post(new e(this));
        return;
    L7:
        r6 = null;
    L12:
        this.d.hc();
        i0(false);
        goto L13
    }

    @NotNull
    public final View getAudienceSongNameView() {
        return this.a;
    }

    @NotNull
    public Point getAvatarPoint() {
        int[] r0 = new int[2];
        com.yy.weight.f.a.a(this.d, false, r0);
        return new Point(r0[0], r0[1]);
    }

    @Override // com.yy.base.memoryrecycle.views.YYRelativeLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.hiyo.ktvtool.panel.view.a
    public boolean isShowing() {
        return this.i;
    }

    public final void j0(@Nullable String r2) {
        this.d.pc(r2);
    }

    public final void m0(int r4, int r5) {
        KTVLyricView r0 = this.f;
        Intrinsics.e(r0);
        r0.F(r4);
        this.d.getCircleProgressBar().d(r4, r5);
        if (this.l == false) goto L7;
        if (r5 <= 0) goto L8;
        this.g.setProgress((int) ((r4 / r5) * 100));
        return;
    L8:
        return;
    }

    @Override // com.yy.hiyo.ktvtool.panel.view.a
    public void q4(boolean r2) {
        if (this.h != r2) goto L5;
        return;
    L5:
        this.h = r2;
        KTVLyricView r0 = this.f;
        Intrinsics.e(r0);
        r0.setIsPause(r2);
        if (getVisibility() != 0) goto L17;
        if (r2 == false) goto L10;
        this.d.hc();
        boolean r3 = false;
    L9:
        i0(r3);
        return;
    L10:
        a r4 = this.j;
        if (r4 == null) goto L13;
        Boolean r5 = Boolean.valueOf(r4.x());
    L15:
        if (com.yy.appbase.extension.a.a(r5) == true) goto L19;
        this.d.mc();
        r3 = true;
        goto L9
    L19:
        return;
    L13:
        r5 = null;
        goto L15
    }

    public final void setOpeartionCallback(@NotNull a r2) {
        Intrinsics.checkNotNullParameter(r2, "callback");
        this.j = r2;
    }

    @Override // com.yy.hiyo.ktvtool.panel.view.a
    public void t7() {
        this.i = false;
        this.d.lc();
        this.f.w();
        this.l = false;
        k0();
    }
}
