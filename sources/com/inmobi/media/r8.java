package com.inmobi.media;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public final class r8 extends o8 implements Iterable<o8>, kotlin.jvm.internal.markers.a {

    @NotNull
    public ArrayList<o8> A;
    public int B;
    public final boolean C;
    public final boolean D;
    public final int x;
    public long y;
    public final byte z;

    public final class a implements Iterator<o8>, kotlin.jvm.internal.markers.a {
        public int a;
        public final /* synthetic */ r8 b;

        public a(r8 r2) {
            Intrinsics.checkNotNullParameter(r2, "this$0");
            this.b = r2;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.a >= this.b.B) goto L5;
            return true;
        L5:
            return false;
        }

        @Override // java.util.Iterator
        public o8 next() {
            ArrayList<o8> r0 = this.b.A;     // Catch: IndexOutOfBoundsException -> L5
            int r1 = this.a;     // Catch: IndexOutOfBoundsException -> L5
            this.a = r1 + 1;     // Catch: IndexOutOfBoundsException -> L5
            o8 r2 = r0.get(r1);     // Catch: IndexOutOfBoundsException -> L5
            Intrinsics.checkNotNullExpressionValue(r2, "try {\n            mChild…tion(e.message)\n        }");
            return r2;
        L5:
            e = move-exception;
            this.a--;
            throw new NoSuchElementException(e.getMessage());
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException();
        }
    }

    public r8(@NotNull String r8, @NotNull String r9, @NotNull p8 r10, @NotNull List<? extends p9> r11, byte r12, @NotNull JSONObject r13, byte r14) {
        Intrinsics.checkNotNullParameter(r8, "assetId");
        Intrinsics.checkNotNullParameter(r9, "assetName");
        Intrinsics.checkNotNullParameter(r10, "assetStyle");
        Intrinsics.checkNotNullParameter(r11, "trackers");
        Intrinsics.checkNotNullParameter(r13, "rawAssetJson");
        super(r8, r9, "CONTAINER", r10, r11);
        this.x = 16;
        this.z = r14;
        this.A = new ArrayList();
        a(r12);
        this.C = kotlin.text.h.z("root", r9, true);
        this.D = kotlin.text.h.z("card_scrollable", r9, true);
    }

    public /* synthetic */ r8(String r10, String r11, p8 r12, List r13, byte r14, JSONObject r15, byte r16, int r17) {
        if ((r17 & 8) == 0) goto L5;
        ArrayList r0 = new ArrayList();
    L6:
        this(r10, r11, r12, r0, r14, r15, r16);
        return;
    L5:
        r0 = null;
        goto L6
    }

    public final void a(long r1) {
        this.y = r1;
    }

    public final void a(@NotNull o8 r3) {
        Intrinsics.checkNotNullParameter(r3, "child");
        int r0 = this.B;
        if (r0 >= this.x) goto L6;
        this.B = r0 + 1;
        this.A.add(r3);
        return;
    }

    @Override // java.lang.Iterable
    @NotNull
    public Iterator<o8> iterator() {
        return new a(this);
    }
}
