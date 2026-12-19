package com.yy.mediaservice.rtccomponent;

import android.graphics.Bitmap;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import com.yy.mediaservice.rtc.bean.PreviewMode;
import com.yy.mediaservice.rtc.bean.PreviewQuality;
import java.util.ArrayList;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import tv.athena.live.api.broadcast.IBroadcastComponentApi;
import tv.athena.live.api.broadcast.ILivePublishQualityListener;

/* JADX INFO: loaded from: classes10.dex */
public interface e {
    void a(boolean r1);

    void b(long r1, @NotNull ViewGroup r3, int r4);

    void captureLocalScreenShot(@NotNull String r1, int r2, int r3, int r4, @NotNull IBroadcastComponentApi.SnapshotListener r5);

    void g(@NotNull ArrayList<com.yy.hiyo.voice.base.bean.i> r1, @Nullable com.yy.hiyo.voice.base.bean.i r2, @Nullable Bitmap r3, @Nullable ViewGroup r4);

    int i(@NotNull ViewGroup r1, @NotNull com.yy.mediaservice.rtc.bean.b r2);

    void m(int r1);

    void observeLivePublishQuality(boolean r1, @Nullable ILivePublishQualityListener r2);

    void p(boolean r1);

    @Nullable
    Integer r(@NotNull PreviewMode r1, @NotNull PreviewQuality r2);

    @Nullable
    Integer setATHRtcVideoTransConfig(@NotNull tv.athena.live.basesdk.config.a r1);

    @Nullable
    Integer setLocalVideoMirrorMode(int r1);

    void setMultiVideoViewAmount(int r1);

    @Nullable
    Integer setRemoteCanvasScaleMode(@NotNull String r1, int r2);

    void setRemotePlayType(int r1);

    @Nullable
    Integer setRtcDefaultTransIdInAuto(int r1);

    @Nullable
    Integer setSubscribeVideoTransId(@NotNull String r1, int r2);

    void startMultiRemotePreview(@NotNull String r1, @NotNull String r2, int r3);

    @Nullable
    Integer stopAllRemoteVideoStreams(boolean r1);

    @Nullable
    Integer stopLocalVideoStream(boolean r1);

    void stopMultiRemotePreview(@NotNull String r1, @NotNull String r2);

    @Nullable
    Integer stopRemoteVideoStream(@NotNull String r1, boolean r2);

    @Nullable
    Integer stopVideoPreview();

    @Nullable
    Integer switchFrontCamera(boolean r1);

    void x(@NotNull FragmentActivity r1, @Nullable com.yy.appbase.callback.b<Boolean> r2);
}
