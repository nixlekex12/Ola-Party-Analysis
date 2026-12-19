package tv.athena.util.pref;

import android.content.SharedPreferences;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import tv.athena.util.g;

/* JADX INFO: loaded from: classes12.dex */
@Metadata
public final class a extends c {
    private static volatile a c;
    public static final C2887a d = null;
    private b b;

    /* JADX INFO: renamed from: tv.athena.util.pref.a$a, reason: collision with other inner class name */
    @Metadata
    public static final class C2887a {
        private C2887a() {
        }

        public /* synthetic */ C2887a(DefaultConstructorMarker r1) {
            this();
        }

        @JvmStatic
        @Nullable
        public final a a() {
            if (a.e() != null) goto L16;
            monitor-enter(a.class);
        L12:
            th = move-exception;
            throw th;
        L7:
            if (a.e() != null) goto L9;
            SharedPreferences r2 = g.b().getSharedPreferences("CommonPref", 0);     // Catch: Throwable -> L12
            Intrinsics.d(r2, "RuntimeInfo.sAppContext.…ME, Context.MODE_PRIVATE)");     // Catch: Throwable -> L12
            a.f(new a(r2, null));     // Catch: Throwable -> L12
        L9:
            Unit r1 = Unit.a;     // Catch: Throwable -> L12
            monitor-exit(a.class);
        L16:
            return a.e();
        }
    }

    static {
        d = new C2887a(null);
    }

    private a(SharedPreferences r1) {
        super(r1);
    }

    public /* synthetic */ a(SharedPreferences r1, DefaultConstructorMarker r2) {
        this(r1);
    }

    public static final /* synthetic */ a e() {
        return c;
    }

    public static final /* synthetic */ void f(a r0) {
        c = r0;
    }

    @JvmStatic
    @Nullable
    public static final a g() {
        return d.a();
    }

    @Override // tv.athena.util.pref.c
    public void d(@NotNull String r3, @NotNull String r4) {
        Intrinsics.g(r3, "key");
        Intrinsics.g(r4, "value");
        super.d(r3, r4);
        if (this.b != null) goto L5;
        return;
    L5:
        if (r4.length() <= 300) goto L12;
        b r0 = this.b;
        if (r0 != null) goto L9;
        Intrinsics.r();
    L9:
        r0.a(r3, r4, "CommonPref");
        return;
    }
}
