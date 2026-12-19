package com.facebook.appevents.ml;

import kotlin.Metadata;
import kotlin.collections.j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
public final class a {

    @NotNull
    public static final C0321a d = null;

    @NotNull
    private int[] a;
    private int b;

    @NotNull
    private float[] c;

    /* JADX INFO: renamed from: com.facebook.appevents.ml.a$a, reason: collision with other inner class name */
    @Metadata
    public static final class C0321a {
        private C0321a() {
        }

        public /* synthetic */ C0321a(DefaultConstructorMarker r1) {
            this();
        }

        public static final /* synthetic */ int a(C0321a r0, int[] r1) {
            return r0.b(r1);
        }

        private final int b(int[] r5) {
            int r2 = 1;
            if (r5.length != 0) goto L5;
            boolean r0 = true;
        L6:
            if (r0 == true) goto L14;
            int r1 = r5[0];
            int r3 = j.I(r5);
            if (1 > r3) goto L12;
        L9:
            r1 = r1 * r5[r2];
            if (r2 == r3) goto L12;
            r2 = r2 + 1;
        L12:
            return r1;
        L14:
            throw new UnsupportedOperationException("Empty array can't be reduced.");
        L5:
            r0 = false;
            goto L6
        }
    }

    static {
        d = new C0321a(null);
    }

    public a(@NotNull int[] r2) {
        Intrinsics.checkNotNullParameter(r2, "shape");
        this.a = r2;
        int r3 = C0321a.a(d, r2);
        this.b = r3;
        this.c = new float[r3];
    }

    @NotNull
    public final float[] a() {
        return this.c;
    }

    public final int b(int r2) {
        return this.a[r2];
    }

    public final int c() {
        return this.a.length;
    }

    public final void d(@NotNull int[] r5) {
        Intrinsics.checkNotNullParameter(r5, "shape");
        this.a = r5;
        int r6 = C0321a.a(d, r5);
        float[] r0 = new float[r6];
        System.arraycopy(this.c, 0, r0, 0, Math.min(this.b, r6));
        this.c = r0;
        this.b = r6;
    }
}
