package androidx.work;

import androidx.annotation.IntRange;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes.dex */
public interface n {
    void a(@IntRange long r1, @NonNull Runnable r3);

    void cancel(@NonNull Runnable r1);
}
