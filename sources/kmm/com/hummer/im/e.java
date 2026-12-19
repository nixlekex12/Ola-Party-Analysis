package kmm.com.hummer.im;

import android.content.Context;
import java.util.Set;
import kmm.com.hummer.im._internals.log.HummerLog;
import kmm.com.hummer.im._internals.shared.j;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.z;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class e {

    @NotNull
    public static final e a = null;

    static {
        a = new e();
    }

    private e() {
    }

    @JvmStatic
    public static final void a(@NotNull g r1) {
        Intrinsics.checkNotNullParameter(r1, "listener");
        d.a.o(r1);
    }

    @JvmStatic
    public static final void b(@Nullable a r1) {
        d.a.q(r1);
    }

    @JvmStatic
    @Nullable
    public static final kmm.com.hummer.im.model.id.e c() {
        return d.a.u();
    }

    @JvmStatic
    @Nullable
    public static final <Service> Service d(@NotNull kotlin.reflect.c<Service> r1) {
        Intrinsics.checkNotNullParameter(r1, "serviceClass");
        return (Service) j.j(r1);
    }

    @JvmStatic
    @NotNull
    public static final State e() {
        return d.a.w();
    }

    @NotNull
    public static final String f() {
        return "2.11.2";
    }

    @JvmStatic
    public static final void g(@NotNull Context r0, long r1, @Nullable kmm.com.hummer.im.model.auth.a r3) {
        Intrinsics.checkNotNullParameter(r0, "appContext");
        kmm.com.hummer.im._internals.a.b = r0.getApplicationContext();
        kmm.com.hummer.im._internals.a.c = Long.valueOf(r1);
        a.l();
        d.a.z(r1, f());
    }

    @JvmStatic
    @JvmOverloads
    public static final void h(long r11, @Nullable String r13, @Nullable Set<String> r14, @NotNull String r15, @Nullable a r16) {
        Intrinsics.checkNotNullParameter(r15, "token");
        d.G(d.a, r11, r13, null, r14, r15, r16, 4, null);
    }

    public static /* synthetic */ void i(long r6, String r8, Set r9, String r10, a r11, int r12, Object r13) {
        if ((r12 & 8) == 0) goto L5;
        r10 = "";
    L5:
        h(r6, r8, r9, r10, r11);
    }

    @JvmStatic
    public static final void j(@NotNull kmm.com.hummer.im.service.a r1) {
        Intrinsics.checkNotNullParameter(r1, "channel");
        j.r(z.b(kmm.com.hummer.im.service.a.class), r1);
    }

    @JvmStatic
    public static final void k(@NotNull g r1) {
        Intrinsics.checkNotNullParameter(r1, "listener");
        d.a.J(r1);
    }

    private final void l() {
        if (HummerLog.d() != null) goto L6;
        HummerLog.f(new kmm.com.hummer.im._internals.log.a("HMR"));
        return;
    }
}
