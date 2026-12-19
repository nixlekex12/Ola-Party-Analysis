package kotlin.enums;

import java.io.Serializable;
import java.lang.Enum;
import kotlin.ExperimentalStdlibApi;
import kotlin.SinceKotlin;
import kotlin.collections.b;
import kotlin.collections.j;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@SinceKotlin
@ExperimentalStdlibApi
final class EnumEntriesList<T extends Enum<T>> extends b<T> implements a<T>, Serializable {

    @Nullable
    private volatile T[] _entries;

    @NotNull
    private final Function0<T[]> entriesProvider;

    public EnumEntriesList(@NotNull Function0<T[]> r2) {
        Intrinsics.checkNotNullParameter(r2, "entriesProvider");
        this.entriesProvider = r2;
    }

    private final T[] getEntries() {
        T[] r0 = this._entries;
        if (r0 == null) goto L5;
        return r0;
    L5:
        T[] r1 = this.entriesProvider.invoke();
        this._entries = r1;
        return r1;
    }

    private final Object writeReplace() {
        return new EnumEntriesSerializationProxy(getEntries());
    }

    public boolean contains(@NotNull T r3) {
        Intrinsics.checkNotNullParameter(r3, "element");
        if (((Enum) j.L(getEntries(), r3.ordinal())) != r3) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // kotlin.collections.AbstractCollection, java.util.Collection
    public final /* bridge */ boolean contains(Object r2) {
        if ((r2 instanceof Enum) == true) goto L7;
        return false;
    L7:
        return contains((Enum) r2);
    }

    @Override // kotlin.collections.b, java.util.List
    @NotNull
    public T get(int r4) {
        Enum[] r0 = getEntries();
        b.Companion.b(r4, r0.length);
        return (T) r0[r4];
    }

    @Override // kotlin.collections.b, java.util.List
    public /* bridge */ /* synthetic */ Object get(int r1) {
        return get(r1);
    }

    @Override // kotlin.collections.b, kotlin.collections.AbstractCollection
    public int getSize() {
        return getEntries().length;
    }

    public int indexOf(@NotNull T r3) {
        Intrinsics.checkNotNullParameter(r3, "element");
        int r0 = r3.ordinal();
        if (((Enum) j.L(getEntries(), r0)) == r3) goto L7;
        return -1;
    L7:
        return r0;
    }

    @Override // kotlin.collections.b, java.util.List
    public final /* bridge */ int indexOf(Object r2) {
        if ((r2 instanceof Enum) == true) goto L7;
        return -1;
    L7:
        return indexOf((Enum) r2);
    }

    public int lastIndexOf(@NotNull T r2) {
        Intrinsics.checkNotNullParameter(r2, "element");
        return indexOf(r2);
    }

    @Override // kotlin.collections.b, java.util.List
    public final /* bridge */ int lastIndexOf(Object r2) {
        if ((r2 instanceof Enum) == true) goto L7;
        return -1;
    L7:
        return lastIndexOf((Enum) r2);
    }
}
