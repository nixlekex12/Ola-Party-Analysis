package com.yy.sdk.crashreport.file;

import android.content.Context;
import java.io.File;

/* JADX INFO: loaded from: classes10.dex */
public class a {
    private static volatile a c;
    private b a;
    private Context b;

    static {
    }

    private a(Context r2) {
        this.b = r2;
        this.a = new b(r2);
    }

    private File b(String r3) {
        if (r3 != null) goto L6;
        return this.b.getFilesDir();
    L6:
        return new File(this.b.getFilesDir(), r3);
    }

    public static a c(Context r2) {
        if (c != null) goto L15;
        monitor-enter(a.class);
    L11:
        th = move-exception;
        throw th;
    L7:
        if (c != null) goto L9;
        c = new a(r2);     // Catch: Throwable -> L11
    L9:
        monitor-exit(a.class);     // Catch: Throwable -> L11
    L15:
        return c;
    }

    public File a(String r1, Boolean r2) {
        if (r2.booleanValue() == false) goto L11;
        if (this.a.b() == false) goto L11;
        File r3 = this.b.getExternalFilesDir(r1);
        if (r3 == null) goto L9;
        return r3;
    L9:
        return b(r1);
    L11:
        return b(r1);
    }
}
