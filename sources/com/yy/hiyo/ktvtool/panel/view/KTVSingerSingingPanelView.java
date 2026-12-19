package com.yy.hiyo.ktvtool.panel.view;

import android.content.Context;
import android.graphics.Point;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AlphaAnimation;
import android.view.animation.LinearInterpolator;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.live.party.R;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.utils.w0;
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
public final class KTVSingerSingingPanelView extends YYConstraintLayout implements com.yy.hiyo.ktvtool.panel.view.a, View.OnClickListener {

    @NotNull
    private final TextView d;

    @NotNull
    private final KTVLyricView f;

    @Nullable
    private YYLinearLayout g;

    @NotNull
    private ProgressBar h;
    private boolean i;
    private boolean j;
    private long k;

    @Nullable
    private a l;

    @NotNull
    private final com.yy.hiyo.ktvtool.databinding.k m;

    public interface a extends b {
        void a(long r1);

        boolean l();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @JvmOverloads
    public KTVSingerSingingPanelView(@NotNull Context r3) {
        Intrinsics.checkNotNullParameter(r3, "context");
        this(r3, null, 2, 0 == true ? 1 : 0);
    }

    @JvmOverloads
    public KTVSingerSingingPanelView(@NotNull Context r3, @Nullable AttributeSet r4) {
        Intrinsics.checkNotNullParameter(r3, "context");
        super(r3, r4);
        Context r5 = getContext();
        Intrinsics.checkNotNullExpressionValue(r5, "context");
        LayoutInflater r6 = LayoutInflater.from(r5);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r6, "from(context)");     // Catch: Exception -> L5
        com.yy.hiyo.ktvtool.databinding.k r7 = com.yy.hiyo.ktvtool.databinding.k.b(r6, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r7, "bindingInflate(this, Lay…lChannelBinding::inflate)");
        this.m = r7;
        View r8 = r7.getRoot().findViewById(R.id.tv_singer_name);
        Intrinsics.checkNotNullExpressionValue(r8, "binding.root.findViewById(R.id.tv_singer_name)");
        this.d = (TextView) r8;
        View r9 = r7.getRoot().findViewById(R.id.ktv_singer_lyric);
        Intrinsics.checkNotNullExpressionValue(r9, "binding.root.findViewById(R.id.ktv_singer_lyric)");
        this.f = (KTVLyricView) r9;
        this.g = (YYLinearLayout) r7.getRoot().findViewById(R.id.recordingLayout);
        View r10 = r7.getRoot().findViewById(R.id.ktv_progress_bar);
        Intrinsics.checkNotNullExpressionValue(r10, "binding.root.findViewById(R.id.ktv_progress_bar)");
        this.h = (ProgressBar) r10;
        u3();
        setBackgroundResource(R.drawable.shape_ktv_panel_bg);
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r5, e);
        LayoutInflater r11 = LayoutInflater.from(r5);
        Intrinsics.checkNotNullExpressionValue(r11, "from(context)");
        r7 = com.yy.hiyo.ktvtool.databinding.k.b(r11, this);
        goto L7
    }

    public /* synthetic */ KTVSingerSingingPanelView(Context r1, AttributeSet r2, int r3, DefaultConstructorMarker r4) {
        if ((r3 & 2) == 0) goto L5;
        r2 = null;
    L5:
        this(r1, r2);
    }

    private static final void B3(KTVSingerSingingPanelView r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        a r2 = r1.l;
        if (r2 == null) goto L6;
        r2.n();
        return;
    }

    private final void H3(boolean r4) {
        if (r4 == false) goto L5;
        ViewGroup.LayoutParams r5 = this.f.getLayoutParams();
        Intrinsics.f(r5, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        ConstraintLayout.LayoutParams r6 = (ConstraintLayout.LayoutParams) r5;
        ((ViewGroup.MarginLayoutParams) r6).height = CommonExtensionsKt.d(90).intValue();
        r6.i = -1;
        r6.k = 0;
        ((ViewGroup.MarginLayoutParams) r6).bottomMargin = 0;
        this.f.setUpLineSpacing(2);
        this.f.setShowLineCount(2);
        com.yy.weight.extensions.k.E(this.d);
        com.yy.weight.extensions.k.E(this.h);
        YYLinearLayout r7 = this.m.g;
        Intrinsics.checkNotNullExpressionValue(r7, "binding.songNameLayout");
        com.yy.weight.extensions.k.E(r7);
        setBackgroundDrawable(null);
        return;
    L5:
        ViewGroup.LayoutParams r8 = this.f.getLayoutParams();
        Intrinsics.f(r8, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        ConstraintLayout.LayoutParams r9 = (ConstraintLayout.LayoutParams) r8;
        ((ViewGroup.MarginLayoutParams) r9).height = 0;
        r9.i = this.m.g.getId();
        r9.k = 0;
        ((ViewGroup.MarginLayoutParams) r9).bottomMargin = CommonExtensionsKt.d(20).intValue();
        this.f.setUpLineSpacing(1);
        this.f.setShowLineCount(3);
        com.yy.weight.extensions.k.E(this.d);
        com.yy.weight.extensions.k.Y(this.h);
        YYLinearLayout r10 = this.m.g;
        Intrinsics.checkNotNullExpressionValue(r10, "binding.songNameLayout");
        com.yy.weight.extensions.k.Y(r10);
        setBackgroundResource(R.drawable.shape_ktv_panel_bg);
        post(new v(this));
    }

    private static final void J3(KTVSingerSingingPanelView r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        a r2 = r1.l;
        if (r2 == null) goto L6;
        r2.n();
        return;
    }

    public static /* synthetic */ void r3(KTVSingerSingingPanelView r0) {
        B3(r0);
    }

    public static /* synthetic */ void s3(KTVSingerSingingPanelView r0) {
        J3(r0);
    }

    private final void u3() {
        KTVLyricView r0 = this.f;
        r0.setCurrentColor(com.yy.base.utils.i.e("#00FFFE"));
        r0.setLrcCurrentTextSize(w0.d(14.0f));
        r0.setNormalColor(com.yy.base.utils.i.e("#ffffff"));
        r0.setLrcNormalTextSize(w0.d(12.0f));
        r0.C();
        a r1 = this.l;
        if (r1 == null) goto L5;
        boolean r2 = r1.l();
    L6:
        H3(r2);
        return;
    L5:
        r2 = false;
        goto L6
    }

    public final void C3(boolean r3) {
        YYLinearLayout r0 = this.g;
        if (r0 == null) goto L9;
        if (r3 == false) goto L7;
        int r1 = 0;
    L8:
        r0.setVisibility(r1);
        goto L9
    L7:
        r1 = 8;
    L9:
        if (r3 == false) goto L13;
        AlphaAnimation r4 = new AlphaAnimation(1.0f, 0.5f);
        r4.setDuration(850);
        r4.setFillBefore(true);
        r4.setInterpolator(new LinearInterpolator());
        r4.setRepeatCount(-1);
        r4.setRepeatMode(2);
        YYImageView r2 = this.m.d;
        if (r2 == null) goto L17;
        r2.startAnimation(r4);
        return;
    L17:
        return;
    L13:
        YYImageView r5 = this.m.d;
        if (r5 == null) goto L19;
        r5.clearAnimation();
        return;
    }

    public final void D3(int r4, int r5) {
        this.f.F(r4);
        if (r5 != 0) goto L5;
        return;
    L5:
        this.h.setProgress((int) ((r4 / r5) * 100));
    }

    public final void destroy() {
    }

    @NotNull
    public Point getAvatarPoint() {
        int[] r0 = new int[2];
        com.yy.weight.f.a.a(this, false, r0);
        return new Point(r0[0], r0[1]);
    }

    public final boolean getMIsShowing() {
        return this.j;
    }

    @Nullable
    public final a getMSingSongListener() {
        return this.l;
    }

    @NotNull
    public final KTVLyricView getSingerLyricView() {
        return this.f;
    }

    @NotNull
    public final TextView getSingerNameView() {
        return this.d;
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.hiyo.ktvtool.panel.view.a
    public boolean isShowing() {
        return this.j;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(@NotNull View r3) {
        Intrinsics.checkNotNullParameter(r3, "v");
        if (r3.getId() != R.id.layout_avatar) goto L8;
        a r4 = this.l;
        if (r4 == null) goto L9;
        r4.a(this.k);
        return;
    L9:
        return;
    }

    @Override // com.yy.hiyo.ktvtool.panel.view.a
    public void q4(boolean r2) {
        if (this.i != r2) goto L5;
        return;
    L5:
        this.i = r2;
        this.f.setIsPause(r2);
    }

    public final void setMSingSongListener(@Nullable a r1) {
        this.l = r1;
    }

    public final boolean t3() {
        return this.f.n();
    }

    @Override // com.yy.hiyo.ktvtool.panel.view.a
    public void t7() {
        this.j = false;
        this.f.w();
    }

    public final void v3(@NotNull String r3) {
        Intrinsics.checkNotNullParameter(r3, "filePath");
        if (TextUtils.isEmpty(r3) == true) goto L6;
        this.f.u(new File(r3));
        return;
    }

    public final void w3(@NotNull String r2, @NotNull String r3, @NotNull String r4, long r5) {
        Intrinsics.checkNotNullParameter(r2, "songName");
        Intrinsics.checkNotNullParameter(r3, "singerName");
        Intrinsics.checkNotNullParameter(r4, "avatarUrl");
        this.m.i.setText(r2);
        this.f.setSongNameShow(r2);
        this.d.setText(r3);
        this.k = r5;
    }

    public final void y3(boolean r1) {
        H3(r1);
    }

    public void z3(boolean r1, boolean r2) {
        this.j = true;
        this.i = r2;
        this.f.setIsPause(r2);
        post(new w(this));
    }
}
