package com.yy.hiyo.record.common.mtv.lyric;

import android.app.Activity;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.RelativeLayout;
import com.live.party.R;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYRelativeLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.ToastUtils;
import com.yy.framework.core.ui.DefaultWindow;
import com.yy.framework.core.ui.StatusBarManager;
import com.yy.framework.core.ui.l;
import com.yy.hiyo.record.common.component.j;
import com.yy.hiyo.record.common.mtv.lyric.widget.ClipLyricView;
import com.yy.hiyo.record.data.LyricClipInfo;
import com.yy.hiyo.record.data.MusicInfo;
import com.yy.hiyo.record.data.g;
import com.yy.hiyo.videorecord.databinding.e;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.j0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.o;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class c extends YYConstraintLayout {

    @NotNull
    private final ClipLyricPresenter d;

    @Nullable
    private final j f;

    @Nullable
    private l g;

    @Nullable
    private DefaultWindow h;

    @Nullable
    private MusicInfo i;

    @NotNull
    private final e j;

    public static final class a extends l.f {
        a() {
        }

        @Override // com.yy.framework.core.ui.l.f, com.yy.framework.core.ui.l.e
        public void o9(@Nullable l r1) {
            super.o9(r1);
        }
    }

    public c(@NotNull Context r4, @NotNull ClipLyricPresenter r5, @Nullable j r6) {
        Intrinsics.checkNotNullParameter(r4, "context");
        Intrinsics.checkNotNullParameter(r5, "mPresenter");
        super(r4);
        this.d = r5;
        this.f = r6;
        Context r7 = getContext();
        Intrinsics.checkNotNullExpressionValue(r7, "context");
        LayoutInflater r8 = LayoutInflater.from(r7);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r8, "from(context)");     // Catch: Exception -> L5
        e r9 = e.c(r8, this, true);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r9, "bindingInflate(this, Lay…ricPanelBinding::inflate)");
        this.j = r9;
        u3();
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r7, e);
        LayoutInflater r10 = LayoutInflater.from(r7);
        Intrinsics.checkNotNullExpressionValue(r10, "from(context)");
        r9 = e.c(r10, this, true);
        goto L7
    }

    public static /* synthetic */ void r3(c r0, View r1) {
        v3(r0, r1);
    }

    public static /* synthetic */ void s3(c r0, View r1) {
        w3(r0, r1);
    }

    private final void t(DefaultWindow r3) {
        if (this.g == null) goto L6;
        r3.getPanelLayer().jc(this.g, true);
        this.g = null;
        return;
    }

    private final void t3() {
        YYTextView r0 = this.j.f;
        MusicInfo r1 = this.i;
        String r2 = null;
        if (r1 == null) goto L5;
        String r3 = r1.getSongName();
    L6:
        r0.setText(r3);
        ClipLyricPresenter r4 = this.d;
        MusicInfo r5 = this.i;
        if (r5 == null) goto L9;
        r2 = r5.getLocalLyric();
    L9:
        List<g> r6 = r4.Xe(r2);
        MusicInfo r7 = this.i;
        int r8 = -1;
        int r9 = 0;
        if (r7 == null) goto L16;
        LyricClipInfo r10 = r7.getClipInfo();
        if (r10 == null) goto L16;
        if (r10.endLine != (-1)) goto L16;
        boolean r11 = true;
    L17:
        if (r11 == true) goto L29;
        ClipLyricView r12 = this.j.d;
        MusicInfo r13 = this.i;
        if (r13 == null) goto L23;
        LyricClipInfo r14 = r13.getClipInfo();
        if (r14 == null) goto L23;
        r9 = r14.startLine;
    L23:
        MusicInfo r15 = this.i;
        if (r15 == null) goto L28;
        LyricClipInfo r16 = r15.getClipInfo();
        if (r16 == null) goto L28;
        r8 = r16.endLine;
    L28:
        r12.Cc(r6, r9, r8);
        return;
    L29:
        this.j.d.setLyricData(r6);
        return;
    L16:
        r11 = false;
        goto L17
    L5:
        r3 = null;
        goto L6
    }

    private final void u3() {
        this.j.b.setOnClickListener(new com.yy.hiyo.record.common.mtv.lyric.a(this));
        this.j.c.setOnClickListener(new b(this));
        YYRelativeLayout r0 = this.j.g;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.titleLayout");
        y3(r0);
    }

    private static final void v3(c r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        DefaultWindow r2 = r0.h;
        if (r2 == null) goto L5;
        r0.t(r2);
    L5:
        com.yy.hiyo.videorecord.utils.a.a.f("MTV_part_crop_page_back");
    }

    private static final void w3(c r6, View r7) {
        Intrinsics.checkNotNullParameter(r6, "this$0");
        ClipLyricView r8 = r6.j.d;
        MusicInfo r0 = r6.i;
        if (r0 == null) goto L5;
        long r1 = r0.getDurationInSec();
    L6:
        LyricClipInfo r9 = r8.xc(r1);
        if (r9 == null) goto L9;
        long r2 = r9.clipTotalTime;
    L11:
        if (r2 >= 5000) goto L14;
        ToastUtils.l(r6.getContext(), R.string.clip_lyric_too_short);
        return;
    L14:
        ToastUtils.l(r6.getContext(), R.string.clip_lyric_success);
        MusicInfo r3 = r6.i;
        if (r3 == null) goto L18;
        Intrinsics.e(r9);
        r3.setClipInfo(r9);
    L18:
        m.l("CameraEntryComponent", "beginMs: " + r9.startTime + "  length: " + r9.clipTotalTime, new Object[0]);
        MusicInfo r4 = r6.i;
        if (r4 == null) goto L23;
        j r5 = r6.f;
        if (r5 == null) goto L23;
        r5.setSelectMusicEntry(r4);
    L23:
        DefaultWindow r10 = r6.h;
        if (r10 == null) goto L26;
        r6.t(r10);
    L26:
        com.yy.hiyo.videorecord.utils.a.a.c(j0.k(new Pair[]{o.a("function_id", "MTV_part_crop_page_submit"), o.a("selected_line", String.valueOf((r9.endLine - r9.startLine) + 1)), o.a("selected_time", String.valueOf(r9.clipTotalTime / ((long) 1000)))}));
        return;
    L9:
        r2 = -1;
        goto L11
    L5:
        r1 = 0;
        goto L6
    }

    private final void y3(View r3) {
        StatusBarManager.INSTANCE.offsetView((Activity) getContext(), r3);
    }

    @NotNull
    public final ClipLyricPresenter getMPresenter() {
        return this.d;
    }

    @Nullable
    public final j getUiPresenter() {
        return this.f;
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void x(@NotNull DefaultWindow r4) {
        Intrinsics.checkNotNullParameter(r4, "window");
        this.h = r4;
        RelativeLayout.LayoutParams r0 = new RelativeLayout.LayoutParams(-1, -1);
        if (this.g != null) goto L5;
        l r1 = new l(getContext());
        this.g = r1;
        Intrinsics.e(r1);
        l r2 = this.g;
        Intrinsics.e(r2);
        r1.setShowAnim(r2.createBottomShowAnimation());
        l r3 = this.g;
        Intrinsics.e(r3);
        l r5 = this.g;
        Intrinsics.e(r5);
        r3.setHideAnim(r5.createBottomHideAnimation());
        l r6 = this.g;
        Intrinsics.e(r6);
        r6.setListener(new a());
    L5:
        l r7 = this.g;
        Intrinsics.e(r7);
        r7.setContent(this, r0);
        r4.getPanelLayer().xc(this.g, true);
        t3();
        com.yy.hiyo.videorecord.utils.a.a.f("MTV_part_crop_page_show");
    }

    @NotNull
    public final c z3(@Nullable MusicInfo r1) {
        this.i = r1;
        return this;
    }
}
