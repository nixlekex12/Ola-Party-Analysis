package com.inmobi.media;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.iab.omid.library.inmobi.Omid;
import com.iab.omid.library.inmobi.adsession.FriendlyObstructionPurpose;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public final class ra extends xe {

    @NotNull
    public final ye e;

    @Nullable
    public k0 f;

    @Nullable
    public final l5 g;
    public final String h;

    public ra(@NotNull i r2, @NotNull ye r3, @Nullable k0 r4, @Nullable l5 r5) {
        Intrinsics.checkNotNullParameter(r2, "adContainer");
        Intrinsics.checkNotNullParameter(r3, "mViewableAd");
        super(r2);
        this.e = r3;
        this.f = r4;
        this.g = r5;
        this.h = ra.class.getSimpleName();
    }

    @Override // com.inmobi.media.ye
    @Nullable
    public View a(@Nullable View r2, @NotNull ViewGroup r3, boolean r4) {
        Intrinsics.checkNotNullParameter(r3, "parent");
        return this.e.a(r2, r3, r4);
    }

    @Override // com.inmobi.media.ye
    public void a() {
        super.a();
        l5 r0 = this.g;
        if (r0 == null) goto L20;
        String r2 = this.h;
        Intrinsics.checkNotNullExpressionValue(r2, "TAG");
        r0.a(r2, "destroy");
    L20:
        this.f = null;     // Catch: Throwable -> L9 Exception -> L11
    L8:
        this.e.a();
        return;
    L11:
        e = move-exception;
        l5 r3 = this.g;     // Catch: Throwable -> L9
        if (r3 == null) goto L8;
        String r4 = this.h;     // Catch: Throwable -> L9
        Intrinsics.checkNotNullExpressionValue(r4, "TAG");     // Catch: Throwable -> L9
        r3.b(r4, Intrinsics.o("Exception in destroy with message : ", e.getMessage()));     // Catch: Throwable -> L9
    L9:
        th = move-exception;
        this.e.a();
        throw th;
    }

    @Override // com.inmobi.media.ye
    public void a(byte r6) {
        l5 r1 = this.g;     // Catch: Throwable -> L12 Exception -> L14
        if (r1 == null) goto L7;
        String r2 = this.h;     // Catch: Throwable -> L12 Exception -> L14
        Intrinsics.checkNotNullExpressionValue(r2, "TAG");     // Catch: Throwable -> L12 Exception -> L14
        r1.a(r2, Intrinsics.o("onAdEvent - event - ", Byte.valueOf(r6)));     // Catch: Throwable -> L12 Exception -> L14
    L7:
        k0 r3 = this.f;     // Catch: Throwable -> L12 Exception -> L14
        if (r3 == null) goto L19;
        r3.a(r6);     // Catch: Throwable -> L12 Exception -> L14
    L19:
        this.e.a(r6);
        return;
    L12:
        th = move-exception;
        this.e.a(r6);
        throw th;
    L14:
        e = move-exception;
        l5 r4 = this.g;     // Catch: Throwable -> L12
        if (r4 == null) goto L19;
        String r5 = this.h;     // Catch: Throwable -> L12
        Intrinsics.checkNotNullExpressionValue(r5, "TAG");     // Catch: Throwable -> L12
        r4.b(r5, Intrinsics.o("Exception in onAdEvent with message : ", e.getMessage()));     // Catch: Throwable -> L12
        goto L19
    }

    @Override // com.inmobi.media.ye
    public void a(@NotNull Context r2, byte r3) {
        Intrinsics.checkNotNullParameter(r2, "context");
        this.e.a(r2, r3);
    }

    @Override // com.inmobi.media.ye
    public void a(@NotNull View r2) {
        Intrinsics.checkNotNullParameter(r2, "childView");
        this.e.a(r2);
    }

    @Override // com.inmobi.media.ye
    public void a(@NotNull View r2, @NotNull FriendlyObstructionPurpose r3) {
        Intrinsics.checkNotNullParameter(r2, "childView");
        Intrinsics.checkNotNullParameter(r3, "obstructionCode");
        this.e.a(r2, r3);
    }

    @Override // com.inmobi.media.ye
    public void a(@Nullable Map<View, ? extends FriendlyObstructionPurpose> r5) {
        /*  JADX ERROR: Simple mode code generation failed
            java.lang.IndexOutOfBoundsException: Index 0 out of bounds for length 0
            	at java.base/jdk.internal.util.Preconditions.outOfBounds(Unknown Source)
            	at java.base/jdk.internal.util.Preconditions.outOfBoundsCheckIndex(Unknown Source)
            	at java.base/jdk.internal.util.Preconditions.checkIndex(Unknown Source)
            	at java.base/java.util.Objects.checkIndex(Unknown Source)
            	at java.base/java.util.ArrayList.get(Unknown Source)
            	at jadx.core.codegen.MethodGen.generateSimpleCode(MethodGen.java:354)
            	at jadx.core.codegen.MethodGen.addSimpleMethodCode(MethodGen.java:316)
            	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:279)
            	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:420)
            	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
            	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:299)
            	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(Unknown Source)
            	at java.base/java.util.ArrayList.forEach(Unknown Source)
            	at java.base/java.util.stream.SortedOps$RefSortingSink.end(Unknown Source)
            	at java.base/java.util.stream.Sink$ChainedReference.end(Unknown Source)
            	at java.base/java.util.stream.ReferencePipeline$7$1FlatMap.end(Unknown Source)
            	at java.base/java.util.stream.AbstractPipeline.copyInto(Unknown Source)
            	at java.base/java.util.stream.AbstractPipeline.wrapAndCopyInto(Unknown Source)
            	at java.base/java.util.stream.ForEachOps$ForEachOp.evaluateSequential(Unknown Source)
            	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.evaluateSequential(Unknown Source)
            	at java.base/java.util.stream.AbstractPipeline.evaluate(Unknown Source)
            	at java.base/java.util.stream.ReferencePipeline.forEach(Unknown Source)
            	at jadx.core.codegen.ClassGen.addInnerClsAndMethods(ClassGen.java:295)
            	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:284)
            	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:268)
            	at jadx.core.codegen.ClassGen.addClassCode(ClassGen.java:160)
            	at jadx.core.codegen.ClassGen.makeClass(ClassGen.java:104)
            	at jadx.core.codegen.CodeGen.wrapCodeGen(CodeGen.java:45)
            	at jadx.core.codegen.CodeGen.generateJavaCode(CodeGen.java:34)
            	at jadx.core.codegen.CodeGen.generate(CodeGen.java:22)
            	at jadx.core.ProcessClass.process(ProcessClass.java:89)
            	at jadx.core.ProcessClass.generateCode(ProcessClass.java:127)
            	at jadx.core.dex.nodes.ClassNode.generateClassCode(ClassNode.java:414)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:402)
            	at jadx.core.dex.nodes.ClassNode.getCode(ClassNode.java:352)
            */
        /*
            this = this;
            com.inmobi.media.l5 r0 = r4.g
            java.lang.String r1 = "TAG"
            if (r0 != 0) goto L7
            goto L11
        L7:
            java.lang.String r2 = r4.h
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r1)
            java.lang.String r3 = "startTrackingForImpression"
            r0.c(r2, r3)
        L11:
            com.inmobi.commons.core.configs.AdConfig r0 = r4.d     // Catch: java.lang.Throwable -> L44 java.lang.Exception -> L46
            com.inmobi.commons.core.configs.AdConfig$ViewabilityConfig r0 = r0.getViewability()     // Catch: java.lang.Throwable -> L44 java.lang.Exception -> L46
            com.inmobi.commons.core.configs.AdConfig$OmidConfig r0 = r0.getOmidConfig()     // Catch: java.lang.Throwable -> L44 java.lang.Exception -> L46
            boolean r0 = r0.isOmidEnabled()     // Catch: java.lang.Throwable -> L44 java.lang.Exception -> L46
            if (r0 == 0) goto L5e
            com.inmobi.media.ua r0 = com.inmobi.media.ta.c     // Catch: java.lang.Throwable -> L44 java.lang.Exception -> L46
            r0.getClass()     // Catch: java.lang.Throwable -> L44 java.lang.Exception -> L46
            boolean r0 = com.iab.omid.library.inmobi.Omid.isActive()     // Catch: java.lang.Throwable -> L44 java.lang.Exception -> L46
            if (r0 == 0) goto L5e
            com.inmobi.media.l5 r0 = r4.g     // Catch: java.lang.Throwable -> L44 java.lang.Exception -> L46
            if (r0 != 0) goto L31
            goto L3b
        L31:
            java.lang.String r2 = r4.h     // Catch: java.lang.Throwable -> L44 java.lang.Exception -> L46
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r1)     // Catch: java.lang.Throwable -> L44 java.lang.Exception -> L46
            java.lang.String r3 = "OMID enabled and initialised"
            r0.c(r2, r3)     // Catch: java.lang.Throwable -> L44 java.lang.Exception -> L46
        L3b:
            r4.b(r5)     // Catch: java.lang.Throwable -> L44 java.lang.Exception -> L46
            r0 = 19
            r4.a(r0)     // Catch: java.lang.Throwable -> L44 java.lang.Exception -> L46
            goto L5e
        L44:
            r0 = move-exception
            goto L64
        L46:
            r0 = move-exception
            com.inmobi.media.l5 r2 = r4.g     // Catch: java.lang.Throwable -> L44
            if (r2 != 0) goto L4c
            goto L5e
        L4c:
            java.lang.String r3 = r4.h     // Catch: java.lang.Throwable -> L44
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r1)     // Catch: java.lang.Throwable -> L44
            java.lang.String r1 = "Exception in startTrackingForImpression with message : "
            java.lang.String r0 = r0.getMessage()     // Catch: java.lang.Throwable -> L44
            java.lang.String r0 = kotlin.jvm.internal.Intrinsics.o(r1, r0)     // Catch: java.lang.Throwable -> L44
            r2.b(r3, r0)     // Catch: java.lang.Throwable -> L44
        L5e:
            com.inmobi.media.ye r0 = r4.e
            r0.a(r5)
            return
        L64:
            com.inmobi.media.ye r1 = r4.e
            r1.a(r5)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.inmobi.media.ra.a(java.util.Map):void");
    }

    @Override // com.inmobi.media.ye
    @Nullable
    public View b() {
        return this.e.b();
    }

    public final void b(Map<View, ? extends FriendlyObstructionPurpose> r5) {
        l5 r0 = this.g;
        if (r0 == null) goto L6;
        String r2 = this.h;
        Intrinsics.checkNotNullExpressionValue(r2, "TAG");
        r0.a(r2, "registerView");
    L6:
        i r1 = this.a;
        if ((r1 instanceof i8) == false) goto L20;
        View r3 = ((i8) r1).h();
        if (r3 == null) goto L21;
        l5 r4 = this.g;
        if (r4 == null) goto L15;
        String r6 = this.h;
        Intrinsics.checkNotNullExpressionValue(r6, "TAG");
        r4.c(r6, "creating AD session");
    L15:
        k0 r7 = this.f;
        if (r7 == null) goto L22;
        r7.a(r3, r5, this.e.b());
        return;
    L22:
        return;
    L21:
        return;
    }

    @Override // com.inmobi.media.ye
    @Nullable
    public View d() {
        l5 r0 = this.g;
        if (r0 == null) goto L7;
        String r1 = this.h;
        Intrinsics.checkNotNullExpressionValue(r1, "TAG");
        r0.a(r1, "inflateView");
    L7:
        return this.e.d();
    }

    @Override // com.inmobi.media.ye
    public void e() {
        l5 r1 = this.g;     // Catch: Throwable -> L12 Exception -> L14
        if (r1 == null) goto L7;
        String r2 = this.h;     // Catch: Throwable -> L12 Exception -> L14
        Intrinsics.checkNotNullExpressionValue(r2, "TAG");     // Catch: Throwable -> L12 Exception -> L14
        r1.a(r2, "stopTrackingForImpression");     // Catch: Throwable -> L12 Exception -> L14
    L7:
        k0 r3 = this.f;     // Catch: Throwable -> L12 Exception -> L14
        if (r3 == null) goto L19;
        r3.a();     // Catch: Throwable -> L12 Exception -> L14
    L19:
        this.e.e();
        return;
    L14:
        e = move-exception;
        l5 r4 = this.g;     // Catch: Throwable -> L12
        if (r4 == null) goto L19;
        String r5 = this.h;     // Catch: Throwable -> L12
        Intrinsics.checkNotNullExpressionValue(r5, "TAG");     // Catch: Throwable -> L12
        r4.b(r5, Intrinsics.o("Exception in stopTrackingForImpression with message : ", e.getMessage()));     // Catch: Throwable -> L12
    L12:
        th = move-exception;
        this.e.e();
        throw th;
    }
}
