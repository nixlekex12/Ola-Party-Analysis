package com.yy.hiyo.record.common.music.clip;

import android.content.Context;
import android.media.MediaMetadataRetriever;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.RelativeLayout;
import com.live.party.R;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.a1;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.DefaultWindow;
import com.yy.framework.core.ui.l;
import com.yy.hiyo.record.common.component.j;
import com.yy.hiyo.record.common.music.b0;
import com.yy.hiyo.record.data.MusicInfo;
import com.yy.hiyo.record.view.MusicWaveLayout;
import com.yy.hiyo.videorecord.databinding.h;
import com.yy.weight.extensions.k;
import java.util.Arrays;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.d0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class e extends YYConstraintLayout {

    @NotNull
    public static final a n = null;

    @NotNull
    private final MusicInfo d;

    @NotNull
    private final j f;

    @Nullable
    private DefaultWindow g;

    @Nullable
    private l h;

    @NotNull
    private String i;
    private int j;
    private float k;

    @NotNull
    private String l;

    @NotNull
    private final h m;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements MusicWaveLayout.d {
        final /* synthetic */ e a;

        b(e r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.record.view.MusicWaveLayout.d
        public void a(int r3) {
            e.y3(this.a, r3);
            e.w3(this.a).d.setText(e.v3(this.a, r3));
        }

        @Override // com.yy.hiyo.record.view.MusicWaveLayout.d
        public void b(int r2, int r3) {
            e.w3(this.a).g.t(r3);
            b0.a.A(r2);
        }
    }

    public static final class c extends l.f {
        final /* synthetic */ e a;

        c(e r1) {
            this.a = r1;
        }

        @Override // com.yy.framework.core.ui.l.f, com.yy.framework.core.ui.l.e
        public void o9(@Nullable l r1) {
            super.o9(r1);
            b0.a.C();
            e.w3(this.a).g.p();
        }
    }

    static {
        n = new a(null);
    }

    public e(@NotNull Context r4, @NotNull MusicInfo r5, @NotNull j r6) {
        Intrinsics.checkNotNullParameter(r4, "context");
        Intrinsics.checkNotNullParameter(r5, "musicInfo");
        Intrinsics.checkNotNullParameter(r6, "uiPresenter");
        super(r4);
        this.d = r5;
        this.f = r6;
        this.i = "";
        this.j = (int) r5.getClipInfo().startTime;
        this.k = 15.0f;
        this.l = "0";
        Context r7 = getContext();
        Intrinsics.checkNotNullExpressionValue(r7, "context");
        LayoutInflater r8 = LayoutInflater.from(r7);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r8, "from(context)");     // Catch: Exception -> L5
        h r9 = h.b(r8, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r9, "bindingInflate(this, Lay…ClipPageBinding::inflate)");
        this.m = r9;
        C3();
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r7, e);
        LayoutInflater r10 = LayoutInflater.from(r7);
        Intrinsics.checkNotNullExpressionValue(r10, "from(context)");
        r9 = h.b(r10, this);
        goto L7
    }

    private final String B3(int r7) {
        if (TextUtils.isEmpty(this.i) == false) goto L5;
        this.i = getResources().getString(R.string.tips_clip_music_start_pos) + ' ' + getResources().getString(R.string.string_music_duration);
    L5:
        int r8 = r7 / 1000;
        int r0 = r8 / 60;
        d0 r1 = d0.a;
        String r2 = this.i;
        Object[] r3 = new Object[2];
        r3[0] = Integer.valueOf(r0);
        if (r0 <= 0) goto L8;
        r8 = r8 % (r0 * 60);
    L8:
        r3[1] = Integer.valueOf(r8);
        String r9 = String.format(r2, Arrays.copyOf(r3, 2));
        Intrinsics.checkNotNullExpressionValue(r9, "format(format, *args)");
        return r9;
    }

    private final void C3() {
        setBackgroundColor(x0.b(R.color.record_panel_bg));
        this.m.d.setText(B3((int) this.d.getClipInfo().startTime));
        this.m.b.setOnClickListener(new com.yy.hiyo.record.common.music.clip.a(this));
        this.m.c.setOnClickListener(new com.yy.hiyo.record.common.music.clip.b(this));
    }

    private static final void D3(e r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.f.Hd();
        DefaultWindow r2 = r0.g;
        Intrinsics.e(r2);
        r0.t(r2);
        com.yy.hiyo.videorecord.utils.a.a.l("music_pg_cancel");
    }

    private static final void H3(e r2, View r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        r2.d.getClipInfo().startTime = r2.j;
        r2.f.setSelectMusicEntry(r2.d);
        DefaultWindow r4 = r2.g;
        Intrinsics.e(r4);
        r2.t(r4);
        if (Intrinsics.c(r2.l, "6") == false) goto L5;
        com.yy.hiyo.videorecord.utils.b.a.a("group_music_editing_send");
        return;
    L5:
        com.yy.hiyo.videorecord.utils.a.a.l("music_editing_send");
    }

    private static final void M3(final e r2) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        final int r0 = r2.z3(r2.d);
        u.W(new d(r2, r0));
    }

    private static final void N3(e r1, int r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.setMusicWaveArgument(r2);
    }

    public static /* synthetic */ void r3(e r0, int r1) {
        N3(r0, r1);
    }

    public static /* synthetic */ void s3(e r0) {
        M3(r0);
    }

    private final void setMusicWaveArgument(int r5) {
        this.m.g.setOnePageWidth(a1.f().m());
        this.m.g.setMusicDurtion(r5);
        this.m.g.setCutMusicDuring(this.k);
        this.m.g.setBeatData(null);
        this.m.g.setOnMusicScrollListener(new b(this));
        b0.a.u(this.d.getLocalPath());
        if (this.d.getClipInfo().startTime <= 0) goto L5;
        this.m.g.s((int) this.d.getClipInfo().startTime);
        return;
    L5:
        this.m.g.t(0);
    }

    public static /* synthetic */ void t3(e r0, View r1) {
        H3(r0, r1);
    }

    public static /* synthetic */ void u3(e r0, View r1) {
        D3(r0, r1);
    }

    public static final /* synthetic */ String v3(e r0, int r1) {
        return r0.B3(r1);
    }

    public static final /* synthetic */ h w3(e r0) {
        return r0.m;
    }

    public static final /* synthetic */ void y3(e r0, int r1) {
        r0.j = r1;
    }

    private final int z3(MusicInfo r10) {
        if (TextUtils.isEmpty(r10.getLocalPath()) == false) goto L7;
        m.w("MusicClipPanel", "Music File Not exist", new Object[0]);
    L6:
        return ((int) r10.getDurationInSec()) * 1000;
    L7:
        long r3 = System.currentTimeMillis();
        MediaMetadataRetriever r0 = new MediaMetadataRetriever();
        r0.setDataSource(r10.getLocalPath());     // Catch: Throwable -> L11 Exception -> L13
        String r5 = r0.extractMetadata(9);     // Catch: Throwable -> L11 Exception -> L13
        m.l("MusicClipPanel", "calcMusicDuring During=" + r5 + " Spend " + (System.currentTimeMillis() - r3), new Object[0]);     // Catch: Throwable -> L11 Exception -> L13
        Intrinsics.e(r5);     // Catch: Throwable -> L11 Exception -> L13
        int r11 = Integer.parseInt(r5);     // Catch: Throwable -> L11 Exception -> L13
        r0.release();
        return r11;
    L11:
        th = move-exception;
        r0.release();
        throw th;
    L13:
        e = move-exception;
        m.d("MusicClipPanel", "initMusicUI error=" + e, new Object[0]);     // Catch: Throwable -> L11
        r0.release();
        goto L6
    }

    @NotNull
    public final e J3(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "source");
        this.l = r2;
        return this;
    }

    @NotNull
    public final e K3(float r1) {
        this.k = r1;
        return this;
    }

    @NotNull
    public final e L3(boolean r2) {
        if (r2 == false) goto L5;
        YYImageView r3 = this.m.b;
        Intrinsics.checkNotNullExpressionValue(r3, "binding.clipDeleteMusicBtn");
        k.Y(r3);
    L6:
        return this;
    L5:
        YYImageView r4 = this.m.b;
        Intrinsics.checkNotNullExpressionValue(r4, "binding.clipDeleteMusicBtn");
        k.E(r4);
        goto L6
    }

    @NotNull
    public final MusicInfo getMusicInfo() {
        return this.d;
    }

    @NotNull
    public final j getUiPresenter() {
        return this.f;
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void t(@NotNull DefaultWindow r3) {
        Intrinsics.checkNotNullParameter(r3, "window");
        if (this.h == null) goto L6;
        r3.getPanelLayer().jc(this.h, true);
        this.h = null;
        return;
    }

    public final void x(@NotNull DefaultWindow r4) {
        Intrinsics.checkNotNullParameter(r4, "window");
        RelativeLayout.LayoutParams r0 = new RelativeLayout.LayoutParams(-1, w0.d(160.0f));
        r0.addRule(12);
        if (this.h != null) goto L5;
        l r1 = new l(getContext());
        this.h = r1;
        Intrinsics.e(r1);
        l r2 = this.h;
        Intrinsics.e(r2);
        r1.setShowAnim(r2.createBottomShowAnimation());
        l r3 = this.h;
        Intrinsics.e(r3);
        l r5 = this.h;
        Intrinsics.e(r5);
        r3.setHideAnim(r5.createBottomHideAnimation());
        l r6 = this.h;
        Intrinsics.e(r6);
        r6.setListener(new c(this));
    L5:
        l r7 = this.h;
        Intrinsics.e(r7);
        r7.setContent(this, r0);
        r4.getPanelLayer().xc(this.h, true);
        this.g = r4;
        u.q(new com.yy.hiyo.record.common.music.clip.c(this));
        com.yy.hiyo.videorecord.utils.a.a.l("music_pg_show");
    }
}
