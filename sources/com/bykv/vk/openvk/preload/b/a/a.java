package com.bykv.vk.openvk.preload.b.a;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class a extends Exception {
    private List<Throwable> a;

    public a(List<Throwable> r3) {
        this.a = r3;
        if (r3.isEmpty() == false) goto L5;
        return;
    L5:
        ArrayList r0 = new ArrayList();
        Iterator<Throwable> r4 = r3.iterator();
    L7:
        if (r4.hasNext() == false) goto L9;
        a(r4.next(), r0);
        goto L7
    L9:
        setStackTrace((StackTraceElement[]) r0.toArray(new StackTraceElement[r0.size()]));
    }

    private static void a(Throwable r8, List<StackTraceElement> r9) {
    L2:
        if (r8 == null) goto L3;
        StackTraceElement[] r0 = r8.getStackTrace();
        int r1 = 0;
        int r2 = r0.length;
    L5:
        if (r1 >= r2) goto L14;
        StackTraceElement r3 = r0[r1];
        if (r1 != 0) goto L12;
        String r4 = r8.getMessage();
        StringBuilder r6 = new StringBuilder("\b\b\b\nCaused by:");
        if (r4 != null) goto L11;
        r4 = "";
    L11:
        r6.append(r4);
        r6.append("\n\t");
        r6.append(r3.getClassName());
        r9.add(new StackTraceElement(r6.toString(), r3.getMethodName(), r3.getFileName(), r3.getLineNumber()));
    L13:
        r1 = r1 + 1;
        goto L5
    L12:
        r9.add(r3);
        goto L13
    L14:
        r8 = r8.getCause();
        goto L2
    }
}
