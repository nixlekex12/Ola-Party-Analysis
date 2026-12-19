package tv.athena.live.player;

import android.content.Context;
import android.os.Looper;
import java.util.HashMap;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import tv.athena.annotation.ProguardKeepClass;

/* JADX INFO: loaded from: classes12.dex */
@Metadata
@ProguardKeepClass
public interface IAthLivePlayerEngine {
    @NotNull
    c createPlayer(@NotNull String r1, @NotNull String r2, int r3, boolean r4, boolean r5, boolean r6, boolean r7);

    void deInitialize();

    void destroyPlayer(@NotNull c r1, @NotNull String r2, @NotNull String r3, boolean r4);

    @Nullable
    Context getApplicationContext();

    void initialize(@NotNull Context r1, @NotNull String r2, long r3, int r5, @Nullable String r6, @Nullable Looper r7);

    void setVodConfigs(@Nullable HashMap<String, String> r1);

    void startDownloadMedia(@NotNull String r1, @NotNull String r2, boolean r3, boolean r4);

    void startPlayerEngine(@NotNull String r1);

    void stopDownloadMedia(@NotNull String r1, @NotNull String r2);

    void stopPlayerEngine();
}
