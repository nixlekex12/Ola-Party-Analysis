package com.apm.insight.k;

import java.io.DataOutputStream;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes.dex */
public class f extends DataOutputStream {
    public f(OutputStream r1) {
        super(r1);
    }

    public void a() {
        super.close();
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }
}
