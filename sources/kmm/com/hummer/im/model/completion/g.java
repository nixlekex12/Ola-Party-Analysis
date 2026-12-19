package kmm.com.hummer.im.model.completion;

import kmm.com.hummer.im._internals.bridge.i;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class g<T> {

    @NotNull
    public static final c d = null;

    @NotNull
    private final kmm.com.hummer.im._internals.bridge.a a;

    @Nullable
    private kmm.com.hummer.im.model.completion.b b;

    @Nullable
    private kmm.com.hummer.im.model.completion.d<T> c;

    @Metadata
    public static final class a implements kmm.com.hummer.im.model.completion.d<T> {
        final /* synthetic */ kmm.com.hummer.im.b<T> a;

        a(kmm.com.hummer.im.b<T> r1) {
            this.a = r1;
        }

        @Override // kmm.com.hummer.im.model.completion.d
        public void onSuccess(T r2) {
            kmm.com.hummer.im.b<T> r0 = this.a;
            if (r0 == null) goto L6;
            r0.onSuccess(r2);
            return;
        }
    }

    @Metadata
    public static final class b implements kmm.com.hummer.im.model.completion.b {
        final /* synthetic */ kmm.com.hummer.im.b<T> a;

        b(kmm.com.hummer.im.b<T> r1) {
            this.a = r1;
        }

        @Override // kmm.com.hummer.im.model.completion.b
        public void a(@NotNull kmm.com.hummer.im.f r2) {
            Intrinsics.checkNotNullParameter(r2, "error");
            kmm.com.hummer.im.b<T> r0 = this.a;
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
        final /* synthetic */ g<T> a;
        final /* synthetic */ kmm.com.hummer.im.f b;

        d(g<T> r1, kmm.com.hummer.im.f r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // kmm.com.hummer.im._internals.bridge.i
        public void run() {
            kmm.com.hummer.im.model.completion.b r0 = g.a(this.a);
            if (r0 == null) goto L5;
            r0.a(this.b);
            return;
        L5:
            kmm.com.hummer.im._internals.bridge.h.d("RichCompletionArg", kmm.com.hummer.im._internals.log.trace.a.f.a("dispatchFailure").e("dispatchQueue async, failure handler = null"));
        }
    }

    @Metadata
    public static final class e implements i {
        final /* synthetic */ g<T> a;
        final /* synthetic */ T b;

        e(g<T> r1, T r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // kmm.com.hummer.im._internals.bridge.i
        public void run() {
            kmm.com.hummer.im.model.completion.d r0 = g.b(this.a);
            if (r0 == null) goto L5;
            r0.onSuccess(this.b);
            return;
        L5:
            kmm.com.hummer.im._internals.bridge.h.d("RichCompletionArg", kmm.com.hummer.im._internals.log.trace.a.f.a("dispatchSuccess").e("dispatchQueue async, success handler = null"));
        }
    }

    static {
        d = new c(null);
    }

    public g() {
        this.a = kmm.com.hummer.im._internals.bridge.f.a.a();
    }

    public g(@Nullable kmm.com.hummer.im.b<T> r3) {
        this();
        f(new a(r3)).e(new b(r3));
    }

    public static final /* synthetic */ kmm.com.hummer.im.model.completion.b a(g r0) {
        return r0.b;
    }

    public static final /* synthetic */ kmm.com.hummer.im.model.completion.d b(g r0) {
        return r0.c;
    }

    public final void c(@NotNull kmm.com.hummer.im.f r3) {
        Intrinsics.checkNotNullParameter(r3, "error");
        this.a.c(new d(this, r3));
    }

    public final void d(T r3) {
        this.a.c(new e(this, r3));
    }

    @NotNull
    public final g<T> e(@NotNull kmm.com.hummer.im.model.completion.b r2) {
        Intrinsics.checkNotNullParameter(r2, "failure");
        this.b = r2;
        return this;
    }

    @NotNull
    public final g<T> f(@NotNull kmm.com.hummer.im.model.completion.d<T> r2) {
        Intrinsics.checkNotNullParameter(r2, "success");
        this.c = r2;
        return this;
    }
}
