package kmm.com.hummer.im._internals.mq;

import co.touchlab.stately.collections.IsoMutableMap;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.s0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class c {

    @NotNull
    public static final b d = null;
    private boolean a;

    @NotNull
    private final a b;

    @NotNull
    private final IsoMutableMap<String, Set<String>> c;

    @Metadata
    public interface a {
        void a(@NotNull Set<String> r1, @NotNull Set<String> r2);
    }

    @Metadata
    public static final class b {
        private b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker r1) {
            this();
        }
    }

    /* JADX INFO: renamed from: kmm.com.hummer.im._internals.mq.c$c, reason: collision with other inner class name */
    @Metadata
    public static final class C2765c implements kmm.com.hummer.im._internals.bridge.i {
        final /* synthetic */ c a;

        C2765c(c r1) {
            this.a = r1;
        }

        @Override // kmm.com.hummer.im._internals.bridge.i
        public void run() {
            c.a(this.a);
            c.b(this.a, false);
        }
    }

    static {
        d = new b(null);
    }

    public c(@NotNull a r4) {
        Intrinsics.checkNotNullParameter(r4, "callback");
        IsoMutableMap<String, Set<String>> r0 = new IsoMutableMap(null, null, 3, null);
        this.c = r0;
        r0.put("sub", new LinkedHashSet());
        r0.put("unsub", new LinkedHashSet());
        this.b = r4;
    }

    public static final /* synthetic */ void a(c r0) {
        r0.c();
    }

    public static final /* synthetic */ void b(c r0, boolean r1) {
        r0.a = r1;
    }

    private final void c() {
        a r0 = this.b;
        Set<String> r1 = this.c.get("sub");
        if (r1 == null) goto L6;
        Set<String> r2 = kotlin.collections.r.Z0(r1);
        if (r2 == null) goto L6;
    L7:
        Set<String> r3 = this.c.get("unsub");
        if (r3 == null) goto L11;
        Set<String> r4 = kotlin.collections.r.Z0(r3);
        if (r4 == null) goto L11;
    L12:
        r0.a(r2, r4);
        Set<String> r5 = this.c.get("sub");
        if (r5 == null) goto L15;
        r5.clear();
    L15:
        Set<String> r6 = this.c.get("unsub");
        if (r6 == null) goto L19;
        r6.clear();
        return;
    L19:
        return;
    L11:
        r4 = s0.d();
    L6:
        r2 = s0.d();
        goto L7
    }

    public final void d(@NotNull String r3, boolean r4) {
        Intrinsics.checkNotNullParameter(r3, "group");
        if (r4 == false) goto L10;
        Set<String> r5 = this.c.get("unsub");
        if (r5 == null) goto L7;
        r5.remove(r3);
    L7:
        Set<String> r6 = this.c.get("sub");
        if (r6 == null) goto L17;
    L15:
        r6.add(r3);
    L17:
        if (this.a == true) goto L20;
        this.a = true;
        kmm.com.hummer.im._internals.bridge.f.a.f().a(200, new C2765c(this));
        return;
    L20:
        return;
    L10:
        Set<String> r7 = this.c.get("sub");
        if (r7 == null) goto L13;
        r7.remove(r3);
    L13:
        r6 = this.c.get("unsub");
        if (r6 == null) goto L17;
        goto L15
    }
}
