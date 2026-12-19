package kotlinx.coroutines;

import java.util.concurrent.CancellationException;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@SourceDebugExtension
public final class JobCancellationException extends CancellationException {

    @JvmField
    @NotNull
    public final transient l1 job;

    public JobCancellationException(@NotNull String r1, @Nullable Throwable r2, @NotNull l1 r3) {
        super(r1);
        this.job = r3;
        if (r2 == null) goto L6;
        initCause(r2);
        return;
    }

    public /* bridge */ /* synthetic */ Throwable createCopy() {
        return m836createCopy();
    }

    @Nullable
    /* JADX INFO: renamed from: createCopy, reason: collision with other method in class */
    public JobCancellationException m836createCopy() {
        return null;
    }

    public boolean equals(@Nullable Object r3) {
        if (r3 != this) goto L4;
    L13:
        return true;
    L4:
        if ((r3 instanceof JobCancellationException) == false) goto L12;
        JobCancellationException r4 = (JobCancellationException) r3;
        if (Intrinsics.c(r4.getMessage(), getMessage()) == false) goto L12;
        if (Intrinsics.c(r4.job, this.job) == false) goto L12;
        if (Intrinsics.c(r4.getCause(), getCause()) == true) goto L13;
    L12:
        return false;
    }

    @Override // java.lang.Throwable
    @NotNull
    public Throwable fillInStackTrace() {
        setStackTrace(new StackTraceElement[0]);
        return this;
    }

    public int hashCode() {
        String r0 = getMessage();
        Intrinsics.e(r0);
        int r1 = ((r0.hashCode() * 31) + this.job.hashCode()) * 31;
        Throwable r2 = getCause();
        if (r2 == null) goto L5;
        int r3 = r2.hashCode();
    L7:
        return r1 + r3;
    L5:
        r3 = 0;
        goto L7
    }

    @Override // java.lang.Throwable
    @NotNull
    public String toString() {
        return super.toString() + "; job=" + this.job;
    }
}
