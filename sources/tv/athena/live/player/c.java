package tv.athena.live.player;

import android.view.View;
import android.view.ViewGroup;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import tv.athena.live.player.bean.d;
import tv.athena.live.player.bean.e;

/* JADX INFO: loaded from: classes12.dex */
@Metadata
public interface c {
    void a(@NotNull String r1, boolean r2, boolean r3);

    void b(@Nullable a r1);

    void c();

    void d(int r1);

    void e();

    @Nullable
    Integer enableAudioDataIndication(@NotNull ViewGroup r1, boolean r2);

    @Nullable
    Integer enableAudioPlaySpectrum(@NotNull ViewGroup r1, boolean r2);

    @Nullable
    Integer enableRenderPcmDataCallBack(@NotNull ViewGroup r1, boolean r2, int r3, int r4);

    void f(int r1);

    void g(@NotNull e r1, @NotNull d r2);

    int h();

    @NotNull
    View i(int r1);

    @Nullable
    Boolean isHwDecodeEnabled();

    void j(@NotNull ViewGroup r1, @Nullable c r2);

    int k(boolean r1);

    void leave(int r1);

    @Nullable
    Integer setAudioPlaySpectrumInfo(@NotNull ViewGroup r1, int r2, int r3);

    @Nullable
    Integer setAudioVolumeIndication(@NotNull ViewGroup r1, int r2, int r3, int r4, int r5);

    void setAvAlignEnable(boolean r1);

    void setAvSyncStrategy(int r1);

    void setDashLiveMode(int r1);

    void setSceneId(long r1);

    void switchDefinition(int r1);

    void unregister();

    void updateCannelType(int r1, boolean r2);
}
