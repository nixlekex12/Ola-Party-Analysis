package kotlin.io;

import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import java.io.File;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.Iterator;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.sequences.Sequence;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class f implements Sequence<File> {

    @NotNull
    private final File a;

    @NotNull
    private final FileWalkDirection b;

    @Nullable
    private final Function1<File, Boolean> c;

    @Nullable
    private final Function1<File, Unit> d;

    @Nullable
    private final Function2<File, IOException, Unit> e;
    private final int f;

    @SourceDebugExtension
    private static abstract class a extends c {
        public a(@NotNull File r2) {
            Intrinsics.checkNotNullParameter(r2, "rootDir");
            super(r2);
        }
    }

    private final class b extends kotlin.collections.a<File> {

        @NotNull
        private final ArrayDeque<c> c;
        final /* synthetic */ f d;

        private final class a extends a {
            private boolean b;

            @Nullable
            private File[] c;
            private int d;
            private boolean e;
            final /* synthetic */ b f;

            public a(@NotNull b r2, File r3) {
                Intrinsics.checkNotNullParameter(r3, "rootDir");
                this.f = r2;
                super(r3);
            }

            @Override // kotlin.io.f.c
            @Nullable
            public File b() {
                if (this.e == false) goto L5;
            L19:
                File[] r0 = this.c;
                if (r0 == null) goto L26;
                int r3 = this.d;
                Intrinsics.e(r0);
                if (r3 >= r0.length) goto L26;
                File[] r1 = this.c;
                Intrinsics.e(r1);
                int r2 = this.d;
                this.d = r2 + 1;
                return r1[r2];
            L26:
                if (this.b == true) goto L29;
                this.b = true;
                return a();
            L29:
                Function1 r4 = f.f(this.f.d);
                if (r4 == null) goto L32;
                r4.invoke(a());
            L32:
                return null;
            L5:
                if (this.c != null) goto L19;
                Function1 r5 = f.d(this.f.d);
                boolean r6 = false;
                if (r5 != null) goto L9;
            L11:
                if (r6 == false) goto L13;
                return null;
            L13:
                File[] r7 = a().listFiles();
                this.c = r7;
                if (r7 != null) goto L19;
                Function2 r8 = f.e(this.f.d);
                if (r8 == null) goto L18;
                r8.invoke(a(), new AccessDeniedException(a(), null, "Cannot list files in a directory", 2, null));
            L18:
                this.e = true;
                goto L19
            L9:
                if (((Boolean) r5.invoke(a())).booleanValue() == true) goto L11;
                r6 = true;
                goto L11
            }
        }

        /* JADX INFO: renamed from: kotlin.io.f$b$b, reason: collision with other inner class name */
        @SourceDebugExtension
        private final class C2793b extends c {
            private boolean b;
            final /* synthetic */ b c;

            public C2793b(@NotNull b r2, File r3) {
                Intrinsics.checkNotNullParameter(r3, "rootFile");
                this.c = r2;
                super(r3);
            }

            @Override // kotlin.io.f.c
            @Nullable
            public File b() {
                if (this.b == false) goto L6;
                return null;
            L6:
                this.b = true;
                return a();
            }
        }

        private final class c extends a {
            private boolean b;

            @Nullable
            private File[] c;
            private int d;
            final /* synthetic */ b e;

            public c(@NotNull b r2, File r3) {
                Intrinsics.checkNotNullParameter(r3, "rootDir");
                this.e = r2;
                super(r3);
            }

            @Override // kotlin.io.f.c
            @Nullable
            public File b() {
                if (this.b == true) goto L13;
                Function1 r0 = f.d(this.e.d);
                boolean r2 = false;
                if (r0 != null) goto L7;
            L9:
                if (r2 == false) goto L11;
                return null;
            L11:
                this.b = true;
                return a();
            L7:
                if (((Boolean) r0.invoke(a())).booleanValue() == true) goto L9;
                r2 = true;
                goto L9
            L13:
                File[] r1 = this.c;
                if (r1 == null) goto L23;
                int r3 = this.d;
                Intrinsics.e(r1);
                if (r3 < r1.length) goto L23;
                Function1 r4 = f.f(this.e.d);
                if (r4 == null) goto L21;
                r4.invoke(a());
            L21:
                return null;
            L23:
                if (this.c != null) goto L37;
                File[] r5 = a().listFiles();
                this.c = r5;
                if (r5 != null) goto L29;
                Function2 r6 = f.e(this.e.d);
                if (r6 == null) goto L29;
                r6.invoke(a(), new AccessDeniedException(a(), null, "Cannot list files in a directory", 2, null));
            L29:
                File[] r7 = this.c;
                if (r7 == null) goto L33;
                Intrinsics.e(r7);
                if (r7.length != 0) goto L37;
            L33:
                Function1 r8 = f.f(this.e.d);
                if (r8 == null) goto L36;
                r8.invoke(a());
            L36:
                return null;
            L37:
                File[] r9 = this.c;
                Intrinsics.e(r9);
                int r10 = this.d;
                this.d = r10 + 1;
                return r9[r10];
            }
        }

        public /* synthetic */ class d {
            public static final /* synthetic */ int[] a = null;

            static {
                int[] r0 = new int[FileWalkDirection.values().length];
                r0[FileWalkDirection.TOP_DOWN.ordinal()] = 1;     // Catch: NoSuchFieldError -> L7
            L9:
                r0[FileWalkDirection.BOTTOM_UP.ordinal()] = 2;     // Catch: NoSuchFieldError -> L8
            L5:
                a = r0;
            }
        }

        public b(f r3) {
            this.d = r3;
            ArrayDeque<c> r0 = new ArrayDeque();
            this.c = r0;
            if (f.g(r3).isDirectory() == false) goto L6;
            r0.push(f(f.g(r3)));
            return;
        L6:
            if (f.g(r3).isFile() == false) goto L8;
            r0.push(new C2793b(this, f.g(r3)));
            return;
        L8:
            b();
        }

        private final a f(File r3) {
            FileWalkDirection r0 = f.b(this.d);
            int r1 = d.a[r0.ordinal()];
            if (r1 == 1) goto L10;
            if (r1 != 2) goto L8;
            return new a(this, r3);
        L8:
            throw new NoWhenBranchMatchedException();
        L10:
            return new c(this, r3);
        }

        private final File g() {
        L2:
            c r0 = this.c.peek();
            if (r0 == null) goto L4;
            File r1 = r0.b();
            if (r1 == null) goto L8;
            if (Intrinsics.c(r1, r0.a()) == true) goto L17;
            if (r1.isDirectory() == false) goto L17;
            if (this.c.size() >= f.c(this.d)) goto L17;
            this.c.push(f(r1));
        L17:
            return r1;
        L8:
            this.c.pop();
            goto L2
        L4:
            return null;
        }

        @Override // kotlin.collections.a
        protected void a() {
            File r0 = g();
            if (r0 == null) goto L5;
            d(r0);
            return;
        L5:
            b();
        }
    }

    private static abstract class c {

        @NotNull
        private final File a;

        public c(@NotNull File r2) {
            Intrinsics.checkNotNullParameter(r2, "root");
            this.a = r2;
        }

        @NotNull
        public final File a() {
            return this.a;
        }

        @Nullable
        public abstract File b();
    }

    public f(@NotNull File r11, @NotNull FileWalkDirection r12) {
        Intrinsics.checkNotNullParameter(r11, "start");
        Intrinsics.checkNotNullParameter(r12, HiAnalyticsConstant.HaKey.BI_KEY_DIRECTION);
        this(r11, r12, null, null, null, 0, 32, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private f(File r1, FileWalkDirection r2, Function1<? super File, Boolean> r3, Function1<? super File, Unit> r4, Function2<? super File, ? super IOException, Unit> r5, int r6) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.e = r5;
        this.f = r6;
    }

    /* synthetic */ f(File r8, FileWalkDirection r9, Function1 r10, Function1 r11, Function2 r12, int r13, int r14, DefaultConstructorMarker r15) {
        if ((r14 & 2) == 0) goto L5;
        r9 = FileWalkDirection.TOP_DOWN;
    L5:
        FileWalkDirection r2 = r9;
        if ((r14 & 32) == 0) goto L8;
        int r6 = Integer.MAX_VALUE;
    L9:
        this(r8, r2, r10, r11, r12, r6);
        return;
    L8:
        r6 = r13;
        goto L9
    }

    public static final /* synthetic */ FileWalkDirection b(f r0) {
        return r0.b;
    }

    public static final /* synthetic */ int c(f r0) {
        return r0.f;
    }

    public static final /* synthetic */ Function1 d(f r0) {
        return r0.c;
    }

    public static final /* synthetic */ Function2 e(f r0) {
        return r0.e;
    }

    public static final /* synthetic */ Function1 f(f r0) {
        return r0.d;
    }

    public static final /* synthetic */ File g(f r0) {
        return r0.a;
    }

    @NotNull
    public final f h(@NotNull Function2<? super File, ? super IOException, Unit> r9) {
        Intrinsics.checkNotNullParameter(r9, "function");
        return new f(this.a, this.b, this.c, this.d, r9, this.f);
    }

    @Override // kotlin.sequences.Sequence
    @NotNull
    public Iterator<File> iterator() {
        return new b(this);
    }
}
