package com.yy.hiyo.record.videoedit.page;

import android.content.Context;
import android.view.LayoutInflater;
import com.ycloud.api.common.BaseVideoView;
import com.ycloud.api.common.g;
import com.ycloud.common.d;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.e;
import com.yy.hiyo.mvp.base.h;
import com.yy.hiyo.mvp.base.x;
import com.yy.hiyo.record.data.MusicInfo;
import com.yy.hiyo.record.videoedit.viewmodel.VideoEditPresenter;
import com.yy.hiyo.record.videoedit.viewmodel.VideoEditUIComponentPresenter;
import com.yy.hiyo.record.videoedit.viewmodel.VideoExportPresenter;
import com.yy.hiyo.record.videoedit.viewmodel.VideoPreviewPresenter;
import com.yy.hiyo.videorecord.databinding.o;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class c extends YYFrameLayout {

    @NotNull
    public static final a f = null;

    @NotNull
    private final h a;

    @NotNull
    private final VideoPreviewPresenter b;
    private boolean c;

    @NotNull
    private final o d;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        f = new a(null);
    }

    public c(@NotNull h r4) {
        Intrinsics.checkNotNullParameter(r4, "mvpContext");
        super(r4.getContext());
        this.a = r4;
        this.b = (VideoPreviewPresenter) r4.getPresenter(VideoPreviewPresenter.class);
        Context r5 = getContext();
        Intrinsics.checkNotNullExpressionValue(r5, "context");
        LayoutInflater r1 = LayoutInflater.from(r5);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r1, "from(context)");     // Catch: Exception -> L5
        o r6 = o.b(r1, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r6, "bindingInflate(this, Lay…tPreviewBinding::inflate)");
        this.d = r6;
        jc();
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r5, e);
        LayoutInflater r7 = LayoutInflater.from(r5);
        Intrinsics.checkNotNullExpressionValue(r7, "from(context)");
        r6 = o.b(r7, this);
        goto L7
    }

    public static /* synthetic */ void gc(VideoEditPresenter r0, MusicInfo r1) {
        lc(r0, r1);
    }

    public static /* synthetic */ void hc(c r0, com.yy.hiyo.record.data.a r1) {
        mc(r0, r1);
    }

    private final void initView() {
        this.d.b.setZOrderMediaOverlay(true);
        this.d.b.c(true);
        this.d.b.setRotateDirection(true);
        VideoPreviewPresenter r0 = this.b;
        BaseVideoView r1 = this.d.b;
        Intrinsics.checkNotNullExpressionValue(r1, "binding.previewVideo");
        r0.af(r1);
        final VideoEditPresenter r2 = (VideoEditPresenter) this.a.getPresenter(VideoEditPresenter.class);
        BaseVideoView r3 = this.d.b;
        Intrinsics.checkNotNullExpressionValue(r3, "binding.previewVideo");
        r2.Ye(r3);
        ((VideoEditUIComponentPresenter) this.a.getPresenter(VideoEditUIComponentPresenter.class)).getSelectMusicLiveData().j(x.c.a(this), new com.yy.hiyo.record.videoedit.page.a(r2));
        ((VideoExportPresenter) this.a.getPresenter(VideoExportPresenter.class)).hf().j(this.a, new b(this));
    }

    private final void jc() {
        initView();
    }

    private static final void lc(VideoEditPresenter r1, MusicInfo r2) {
        Intrinsics.checkNotNullParameter(r1, "$editPresenter");
        r1.m800if(r2);
    }

    private static final void mc(c r4, com.yy.hiyo.record.data.a r5) {
        Intrinsics.checkNotNullParameter(r4, "this$0");
        m.l("VideoPreviewPage", "exportStateLiveData " + r5.b(), new Object[0]);
        long r0 = r5.b();
        if (r0 != 6) goto L6;
        r4.d.b.pause();
        return;
    L6:
        if (r0 != 5) goto L10;
        r4.d.b.start();
        return;
    }

    @NotNull
    public final h getMvpContext() {
        return this.a;
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public void onWindowInvisible() {
        super.onWindowInvisible();
        if (this.c == false) goto L7;
        BaseVideoView r0 = this.d.b;
        if (r0 == null) goto L7;
        r0.pause();
    L7:
        this.b.gf(false);
        m.l("VideoPreviewPage", "window hidden and stop vide", new Object[0]);
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public void onWindowRealVisible() {
        super.onWindowRealVisible();
        if (this.c == false) goto L7;
        BaseVideoView r0 = this.d.b;
        if (r0 == null) goto L7;
        r0.start();
    L7:
        this.b.gf(true);
        m.l("VideoPreviewPage", "window show  and start vide", new Object[0]);
    }

    public final void pc(@NotNull String r2, @NotNull String r3) {
        Intrinsics.checkNotNullParameter(r2, "videoPath");
        Intrinsics.checkNotNullParameter(r3, "coverPath");
        if (d.d().w() == true) goto L5;
        g.a();
    L5:
        this.d.b.setVideoPath(r2);
        this.d.b.updateVideoLayout(2);
        this.d.b.start();
        this.c = true;
        VideoEditPresenter r4 = (VideoEditPresenter) this.a.getPresenter(VideoEditPresenter.class);
        if (r4 == null) goto L9;
        r4.hf();
        return;
    }
}
