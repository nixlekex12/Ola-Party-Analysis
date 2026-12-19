package kotlinx.serialization.json.internal;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class JsonElementMarker {

    @NotNull
    private final kotlinx.serialization.internal.c0 a;
    private boolean b;

    public JsonElementMarker(@NotNull kotlinx.serialization.descriptors.f r3) {
        Intrinsics.checkNotNullParameter(r3, "descriptor");
        this.a = new kotlinx.serialization.internal.c0(r3, new JsonElementMarker$origin$1(this));
    }

    public static final /* synthetic */ boolean a(JsonElementMarker r0, kotlinx.serialization.descriptors.f r1, int r2) {
        return r0.e(r1, r2);
    }

    private final boolean e(kotlinx.serialization.descriptors.f r2, int r3) {
        if (r2.j(r3) == false) goto L5;
    L7:
        boolean r4 = false;
    L8:
        this.b = r4;
        return r4;
    L5:
        if (r2.d(r3).b() == false) goto L7;
        r4 = true;
        goto L8
    }

    public final boolean b() {
        return this.b;
    }

    public final void c(int r2) {
        this.a.a(r2);
    }

    public final int d() {
        return this.a.d();
    }
}
