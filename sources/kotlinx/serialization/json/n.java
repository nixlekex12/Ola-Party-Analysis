package kotlinx.serialization.json;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.z;
import kotlinx.serialization.json.internal.SuppressAnimalSniffer;
import kotlinx.serialization.json.internal.o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class n extends s {
    private final boolean a;

    @NotNull
    private final String b;

    public n(@NotNull Object r2, boolean r3) {
        Intrinsics.checkNotNullParameter(r2, "body");
        super(null);
        this.a = r3;
        this.b = r2.toString();
    }

    @Override // kotlinx.serialization.json.s
    @NotNull
    public String a() {
        return this.b;
    }

    public boolean d() {
        return this.a;
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if (r5 != null) goto L8;
    L17:
        return false;
    L8:
        if (Intrinsics.c(z.b(n.class), z.b(r5.getClass())) == false) goto L17;
        n r6 = (n) r5;
        if (d() == r6.d()) goto L14;
        return false;
    L14:
        if (Intrinsics.c(a(), r6.a()) == true) goto L16;
        return false;
    L16:
        return true;
    }

    @SuppressAnimalSniffer
    public int hashCode() {
        return (androidx.privacysandbox.ads.adservices.adid.a.a(d()) * 31) + a().hashCode();
    }

    @Override // kotlinx.serialization.json.s
    @NotNull
    public String toString() {
        if (d() == false) goto L6;
        StringBuilder r0 = new StringBuilder();
        o0.c(r0, a());
        String r1 = r0.toString();
        Intrinsics.checkNotNullExpressionValue(r1, "StringBuilder().apply(builderAction).toString()");
        return r1;
    L6:
        return a();
    }
}
