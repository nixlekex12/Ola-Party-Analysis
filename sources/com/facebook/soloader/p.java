package com.facebook.soloader;

import android.os.StrictMode;
import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
public abstract class p {
    public p() {
    }

    public abstract int a(String r1, int r2, StrictMode.ThreadPolicy r3) throws IOException;

    protected void b(int r1) throws IOException {
    }

    public String toString() {
        return getClass().getName();
    }
}
