package kmm.com.hummer.im._internals.shared;

import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.r;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class k {
    private boolean a;

    @Nullable
    private String b;

    @NotNull
    private String c;

    @NotNull
    private String d;

    @NotNull
    private final List<String> e;

    public k() {
        this.c = ":";
        this.d = ", ";
        this.e = new ArrayList();
    }

    @NotNull
    public final k a() {
        this.a = true;
        return this;
    }

    @NotNull
    public final k b(@NotNull String r3, @Nullable Object r4) {
        Intrinsics.checkNotNullParameter(r3, "lhs");
        if (r4 == null) goto L5;
    L6:
        List<String> r0 = this.e;
        StringBuilder r1 = new StringBuilder();
        r1.append(r3);
        r1.append(this.c);
        if ((r4 instanceof String) == true) goto L9;
    L14:
        r1.append(r4);
        r0.add(r1.toString());
    L15:
        return this;
    L9:
        if (((CharSequence) r4).length() != 0) goto L11;
        boolean r5 = true;
    L12:
        if (r5 == false) goto L14;
        r4 = "''";
        goto L14
    L11:
        r5 = false;
        goto L12
    L5:
        if (this.a == false) goto L15;
        goto L6
    }

    @NotNull
    public String toString() {
        String r0 = r.r0(this.e, this.d, null, null, 0, null, null, 62, null);
        if (this.b != null) goto L5;
        return r0;
    L5:
        return this.b + '{' + r0 + '}';
    }
}
