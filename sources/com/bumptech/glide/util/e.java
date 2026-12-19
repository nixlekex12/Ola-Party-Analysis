package com.bumptech.glide.util;

import androidx.annotation.NonNull;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final class e {
    private static final Executor a = null;
    private static final Executor b = null;

    class a implements Executor {
        a() {
        }

        @Override // java.util.concurrent.Executor
        public void execute(@NonNull Runnable r1) {
            m.z(r1);
        }
    }

    class b implements Executor {
        b() {
        }

        @Override // java.util.concurrent.Executor
        public void execute(@NonNull Runnable r1) {
            r1.run();
        }
    }

    static {
        a = new a();
        b = new b();
    }

    public static Executor a() {
        return b;
    }

    public static Executor b() {
        return a;
    }
}
