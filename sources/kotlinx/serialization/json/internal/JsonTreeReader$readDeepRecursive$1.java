package kotlinx.serialization.json.internal;

import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
@DebugMetadata(c = "kotlinx.serialization.json.internal.JsonTreeReader$readDeepRecursive$1", f = "JsonTreeReader.kt", l = {112}, m = "invokeSuspend")
final class JsonTreeReader$readDeepRecursive$1 extends RestrictedSuspendLambda implements kotlin.jvm.functions.n<kotlin.c<Unit, kotlinx.serialization.json.g>, Unit, kotlin.coroutines.c<? super kotlinx.serialization.json.g>, Object> {
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ JsonTreeReader this$0;

    JsonTreeReader$readDeepRecursive$1(JsonTreeReader r1, kotlin.coroutines.c<? super JsonTreeReader$readDeepRecursive$1> r2) {
        this.this$0 = r1;
        super(3, r2);
    }

    @Override // kotlin.jvm.functions.n
    public /* bridge */ /* synthetic */ Object invoke(kotlin.c<Unit, kotlinx.serialization.json.g> r1, Unit r2, kotlin.coroutines.c<? super kotlinx.serialization.json.g> r3) {
        return invoke2(r1, r2, r3);
    }

    @Nullable
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(@NotNull kotlin.c<Unit, kotlinx.serialization.json.g> r2, @NotNull Unit r3, @Nullable kotlin.coroutines.c<? super kotlinx.serialization.json.g> r4) {
        JsonTreeReader$readDeepRecursive$1 r5 = new JsonTreeReader$readDeepRecursive$1(this.this$0, r4);
        r5.L$0 = r2;
        return r5.invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object r7) {
        Object r0 = kotlin.coroutines.intrinsics.a.d();
        int r1 = this.label;
        if (r1 == 0) goto L8;
        if (r1 != 1) goto L7;
        kotlin.n.b(r7);
    L27:
        return (kotlinx.serialization.json.g) r7;
    L7:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L8:
        kotlin.n.b(r7);
        kotlin.c r8 = (kotlin.c) this.L$0;
        byte r2 = JsonTreeReader.a(this.this$0).E();
        if (r2 == 1) goto L25;
        if (r2 != 0) goto L14;
        return JsonTreeReader.d(this.this$0, false);
    L14:
        if (r2 != 6) goto L20;
        JsonTreeReader r3 = this.this$0;
        this.label = 1;
        r7 = JsonTreeReader.c(r3, r8, this);
        if (r7 != r0) goto L27;
        return r0;
    L20:
        if (r2 == 8) goto L22;
        a.y(JsonTreeReader.a(this.this$0), "Can't begin reading element, unexpected token", 0, null, 6, null);
        throw new KotlinNothingValueException();
    L22:
        return JsonTreeReader.b(this.this$0);
    L25:
        return JsonTreeReader.d(this.this$0, true);
    }
}
