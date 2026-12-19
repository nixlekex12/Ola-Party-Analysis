package me.drakeet.multitype;

import androidx.annotation.NonNull;
import java.util.Arrays;

/* JADX INFO: loaded from: classes10.dex */
final class b<T> implements e<T> {

    @NonNull
    private final a<T> a;

    @NonNull
    private final d<T, ?>[] b;

    private b(@NonNull a<T> r1, @NonNull d<T, ?>[] r2) {
        this.a = r1;
        this.b = r2;
    }

    @NonNull
    static <T> b<T> b(@NonNull a<T> r1, @NonNull d<T, ?>[] r2) {
        return new b(r1, r2);
    }

    @Override // me.drakeet.multitype.e
    public int a(int r4, @NonNull T r5) {
        Class<? extends d<T, ?>> r6 = this.a.a(r4, r5);
        int r0 = 0;
    L3:
        d<T, ?>[] r1 = this.b;
        if (r0 >= r1.length) goto L10;
        if (r1[r0].getClass().equals(r6) == true) goto L7;
        r0 = r0 + 1;
        goto L3
    L7:
        return r0;
    L10:
        throw new IndexOutOfBoundsException(String.format("%s is out of your registered binders'(%s) bounds.", new Object[]{r6.getName(), Arrays.toString(this.b)}));
    }
}
