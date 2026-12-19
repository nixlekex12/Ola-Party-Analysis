package kotlinx.serialization.json.internal;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.serialization.InternalSerializationApi;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class TreeJsonEncoderKt {
    public static final /* synthetic */ boolean a(kotlinx.serialization.descriptors.f r0) {
        return b(r0);
    }

    private static final boolean b(kotlinx.serialization.descriptors.f r1) {
        if ((r1.e() instanceof kotlinx.serialization.descriptors.e) == false) goto L5;
    L8:
        return true;
    L5:
        if (r1.e() == kotlinx.serialization.descriptors.h.b.a) goto L8;
        return false;
    }

    @InternalSerializationApi
    @NotNull
    public static final <T> kotlinx.serialization.json.g c(@NotNull kotlinx.serialization.json.a r3, T r4, @NotNull kotlinx.serialization.g<? super T> r5) {
        Intrinsics.checkNotNullParameter(r3, "<this>");
        Intrinsics.checkNotNullParameter(r5, "serializer");
        final Ref$ObjectRef r0 = new Ref$ObjectRef();
        new c0(r3, new TreeJsonEncoderKt$writeJson$encoder$1(r0)).e(r5, r4);
        T r6 = r0.element;
        if (r6 != null) goto L6;
        Intrinsics.x("result");
        return null;
    L6:
        return (kotlinx.serialization.json.g) r6;
    }
}
