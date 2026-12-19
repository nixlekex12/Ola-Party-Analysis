package com.xiaomi.push;

import java.io.PrintStream;
import java.io.PrintWriter;

/* JADX INFO: loaded from: classes4.dex */
public class cd extends Exception {
    private cm a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private cn f250a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private Throwable f251a;

    public cd() {
    }

    public cd(cm r1) {
        this.a = r1;
    }

    public cd(String r1) {
        super(r1);
    }

    public cd(String r1, Throwable r2) {
        super(r1);
        this.f251a = r2;
    }

    public cd(Throwable r1) {
        this.f251a = r1;
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        String r0 = super.getMessage();
        if (r0 != null) goto L8;
        cn r1 = this.f250a;
        if (r1 == null) goto L8;
        return r1.toString();
    L8:
        if (r0 != null) goto L13;
        cm r2 = this.a;
        if (r2 != null) goto L12;
        return r0;
    L12:
        return r2.toString();
    L13:
        return r0;
    }

    @Override // java.lang.Throwable
    public void printStackTrace() {
        printStackTrace(System.err);
    }

    @Override // java.lang.Throwable
    public void printStackTrace(PrintStream r2) {
        super.printStackTrace(r2);
        if (this.f251a == null) goto L6;
        r2.println("Nested Exception: ");
        this.f251a.printStackTrace(r2);
        return;
    }

    @Override // java.lang.Throwable
    public void printStackTrace(PrintWriter r2) {
        super.printStackTrace(r2);
        if (this.f251a == null) goto L6;
        r2.println("Nested Exception: ");
        this.f251a.printStackTrace(r2);
        return;
    }

    @Override // java.lang.Throwable
    public String toString() {
        StringBuilder r0 = new StringBuilder();
        String r1 = super.getMessage();
        if (r1 == null) goto L5;
        r0.append(r1);
        r0.append(": ");
    L5:
        cn r2 = this.f250a;
        if (r2 == null) goto L8;
        r0.append(r2);
    L8:
        cm r3 = this.a;
        if (r3 == null) goto L12;
        r0.append(r3);
    L12:
        if (this.f251a == null) goto L15;
        r0.append("\n  -- caused by: ");
        r0.append(this.f251a);
    L15:
        return r0.toString();
    }
}
