package kotlinx.serialization;

import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlinx.serialization.descriptors.SerialDescriptorsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
final class SealedClassSerializer$descriptor$2 extends Lambda implements Function0<kotlinx.serialization.descriptors.f> {
    final /* synthetic */ String $serialName;
    final /* synthetic */ c<Object>[] $subclassSerializers;
    final /* synthetic */ e<Object> this$0;

    SealedClassSerializer$descriptor$2(String r1, e<Object> r2, c<Object>[] r3) {
        this.$serialName = r1;
        this.$subclassSerializers = r3;
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ kotlinx.serialization.descriptors.f invoke() {
        return invoke2();
    }

    @Override // kotlin.jvm.functions.Function0
    @NotNull
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final kotlinx.serialization.descriptors.f invoke2() {
        final c<Object>[] r4 = this.$subclassSerializers;
        final e r5 = null;
        return SerialDescriptorsKt.c(this.$serialName, kotlinx.serialization.descriptors.d.b.a, new kotlinx.serialization.descriptors.f[0], new AnonymousClass1(r5, r4));
    }
}
