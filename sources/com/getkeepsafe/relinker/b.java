package com.getkeepsafe.relinker;

import android.content.Context;
import java.io.File;

/* JADX INFO: loaded from: classes2.dex */
public class b {

    public interface a {
        void a(Context r1, String[] r2, String r3, File r4, com.getkeepsafe.relinker.c r5);
    }

    /* JADX INFO: renamed from: com.getkeepsafe.relinker.b$b, reason: collision with other inner class name */
    public interface InterfaceC0341b {
        String a(String r1);

        String[] b();

        void c(String r1);

        String d(String r1);

        void loadLibrary(String r1);
    }

    public interface c {
        void a(Throwable r1);

        void success();
    }

    public interface d {
        void log(String r1);
    }

    private b() {
    }

    public static void a(Context r1, String r2) {
        b(r1, r2, null, null);
    }

    public static void b(Context r1, String r2, String r3, c r4) {
        new com.getkeepsafe.relinker.c().f(r1, r2, r3, r4);
    }
}
