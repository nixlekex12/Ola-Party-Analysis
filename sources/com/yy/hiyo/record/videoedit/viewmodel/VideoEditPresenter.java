package com.yy.hiyo.record.videoedit.viewmodel;

import android.os.Handler;
import androidx.lifecycle.t;
import com.ycloud.api.common.BaseVideoView;
import com.ycloud.gpuimagefilter.filter.j0;
import com.ycloud.gpuimagefilter.utils.m;
import com.ycloud.mediaprocess.k;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.r;
import com.yy.base.utils.w1;
import com.yy.hiyo.mvp.base.BasePresenter;
import com.yy.hiyo.record.common.music.b0;
import com.yy.hiyo.record.data.MusicInfo;
import java.util.HashMap;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class VideoEditPresenter extends BasePresenter<com.yy.hiyo.mvp.base.h> implements com.yy.hiyo.record.videoedit.viewmodel.a, Runnable {

    @NotNull
    public static final a k = null;
    private j0 a;

    @NotNull
    private final k b;
    private int c;

    @NotNull
    private HashMap<String, Object> d;

    @NotNull
    private final HashMap<Integer, Object> f;
    private BaseVideoView g;

    @NotNull
    private String h;

    @NotNull
    private final t<Integer> i;
    private Handler j;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        k = new a(null);
    }

    public VideoEditPresenter() {
        k r0 = new k(com.yy.base.g.b);
        this.b = r0;
        this.c = m.a;
        this.d = new HashMap();
        this.f = new HashMap();
        this.h = "";
        this.i = new t();
        this.j = u.D();
        r0.h("", 1.0f, 0.0f);
    }

    @Override // com.yy.hiyo.record.videoedit.viewmodel.a
    public void C1(@NotNull String r4, float r5) {
        Intrinsics.checkNotNullParameter(r4, "path");
        this.d.put("0:Intensity", Float.valueOf(r5));
        j0 r1 = null;
        this.f.put(1, new String[]{r4, null});
        this.f.put(32, Float.valueOf(1.0f));
        this.f.put(64, Boolean.FALSE);
        this.f.put(2, this.d);
        j0 r6 = this.a;
        if (r6 != null) goto L5;
        Intrinsics.x("mVideoSessionWrapper");
    L6:
        r1.g(this.c, this.f);
        return;
    L5:
        r1 = r6;
        goto L6
    }

    @Override // com.yy.hiyo.record.videoedit.viewmodel.a
    public void N1(@NotNull String r5, float r6) {
        Intrinsics.checkNotNullParameter(r5, "path");
        j0 r2 = null;
        if (this.c == m.a) goto L8;
        j0 r0 = this.a;
        if (r0 != null) goto L7;
        Intrinsics.x("mVideoSessionWrapper");
        r0 = null;
    L7:
        r0.e(this.c);
    L8:
        j0 r1 = this.a;
        if (r1 != null) goto L11;
        Intrinsics.x("mVideoSessionWrapper");
    L12:
        this.c = r2.a(10, "-1");
        C1(r5, r6);
        return;
    L11:
        r2 = r1;
        goto L12
    }

    public final void Xe(@NotNull MusicInfo r8) {
        Intrinsics.checkNotNullParameter(r8, "musicInfo");
        b0 r0 = b0.a;
        String r1 = r0.l();
        if (w1.j0(r1) == true) goto L7;
        r0.r();
        return;
    L7:
        if (w1.j0(r1) == true) goto L10;
        com.yy.base.logger.m.l("VideoEditPresenter", "local is null or not exist", new Object[0]);
        return;
    L10:
        j0 r2 = this.a;
        j0 r3 = null;
        if (r2 != null) goto L13;
        Intrinsics.x("mVideoSessionWrapper");
        r2 = null;
    L13:
        int r4 = r2.a(14, "-1");
        HashMap r5 = new HashMap();
        r5.put(1, r1);
        HashMap r6 = new HashMap();
        r6.put("0:LyricPath", r8.getLocalLyric());
        r6.put("0:StartTime", Float.valueOf(r8.getClipInfo().startTime / 1000.0f));
        r5.put(2, r6);
        j0 r9 = this.a;
        if (r9 != null) goto L16;
        Intrinsics.x("mVideoSessionWrapper");
    L17:
        r3.g(r4, r5);
        return;
    L16:
        r3 = r9;
        goto L17
    }

    public final void Ye(@NotNull BaseVideoView r3) {
        Intrinsics.checkNotNullParameter(r3, "videoView");
        this.g = r3;
        j0 r0 = r3.getPlayerFilterSessionWrapper();
        Intrinsics.checkNotNullExpressionValue(r0, "videoView.playerFilterSessionWrapper");
        this.a = r0;
        r3.setVFilters(this.b);
    }

    @Override // com.yy.hiyo.record.videoedit.viewmodel.a
    public void Z() {
        if (this.c == m.a) goto L8;
        j0 r0 = this.a;
        if (r0 != null) goto L7;
        Intrinsics.x("mVideoSessionWrapper");
        r0 = null;
    L7:
        r0.e(this.c);
    L8:
        this.c = m.a;
    }

    @NotNull
    public final String Ze() {
        j0 r0 = this.a;
        if (r0 != null) goto L5;
        Intrinsics.x("mVideoSessionWrapper");
        r0 = null;
    L5:
        String r1 = r0.c();
        Intrinsics.checkNotNullExpressionValue(r1, "mVideoSessionWrapper.filterConfig");
        return r1;
    }

    public final void af() {
        if (isDestroyed() == true) goto L15;
        int r0 = cf();
        int r1 = bf();
        if (r0 <= 0) goto L16;
        if (r1 > 0) goto L13;
        return;
    L13:
        this.i.n(Integer.valueOf((int) ((r1 * 100.0f) / r0)));     // Catch: Exception -> L10
        return;
    L10:
        e = move-exception;
        com.yy.base.logger.m.w("VideoEditPresenter", " TIME  EXCEPTION " + e.getMessage(), new Object[0]);
        return;
    L16:
        return;
    }

    public final int bf() {
        BaseVideoView r0 = this.g;
        if (r0 != null) goto L6;
        Intrinsics.x("mVideoView");
        r0 = null;
    L6:
        return r0.getCurrentPosition();
    }

    public final int cf() {
        BaseVideoView r0 = this.g;
        if (r0 != null) goto L6;
        Intrinsics.x("mVideoView");
        r0 = null;
    L6:
        return r0.getDuration();
    }

    @NotNull
    public final String df() {
        return this.h;
    }

    @NotNull
    public final t<Integer> ef() {
        return this.i;
    }

    @NotNull
    public final BaseVideoView ff() {
        BaseVideoView r0 = this.g;
        if (r0 != null) goto L6;
        Intrinsics.x("mVideoView");
        return null;
    L6:
        return r0;
    }

    public final void gf(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "path");
        this.h = r2;
    }

    public final void hf() {
        Handler r0 = this.j;
        if (r0 == null) goto L6;
        r0.postDelayed(this, 200);
        return;
    }

    /* JADX INFO: renamed from: if, reason: not valid java name */
    public final void m800if(@Nullable MusicInfo r9) {
        if (r9 != null) goto L5;
        this.b.h("", 1.0f, 0.0f);
        com.yy.base.logger.m.l("VideoEditPresenter", "clear Background Music", new Object[0]);
    L10:
        BaseVideoView r10 = this.g;
        if (r10 != null) goto L13;
        Intrinsics.x("mVideoView");
        r10 = null;
    L13:
        r10.setVFilters(this.b);
        return;
    L5:
        this.b.i(r9.getLocalPath(), r9.getMVideoVolume(), r9.getMBgmVolume(), (int) r9.getClipInfo().startTime);
        com.yy.base.logger.m.l("VideoEditPresenter", "Set Background Music " + r9.getLocalPath() + ' ' + r9.getMVideoVolume() + ' ' + r9.getMBgmVolume(), new Object[0]);
        if (r.e(r9.getLocalLyric()) == true) goto L10;
        if (w1.j0(r9.getLocalLyric()) == false) goto L10;
        Xe(r9);
        goto L10
    }

    public final void jf(@NotNull MusicInfo r5) {
        Intrinsics.checkNotNullParameter(r5, "musicInfo");
        BaseVideoView r0 = this.g;
        BaseVideoView r1 = null;
        if (r0 != null) goto L5;
        Intrinsics.x("mVideoView");
        r0 = null;
    L5:
        r0.setBackgroundMusicVolume(r5.getMBgmVolume());
        BaseVideoView r2 = this.g;
        if (r2 != null) goto L8;
        Intrinsics.x("mVideoView");
    L9:
        r1.setVideoVolume(r5.getMVideoVolume());
        return;
    L8:
        r1 = r2;
        goto L9
    }

    @Override // com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
        Handler r0 = this.j;
        if (r0 == null) goto L5;
        r0.removeCallbacks(this);
    L5:
        this.j = null;
    }

    @Override // com.yy.hiyo.mvp.base.BasePresenter
    public void onInit(@NotNull com.yy.hiyo.mvp.base.h r2) {
        Intrinsics.checkNotNullParameter(r2, "mvpContext");
        super.onInit(r2);
    }

    @Override // java.lang.Runnable
    public void run() {
        if (isDestroyed() == true) goto L8;
        af();
        Handler r0 = this.j;
        if (r0 == null) goto L9;
        r0.postDelayed(this, 1000);
        return;
    L9:
        return;
    }
}
