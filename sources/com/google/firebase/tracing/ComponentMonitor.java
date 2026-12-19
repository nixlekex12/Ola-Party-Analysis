package com.google.firebase.tracing;

import com.google.firebase.components.Component;
import com.google.firebase.components.ComponentContainer;
import com.google.firebase.components.ComponentRegistrar;
import com.google.firebase.components.ComponentRegistrarProcessor;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class ComponentMonitor implements ComponentRegistrarProcessor {
    public ComponentMonitor() {
    }

    public static /* synthetic */ Object a(String r0, Component r1, ComponentContainer r2) {
        return lambda$processRegistrar$0(r0, r1, r2);
    }

    private static /* synthetic */ Object lambda$processRegistrar$0(String r0, Component r1, ComponentContainer r2) {
        FirebaseTrace.pushTrace(r0);     // Catch: Throwable -> L5
        Object r3 = r1.getFactory().create(r2);     // Catch: Throwable -> L5
        FirebaseTrace.popTrace();
        return r3;
    L5:
        th = move-exception;
        FirebaseTrace.popTrace();
        throw th;
    }

    @Override // com.google.firebase.components.ComponentRegistrarProcessor
    public List<Component<?>> processRegistrar(ComponentRegistrar r5) {
        ArrayList r0 = new ArrayList();
        Iterator<Component<?>> r6 = r5.getComponents().iterator();
    L4:
        if (r6.hasNext() == false) goto L9;
        final Component<?> r1 = r6.next();
        final String r2 = r1.getName();
        if (r2 == null) goto L8;
        r1 = r1.withFactory(new a(r2, r1));
    L8:
        r0.add(r1);
        goto L4
    L9:
        return r0;
    }
}
