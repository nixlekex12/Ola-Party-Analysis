package kshark;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class q extends y {

    @NotNull
    private final ReferencePattern a;

    @NotNull
    private final String b;

    @NotNull
    private final Function1<i, Boolean> c;

    /* JADX WARN: Multi-variable type inference failed */
    public q(@NotNull ReferencePattern r2, @NotNull String r3, @NotNull Function1<? super i, Boolean> r4) {
        Intrinsics.checkNotNullParameter(r2, "pattern");
        Intrinsics.checkNotNullParameter(r3, "description");
        Intrinsics.checkNotNullParameter(r4, "patternApplies");
        super(null);
        this.a = r2;
        this.b = r3;
        this.c = r4;
    }

    @Override // kshark.y
    @NotNull
    public ReferencePattern a() {
        return this.a;
    }

    @NotNull
    public final String b() {
        return this.b;
    }

    @NotNull
    public final Function1<i, Boolean> c() {
        return this.c;
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof q) == true) goto L8;
        return false;
    L8:
        q r6 = (q) r5;
        if (Intrinsics.c(a(), r6.a()) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.b, r6.b) == true) goto L15;
        return false;
    L15:
        if (Intrinsics.c(this.c, r6.c) == true) goto L17;
        return false;
    L17:
        return true;
    }

    public int hashCode() {
        return (((a().hashCode() * 31) + this.b.hashCode()) * 31) + this.c.hashCode();
    }

    @NotNull
    public String toString() {
        return "library leak: " + a();
    }
}
