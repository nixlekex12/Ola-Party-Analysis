package com.yy.sdk.crashreport.anr;

import android.os.Process;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Locale;
import java.util.concurrent.ConcurrentLinkedQueue;

/* JADX INFO: loaded from: classes10.dex */
class m extends e {
    private static final ConcurrentLinkedQueue<l> k = null;
    public final SimpleDateFormat i;
    private final Thread j;

    static {
        k = new ConcurrentLinkedQueue();
    }

    m(Thread r4) {
        this.i = new SimpleDateFormat("MM-dd HH:mm:ss.SSS", Locale.US);
        this.j = r4;
    }

    @Override // com.yy.sdk.crashreport.anr.e
    protected void h() {
        ConcurrentLinkedQueue<l> r1 = k;     // Catch: Exception -> L11
        if (r1.size() < 200) goto L6;
        r1.remove().b();     // Catch: Exception -> L11
    L6:
        l r2 = l.a();     // Catch: Exception -> L11
        r2.a = Long.valueOf(System.currentTimeMillis());     // Catch: Exception -> L11
        StackTraceElement[] r3 = this.j.getStackTrace();     // Catch: Exception -> L11
        r2.b = r3;     // Catch: Exception -> L11
        if (r3.length != 0) goto L9;
        g.a().b().e("StackSampler", "Call getStackTrace fail");     // Catch: Exception -> L11
    L9:
        r1.add(r2);     // Catch: Exception -> L11
        return;
    L11:
        e = move-exception;
        g.a().b().e("StackSampler", e.getMessage());
    }

    public String o() {
        StringBuilder r1 = new StringBuilder();     // Catch: Exception -> L10
        StringBuilder r2 = new StringBuilder();     // Catch: Exception -> L10
        int r3 = Process.myPid();     // Catch: Exception -> L10
        StackTraceElement[] r4 = this.j.getStackTrace();     // Catch: Exception -> L10
        int r5 = r4.length;     // Catch: Exception -> L10
        int r6 = 0;
    L6:
        if (r6 >= r5) goto L8;
        StackTraceElement r8 = r4[r6];     // Catch: Exception -> L10
        r2.append("at ");     // Catch: Exception -> L10
        r2.append(r8.toString());     // Catch: Exception -> L10
        r2.append("\n");     // Catch: Exception -> L10
        r6 = r6 + 1;     // Catch: Exception -> L10
        goto L6
    L8:
        r1.append("----- pid " + r3 + " " + this.i.format(Long.valueOf(System.currentTimeMillis())));     // Catch: Exception -> L10
        r1.append("\n");     // Catch: Exception -> L10
        r1.append("Cmd line: com.duowan.mobile");     // Catch: Exception -> L10
        r1.append("\n");     // Catch: Exception -> L10
        r1.append(" tid=1 ");     // Catch: Exception -> L10
        r1.append("\n");     // Catch: Exception -> L10
        r1.append(" sysTid=" + r3 + " ");     // Catch: Exception -> L10
        r1.append("\n");     // Catch: Exception -> L10
        r1.append(r2);     // Catch: Exception -> L10
        r1.append("\n");     // Catch: Exception -> L10
        r1.append("----- end " + r3);     // Catch: Exception -> L10
        r1.append("\n");     // Catch: Exception -> L10
        return r1.toString();
    L10:
        e = move-exception;
        g.a().b().e("StackSampler", e.getMessage());
        return "";
    }

    public ArrayList<String> p(long r14, long r16) {
        ArrayList<String> r1 = new ArrayList();
        StringBuilder r2 = new StringBuilder();     // Catch: Exception -> L24
        StringBuilder r3 = new StringBuilder();     // Catch: Exception -> L24
        int r4 = Process.myPid();     // Catch: Exception -> L24
        Iterator<l> r5 = k.iterator();     // Catch: Exception -> L24
    L4:
        if (r5.hasNext() == false) goto L27;
        l r6 = r5.next();     // Catch: Exception -> L24
        if (r14 >= r6.a.longValue()) goto L4;
        if (r6.a.longValue() >= r16) goto L4;
        StackTraceElement[] r7 = r6.b;     // Catch: Exception -> L24
        if (r7 == null) goto L4;
        int r9 = 0;
        r2.delete(0, r2.length());     // Catch: Exception -> L24
        r3.delete(0, r3.length());     // Catch: Exception -> L24
        int r8 = r7.length;     // Catch: Exception -> L24
    L14:
        if (r9 >= r8) goto L16;
        StackTraceElement r11 = r7[r9];     // Catch: Exception -> L24
        r3.append("at ");     // Catch: Exception -> L24
        r3.append(r11.toString());     // Catch: Exception -> L24
        r3.append("\n");     // Catch: Exception -> L24
        r9 = r9 + 1;     // Catch: Exception -> L24
        goto L14
    L16:
        StringBuilder r10 = new StringBuilder();     // Catch: Exception -> L24
        r10.append("----- pid ");     // Catch: Exception -> L24
        r10.append(r4);     // Catch: Exception -> L24
        r10.append(" ");     // Catch: Exception -> L24
        r10.append(this.i.format(r6.a));     // Catch: Exception -> L20
        r2.append(r10.toString());     // Catch: Exception -> L20
        r2.append("\n");     // Catch: Exception -> L20
        r2.append("Cmd line: com.duowan.mobile");     // Catch: Exception -> L20
        r2.append("\n");     // Catch: Exception -> L20
        r2.append(" tid=1 ");     // Catch: Exception -> L20
        r2.append("\n");     // Catch: Exception -> L20
        r2.append(" sysTid=" + r4 + " ");     // Catch: Exception -> L20
        r2.append("\n");     // Catch: Exception -> L20
        r2.append(r3.toString());     // Catch: Exception -> L20
        r2.append("\n");     // Catch: Exception -> L20
        r2.append("----- end " + r4);     // Catch: Exception -> L20
        r2.append("\n");     // Catch: Exception -> L20
        r1.add(r2.toString());     // Catch: Exception -> L20
    L20:
        e = e;
    L26:
        g.a().b().e("StackSampler", e.getMessage());
    L27:
        return r1;
    L24:
        e = e;
        goto L26
    }
}
