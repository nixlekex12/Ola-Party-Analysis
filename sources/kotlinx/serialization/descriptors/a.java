package kotlinx.serialization.descriptors;

import java.lang.annotation.Annotation;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.r;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class a {

    @NotNull
    private final String a;

    @NotNull
    private List<? extends Annotation> b;

    @NotNull
    private final List<String> c;

    @NotNull
    private final Set<String> d;

    @NotNull
    private final List<f> e;

    @NotNull
    private final List<List<Annotation>> f;

    @NotNull
    private final List<Boolean> g;

    public a(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "serialName");
        this.a = r2;
        this.b = r.m();
        this.c = new ArrayList();
        this.d = new HashSet();
        this.e = new ArrayList();
        this.f = new ArrayList();
        this.g = new ArrayList();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void b(a r0, String r1, f r2, List r3, boolean r4, int r5, Object r6) {
        if ((r5 & 4) == 0) goto L6;
        r3 = r.m();
    L6:
        if ((r5 & 8) == 0) goto L8;
        r4 = false;
    L8:
        r0.a(r1, r2, r3, r4);
    }

    public final void a(@NotNull String r2, @NotNull f r3, @NotNull List<? extends Annotation> r4, boolean r5) {
        Intrinsics.checkNotNullParameter(r2, "elementName");
        Intrinsics.checkNotNullParameter(r3, "descriptor");
        Intrinsics.checkNotNullParameter(r4, "annotations");
        if (this.d.add(r2) == false) goto L7;
        this.c.add(r2);
        this.e.add(r3);
        this.f.add(r4);
        this.g.add(Boolean.valueOf(r5));
        return;
    L7:
        throw new IllegalArgumentException(("Element with name '" + r2 + "' is already registered").toString());
    }

    @NotNull
    public final List<Annotation> c() {
        return this.b;
    }

    @NotNull
    public final List<List<Annotation>> d() {
        return this.f;
    }

    @NotNull
    public final List<f> e() {
        return this.e;
    }

    @NotNull
    public final List<String> f() {
        return this.c;
    }

    @NotNull
    public final List<Boolean> g() {
        return this.g;
    }

    public final void h(@NotNull List<? extends Annotation> r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.b = r2;
    }
}
