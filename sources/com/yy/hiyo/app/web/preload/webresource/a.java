package com.yy.hiyo.app.web.preload.webresource;

import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class a {
    public HashMap<String, FileItem> a;

    public a() {
        this.a = new HashMap();
    }

    public static a a(FileList r4) {
        if (r4 == null) goto L14;
        List<FileItem> r0 = r4.resources;
        if (r0 == null) goto L14;
        if (r0.size() <= 0) goto L14;
        a r1 = new a();
        HashMap<String, FileItem> r2 = r1.a;
        Iterator<FileItem> r5 = r4.resources.iterator();
    L10:
        if (r5.hasNext() == false) goto L12;
        FileItem r3 = r5.next();
        r2.put(r3.file, r3);
        goto L10
    L12:
        return r1;
    L14:
        return new a();
    }

    public synchronized long b(String r3) {
        monitor-enter(this);
        FileItem r4 = this.a.get(r3);     // Catch: Throwable -> L10
        if (r4 == null) goto L9;
        long r0 = r4.length;     // Catch: Throwable -> L10
    L7:
        monitor-exit(this);
        return r0;
    L9:
        r0 = -1;
    L10:
        th = move-exception;
        throw th;
    }
}
