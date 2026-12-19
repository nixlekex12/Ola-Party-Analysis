package kmm.com.hummer.im.model.id;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class a extends d {

    @NotNull
    private final String c;

    @Nullable
    private final String d;

    public a(@NotNull String r2, long r3, @Nullable String r5) {
        Intrinsics.checkNotNullParameter(r2, "type");
        super(r3);
        this.c = r2;
        this.d = r5;
    }

    @Nullable
    public final String b() {
        return this.d;
    }

    @NotNull
    public final String c() {
        return this.c;
    }

    public boolean equals(@Nullable Object r8) {
        boolean r0 = true;
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof a) == true) goto L8;
        return false;
    L8:
        a r9 = (a) r8;
        if (a() == r9.a()) goto L11;
    L13:
        r0 = false;
    L14:
        String r1 = this.d;
        if (r1 == null) goto L20;
        String r10 = r9.d;
        if (r10 != null) goto L19;
        return r0;
    L19:
        return Intrinsics.c(r1, r10);
    L20:
        return r0;
    L11:
        if (Intrinsics.c(this.c, r9.c) == false) goto L13;
        goto L13
    }

    public int hashCode() {
        return androidx.privacysandbox.ads.adservices.adselection.b.a(a());
    }

    @NotNull
    public String toString() {
        return "AppSession{" + a() + ", " + this.c + ", " + this.d + '}';
    }
}
