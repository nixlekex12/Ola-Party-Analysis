package kotlinx.coroutines;

import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.codehaus.mojo.animal_sniffer.IgnoreJRERequirement;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@IgnoreJRERequirement
public final class e0 extends kotlin.coroutines.a implements f2<String> {

    @NotNull
    public static final a c = null;
    private final long b;

    public static final class a implements CoroutineContext.a<e0> {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        c = new a(null);
    }

    @Override // kotlinx.coroutines.f2
    public /* bridge */ /* synthetic */ String a0(CoroutineContext r1) {
        return d0(r1);
    }

    public final long b0() {
        return this.b;
    }

    public void c0(@NotNull CoroutineContext r2, @NotNull String r3) {
        Thread.currentThread().setName(com.yy.base.taskexecutor.hook.f.f(r3, "\u200bkotlinx.coroutines.CoroutineId"));
    }

    @NotNull
    public String d0(@NotNull CoroutineContext r9) {
        f0 r10 = (f0) r9.get(f0.c);
        if (r10 == null) goto L6;
        String r11 = r10.b0();
        if (r11 == null) goto L6;
    L7:
        Thread r0 = Thread.currentThread();
        String r7 = r0.getName();
        int r1 = kotlin.text.h.n0(r7, " @", 0, false, 6, null);
        if (r1 >= 0) goto L10;
        r1 = r7.length();
    L10:
        StringBuilder r3 = new StringBuilder((r11.length() + r1) + 10);
        String r2 = r7.substring(0, r1);
        Intrinsics.checkNotNullExpressionValue(r2, "this as java.lang.String…ing(startIndex, endIndex)");
        r3.append(r2);
        r3.append(" @");
        r3.append(r11);
        r3.append('#');
        r3.append(this.b);
        String r12 = r3.toString();
        Intrinsics.checkNotNullExpressionValue(r12, "StringBuilder(capacity).…builderAction).toString()");
        r0.setName(com.yy.base.taskexecutor.hook.f.f(r12, "\u200bkotlinx.coroutines.CoroutineId"));
        return r7;
    L6:
        r11 = "coroutine";
        goto L7
    }

    public boolean equals(@Nullable Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof e0) == true) goto L9;
        return false;
    L9:
        if (this.b == ((e0) r8).b) goto L11;
        return false;
    L11:
        return true;
    }

    public int hashCode() {
        return androidx.privacysandbox.ads.adservices.adselection.b.a(this.b);
    }

    @Override // kotlinx.coroutines.f2
    public /* bridge */ /* synthetic */ void m(CoroutineContext r1, String r2) {
        c0(r1, r2);
    }

    @NotNull
    public String toString() {
        return "CoroutineId(" + this.b + ')';
    }
}
