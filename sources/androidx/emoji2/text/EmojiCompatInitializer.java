package androidx.emoji2.text;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.WorkerThread;
import androidx.core.os.o;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.ProcessLifecycleInitializer;
import androidx.lifecycle.n;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.ThreadPoolExecutor;

/* JADX INFO: loaded from: classes.dex */
public class EmojiCompatInitializer implements androidx.startup.b<Boolean> {

    @RequiresApi
    static class a extends EmojiCompat.c {
        protected a(Context r2) {
            super(new b(r2));
            b(1);
        }
    }

    @RequiresApi
    static class b implements EmojiCompat.g {
        private final Context a;

        class a extends EmojiCompat.h {
            final /* synthetic */ EmojiCompat.h a;
            final /* synthetic */ ThreadPoolExecutor b;
            final /* synthetic */ b c;

            a(b r1, EmojiCompat.h r2, ThreadPoolExecutor r3) {
                this.c = r1;
                this.a = r2;
                this.b = r3;
            }

            @Override // androidx.emoji2.text.EmojiCompat.h
            public void a(@Nullable Throwable r2) {
                this.a.a(r2);     // Catch: Throwable -> L5
                this.b.shutdown();
                return;
            L5:
                th = move-exception;
                this.b.shutdown();
                throw th;
            }

            @Override // androidx.emoji2.text.EmojiCompat.h
            public void b(@NonNull j r2) {
                this.a.b(r2);     // Catch: Throwable -> L5
                this.b.shutdown();
                return;
            L5:
                th = move-exception;
                this.b.shutdown();
                throw th;
            }
        }

        b(Context r1) {
            this.a = r1.getApplicationContext();
        }

        public static /* synthetic */ void b(b r0, EmojiCompat.h r1, ThreadPoolExecutor r2) {
            r0.d(r1, r2);
        }

        private /* synthetic */ void d(EmojiCompat.h r1, ThreadPoolExecutor r2) {
            c(r1, r2);
        }

        @Override // androidx.emoji2.text.EmojiCompat.g
        public void a(@NonNull final EmojiCompat.h r3) {
            final ThreadPoolExecutor r0 = androidx.emoji2.text.b.b("EmojiCompatInitializer");
            r0.execute(new d(this, r3, r0));
        }

        @WorkerThread
        void c(@NonNull EmojiCompat.h r3, @NonNull ThreadPoolExecutor r4) {
            g r0 = androidx.emoji2.text.c.a(this.a);     // Catch: Throwable -> L7
            if (r0 == null) goto L6;
            r0.c(r4);     // Catch: Throwable -> L7
            r0.a().a(new a(this, r3, r4));     // Catch: Throwable -> L7
            return;
        L6:
            throw new RuntimeException("EmojiCompat font provider not available on this device.");     // Catch: Throwable -> L7
        L7:
            th = move-exception;
            r3.a(th);
            r4.shutdown();
        }
    }

    static class c implements Runnable {
        c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            o.a("EmojiCompat.EmojiCompatInitializer.run");     // Catch: Throwable -> L7
            if (EmojiCompat.h() == false) goto L5;
            EmojiCompat.b().k();     // Catch: Throwable -> L7
        L5:
            o.b();
            return;
        L7:
            th = move-exception;
            o.b();
            throw th;
        }
    }

    public EmojiCompatInitializer() {
    }

    @NonNull
    public Boolean a(@NonNull Context r2) {
        EmojiCompat.g(new a(r2));
        b(r2);
        return Boolean.TRUE;
    }

    @RequiresApi
    void b(@NonNull Context r2) {
        final Lifecycle r3 = ((n) androidx.startup.a.c(r2).d(ProcessLifecycleInitializer.class)).getLifecycle();
        r3.a(new AnonymousClass1(this, r3));
    }

    @RequiresApi
    void c() {
        androidx.emoji2.text.b.d().postDelayed(new c(), 500);
    }

    @Override // androidx.startup.b
    @NonNull
    public /* bridge */ /* synthetic */ Boolean create(@NonNull Context r1) {
        return a(r1);
    }

    @Override // androidx.startup.b
    @NonNull
    public List<Class<? extends androidx.startup.b<?>>> dependencies() {
        return Collections.singletonList(ProcessLifecycleInitializer.class);
    }
}
