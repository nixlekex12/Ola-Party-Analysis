package kmm.com.hummer.im.model.id;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class b extends d {
    public b(long r1) {
        super(r1);
    }

    public boolean equals(@Nullable Object r7) {
        if (this != r7) goto L6;
        return true;
    L6:
        if (r7 != null) goto L8;
    L15:
        return false;
    L8:
        if ((r7 instanceof b) == false) goto L15;
        if (a() == ((b) r7).a()) goto L16;
        return false;
    L16:
        return true;
    }

    public int hashCode() {
        return androidx.privacysandbox.ads.adservices.adselection.b.a(a());
    }

    @NotNull
    public String toString() {
        return "Group{" + a() + '}';
    }
}
