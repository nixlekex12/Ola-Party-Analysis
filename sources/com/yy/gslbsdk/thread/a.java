package com.yy.gslbsdk.thread;

/* JADX INFO: loaded from: classes5.dex */
public class a implements Runnable {
    private final String a;
    private volatile b b;
    private volatile InterfaceC1001a c;

    /* JADX INFO: renamed from: com.yy.gslbsdk.thread.a$a, reason: collision with other inner class name */
    public interface InterfaceC1001a {
        void a(String r1);
    }

    public interface b {
        void a(String r1);
    }

    public a(String r1) {
        this.a = r1;
    }

    public String a() {
        return this.a;
    }

    public void b(InterfaceC1001a r1) {
        this.c = r1;
    }

    public void c(b r1) {
        this.b = r1;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.b == null) goto L6;
        this.b.a(this.a);
    L6:
        if (this.c == null) goto L9;
        this.c.a(this.a);
        return;
    }
}
