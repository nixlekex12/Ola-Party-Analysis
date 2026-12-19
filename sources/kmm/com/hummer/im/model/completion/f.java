package kmm.com.hummer.im.model.completion;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kmm.com.hummer.im._internals.bridge.i;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class f {

    @NotNull
    public static final c i = null;

    @NotNull
    private final kmm.com.hummer.im._internals.bridge.a a;

    @NotNull
    private final List<i> b;

    @Nullable
    private kmm.com.hummer.im.model.completion.c c;

    @NotNull
    private final List<i> d;

    @NotNull
    private final List<i> e;

    @Nullable
    private kmm.com.hummer.im.model.completion.b f;

    @NotNull
    private final List<i> g;

    @Nullable
    private f h;

    @Metadata
    public static final class a implements kmm.com.hummer.im.model.completion.c {
        final /* synthetic */ kmm.com.hummer.im.a a;

        a(kmm.com.hummer.im.a r1) {
            this.a = r1;
        }

        @Override // kmm.com.hummer.im.model.completion.c
        public void onSuccess() {
            kmm.com.hummer.im.a r0 = this.a;
            if (r0 == null) goto L6;
            r0.onSuccess();
            return;
        }
    }

    @Metadata
    public static final class b implements kmm.com.hummer.im.model.completion.b {
        final /* synthetic */ kmm.com.hummer.im.a a;

        b(kmm.com.hummer.im.a r1) {
            this.a = r1;
        }

        @Override // kmm.com.hummer.im.model.completion.b
        public void a(@NotNull kmm.com.hummer.im.f r2) {
            Intrinsics.checkNotNullParameter(r2, "error");
            kmm.com.hummer.im.a r0 = this.a;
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

        public static final /* synthetic */ void a(c r0, List r1) {
            r0.b(r1);
        }

        private final void b(List<? extends i> r2) {
            Iterator<? extends i> r3 = r2.iterator();
        L4:
            if (r3.hasNext() == false) goto L6;
            r3.next().run();
            goto L4
        }
    }

    @Metadata
    public static final class d implements i {
        final /* synthetic */ f a;
        final /* synthetic */ kmm.com.hummer.im.f b;

        d(f r1, kmm.com.hummer.im.f r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // kmm.com.hummer.im._internals.bridge.i
        public void run() {
            c r0 = f.i;
            c.a(r0, f.e(this.a));
            kmm.com.hummer.im.model.completion.b r1 = f.b(this.a);
            if (r1 == null) goto L5;
            r1.a(this.b);
        L6:
            kmm.com.hummer.im.model.completion.a.a(f.a(this.a), this.b);
            c.a(r0, f.c(this.a));
            return;
        L5:
            kmm.com.hummer.im._internals.bridge.h.d("RichCompletion", kmm.com.hummer.im._internals.log.trace.a.f.a("dispatchFailure").e("dispatchFailure, failureHandler == null"));
            goto L6
        }
    }

    @Metadata
    public static final class e implements i {
        final /* synthetic */ f a;

        e(f r1) {
            this.a = r1;
        }

        @Override // kmm.com.hummer.im._internals.bridge.i
        public void run() {
            c r0 = f.i;
            c.a(r0, f.f(this.a));
            kmm.com.hummer.im.model.completion.c r1 = f.g(this.a);
            if (r1 == null) goto L5;
            r1.onSuccess();
        L6:
            kmm.com.hummer.im.model.completion.a.d(f.a(this.a));
            c.a(r0, f.d(this.a));
            return;
        L5:
            kmm.com.hummer.im._internals.bridge.h.d("RichCompletion", kmm.com.hummer.im._internals.log.trace.a.f.a("dispatchSuccess").e("dispatchSuccess, successHandler == null"));
            goto L6
        }
    }

    static {
        i = new c(null);
    }

    public f() {
        this.a = kmm.com.hummer.im._internals.bridge.f.a.a();
        this.b = new ArrayList();
        this.d = new ArrayList();
        this.e = new ArrayList();
        this.g = new ArrayList();
    }

    public f(@Nullable kmm.com.hummer.im.a r3) {
        this();
        m(new a(r3)).l(new b(r3));
    }

    public static final /* synthetic */ f a(f r0) {
        return r0.h;
    }

    public static final /* synthetic */ kmm.com.hummer.im.model.completion.b b(f r0) {
        return r0.f;
    }

    public static final /* synthetic */ List c(f r0) {
        return r0.g;
    }

    public static final /* synthetic */ List d(f r0) {
        return r0.d;
    }

    public static final /* synthetic */ List e(f r0) {
        return r0.e;
    }

    public static final /* synthetic */ List f(f r0) {
        return r0.b;
    }

    public static final /* synthetic */ kmm.com.hummer.im.model.completion.c g(f r0) {
        return r0.c;
    }

    @NotNull
    public final f h(@NotNull i r2) {
        Intrinsics.checkNotNullParameter(r2, "runnable");
        this.e.add(r2);
        return this;
    }

    @NotNull
    public final f i(@NotNull i r2) {
        Intrinsics.checkNotNullParameter(r2, "runnable");
        this.b.add(r2);
        return this;
    }

    public final void j(@NotNull kmm.com.hummer.im.f r3) {
        Intrinsics.checkNotNullParameter(r3, "error");
        this.a.c(new d(this, r3));
    }

    public final void k() {
        this.a.c(new e(this));
    }

    @NotNull
    public final f l(@Nullable kmm.com.hummer.im.model.completion.b r1) {
        this.f = r1;
        return this;
    }

    @NotNull
    public final f m(@Nullable kmm.com.hummer.im.model.completion.c r1) {
        this.c = r1;
        return this;
    }
}
