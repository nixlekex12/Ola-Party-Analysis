package androidx.work.impl.utils.taskexecutor;

import android.os.Handler;
import android.os.Looper;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import androidx.work.impl.utils.j;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
@RestrictTo
public class b implements androidx.work.impl.utils.taskexecutor.a {
    private final j a;
    private final Handler b;
    private final Executor c;

    class a implements Executor {
        final /* synthetic */ b a;

        a(b r1) {
            this.a = r1;
        }

        @Override // java.util.concurrent.Executor
        public void execute(@NonNull Runnable r2) {
            this.a.c(r2);
        }
    }

    public b(@NonNull Executor r3) {
        this.b = new Handler(Looper.getMainLooper());
        this.c = new a(this);
        this.a = new j(r3);
    }

    @Override // androidx.work.impl.utils.taskexecutor.a
    public Executor a() {
        return this.c;
    }

    @Override // androidx.work.impl.utils.taskexecutor.a
    public void b(Runnable r2) {
        this.a.execute(r2);
    }

    public void c(Runnable r2) {
        this.b.post(r2);
    }

    @Override // androidx.work.impl.utils.taskexecutor.a
    @NonNull
    public j getBackgroundExecutor() {
        return this.a;
    }
}
