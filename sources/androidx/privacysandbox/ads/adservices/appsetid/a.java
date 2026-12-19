package androidx.privacysandbox.ads.adservices.appsetid;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes.dex */
@SourceDebugExtension
public final class a {

    @NotNull
    public static final C0076a c = null;

    @NotNull
    private final String a;
    private final int b;

    /* JADX INFO: renamed from: androidx.privacysandbox.ads.adservices.appsetid.a$a, reason: collision with other inner class name */
    public static final class C0076a {
        private C0076a() {
        }

        public /* synthetic */ C0076a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        c = new C0076a(null);
    }

    public a(@NotNull String r2, int r3) {
        Intrinsics.checkNotNullParameter(r2, "id");
        this.a = r2;
        this.b = r3;
        boolean r4 = true;
        if (r3 != 1) goto L5;
    L8:
        if (r4 == false) goto L11;
        return;
    L11:
        throw new IllegalArgumentException("Scope undefined.".toString());
    L5:
        if (r3 == 2) goto L8;
        r4 = false;
        goto L8
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof a) == true) goto L8;
        return false;
    L8:
        a r6 = (a) r5;
        if (Intrinsics.c(this.a, r6.a) == true) goto L11;
    L13:
        return false;
    L11:
        if (this.b != r6.b) goto L13;
        return true;
    }

    public int hashCode() {
        return (this.a.hashCode() * 31) + this.b;
    }

    @NotNull
    public String toString() {
        if (this.b != 1) goto L5;
        String r0 = "SCOPE_APP";
    L7:
        return "AppSetId: id=" + this.a + ", scope=" + r0;
    L5:
        r0 = "SCOPE_DEVELOPER";
        goto L7
    }
}
