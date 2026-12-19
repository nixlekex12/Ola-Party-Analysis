package com.yy.hiyo.channel.service.recommend;

import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.yy.base.logger.m;
import com.yy.hiyo.channel.base.service.RecommendChannel;
import com.yy.hiyo.proto.callback.d;
import com.yy.hiyo.proto.l;
import com.yy.hiyo.proto.p0;
import com.yy.hiyo.proto.r;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.channel.srv.mgr.ChannelStatus;
import net.ihago.channel.srv.mgr.GetMyChannelStatusReq;
import net.ihago.channel.srv.mgr.GetMyChannelStatusRes;
import net.ihago.room.api.rrec.ChRecom4DeepLinkReq;
import net.ihago.room.api.rrec.GoodChRecomReq;
import net.ihago.room.api.rrec.GoodChRecomRes;
import net.ihago.room.api.rrec.RoomTabItem;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class DeepLinkRecommendChannelModel {

    @NotNull
    public static final DeepLinkRecommendChannelModel a = null;

    public static final class a extends d<GoodChRecomRes> {
        final /* synthetic */ com.yy.appbase.callback.b<RecommendChannel> d;

        a(com.yy.appbase.callback.b<RecommendChannel> r1) {
            this.d = r1;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean f(boolean r4, @Nullable String r5, int r6) {
            m.d("DeepLinkRecommendChannelModel", "retryWhenError reason: " + r5 + ", code: " + r6, new Object[0]);
            this.d.W8(r6, r5, new Object[0]);
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean g(boolean r5) {
            m.d("DeepLinkRecommendChannelModel", "retryWhenTimeout canRetry: %b", new Object[]{Boolean.valueOf(r5)});
            this.d.W8(-1, "timeout", new Object[0]);
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(GoodChRecomRes r1, long r2, String r4) {
            m(r1, r2, r4);
        }

        public void m(@NotNull GoodChRecomRes r3, long r4, @Nullable String r6) {
            Intrinsics.checkNotNullParameter(r3, CrashHianalyticsData.MESSAGE);
            super.l(r3, r4, r6);
            if (r.u(r4) == false) goto L8;
            RoomTabItem r5 = r3.channel;
            if (r5 == null) goto L7;
            RecommendChannel r7 = new RecommendChannel(r5.id, null, 2, null);
            this.d.O1(r7, new Object[0]);
            return;
        L7:
            this.d.W8(-1, "no channel", new Object[0]);
            return;
        L8:
            this.d.W8((int) r4, r6, new Object[0]);
        }
    }

    public static final class b extends d<GetMyChannelStatusRes> {
        final /* synthetic */ com.yy.appbase.callback.b<ChannelStatus> d;

        b(com.yy.appbase.callback.b<ChannelStatus> r1) {
            this.d = r1;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean f(boolean r4, @Nullable String r5, int r6) {
            m.d("DeepLinkRecommendChannelModel", "isAnchorInHisChannel: retryWhenError reason: " + r5 + ", code: " + r6, new Object[0]);
            this.d.W8(r6, r5, new Object[0]);
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean g(boolean r5) {
            m.d("DeepLinkRecommendChannelModel", "isAnchorInHisChannel: retryWhenTimeout canRetry: %b", new Object[]{Boolean.valueOf(r5)});
            this.d.W8(-1, "timeout", new Object[0]);
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(GetMyChannelStatusRes r1, long r2, String r4) {
            m(r1, r2, r4);
        }

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$ArrayArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        /*  JADX ERROR: JadxRuntimeException in pass: FinishTypeInference
            jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r5v5 net.ihago.channel.srv.mgr.ChannelStatus
            	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
            	at jadx.core.dex.visitors.typeinference.FinishTypeInference.lambda$visit$0(FinishTypeInference.java:27)
            	at java.base/java.util.ArrayList.forEach(Unknown Source)
            	at jadx.core.dex.visitors.typeinference.FinishTypeInference.visit(FinishTypeInference.java:22)
            */
        public void m(@org.jetbrains.annotations.NotNull net.ihago.channel.srv.mgr.GetMyChannelStatusRes r5, long r6, @org.jetbrains.annotations.Nullable java.lang.String r8) {
            /*  JADX ERROR: Simple mode code generation failed
                jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r5v5 net.ihago.channel.srv.mgr.ChannelStatus
                	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
                	at jadx.core.codegen.MethodGen.generateSimpleCode(MethodGen.java:341)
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
                	at jadx.core.codegen.ClassGen.addInnerClass(ClassGen.java:320)
                	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:297)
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
                r4 = this;
                java.lang.String r0 = "message"
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
                super.l(r5, r6, r8)
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                r0.<init>()
                java.lang.String r1 = "isAnchorInHisChannel: onResponse:"
                r0.append(r1)
                r0.append(r5)
                java.lang.String r0 = r0.toString()
                r1 = 0
                java.lang.Object[] r2 = new java.lang.Object[r1]
                java.lang.String r3 = "DeepLinkRecommendChannelModel"
                com.yy.base.logger.m.l(r3, r0, r2)
                boolean r0 = com.yy.hiyo.proto.r.u(r6)
                if (r0 == 0) goto L47
                java.util.List<net.ihago.channel.srv.mgr.ChannelStatus> r5 = r5.status
                if (r5 == 0) goto L3c
                com.yy.appbase.callback.b<net.ihago.channel.srv.mgr.ChannelStatus> r6 = r4.d
                java.lang.String r7 = "message.status"
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r5, r7)
                java.lang.Object r5 = kotlin.collections.r.h0(r5)
                java.lang.Object[] r7 = new java.lang.Object[r1]
                r6.O1(r5, r7)
                goto L4f
            L3c:
                com.yy.appbase.callback.b<net.ihago.channel.srv.mgr.ChannelStatus> r5 = r4.d
                r6 = -1
                java.lang.Object[] r7 = new java.lang.Object[r1]
                java.lang.String r8 = "no channel"
                r5.W8(r6, r8, r7)
                goto L4f
            L47:
                com.yy.appbase.callback.b<net.ihago.channel.srv.mgr.ChannelStatus> r5 = r4.d
                int r7 = (int) r6
                java.lang.Object[] r6 = new java.lang.Object[r1]
                r5.W8(r7, r8, r6)
            L4f:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.yy.hiyo.channel.service.recommend.DeepLinkRecommendChannelModel.b.m(net.ihago.channel.srv.mgr.GetMyChannelStatusRes, long, java.lang.String):void");
        }
    }

    static {
        a = new DeepLinkRecommendChannelModel();
    }

    private DeepLinkRecommendChannelModel() {
    }

    public final void a(@Nullable Integer r4, @NotNull com.yy.appbase.callback.b<RecommendChannel> r5) {
        Intrinsics.checkNotNullParameter(r5, "callback");
        GoodChRecomReq.Builder r0 = new GoodChRecomReq.Builder().is_new_user(Boolean.FALSE);
        if (r4 != null) goto L5;
    L7:
        GoodChRecomReq r6 = r0.build();
        r.o().M(r6, new a(r5));
        return;
    L5:
        if (r4.intValue() == (-1)) goto L7;
        r0.room_type(r4);
        goto L7
    }

    public final void b(int r2, boolean r3, int r4, @NotNull String r5, @NotNull final com.yy.appbase.callback.b<RecommendChannel> r6) {
        Intrinsics.checkNotNullParameter(r5, "gid");
        Intrinsics.checkNotNullParameter(r6, "callback");
        ChRecom4DeepLinkReq r7 = new ChRecom4DeepLinkReq.Builder().cat_id(Integer.valueOf(r2)).use_random_match(Boolean.valueOf(r3)).source(Integer.valueOf(r4)).gameid(r5).build();
        p0.a r8 = p0.a;
        Object r9 = net.ihago.room.api.rrec.b.class.newInstance();
        Intrinsics.checkNotNullExpressionValue(r9, "T::class.java.newInstance()");
        Intrinsics.checkNotNullExpressionValue(r7, HiAnalyticsConstant.Direction.REQUEST);
        ((net.ihago.room.api.rrec.b) ((l) r9)).a(r7).a().a(new DeepLinkRecommendChannelModel$getRecommendChannel$1(r6)).a(new DeepLinkRecommendChannelModel$getRecommendChannel$2(r6));
    }

    public final void c(long r3, @NotNull com.yy.appbase.callback.b<ChannelStatus> r5) {
        Intrinsics.checkNotNullParameter(r5, "callback");
        r.o().M(new GetMyChannelStatusReq.Builder().uids(kotlin.collections.r.r(new Long[]{Long.valueOf(r3)})).build(), new b(r5));
    }
}
