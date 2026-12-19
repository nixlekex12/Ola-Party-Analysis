package kotlinx.coroutines.scheduling;

import kotlin.jvm.JvmField;
import kotlinx.coroutines.i0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class j extends g {

    @JvmField
    @NotNull
    public final Runnable c;

    public j(@NotNull Runnable r1, long r2, @NotNull h r4) {
        super(r2, r4);
        this.c = r1;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.c.run();     // Catch: Throwable -> L5
        this.b.a();
        return;
    L5:
        th = move-exception;
        this.b.a();
        throw th;
    }

    @NotNull
    public String toString() {
        return "Task[" + i0.a(this.c) + '@' + i0.b(this.c) + ", " + this.a + ", " + this.b + ']';
    }
}
