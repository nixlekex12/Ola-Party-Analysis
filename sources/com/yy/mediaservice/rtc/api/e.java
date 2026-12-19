package com.yy.mediaservice.rtc.api;

import android.graphics.Bitmap;
import android.view.ViewGroup;
import com.yy.hiyo.voice.base.bean.i;
import java.util.ArrayList;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public interface e {
    void N(long r1);

    void Y(long r1, @NotNull ViewGroup r3, int r4);

    void g(@NotNull ArrayList<i> r1, @Nullable i r2, @Nullable Bitmap r3, @Nullable ViewGroup r4);

    @NotNull
    com.yy.mediaservice.c s();

    void setMultiVideoViewAmount(int r1);

    void setRemoteCanvasScaleMode(@NotNull String r1, int r2);

    void startMultiRemotePreview(@NotNull String r1, @NotNull String r2, int r3);

    void stopAllRemoteVideoStreams(boolean r1);

    void stopMultiRemotePreview(@NotNull String r1, @NotNull String r2);

    @NotNull
    com.yy.mediaservice.d t();
}
