package androidx.databinding;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public interface k<T> extends List<T> {

    public static abstract class a<T extends k> {
        public a() {
        }

        public abstract void a(T r1);

        public abstract void e(T r1, int r2, int r3);

        public abstract void f(T r1, int r2, int r3);

        public abstract void g(T r1, int r2, int r3, int r4);

        public abstract void h(T r1, int r2, int r3);
    }

    void addOnListChangedCallback(a<? extends k<T>> r1);

    void removeOnListChangedCallback(a<? extends k<T>> r1);
}
