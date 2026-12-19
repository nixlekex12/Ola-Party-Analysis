package me.drakeet.multitype;

import androidx.annotation.NonNull;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes10.dex */
public class g implements l {

    @NonNull
    private final List<Class<?>> a;

    @NonNull
    private final List<d<?, ?>> b;

    @NonNull
    private final List<e<?>> c;

    public g() {
        this.a = new ArrayList();
        this.b = new ArrayList();
        this.c = new ArrayList();
    }

    public g(int r2) {
        this.a = new ArrayList(r2);
        this.b = new ArrayList(r2);
        this.c = new ArrayList(r2);
    }

    @Override // me.drakeet.multitype.l
    @NonNull
    public d<?, ?> a(int r2) {
        return this.b.get(r2);
    }

    @Override // me.drakeet.multitype.l
    public boolean b(@NonNull Class<?> r4) {
        k.a(r4);
        boolean r0 = false;
    L3:
        int r1 = this.a.indexOf(r4);
        if (r1 == (-1)) goto L6;
        this.a.remove(r1);
        this.b.remove(r1);
        this.c.remove(r1);
        r0 = true;
        goto L3
    L6:
        return r0;
    }

    @Override // me.drakeet.multitype.l
    public <T> void c(@NonNull Class<? extends T> r2, @NonNull d<T, ?> r3, @NonNull e<T> r4) {
        k.a(r2);
        k.a(r3);
        k.a(r4);
        this.a.add(r2);
        this.b.add(r3);
        this.c.add(r4);
    }

    @Override // me.drakeet.multitype.l
    public int d(@NonNull Class<?> r4) {
        k.a(r4);
        int r0 = this.a.indexOf(r4);
        if (r0 == (-1)) goto L5;
        return r0;
    L5:
        int r1 = 0;
    L7:
        if (r1 >= this.a.size()) goto L12;
        if (this.a.get(r1).isAssignableFrom(r4) == true) goto L10;
        r1 = r1 + 1;
        goto L7
    L10:
        return r1;
    L12:
        return -1;
    }

    @Override // me.drakeet.multitype.l
    @NonNull
    public e<?> e(int r2) {
        return this.c.get(r2);
    }
}
