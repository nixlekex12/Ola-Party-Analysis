package com.hiyo.grace.dispatcher.host;

import com.hago.kmmbase.k;
import com.hago.kmmbase.l;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata
public final class HostDispatcherManager implements com.hiyo.grace.dispatcher.c {

    @Nullable
    private e a;

    @NotNull
    private final ConcurrentHashMap<Object, d> b;

    @NotNull
    private final k c;

    public HostDispatcherManager() {
        this.b = new ConcurrentHashMap();
        this.c = new k();
    }

    public static final /* synthetic */ ConcurrentHashMap b(HostDispatcherManager r0) {
        return r0.b;
    }

    public static final /* synthetic */ e c(HostDispatcherManager r0) {
        return r0.a;
    }

    @Override // com.hiyo.grace.dispatcher.c
    public void a() {
        Iterator<Map.Entry<Object, d>> r0 = this.b.entrySet().iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        r0.next().getValue().a();
        goto L4
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [T, java.lang.Object] */
    @Nullable
    public d f(@NotNull final Object r5) {
        Intrinsics.checkNotNullParameter(r5, "dispatcherGroupId");
        final Ref$ObjectRef r0 = new Ref$ObjectRef();
        ?? r1 = this.b.get(r5);
        r0.element = r1;
        if (r1 != 0) goto L6;
        l.b(this.c, null, new HostDispatcherManager$find$1(this, r5, r0), 1, null);
    L6:
        return (d) r0.element;
    }

    public void h(@NotNull e r2) {
        Intrinsics.checkNotNullParameter(r2, "factory");
        this.a = r2;
    }
}
