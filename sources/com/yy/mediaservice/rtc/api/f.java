package com.yy.mediaservice.rtc.api;

import android.graphics.Bitmap;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import com.yy.mediaservice.rtc.bean.PreviewMode;
import com.yy.mediaservice.rtc.bean.PreviewQuality;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import tv.athena.live.api.broadcast.ILivePublishQualityListener;

/* JADX INFO: loaded from: classes10.dex */
public interface f {
    void O(int r1, int r2, @NotNull com.yy.appbase.callback.b<Bitmap> r3);

    int i(@NotNull ViewGroup r1, @NotNull com.yy.mediaservice.rtc.bean.b r2);

    void m(int r1);

    void observeLivePublishQuality(boolean r1, @Nullable ILivePublishQualityListener r2);

    void p(boolean r1);

    void q1();

    @Nullable
    Integer r(@NotNull PreviewMode r1, @NotNull PreviewQuality r2);

    void setLocalVideoMirrorMode(int r1);

    void stopLocalVideoStream(boolean r1);

    void stopPreview();

    void switchFrontCamera(boolean r1);

    void x(@NotNull FragmentActivity r1, @Nullable com.yy.appbase.callback.b<Boolean> r2);
}
