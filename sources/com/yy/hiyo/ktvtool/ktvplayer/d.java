package com.yy.hiyo.ktvtool.ktvplayer;

import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.SeekBar;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.e;
import com.yy.base.utils.i;
import com.yy.base.utils.w0;
import com.yy.framework.core.ui.svga.YYSvgaImageView;
import com.yy.hiyo.dyres.api.DyResLoader;
import com.yy.hiyo.ktvtool.databinding.j;
import com.yy.hiyo.ktvtool.widget.lyric.KTVLyricView;
import com.yy.pushsvc.BuildConfig;
import java.io.File;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.d0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class d extends YYConstraintLayout implements View.OnClickListener {

    @Nullable
    private final com.yy.hiyo.ktvtool.ktvplayer.a d;
    private boolean f;
    private int g;
    private boolean h;

    @NotNull
    private final j i;

    public static final class a implements SeekBar.OnSeekBarChangeListener {
        final /* synthetic */ d a;

        a(d r1) {
            this.a = r1;
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onProgressChanged(@Nullable SeekBar r1, int r2, boolean r3) {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStartTrackingTouch(@Nullable SeekBar r2) {
            d.s3(this.a, true);
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStopTrackingTouch(@Nullable SeekBar r3) {
            d.s3(this.a, false);
            if (r3 != null) goto L5;
            return;
        L5:
            if (r3.getMax() != r3.getProgress()) goto L9;
            com.yy.hiyo.ktvtool.ktvplayer.a r0 = d.r3(this.a);
            if (r0 == null) goto L15;
            int r4 = r3.getProgress() - 500;
        L12:
            r0.seekTo(r4);
            return;
        L15:
            return;
        L9:
            r0 = d.r3(this.a);
            if (r0 == null) goto L16;
            r4 = r3.getProgress();
            goto L12
        }
    }

    public d(@NotNull Context r3, @Nullable com.yy.hiyo.ktvtool.ktvplayer.a r4) {
        Intrinsics.checkNotNullParameter(r3, "context");
        super(r3);
        this.d = r4;
        Context r5 = getContext();
        Intrinsics.checkNotNullExpressionValue(r5, "context");
        LayoutInflater r6 = LayoutInflater.from(r5);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r6, "from(context)");     // Catch: Exception -> L5
        j r7 = j.b(r6, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r7, "bindingInflate(this, Lay…tvPlayerBinding::inflate)");
        this.i = r7;
        setBackgroundResource(R.drawable.bg_ktv_player_page);
        y3();
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r5, e);
        LayoutInflater r8 = LayoutInflater.from(r5);
        Intrinsics.checkNotNullExpressionValue(r8, "from(context)");
        r7 = j.b(r8, this);
        goto L7
    }

    private final void D3() {
    }

    public static final /* synthetic */ com.yy.hiyo.ktvtool.ktvplayer.a r3(d r0) {
        return r0.d;
    }

    public static final /* synthetic */ void s3(d r0, boolean r1) {
        r0.f = r1;
    }

    private final String u3(Integer r9) {
        if (r9 != null) goto L4;
        return "00:00";
    L4:
        if (r9.intValue() < 1000) goto L14;
        int r10 = r9.intValue() / 1000;
        int r0 = r10 % 60;
        int r1 = (r10 / 60) % 60;
        int r11 = r10 / BuildConfig.VERSION_CODE;
        if (r11 > 0) goto L9;
        d0 r12 = d0.a;
        String r13 = String.format("%02d:%02d", Arrays.copyOf(new Object[]{Integer.valueOf(r1), Integer.valueOf(r0)}, 2));
    L10:
        Intrinsics.checkNotNullExpressionValue(r13, "format(format, *args)");
        return r13;
    L9:
        d0 r6 = d0.a;
        r13 = String.format("%02d:%02d:%02d", Arrays.copyOf(new Object[]{Integer.valueOf(r11), Integer.valueOf(r1), Integer.valueOf(r0)}, 3));
        goto L10
    L14:
        return "00:00";
    }

    private final void y3() {
        this.i.k.setOnSeekBarChangeListener(new a(this));
        this.i.c.setOnClickListener(this);
        this.i.j.setOnClickListener(null);
        v3("");
        z3();
    }

    private final void z3() {
        DyResLoader r0 = DyResLoader.a;
        YYSvgaImageView r1 = this.i.d;
        com.yy.hiyo.dyres.inner.d r2 = com.yy.hiyo.ktvtool.a.e;
        Intrinsics.checkNotNullExpressionValue(r2, "ktv_panel_bg");
        r0.m(r1, r2, true);
    }

    public final void B3() {
        this.h = true;
        this.i.j.setImageResource(R.drawable.icon_ktv_player_play);
    }

    public final void C3() {
        this.h = false;
        this.i.j.setImageResource(R.drawable.icon_ktv_player_pause);
        this.i.j.setOnClickListener(this);
    }

    public final void H3(int r4) {
        this.i.f.setText(u3(Integer.valueOf(r4)));
        this.i.g.F(r4);
        this.i.b.getCircleProgressBar().d(r4, this.g);
        if (this.f == true) goto L6;
        this.i.k.setProgress(r4);
        return;
    }

    public final void J3() {
        this.i.b.jc();
    }

    public final void K3() {
        this.i.b.lc();
        this.i.g.w();
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(@NotNull View r3) {
        Intrinsics.checkNotNullParameter(r3, "v");
        if (r3.getId() != R.id.playIv) goto L13;
        if (this.h == false) goto L9;
        com.yy.hiyo.ktvtool.ktvplayer.a r4 = this.d;
        if (r4 == null) goto L18;
        r4.resume();
        return;
    L18:
        return;
    L9:
        com.yy.hiyo.ktvtool.ktvplayer.a r5 = this.d;
        if (r5 == null) goto L20;
        r5.pause();
        return;
    L20:
        return;
    L13:
        if (r3.getId() != R.id.backIv) goto L22;
        com.yy.hiyo.ktvtool.ktvplayer.a r6 = this.d;
        if (r6 == null) goto L23;
        r6.f();
        return;
    L23:
        return;
    }

    public final void setMusicBarData(@Nullable byte[] r2) {
        if (r2 == null) goto L5;
        this.i.h.setBarData(r2);
        return;
    }

    public final void setSeekBarEnable(boolean r2) {
        this.i.k.setEnabled(r2);
    }

    public final void setTotalTime(int r2) {
        this.g = r2;
        this.i.k.setMax(r2);
        this.i.n.setText(u3(Integer.valueOf(r2)));
    }

    public final void t3() {
        this.i.h.c();
    }

    public final void v3(@NotNull String r3) {
        Intrinsics.checkNotNullParameter(r3, "filePath");
        KTVLyricView r0 = this.i.g;
        r0.setCurrentColor(i.e("#31ffdb"));
        r0.setLrcCurrentTextSize(w0.d(14.0f));
        r0.setNormalColor(i.e("#ffffff"));
        r0.setLrcNormalTextSize(w0.d(12.0f));
        r0.C();
        D3();
        r0.setShowLineCount(5);
        r0.setUpLineSpacing(2);
        if (TextUtils.isEmpty(r3) == true) goto L6;
        r0.u(new File(r3));
        return;
    }

    public final void w3(@Nullable String r1, @Nullable String r2, @Nullable String r3) {
        this.i.m.setText(r1);
        this.i.b.gc(r3);
    }
}
