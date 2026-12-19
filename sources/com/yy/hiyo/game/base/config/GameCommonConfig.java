package com.yy.hiyo.game.base.config;

import android.text.TextUtils;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.appbase.unifyconfig.config.a;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.p1;
import com.yy.base.utils.r;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public class GameCommonConfig extends a {
    private static JSONObject sData;
    public GameCommonConfigData mGameCommonConfigData;

    public GameCommonConfig() {
    }

    static /* synthetic */ void access$000(String r0) {
        parseConfigInner(r0);
    }

    public static synchronized boolean getSeparatethreadOpen(String r7) {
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
            java.lang.Class<com.yy.hiyo.game.base.config.GameCommonConfig> r0 = com.yy.hiyo.game.base.config.GameCommonConfig.class
            monitor-enter(r0)
            r1 = 0
            org.json.JSONObject r2 = com.yy.hiyo.game.base.config.GameCommonConfig.sData     // Catch: java.lang.Throwable -> L43 java.lang.Exception -> L45
            if (r2 == 0) goto L4b
            boolean r2 = com.yy.base.utils.p1.G(r7)     // Catch: java.lang.Throwable -> L43 java.lang.Exception -> L45
            if (r2 == 0) goto L4b
            org.json.JSONObject r2 = com.yy.hiyo.game.base.config.GameCommonConfig.sData     // Catch: java.lang.Throwable -> L43 java.lang.Exception -> L45
            boolean r2 = r2.has(r7)     // Catch: java.lang.Throwable -> L43 java.lang.Exception -> L45
            if (r2 == 0) goto L4b
            org.json.JSONObject r2 = com.yy.hiyo.game.base.config.GameCommonConfig.sData     // Catch: java.lang.Throwable -> L43 java.lang.Exception -> L45
            org.json.JSONObject r2 = r2.getJSONObject(r7)     // Catch: java.lang.Throwable -> L43 java.lang.Exception -> L45
            if (r2 == 0) goto L4b
            java.lang.String r3 = "separatethread"
            boolean r3 = r2.has(r3)     // Catch: java.lang.Throwable -> L43 java.lang.Exception -> L45
            if (r3 == 0) goto L4b
            java.lang.String r3 = "separatethread"
            int r2 = r2.getInt(r3)     // Catch: java.lang.Throwable -> L43 java.lang.Exception -> L45
            r3 = 1
            if (r2 != r3) goto L4b
            java.lang.String r4 = "getSeparatethreadOpen"
            java.lang.String r5 = "game:%s configType:%d"
            r6 = 2
            java.lang.Object[] r6 = new java.lang.Object[r6]     // Catch: java.lang.Throwable -> L43 java.lang.Exception -> L45
            r6[r1] = r7     // Catch: java.lang.Throwable -> L43 java.lang.Exception -> L45
            java.lang.Integer r7 = java.lang.Integer.valueOf(r2)     // Catch: java.lang.Throwable -> L43 java.lang.Exception -> L45
            r6[r3] = r7     // Catch: java.lang.Throwable -> L43 java.lang.Exception -> L45
            com.yy.base.logger.m.l(r4, r5, r6)     // Catch: java.lang.Throwable -> L43 java.lang.Exception -> L45
            monitor-exit(r0)
            return r3
        L43:
            r7 = move-exception
            goto L4d
        L45:
            r7 = move-exception
            java.lang.String r2 = "getSeparatethreadOpen"
            com.yy.base.logger.m.e(r2, r7)     // Catch: java.lang.Throwable -> L43
        L4b:
            monitor-exit(r0)
            return r1
        L4d:
            monitor-exit(r0)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.yy.hiyo.game.base.config.GameCommonConfig.getSeparatethreadOpen(java.lang.String):boolean");
    }

    public static synchronized String getV8flag(String r2) {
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
            java.lang.Class<com.yy.hiyo.game.base.config.GameCommonConfig> r0 = com.yy.hiyo.game.base.config.GameCommonConfig.class
            monitor-enter(r0)
            org.json.JSONObject r1 = com.yy.hiyo.game.base.config.GameCommonConfig.sData     // Catch: java.lang.Throwable -> L2d java.lang.Exception -> L2f
            if (r1 == 0) goto L35
            boolean r1 = com.yy.base.utils.p1.G(r2)     // Catch: java.lang.Throwable -> L2d java.lang.Exception -> L2f
            if (r1 == 0) goto L35
            org.json.JSONObject r1 = com.yy.hiyo.game.base.config.GameCommonConfig.sData     // Catch: java.lang.Throwable -> L2d java.lang.Exception -> L2f
            boolean r1 = r1.has(r2)     // Catch: java.lang.Throwable -> L2d java.lang.Exception -> L2f
            if (r1 == 0) goto L35
            org.json.JSONObject r1 = com.yy.hiyo.game.base.config.GameCommonConfig.sData     // Catch: java.lang.Throwable -> L2d java.lang.Exception -> L2f
            org.json.JSONObject r2 = r1.getJSONObject(r2)     // Catch: java.lang.Throwable -> L2d java.lang.Exception -> L2f
            if (r2 == 0) goto L35
            java.lang.String r1 = "v8flags"
            boolean r1 = r2.has(r1)     // Catch: java.lang.Throwable -> L2d java.lang.Exception -> L2f
            if (r1 == 0) goto L35
            java.lang.String r1 = "v8flags"
            java.lang.String r2 = r2.getString(r1)     // Catch: java.lang.Throwable -> L2d java.lang.Exception -> L2f
            monitor-exit(r0)
            return r2
        L2d:
            r2 = move-exception
            goto L39
        L2f:
            r2 = move-exception
            java.lang.String r1 = "getV8flag"
            com.yy.base.logger.m.e(r1, r2)     // Catch: java.lang.Throwable -> L2d
        L35:
            java.lang.String r2 = ""
            monitor-exit(r0)
            return r2
        L39:
            monitor-exit(r0)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.yy.hiyo.game.base.config.GameCommonConfig.getV8flag(java.lang.String):java.lang.String");
    }

    public static boolean isUnityPokerGame(String r3) {
        if (TextUtils.isEmpty(r3) == false) goto L5;
        return false;
    L5:
        a r0 = UnifyConfig.INSTANCE.getConfigData(BssCode.GAME_COMMON_CONFIG);
        if ((r0 instanceof GameCommonConfig) == false) goto L13;
        GameCommonConfigData r1 = ((GameCommonConfig) r0).mGameCommonConfigData;
        if (r1 == null) goto L13;
        if (r.f(r1.getPokerGameList()) == true) goto L13;
        return r1.getPokerGameList().contains(r3);
    L13:
        return false;
    }

    private static synchronized void parseConfigInner(String r2) {
        monitor-enter(GameCommonConfig.class);
    L14:
        th = move-exception;
        throw th;
    L5:
        if (p1.E(r2) == false) goto L17;
        sData = null;     // Catch: Throwable -> L14
    L12:
        monitor-exit(GameCommonConfig.class);
        return;
    L17:
        sData = com.yy.base.utils.json.a.f(r2);     // Catch: JSONException -> L10 Throwable -> L14
    L10:
        e = move-exception;
        m.e("GameWebSockectConfig", e);     // Catch: Throwable -> L14
        goto L12
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public BssCode getBssCode() {
        return BssCode.GAME_COMMON_CONFIG;
    }

    public GameCommonConfigData getData() {
        return this.mGameCommonConfigData;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public void parseConfig(final String r2) {
        u.q(new AnonymousClass1(this, r2));
    }
}
