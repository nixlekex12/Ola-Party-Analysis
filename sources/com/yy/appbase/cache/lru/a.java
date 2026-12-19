package com.yy.appbase.cache.lru;

import androidx.collection.f;
import com.yy.appbase.cache.b;
import com.yy.appbase.cache.d;
import com.yy.appbase.cache.e;
import com.yy.appbase.cache.g;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class a<Key, Value> implements com.yy.appbase.cache.a<Key, Value> {

    @NotNull
    private final C0739a a;
    private final int b;
    private final int c;

    /* JADX INFO: renamed from: com.yy.appbase.cache.lru.a$a, reason: collision with other inner class name */
    @SourceDebugExtension
    public static final class C0739a extends f<Key, Value> {
        final /* synthetic */ b<Key, Value> a;

        C0739a(b<Key, Value> r1, int r2) {
            this.a = r1;
            super(r2);
        }

        @Override // androidx.collection.f
        @Nullable
        protected Value create(@NotNull Key r4) {
            Intrinsics.checkNotNullParameter(r4, "key");
            Function1<Key, Value> r0 = this.a.b();
            if (r0 == null) goto L5;
            Value r1 = r0.invoke(r4);
        L6:
            if (r1 == null) goto L12;
            Function1<Object, Unit> r2 = this.a.c();
            if (r2 == null) goto L11;
            r2.invoke(new d(r4, r1));
        L11:
            return r1;
        L12:
            return null;
        L5:
            r1 = null;
            goto L6
        }

        @Override // androidx.collection.f
        protected void entryRemoved(boolean r2, @NotNull Key r3, @NotNull Value r4, @Nullable Value r5) {
            Intrinsics.checkNotNullParameter(r3, "key");
            Intrinsics.checkNotNullParameter(r4, "oldValue");
            if (r2 == false) goto L8;
            Function1<Object, Unit> r6 = this.a.c();
            if (r6 == null) goto L15;
            r6.invoke(new e(r3, r4));
            return;
        L15:
            return;
        L8:
            Function1<Object, Unit> r7 = this.a.c();
            if (r5 == null) goto L12;
            if (r7 == null) goto L16;
            r7.invoke(new g(r3, r4, r5));
            return;
        L16:
            return;
        L12:
            if (r7 == null) goto L18;
            r7.invoke(new com.yy.appbase.cache.f(r3, r4));
            return;
        }

        @Override // androidx.collection.f
        protected int sizeOf(@NotNull Key r2, @NotNull Value r3) {
            Intrinsics.checkNotNullParameter(r2, "key");
            Intrinsics.checkNotNullParameter(r3, "value");
            Function2<Key, Value, Integer> r0 = this.a.e();
            if (r0 != null) goto L7;
            return 1;
        L7:
            return r0.invoke(r2, r3).intValue();
        }
    }

    public a(@NotNull b<Key, Value> r3) {
        Intrinsics.checkNotNullParameter(r3, "builder");
        C0739a r1 = new C0739a(r3, r3.d());
        this.a = r1;
        this.b = r1.size();
        this.c = r1.maxSize();
    }

    @Override // com.yy.appbase.cache.a
    @Nullable
    public Value get(@NotNull Key r2) {
        Intrinsics.checkNotNullParameter(r2, "key");
        return this.a.get(r2);
    }

    @Override // com.yy.appbase.cache.a
    @Nullable
    public Value put(@NotNull Key r2, @NotNull Value r3) {
        Intrinsics.checkNotNullParameter(r2, "key");
        Intrinsics.checkNotNullParameter(r3, "value");
        return this.a.put(r2, r3);
    }

    @Override // com.yy.appbase.cache.a
    @Nullable
    public Value remove(@NotNull Key r2) {
        Intrinsics.checkNotNullParameter(r2, "key");
        return this.a.remove(r2);
    }
}
