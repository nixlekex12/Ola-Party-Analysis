package com.google.protobuf.nano;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class g {
    private static volatile c mapFactory;

    static /* synthetic */ class a {
    }

    private static class b implements c {
        private b() {
        }

        /* synthetic */ b(a r1) {
            this();
        }

        @Override // com.google.protobuf.nano.g.c
        public <K, V> Map<K, V> forMap(Map<K, V> r1) {
            if (r1 == null) goto L4;
            return r1;
        L4:
            return new HashMap();
        }
    }

    public interface c {
        <K, V> Map<K, V> forMap(Map<K, V> r1);
    }

    static {
        mapFactory = new b(null);
    }

    private g() {
    }

    public static c getMapFactory() {
        return mapFactory;
    }

    static void setMapFactory(c r0) {
        mapFactory = r0;
    }
}
