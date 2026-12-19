package com.hiyo.grace.dispatcher.network;

import com.hago.kmmbase.k;
import com.hago.kmmbase.l;
import com.hiyo.grace.dispatcher.c;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata
public final class NetLibDispatcherManager implements c {

    @NotNull
    private final ConcurrentHashMap<Object, a> a;

    @NotNull
    private final CopyOnWriteArrayList<a> b;

    @Nullable
    private b c;

    @NotNull
    private final k d;

    public NetLibDispatcherManager() {
        this.a = new ConcurrentHashMap();
        this.b = new CopyOnWriteArrayList();
        this.d = new k();
    }

    public static final /* synthetic */ ConcurrentHashMap b(NetLibDispatcherManager r0) {
        return r0.a;
    }

    public static final /* synthetic */ b c(NetLibDispatcherManager r0) {
        return r0.c;
    }

    @Override // com.hiyo.grace.dispatcher.c
    public void a() {
        Iterator<T> r0 = this.b.iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        ((a) r0.next()).a();
        goto L4
    L6:
        Iterator<Map.Entry<Object, a>> r1 = this.a.entrySet().iterator();
    L8:
        if (r1.hasNext() == false) goto L10;
        r1.next().getValue().a();
        goto L8
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [T, java.lang.Object] */
    @Nullable
    public String f(@NotNull final Object r6, @Nullable String r7, @Nullable String r8) {
        Intrinsics.checkNotNullParameter(r6, "dispatcherGroupId");
        Iterator<T> r0 = this.b.iterator();
    L3:
        boolean r2 = true;
        if (r0.hasNext() == false) goto L13;
        String r1 = ((a) r0.next()).j(r7, r8);
        if (r1 == null) goto L11;
        if (r1.length() == 0) goto L11;
        r2 = false;
    L11:
        if (r2 == true) goto L3;
        return r1;
    L13:
        final Ref$ObjectRef r3 = new Ref$ObjectRef();
        ?? r4 = this.a.get(r6);
        r3.element = r4;
        if (r4 != 0) goto L16;
        l.b(this.d, null, new NetLibDispatcherManager$dispatch$2(this, r6, r3), 1, null);
    L16:
        a r9 = (a) r3.element;
        if (r9 != null) goto L19;
        return null;
    L19:
        return r9.j(r7, r8);
    }

    public void h(@NotNull b r2) {
        Intrinsics.checkNotNullParameter(r2, "factory");
        this.c = r2;
    }
}
