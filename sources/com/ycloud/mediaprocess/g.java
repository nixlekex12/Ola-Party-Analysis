package com.ycloud.mediaprocess;

import com.ycloud.mediarecord.MediaBase;
import java.io.File;

/* JADX INFO: loaded from: classes4.dex */
public class g extends MediaBase implements d {
    public static final String h = "g";
    private int a;
    private int b;
    private double c;
    private String d;
    private String f;
    private String g;

    class a implements Runnable {
        final /* synthetic */ g a;

        a(g r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.a.h();
        }
    }

    static {
    }

    public g() {
        this.a = -1;
        this.b = -1;
        this.d = "jpg";
        setExcuteCmdId(2);
    }

    private synchronized boolean g() {
        monitor-enter(this);
    L13:
        th = move-exception;
        throw th;
    L4:
        if (this.a > 0) goto L6;
    L9:
        StringBuilder r0 = new StringBuilder();     // Catch: Throwable -> L13
        r0.append("ffmpeg -y -ss ");     // Catch: Throwable -> L13
        r0.append(this.c);     // Catch: Throwable -> L13
        r0.append(" -i \"");     // Catch: Throwable -> L13
        r0.append(this.f);     // Catch: Throwable -> L13
        r0.append("\" -f image2 -vframes 1 -qscale 1 \"");     // Catch: Throwable -> L13
        r0.append(this.g);     // Catch: Throwable -> L13
        r0.append("\"");     // Catch: Throwable -> L13
    L10:
        boolean r1 = executeCmd(r0.toString());     // Catch: Throwable -> L13
        monitor-exit(this);
        return r1;
    L6:
        if (this.b <= 0) goto L9;
        r0 = new StringBuilder();     // Catch: Throwable -> L13
        r0.append("ffmpeg -y -ss ");     // Catch: Throwable -> L13
        r0.append(this.c);     // Catch: Throwable -> L13
        r0.append(" -i \"");     // Catch: Throwable -> L13
        r0.append(this.f);     // Catch: Throwable -> L13
        r0.append("\" -f image2 -vframes 1 -qscale 1 -s ");     // Catch: Throwable -> L13
        r0.append(this.a);     // Catch: Throwable -> L13
        r0.append("x");     // Catch: Throwable -> L13
        r0.append(this.b);     // Catch: Throwable -> L13
        r0.append("\"");     // Catch: Throwable -> L13
        r0.append(this.g);     // Catch: Throwable -> L13
        r0.append("\"");     // Catch: Throwable -> L13
        goto L10
    }

    @Override // com.ycloud.mediaprocess.d
    public void a(int r1, int r2) {
        this.a = r1;
        this.b = r2;
    }

    @Override // com.ycloud.mediaprocess.d
    public void b(String r1) {
    }

    @Override // com.ycloud.mediaprocess.d
    public void c(int r1, int r2) {
    }

    @Override // com.ycloud.mediaprocess.d
    public void d(e r1) {
    }

    @Override // com.ycloud.mediaprocess.d
    public void e(int r1) {
    }

    @Override // com.ycloud.mediaprocess.d
    public void f(int r1) {
    }

    protected boolean h() {
        com.ycloud.toolbox.file.a.g(this.g);
        if (com.ycloud.toolbox.file.a.d(this.f) == true) goto L5;
        return false;
    L5:
        if (com.ycloud.toolbox.file.a.b(this.g) == false) goto L11;
        com.ycloud.toolbox.file.a.i(new File(this.g));
        return g();
    L11:
        return false;
    }

    public void i(double r1) {
        this.c = r1;
    }

    public void j() {
        com.ycloud.toolbox.thread.a.a(h).execute(new a(this));
    }

    @Override // com.ycloud.mediaprocess.d
    public void setPath(String r1, String r2) {
        this.f = r1;
        this.g = r2;
    }
}
