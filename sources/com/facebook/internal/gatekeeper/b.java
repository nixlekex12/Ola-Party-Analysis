package com.facebook.internal.gatekeeper;

import java.util.ArrayList;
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
public final class b {

    @NotNull
    private final ConcurrentHashMap<String, ConcurrentHashMap<String, a>> a;

    public b() {
        this.a = new ConcurrentHashMap();
    }

    @Nullable
    public final List<a> a(@NotNull String r3) {
        Intrinsics.checkNotNullParameter(r3, "appId");
        ConcurrentHashMap<String, a> r4 = this.a.get(r3);
        if (r4 != null) goto L5;
        return null;
    L5:
        ArrayList r0 = new ArrayList(r4.size());
        Iterator<Map.Entry<String, a>> r5 = r4.entrySet().iterator();
    L7:
        if (r5.hasNext() == false) goto L10;
        r0.add(r5.next().getValue());
        goto L7
    L10:
        return r0;
    }

    public final void b(@NotNull String r4, @NotNull List<a> r5) {
        Intrinsics.checkNotNullParameter(r4, "appId");
        Intrinsics.checkNotNullParameter(r5, "gateKeeperList");
        ConcurrentHashMap<String, a> r0 = new ConcurrentHashMap();
        Iterator<T> r6 = r5.iterator();
    L4:
        if (r6.hasNext() == false) goto L6;
        a r1 = (a) r6.next();
        r0.put(r1.a(), r1);
        goto L4
    L6:
        this.a.put(r4, r0);
    }
}
