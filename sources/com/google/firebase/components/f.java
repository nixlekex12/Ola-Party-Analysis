package com.google.firebase.components;

import com.google.firebase.inject.Deferred;
import com.google.firebase.inject.Provider;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class f {
    public static Object a(ComponentContainer r0, Qualified r1) {
        Provider r2 = r0.getProvider(r1);
        if (r2 != null) goto L7;
        return null;
    L7:
        return r2.get();
    }

    public static Object b(ComponentContainer r0, Class r1) {
        return r0.get(Qualified.unqualified(r1));
    }

    public static Deferred c(ComponentContainer r0, Class r1) {
        return r0.getDeferred(Qualified.unqualified(r1));
    }

    public static Provider d(ComponentContainer r0, Class r1) {
        return r0.getProvider(Qualified.unqualified(r1));
    }

    public static Set e(ComponentContainer r0, Qualified r1) {
        return (Set) r0.setOfProvider(r1).get();
    }

    public static Set f(ComponentContainer r0, Class r1) {
        return r0.setOf(Qualified.unqualified(r1));
    }

    public static Provider g(ComponentContainer r0, Class r1) {
        return r0.setOfProvider(Qualified.unqualified(r1));
    }
}
