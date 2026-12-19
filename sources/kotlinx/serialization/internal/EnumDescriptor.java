package kotlinx.serialization.internal;

import java.util.Iterator;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
@PublishedApi
public final class EnumDescriptor extends PluginGeneratedSerialDescriptor {

    @NotNull
    private final kotlinx.serialization.descriptors.h m;

    @NotNull
    private final kotlin.j n;

    public EnumDescriptor(@NotNull final String r8, final int r9) {
        Intrinsics.checkNotNullParameter(r8, "name");
        super(r8, null, r9, 2, null);
        this.m = kotlinx.serialization.descriptors.h.b.a;
        this.n = kotlin.k.b(new EnumDescriptor$elementDescriptors$2(r9, r8, this));
    }

    private final kotlinx.serialization.descriptors.f[] s() {
        return (kotlinx.serialization.descriptors.f[]) this.n.getValue();
    }

    @Override // kotlinx.serialization.internal.PluginGeneratedSerialDescriptor, kotlinx.serialization.descriptors.f
    @NotNull
    public kotlinx.serialization.descriptors.f d(int r2) {
        return s()[r2];
    }

    @Override // kotlinx.serialization.internal.PluginGeneratedSerialDescriptor, kotlinx.serialization.descriptors.f
    @NotNull
    public kotlinx.serialization.descriptors.h e() {
        return this.m;
    }

    @Override // kotlinx.serialization.internal.PluginGeneratedSerialDescriptor
    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if (r5 != null) goto L9;
        return false;
    L9:
        if ((r5 instanceof kotlinx.serialization.descriptors.f) == true) goto L11;
        return false;
    L11:
        kotlinx.serialization.descriptors.f r6 = (kotlinx.serialization.descriptors.f) r5;
        if (r6.e() == kotlinx.serialization.descriptors.h.b.a) goto L15;
        return false;
    L15:
        if (Intrinsics.c(i(), r6.i()) == true) goto L18;
        return false;
    L18:
        if (Intrinsics.c(j1.a(this), j1.a(r6)) == true) goto L20;
        return false;
    L20:
        return true;
    }

    @Override // kotlinx.serialization.internal.PluginGeneratedSerialDescriptor
    public int hashCode() {
        int r0 = i().hashCode();
        Iterator<String> r1 = kotlinx.serialization.descriptors.g.b(this).iterator();
        int r2 = 1;
    L4:
        if (r1.hasNext() == false) goto L11;
        int r3 = r2 * 31;
        String r4 = r1.next();
        if (r4 == null) goto L8;
        int r5 = r4.hashCode();
    L9:
        r2 = r3 + r5;
        goto L4
    L8:
        r5 = 0;
        goto L9
    L11:
        return (r0 * 31) + r2;
    }

    @Override // kotlinx.serialization.internal.PluginGeneratedSerialDescriptor
    @NotNull
    public String toString() {
        return kotlin.collections.r.r0(kotlinx.serialization.descriptors.g.b(this), ", ", i() + '(', ")", 0, null, null, 56, null);
    }
}
