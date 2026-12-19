package androidx.core.os;

import android.os.Handler;
import androidx.annotation.NonNull;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    private static class a implements Executor {
        private final Handler a;

        a(@NonNull Handler r1) {
            this.a = (Handler) androidx.core.util.h.g(r1);
        }

        @Override // java.util.concurrent.Executor
        public void execute(@NonNull Runnable r3) {
            if (this.a.post((Runnable) androidx.core.util.h.g(r3)) == false) goto L6;
            return;
        L6:
            throw new RejectedExecutionException(this.a + " is shutting down");
        }
    }

    @NonNull
    public static Executor a(@NonNull Handler r1) {
        return new a(r1);
    }
}
