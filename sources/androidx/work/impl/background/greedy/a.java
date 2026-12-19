package androidx.work.impl.background.greedy;

import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import androidx.work.impl.model.p;
import androidx.work.j;
import androidx.work.n;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
@RestrictTo
public class a {
    static final String d = null;
    final b a;
    private final n b;
    private final Map<String, Runnable> c;

    /* JADX INFO: renamed from: androidx.work.impl.background.greedy.a$a, reason: collision with other inner class name */
    class RunnableC0098a implements Runnable {
        final /* synthetic */ p a;
        final /* synthetic */ a b;

        RunnableC0098a(a r1, p r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            j.c().a(a.d, String.format("Scheduling work %s", new Object[]{this.a.a}), new Throwable[0]);
            this.b.a.e(new p[]{this.a});
        }
    }

    static {
        d = j.f("DelayedWorkTracker");
    }

    public a(@NonNull b r1, @NonNull n r2) {
        this.a = r1;
        this.b = r2;
        this.c = new HashMap();
    }

    public void a(@NonNull p r6) {
        Runnable r0 = this.c.remove(r6.a);
        if (r0 == null) goto L5;
        this.b.cancel(r0);
    L5:
        RunnableC0098a r1 = new RunnableC0098a(this, r6);
        this.c.put(r6.a, r1);
        long r2 = System.currentTimeMillis();
        long r3 = r6.a() - r2;
        this.b.a(r3, r1);
    }

    public void b(@NonNull String r2) {
        Runnable r3 = this.c.remove(r2);
        if (r3 == null) goto L6;
        this.b.cancel(r3);
        return;
    }
}
