package androidx.emoji2.text;

import android.content.Context;
import android.content.pm.PackageManager;
import android.database.ContentObserver;
import android.graphics.Typeface;
import android.os.Handler;
import androidx.annotation.GuardedBy;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.annotation.WorkerThread;
import androidx.core.graphics.h0;
import androidx.core.os.o;
import androidx.core.provider.FontsContractCompat;
import java.nio.ByteBuffer;
import java.util.concurrent.Executor;
import java.util.concurrent.ThreadPoolExecutor;

/* JADX INFO: loaded from: classes.dex */
public class g extends EmojiCompat.c {
    private static final a j = null;

    @RestrictTo
    public static class a {
        public a() {
        }

        @Nullable
        public Typeface a(@NonNull Context r3, @NonNull FontsContractCompat.b r4) throws PackageManager.NameNotFoundException {
            return FontsContractCompat.a(r3, null, new FontsContractCompat.b[]{r4});
        }

        @NonNull
        public FontsContractCompat.a b(@NonNull Context r2, @NonNull androidx.core.provider.e r3) throws PackageManager.NameNotFoundException {
            return FontsContractCompat.b(r2, null, r3);
        }

        public void c(@NonNull Context r1, @NonNull ContentObserver r2) {
            r1.getContentResolver().unregisterContentObserver(r2);
        }
    }

    private static class b implements EmojiCompat.g {

        @NonNull
        private final Context a;

        @NonNull
        private final androidx.core.provider.e b;

        @NonNull
        private final a c;

        @NonNull
        private final Object d;

        @Nullable
        @GuardedBy
        private Handler e;

        @Nullable
        @GuardedBy
        private Executor f;

        @Nullable
        @GuardedBy
        private ThreadPoolExecutor g;

        @Nullable
        @GuardedBy
        EmojiCompat.h h;

        @Nullable
        @GuardedBy
        private ContentObserver i;

        @Nullable
        @GuardedBy
        private Runnable j;

        b(@NonNull Context r2, @NonNull androidx.core.provider.e r3, @NonNull a r4) {
            this.d = new Object();
            androidx.core.util.h.h(r2, "Context cannot be null");
            androidx.core.util.h.h(r3, "FontRequest cannot be null");
            this.a = r2.getApplicationContext();
            this.b = r3;
            this.c = r4;
        }

        private void b() {
            Object r0 = this.d;
            monitor-enter(r0);
            this.h = null;     // Catch: Throwable -> L17
            ContentObserver r2 = this.i;     // Catch: Throwable -> L17
            if (r2 == null) goto L8;
            this.c.c(this.a, r2);     // Catch: Throwable -> L17
            this.i = null;     // Catch: Throwable -> L17
        L8:
            Handler r3 = this.e;     // Catch: Throwable -> L17
            if (r3 == null) goto L11;
            r3.removeCallbacks(this.j);     // Catch: Throwable -> L17
        L11:
            this.e = null;     // Catch: Throwable -> L17
            ThreadPoolExecutor r4 = this.g;     // Catch: Throwable -> L17
            if (r4 == null) goto L14;
            r4.shutdown();     // Catch: Throwable -> L17
        L14:
            this.f = null;     // Catch: Throwable -> L17
            this.g = null;     // Catch: Throwable -> L17
            monitor-exit(r0);     // Catch: Throwable -> L17
            return;
        L17:
            th = move-exception;
            throw th;
        }

        @WorkerThread
        private FontsContractCompat.b e() {
            FontsContractCompat.a r0 = this.c.b(this.a, this.b);     // Catch: PackageManager.NameNotFoundException -> L15
            if (r0.c() != 0) goto L14;
            FontsContractCompat.b[] r1 = r0.b();
            if (r1 == null) goto L12;
            if (r1.length == 0) goto L12;
            return r1[0];
        L12:
            throw new RuntimeException("fetchFonts failed (empty result)");
        L14:
            throw new RuntimeException("fetchFonts failed (" + r0.c() + ")");
        L15:
            e = move-exception;
            throw new RuntimeException("provider not found", e);
        }

        @Override // androidx.emoji2.text.EmojiCompat.g
        @RequiresApi
        public void a(@NonNull EmojiCompat.h r2) {
            androidx.core.util.h.h(r2, "LoaderCallback cannot be null");
            Object r0 = this.d;
            monitor-enter(r0);
            this.h = r2;     // Catch: Throwable -> L8
            monitor-exit(r0);     // Catch: Throwable -> L8
            d();
            return;
        L8:
            th = move-exception;
            throw th;
        }

        @RequiresApi
        @WorkerThread
        void c() {
            Object r0 = this.d;
            monitor-enter(r0);
        L54:
            th = move-exception;
            throw th;
        L5:
            if (this.h != null) goto L8;
            monitor-exit(r0);     // Catch: Throwable -> L54
            return;
        L8:
            monitor-exit(r0);     // Catch: Throwable -> L54
            FontsContractCompat.b r1 = e();     // Catch: Throwable -> L42
            int r2 = r1.b();     // Catch: Throwable -> L42
            if (r2 != 2) goto L19;
            Object r3 = this.d;     // Catch: Throwable -> L42
            monitor-enter(r3);     // Catch: Throwable -> L42
            monitor-exit(r3);     // Catch: Throwable -> L17
        L17:
            th = move-exception;
            throw th;     // Catch: Throwable -> L42
        L19:
            if (r2 != 0) goto L41;
            o.a("EmojiCompat.FontRequestEmojiCompatConfig.buildTypeface");     // Catch: Throwable -> L37
            Typeface r4 = this.c.a(this.a, r1);     // Catch: Throwable -> L37
            ByteBuffer r5 = h0.f(this.a, null, r1.d());     // Catch: Throwable -> L37
            if (r5 == null) goto L36;
            if (r4 == null) goto L36;
            j r6 = j.b(r4, r5);     // Catch: Throwable -> L37
            o.b();     // Catch: Throwable -> L42
            Object r7 = this.d;     // Catch: Throwable -> L42
            monitor-enter(r7);     // Catch: Throwable -> L42
            EmojiCompat.h r8 = this.h;     // Catch: Throwable -> L32
            if (r8 == null) goto L29;
            r8.b(r6);     // Catch: Throwable -> L32
        L29:
            monitor-exit(r7);     // Catch: Throwable -> L32
            b();     // Catch: Throwable -> L42
            return;
        L32:
            th = move-exception;
            throw th;     // Catch: Throwable -> L42
        L36:
            throw new RuntimeException("Unable to open file.");     // Catch: Throwable -> L37
        L37:
            th = move-exception;
            o.b();     // Catch: Throwable -> L42
            throw th;     // Catch: Throwable -> L42
        L41:
            throw new RuntimeException("fetchFonts result is not OK. (" + r2 + ")");     // Catch: Throwable -> L42
        L42:
            th = move-exception;
            monitor-enter(this.d);
            EmojiCompat.h r9 = this.h;     // Catch: Throwable -> L51
            if (r9 == null) goto L48;
            r9.a(th);     // Catch: Throwable -> L51
        L48:
            b();
            return;
        L51:
            th = move-exception;
            throw th;
        }

        @RequiresApi
        void d() {
            Object r0 = this.d;
            monitor-enter(r0);
        L14:
            th = move-exception;
            throw th;
        L5:
            if (this.h != null) goto L9;
            monitor-exit(r0);     // Catch: Throwable -> L14
            return;
        L9:
            if (this.f != null) goto L11;
            ThreadPoolExecutor r1 = androidx.emoji2.text.b.b("emojiCompat");     // Catch: Throwable -> L14
            this.g = r1;     // Catch: Throwable -> L14
            this.f = r1;     // Catch: Throwable -> L14
        L11:
            this.f.execute(new h(this));     // Catch: Throwable -> L14
            monitor-exit(r0);     // Catch: Throwable -> L14
        }

        public void f(@NonNull Executor r2) {
            Object r0 = this.d;
            monitor-enter(r0);
            this.f = r2;     // Catch: Throwable -> L7
            monitor-exit(r0);     // Catch: Throwable -> L7
            return;
        L7:
            th = move-exception;
            throw th;
        }
    }

    static {
        j = new a();
    }

    public g(@NonNull Context r3, @NonNull androidx.core.provider.e r4) {
        super(new b(r3, r4, j));
    }

    @NonNull
    public g c(@NonNull Executor r2) {
        ((b) a()).f(r2);
        return this;
    }
}
