package kotlin.text;

import java.util.Iterator;
import kotlin.collections.AbstractCollection;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class MatcherMatchResult$groups$1 extends AbstractCollection<MatchGroup> implements e {
    final /* synthetic */ MatcherMatchResult a;

    MatcherMatchResult$groups$1(MatcherMatchResult r1) {
        this.a = r1;
    }

    public /* bridge */ boolean a(MatchGroup r1) {
        return super.contains(r1);
    }

    @Override // kotlin.collections.AbstractCollection, java.util.Collection
    public final /* bridge */ boolean contains(Object r2) {
        if (r2 != null) goto L4;
        boolean r0 = true;
    L5:
        if (r0 == true) goto L9;
        return false;
    L9:
        return a((MatchGroup) r2);
    L4:
        r0 = r2 instanceof MatchGroup;
        goto L5
    }

    @Override // kotlin.text.e
    @Nullable
    public MatchGroup get(int r4) {
        IntRange r0 = f.d(MatcherMatchResult.d(this.a), r4);
        if (r0.k().intValue() < 0) goto L5;
        String r5 = MatcherMatchResult.d(this.a).group(r4);
        Intrinsics.checkNotNullExpressionValue(r5, "matchResult.group(index)");
        return new MatchGroup(r5, r0);
    L5:
        return null;
    }

    @Override // kotlin.collections.AbstractCollection
    public int getSize() {
        return MatcherMatchResult.d(this.a).groupCount() + 1;
    }

    @Override // kotlin.collections.AbstractCollection, java.util.Collection
    public boolean isEmpty() {
        return false;
    }

    @Override // kotlin.collections.AbstractCollection, java.util.Collection, java.lang.Iterable
    @NotNull
    public Iterator<MatchGroup> iterator() {
        return kotlin.sequences.k.x(kotlin.collections.r.W(kotlin.collections.r.n(this)), new MatcherMatchResult$groups$1$iterator$1(this)).iterator();
    }
}
