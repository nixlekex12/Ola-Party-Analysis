package com.yy.appbase.push;

import android.os.Build;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.appbase.unifyconfig.config.n9;
import com.yy.base.utils.p1;
import ikxd.msg.PushSourceType;
import java.util.Locale;

/* JADX INFO: loaded from: classes5.dex */
public class s {
    private volatile PushControlConfig a;
    private volatile int b;

    class a implements Runnable {
        final /* synthetic */ com.yy.appbase.push.pushhiido.a a;
        final /* synthetic */ boolean b;
        final /* synthetic */ s c;

        a(s r1, com.yy.appbase.push.pushhiido.a r2, boolean r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.a.onSuccess(Boolean.valueOf(this.b));
        }
    }

    class b implements e {
        final /* synthetic */ s a;

        b(s r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.push.s.e
        public void a(PushControlConfig r1) {
        }
    }

    class c extends com.yy.base.utils.r.a<String> {
        final /* synthetic */ String a;
        final /* synthetic */ s b;

        c(s r1, String r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.base.utils.r.a
        public /* bridge */ /* synthetic */ boolean b(String r1) {
            return c(r1);
        }

        public boolean c(String r2) {
            return p1.n(this.a, r2);
        }
    }

    class d extends com.yy.base.utils.r.a<String> {
        final /* synthetic */ String a;
        final /* synthetic */ s b;

        d(s r1, String r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.base.utils.r.a
        public /* bridge */ /* synthetic */ boolean b(String r1) {
            return c(r1);
        }

        public boolean c(String r3) {
            if (r3 != null) goto L4;
            return false;
        L4:
            return this.a.contains(r3.toLowerCase(Locale.getDefault()));
        }
    }

    public interface e {
        void a(PushControlConfig r1);
    }

    private static class f {
        public static s a;

        static {
            a = new s(null);
        }
    }

    private s() {
        this.b = -1;
        if (this.b != (-1)) goto L6;
        o(null);
        return;
    }

    /* synthetic */ s(a r1) {
        this();
    }

    public static /* synthetic */ void a(s r0, e r1) {
        r0.m(r1);
    }

    public static /* synthetic */ void b(e r0, PushControlConfig r1) {
        l(r0, r1);
    }

    public static /* synthetic */ void c(s r0, com.yy.appbase.push.pushhiido.a r1, PushNotificationData r2, PushControlConfig r3) {
        r0.k(r1, r2, r3);
    }

    private PushControlConfig.NotifyClearConfig d(PushControlConfig r6) {
        String r0 = h();
        int r2 = 0;
        com.yy.base.logger.m.l("PushConfigManager", "getClearConfigByABTest plan: %s", new Object[]{r0});
        if (com.yy.base.utils.r.e(r0) == false) goto L5;
        return null;
    L5:
        if (r6 != null) goto L7;
    L17:
        return null;
    L7:
        if (com.yy.base.utils.r.f(r6.notifyClearConfigList) == true) goto L17;
    L10:
        if (r2 >= r6.notifyClearConfigList.size()) goto L17;
        PushControlConfig.NotifyClearConfig r1 = r6.notifyClearConfigList.get(r2);
        if (r1 == null) goto L16;
        if (p1.n(r0, r1.testPlan) == false) goto L16;
        return r1;
    L16:
        r2 = r2 + 1;
        goto L10
    }

    public static s e() {
        return f.a;
    }

    private void f(@NonNull e r4) {
        if (this.b != 1) goto L6;
    L4:
        r4.a(this.a);
        return;
    L6:
        com.yy.appbase.unifyconfig.config.a r0 = UnifyConfig.INSTANCE.getConfigData(BssCode.PUSH_CLEAR_CONFIG);
        if ((r0 instanceof n9) == false) goto L10;
        this.a = ((n9) r0).a();
        this.b = 1;
        goto L4
    L10:
        if (this.b == 0) goto L4;
        o(r4);
    }

    private String h() {
        return "B";
    }

    private boolean j(PushControlConfig.NotifyClearConfig r7, PushNotificationData r8) {
        if (r8 != null) goto L5;
        return false;
    L5:
        int r1 = r8.B().getValue();
        if (com.yy.base.utils.r.f(r7.notCanClearPushSource) == true) goto L12;
        if (r7.notCanClearPushSource.contains(Integer.valueOf(r1)) == false) goto L12;
        com.yy.base.logger.m.l("PushConfigManager", "judgeOngoingValue config notCanClearPushSource : %s", new Object[]{Integer.valueOf(r1)});
        return true;
    L12:
        if (com.yy.base.utils.r.f(r7.canClearPushSource) == true) goto L18;
        if (r7.canClearPushSource.contains(Integer.valueOf(r1)) == false) goto L18;
        com.yy.base.logger.m.l("PushConfigManager", "judgeOngoingValue config canClearPushSource : %s", new Object[]{Integer.valueOf(r1)});
        return false;
    L18:
        if (com.yy.base.utils.r.f(r7.canClearChannel) == false) goto L20;
        return true;
    L20:
        int r9 = r8.l().getId();
        com.yy.base.logger.m.l("PushConfigManager", "judgeOngoingValue get channelId: %s", new Object[]{Integer.valueOf(r9)});
        int r2 = 0;
    L22:
        if (r2 >= r7.canClearChannel.size()) goto L34;
        PushControlConfig.ClearChannelConfig r3 = r7.canClearChannel.get(r2);
        if (r3 == null) goto L33;
        if (r3.channelId.intValue() != r9) goto L33;
        com.yy.base.logger.m.l("PushConfigManager", "judgeOngoingValue needOpen: %s  openTimes: %s", new Object[]{Boolean.valueOf(r3.needOpenApp), Integer.valueOf(com.yy.base.env.l.y())});
        if (r3.needOpenApp == true) goto L30;
    L32:
        return false;
    L30:
        if (com.yy.base.env.l.y() >= 1) goto L32;
        return true;
    L33:
        r2 = r2 + 1;
        goto L22
    L34:
        return true;
    }

    private /* synthetic */ void k(com.yy.appbase.push.pushhiido.a r6, PushNotificationData r7, PushControlConfig r8) {
        com.yy.base.logger.m.l("PushConfigManager", "getPushClearConfig config: %s", new Object[]{r8});
        PushControlConfig.NotifyClearConfig r9 = d(r8);
        if (r9 != null) goto L5;
        com.yy.base.logger.m.l("PushConfigManager", "getPushClearConfig clearConfig is null", new Object[0]);
        n(true, r6);
        return;
    L5:
        boolean r10 = j(r9, r7);
        com.yy.base.logger.m.l("PushConfigManager", "getPushClearConfig ongoingValue: %s", new Object[]{Boolean.valueOf(r10)});
        n(r10, r6);
    }

    private static /* synthetic */ void l(e r0, PushControlConfig r1) {
        r0.a(r1);
    }

    private /* synthetic */ void m(final e r5) {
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
            r0 = 0
            int r1 = r4.b     // Catch: java.lang.Throwable -> L31 java.lang.Exception -> L33
            r2 = -1
            if (r1 != r2) goto L1d
            com.yy.base.utils.filestorage.b r1 = com.yy.base.utils.filestorage.b.l()     // Catch: java.lang.Throwable -> L31 java.lang.Exception -> L33
            r2 = 1
            java.lang.String r3 = "PushClearBossConfig"
            java.lang.String r1 = r1.t(r2, r3)     // Catch: java.lang.Throwable -> L31 java.lang.Exception -> L33
            java.lang.Class<com.yy.appbase.push.PushControlConfig> r2 = com.yy.appbase.push.PushControlConfig.class
            java.lang.Object r1 = com.yy.base.utils.json.a.j(r1, r2)     // Catch: java.lang.Throwable -> L31 java.lang.Exception -> L33
            com.yy.appbase.push.PushControlConfig r1 = (com.yy.appbase.push.PushControlConfig) r1     // Catch: java.lang.Throwable -> L31 java.lang.Exception -> L33
            r4.a = r1     // Catch: java.lang.Throwable -> L31 java.lang.Exception -> L33
            r4.b = r0     // Catch: java.lang.Throwable -> L31 java.lang.Exception -> L33
        L1d:
            com.yy.appbase.push.PushControlConfig r0 = r4.a     // Catch: java.lang.Throwable -> L31 java.lang.Exception -> L33
            if (r0 != 0) goto L26
            com.yy.appbase.push.PushControlConfig r0 = new com.yy.appbase.push.PushControlConfig
            r0.<init>()
        L26:
            if (r5 == 0) goto L4a
            com.yy.appbase.push.r r1 = new com.yy.appbase.push.r
            r1.<init>(r5, r0)
        L2d:
            com.yy.base.taskexecutor.u.W(r1)
            goto L4a
        L31:
            r0 = move-exception
            goto L4b
        L33:
            r1 = move-exception
            java.lang.String r2 = "PushConfigManager"
            java.lang.String r3 = "read from file error"
            java.lang.Object[] r0 = new java.lang.Object[r0]     // Catch: java.lang.Throwable -> L31
            com.yy.base.logger.m.c(r2, r3, r1, r0)     // Catch: java.lang.Throwable -> L31
            com.yy.appbase.push.PushControlConfig r0 = new com.yy.appbase.push.PushControlConfig
            r0.<init>()
            if (r5 == 0) goto L4a
            com.yy.appbase.push.r r1 = new com.yy.appbase.push.r
            r1.<init>(r5, r0)
            goto L2d
        L4a:
            return
        L4b:
            com.yy.appbase.push.PushControlConfig r1 = new com.yy.appbase.push.PushControlConfig
            r1.<init>()
            if (r5 == 0) goto L5a
            com.yy.appbase.push.r r2 = new com.yy.appbase.push.r
            r2.<init>(r5, r1)
            com.yy.base.taskexecutor.u.W(r2)
        L5a:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.yy.appbase.push.s.m(com.yy.appbase.push.s$e):void");
    }

    private void n(boolean r2, @NonNull com.yy.appbase.push.pushhiido.a<Boolean> r3) {
        if (com.yy.base.taskexecutor.u.O() == false) goto L5;
        r3.onSuccess(Boolean.valueOf(r2));
        return;
    L5:
        com.yy.base.taskexecutor.u.W(new a(this, r3, r2));
    }

    private void o(@Nullable final e r2) {
        com.yy.base.taskexecutor.u.q(new p(this, r2));
    }

    public void g(final PushNotificationData r5, @NonNull final com.yy.appbase.push.pushhiido.a<Boolean> r6) {
        com.yy.base.logger.m.l("PushConfigManager", "getPushOngoingValue pushSource: %s", new Object[]{r5.B()});
        if (r5.B() != PushSourceType.kPushSourceChannel) goto L5;
    L9:
        n(false, r6);
        return;
    L5:
        if (PushSourceType.kPushSourceFloatPush == r5.B()) goto L9;
        f(new q(this, r6, r5));
    }

    public boolean i() {
        if (this.b != 0) goto L8;
        com.yy.appbase.unifyconfig.config.a r0 = UnifyConfig.INSTANCE.getConfigData(BssCode.PUSH_CLEAR_CONFIG);
        if ((r0 instanceof n9) == false) goto L8;
        this.a = ((n9) r0).a();
        this.b = 1;
    L8:
        if (this.b != (-1)) goto L10;
        o(new b(this));
    L10:
        PushControlConfig r1 = this.a;
        if (r1 == null) goto L24;
        String r3 = Build.MANUFACTURER;
        String r4 = Build.MODEL;
        String r5 = r4.toLowerCase(Locale.getDefault());
        com.yy.base.logger.m.l("PushConfigManager", "push check control config, manufacturer: %s, model: %s", new Object[]{r3, r4});
        if (p1.G(r3) == false) goto L19;
        String r7 = (String) com.yy.base.utils.r.m(new c(this, r3), r1.manufacturerGroupBlackList);
        if (r7 == null) goto L19;
        com.yy.base.logger.m.l("PushConfigManager", "isGroupBlacklist, manufacturer: %s, find: %s", new Object[]{r3, r7});
        return true;
    L19:
        if (p1.G(r4) == false) goto L24;
        String r2 = (String) com.yy.base.utils.r.m(new d(this, r5), r1.modelGroupBlackList);
        if (r2 == null) goto L24;
        com.yy.base.logger.m.l("PushConfigManager", "isGroupBlacklist, model: %s, find: %s", new Object[]{r4, r2});
        return true;
    L24:
        return false;
    }
}
