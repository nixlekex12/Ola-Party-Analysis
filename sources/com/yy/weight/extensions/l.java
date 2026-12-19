package com.yy.weight.extensions;

import android.view.View;
import android.view.ViewGroup;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.sequences.Sequence;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@SourceDebugExtension
public final class l {

    public static final class a implements Sequence<View> {
        final /* synthetic */ ViewGroup a;

        a(ViewGroup r1) {
            this.a = r1;
        }

        @Override // kotlin.sequences.Sequence
        @NotNull
        public Iterator<View> iterator() {
            return l.c(this.a);
        }
    }

    public static final class b implements Iterator<View>, kotlin.jvm.internal.markers.a {
        private int a;
        final /* synthetic */ ViewGroup b;

        b(ViewGroup r1) {
            this.b = r1;
        }

        @NotNull
        public View a() {
            ViewGroup r0 = this.b;
            int r1 = this.a;
            this.a = r1 + 1;
            View r2 = r0.getChildAt(r1);
            if (r2 == null) goto L6;
            return r2;
        L6:
            throw new IndexOutOfBoundsException();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.a >= this.b.getChildCount()) goto L5;
            return true;
        L5:
            return false;
        }

        @Override // java.util.Iterator
        public /* bridge */ /* synthetic */ View next() {
            return a();
        }

        @Override // java.util.Iterator
        public void remove() {
            ViewGroup r0 = this.b;
            int r1 = this.a - 1;
            this.a = r1;
            r0.removeViewAt(r1);
        }
    }

    @NotNull
    public static final View a(@NotNull ViewGroup r3, int r4) {
        Intrinsics.checkNotNullParameter(r3, "<this>");
        View r0 = r3.getChildAt(r4);
        if (r0 == null) goto L6;
        return r0;
    L6:
        throw new IndexOutOfBoundsException("Index: " + r4 + ", Size: " + r3.getChildCount());
    }

    @NotNull
    public static final Sequence<View> b(@NotNull ViewGroup r1) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        return new a(r1);
    }

    @NotNull
    public static final Iterator<View> c(@NotNull ViewGroup r1) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        return new b(r1);
    }
}
