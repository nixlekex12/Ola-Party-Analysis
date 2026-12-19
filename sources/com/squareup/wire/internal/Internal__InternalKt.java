package com.squareup.wire.internal;

import com.squareup.wire.ProtoAdapter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.collections.j0;
import kotlin.collections.r;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.e0;
import kotlin.ranges.g;
import kotlin.ranges.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
final /* synthetic */ class Internal__InternalKt {
    @JvmName
    @NotNull
    /* JADX INFO: renamed from: -redactElements, reason: not valid java name */
    public static final <T> List<T> m36redactElements(@NotNull List<? extends T> r2, @NotNull ProtoAdapter<T> r3) {
        Intrinsics.g(r2, "$this$redactElements");
        Intrinsics.g(r3, "adapter");
        ArrayList r0 = new ArrayList(r.w(r2, 10));
        Iterator<T> r4 = r2.iterator();
    L4:
        if (r4.hasNext() == false) goto L6;
        r0.add(r3.redact(r4.next()));
        goto L4
    L6:
        return r0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @JvmName
    @NotNull
    /* JADX INFO: renamed from: -redactElements, reason: not valid java name */
    public static final <K, V> Map<K, V> m37redactElements(@NotNull Map<K, ? extends V> r3, @NotNull ProtoAdapter<V> r4) {
        Intrinsics.g(r3, "$this$redactElements");
        Intrinsics.g(r4, "adapter");
        LinkedHashMap r0 = new LinkedHashMap(j0.d(r3.size()));
        Iterator<T> r5 = r3.entrySet().iterator();
    L4:
        if (r5.hasNext() == false) goto L6;
        Map.Entry r1 = (Map.Entry) r5.next();
        r0.put(r1.getKey(), r4.redact(r1.getValue()));
        goto L4
    L6:
        return r0;
    }

    public static final void checkElementsNotNull(@NotNull List<?> r3) {
        Intrinsics.g(r3, "list");
        int r0 = r3.size();
        int r1 = 0;
    L3:
        if (r1 >= r0) goto L9;
        if (r3.get(r1) == null) goto L8;
        r1 = r1 + 1;
        goto L3
    L8:
        throw new NullPointerException("Element at index " + r1 + " is null");
    }

    public static final void checkElementsNotNull(@NotNull Map<?, ?> r3) {
        Intrinsics.g(r3, "map");
        Iterator<Map.Entry<?, ?>> r4 = r3.entrySet().iterator();
    L4:
        if (r4.hasNext() == false) goto L13;
        Map.Entry<?, ?> r0 = r4.next();
        Object r1 = r0.getKey();
        Object r2 = r0.getValue();
        if (r1 == null) goto L12;
        if (r2 != null) goto L4;
        throw new NullPointerException("Value for key " + r1 + " is null");
    L12:
        throw new NullPointerException("map.containsKey(null)");
    }

    @Deprecated
    @NotNull
    public static final <T> List<T> copyOf(@NotNull String r1, @Nullable List<? extends T> r2) {
        Intrinsics.g(r1, "name");
        if (r2 != null) goto L6;
        Intrinsics.r();
    L6:
        return Internal.copyOf(r2);
    }

    @NotNull
    public static final <T> List<T> copyOf(@NotNull List<? extends T> r1) {
        Intrinsics.g(r1, "list");
        if (r1 == r.m()) goto L9;
        if ((r1 instanceof ImmutableList) == true) goto L9;
        return new ArrayList(r1);
    L9:
        return new MutableOnWriteList(r1);
    }

    @Deprecated
    @NotNull
    public static final <K, V> Map<K, V> copyOf(@NotNull String r1, @Nullable Map<K, ? extends V> r2) {
        Intrinsics.g(r1, "name");
        if (r2 != null) goto L6;
        Intrinsics.r();
    L6:
        return Internal.copyOf(r2);
    }

    @NotNull
    public static final <K, V> Map<K, V> copyOf(@NotNull Map<K, ? extends V> r1) {
        Intrinsics.g(r1, "map");
        return new LinkedHashMap(r1);
    }

    public static final int countNonNull(@Nullable Object r2, @Nullable Object r3) {
        int r0 = 1;
        if (r2 == null) goto L5;
        int r4 = 1;
    L6:
        if (r3 != null) goto L10;
        r0 = 0;
    L10:
        return r4 + r0;
    L5:
        r4 = 0;
        goto L6
    }

    public static final int countNonNull(@Nullable Object r2, @Nullable Object r3, @Nullable Object r4) {
        int r0 = 1;
        if (r2 == null) goto L5;
        int r5 = 1;
    L6:
        if (r3 == null) goto L8;
        int r6 = 1;
    L9:
        int r7 = r5 + r6;
        if (r4 != null) goto L14;
        r0 = 0;
    L14:
        return r7 + r0;
    L8:
        r6 = 0;
        goto L9
    L5:
        r5 = 0;
        goto L6
    }

    public static final int countNonNull(@Nullable Object r1, @Nullable Object r2, @Nullable Object r3, @Nullable Object r4, @NotNull Object... r5) {
        Intrinsics.g(r5, "rest");
        int r0 = 0;
        if (r1 == null) goto L5;
        int r6 = 1;
    L6:
        if (r2 == null) goto L8;
        r6 = r6 + 1;
    L8:
        if (r3 == null) goto L10;
        r6 = r6 + 1;
    L10:
        if (r4 == null) goto L12;
        r6 = r6 + 1;
    L12:
        int r7 = r5.length;
    L13:
        if (r0 >= r7) goto L18;
        if (r5[r0] == null) goto L17;
        r6 = r6 + 1;
    L17:
        r0 = r0 + 1;
        goto L13
    L18:
        return r6;
    L5:
        r6 = 0;
        goto L6
    }

    public static final boolean equals(@Nullable Object r0, @Nullable Object r1) {
        if (r0 == r1) goto L8;
        if (r0 != null) goto L5;
    L7:
        return false;
    L5:
        if (Intrinsics.c(r0, r1) == false) goto L7;
    L8:
        return true;
    }

    @NotNull
    public static final <T> List<T> immutableCopyOf(@NotNull String r1, @NotNull List<? extends T> r2) {
        Intrinsics.g(r1, "name");
        Intrinsics.g(r2, "list");
        if ((r2 instanceof MutableOnWriteList) == false) goto L6;
        r2 = (List<T>) ((MutableOnWriteList) r2).getMutableList$wire_runtime();
    L6:
        if (r2 != r.m()) goto L8;
    L15:
        return (List<T>) r2;
    L8:
        if ((r2 instanceof ImmutableList) == true) goto L15;
        ImmutableList r0 = new ImmutableList(r2);
        if ((!r0.contains(null)) == false) goto L14;
        return r0;
    L14:
        throw new IllegalArgumentException((r1 + ".contains(null)").toString());
    }

    @NotNull
    public static final <K, V> Map<K, V> immutableCopyOf(@NotNull String r2, @NotNull Map<K, ? extends V> r3) {
        Intrinsics.g(r2, "name");
        Intrinsics.g(r3, "map");
        if (r3.isEmpty() == true) goto L5;
        LinkedHashMap r0 = new LinkedHashMap(r3);
        if ((!r0.keySet().contains(null)) == false) goto L15;
        if ((!r0.values().contains(null)) == false) goto L13;
        Map<K, V> r4 = Collections.unmodifiableMap(e0.d(r0));
        Intrinsics.d(r4, "Collections.unmodifiableMap(this)");
        return r4;
    L13:
        throw new IllegalArgumentException((r2 + ".containsValue(null)").toString());
    L15:
        throw new IllegalArgumentException((r2 + ".containsKey(null)").toString());
    L5:
        return j0.h();
    }

    @NotNull
    public static final IllegalStateException missingRequiredFields(@NotNull Object... r7) {
        Intrinsics.g(r7, "args");
        StringBuilder r0 = new StringBuilder();
        g r1 = l.n(l.o(0, r7.length), 2);
        int r3 = r1.d();
        int r4 = r1.e();
        int r2 = r1.f();
        String r5 = "";
        if (r2 < 0) goto L6;
        if (r3 <= r4) goto L8;
    L18:
        String r8 = r0.toString();
        Intrinsics.d(r8, "StringBuilder().apply(builderAction).toString()");
        throw new IllegalStateException("Required field" + r5 + " not set:" + r8);
    L8:
        if (r7[r3] == null) goto L10;
    L16:
        if (r3 == r4) goto L18;
        r3 = r3 + r2;
        goto L8
    L10:
        if (r0.length() <= 0) goto L12;
        boolean r6 = true;
    L13:
        if (r6 == false) goto L15;
        r5 = "s";
    L15:
        r0.append("\n  ");
        r0.append(r7[r3 + 1]);
        goto L16
    L12:
        r6 = false;
        goto L13
    L6:
        if (r3 < r4) goto L18;
        goto L18
    }

    @NotNull
    public static final <T> List<T> newMutableList() {
        return new MutableOnWriteList(r.m());
    }

    @NotNull
    public static final <K, V> Map<K, V> newMutableMap() {
        return new LinkedHashMap();
    }
}
