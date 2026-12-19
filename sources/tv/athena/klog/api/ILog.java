package tv.athena.klog.api;

import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes12.dex */
@Metadata
public interface ILog {

    @Metadata
    public static final class DefaultImpls {
        public static /* synthetic */ void e$default(ILog r0, String r1, String r2, Throwable r3, int r4, Object r5) {
            if (r5 != null) goto L9;
            if ((r4 & 4) == 0) goto L6;
            r3 = null;
        L6:
            r0.e(r1, r2, r3);
            return;
        L9:
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: e");
        }

        public static /* synthetic */ void e$default(ILog r0, String r1, String r2, Throwable r3, Object[] r4, int r5, Object r6) {
            if (r6 != null) goto L9;
            if ((r5 & 4) == 0) goto L6;
            r3 = null;
        L6:
            r0.e(r1, r2, r3, r4);
            return;
        L9:
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: e");
        }

        public static /* synthetic */ void e$default(ILog r0, String r1, Function0 r2, Throwable r3, int r4, Object r5) {
            if (r5 != null) goto L9;
            if ((r4 & 4) == 0) goto L6;
            r3 = null;
        L6:
            r0.e(r1, r2, r3);
            return;
        L9:
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: e");
        }
    }

    void d(@NotNull String r1, @NotNull String r2);

    void d(@NotNull String r1, @NotNull String r2, @NotNull Object... r3);

    void d(@NotNull String r1, @NotNull Function0<? extends Object> r2);

    void e(@NotNull String r1, @NotNull String r2, @Nullable Throwable r3);

    void e(@NotNull String r1, @NotNull String r2, @Nullable Throwable r3, @NotNull Object... r4);

    void e(@NotNull String r1, @NotNull Function0<? extends Object> r2, @Nullable Throwable r3);

    void i(@NotNull String r1, @NotNull String r2);

    void i(@NotNull String r1, @NotNull String r2, @NotNull Object... r3);

    void i(@NotNull String r1, @NotNull Function0<? extends Object> r2);

    void logcatVisible(boolean r1);

    void v(@NotNull String r1, @NotNull String r2);

    void v(@NotNull String r1, @NotNull String r2, @NotNull Object... r3);

    void v(@NotNull String r1, @NotNull Function0<? extends Object> r2);

    void w(@NotNull String r1, @NotNull String r2);

    void w(@NotNull String r1, @NotNull String r2, @NotNull Object... r3);

    void w(@NotNull String r1, @NotNull Function0<? extends Object> r2);
}
