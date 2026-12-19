package com.ycloud.gpuimagefilter.param;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class z {
    public String a;
    public int b;

    static class a extends com.google.gson.reflect.a<List<z>> {
        a() {
        }
    }

    public z() {
    }

    public static ArrayList<Integer> a(List<z> r2) {
        if (r2 != null) goto L4;
        return null;
    L4:
        if (r2.isEmpty() == true) goto L14;
        ArrayList<Integer> r0 = new ArrayList();
        Iterator<z> r3 = r2.iterator();
    L8:
        if (r3.hasNext() == false) goto L10;
        r0.add(Integer.valueOf(r3.next().b * 1000));
        goto L8
    L10:
        return r0;
    L14:
        return null;
    }

    public static List<z> b(String r2) {
        com.google.gson.h r3 = new com.google.gson.n().a(r2).e().q("transitions");
        if (r3 == null) goto L5;
        String r4 = r3.toString();
        return (List) new com.google.gson.e().m(r4, new a().getType());
    L5:
        return null;
    }
}
