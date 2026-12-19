package com.yy.hiidostatis.message.bean;

import androidx.annotation.NonNull;
import com.yy.hiidostatis.inner.implementation.TaskData;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class a {
    private final int a;

    @NonNull
    private final List<TaskData> b;
    private String c;
    private byte[] d;
    private int e;
    private final String f;

    public a(List<TaskData> r2, int r3, String r4, byte[] r5, int r6) {
        if (r2 != null) goto L5;
        List<TaskData> r0 = Collections.emptyList();
    L6:
        this.b = r0;
        this.c = r4;
        this.d = r5;
        this.e = r6;
        this.a = r3;
        this.f = a(r2);
        return;
    L5:
        r0 = r2;
        goto L6
    }

    private static String a(List<TaskData> r3) {
        if (r3 != null) goto L5;
        return "";
    L5:
        StringBuilder r0 = new StringBuilder();
        Iterator<TaskData> r4 = r3.iterator();
    L7:
        if (r4.hasNext() == false) goto L9;
        TaskData r1 = r4.next();
        r0.append(r1.getAct());
        r0.append("_");
        r0.append(r1.getDataId());
        r0.append(",");
        goto L7
    L9:
        r0.setLength(r0.length() - 1);
        return r0.toString();
    }

    public byte[] b() {
        return this.d;
    }

    @NonNull
    public List<TaskData> c() {
        return this.b;
    }

    public String d() {
        return this.f;
    }

    public String e() {
        return this.c;
    }

    public boolean f() {
        if (this.a == 1) goto L7;
        return false;
    L7:
        return true;
    }

    public void g(byte[] r1) {
        this.d = r1;
    }

    public void h(int r1) {
        this.e = r1;
    }

    public void i(String r1) {
        this.c = r1;
    }
}
