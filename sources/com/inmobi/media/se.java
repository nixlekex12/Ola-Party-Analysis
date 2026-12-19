package com.inmobi.media;

import android.os.Handler;
import android.os.Looper;
import com.inmobi.ads.exceptions.VastException;
import com.inmobi.commons.core.configs.AdConfig;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutorService;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;

/* JADX INFO: loaded from: classes4.dex */
public final class se {

    @NotNull
    public static final se a = null;

    @NotNull
    public static final kotlin.j b = null;

    @NotNull
    public static final kotlin.j c = null;

    public static final class a extends Lambda implements Function0<HashMap<String, List<WeakReference<te>>>> {
        public static final a a = null;

        static {
            a = new a();
        }

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public HashMap<String, List<WeakReference<te>>> invoke() {
            return new HashMap(2);
        }
    }

    public static final class b extends Lambda implements Function0<ExecutorService> {
        public static final b a = null;

        static {
            a = new b();
        }

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public ExecutorService invoke() {
            se r1 = se.a;
            Intrinsics.checkNotNullExpressionValue("se", "TAG");
            return com.yy.base.taskexecutor.hook.a.c(new q5("se"), "\u200bcom.inmobi.media.se$b", "com.inmobi.media.se$b#invoke");
        }
    }

    static {
        a = new se();
        b = kotlin.k.b(b.a);
        c = kotlin.k.b(a.a);
    }

    public se() {
    }

    public static final void a(te r1, e r2, boolean r3, short r4) {
        Intrinsics.checkNotNullParameter(r2, "$ad");
        r1.a(r2, r3, r4);
    }

    public static final void b(e r3, AdConfig r4, te r5, l5 r6) {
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
            java.lang.String r0 = "$ad"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            java.lang.String r0 = "$adConfig"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            com.inmobi.media.se r0 = com.inmobi.media.se.a
            r1 = 0
            java.lang.String r2 = r3.s()     // Catch: com.inmobi.ads.exceptions.VastException -> L28 org.json.JSONException -> L2e
            boolean r5 = r0.a(r2, r5)     // Catch: com.inmobi.ads.exceptions.VastException -> L28 org.json.JSONException -> L2e
            if (r5 == 0) goto L33
            com.inmobi.media.e r4 = com.inmobi.media.n.a(r3, r4, r6)     // Catch: com.inmobi.ads.exceptions.VastException -> L28 org.json.JSONException -> L2e
            if (r4 != 0) goto L23
            r4 = 75
            r0.a(r3, r1, r4)     // Catch: com.inmobi.ads.exceptions.VastException -> L28 org.json.JSONException -> L2e
            goto L33
        L23:
            r5 = 1
            r0.a(r4, r5, r1)     // Catch: com.inmobi.ads.exceptions.VastException -> L28 org.json.JSONException -> L2e
            goto L33
        L28:
            r4 = move-exception
            short r4 = r4.getTelemetryErrorCode()
            goto L30
        L2e:
            r4 = 58
        L30:
            r0.a(r3, r1, r4)
        L33:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.inmobi.media.se.b(com.inmobi.media.e, com.inmobi.commons.core.configs.AdConfig, com.inmobi.media.te, com.inmobi.media.l5):void");
    }

    public final HashMap<String, List<WeakReference<te>>> a() {
        return (HashMap) c.getValue();
    }

    public final void a(@NotNull final e r3, @NotNull final AdConfig r4, @Nullable final te r5, @Nullable final l5 r6) {
        Intrinsics.checkNotNullParameter(r3, "ad");
        Intrinsics.checkNotNullParameter(r4, "adConfig");
        ((ExecutorService) b.getValue()).execute(new ek(r3, r4, r5, r6));
    }

    public final synchronized void a(final e r5, final boolean r6, final short r7) {
        monitor-enter(this);
        List<WeakReference<te>> r0 = a().remove(r5.s());     // Catch: Throwable -> L18
        if (r0 != null) goto L6;
        Unit r8 = null;
    L14:
        if (r8 != null) goto L16;
        Intrinsics.checkNotNullExpressionValue("se", "TAG");     // Catch: Throwable -> L18
    L16:
        monitor-exit(this);
        return;
    L6:
        Iterator<T> r1 = r0.iterator();     // Catch: Throwable -> L18
    L8:
        if (r1.hasNext() == false) goto L13;
        final te r2 = (te) ((WeakReference) r1.next()).get();     // Catch: Throwable -> L18
        if (r2 != null) goto L11;
        Intrinsics.checkNotNullExpressionValue("se", "TAG");     // Catch: Throwable -> L18
        goto L8
    L11:
        new Handler(Looper.getMainLooper()).post(new dk(r2, r5, r6, r7));     // Catch: Throwable -> L18
        goto L8
    L13:
        r8 = Unit.a;     // Catch: Throwable -> L18
    L18:
        th = move-exception;
        throw th;
    }

    public final synchronized boolean a(String r6, te r7) {
        monitor-enter(this);
        List<WeakReference<te>> r0 = a().get(r6);     // Catch: Throwable -> L11
        if (r0 == null) goto L8;
        r0.add(new WeakReference(r7));     // Catch: Throwable -> L11
        monitor-exit(this);
        return false;
    L8:
        a().put(r6, kotlin.collections.r.r(new WeakReference[]{new WeakReference(r7)}));     // Catch: Throwable -> L11
        monitor-exit(this);
        return true;
    L11:
        th = move-exception;
        throw th;
    }
}
