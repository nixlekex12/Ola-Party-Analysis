package com.yy.appbase.cache;

import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@SourceDebugExtension
public final class b<Key, Value> {
    private final int a;

    @Nullable
    private final Function1<Key, Value> b;

    @Nullable
    private final Function2<Key, Value, Integer> c;

    @Nullable
    private final Function1<Object, Unit> d;

    @NotNull
    private final CacheEvictionPolicy e;

    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a = null;

        static {
            int[] r0 = new int[CacheEvictionPolicy.values().length];
            r0[CacheEvictionPolicy.LRU.ordinal()] = 1;     // Catch: NoSuchFieldError -> L6
        L4:
            a = r0;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public b(int r2, @Nullable Function1<? super Key, ? extends Value> r3, @Nullable Function2<? super Key, ? super Value, Integer> r4, @Nullable Function1<Object, Unit> r5, @NotNull CacheEvictionPolicy r6) {
        Intrinsics.checkNotNullParameter(r6, "evictionPolicy");
        this.a = r2;
        this.b = r3;
        this.c = r4;
        this.d = r5;
        this.e = r6;
    }

    public /* synthetic */ b(int r5, Function1 r6, Function2 r7, Function1 r8, CacheEvictionPolicy r9, int r10, DefaultConstructorMarker r11) {
        if ((r10 & 1) == 0) goto L5;
        int r12 = 16;
    L6:
        Function1 r1 = null;
        if ((r10 & 2) == 0) goto L9;
        Function1 r2 = null;
    L11:
        if ((r10 & 4) == 0) goto L13;
        Function2 r3 = null;
    L15:
        if ((r10 & 8) != 0) goto L19;
        r1 = r8;
    L19:
        if ((r10 & 16) == 0) goto L21;
        r9 = CacheEvictionPolicy.LRU;
    L21:
        this(r12, r2, r3, r1, r9);
        return;
    L13:
        r3 = r7;
        goto L15
    L9:
        r2 = r6;
        goto L11
    L5:
        r12 = r5;
        goto L6
    }

    @NotNull
    public final com.yy.appbase.cache.a<Key, Value> a() {
        if (this.a <= 0) goto L5;
        boolean r0 = true;
    L6:
        if (r0 == false) goto L14;
        CacheEvictionPolicy r1 = this.e;
        if (a.a[r1.ordinal()] != 1) goto L12;
        return new c(new com.yy.appbase.cache.lru.a(this));
    L12:
        throw new NoWhenBranchMatchedException();
    L14:
        throw new IllegalStateException("maximumSize must be positive".toString());
    L5:
        r0 = false;
        goto L6
    }

    @Nullable
    public final Function1<Key, Value> b() {
        return this.b;
    }

    @Nullable
    public final Function1<Object, Unit> c() {
        return this.d;
    }

    public final int d() {
        return this.a;
    }

    @Nullable
    public final Function2<Key, Value, Integer> e() {
        return this.c;
    }
}
