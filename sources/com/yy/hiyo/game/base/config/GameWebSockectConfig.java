package com.yy.hiyo.game.base.config;

import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.config.a;
import com.yy.base.g;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.p1;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public class GameWebSockectConfig extends a {
    private static JSONObject sData;

    public GameWebSockectConfig() {
    }

    static /* synthetic */ void access$000(String r0) {
        parseConfigInner(r0);
    }

    static /* synthetic */ void access$100(GameWebSockectConfig r0) {
        r0.testData();
    }

    public static synchronized int getWebSockectType(String r9) {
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
            java.lang.Class<com.yy.hiyo.game.base.config.GameWebSockectConfig> r0 = com.yy.hiyo.game.base.config.GameWebSockectConfig.class
            monitor-enter(r0)
            r1 = 0
            r2 = 2
            r3 = 1
            org.json.JSONObject r4 = com.yy.hiyo.game.base.config.GameWebSockectConfig.sData     // Catch: java.lang.Throwable -> L45 java.lang.Exception -> L47
            if (r4 == 0) goto L4d
            boolean r4 = com.yy.base.utils.p1.G(r9)     // Catch: java.lang.Throwable -> L45 java.lang.Exception -> L47
            if (r4 == 0) goto L4d
            org.json.JSONObject r4 = com.yy.hiyo.game.base.config.GameWebSockectConfig.sData     // Catch: java.lang.Throwable -> L45 java.lang.Exception -> L47
            boolean r4 = r4.has(r9)     // Catch: java.lang.Throwable -> L45 java.lang.Exception -> L47
            if (r4 == 0) goto L4d
            org.json.JSONObject r4 = com.yy.hiyo.game.base.config.GameWebSockectConfig.sData     // Catch: java.lang.Throwable -> L45 java.lang.Exception -> L47
            org.json.JSONObject r4 = r4.getJSONObject(r9)     // Catch: java.lang.Throwable -> L45 java.lang.Exception -> L47
            if (r4 == 0) goto L4d
            java.lang.String r5 = "type"
            boolean r5 = r4.has(r5)     // Catch: java.lang.Throwable -> L45 java.lang.Exception -> L47
            if (r5 == 0) goto L4d
            java.lang.String r5 = "type"
            int r4 = r4.getInt(r5)     // Catch: java.lang.Throwable -> L45 java.lang.Exception -> L47
            if (r4 == r3) goto L32
            if (r4 != r2) goto L4d
        L32:
            java.lang.String r5 = "GameWebSockectConfig"
            java.lang.String r6 = "game:%s configType:%d"
            java.lang.Object[] r7 = new java.lang.Object[r2]     // Catch: java.lang.Throwable -> L45 java.lang.Exception -> L47
            r7[r1] = r9     // Catch: java.lang.Throwable -> L45 java.lang.Exception -> L47
            java.lang.Integer r8 = java.lang.Integer.valueOf(r4)     // Catch: java.lang.Throwable -> L45 java.lang.Exception -> L47
            r7[r3] = r8     // Catch: java.lang.Throwable -> L45 java.lang.Exception -> L47
            com.yy.base.logger.m.l(r5, r6, r7)     // Catch: java.lang.Throwable -> L45 java.lang.Exception -> L47
            monitor-exit(r0)
            return r4
        L45:
            r9 = move-exception
            goto L60
        L47:
            r4 = move-exception
            java.lang.String r5 = "GameWebSockectConfig"
            com.yy.base.logger.m.e(r5, r4)     // Catch: java.lang.Throwable -> L45
        L4d:
            java.lang.String r4 = "GameWebSockectConfig"
            java.lang.String r5 = "game:%s defaultType:%d"
            java.lang.Object[] r2 = new java.lang.Object[r2]     // Catch: java.lang.Throwable -> L45
            r2[r1] = r9     // Catch: java.lang.Throwable -> L45
            java.lang.Integer r9 = java.lang.Integer.valueOf(r3)     // Catch: java.lang.Throwable -> L45
            r2[r3] = r9     // Catch: java.lang.Throwable -> L45
            com.yy.base.logger.m.l(r4, r5, r2)     // Catch: java.lang.Throwable -> L45
            monitor-exit(r0)
            return r3
        L60:
            monitor-exit(r0)
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.yy.hiyo.game.base.config.GameWebSockectConfig.getWebSockectType(java.lang.String):int");
    }

    private static synchronized void parseConfigInner(String r2) {
        monitor-enter(GameWebSockectConfig.class);
    L14:
        th = move-exception;
        throw th;
    L5:
        if (p1.E(r2) == false) goto L17;
        sData = null;     // Catch: Throwable -> L14
    L12:
        monitor-exit(GameWebSockectConfig.class);
        return;
    L17:
        sData = com.yy.base.utils.json.a.f(r2);     // Catch: JSONException -> L10 Throwable -> L14
    L10:
        e = move-exception;
        m.e("GameWebSockectConfig", e);     // Catch: Throwable -> L14
        goto L12
    }

    private void testData() {
        if (g.f == false) goto L6;
        getWebSockectType("yumaoqiu_yn_dj");
        getWebSockectType("lianliankan_yn");
        getWebSockectType("llllllllll");
        return;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public BssCode getBssCode() {
        return BssCode.GAME_WEBSOCKET_CONFIG;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public void parseConfig(final String r2) {
        if (u.O() == false) goto L5;
        u.q(new AnonymousClass1(this, r2));
        return;
    L5:
        parseConfigInner(r2);
        testData();
    }
}
