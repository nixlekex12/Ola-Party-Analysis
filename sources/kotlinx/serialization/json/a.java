package kotlinx.serialization.json;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.internal.WriteMode;
import kotlinx.serialization.json.internal.a0;
import kotlinx.serialization.json.internal.b0;
import kotlinx.serialization.json.internal.k0;
import kotlinx.serialization.json.internal.n0;
import kotlinx.serialization.json.internal.p0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public abstract class a implements kotlinx.serialization.j {

    @NotNull
    public static final C2802a d = null;

    @NotNull
    private final e a;

    @NotNull
    private final kotlinx.serialization.modules.d b;

    @NotNull
    private final kotlinx.serialization.json.internal.u c;

    /* JADX INFO: renamed from: kotlinx.serialization.json.a$a, reason: collision with other inner class name */
    @Metadata
    public static final class C2802a extends a {
        private C2802a() {
            super(new e(false, false, false, false, false, false, null, false, false, null, false, false, 4095, null), kotlinx.serialization.modules.e.a(), null);
        }

        public /* synthetic */ C2802a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        d = new C2802a(null);
    }

    private a(e r1, kotlinx.serialization.modules.d r2) {
        this.a = r1;
        this.b = r2;
        this.c = new kotlinx.serialization.json.internal.u();
    }

    public /* synthetic */ a(e r1, kotlinx.serialization.modules.d r2, DefaultConstructorMarker r3) {
        this(r1, r2);
    }

    @Override // kotlinx.serialization.f
    @NotNull
    public kotlinx.serialization.modules.d a() {
        return this.b;
    }

    @Override // kotlinx.serialization.j
    @NotNull
    public final <T> String c(@NotNull kotlinx.serialization.g<? super T> r2, T r3) {
        Intrinsics.checkNotNullParameter(r2, "serializer");
        b0 r0 = new b0();
        a0.a(this, r0, r2, r3);     // Catch: Throwable -> L6
        String r4 = r0.toString();     // Catch: Throwable -> L6
        r0.g();
        return r4;
    L6:
        th = move-exception;
        r0.g();
        throw th;
    }

    @Override // kotlinx.serialization.j
    public final <T> T d(@NotNull kotlinx.serialization.b<T> r8, @NotNull String r9) {
        Intrinsics.checkNotNullParameter(r8, "deserializer");
        Intrinsics.checkNotNullParameter(r9, "string");
        n0 r0 = new n0(r9);
        T r10 = (T) new k0(this, WriteMode.OBJ, r0, r8.getDescriptor(), null).j0(r8);
        r0.w();
        return r10;
    }

    public final <T> T f(@NotNull kotlinx.serialization.b<T> r2, @NotNull g r3) {
        Intrinsics.checkNotNullParameter(r2, "deserializer");
        Intrinsics.checkNotNullParameter(r3, "element");
        return (T) p0.a(this, r3, r2);
    }

    @NotNull
    public final e g() {
        return this.a;
    }

    @NotNull
    public final kotlinx.serialization.json.internal.u h() {
        return this.c;
    }
}
