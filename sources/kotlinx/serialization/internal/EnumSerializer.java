package kotlinx.serialization.internal;

import java.lang.Enum;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.SerializationException;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
@PublishedApi
public final class EnumSerializer<T extends Enum<T>> implements kotlinx.serialization.c<T> {

    @NotNull
    private final T[] a;

    @Nullable
    private kotlinx.serialization.descriptors.f b;

    @NotNull
    private final kotlin.j c;

    public EnumSerializer(@NotNull final String r2, @NotNull T[] r3) {
        Intrinsics.checkNotNullParameter(r2, "serialName");
        Intrinsics.checkNotNullParameter(r3, "values");
        this.a = r3;
        this.c = kotlin.k.b(new EnumSerializer$descriptor$2(this, r2));
    }

    public static final /* synthetic */ kotlinx.serialization.descriptors.f a(EnumSerializer r0, String r1) {
        return r0.c(r1);
    }

    public static final /* synthetic */ kotlinx.serialization.descriptors.f b(EnumSerializer r0) {
        return r0.b;
    }

    private final kotlinx.serialization.descriptors.f c(String r8) {
        EnumDescriptor r0 = new EnumDescriptor(r8, this.a.length);
        T[] r9 = this.a;
        int r1 = r9.length;
        int r3 = 0;
    L3:
        if (r3 >= r1) goto L5;
        PluginGeneratedSerialDescriptor.m(r0, r9[r3].name(), false, 2, null);
        r3 = r3 + 1;
        goto L3
    L5:
        return r0;
    }

    @NotNull
    public T d(@NotNull kotlinx.serialization.encoding.e r3) {
        Intrinsics.checkNotNullParameter(r3, "decoder");
        int r4 = r3.M(getDescriptor());
        boolean r0 = false;
        if (r4 >= 0) goto L5;
    L7:
        if (r0 == false) goto L11;
        return this.a[r4];
    L11:
        throw new SerializationException(r4 + " is not among valid " + getDescriptor().i() + " enum values, values size is " + this.a.length);
    L5:
        if (r4 >= this.a.length) goto L7;
        r0 = true;
        goto L7
    }

    @Override // kotlinx.serialization.b
    public /* bridge */ /* synthetic */ Object deserialize(kotlinx.serialization.encoding.e r1) {
        return d(r1);
    }

    public void e(@NotNull kotlinx.serialization.encoding.f r3, @NotNull T r4) {
        Intrinsics.checkNotNullParameter(r3, "encoder");
        Intrinsics.checkNotNullParameter(r4, "value");
        int r0 = kotlin.collections.j.Q(this.a, r4);
        if (r0 == (-1)) goto L6;
        r3.n(getDescriptor(), r0);
        return;
    L6:
        StringBuilder r1 = new StringBuilder();
        r1.append(r4);
        r1.append(" is not a valid enum ");
        r1.append(getDescriptor().i());
        r1.append(", must be one of ");
        String r5 = Arrays.toString(this.a);
        Intrinsics.checkNotNullExpressionValue(r5, "toString(this)");
        r1.append(r5);
        throw new SerializationException(r1.toString());
    }

    @Override // kotlinx.serialization.c, kotlinx.serialization.g, kotlinx.serialization.b
    @NotNull
    public kotlinx.serialization.descriptors.f getDescriptor() {
        return (kotlinx.serialization.descriptors.f) this.c.getValue();
    }

    @Override // kotlinx.serialization.g
    public /* bridge */ /* synthetic */ void serialize(kotlinx.serialization.encoding.f r1, Object r2) {
        e(r1, (Enum) r2);
    }

    @NotNull
    public String toString() {
        return "kotlinx.serialization.internal.EnumSerializer<" + getDescriptor().i() + '>';
    }
}
