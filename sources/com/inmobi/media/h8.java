package com.inmobi.media;

import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
public final class h8 {

    @NotNull
    public final ConcurrentHashMap<Function1<e2, Boolean>, WeakReference<Function1<e2, Unit>>> a;
    public ExecutorService b;

    public static final class a extends Lambda implements Function1<e2, Boolean> {
        public final /* synthetic */ int[] a;

        public a(int[] r1) {
            this.a = r1;
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public Boolean invoke(e2 r2) {
            e2 r3 = r2;
            Intrinsics.checkNotNullParameter(r3, "event");
            return Boolean.valueOf(kotlin.collections.j.z(this.a, r3.a));
        }
    }

    public h8() {
        this.a = new ConcurrentHashMap();
        this.b = com.yy.base.taskexecutor.hook.a.i(new q5("MultiEventBus"), "\u200bcom.inmobi.media.h8", "com.inmobi.media.h8#<init>");
    }

    public static final void a(e2 r2, h8 r3) {
        Intrinsics.checkNotNullParameter(r2, "$event");
        Intrinsics.checkNotNullParameter(r3, "this$0");
        Intrinsics.o("publish ", Integer.valueOf(r2.a));
        r3.a(r2);
    }

    public final void a(e2 r5) {
        Set<Map.Entry<Function1<e2, Boolean>, WeakReference<Function1<e2, Unit>>>> r0 = this.a.entrySet();
        Intrinsics.checkNotNullExpressionValue(r0, "subscribers.entries");
        Iterator<T> r1 = r0.iterator();
    L4:
        if (r1.hasNext() == false) goto L8;
        Map.Entry r2 = (Map.Entry) r1.next();
        if (((WeakReference) r2.getValue()).get() != null) goto L4;
        this.a.remove(r2.getKey());
        goto L4
    L8:
        Set<Map.Entry<Function1<e2, Boolean>, WeakReference<Function1<e2, Unit>>>> r3 = this.a.entrySet();
        Intrinsics.checkNotNullExpressionValue(r3, "subscribers.entries");
        Iterator<T> r4 = r3.iterator();
    L10:
        if (r4.hasNext() == false) goto L21;
        Map.Entry r6 = (Map.Entry) r4.next();
        Intrinsics.checkNotNullExpressionValue(r6, "(filter, subscriber)");
        Function1 r7 = (Function1) r6.getKey();
        WeakReference r8 = (WeakReference) r6.getValue();
    L19:
        e = move-exception;
        w5.a.a(new g2(e));
        goto L10
    L13:
        if (((Boolean) r7.invoke(r5)).booleanValue() == false) goto L10;
        Function1 r9 = (Function1) r8.get();     // Catch: Exception -> L19
        if (r9 == null) goto L10;
        r9.invoke(r5);     // Catch: Exception -> L19
        goto L10
    }

    public final void a(@NotNull Function1<? super e2, Unit> r3) {
        Intrinsics.checkNotNullParameter(r3, "subscriber");
        Iterator<Map.Entry<Function1<e2, Boolean>, WeakReference<Function1<e2, Unit>>>> r0 = this.a.entrySet().iterator();
    L4:
        if (r0.hasNext() == false) goto L8;
        if (Intrinsics.c(r0.next().getValue().get(), r3) == false) goto L4;
        r0.remove();
        goto L4
    }

    public final void a(@NotNull int[] r3, @NotNull Function1<? super e2, Unit> r4) {
        Intrinsics.checkNotNullParameter(r3, "eventIds");
        Intrinsics.checkNotNullParameter(r4, "subscriber");
        a r0 = new a(r3);
        this.a.put(r0, new WeakReference(r4));
    }

    public final void b(@NotNull final e2 r3) {
        Intrinsics.checkNotNullParameter(r3, "event");
        this.b.execute(new tg(r3, this));     // Catch: InternalError -> L5
        return;
    L5:
        Intrinsics.o("publish ", Integer.valueOf(r3.a));
        a(r3);
    }
}
