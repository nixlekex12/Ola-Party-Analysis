package kmm.com.hummer.im.model.completion;

import kmm.com.hummer.im._internals.bridge.i;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class h<T1, T2> {

    @NotNull
    public static final c d = null;

    @NotNull
    private final kmm.com.hummer.im._internals.bridge.a a;

    @Nullable
    private kmm.com.hummer.im.model.completion.b b;

    @Nullable
    private kmm.com.hummer.im.model.completion.e<T1, T2> c;

    @Metadata
    public static final class a implements kmm.com.hummer.im.model.completion.e<T1, T2> {
        final /* synthetic */ kmm.com.hummer.im.c<T1, T2> a;

        a(kmm.com.hummer.im.c<T1, T2> r1) {
            this.a = r1;
        }

        @Override // kmm.com.hummer.im.model.completion.e
        public void b(T1 r2, T2 r3) {
            kmm.com.hummer.im.c<T1, T2> r0 = this.a;
            if (r0 == null) goto L6;
            r0.b(r2, r3);
            return;
        }
    }

    @Metadata
    public static final class b implements kmm.com.hummer.im.model.completion.b {
        final /* synthetic */ kmm.com.hummer.im.c<T1, T2> a;

        b(kmm.com.hummer.im.c<T1, T2> r1) {
            this.a = r1;
        }

        @Override // kmm.com.hummer.im.model.completion.b
        public void a(@NotNull kmm.com.hummer.im.f r2) {
            Intrinsics.checkNotNullParameter(r2, "error");
            kmm.com.hummer.im.c<T1, T2> r0 = this.a;
            if (r0 == null) goto L6;
            r0.a(r2);
            return;
        }
    }

    @Metadata
    public static final class c {
        private c() {
        }

        public /* synthetic */ c(DefaultConstructorMarker r1) {
            this();
        }
    }

    @Metadata
    public static final class d implements i {
        final /* synthetic */ h<T1, T2> a;
        final /* synthetic */ kmm.com.hummer.im.f b;

        d(h<T1, T2> r1, kmm.com.hummer.im.f r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // kmm.com.hummer.im._internals.bridge.i
        public void run() {
            kmm.com.hummer.im.model.completion.b r0 = h.a(this.a);
            if (r0 == null) goto L5;
            r0.a(this.b);
            return;
        L5:
            kmm.com.hummer.im._internals.bridge.h.d("RichCompletionArg", kmm.com.hummer.im._internals.log.trace.a.f.a("dispatchFailure").e("dispatchQueue async, failure handler = null"));
        }
    }

    @Metadata
    public static final class e implements i {
        final /* synthetic */ h<T1, T2> a;
        final /* synthetic */ T1 b;
        final /* synthetic */ T2 c;

        e(h<T1, T2> r1, T1 r2, T2 r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        @Override // kmm.com.hummer.im._internals.bridge.i
        public void run() {
            kmm.com.hummer.im.model.completion.e r0 = h.b(this.a);
            if (r0 == null) goto L5;
            r0.b(this.b, this.c);
            return;
        L5:
            kmm.com.hummer.im._internals.bridge.h.d("RichCompletionArg", kmm.com.hummer.im._internals.log.trace.a.f.a("dispatchSuccess").e("dispatchQueue async, success handler = null"));
        }
    }

    static {
        d = new c(null);
    }

    public h() {
        this.a = kmm.com.hummer.im._internals.bridge.f.a.a();
    }

    public h(@Nullable kmm.com.hummer.im.c<T1, T2> r3) {
        this();
        f(new a(r3)).e(new b(r3));
    }

    public static final /* synthetic */ kmm.com.hummer.im.model.completion.b a(h r0) {
        return r0.b;
    }

    public static final /* synthetic */ kmm.com.hummer.im.model.completion.e b(h r0) {
        return r0.c;
    }

    public final void c(@NotNull kmm.com.hummer.im.f r3) {
        Intrinsics.checkNotNullParameter(r3, "error");
        this.a.c(new d(this, r3));
    }

    public final void d(T1 r3, T2 r4) {
        this.a.c(new e(this, r3, r4));
    }

    @NotNull
    public final h<T1, T2> e(@Nullable kmm.com.hummer.im.model.completion.b r1) {
        this.b = r1;
        return this;
    }

    @NotNull
    public final h<T1, T2> f(@NotNull kmm.com.hummer.im.model.completion.e<T1, T2> r2) {
        Intrinsics.checkNotNullParameter(r2, "success");
        this.c = r2;
        return this;
    }
}
