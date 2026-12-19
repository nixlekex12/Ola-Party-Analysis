package com.duowan.sword.plugin.javaoom.hprof;

import android.os.Build;
import android.os.Debug;
import com.duowan.sword.plugin.s;
import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
public class ForkJvmHeapDumper extends HeapDumper {

    private static class Holder {
        private static final ForkJvmHeapDumper INSTANCE = null;

        static {
            INSTANCE = new ForkJvmHeapDumper(null);
        }

        private Holder() {
        }

        static /* bridge */ /* synthetic */ ForkJvmHeapDumper a() {
            return INSTANCE;
        }
    }

    private ForkJvmHeapDumper() {
        if (this.soLoaded == false) goto L6;
        init();
        return;
    }

    /* synthetic */ ForkJvmHeapDumper(a r1) {
        this();
    }

    private native void exitProcess();

    public static ForkJvmHeapDumper getInstance() {
        return Holder.a();
    }

    private native void init();

    private native boolean resumeAndWait(int r1);

    private native int suspendAndFork();

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.duowan.sword.plugin.javaoom.hprof.HeapDumper
    public boolean dump(String r7) {
        boolean r1 = false;
        r1 = false;
        int r2 = 0;
        r1 = false;
        s.f("OOMMonitor_ForkJvmHeapDumper", "dump " + r7, new Object[0]);
        if (this.soLoaded == true) goto L7;
        s.b("OOMMonitor_ForkJvmHeapDumper", "dump failed caused by so not loaded!", new Object[0]);
        return false;
    L7:
        if (Build.VERSION.SDK_INT <= 31) goto L24;
        s.b("OOMMonitor_ForkJvmHeapDumper", "dump failed caused by version not supported!", new Object[0]);
        return false;
    L24:
        s.f("OOMMonitor_ForkJvmHeapDumper", "before suspend and fork.", new Object[0]);     // Catch: IOException -> L19
        int r0 = suspendAndFork();     // Catch: IOException -> L19
        if (r0 != 0) goto L13;
        Debug.dumpHprofData(r7);     // Catch: IOException -> L19
        exitProcess();     // Catch: IOException -> L19
    L23:
        return r1;
    L13:
        if (r0 <= 0) goto L23;
        boolean r8 = resumeAndWait(r0);     // Catch: IOException -> L19
        s.f("OOMMonitor_ForkJvmHeapDumper", "notify from pid " + r0, new Object[0]);     // Catch: IOException -> L17
        r1 = r8;
    L17:
        e = move-exception;
        boolean r3 = r8;
        e = e;
    L21:
        s.b("OOMMonitor_ForkJvmHeapDumper", "dump failed caused by " + e.toString(), new Object[r2]);
        e.printStackTrace();
        return r3;
    L19:
        e = e;
        r3 = false;
        r2 = r1;
        goto L21
    }
}
