package tv.athena.util;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReference;
import kotlin.jvm.internal.z;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes12.dex */
@Metadata
final /* synthetic */ class EitherKt$map$1 extends FunctionReference implements Function1<Object, b.a<Object>> {
    EitherKt$map$1(b r2) {
        super(1, r2);
    }

    @Override // kotlin.jvm.internal.CallableReference
    public final String getName() {
        return "right";
    }

    @Override // kotlin.jvm.internal.CallableReference
    public final kotlin.reflect.f getOwner() {
        return z.b(b.class);
    }

    @Override // kotlin.jvm.internal.CallableReference
    public final String getSignature() {
        return "right(Ljava/lang/Object;)Ltv/athena/util/Either$Right;";
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ b.a<Object> invoke(Object r1) {
        return invoke2(r1);
    }

    @Override // kotlin.jvm.functions.Function1
    @NotNull
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final b.a<Object> invoke2(Object r2) {
        return ((b) this.receiver).a(r2);
    }
}
