package androidx.work;

import android.annotation.SuppressLint;
import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"AddedAbstractMethod"})
public abstract class p {
    @RestrictTo
    protected p() {
    }

    @NonNull
    public static p d(@NonNull Context r0) {
        return androidx.work.impl.j.k(r0);
    }

    public static void e(@NonNull Context r0, @NonNull a r1) {
        androidx.work.impl.j.e(r0, r1);
    }

    @NonNull
    public abstract l a(@NonNull String r1);

    @NonNull
    public final l b(@NonNull q r1) {
        return c(Collections.singletonList(r1));
    }

    @NonNull
    public abstract l c(@NonNull List<? extends q> r1);
}
