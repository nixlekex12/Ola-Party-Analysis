package com.duowan.sword.plugin.javaoom.hprof;

/* JADX INFO: loaded from: classes2.dex */
public abstract class HeapDumper {
    protected final boolean soLoaded;

    public HeapDumper() {
        this.soLoaded = NativeHandler.load();
    }

    public abstract boolean dump(String r1);
}
