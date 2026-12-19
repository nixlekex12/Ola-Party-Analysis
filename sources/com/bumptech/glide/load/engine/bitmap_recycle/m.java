package com.bumptech.glide.load.engine.bitmap_recycle;

import android.graphics.Bitmap;
import android.os.Build;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.VisibleForTesting;
import com.hiyo.hgimage.glide.RuntimeContextKt;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.NavigableMap;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes.dex */
@RequiresApi
public class m implements k {
    private static final Bitmap.Config[] d = null;
    private static final Bitmap.Config[] e = null;
    private static final Bitmap.Config[] f = null;
    private static final Bitmap.Config[] g = null;
    private static final Bitmap.Config[] h = null;
    private final c a;
    private final g<b, Bitmap> b;
    private final Map<Bitmap.Config, NavigableMap<Integer, Integer>> c;

    static /* synthetic */ class a {
        static final /* synthetic */ int[] a = null;

        static {
            int[] r0 = new int[Bitmap.Config.values().length];
            a = r0;
            r0[Bitmap.Config.ARGB_8888.ordinal()] = 1;     // Catch: NoSuchFieldError -> L8
        L12:
            a[Bitmap.Config.RGB_565.ordinal()] = 2;     // Catch: NoSuchFieldError -> L9
        L14:
            a[Bitmap.Config.ARGB_4444.ordinal()] = 3;     // Catch: NoSuchFieldError -> L10
        L18:
            a[Bitmap.Config.ALPHA_8.ordinal()] = 4;     // Catch: NoSuchFieldError -> L11
            return;
        }
    }

    @VisibleForTesting
    static final class b implements l {
        private final c a;
        int b;
        private Bitmap.Config c;

        public b(c r1) {
            this.a = r1;
        }

        @Override // com.bumptech.glide.load.engine.bitmap_recycle.l
        public void a() {
            this.a.c(this);
        }

        public void b(int r1, Bitmap.Config r2) {
            this.b = r1;
            this.c = r2;
        }

        public boolean equals(Object r4) {
            if ((r4 instanceof b) == false) goto L10;
            b r5 = (b) r4;
            if (this.b == r5.b) goto L7;
            return false;
        L7:
            if (com.bumptech.glide.util.m.e(this.c, r5.c) == false) goto L12;
            return true;
        L12:
            return false;
        L10:
            return false;
        }

        public int hashCode() {
            int r0 = this.b * 31;
            Bitmap.Config r1 = this.c;
            if (r1 == null) goto L5;
            int r2 = r1.hashCode();
        L7:
            return r0 + r2;
        L5:
            r2 = 0;
            goto L7
        }

        public String toString() {
            return m.f(this.b, this.c);
        }
    }

    @VisibleForTesting
    static class c extends com.bumptech.glide.load.engine.bitmap_recycle.c<b> {
        c() {
        }

        @Override // com.bumptech.glide.load.engine.bitmap_recycle.c
        protected /* bridge */ /* synthetic */ l a() {
            return d();
        }

        protected b d() {
            return new b(this);
        }

        public b e(int r2, Bitmap.Config r3) {
            b r0 = b();
            r0.b(r2, r3);
            return r0;
        }
    }

    static {
        Bitmap.Config[] r0 = {Bitmap.Config.ARGB_8888, null};
        if (Build.VERSION.SDK_INT < 26) goto L5;
        r0 = (Bitmap.Config[]) Arrays.copyOf(r0, 3);
        r0[r0.length - 1] = Bitmap.Config.RGBA_F16;
    L5:
        d = r0;
        e = r0;
        f = new Bitmap.Config[]{Bitmap.Config.RGB_565};
        g = new Bitmap.Config[]{Bitmap.Config.ARGB_4444};
        h = new Bitmap.Config[]{Bitmap.Config.ALPHA_8};
    }

    public m() {
        this.a = new c();
        this.b = new g();
        this.c = new HashMap();
    }

    private void c(Integer r4, Bitmap r5) {
        NavigableMap<Integer, Integer> r0 = h(r5.getConfig());     // Catch: Exception -> L10
        Integer r1 = r0.get(r4);     // Catch: Exception -> L10
        if (r1 == null) goto L9;
        if (r1.intValue() != 1) goto L7;
        r0.remove(r4);     // Catch: Exception -> L10
        return;
    L7:
        r0.put(r4, Integer.valueOf(r1.intValue() - 1));     // Catch: Exception -> L10
        return;
    L9:
        throw new NullPointerException("Tried to decrement empty size, size: " + r4 + ", removed: " + i(r5) + ", this: " + this);     // Catch: Exception -> L10
    L10:
        e = move-exception;
        if ((e instanceof NullPointerException) == true) goto L14;
    L17:
        e.printStackTrace();
        return;
    L14:
        if (RuntimeContextKt.g() == false) goto L17;
        throw e;
    }

    private b e(int r9, Bitmap.Config r10) {
        b r0 = this.a.e(r9, r10);
        Bitmap.Config[] r1 = g(r10);
        int r2 = r1.length;
        int r3 = 0;
    L3:
        if (r3 >= r2) goto L24;
        Bitmap.Config r4 = r1[r3];
        Integer r5 = h(r4).ceilingKey(Integer.valueOf(r9));
        if (r5 == null) goto L16;
        if (r5.intValue() > (r9 * 8)) goto L16;
        if (r5.intValue() != r9) goto L15;
        if (r4 != null) goto L14;
        if (r10 != null) goto L15;
        return r0;
    L14:
        if (r4.equals(r10) == false) goto L15;
        return r0;
    L15:
        this.a.c(r0);
        return this.a.e(r5.intValue(), r4);
    L16:
        r3 = r3 + 1;
        goto L3
    L24:
        return r0;
    }

    static String f(int r2, Bitmap.Config r3) {
        return "[" + r2 + "](" + r3 + ")";
    }

    private static Bitmap.Config[] g(Bitmap.Config r3) {
        if (Build.VERSION.SDK_INT >= 26) goto L5;
    L8:
        int r0 = a.a[r3.ordinal()];
        if (r0 == 1) goto L25;
        if (r0 == 2) goto L23;
        if (r0 == 3) goto L21;
        if (r0 == 4) goto L19;
        return new Bitmap.Config[]{r3};
    L19:
        return h;
    L21:
        return g;
    L23:
        return f;
    L25:
        return d;
    L5:
        if (Bitmap.Config.RGBA_F16.equals(r3) == false) goto L8;
        return e;
    }

    private NavigableMap<Integer, Integer> h(Bitmap.Config r3) {
        NavigableMap<Integer, Integer> r0 = this.c.get(r3);
        if (r0 != null) goto L6;
        TreeMap r1 = new TreeMap();
        this.c.put(r3, r1);
        return r1;
    L6:
        return r0;
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.k
    public int a(Bitmap r1) {
        return com.bumptech.glide.util.m.k(r1);
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.k
    public void b(Bitmap r4) {
        int r0 = com.bumptech.glide.util.m.k(r4);
        b r1 = this.a.e(r0, r4.getConfig());
        this.b.d(r1, r4);
        NavigableMap<Integer, Integer> r5 = h(r4.getConfig());
        Integer r2 = r5.get(Integer.valueOf(r1.b));
        Integer r3 = Integer.valueOf(r1.b);
        int r6 = 1;
        if (r2 == null) goto L6;
        r6 = 1 + r2.intValue();
    L6:
        r5.put(r3, Integer.valueOf(r6));
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.k
    @Nullable
    public Bitmap d(int r3, int r4, Bitmap.Config r5) {
        b r0 = e(com.bumptech.glide.util.m.j(r3, r4, r5), r5);
        Bitmap r1 = this.b.a(r0);
        if (r1 == null) goto L5;
        c(Integer.valueOf(r0.b), r1);
        r1.reconfigure(r3, r4, r5);
    L5:
        return r1;
    }

    public String i(Bitmap r2) {
        return f(com.bumptech.glide.util.m.k(r2), r2.getConfig());
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.k
    @Nullable
    public Bitmap removeLast() {
        Bitmap r0 = this.b.f();
        if (r0 == null) goto L5;
        c(Integer.valueOf(com.bumptech.glide.util.m.k(r0)), r0);
    L5:
        return r0;
    }

    public String toString() {
        StringBuilder r0 = new StringBuilder();
        r0.append("SizeConfigStrategy{groupedMap=");
        r0.append(this.b);
        r0.append(", sortedSizes=(");
        Iterator<Map.Entry<Bitmap.Config, NavigableMap<Integer, Integer>>> r1 = this.c.entrySet().iterator();
    L4:
        if (r1.hasNext() == false) goto L7;
        Map.Entry<Bitmap.Config, NavigableMap<Integer, Integer>> r2 = r1.next();
        r0.append(r2.getKey());
        r0.append('[');
        r0.append(r2.getValue());
        r0.append("], ");
        goto L4
    L7:
        if (this.c.isEmpty() == true) goto L9;
        r0.replace(r0.length() - 2, r0.length(), "");
    L9:
        r0.append(")}");
        return r0.toString();
    }
}
