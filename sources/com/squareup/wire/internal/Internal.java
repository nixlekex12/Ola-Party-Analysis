package com.squareup.wire.internal;

import com.squareup.wire.ProtoAdapter;
import java.util.List;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.JvmName;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
public final class Internal {
    @JvmName
    @NotNull
    /* JADX INFO: renamed from: -redactElements, reason: not valid java name */
    public static final <T> List<T> m34redactElements(@NotNull List<? extends T> r0, @NotNull ProtoAdapter<T> r1) {
        return Internal__InternalKt.m36redactElements(r0, r1);
    }

    @JvmName
    @NotNull
    /* JADX INFO: renamed from: -redactElements, reason: not valid java name */
    public static final <K, V> Map<K, V> m35redactElements(@NotNull Map<K, ? extends V> r0, @NotNull ProtoAdapter<V> r1) {
        return Internal__InternalKt.m37redactElements(r0, r1);
    }

    public static final void checkElementsNotNull(@NotNull List<?> r0) {
        Internal__InternalKt.checkElementsNotNull(r0);
    }

    public static final void checkElementsNotNull(@NotNull Map<?, ?> r0) {
        Internal__InternalKt.checkElementsNotNull(r0);
    }

    @Deprecated
    @NotNull
    public static final <T> List<T> copyOf(@NotNull String r0, @Nullable List<? extends T> r1) {
        return Internal__InternalKt.copyOf(r0, r1);
    }

    @NotNull
    public static final <T> List<T> copyOf(@NotNull List<? extends T> r0) {
        return Internal__InternalKt.copyOf(r0);
    }

    @Deprecated
    @NotNull
    public static final <K, V> Map<K, V> copyOf(@NotNull String r0, @Nullable Map<K, ? extends V> r1) {
        return Internal__InternalKt.copyOf(r0, r1);
    }

    @NotNull
    public static final <K, V> Map<K, V> copyOf(@NotNull Map<K, ? extends V> r0) {
        return Internal__InternalKt.copyOf(r0);
    }

    public static final int countNonNull(@Nullable Object r0, @Nullable Object r1) {
        return Internal__InternalKt.countNonNull(r0, r1);
    }

    public static final int countNonNull(@Nullable Object r0, @Nullable Object r1, @Nullable Object r2) {
        return Internal__InternalKt.countNonNull(r0, r1, r2);
    }

    public static final int countNonNull(@Nullable Object r0, @Nullable Object r1, @Nullable Object r2, @Nullable Object r3, @NotNull Object... r4) {
        return Internal__InternalKt.countNonNull(r0, r1, r2, r3, r4);
    }

    public static final boolean equals(@Nullable Object r0, @Nullable Object r1) {
        return Internal__InternalKt.equals(r0, r1);
    }

    @NotNull
    public static final <T> List<T> immutableCopyOf(@NotNull String r0, @NotNull List<? extends T> r1) {
        return Internal__InternalKt.immutableCopyOf(r0, r1);
    }

    @NotNull
    public static final <K, V> Map<K, V> immutableCopyOf(@NotNull String r0, @NotNull Map<K, ? extends V> r1) {
        return Internal__InternalKt.immutableCopyOf(r0, r1);
    }

    @NotNull
    public static final IllegalStateException missingRequiredFields(@NotNull Object... r0) {
        return Internal__InternalKt.missingRequiredFields(r0);
    }

    @NotNull
    public static final <T> List<T> newMutableList() {
        return Internal__InternalKt.newMutableList();
    }

    @NotNull
    public static final <K, V> Map<K, V> newMutableMap() {
        return Internal__InternalKt.newMutableMap();
    }

    public static final <T> void redactElements(@NotNull List<T> r0, @NotNull ProtoAdapter<T> r1) {
        Internal__InternalJvmKt.redactElements(r0, r1);
    }

    public static final <T> void redactElements(@NotNull Map<?, T> r0, @NotNull ProtoAdapter<T> r1) {
        Internal__InternalJvmKt.redactElements(r0, r1);
    }
}
