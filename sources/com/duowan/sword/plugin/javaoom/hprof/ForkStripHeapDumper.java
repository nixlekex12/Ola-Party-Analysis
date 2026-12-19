package com.duowan.sword.plugin.javaoom.hprof;

import com.duowan.sword.plugin.s;

/* JADX INFO: loaded from: classes2.dex */
public class ForkStripHeapDumper extends HeapDumper {
    public ForkStripHeapDumper() {
    }

    @Override // com.duowan.sword.plugin.javaoom.hprof.HeapDumper
    public boolean dump(String r5) {
        s.b("OOMMonitor_ForkStripHeapDumper", "dump " + r5, new Object[0]);
        StripHprofHeapDumper r0 = new StripHprofHeapDumper();     // Catch: Exception -> L5
        r0.initStripDump();     // Catch: Exception -> L5
        r0.hprofName(r5);     // Catch: Exception -> L5
        boolean r6 = ForkJvmHeapDumper.getInstance().dump(r5);     // Catch: Exception -> L5
        s.b("OOMMonitor_ForkStripHeapDumper", "dump end", new Object[0]);     // Catch: Exception -> L5
        return r6;
    L5:
        e = move-exception;
        e.printStackTrace();
        return false;
    }
}
