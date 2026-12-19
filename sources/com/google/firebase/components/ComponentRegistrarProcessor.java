package com.google.firebase.components;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public interface ComponentRegistrarProcessor {
    public static final ComponentRegistrarProcessor NOOP = null;

    static {
        NOOP = new h();
    }

    List<Component<?>> processRegistrar(ComponentRegistrar r1);
}
