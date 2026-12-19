package kotlin.io;

import java.io.BufferedReader;
import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.Sequence;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
final class j implements Sequence<String> {

    @NotNull
    private final BufferedReader a;

    public static final class a implements Iterator<String>, kotlin.jvm.internal.markers.a {

        @Nullable
        private String a;
        private boolean b;
        final /* synthetic */ j c;

        a(j r1) {
            this.c = r1;
        }

        @NotNull
        public String a() {
            if (hasNext() == false) goto L7;
            String r0 = this.a;
            this.a = null;
            Intrinsics.e(r0);
            return r0;
        L7:
            throw new NoSuchElementException();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.a != null) goto L10;
            if (this.b == true) goto L10;
            String r0 = j.b(this.c).readLine();
            this.a = r0;
            if (r0 != null) goto L10;
            this.b = true;
        L10:
            if (this.a != null) goto L14;
            return false;
        L14:
            return true;
        }

        @Override // java.util.Iterator
        public /* bridge */ /* synthetic */ String next() {
            return a();
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public j(@NotNull BufferedReader r2) {
        Intrinsics.checkNotNullParameter(r2, "reader");
        this.a = r2;
    }

    public static final /* synthetic */ BufferedReader b(j r0) {
        return r0.a;
    }

    @Override // kotlin.sequences.Sequence
    @NotNull
    public Iterator<String> iterator() {
        return new a(this);
    }
}
