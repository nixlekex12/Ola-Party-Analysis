package kotlinx.serialization.internal;

import java.util.Iterator;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
@PublishedApi
public abstract class u<Element, Collection, Builder> extends a<Element, Collection, Builder> {

    @NotNull
    private final kotlinx.serialization.c<Element> a;

    private u(kotlinx.serialization.c<Element> r2) {
        super(null);
        this.a = r2;
    }

    public /* synthetic */ u(kotlinx.serialization.c r1, DefaultConstructorMarker r2) {
        this(r1);
    }

    public static final /* synthetic */ kotlinx.serialization.c m(u r0) {
        return r0.a;
    }

    @Override // kotlinx.serialization.internal.a
    protected final void g(@NotNull kotlinx.serialization.encoding.c r4, Builder r5, int r6, int r7) {
        Intrinsics.checkNotNullParameter(r4, "decoder");
        if (r7 < 0) goto L5;
        boolean r1 = true;
    L6:
        if (r1 == false) goto L12;
        int r2 = 0;
    L8:
        if (r2 >= r7) goto L10;
        h(r4, r6 + r2, r5, false);
        r2 = r2 + 1;
        goto L8
    L10:
        return;
    L12:
        throw new IllegalArgumentException("Size must be known in advance when using READ_ALL".toString());
    L5:
        r1 = false;
        goto L6
    }

    @Override // kotlinx.serialization.c, kotlinx.serialization.g, kotlinx.serialization.b
    @NotNull
    public abstract kotlinx.serialization.descriptors.f getDescriptor();

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.internal.a
    protected void h(@NotNull kotlinx.serialization.encoding.c r8, int r9, Builder r10, boolean r11) {
        Intrinsics.checkNotNullParameter(r8, "decoder");
        n(r10, r9, kotlinx.serialization.encoding.c.a.c(r8, getDescriptor(), r9, this.a, null, 8, null));
    }

    protected abstract void n(Builder r1, int r2, Element r3);

    @Override // kotlinx.serialization.g
    public void serialize(@NotNull kotlinx.serialization.encoding.f r7, Collection r8) {
        Intrinsics.checkNotNullParameter(r7, "encoder");
        int r0 = e(r8);
        kotlinx.serialization.descriptors.f r1 = getDescriptor();
        kotlinx.serialization.encoding.d r9 = r7.R(r1, r0);
        Iterator<Element> r10 = d(r8);
        int r2 = 0;
    L3:
        if (r2 >= r0) goto L5;
        r9.h0(getDescriptor(), r2, m(this), r10.next());
        r2 = r2 + 1;
        goto L3
    L5:
        r9.c(r1);
    }
}
