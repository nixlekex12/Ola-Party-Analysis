package kotlinx.serialization.descriptors;

import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class g {

    @Metadata
    public static final class a implements Iterator<f>, kotlin.jvm.internal.markers.a {
        private int a;
        final /* synthetic */ f b;

        a(f r1) {
            this.b = r1;
            this.a = r1.f();
        }

        @NotNull
        public f a() {
            f r0 = this.b;
            int r1 = r0.f();
            int r2 = this.a;
            this.a = r2 - 1;
            return r0.d(r1 - r2);
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.a <= 0) goto L5;
            return true;
        L5:
            return false;
        }

        @Override // java.util.Iterator
        public /* bridge */ /* synthetic */ f next() {
            return a();
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    @Metadata
    public static final class b implements Iterator<String>, kotlin.jvm.internal.markers.a {
        private int a;
        final /* synthetic */ f b;

        b(f r1) {
            this.b = r1;
            this.a = r1.f();
        }

        @NotNull
        public String a() {
            f r0 = this.b;
            int r1 = r0.f();
            int r2 = this.a;
            this.a = r2 - 1;
            return r0.g(r1 - r2);
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.a <= 0) goto L5;
            return true;
        L5:
            return false;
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

    @Metadata
    public static final class c implements Iterable<f>, kotlin.jvm.internal.markers.a {
        final /* synthetic */ f a;

        public c(f r1) {
            this.a = r1;
        }

        @Override // java.lang.Iterable
        @NotNull
        public Iterator<f> iterator() {
            return new a(this.a);
        }
    }

    @Metadata
    public static final class d implements Iterable<String>, kotlin.jvm.internal.markers.a {
        final /* synthetic */ f a;

        public d(f r1) {
            this.a = r1;
        }

        @Override // java.lang.Iterable
        @NotNull
        public Iterator<String> iterator() {
            return new b(this.a);
        }
    }

    @NotNull
    public static final Iterable<f> a(@NotNull f r1) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        return new c(r1);
    }

    @NotNull
    public static final Iterable<String> b(@NotNull f r1) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        return new d(r1);
    }
}
