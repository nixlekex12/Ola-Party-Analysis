package tv.athena.live.vsprotocol;

import androidx.lifecycle.u;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes12.dex */
@Metadata
public interface b {
    int a(@NotNull String r1);

    void b(@NotNull String r1);

    void c(@Nullable HashMap<Integer, Float> r1);

    void d(@NotNull String r1);

    void e(float r1);

    void f(float r1);

    void g(@Nullable HashMap<Integer, Float> r1);

    void h(int r1, @NotNull Map<String, ? extends Object> r2);

    void i(float r1);

    void j(@NotNull String r1, @Nullable e r2);

    void o0(int r1);

    void observeFaceFrameData(@NotNull u<ATHFaceDetectionResult> r1);

    void removeObserveFaceFrameData(@NotNull u<ATHFaceDetectionResult> r1);
}
