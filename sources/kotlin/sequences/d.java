package kotlin.sequences;

import java.util.Iterator;
import kotlin.collections.c0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
final class d implements Sequence, c {

    @NotNull
    public static final d a = null;

    static {
        a = new d();
    }

    private d() {
    }

    @Override // kotlin.sequences.c
    public /* bridge */ /* synthetic */ Sequence a(int r1) {
        return b(r1);
    }

    @NotNull
    public d b(int r1) {
        return a;
    }

    @Override // kotlin.sequences.Sequence
    @NotNull
    public Iterator iterator() {
        return c0.a;
    }
}
