package com.bytedance.sdk.component.icD.pvs;

import java.io.Closeable;
import java.io.InputStream;

/* JADX INFO: loaded from: classes.dex */
public abstract class mnm implements Closeable {
    public mnm() {
    }

    public abstract byte[] Jd();

    public abstract Mxy NB();

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public abstract void close();

    public abstract String icD();

    public abstract long pvs();

    public abstract InputStream vG();
}
