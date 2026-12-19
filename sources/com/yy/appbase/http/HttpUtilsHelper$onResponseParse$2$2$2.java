package com.yy.appbase.http;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes5.dex */
final class HttpUtilsHelper$onResponseParse$2$2$2 extends Lambda implements Function0<Unit> {
    final /* synthetic */ INetRespCallback<Data> $callback;
    final /* synthetic */ Throwable $e;
    final /* synthetic */ int $id;
    final /* synthetic */ String $url;

    HttpUtilsHelper$onResponseParse$2$2$2(Throwable r1, INetRespCallback<Data> r2, String r3, int r4) {
        this.$e = r1;
        this.$callback = r2;
        this.$url = r3;
        this.$id = r4;
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.a;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        Throwable r0 = this.$e;
        if ((r0 instanceof Exception) == false) goto L5;
        Exception r1 = (Exception) r0;
    L6:
        INetRespCallback<Data> r2 = this.$callback;
        if (r2 == 0) goto L10;
        r2.onError(new DefaultNullCall(this.$url), r1, this.$id);
        return;
    L10:
        return;
    L5:
        r1 = new Exception(this.$e);
        goto L6
    }
}
