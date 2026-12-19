package com.linecorp.linesdk.a;

import android.content.Context;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes4.dex */
public final class c {
    private static final com.linecorp.a.a.a.c a = null;
    private static volatile boolean b;

    private static class a implements Runnable {

        @NonNull
        private final Context a;

        a(@NonNull Context r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public final void run() {
            c.c().b(this.a);
        }
    }

    static {
        a = new com.linecorp.a.a.a.c("com.linecorp.linesdk.sharedpreference.encryptionsalt");
        b = false;
    }

    @NonNull
    public static com.linecorp.a.a.a.c a() {
        return a;
    }

    public static void b(@NonNull Context r2) {
        if (b == true) goto L6;
        b = true;
        com.yy.base.taskexecutor.hook.a.h("\u200bcom.linecorp.linesdk.a.c", "com.linecorp.linesdk.a.c#a").execute(new a(r2.getApplicationContext()));
        return;
    }

    static /* synthetic */ com.linecorp.a.a.a.c c() {
        return a;
    }
}
