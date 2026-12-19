package kotlinx.coroutines;

import java.util.concurrent.CancellationException;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@SourceDebugExtension
public final class TimeoutCancellationException extends CancellationException {

    @JvmField
    @Nullable
    public final transient l1 coroutine;

    public TimeoutCancellationException(@NotNull String r2) {
        this(r2, null);
    }

    public TimeoutCancellationException(@NotNull String r1, @Nullable l1 r2) {
        super(r1);
        this.coroutine = r2;
    }

    public /* bridge */ /* synthetic */ Throwable createCopy() {
        return m837createCopy();
    }

    @NotNull
    /* JADX INFO: renamed from: createCopy, reason: collision with other method in class */
    public TimeoutCancellationException m837createCopy() {
        String r1 = getMessage();
        if (r1 != null) goto L5;
        r1 = "";
    L5:
        TimeoutCancellationException r0 = new TimeoutCancellationException(r1, this.coroutine);
        r0.initCause(this);
        return r0;
    }
}
