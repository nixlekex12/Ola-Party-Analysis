package kmm.com.hummer.im.model.id;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class e extends d {
    private final long c;

    public e(long r1) {
        super(r1);
        this.c = r1;
    }

    public final long b() {
        return this.c;
    }

    public final boolean c() {
        if (this.c > 0) goto L5;
        return true;
    L5:
        return false;
    }

    public boolean equals(@Nullable Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof e) == true) goto L9;
        return false;
    L9:
        if (a() == ((e) r8).a()) goto L13;
        return false;
    L13:
        return true;
    }

    public int hashCode() {
        return androidx.privacysandbox.ads.adservices.adselection.b.a(a());
    }

    @NotNull
    public String toString() {
        return "User{" + a() + '}';
    }
}
