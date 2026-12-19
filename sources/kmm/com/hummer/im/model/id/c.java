package kmm.com.hummer.im.model.id;

import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class c {

    @NotNull
    public static final c a = null;

    @NotNull
    private static List<a> b;

    @Metadata
    public interface a {
    }

    static {
        a = new c();
        b = new ArrayList();
    }

    private c() {
    }

    public final void a(@NotNull a r2) {
        Intrinsics.checkNotNullParameter(r2, "extension");
        b.add(r2);
    }
}
