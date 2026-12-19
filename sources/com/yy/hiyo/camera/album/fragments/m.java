package com.yy.hiyo.camera.album.fragments;

import android.content.Context;
import android.content.res.Configuration;
import android.media.MediaPlayer;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.MediaController;
import android.widget.VideoView;
import com.live.party.R;
import com.yy.hiyo.camera.album.extensions.ContextKt;
import com.yy.hiyo.camera.base.ablum.models.Medium;
import java.io.File;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class m extends n {
    private View n;
    private Medium o;
    private com.yy.hiyo.camera.album.helpers.d p;
    private boolean q;
    private VideoView r;

    public m() {
    }

    public static /* synthetic */ void h(MediaPlayer r0) {
        n(r0);
    }

    public static /* synthetic */ void i(MediaPlayer r0) {
        m(r0);
    }

    public static /* synthetic */ boolean j(MediaPlayer r0, int r1, int r2) {
        return o(r0, r1, r2);
    }

    private final void k() {
        VideoView r1 = this.r;     // Catch: Exception -> L8
        if (r1 != null) goto L6;
        Intrinsics.x("videoView");     // Catch: Exception -> L8
        r1 = null;
    L6:
        r1.stopPlayback();     // Catch: Exception -> L8
        this.q = false;     // Catch: Exception -> L8
        return;
    L8:
        com.yy.base.logger.m.d("VideoFragment", "---------------------视频stopPlayback失败...........", new Object[0]);
    }

    private static final void m(MediaPlayer r2) {
        com.yy.base.logger.m.l("VideoFragment", "--------------视频准备完毕,可以进行播放.......", new Object[0]);
    }

    private static final void n(MediaPlayer r2) {
        com.yy.base.logger.m.l("VideoFragment", "------------------视频播放完毕..........", new Object[0]);
    }

    private static final boolean o(MediaPlayer r1, int r2, int r3) {
        com.yy.base.logger.m.l("VideoFragment", "---------------------视频播放失败...........", new Object[0]);
        return false;
    }

    @Override // com.yy.hiyo.camera.album.fragments.n
    public void a(boolean r1) {
        l();
    }

    public final void l() {
        if (this.q == false) goto L5;
        return;
    L5:
        this.q = true;
        Medium r1 = this.o;     // Catch: Exception -> L42
        VideoView r3 = null;
        if (r1 != null) goto L11;
        Intrinsics.x("mMedium");     // Catch: Exception -> L42
        r1 = null;
    L11:
        if (kotlin.text.h.P(r1.getPath(), "content://", false, 2, null) == false) goto L16;
        Medium r2 = this.o;     // Catch: Exception -> L42
        if (r2 != null) goto L15;
        Intrinsics.x("mMedium");     // Catch: Exception -> L42
        r2 = null;
    L15:
        Uri r4 = Uri.parse(r2.getPath());     // Catch: Exception -> L42
    L20:
        VideoView r5 = this.r;     // Catch: Exception -> L42
        if (r5 != null) goto L24;
        Intrinsics.x("videoView");     // Catch: Exception -> L42
        r5 = null;
    L24:
        r5.setVideoURI(r4);     // Catch: Exception -> L42
        VideoView r6 = this.r;     // Catch: Exception -> L42
        if (r6 != null) goto L27;
        Intrinsics.x("videoView");     // Catch: Exception -> L42
        r6 = null;
    L27:
        r6.setMediaController(new MediaController(getContext()));     // Catch: Exception -> L42
        VideoView r7 = this.r;     // Catch: Exception -> L42
        if (r7 != null) goto L30;
        Intrinsics.x("videoView");     // Catch: Exception -> L42
        r7 = null;
    L30:
        r7.setOnPreparedListener(new j());     // Catch: Exception -> L42
        VideoView r8 = this.r;     // Catch: Exception -> L42
        if (r8 != null) goto L33;
        Intrinsics.x("videoView");     // Catch: Exception -> L42
        r8 = null;
    L33:
        r8.setOnCompletionListener(new k());     // Catch: Exception -> L42
        VideoView r9 = this.r;     // Catch: Exception -> L42
        if (r9 != null) goto L36;
        Intrinsics.x("videoView");     // Catch: Exception -> L42
        r9 = null;
    L36:
        r9.setOnErrorListener(new l());     // Catch: Exception -> L42
        VideoView r10 = this.r;     // Catch: Exception -> L42
        if (r10 != null) goto L39;
        Intrinsics.x("videoView");     // Catch: Exception -> L42
    L40:
        r3.start();     // Catch: Exception -> L42
        return;
    L39:
        r3 = r10;
        goto L40
    L16:
        Medium r11 = this.o;     // Catch: Exception -> L42
        if (r11 != null) goto L19;
        Intrinsics.x("mMedium");     // Catch: Exception -> L42
        r11 = null;
    L19:
        r4 = Uri.fromFile(new File(r11.getPath()));     // Catch: Exception -> L42
    L42:
        this.q = false;
        com.yy.base.logger.m.d("VideoFragment", "---------------------视频播放失败...........", new Object[0]);
    }

    @Override // androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public void onConfigurationChanged(@NotNull Configuration r7) {
        Intrinsics.checkNotNullParameter(r7, "newConfig");
        super.onConfigurationChanged(r7);
        VideoView r0 = this.r;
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
        VideoView r1 = this.r;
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
        r1 = this.r;
        if (r1 != null) goto L17;
        goto L16
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NotNull LayoutInflater r3, @Nullable ViewGroup r4, @Nullable Bundle r5) {
        Intrinsics.checkNotNullParameter(r3, "inflater");
        this.q = false;
        Bundle r0 = getArguments();
        Intrinsics.e(r0);
        Serializable r1 = r0.getSerializable("medium");
        Intrinsics.f(r1, "null cannot be cast to non-null type com.yy.hiyo.camera.base.ablum.models.Medium");
        this.o = (Medium) r1;
        Context r2 = getContext();
        Intrinsics.e(r2);
        this.p = ContextKt.m(r2);
        View r6 = r3.inflate(R.layout.layout_pager_video, r4, false);
        Intrinsics.checkNotNullExpressionValue(r6, "inflater.inflate(R.layou…_video, container, false)");
        this.n = r6;
        if (r6 != null) goto L5;
        Intrinsics.x("mView");
        r6 = null;
    L5:
        View r7 = r6.findViewById(R.id.videoView);
        Intrinsics.checkNotNullExpressionValue(r7, "mView.findViewById(R.id.videoView)");
        this.r = (VideoView) r7;
        View r8 = this.n;
        if (r8 != null) goto L9;
        Intrinsics.x("mView");
        return null;
    L9:
        return r8;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        k();
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        k();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(@NotNull View r2, @Nullable Bundle r3) {
        Intrinsics.checkNotNullParameter(r2, "view");
        super.onViewCreated(r2, r3);
        l();
    }
}
