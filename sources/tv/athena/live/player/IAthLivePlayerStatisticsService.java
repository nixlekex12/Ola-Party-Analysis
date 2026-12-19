package tv.athena.live.player;

import android.content.Context;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import tv.athena.annotation.ProguardKeepClass;
import tv.athena.live.player.bean.d;
import tv.athena.live.player.bean.e;

/* JADX INFO: loaded from: classes12.dex */
@Metadata
@ProguardKeepClass
public interface IAthLivePlayerStatisticsService {
    void addATHLivePlayerStatistics(int r1, @Nullable tv.athena.live.player.bean.b r2);

    void addAnchorUid(int r1, @Nullable String r2);

    void doLiveingFirstAccess(int r1, int r2, @Nullable String r3);

    @Nullable
    tv.athena.live.player.bean.b getATHLivePlayerStatistics(int r1);

    void init(@Nullable String r1, @NotNull Context r2);

    void leave(int r1);

    void setGslbTime(int r1, int r2);

    void setIsSupportQuic(int r1, boolean r2);

    void setPlayerStatisticsInfo(int r1, @NotNull e r2, @NotNull d r3);

    void setPlayerUrl(int r1, @NotNull String r2);

    void setSceneId(int r1, long r2);

    void setTimeDelay(int r1, long r2, @Nullable String r4);

    void updateCannelType(int r1, boolean r2);

    void updateQxd(int r1, @NotNull String r2);
}
