package androidx.webkit.internal;

import androidx.annotation.NonNull;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public abstract class z {
    private static final Set<z> c = null;
    private final String a;
    private final String b;

    public static class a extends z {
        a(@NonNull String r1, @NonNull String r2) {
            super(r1, r2);
        }
    }

    public static class b extends z {
        b(@NonNull String r1, @NonNull String r2) {
            super(r1, r2);
        }
    }

    static {
        c = new HashSet();
    }

    z(@NonNull String r1, @NonNull String r2) {
        this.a = r1;
        this.b = r2;
        c.add(this);
    }
}
