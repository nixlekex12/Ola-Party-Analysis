package com.duowan.hiyo.dress.innner.service;

import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
@SourceDebugExtension
public final class DressData extends com.yy.base.event.kvo.e {

    @NotNull
    private final ConcurrentHashMap<Long, DressMallData> stores;

    public DressData() {
        this.stores = new ConcurrentHashMap();
    }

    public final boolean contains(long r2) {
        return this.stores.containsKey(Long.valueOf(r2));
    }

    @NotNull
    public final DressMallData dressMallOf(long r4) {
        ConcurrentHashMap<Long, DressMallData> r0 = this.stores;
        Long r1 = Long.valueOf(r4);
        DressMallData r2 = r0.get(r1);
        if (r2 != null) goto L8;
        r2 = new DressMallData(r4);
        DressMallData r5 = r0.putIfAbsent(r1, r2);
        if (r5 == null) goto L8;
        r2 = r5;
    L8:
        Intrinsics.checkNotNullExpressionValue(r2, "stores.getOrPut(uid) {\n … DressMallData(uid)\n    }");
        return r2;
    }

    public final void removeAllCacheExcludeMyself() {
        Iterator<Map.Entry<Long, DressMallData>> r0 = this.stores.entrySet().iterator();
        long r1 = com.yy.appbase.account.b.n();
    L4:
        if (r0.hasNext() == false) goto L8;
        if (r0.next().getKey().longValue() == r1) goto L4;
        r0.remove();
        goto L4
    }
}
