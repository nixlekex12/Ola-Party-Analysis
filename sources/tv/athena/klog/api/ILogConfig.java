package tv.athena.klog.api;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes12.dex */
@Metadata
public interface ILogConfig {
    void apply();

    int getPriority();

    @NotNull
    ILogConfig isCrypt(boolean r1);

    @NotNull
    ILogConfig logCacheMaxSiz(long r1);

    @NotNull
    ILogConfig logLevel(int r1);

    @NotNull
    ILogConfig logPath(@Nullable String r1);

    @NotNull
    ILogConfig logcat(boolean r1);

    @NotNull
    ILogConfig processTag(@NotNull String r1);

    @NotNull
    ILogConfig publicKey(@NotNull String r1);

    @NotNull
    ILogConfig setPriority(int r1);

    @NotNull
    ILogConfig singleLogMaxSize(int r1);
}
