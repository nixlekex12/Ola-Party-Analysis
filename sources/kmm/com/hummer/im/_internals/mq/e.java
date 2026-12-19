package kmm.com.hummer.im._internals.mq;

import co.touchlab.stately.collections.IsoMutableList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class e {

    @NotNull
    private final a a;
    private boolean b;

    @NotNull
    private final IsoMutableList<kmm.com.hummer.im.service.a.c> c;

    @Metadata
    public interface a {
        void a(@NotNull IsoMutableList<kmm.com.hummer.im.service.a.c> r1);
    }

    @Metadata
    public static final class b implements kmm.com.hummer.im._internals.bridge.i {
        final /* synthetic */ e a;

        b(e r1) {
            this.a = r1;
        }

        @Override // kmm.com.hummer.im._internals.bridge.i
        public void run() {
            e.a(this.a);
            e.b(this.a, false);
        }
    }

    public e(@NotNull a r3) {
        Intrinsics.checkNotNullParameter(r3, "callback");
        this.a = r3;
        this.c = new IsoMutableList(null, null, 3, null);
    }

    public static final /* synthetic */ void a(e r0) {
        r0.d();
    }

    public static final /* synthetic */ void b(e r0, boolean r1) {
        r0.b = r1;
    }

    private final void d() {
        if (this.c.size() <= 0) goto L6;
        IsoMutableList<kmm.com.hummer.im.service.a.c> r0 = new IsoMutableList(null, null, 3, null);
        r0.addAll(this.c);
        this.a.a(r0);
        this.c.clear();
        return;
    }

    public final void c(@NotNull kmm.com.hummer.im.service.a.c r4) {
        Intrinsics.checkNotNullParameter(r4, "rpc");
        this.c.add(r4);
        if (this.b == true) goto L6;
        this.b = true;
        kmm.com.hummer.im._internals.bridge.f.a.f().a(200, new b(this));
        return;
    }
}
