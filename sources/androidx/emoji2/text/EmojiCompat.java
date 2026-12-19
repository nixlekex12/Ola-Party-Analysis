package androidx.emoji2.text;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.Editable;
import android.view.KeyEvent;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import androidx.annotation.AnyThread;
import androidx.annotation.CheckResult;
import androidx.annotation.ColorInt;
import androidx.annotation.GuardedBy;
import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* JADX INFO: loaded from: classes.dex */
@AnyThread
public class EmojiCompat {
    private static final Object n = null;
    private static final Object o = null;

    @Nullable
    @GuardedBy
    private static volatile EmojiCompat p;

    @NonNull
    private final ReadWriteLock a;

    @NonNull
    @GuardedBy
    private final Set<e> b;

    @GuardedBy
    private volatile int c;

    @NonNull
    private final Handler d;

    @NonNull
    private final b e;

    @NonNull
    final g f;
    final boolean g;
    final boolean h;

    @Nullable
    final int[] i;
    private final boolean j;
    private final int k;
    private final int l;
    private final d m;

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo
    public @interface LoadStrategy {
    }

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo
    public @interface ReplaceStrategy {
    }

    @RequiresApi
    private static final class a extends b {
        private volatile androidx.emoji2.text.e b;
        private volatile j c;

        /* JADX INFO: renamed from: androidx.emoji2.text.EmojiCompat$a$a, reason: collision with other inner class name */
        class C0059a extends h {
            final /* synthetic */ a a;

            C0059a(a r1) {
                this.a = r1;
            }

            @Override // androidx.emoji2.text.EmojiCompat.h
            public void a(@Nullable Throwable r2) {
                this.a.a.m(r2);
            }

            @Override // androidx.emoji2.text.EmojiCompat.h
            public void b(@NonNull j r2) {
                this.a.d(r2);
            }
        }

        a(EmojiCompat r1) {
            super(r1);
        }

        @Override // androidx.emoji2.text.EmojiCompat.b
        void a() {
            C0059a r0 = new C0059a(this);     // Catch: Throwable -> L4
            this.a.f.a(r0);     // Catch: Throwable -> L4
            return;
        L4:
            th = move-exception;
            this.a.m(th);
        }

        @Override // androidx.emoji2.text.EmojiCompat.b
        CharSequence b(@NonNull CharSequence r7, int r8, int r9, int r10, boolean r11) {
            return this.b.h(r7, r8, r9, r10, r11);
        }

        @Override // androidx.emoji2.text.EmojiCompat.b
        void c(@NonNull EditorInfo r4) {
            r4.extras.putInt("android.support.text.emoji.emojiCompat_metadataVersion", this.c.e());
            r4.extras.putBoolean("android.support.text.emoji.emojiCompat_replaceAll", this.a.g);
        }

        void d(@NonNull j r9) {
            if (r9 != null) goto L5;
            this.a.m(new IllegalArgumentException("metadataRepo cannot be null"));
            return;
        L5:
            this.c = r9;
            j r3 = this.c;
            i r4 = new i();
            d r5 = EmojiCompat.a(this.a);
            EmojiCompat r0 = this.a;
            this.b = new androidx.emoji2.text.e(r3, r4, r5, r0.h, r0.i);
            this.a.n();
        }
    }

    private static class b {
        final EmojiCompat a;

        b(EmojiCompat r1) {
            this.a = r1;
        }

        void a() {
            throw null;
        }

        CharSequence b(@NonNull CharSequence r1, @IntRange int r2, @IntRange int r3, @IntRange int r4, boolean r5) {
            throw null;
        }

        void c(@NonNull EditorInfo r1) {
            throw null;
        }
    }

    public static abstract class c {

        @NonNull
        final g a;
        boolean b;
        boolean c;

        @Nullable
        int[] d;

        @Nullable
        Set<e> e;
        boolean f;
        int g;
        int h;

        @NonNull
        d i;

        protected c(@NonNull g r2) {
            this.g = -16711936;
            this.i = new androidx.emoji2.text.e.b();
            androidx.core.util.h.h(r2, "metadataLoader cannot be null.");
            this.a = r2;
        }

        @NonNull
        protected final g a() {
            return this.a;
        }

        @NonNull
        public c b(int r1) {
            this.h = r1;
            return this;
        }
    }

    public interface d {
        boolean a(@NonNull CharSequence r1, @IntRange int r2, @IntRange int r3, @IntRange int r4);
    }

    public static abstract class e {
        public e() {
        }

        public void a(@Nullable Throwable r1) {
        }

        public void b() {
        }
    }

    private static class f implements Runnable {
        private final List<e> a;
        private final Throwable b;
        private final int c;

        f(@NonNull e r3, int r4) {
            this(Arrays.asList(new e[]{(e) androidx.core.util.h.h(r3, "initCallback cannot be null")}), r4, null);
        }

        f(@NonNull Collection<e> r2, int r3) {
            this(r2, r3, null);
        }

        f(@NonNull Collection<e> r2, int r3, @Nullable Throwable r4) {
            androidx.core.util.h.h(r2, "initCallbacks cannot be null");
            this.a = new ArrayList(r2);
            this.c = r3;
            this.b = r4;
        }

        @Override // java.lang.Runnable
        public void run() {
            int r0 = this.a.size();
            int r2 = 0;
            if (this.c == 1) goto L6;
        L4:
            if (r2 >= r0) goto L8;
            this.a.get(r2).a(this.b);
            r2 = r2 + 1;
            goto L4
        L8:
            return;
        L6:
            if (r2 >= r0) goto L11;
            this.a.get(r2).b();
            r2 = r2 + 1;
            goto L6
        }
    }

    public interface g {
        void a(@NonNull h r1);
    }

    public static abstract class h {
        public h() {
        }

        public abstract void a(@Nullable Throwable r1);

        public abstract void b(@NonNull j r1);
    }

    @RequiresApi
    @RestrictTo
    static class i {
        i() {
        }

        androidx.emoji2.text.f a(@NonNull EmojiMetadata r2) {
            return new l(r2);
        }
    }

    static {
        n = new Object();
        o = new Object();
    }

    private EmojiCompat(@NonNull c r3) {
        this.a = new ReentrantReadWriteLock();
        this.c = 3;
        this.g = r3.b;
        this.h = r3.c;
        this.i = r3.d;
        this.j = r3.f;
        this.k = r3.g;
        this.f = r3.a;
        this.l = r3.h;
        this.m = r3.i;
        this.d = new Handler(Looper.getMainLooper());
        androidx.collection.b r0 = new androidx.collection.b();
        this.b = r0;
        Set<e> r1 = r3.e;
        if (r1 != null) goto L5;
    L7:
        this.e = new a(this);
        l();
        return;
    L5:
        if (r1.isEmpty() == true) goto L7;
        r0.addAll(r3.e);
        goto L7
    }

    static /* synthetic */ d a(EmojiCompat r0) {
        return r0.m;
    }

    @NonNull
    public static EmojiCompat b() {
        Object r0 = n;
        monitor-enter(r0);
        EmojiCompat r1 = p;     // Catch: Throwable -> L11
        if (r1 == null) goto L7;
        boolean r2 = true;
    L8:
        androidx.core.util.h.i(r2, "EmojiCompat is not initialized.\n\nYou must initialize EmojiCompat prior to referencing the EmojiCompat instance.\n\nThe most likely cause of this error is disabling the EmojiCompatInitializer\neither explicitly in AndroidManifest.xml, or by including\nandroidx.emoji2:emoji2-bundled.\n\nAutomatic initialization is typically performed by EmojiCompatInitializer. If\nyou are not expecting to initialize EmojiCompat manually in your application,\nplease check to ensure it has not been removed from your APK's manifest. You can\ndo this in Android Studio using Build > Analyze APK.\n\nIn the APK Analyzer, ensure that the startup entry for\nEmojiCompatInitializer and InitializationProvider is present in\n AndroidManifest.xml. If it is missing or contains tools:node=\"remove\", and you\nintend to use automatic configuration, verify:\n\n  1. Your application does not include emoji2-bundled\n  2. All modules do not contain an exclusion manifest rule for\n     EmojiCompatInitializer or InitializationProvider. For more information\n     about manifest exclusions see the documentation for the androidx startup\n     library.\n\nIf you intend to use emoji2-bundled, please call EmojiCompat.init. You can\nlearn more in the documentation for BundledEmojiCompatConfig.\n\nIf you intended to perform manual configuration, it is recommended that you call\nEmojiCompat.init immediately on application startup.\n\nIf you still cannot resolve this issue, please open a bug with your specific\nconfiguration to help improve error message.");     // Catch: Throwable -> L11
        monitor-exit(r0);     // Catch: Throwable -> L11
        return r1;
    L7:
        r2 = false;
    L11:
        th = move-exception;
        throw th;
    }

    public static boolean e(@NonNull InputConnection r0, @NonNull Editable r1, @IntRange int r2, @IntRange int r3, boolean r4) {
        return androidx.emoji2.text.e.c(r0, r1, r2, r3, r4);
    }

    public static boolean f(@NonNull Editable r0, int r1, @NonNull KeyEvent r2) {
        return androidx.emoji2.text.e.d(r0, r1, r2);
    }

    @NonNull
    public static EmojiCompat g(@NonNull c r2) {
        EmojiCompat r0 = p;
        if (r0 != null) goto L14;
        Object r1 = n;
        monitor-enter(r1);
        r0 = p;     // Catch: Throwable -> L11
        if (r0 != null) goto L9;
        r0 = new EmojiCompat(r2);     // Catch: Throwable -> L11
        p = r0;     // Catch: Throwable -> L11
    L9:
        monitor-exit(r1);     // Catch: Throwable -> L11
    L11:
        th = move-exception;
        throw th;
    L14:
        return r0;
    }

    public static boolean h() {
        if (p == null) goto L5;
        return true;
    L5:
        return false;
    }

    private boolean j() {
        if (d() == 1) goto L7;
        return false;
    L7:
        return true;
    }

    private void l() {
        this.a.writeLock().lock();
    L10:
        th = move-exception;
        this.a.writeLock().unlock();
        throw th;
    L4:
        if (this.l != 0) goto L6;
        this.c = 0;     // Catch: Throwable -> L10
    L6:
        this.a.writeLock().unlock();
        if (d() != 0) goto L15;
        this.e.a();
        return;
    }

    @ColorInt
    @RestrictTo
    public int c() {
        return this.k;
    }

    public int d() {
        this.a.readLock().lock();
        int r0 = this.c;     // Catch: Throwable -> L6
        this.a.readLock().unlock();
        return r0;
    L6:
        th = move-exception;
        this.a.readLock().unlock();
        throw th;
    }

    @RestrictTo
    public boolean i() {
        return this.j;
    }

    public void k() {
        boolean r2 = true;
        if (this.l == 1) goto L6;
        r2 = false;
    L6:
        androidx.core.util.h.i(r2, "Set metadataLoadStrategy to LOAD_STRATEGY_MANUAL to execute manual loading");
        if (j() == false) goto L9;
        return;
    L9:
        this.a.writeLock().lock();
    L17:
        th = move-exception;
        this.a.writeLock().unlock();
        throw th;
    L11:
        if (this.c != 0) goto L14;
        this.a.writeLock().unlock();
        return;
    L14:
        this.c = 0;     // Catch: Throwable -> L17
        this.a.writeLock().unlock();
        this.e.a();
    }

    void m(@Nullable Throwable r5) {
        ArrayList r0 = new ArrayList();
        this.a.writeLock().lock();
        this.c = 2;     // Catch: Throwable -> L6
        r0.addAll(this.b);     // Catch: Throwable -> L6
        this.b.clear();     // Catch: Throwable -> L6
        this.a.writeLock().unlock();
        this.d.post(new f(r0, this.c, r5));
        return;
    L6:
        th = move-exception;
        this.a.writeLock().unlock();
        throw th;
    }

    void n() {
        ArrayList r0 = new ArrayList();
        this.a.writeLock().lock();
        this.c = 1;     // Catch: Throwable -> L6
        r0.addAll(this.b);     // Catch: Throwable -> L6
        this.b.clear();     // Catch: Throwable -> L6
        this.a.writeLock().unlock();
        this.d.post(new f(r0, this.c));
        return;
    L6:
        th = move-exception;
        this.a.writeLock().unlock();
        throw th;
    }

    @Nullable
    @CheckResult
    public CharSequence o(@Nullable CharSequence r3) {
        if (r3 != null) goto L5;
        int r1 = 0;
    L7:
        return p(r3, 0, r1);
    L5:
        r1 = r3.length();
        goto L7
    }

    @Nullable
    @CheckResult
    public CharSequence p(@Nullable CharSequence r2, @IntRange int r3, @IntRange int r4) {
        return q(r2, r3, r4, Integer.MAX_VALUE);
    }

    @Nullable
    @CheckResult
    public CharSequence q(@Nullable CharSequence r7, @IntRange int r8, @IntRange int r9, @IntRange int r10) {
        return r(r7, r8, r9, r10, 0);
    }

    @Nullable
    @CheckResult
    public CharSequence r(@Nullable CharSequence r8, @IntRange int r9, @IntRange int r10, @IntRange int r11, int r12) {
        androidx.core.util.h.i(j(), "Not initialized yet");
        androidx.core.util.h.e(r9, "start cannot be negative");
        androidx.core.util.h.e(r10, "end cannot be negative");
        androidx.core.util.h.e(r11, "maxEmojiCount cannot be negative");
        if (r9 > r10) goto L5;
        boolean r2 = true;
    L6:
        androidx.core.util.h.b(r2, "start should be <= than end");
        if (r8 != null) goto L11;
        return null;
    L11:
        if (r9 > r8.length()) goto L13;
        boolean r3 = true;
    L14:
        androidx.core.util.h.b(r3, "start should be < than charSequence length");
        if (r10 > r8.length()) goto L17;
        boolean r4 = true;
    L18:
        androidx.core.util.h.b(r4, "end should be < than charSequence length");
        if (r8.length() == 0) goto L30;
        if (r9 == r10) goto L31;
        if (r12 != 1) goto L24;
        boolean r6 = true;
    L29:
        return this.e.b(r8, r9, r10, r11, r6);
    L24:
        if (r12 == 2) goto L26;
        r6 = this.g;
        goto L29
    L26:
        r6 = false;
        goto L29
    L31:
        return r8;
    L30:
        return r8;
    L17:
        r4 = false;
        goto L18
    L13:
        r3 = false;
        goto L14
    L5:
        r2 = false;
        goto L6
    }

    public void s(@NonNull e r4) {
        androidx.core.util.h.h(r4, "initCallback cannot be null");
        this.a.writeLock().lock();
    L12:
        th = move-exception;
        this.a.writeLock().unlock();
        throw th;
    L4:
        if (this.c != 1) goto L6;
    L9:
        this.d.post(new f(r4, this.c));     // Catch: Throwable -> L12
    L10:
        this.a.writeLock().unlock();
        return;
    L6:
        if (this.c == 2) goto L9;
        this.b.add(r4);     // Catch: Throwable -> L12
        goto L10
    }

    public void t(@NonNull e r2) {
        androidx.core.util.h.h(r2, "initCallback cannot be null");
        this.a.writeLock().lock();
        this.b.remove(r2);     // Catch: Throwable -> L6
        this.a.writeLock().unlock();
        return;
    L6:
        th = move-exception;
        this.a.writeLock().unlock();
        throw th;
    }

    public void u(@NonNull EditorInfo r2) {
        if (j() == false) goto L11;
        if (r2 != null) goto L7;
        return;
    L7:
        if (r2.extras != null) goto L9;
        r2.extras = new Bundle();
    L9:
        this.e.c(r2);
        return;
    }
}
