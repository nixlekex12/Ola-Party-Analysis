package tv.athena.klog.api;

import java.io.File;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes12.dex */
@Metadata
public interface ILogService {
    @Nullable
    String catalog();

    @NotNull
    ILogConfig config();

    @NotNull
    File[] fileLogList();

    @NotNull
    File[] fileLogList(@NotNull String r1);

    @NotNull
    File[] fileLogList(@NotNull Function1<? super File, Boolean> r1);

    void flush();

    void flush(@NotNull IKLogFlush r1);

    void flushBlocking(long r1);
}
