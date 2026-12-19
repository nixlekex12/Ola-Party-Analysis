package com.hiyo.netlibbase;

import com.hiyo.grace.Grace;
import com.hiyo.grace.r0;
import com.hiyo.grace.s0;
import com.hiyo.grace.u;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
public final class NetLibProvider {

    @NotNull
    public static final NetLibProvider a = null;

    @NotNull
    private static final ConcurrentHashMap<String, c> b = null;

    @NotNull
    private static final ConcurrentHashMap<String, d> c = null;

    @NotNull
    private static final kotlin.j d = null;

    @Metadata
    private static final class a {

        @NotNull
        private final String a;

        @NotNull
        private final Grace b;

        public a(@NotNull String r2, @NotNull Grace r3) {
            Intrinsics.checkNotNullParameter(r2, "mName");
            Intrinsics.checkNotNullParameter(r3, "mGrace");
            this.a = r2;
            this.b = r3;
        }

        public boolean equals(@Nullable Object r4) {
            if (this != r4) goto L5;
            return true;
        L5:
            Intrinsics.f(r4, "null cannot be cast to non-null type com.hiyo.netlibbase.NetLibProvider.NetLibKey");
            a r5 = (a) r4;
            if (Intrinsics.c(this.a, r5.a) == true) goto L9;
            return false;
        L9:
            if (Intrinsics.c(this.b, r5.b) == true) goto L11;
            return false;
        L11:
            return true;
        }

        public int hashCode() {
            return (this.a.hashCode() * 31) + this.b.hashCode();
        }

        @NotNull
        public String toString() {
            return "NetLibKey(mName=" + this.a + ", mGrace=" + this.b + ')';
        }
    }

    static {
        a = new NetLibProvider();
        b = new ConcurrentHashMap();
        c = new ConcurrentHashMap();
        d = kotlin.k.b(NetLibProvider$mContextMap$2.INSTANCE);
        com.hiyo.netlibbase.bridge.a.a();
    }

    private NetLibProvider() {
    }

    private final b b(String r3, u r4, String r5) {
        a r0 = new a(r3, r4.b());
        b r1 = d().get(r0);
        if (r1 != null) goto L5;
        r1 = new b(r3, r4.b());
        d().put(r0, r1);
    L5:
        r1.C(r5);
        return r1;
    }

    private final ConcurrentHashMap<a, b> d() {
        return (ConcurrentHashMap) d.getValue();
    }

    @Nullable
    public <T> s0<T, ? extends r0<?>> a(@NotNull u r2, @NotNull r0<?> r3) {
        Intrinsics.checkNotNullParameter(r2, "context");
        Intrinsics.checkNotNullParameter(r3, "network");
        c r4 = b.get(r3.name());
        if (r4 != null) goto L7;
        return null;
    L7:
        return r4.a(r2);
    }

    @NotNull
    public List<r0<?>> c(@NotNull u r7, @Nullable String r8) {
        Intrinsics.checkNotNullParameter(r7, "context");
        HashMap r0 = new HashMap(c);
        ArrayList r1 = new ArrayList(r0.size());
        Iterator r2 = r0.entrySet().iterator();
    L4:
        if (r2.hasNext() == false) goto L6;
        Map.Entry r3 = (Map.Entry) r2.next();
        d r4 = (d) r3.getValue();
        NetLibProvider r5 = a;
        Object r6 = r3.getKey();
        Intrinsics.checkNotNullExpressionValue(r6, "it.key");
        r1.add(r4.a(r5.b((String) r6, r7, r8)));
        goto L4
    L6:
        return r1;
    }

    @Nullable
    public r0<?> e(@NotNull String r2, @NotNull u r3, @Nullable String r4) {
        Intrinsics.checkNotNullParameter(r2, "name");
        Intrinsics.checkNotNullParameter(r3, "context");
        d r0 = c.get(r2);
        if (r0 != null) goto L13;
        return null;
    L13:
        return r0.a(b(r2, r3, r4));
    L9:
        e = move-exception;
        throw e;
    L6:
        th = move-exception;
        throw new IOException(th.getMessage(), th);
    }

    public void f(@NotNull String r2, @NotNull d r3) {
        Intrinsics.checkNotNullParameter(r2, "name");
        Intrinsics.checkNotNullParameter(r3, "creator");
        c.put(r2, r3);
    }

    public void g(@NotNull String r2, @NotNull c r3) {
        Intrinsics.checkNotNullParameter(r2, "name");
        Intrinsics.checkNotNullParameter(r3, "creator");
        b.put(r2, r3);
    }
}
