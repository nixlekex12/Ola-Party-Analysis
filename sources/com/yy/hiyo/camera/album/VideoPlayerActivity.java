package com.yy.hiyo.camera.album;

import android.content.res.Configuration;
import android.media.MediaPlayer;
import android.net.Uri;
import android.os.Bundle;
import android.view.ViewGroup;
import android.widget.MediaController;
import android.widget.VideoView;
import com.live.party.R;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public class VideoPlayerActivity extends SimpleActivity {

    @Nullable
    private Uri s;
    private VideoView t;
    private boolean u;

    public VideoPlayerActivity() {
    }

    public static /* synthetic */ void M(MediaPlayer r0) {
        T(r0);
    }

    public static /* synthetic */ boolean N(MediaPlayer r0, int r1, int r2) {
        return V(r0, r1, r2);
    }

    public static /* synthetic */ void O(MediaPlayer r0) {
        U(r0);
    }

    public static final /* synthetic */ void P(VideoPlayerActivity r0) {
        r0.S();
    }

    public static final /* synthetic */ void Q(VideoPlayerActivity r0, Uri r1) {
        r0.s = r1;
    }

    private final void R() {
        VideoView r1 = this.t;     // Catch: Exception -> L8
        if (r1 != null) goto L6;
        Intrinsics.x("videoView");     // Catch: Exception -> L8
        r1 = null;
    L6:
        r1.stopPlayback();     // Catch: Exception -> L8
        this.u = false;     // Catch: Exception -> L8
        return;
    L8:
        com.yy.base.logger.m.d("VideoFragment", "---------------------视频stopPlayback失败...........", new Object[0]);
    }

    private final void S() {
        if (this.s != null) goto L5;
        return;
    L5:
        if (this.u == true) goto L35;
        this.u = true;
        VideoView r0 = this.t;     // Catch: Exception -> L30
        VideoView r1 = null;
        if (r0 != null) goto L12;
        Intrinsics.x("videoView");     // Catch: Exception -> L30
        r0 = null;
    L12:
        r0.setVideoURI(this.s);     // Catch: Exception -> L30
        VideoView r2 = this.t;     // Catch: Exception -> L30
        if (r2 != null) goto L15;
        Intrinsics.x("videoView");     // Catch: Exception -> L30
        r2 = null;
    L15:
        r2.setMediaController(new MediaController(this));     // Catch: Exception -> L30
        VideoView r3 = this.t;     // Catch: Exception -> L30
        if (r3 != null) goto L18;
        Intrinsics.x("videoView");     // Catch: Exception -> L30
        r3 = null;
    L18:
        r3.setOnPreparedListener(new e());     // Catch: Exception -> L30
        VideoView r4 = this.t;     // Catch: Exception -> L30
        if (r4 != null) goto L21;
        Intrinsics.x("videoView");     // Catch: Exception -> L30
        r4 = null;
    L21:
        r4.setOnCompletionListener(new f());     // Catch: Exception -> L30
        VideoView r5 = this.t;     // Catch: Exception -> L30
        if (r5 != null) goto L24;
        Intrinsics.x("videoView");     // Catch: Exception -> L30
        r5 = null;
    L24:
        r5.setOnErrorListener(new g());     // Catch: Exception -> L30
        VideoView r6 = this.t;     // Catch: Exception -> L30
        if (r6 != null) goto L27;
        Intrinsics.x("videoView");     // Catch: Exception -> L30
    L28:
        r1.start();     // Catch: Exception -> L30
        return;
    L27:
        r1 = r6;
    L30:
        this.u = false;
        com.yy.base.logger.m.d("VideoFragment", "---------------------视频播放失败...........", new Object[0]);
        return;
    }

    private static final void T(MediaPlayer r2) {
        com.yy.base.logger.m.l("VideoFragment", "--------------视频准备完毕,可以进行播放.......", new Object[0]);
    }

    private static final void U(MediaPlayer r2) {
        com.yy.base.logger.m.l("VideoFragment", "------------------视频播放完毕..........", new Object[0]);
    }

    private static final boolean V(MediaPlayer r1, int r2, int r3) {
        com.yy.base.logger.m.l("VideoFragment", "---------------------视频播放失败...........", new Object[0]);
        return false;
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(@NotNull Configuration r7) {
        Intrinsics.checkNotNullParameter(r7, "newConfig");
        super.onConfigurationChanged(r7);
        VideoView r0 = this.t;
        if (r0 != null) goto L5;
        return;
    L5:
        VideoView r4 = null;
        if (r7.orientation != 2) goto L12;
        if (r0 != null) goto L9;
        Intrinsics.x("videoView");
        r0 = null;
    L9:
        ViewGroup.LayoutParams r8 = r0.getLayoutParams();
        r8.width = -2;
        r8.height = -1;
        VideoView r1 = this.t;
        if (r1 == null) goto L16;
    L17:
        r4 = r1;
    L18:
        r4.setLayoutParams(r8);
        return;
    L16:
        Intrinsics.x("videoView");
        goto L18
    L12:
        if (r0 != null) goto L14;
        Intrinsics.x("videoView");
        r0 = null;
    L14:
        r8 = r0.getLayoutParams();
        r8.width = -1;
        r8.height = -2;
        r1 = this.t;
        if (r1 != null) goto L17;
        goto L16
    }

    @Override // com.yy.hiyo.camera.album.SimpleActivity, com.yy.hiyo.camera.album.activities.BaseSimpleActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle r2) {
        super.onCreate(r2);
        setContentView(R.layout.layout_pager_video);
        o(2, new AnonymousClass1(this));
    }

    @Override // com.yy.hiyo.camera.album.SimpleActivity, com.yy.hiyo.camera.album.activities.BaseSimpleActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        R();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onPause() {
        super.onPause();
        R();
    }
}
