package androidx.recyclerview.widget;

import android.os.Handler;
import android.os.Looper;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public class d<T> {
    private static final Executor h = null;
    private final s a;
    final androidx.recyclerview.widget.c<T> b;
    Executor c;
    private final List<b<T>> d;

    @Nullable
    private List<T> e;

    @NonNull
    private List<T> f;
    int g;

    class a implements Runnable {
        final /* synthetic */ List a;
        final /* synthetic */ List b;
        final /* synthetic */ int c;
        final /* synthetic */ Runnable d;
        final /* synthetic */ d f;

        /* JADX INFO: renamed from: androidx.recyclerview.widget.d$a$a, reason: collision with other inner class name */
        class C0081a extends h.b {
            final /* synthetic */ a a;

            C0081a(a r1) {
                this.a = r1;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // androidx.recyclerview.widget.h.b
            public boolean areContentsTheSame(int r2, int r3) {
                Object r4 = this.a.a.get(r2);
                Object r5 = this.a.b.get(r3);
                if (r4 == null) goto L7;
                if (r5 == null) goto L7;
                return this.a.f.b.b().areContentsTheSame(r4, r5);
            L7:
                if (r4 != null) goto L12;
                if (r5 != null) goto L12;
                return true;
            L12:
                throw new AssertionError();
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // androidx.recyclerview.widget.h.b
            public boolean areItemsTheSame(int r2, int r3) {
                Object r4 = this.a.a.get(r2);
                Object r5 = this.a.b.get(r3);
                if (r4 == null) goto L7;
                if (r5 == null) goto L7;
                return this.a.f.b.b().areItemsTheSame(r4, r5);
            L7:
                if (r4 != null) goto L10;
                if (r5 != null) goto L10;
                return true;
            L10:
                return false;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // androidx.recyclerview.widget.h.b
            @Nullable
            public Object getChangePayload(int r2, int r3) {
                Object r4 = this.a.a.get(r2);
                Object r5 = this.a.b.get(r3);
                if (r4 == null) goto L8;
                if (r5 == null) goto L8;
                return this.a.f.b.b().getChangePayload(r4, r5);
            L8:
                throw new AssertionError();
            }

            @Override // androidx.recyclerview.widget.h.b
            public int getNewListSize() {
                return this.a.b.size();
            }

            @Override // androidx.recyclerview.widget.h.b
            public int getOldListSize() {
                return this.a.a.size();
            }
        }

        class b implements Runnable {
            final /* synthetic */ h.e a;
            final /* synthetic */ a b;

            b(a r1, h.e r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // java.lang.Runnable
            public void run() {
                a r0 = this.b;
                d r1 = r0.f;
                if (r1.g != r0.c) goto L6;
                r1.c(r0.b, this.a, r0.d);
                return;
            }
        }

        a(d r1, List r2, List r3, int r4, Runnable r5) {
            this.f = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
            this.d = r5;
        }

        @Override // java.lang.Runnable
        public void run() {
            h.e r0 = h.b(new C0081a(this));
            this.f.c.execute(new b(this, r0));
        }
    }

    public interface b<T> {
        void a(@NonNull List<T> r1, @NonNull List<T> r2);
    }

    private static class c implements Executor {
        final Handler a;

        c() {
            this.a = new Handler(Looper.getMainLooper());
        }

        @Override // java.util.concurrent.Executor
        public void execute(@NonNull Runnable r2) {
            this.a.post(r2);
        }
    }

    static {
        h = new c();
    }

    public d(@NonNull RecyclerView.Adapter r2, @NonNull h.f<T> r3) {
        this(new androidx.recyclerview.widget.b(r2), new androidx.recyclerview.widget.c.a(r3).a());
    }

    public d(@NonNull s r2, @NonNull androidx.recyclerview.widget.c<T> r3) {
        this.d = new CopyOnWriteArrayList();
        this.f = Collections.emptyList();
        this.a = r2;
        this.b = r3;
        if (r3.c() == null) goto L5;
        Executor r4 = r3.c();
    L6:
        this.c = r4;
        return;
    L5:
        r4 = h;
        goto L6
    }

    private void d(@NonNull List<T> r4, @Nullable Runnable r5) {
        Iterator<b<T>> r0 = this.d.iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        r0.next().a(r4, this.f);
        goto L4
    L6:
        if (r5 == null) goto L10;
        r5.run();
        return;
    }

    public void a(@NonNull b<T> r2) {
        this.d.add(r2);
    }

    @NonNull
    public List<T> b() {
        return this.f;
    }

    void c(@NonNull List<T> r2, @NonNull h.e r3, @Nullable Runnable r4) {
        List<T> r0 = this.f;
        this.e = r2;
        this.f = Collections.unmodifiableList(r2);
        r3.b(this.a);
        d(r0, r4);
    }

    public void e(@Nullable List<T> r2) {
        f(r2, null);
    }

    public void f(@Nullable List<T> r9, @Nullable Runnable r10) {
        int r5 = this.g + 1;
        this.g = r5;
        List<T> r3 = this.e;
        if (r9 != r3) goto L7;
        if (r10 == null) goto L16;
        r10.run();
        return;
    L16:
        return;
    L7:
        List<T> r0 = this.f;
        if (r9 != null) goto L11;
        int r11 = r3.size();
        this.e = null;
        this.f = Collections.emptyList();
        this.a.onRemoved(0, r11);
        d(r0, r10);
        return;
    L11:
        if (r3 != null) goto L14;
        this.e = r9;
        this.f = Collections.unmodifiableList(r9);
        this.a.onInserted(0, r9.size());
        d(r0, r10);
        return;
    L14:
        this.b.a().execute(new a(this, r3, r9, r5, r10));
    }
}
