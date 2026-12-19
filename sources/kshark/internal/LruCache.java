package kshark.internal;

import java.util.Arrays;
import java.util.LinkedHashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.d0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class LruCache<K, V> {
    private final int a;

    @NotNull
    private final LinkedHashMap<K, V> b;
    private int c;
    private int d;
    private int e;
    private int f;

    public LruCache(final int r3) {
        this.a = r3;
        if (r3 <= 0) goto L5;
        boolean r0 = true;
    L6:
        if (r0 == false) goto L10;
        this.b = new AnonymousClass2(this, r3);
        return;
    L10:
        throw new IllegalArgumentException(("maxSize=" + r3 + " <= 0").toString());
    L5:
        r0 = false;
        goto L6
    }

    public static final /* synthetic */ void a(LruCache r0, int r1) {
        r0.d = r1;
    }

    @Nullable
    public final V b(@Nullable K r2) {
        V r3 = this.b.get(r2);
        if (r3 == null) goto L5;
        this.e++;
        return r3;
    L5:
        this.f++;
        return null;
    }

    public final int c() {
        return this.d;
    }

    public final int d() {
        return this.a;
    }

    @Nullable
    public final V e(K r2, V r3) {
        this.c++;
        return this.b.put(r2, r3);
    }

    @NotNull
    public String toString() {
        int r0 = this.e;
        int r1 = this.f + r0;
        if (r1 == 0) goto L5;
        int r2 = (r0 * 100) / r1;
    L6:
        d0 r3 = d0.a;
        String r4 = String.format("LruCache[maxSize=%d,hits=%d,misses=%d,hitRate=%d%%]", Arrays.copyOf(new Object[]{Integer.valueOf(this.a), Integer.valueOf(this.e), Integer.valueOf(this.f), Integer.valueOf(r2)}, 4));
        Intrinsics.checkNotNullExpressionValue(r4, "format(format, *args)");
        return r4;
    L5:
        r2 = 0;
        goto L6
    }
}
