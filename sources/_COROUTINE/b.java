package _COROUTINE;

import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@SourceDebugExtension
public final class b {

    @NotNull
    private static final String a = "_COROUTINE";

    static {
    }

    public static final /* synthetic */ StackTraceElement a(Throwable r0, String r1) {
        return b(r0, r1);
    }

    private static final StackTraceElement b(Throwable r3, String r4) {
        StackTraceElement r5 = r3.getStackTrace()[0];
        return new StackTraceElement(a + '.' + r4, "_", r5.getFileName(), r5.getLineNumber());
    }
}
