package tv.athena.klog.hide.writer;

import android.os.Process;
import android.util.Log;
import java.util.Arrays;
import java.util.Queue;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import tv.athena.klog.api.IKLogFlush;

/* JADX INFO: loaded from: classes12.dex */
@Metadata
public final class b extends Thread {

    @NotNull
    private final String a;
    private final Queue<tv.athena.klog.hide.util.a> b;
    private int c;

    public b(@NotNull Queue<tv.athena.klog.hide.util.a> r2, int r3) {
        Intrinsics.g(r2, "mQueue");
        super("\u200btv.athena.klog.hide.writer.WriteLogThread");
        this.b = r2;
        this.c = r3;
        this.a = "WriteLogThread";
    }

    public final void a(@Nullable tv.athena.klog.hide.util.a r15) {
        String r0 = "";
        if (r15 != null) goto L63;
        Integer r1 = null;
    L9:
        if (r1 != null) goto L12;
    L18:
        if (r1 != null) goto L21;
    L24:
        if (r1 != null) goto L27;
    L32:
        if (r1 != null) goto L35;
    L38:
        if (r1 != null) goto L41;
    L44:
        if (r1 != null) goto L47;
    L50:
        if (r1 != null) goto L53;
    L55:
        if (r15 == null) goto L65;
        r15.z();     // Catch: UnsatisfiedLinkError -> L5
        return;
    L5:
        e = move-exception;
        String r2 = this.a;
        String r16 = e.getMessage();
        if (r16 == null) goto L61;
        r0 = r16;
    L61:
        Log.i(r2, r0);
        return;
    L65:
        return;
    L53:
        if (r1.intValue() != 6) goto L55;
        FileLog.useConsoleLog(r15.w());     // Catch: UnsatisfiedLinkError -> L5
        goto L55
    L47:
        if (r1.intValue() != 5) goto L50;
        FileLog.fileMaxSize(r15.t());     // Catch: UnsatisfiedLinkError -> L5
        goto L55
    L41:
        if (r1.intValue() != 4) goto L44;
        FileLog.level(r15.j());     // Catch: UnsatisfiedLinkError -> L5
        goto L55
    L35:
        if (r1.intValue() != 3) goto L38;
        FileLog.close();     // Catch: UnsatisfiedLinkError -> L5
        goto L55
    L27:
        if (r1.intValue() != 2) goto L32;
        FileLog.flush(true);     // Catch: UnsatisfiedLinkError -> L5
        IKLogFlush r3 = r15.g();     // Catch: UnsatisfiedLinkError -> L5
        if (r3 == null) goto L55;
        r3.callback(true);     // Catch: UnsatisfiedLinkError -> L5
        goto L55
    L21:
        if (r1.intValue() != 1) goto L24;
        FileLog.open(r15.l(), r15.n(), r15.p(), r15.j(), 0, r15.s(), r15.y());     // Catch: UnsatisfiedLinkError -> L5
        goto L55
    L12:
        if (r1.intValue() != 7) goto L18;
        if (Intrinsics.c(r15.h(), "") == false) goto L16;
        FileLog.logWrite(r15.j(), r15.u(), r15.f(), r15.i(), r15.k(), r15.r(), r15.v(), r15.m(), r15.o());     // Catch: UnsatisfiedLinkError -> L5
        goto L55
    L16:
        int r4 = r15.j();     // Catch: UnsatisfiedLinkError -> L5
        String r5 = r15.u();     // Catch: UnsatisfiedLinkError -> L5
        String r6 = r15.f();     // Catch: UnsatisfiedLinkError -> L5
        String r7 = r15.i();     // Catch: UnsatisfiedLinkError -> L5
        int r8 = r15.k();     // Catch: UnsatisfiedLinkError -> L5
        int r9 = r15.r();     // Catch: UnsatisfiedLinkError -> L5
        long r10 = r15.v();     // Catch: UnsatisfiedLinkError -> L5
        long r11 = r15.m();     // Catch: UnsatisfiedLinkError -> L5
        String r12 = r15.h();     // Catch: UnsatisfiedLinkError -> L5
        Object[] r13 = r15.e();     // Catch: UnsatisfiedLinkError -> L5
        FileLog.logWrite(r4, r5, r6, r7, r8, r9, r10, r11, tv.athena.util.extension.a.a(r12, Arrays.copyOf(r13, r13.length)));     // Catch: UnsatisfiedLinkError -> L5
        goto L55
    L63:
        r1 = Integer.valueOf(r15.x());     // Catch: UnsatisfiedLinkError -> L5
        goto L9
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        Process.setThreadPriority(this.c);
    L34:
        if (this.b.isEmpty() == false) goto L18;
        a r1 = a.i;     // Catch: Exception -> L12
        if (r1.h().tryLock() == false) goto L34;
        r1.g().await();     // Catch: Throwable -> L9
    L8:
        r1.h().unlock();     // Catch: Exception -> L12
    L9:
        th = move-exception;
        a.i.h().unlock();     // Catch: Exception -> L12
        throw th;     // Catch: Exception -> L12
    L12:
        e = move-exception;
        String r2 = this.a;     // Catch: Exception -> L24
        String r3 = e.getMessage();     // Catch: Exception -> L24
        if (r3 != null) goto L17;
        r3 = "";
    L17:
        Log.w(r2, r3);     // Catch: Exception -> L24
        goto L34
    L18:
        Queue<tv.athena.klog.hide.util.a> r4 = this.b;     // Catch: Exception -> L24
        if (r4 == null) goto L34;
        tv.athena.klog.hide.util.a r5 = r4.poll();     // Catch: Exception -> L24
        if (r5 == null) goto L34;
        a(r5);     // Catch: Exception -> L24
    L24:
        e = move-exception;
        String r6 = this.a;
        String r7 = e.getMessage();
        if (r7 != null) goto L29;
        r7 = "";
    L29:
        Log.w(r6, r7);
        goto L34
    }
}
