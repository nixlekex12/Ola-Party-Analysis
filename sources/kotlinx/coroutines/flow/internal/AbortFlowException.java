package kotlinx.coroutines.flow.internal;

import java.util.concurrent.CancellationException;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@SourceDebugExtension
public final class AbortFlowException extends CancellationException {

    @JvmField
    @NotNull
    public final transient kotlinx.coroutines.flow.e<?> owner;

    public AbortFlowException(@NotNull kotlinx.coroutines.flow.e<?> r2) {
        super("Flow was aborted, no more elements needed");
        this.owner = r2;
    }

    @Override // java.lang.Throwable
    @NotNull
    public Throwable fillInStackTrace() {
        setStackTrace(new StackTraceElement[0]);
        return this;
    }
}
