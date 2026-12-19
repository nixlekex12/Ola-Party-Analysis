package tv.athena.live.component.videoeffect;

import androidx.lifecycle.u;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import tv.athena.annotation.ProguardKeepClass;
import tv.athena.live.vsprotocol.ATHFaceDetectionResult;

/* JADX INFO: loaded from: classes12.dex */
@Metadata
@ProguardKeepClass
public interface IVideoEffectService {
    void consumeEffect(@NotNull tv.athena.live.component.videoeffect.render.a r1);

    void deInit();

    void enableDynamicBeauty(boolean r1);

    void init();

    void init(@NotNull tv.athena.live.component.videoeffect.render.b r1);

    void observeFaceFrameData(@NotNull u<ATHFaceDetectionResult> r1);

    void playARGiftEffect(@NotNull String r1, @Nullable a r2);

    void removeObserveFaceFrameData(@NotNull u<ATHFaceDetectionResult> r1);

    void setCustomVideoEffectHandler(@Nullable tv.athena.live.vsprotocol.b r1);

    void setFacePoints(@NotNull float[] r1, @NotNull float[] r2);

    void setFilterBeauty6Param(float r1);

    void setNeedDefaultFace(boolean r1);
}
