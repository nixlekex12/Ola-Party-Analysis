package com.yy.hiyo.share.dir;

import java.io.File;

/* JADX INFO: loaded from: classes9.dex */
public class a {
    private File a;
    private File b;

    /* JADX INFO: renamed from: com.yy.hiyo.share.dir.a$a, reason: collision with other inner class name */
    static /* synthetic */ class C2319a {
    }

    static class b {
        public static a a;

        static {
            a = new a(null);
        }
    }

    private a() {
    }

    /* synthetic */ a(C2319a r1) {
        this();
    }

    public static a a() {
        return b.a;
    }

    public File b() {
        if (this.a != null) goto L8;
        File r0 = com.yy.base.utils.filestorage.b.l().c(false, "share");
        this.a = r0;
        if (r0.exists() == true) goto L8;
        this.a.mkdirs();
    L8:
        return this.a;
    }

    public File c() {
        if (this.b != null) goto L8;
        File r1 = new File(b(), "tmp");
        this.b = r1;
        if (r1.exists() == true) goto L8;
        this.b.mkdirs();
    L8:
        return this.b;
    }
}
