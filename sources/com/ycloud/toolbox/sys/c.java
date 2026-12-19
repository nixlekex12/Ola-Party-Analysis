package com.ycloud.toolbox.sys;

import android.os.Environment;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes5.dex */
public class c {
    private static c c;
    private static final File d = null;
    private ArrayList<String> a;
    private b b;

    static {
        StringBuilder r1 = new StringBuilder();
        r1.append(Environment.getRootDirectory().getAbsoluteFile());
        String r2 = File.separator;
        r1.append(r2);
        r1.append("etc");
        r1.append(r2);
        r1.append("vold.fstab");
        d = new File(r1.toString());
    }

    public c() {
        this.a = new ArrayList();
    }

    private b b(int r3) {
        if (this.b != null) goto L15;
        this.b = new b();
    L15:
        e();     // Catch: IOException -> L7
    L10:
        if (r3 < this.a.size()) goto L13;
        return null;
    L13:
        String[] r4 = this.a.get(r3).split(" ");
        this.b.b(r4[1]);
        this.b.c(r4[3]);
        this.b.d(r4[2]);
        this.b.e(r4[4]);
        return this.b;
    L7:
        e = move-exception;
        e.printStackTrace();
        goto L10
    }

    public static c c() {
        if (c != null) goto L15;
        monitor-enter(c.class);
    L11:
        th = move-exception;
        throw th;
    L7:
        if (c != null) goto L9;
        c = new c();     // Catch: Throwable -> L11
    L9:
        monitor-exit(c.class);     // Catch: Throwable -> L11
    L15:
        return c;
    }

    private void e() throws IOException {
        this.a.clear();
        BufferedReader r0 = new BufferedReader(new FileReader(d));
    L3:
        String r1 = r0.readLine();
        if (r1 == null) goto L8;
        if (r1.startsWith("dev_mount") == false) goto L3;
        this.a.add(r1);
        goto L3
    L8:
        r0.close();
        this.a.trimToSize();
    }

    public b a() {
        return b(1);
    }

    public b d() {
        return b(0);
    }
}
