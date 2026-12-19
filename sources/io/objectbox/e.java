package io.objectbox;

import io.objectbox.annotation.apihint.Internal;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Internal
public class e {
    public static <T> Cursor<T> a(a<T> r0) {
        return r0.e();
    }

    public static <T> long b(a<T> r2) {
        return r2.e().n();
    }

    public static void c(BoxStore r0, @Nullable io.objectbox.sync.a r1) {
        r0.h0(r1);
    }
}
