package okhttp3.internal.concurrent;

import java.util.Arrays;
import java.util.logging.Level;
import java.util.logging.Logger;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.d0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class TaskLoggerKt {
    public static final /* synthetic */ void access$log(Task r0, TaskQueue r1, String r2) {
        log(r0, r1, r2);
    }

    @NotNull
    public static final String formatDuration(long r12) {
        if (r12 > (-999500000)) goto L7;
        StringBuilder r3 = new StringBuilder();
        long r13 = r12 - ((long) 500000000);
    L5:
        r3.append(r13 / ((long) 1000000000));
        r3.append(" s ");
        String r14 = r3.toString();
    L22:
        d0 r15 = d0.a;
        String r16 = String.format("%6s", Arrays.copyOf(new Object[]{r14}, 1));
        Intrinsics.checkNotNullExpressionValue(r16, "format(format, *args)");
        return r16;
    L7:
        if (r12 > (-999500)) goto L12;
        StringBuilder r0 = new StringBuilder();
        long r17 = r12 - ((long) 500000);
    L9:
        r0.append(r17 / ((long) 1000000));
        r0.append(" ms");
    L10:
        r14 = r0.toString();
        goto L22
    L12:
        if (r12 > 0) goto L16;
        r0 = new StringBuilder();
        long r18 = r12 - ((long) 500);
    L14:
        r0.append(r18 / ((long) 1000));
        r0.append(" µs");
        goto L10
    L16:
        if (r12 >= 999500) goto L19;
        r0 = new StringBuilder();
        r18 = r12 + ((long) 500);
        goto L14
    L19:
        if (r12 >= 999500000) goto L21;
        r0 = new StringBuilder();
        r17 = r12 + ((long) 500000);
        goto L9
    L21:
        r3 = new StringBuilder();
        r13 = r12 + ((long) 500000000);
        goto L5
    }

    private static final void log(Task r4, TaskQueue r5, String r6) {
        Logger r0 = TaskRunner.Companion.getLogger();
        StringBuilder r1 = new StringBuilder();
        r1.append(r5.getName$okhttp());
        r1.append(' ');
        d0 r7 = d0.a;
        String r8 = String.format("%-22s", Arrays.copyOf(new Object[]{r6}, 1));
        Intrinsics.checkNotNullExpressionValue(r8, "format(format, *args)");
        r1.append(r8);
        r1.append(": ");
        r1.append(r4.getName());
        r0.fine(r1.toString());
    }

    public static final <T> T logElapsed(@NotNull Task r6, @NotNull TaskQueue r7, @NotNull Function0<? extends T> r8) {
        Intrinsics.checkNotNullParameter(r6, "task");
        Intrinsics.checkNotNullParameter(r7, "queue");
        Intrinsics.checkNotNullParameter(r8, "block");
        boolean r0 = TaskRunner.Companion.getLogger().isLoggable(Level.FINE);
        if (r0 == false) goto L5;
        long r1 = r7.getTaskRunner$okhttp().getBackend().nanoTime();
        access$log(r6, r7, "starting");
    L19:
        T r9 = r8.invoke();     // Catch: Throwable -> L13
        u.b(1);
        if (r0 == false) goto L11;
        access$log(r6, r7, Intrinsics.o("finished run in ", formatDuration(r7.getTaskRunner$okhttp().getBackend().nanoTime() - r1)));
    L11:
        u.a(1);
        return r9;
    L13:
        th = move-exception;
        u.b(1);
        if (r0 == false) goto L17;
        access$log(r6, r7, Intrinsics.o("failed a run in ", formatDuration(r7.getTaskRunner$okhttp().getBackend().nanoTime() - r1)));
    L17:
        u.a(1);
        throw th;
    L5:
        r1 = -1;
        goto L19
    }

    public static final void taskLog(@NotNull Task r2, @NotNull TaskQueue r3, @NotNull Function0<String> r4) {
        Intrinsics.checkNotNullParameter(r2, "task");
        Intrinsics.checkNotNullParameter(r3, "queue");
        Intrinsics.checkNotNullParameter(r4, "messageBlock");
        if (TaskRunner.Companion.getLogger().isLoggable(Level.FINE) == false) goto L6;
        access$log(r2, r3, r4.invoke());
        return;
    }
}
