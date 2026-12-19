package kotlinx.serialization.internal;

import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.InternalSerializationApi;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
@InternalSerializationApi
public abstract class a<Element, Collection, Builder> implements kotlinx.serialization.c<Collection> {
    private a() {
    }

    public /* synthetic */ a(DefaultConstructorMarker r1) {
        this();
    }

    public static /* synthetic */ void i(a r0, kotlinx.serialization.encoding.c r1, int r2, Object r3, boolean r4, int r5, Object r6) {
        if (r6 != null) goto L9;
        if ((r5 & 8) == 0) goto L6;
        r4 = true;
    L6:
        r0.h(r1, r2, r3, r4);
        return;
    L9:
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: readElement");
    }

    private final int j(kotlinx.serialization.encoding.c r2, Builder r3) {
        int r4 = r2.Q(getDescriptor());
        c(r3, r4);
        return r4;
    }

    protected abstract Builder a();

    protected abstract int b(Builder r1);

    protected abstract void c(Builder r1, int r2);

    @NotNull
    protected abstract Iterator<Element> d(Collection r1);

    @Override // kotlinx.serialization.b
    public Collection deserialize(@NotNull kotlinx.serialization.encoding.e r2) {
        Intrinsics.checkNotNullParameter(r2, "decoder");
        return f(r2, null);
    }

    protected abstract int e(Collection r1);

    @InternalSerializationApi
    public final Collection f(@NotNull kotlinx.serialization.encoding.e r9, @Nullable Collection r10) {
        Intrinsics.checkNotNullParameter(r9, "decoder");
        if (r10 == null) goto L6;
        Builder r11 = k(r10);
        if (r11 == null) goto L6;
    L7:
        int r7 = b(r11);
        kotlinx.serialization.encoding.c r12 = r9.b(getDescriptor());
        if (r12.m() == false) goto L10;
        g(r12, r11, r7, j(r12, r11));
    L13:
        r12.c(getDescriptor());
        return l(r11);
    L10:
        int r0 = r12.S(getDescriptor());
        if (r0 == (-1)) goto L13;
        i(this, r12, r7 + r0, r11, false, 8, null);
    L6:
        r11 = a();
        goto L7
    }

    protected abstract void g(@NotNull kotlinx.serialization.encoding.c r1, Builder r2, int r3, int r4);

    protected abstract void h(@NotNull kotlinx.serialization.encoding.c r1, int r2, Builder r3, boolean r4);

    protected abstract Builder k(Collection r1);

    protected abstract Collection l(Builder r1);
}
