package com.yy.framework.core;

/* JADX INFO: loaded from: classes5.dex */
public class u {
    private static int id_base;

    static {
    }

    public u() {
    }

    public static int generateID() {
        int r0 = id_base;
        id_base = r0 + 1;
        return r0;
    }
}
