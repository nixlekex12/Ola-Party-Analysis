package kotlinx.serialization.internal;

import java.lang.annotation.Annotation;
import java.util.List;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.SerializationException;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
@PublishedApi
public final class ObjectSerializer<T> implements kotlinx.serialization.c<T> {

    @NotNull
    private final T a;

    @NotNull
    private List<? extends Annotation> b;

    @NotNull
    private final kotlin.j c;

    public ObjectSerializer(@NotNull final String r2, @NotNull T r3) {
        Intrinsics.checkNotNullParameter(r2, "serialName");
        Intrinsics.checkNotNullParameter(r3, "objectInstance");
        this.a = r3;
        this.b = kotlin.collections.r.m();
        this.c = kotlin.k.a(LazyThreadSafetyMode.PUBLICATION, new ObjectSerializer$descriptor$2(r2, this));
    }

    public static final /* synthetic */ List a(ObjectSerializer r0) {
        return r0.b;
    }

    @Override // kotlinx.serialization.b
    @NotNull
    public T deserialize(@NotNull kotlinx.serialization.encoding.e r4) {
        Intrinsics.checkNotNullParameter(r4, "decoder");
        kotlinx.serialization.descriptors.f r0 = getDescriptor();
        kotlinx.serialization.encoding.c r5 = r4.b(r0);
        int r1 = r5.S(getDescriptor());
        if (r1 != (-1)) goto L7;
        Unit r2 = Unit.a;
        r5.c(r0);
        return this.a;
    L7:
        throw new SerializationException("Unexpected index " + r1);
    }

    @Override // kotlinx.serialization.c, kotlinx.serialization.g, kotlinx.serialization.b
    @NotNull
    public kotlinx.serialization.descriptors.f getDescriptor() {
        return (kotlinx.serialization.descriptors.f) this.c.getValue();
    }

    @Override // kotlinx.serialization.g
    public void serialize(@NotNull kotlinx.serialization.encoding.f r2, @NotNull T r3) {
        Intrinsics.checkNotNullParameter(r2, "encoder");
        Intrinsics.checkNotNullParameter(r3, "value");
        r2.b(getDescriptor()).c(getDescriptor());
    }
}
