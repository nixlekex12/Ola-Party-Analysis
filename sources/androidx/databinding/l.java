package androidx.databinding;

import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public interface l<K, V> extends Map<K, V> {

    public static abstract class a<T extends l<K, V>, K, V> {
        public a() {
        }
    }

    void b(a<? extends l<K, V>, K, V> r1);

    void e(a<? extends l<K, V>, K, V> r1);
}
