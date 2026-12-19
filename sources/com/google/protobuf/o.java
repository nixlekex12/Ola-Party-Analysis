package com.google.protobuf;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class o {
    static final o EMPTY_REGISTRY_LITE = null;
    static final String EXTENSION_CLASS_NAME = "com.google.protobuf.Extension";
    private static boolean doFullRuntimeInheritanceCheck = true;
    private static volatile boolean eagerlyParseMessageSets;
    private static volatile o emptyRegistry;
    private final Map<b, GeneratedMessageLite.g<?, ?>> extensionsByNumber;

    private static class a {
        static final Class<?> INSTANCE = null;

        static {
            INSTANCE = resolveExtensionClass();
        }

        private a() {
        }

        static Class<?> resolveExtensionClass() {
            return Class.forName(o.EXTENSION_CLASS_NAME);
        L4:
            return null;
        }
    }

    private static final class b {
        private final int number;
        private final Object object;

        b(Object r1, int r2) {
            this.object = r1;
            this.number = r2;
        }

        public boolean equals(Object r4) {
            if ((r4 instanceof b) == true) goto L5;
            return false;
        L5:
            b r5 = (b) r4;
            if (this.object == r5.object) goto L8;
            return false;
        L8:
            if (this.number != r5.number) goto L12;
            return true;
        L12:
            return false;
        }

        public int hashCode() {
            return (System.identityHashCode(this.object) * 65535) + this.number;
        }
    }

    static {
        EMPTY_REGISTRY_LITE = new o(true);
    }

    o() {
        this.extensionsByNumber = new HashMap();
    }

    o(o r2) {
        if (r2 != EMPTY_REGISTRY_LITE) goto L5;
        Map<b, GeneratedMessageLite.g<?, ?>> r3 = Collections.emptyMap();
    L6:
        this.extensionsByNumber = r3;
        return;
    L5:
        r3 = Collections.unmodifiableMap(r2.extensionsByNumber);
        goto L6
    }

    o(boolean r1) {
        this.extensionsByNumber = Collections.emptyMap();
    }

    public static o getEmptyRegistry() {
        o r0 = emptyRegistry;
        if (r0 == null) goto L5;
    L18:
        return r0;
    L5:
        monitor-enter(o.class);
        r0 = emptyRegistry;     // Catch: Throwable -> L15
        if (r0 == null) goto L9;
    L13:
        monitor-exit(o.class);     // Catch: Throwable -> L15
        goto L18
    L9:
        if (doFullRuntimeInheritanceCheck == false) goto L11;
        r0 = n.createEmpty();     // Catch: Throwable -> L15
    L12:
        emptyRegistry = r0;     // Catch: Throwable -> L15
        goto L13
    L11:
        r0 = EMPTY_REGISTRY_LITE;     // Catch: Throwable -> L15
    L15:
        th = move-exception;
        throw th;
    }

    public static boolean isEagerlyParseMessageSets() {
        return eagerlyParseMessageSets;
    }

    public static o newInstance() {
        if (doFullRuntimeInheritanceCheck == false) goto L6;
        return n.create();
    L6:
        return new o();
    }

    public static void setEagerlyParseMessageSets(boolean r0) {
        eagerlyParseMessageSets = r0;
    }

    public final void add(GeneratedMessageLite.g<?, ?> r5) {
        this.extensionsByNumber.put(new b(r5.getContainingTypeDefaultInstance(), r5.getNumber()), r5);
    }

    public final void add(m<?, ?> r7) {
        if (GeneratedMessageLite.g.class.isAssignableFrom(r7.getClass()) == false) goto L6;
        add((GeneratedMessageLite.g) r7);
    L6:
        if (doFullRuntimeInheritanceCheck == true) goto L8;
        return;
    L8:
        if (n.isFullRegistry(this) == true) goto L16;
        return;
    L16:
        getClass().getMethod("add", new Class[]{a.INSTANCE}).invoke(this, new Object[]{r7});     // Catch: Exception -> L12
        return;
    L12:
        e = move-exception;
        throw new IllegalArgumentException(String.format("Could not invoke ExtensionRegistry#add for %s", new Object[]{r7}), e);
    }

    public <ContainingType extends m0> GeneratedMessageLite.g<ContainingType, ?> findLiteExtensionByNumber(ContainingType r3, int r4) {
        return (GeneratedMessageLite.g) this.extensionsByNumber.get(new b(r3, r4));
    }

    public o getUnmodifiable() {
        return new o(this);
    }
}
