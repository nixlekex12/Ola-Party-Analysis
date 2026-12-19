package com.yy.hiyo.record.videoedit.viewmodel;

import android.os.Message;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.ycloud.api.common.BaseVideoView;
import com.ycloud.svplayer.MediaPlayer;
import com.yy.base.logger.m;
import com.yy.framework.core.t;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import com.yy.hiyo.mvp.base.BasePresenter;
import com.yy.hiyo.record.common.music.b0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class VideoPreviewPresenter extends BasePresenter<com.yy.hiyo.mvp.base.h> implements t {

    @NotNull
    public static final a d = null;

    @Nullable
    private BaseVideoView a;
    private boolean b;

    @NotNull
    private final b c;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements com.yy.hiyo.record.common.music.a {
        final /* synthetic */ VideoPreviewPresenter b;

        b(VideoPreviewPresenter r1) {
            this.b = r1;
        }

        @Override // com.yy.hiyo.record.common.music.a
        public void onStateChanged(int r2) {
            if (this.b.ef() == true) goto L5;
            return;
        L5:
            if (r2 != com.yy.hiyo.record.common.music.a.a.a()) goto L9;
            BaseVideoView r3 = VideoPreviewPresenter.Ze(this.b);
            if (r3 == null) goto L14;
            r3.pause();
            return;
        L14:
            return;
        L9:
            BaseVideoView r4 = VideoPreviewPresenter.Ze(this.b);
            if (r4 == null) goto L16;
            r4.start();
            return;
        }
    }

    static {
        d = new a(null);
    }

    public VideoPreviewPresenter() {
        this.c = new b(this);
    }

    public static /* synthetic */ void Xe(VideoPreviewPresenter r0, BaseVideoView r1, Message r2) {
        bf(r0, r1, r2);
    }

    public static /* synthetic */ void Ye(MediaPlayer r0) {
        cf(r0);
    }

    public static final /* synthetic */ BaseVideoView Ze(VideoPreviewPresenter r0) {
        return r0.a;
    }

    private static final void bf(VideoPreviewPresenter r1, BaseVideoView r2, Message r3) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "$videoView");
        if (r3.what != 4) goto L7;
        r1.ff();
        r2.seekTo(0);
        r2.start();
        return;
    }

    private static final void cf(MediaPlayer r2) {
        m.l("VideoPreviewPresenter", "OnRenderStart " + r2, new Object[0]);
    }

    public final void af(@NotNull final BaseVideoView r2) {
        Intrinsics.checkNotNullParameter(r2, "videoView");
        this.a = r2;
        r2.setMediaPlayerListener(new g(this, r2));
        r2.setOnRenderStartListener(new h());
    }

    public final int df() {
        BaseVideoView r0 = this.a;
        if (r0 != null) goto L7;
        return 0;
    L7:
        return r0.getDuration();
    }

    public final boolean ef() {
        return this.b;
    }

    public final void ff() {
        if (isDestroyed() == true) goto L6;
        ((VideoEditPresenter) getPresenter(VideoEditPresenter.class)).ef().n(100);
        return;
    }

    public final void gf(boolean r1) {
        this.b = r1;
    }

    @Override // com.yy.framework.core.t
    public void notify(@NotNull y r4) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.NOTIFICATION);
        if (r4.a != com.yy.framework.core.e.e) goto L17;
        Object r5 = r4.b;
        if ((r5 instanceof Boolean) == false) goto L18;
        Intrinsics.f(r5, "null cannot be cast to non-null type kotlin.Boolean");
        boolean r6 = ((Boolean) r5).booleanValue();
        m.l("VideoPreviewPresenter", "notify N_FOREGROUND_CHANGE " + r6 + ' ', new Object[0]);
        if (r6 == true) goto L9;
    L13:
        BaseVideoView r7 = this.a;
        if (r7 == null) goto L21;
        r7.pause();
        return;
    L21:
        return;
    L9:
        if (this.b == false) goto L13;
        BaseVideoView r8 = this.a;
        if (r8 == null) goto L19;
        r8.start();
        return;
    L19:
        return;
    L18:
        return;
    }

    @Override // com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
        b0.a.E(this.c);
        BaseVideoView r0 = this.a;
        if (r0 == null) goto L5;
        r0.stopPlayback();
    L5:
        z.i().t(com.yy.framework.core.e.e, this);
        m.l("VideoPreviewPresenter", "onDestroy ", new Object[0]);
    }

    @Override // com.yy.hiyo.mvp.base.BasePresenter
    public void onInit(@NotNull com.yy.hiyo.mvp.base.h r2) {
        Intrinsics.checkNotNullParameter(r2, "mvpContext");
        super.onInit(r2);
        b0.a.x(this.c);
        z.i().p(com.yy.framework.core.e.e, this);
    }
}
