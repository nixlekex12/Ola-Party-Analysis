package androidx.fragment.app;

import androidx.annotation.Nullable;
import androidx.lifecycle.h0;
import java.util.Collection;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public class l {

    @Nullable
    private final Collection<Fragment> a;

    @Nullable
    private final Map<String, l> b;

    @Nullable
    private final Map<String, h0> c;

    l(@Nullable Collection<Fragment> r1, @Nullable Map<String, l> r2, @Nullable Map<String, h0> r3) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
    }

    @Nullable
    Map<String, l> a() {
        return this.b;
    }

    @Nullable
    Collection<Fragment> b() {
        return this.a;
    }

    @Nullable
    Map<String, h0> c() {
        return this.c;
    }
}
