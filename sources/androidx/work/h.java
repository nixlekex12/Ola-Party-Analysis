package androidx.work;

import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class h {
    private static final String a = null;

    static {
        a = j.f("InputMerger");
    }

    public h() {
    }

    @RestrictTo
    public static h a(String r5) {
        return (h) Class.forName(r5).newInstance();
    L4:
        e = move-exception;
        j.c().b(a, "Trouble instantiating + " + r5, new Throwable[]{e});
        return null;
    }

    @NonNull
    public abstract d b(@NonNull List<d> r1);
}
