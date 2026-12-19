package com.yy.hiyo.record.videoedit;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.live.party.R;
import com.yy.appbase.ui.dialog.g0;
import com.yy.appbase.ui.dialog.h0;
import com.yy.appbase.ui.dialog.i0;
import com.yy.base.imageloader.g;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.r;
import com.yy.base.utils.w0;
import com.yy.base.utils.w1;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.DefaultWindow;
import com.yy.framework.core.v;
import com.yy.hiyo.mvp.base.PageMvpContext;
import com.yy.hiyo.mvp.base.h;
import com.yy.hiyo.record.data.MusicInfo;
import com.yy.hiyo.record.videoedit.component.e;
import com.yy.hiyo.record.videoedit.component.n;
import com.yy.hiyo.record.videoedit.component.q;
import com.yy.hiyo.record.videoedit.viewmodel.VideoEditPresenter;
import com.yy.hiyo.record.videoedit.viewmodel.VideoEditUIComponentPresenter;
import com.yy.hiyo.record.videoedit.viewmodel.VideoExportPresenter;
import java.io.File;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class VideoEditWindow extends DefaultWindow implements com.yy.appbase.room.b {

    @NotNull
    public static final a i = null;

    @NotNull
    private final h a;

    @NotNull
    private final com.yy.hiyo.record.videoedit.page.c b;
    private int c;

    @NotNull
    private String d;

    @Nullable
    private q f;

    @Nullable
    private n g;

    @NotNull
    private final com.yy.hiyo.videorecord.databinding.d h;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements h0 {
        final /* synthetic */ VideoEditWindow a;

        b(VideoEditWindow r1) {
            this.a = r1;
        }

        public static /* synthetic */ void a(String r0) {
            b(r0);
        }

        private static final void b(String r2) {
            Intrinsics.checkNotNullParameter(r2, "$path");
            w1.C(new File(r2));     // Catch: Exception -> L5
            return;
        L5:
            m.w("VideoEditWindow", "DELE VIDEO file fail", new Object[0]);
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public void onCancel() {
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public /* synthetic */ void onClose() {
            g0.a(this);
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public /* synthetic */ void onDismiss() {
            g0.b(this);
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public void onOk() {
            VideoEditWindow.xc(this.a).onWindowExitEvent(true);
            final String r0 = ((VideoEditPresenter) this.a.getMvpContext().getPresenter(VideoEditPresenter.class)).df();
            if (r.e(r0) == true) goto L6;
            u.q(new d(r0));
            return;
        }
    }

    static {
        i = new a(null);
    }

    public VideoEditWindow(@NotNull Context r4, @NotNull com.yy.framework.core.ui.g0 r5, @NotNull String r6) {
        Intrinsics.checkNotNullParameter(r4, "context");
        Intrinsics.checkNotNullParameter(r5, "callBacks");
        Intrinsics.checkNotNullParameter(r6, "name");
        super(r4, r5, r6);
        PageMvpContext r7 = PageMvpContext.k.c(this);
        this.a = r7;
        this.b = new com.yy.hiyo.record.videoedit.page.c(r7);
        this.c = -1;
        this.d = "0";
        ViewGroup r8 = getBaseLayer();
        Context r9 = getContext();
        Intrinsics.checkNotNullExpressionValue(r9, "context");
        LayoutInflater r1 = LayoutInflater.from(r9);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r1, "from(context)");     // Catch: Exception -> L5
        com.yy.hiyo.videorecord.databinding.d r10 = com.yy.hiyo.videorecord.databinding.d.c(r1, r8, true);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r10, "bindingInflate(baseLayer…ideoEditBinding::inflate)");
        this.h = r10;
        initView();
        Cc();
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r9, e);
        LayoutInflater r11 = LayoutInflater.from(r9);
        Intrinsics.checkNotNullExpressionValue(r11, "from(context)");
        r10 = com.yy.hiyo.videorecord.databinding.d.c(r11, r8, true);
        goto L7
    }

    private final void Ac() {
        float r0 = w0.i();
        if (((w0.f() * 1.0f) / r0) <= 1.8f) goto L6;
        this.c = (int) (r0 * 1.8f);
        ViewGroup.LayoutParams r1 = this.h.d.getLayoutParams();
        r1.height = this.c;
        this.h.d.setLayoutParams(r1);
        return;
    }

    private final void Bc() {
        this.h.m.addView(this.b, new FrameLayout.LayoutParams(-1, -1));
        this.b.pc(((VideoEditPresenter) this.a.getPresenter(VideoEditPresenter.class)).df(), "");
    }

    private final void Cc() {
        VideoEditUIComponentPresenter r0 = (VideoEditUIComponentPresenter) this.a.getPresenter(VideoEditUIComponentPresenter.class);
        r0.df(this);
        r0.cf(this);
        n r1 = new n();
        this.g = r1;
        Intrinsics.e(r1);
        r0.Xe(r1);
        r0.Xe(new e());
        q r2 = new q();
        this.f = r2;
        Intrinsics.e(r2);
        r0.Xe(r2);
        ((VideoExportPresenter) this.a.getPresenter(VideoExportPresenter.class)).hf().j(this.a, new c(this));
    }

    private static final void Ec(VideoEditWindow r4, com.yy.hiyo.record.data.a r5) {
        Intrinsics.checkNotNullParameter(r4, "this$0");
        if (r5.b() != 4) goto L6;
        v.r().a(com.yy.appbase.a.I);
        r4.mCallBacks.onWindowExitEvent(false);
        return;
    }

    private static final void Fc(VideoEditWindow r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.Ic();
    }

    private final void Jc() {
        i0 r0 = new i0.d().f(x0.k(R.string.record_again_confirm)).g(x0.k(R.string.record_exit_cancel)).j(x0.k(R.string.record_reRecord_confirm_tips)).i(1).d(new b(this)).a();
        new com.yy.framework.core.ui.dialog.frame.h(this.a.getContext()).x(r0);
    }

    private final void initView() {
        Ac();
        this.h.h.setOnClickListener(new com.yy.hiyo.record.videoedit.b(this));
    }

    public static /* synthetic */ void uc(VideoEditWindow r0, com.yy.hiyo.record.data.a r1) {
        Ec(r0, r1);
    }

    public static /* synthetic */ void wc(VideoEditWindow r0, View r1) {
        Fc(r0, r1);
    }

    public static final /* synthetic */ com.yy.framework.core.ui.g0 xc(VideoEditWindow r0) {
        return r0.mCallBacks;
    }

    public final boolean Ic() {
        Jc();
        return true;
    }

    public final int getMaxHeight() {
        return this.c;
    }

    @NotNull
    public final h getMvpContext() {
        return this.a;
    }

    @NotNull
    public final com.yy.hiyo.record.videoedit.page.c getPreViewPage() {
        return this.b;
    }

    @Override // com.yy.framework.core.ui.AbstractWindow
    public int getStatusBarColor() {
        return -16777216;
    }

    @Override // com.yy.framework.core.ui.r, com.yy.framework.core.ui.AbstractWindow
    public boolean isTranslucentBar() {
        return false;
    }

    @Override // com.yy.framework.core.ui.r, com.yy.base.memoryrecycle.views.YYFrameLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        m.l("VideoEditWindow", "onDetachedFromWindow", new Object[0]);
    }

    @Override // com.yy.framework.core.ui.r
    public void onHidden() {
        super.onHidden();
        m.l("VideoEditWindow", "onHidden", new Object[0]);
    }

    @Override // com.yy.framework.core.ui.r
    public void onShown() {
        super.onShown();
        m.l("VideoEditWindow", "onShown", new Object[0]);
        if (this.h.m.getChildCount() != 0) goto L5;
        Bc();
    L5:
        bringToFront();
    }

    @Override // com.yy.appbase.room.b
    public /* synthetic */ boolean s7() {
        return com.yy.appbase.room.a.a(this);
    }

    public final void setBundles(@NotNull Bundle r10) {
        Intrinsics.checkNotNullParameter(r10, "bundle");
        String r1 = r10.getString("extra_video_path", "");
        String r2 = r10.getString("extra_video_cover_path", "");
        MusicInfo r3 = (MusicInfo) r10.getSerializable("extra_music_info");
        long r4 = r10.getLong("extra_video_from", 4);
        String r6 = r10.getString("extra_page_source", "0");
        Intrinsics.checkNotNullExpressionValue(r6, "bundle.getString(VideoEd…r.EXTRA_PAGE_SOURCE, \"0\")");
        this.d = r6;
        q r7 = this.f;
        if (r7 == null) goto L5;
        r7.n(r6);
    L5:
        n r8 = this.g;
        if (r8 == null) goto L8;
        r8.y(this.d);
    L8:
        q r9 = this.f;
        if (r9 == null) goto L11;
        r9.m(r4);
    L11:
        ((VideoEditUIComponentPresenter) this.a.getPresenter(VideoEditUIComponentPresenter.class)).af(r4);
        com.yy.hiyo.videorecord.utils.a r5 = com.yy.hiyo.videorecord.utils.a.a;
        if (r4 != 8) goto L14;
        String r11 = "MTV_edit_page_show";
    L15:
        r5.f(r11);
        if (r3 == null) goto L22;
        if (r4 == 8) goto L19;
    L21:
        ((VideoEditUIComponentPresenter) this.a.getPresenter(VideoEditUIComponentPresenter.class)).setSelectMusicEntry(r3);
        goto L22
    L19:
        if (r3.getMCanRecordAudio() == false) goto L21;
        r3.setMVideoVolume(1.0f);
        r3.setMBgmVolume(0.1f);
    L22:
        VideoEditPresenter r12 = (VideoEditPresenter) this.a.getPresenter(VideoEditPresenter.class);
        Intrinsics.checkNotNullExpressionValue(r1, "videoPath");
        r12.gf(r1);
        ((VideoEditUIComponentPresenter) this.a.getPresenter(VideoEditUIComponentPresenter.class)).bf(r10.getInt("extra_mask_id", -1));
        if (r.e(r2) == true) goto L26;
        g.Q(this.h.c, r2);
        return;
    L26:
        return;
    L14:
        r11 = "video_editing_show";
        goto L15
    }

    public final void setMaxHeight(int r1) {
        this.c = r1;
    }
}
