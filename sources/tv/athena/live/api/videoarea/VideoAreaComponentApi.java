package tv.athena.live.api.videoarea;

import android.graphics.Bitmap;
import android.view.ViewGroup;
import java.util.ArrayList;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import tv.athena.live.base.arch.b;

/* JADX INFO: loaded from: classes12.dex */
@Metadata
public interface VideoAreaComponentApi extends b {
    void addMultiVideo(@NotNull String r1, @NotNull String r2, int r3);

    void addVideo(@NotNull String r1, @NotNull String r2, @NotNull ViewGroup r3);

    @Override // tv.athena.live.base.arch.b
    /* synthetic */ Class<? extends b> getApiKey();

    void removeMultiVideo(@NotNull String r1, @NotNull String r2, int r3);

    void removeVideo(@NotNull String r1, @NotNull String r2);

    void switchVideoContainer(@NotNull String r1, @NotNull String r2, @NotNull ViewGroup r3);

    void updateMultiVideoViewLayoutParam(@NotNull ArrayList<VideoPositionWrapper> r1, @Nullable VideoPositionWrapper r2, @Nullable Bitmap r3, @Nullable ViewGroup r4);

    void updateVideoEncoderConfig(@NotNull LivePublishPlayType r1);
}
