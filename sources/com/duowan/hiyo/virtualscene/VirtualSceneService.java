package com.duowan.hiyo.virtualscene;

import android.os.Build;
import com.duowan.hiyo.virtualscene.base.VirtualSceneModuleData;
import com.duowan.hiyo.virtualscene.dfm.VirtualDFMChecker;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.ui.dialog.f0;
import com.yy.appbase.ui.dialog.g0;
import com.yy.appbase.ui.dialog.h0;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.appbase.unifyconfig.config.b7;
import com.yy.appbase.unifyconfig.config.fd;
import com.yy.appbase.unifyconfig.config.gd;
import com.yy.base.env.l;
import com.yy.base.event.fw.FWEventActionKey;
import com.yy.base.event.fw.FWEventAnnotation;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.u;
import com.yy.base.utils.x0;
import com.yy.framework.core.m;
import com.yy.hiyo.aab.DFM;
import com.yy.hiyo.aab.IDFMService;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.base.module.appcallgamemodle.AppNotifyGameDefine;
import com.yy.hiyo.game.service.IGameService;
import com.yy.hiyo.game.service.callback.n;
import com.yy.hiyo.game.service.callback.p;
import com.yy.hiyo.game.service.callback.t;
import com.yy.hiyo.game.service.i;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.j0;
import kotlin.j;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.d0;
import kotlin.k;
import kotlin.o;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@SourceDebugExtension
public final class VirtualSceneService implements com.duowan.hiyo.virtualscene.base.d {

    @NotNull
    public static final a f = null;

    @NotNull
    private static final Map<String, Integer> g = null;

    @NotNull
    private final j a;
    private boolean b;

    @NotNull
    private final VirtualSceneModuleData c;

    @NotNull
    private final com.yy.framework.core.ui.dialog.frame.h d;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements h0 {
        final /* synthetic */ Function1<Boolean, Unit> a;

        /* JADX WARN: Multi-variable type inference failed */
        b(Function1<? super Boolean, Unit> r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public void onCancel() {
            this.a.invoke(Boolean.FALSE);
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public /* synthetic */ void onClose() {
            g0.a(this);
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public /* synthetic */ void onDismiss() {
            g0.b(this);
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public void onOk() {
            this.a.invoke(Boolean.TRUE);
            com.yy.base.event.fw.b.l(this, FWEventActionKey.FWAction_On_New3DDownloadDialogOK, new Object[0]);
        }
    }

    static {
        f = new a(null);
        g = j0.m(new Pair[]{o.a("soloshow_unity", 182674), o.a("com_unity_engine", 119478), o.a("com_unity_3d_1", 6249419), o.a("cafe_unity_3d", 3114389), o.a("ktv_unity_3d", 3638024), o.a("puasa_unity_3d", 3278787), o.a("camp_unity_3d", 9033515)});
    }

    public VirtualSceneService(@NotNull final m r2) {
        Intrinsics.checkNotNullParameter(r2, "env");
        this.a = k.b(new VirtualSceneService$mVirtualSceneManager$2(r2));
        this.c = new VirtualSceneModuleData();
        com.yy.base.event.fw.b.b(this);
        this.d = new com.yy.framework.core.ui.dialog.frame.h(r2.getContext());
    }

    public static final /* synthetic */ VirtualSceneManager b(VirtualSceneService r0) {
        return r0.c();
    }

    private final VirtualSceneManager c() {
        return (VirtualSceneManager) this.a.getValue();
    }

    private final void d(String r14, Function1<? super Boolean, Unit> r15) {
        GameInfo r2 = ((i) ServiceManagerProxy.getService(i.class)).getGameInfoByGid(r14);
        if (r2 != null) goto L6;
        com.yy.base.logger.m.d("VirtualSceneService", "handleOpenVirtualScene game info is null", new Object[0]);
        ToastUtils.j(R.string.game_invalid);
        r15.invoke(Boolean.FALSE);
        return;
    L6:
        com.yy.base.logger.m.l("VirtualSceneService", "handleOpenVirtualScene game version: " + r2.getModulerVer() + ", compatVersion: " + r2.getMinCompatibleVer(), new Object[0]);
        boolean r6 = ((IGameService) ServiceManagerProxy.getService(IGameService.class)).lb(r2, true);
        StringBuilder r9 = new StringBuilder();
        r9.append("handleOpenVirtualScene isToOpenPkgValid: ");
        r9.append(r6);
        com.yy.base.logger.m.l("VirtualSceneService", r9.toString(), new Object[0]);
        if (r6 == false) goto L9;
    L8:
        int r16 = 0;
    L12:
        List<String> r3 = r2.getComDependGids();
        if (r3 == null) goto L28;
        Iterator<T> r4 = r3.iterator();
    L16:
        if (r4.hasNext() == false) goto L28;
        String r7 = (String) r4.next();
        GameInfo r10 = ((i) ServiceManagerProxy.getService(i.class)).getGameInfoByGid(r7);
        if (r10 == null) goto L19;
        boolean r11 = ((IGameService) ServiceManagerProxy.getService(IGameService.class)).lb(r10, true);
        com.yy.base.logger.m.l("VirtualSceneService", "handleOpenVirtualScene depend " + r7 + " game version: " + r10.getModulerVer() + ", compatVersion: " + r10.getMinCompatibleVer() + ", pkgValid: " + r11, new Object[0]);
        if (r11 == false) goto L24;
    L23:
        int r8 = 0;
    L27:
        r16 = r16 + r8;
        goto L16
    L24:
        Integer r12 = g.get(r7);
        if (r12 == null) goto L23;
        r8 = r12.intValue();
        goto L27
    L19:
        com.yy.base.logger.m.d("VirtualSceneService", "handleOpenVirtualScene depend " + r7 + " game info is null", new Object[0]);
        ToastUtils.j(R.string.game_invalid);
        r15.invoke(Boolean.FALSE);
        return;
    L28:
        boolean r0 = ((IDFMService) ServiceManagerProxy.getService(IDFMService.class)).kN(DFM.LIBIL2CPP);
        String r1 = u.e();
        Intrinsics.checkNotNullExpressionValue(r1, "getCpuArch()");
        boolean r5 = kotlin.text.h.U(r1, "64", false, 2, null);
        com.yy.base.logger.m.l("VirtualSceneService", "handleOpenVirtualScene hasCppInstalled: " + r0 + ", isSixFour: " + r5, new Object[0]);
        if (r0 == false) goto L31;
        int r13 = 0;
    L34:
        int r17 = r16 + r13;
        if (r17 != 0) goto L38;
        r15.invoke(Boolean.TRUE);
        return;
    L38:
        com.yy.base.logger.m.l("VirtualSceneService", "handleOpenVirtualScene totalSize: " + r17, new Object[0]);
        f0.e r18 = new f0.e();
        d0 r19 = d0.a;
        float r20 = (float) Segment.SHARE_MINIMUM;
        String r110 = String.format("%.2f", Arrays.copyOf(new Object[]{Float.valueOf((r17 / r20) / r20)}, 1));
        Intrinsics.checkNotNullExpressionValue(r110, "format(format, *args)");
        this.d.x(r18.e(x0.l(R.string.tips_3d_download_need_size, new Object[]{r110})).c(true).g(true).d(new b(r15)).a());
        return;
    L31:
        if (r5 == false) goto L33;
        r13 = 14554112;
        goto L34
    L33:
        r13 = 14349312;
        goto L34
    L9:
        Integer r111 = g.get(r14);
        if (r111 == null) goto L8;
        r16 = r111.intValue();
        goto L12
    }

    @Override // com.duowan.hiyo.virtualscene.base.d
    public void Ds(@NotNull String r2, @NotNull String r3, @NotNull String r4) {
        Intrinsics.checkNotNullParameter(r2, "sceneId");
        Intrinsics.checkNotNullParameter(r3, "sessionId");
        Intrinsics.checkNotNullParameter(r4, "cid");
        c().k(r2, r3, r4);
    }

    @Override // com.duowan.hiyo.virtualscene.base.d
    public void Gd(@NotNull String r2, @NotNull d r3) {
        Intrinsics.checkNotNullParameter(r2, "sessionId");
        Intrinsics.checkNotNullParameter(r3, "virtualSceneLife");
        c().l(r2, r3);
    }

    @Override // com.duowan.hiyo.virtualscene.base.d
    public void In(@NotNull String r2, int r3, @Nullable n r4) {
        Intrinsics.checkNotNullParameter(r2, "sessionId");
        c().j(r2, r3, r4);
    }

    @Override // com.duowan.hiyo.virtualscene.base.d
    public boolean QG(@NotNull String r13) {
        Intrinsics.checkNotNullParameter(r13, "sceneId");
        com.yy.appbase.unifyconfig.config.a r0 = UnifyConfig.INSTANCE.getConfigData(BssCode.VIRTUAL_ACTION_CONFIG);
        if ((r0 instanceof fd) == false) goto L45;
        fd r1 = (fd) r0;
        gd r2 = r1.a();
        if (r2 == null) goto L13;
        Map<String, b7> r3 = r2.g();
        if (r3 == null) goto L13;
        b7 r4 = r3.get(r13);
        if (r4 == null) goto L13;
        if (r4.f() == true) goto L13;
        boolean r5 = true;
    L14:
        if (r5 == false) goto L17;
        com.yy.base.logger.m.l("VirtualSceneService", r13 + " 直接关闭低端机型唇形数据", new Object[0]);
        return false;
    L17:
        gd r6 = r1.a();
        if (r6 == null) goto L32;
        Map<String, b7> r7 = r6.g();
        if (r7 == null) goto L32;
        b7 r8 = r7.get(r13);
        if (r8 == null) goto L32;
        List<String> r9 = r8.b();
        if (r9 == null) goto L32;
        Iterator<T> r10 = r9.iterator();
    L27:
        if (r10.hasNext() == false) goto L32;
        String r11 = (String) r10.next();
        Locale r12 = Locale.ENGLISH;
        Intrinsics.checkNotNullExpressionValue(r12, "ENGLISH");
        String r14 = r11.toLowerCase(r12);
        Intrinsics.checkNotNullExpressionValue(r14, "this as java.lang.String).toLowerCase(locale)");
        String r15 = Build.MODEL;
        Intrinsics.checkNotNullExpressionValue(r15, "MODEL");
        Intrinsics.checkNotNullExpressionValue(r12, "ENGLISH");
        String r16 = r15.toLowerCase(r12);
        Intrinsics.checkNotNullExpressionValue(r16, "this as java.lang.String).toLowerCase(locale)");
        if (Intrinsics.c(r14, r16) == false) goto L27;
        com.yy.base.logger.m.l("VirtualSceneService", r13 + " 命中机型 model:" + r15 + ",关闭唇形数据", new Object[0]);
        return false;
    L32:
        int r17 = com.yy.base.utils.xml.a.c();
        gd r18 = r1.a();
        if (r18 == null) goto L39;
        Map<String, b7> r19 = r18.g();
        if (r19 == null) goto L39;
        b7 r20 = r19.get(r13);
        if (r20 == null) goto L39;
        int r21 = r20.a();
    L40:
        if (r17 >= r21) goto L43;
        com.yy.base.logger.m.l("VirtualSceneService", r13 + " 低内存 totalMemory:" + r17 + ",关闭唇形数据", new Object[0]);
        return false;
    L43:
        com.yy.base.logger.m.l("VirtualSceneService", r13 + " 没有命中机型 model:" + Build.MODEL + ",打开唇形数据", new Object[0]);
        return true;
    L39:
        r21 = 0;
    L13:
        r5 = false;
        goto L14
    L45:
        com.yy.base.logger.m.l("VirtualSceneService", r13 + " 没有拉到低端配置,默认关闭唇形数据", new Object[0]);
        return false;
    }

    @Override // com.duowan.hiyo.virtualscene.base.d
    public boolean SM() {
        return VirtualDFMChecker.a.g();
    }

    @Override // com.duowan.hiyo.virtualscene.base.d
    public void U7(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "sessionId");
        com.duowan.hiyo.virtualscene.base.b r3 = c().c(r2);
        if (r3 == null) goto L8;
        c r4 = r3.i();
        if (r4 == null) goto L9;
        r4.onBackKeyPressed();
        return;
    L9:
        return;
    }

    @Override // com.duowan.hiyo.virtualscene.base.d
    public void Zn(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "sessionId");
        com.duowan.hiyo.virtualscene.base.b r3 = c().c(r2);
        if (r3 == null) goto L8;
        c r4 = r3.i();
        if (r4 == null) goto L9;
        r4.h();
        return;
    L9:
        return;
    }

    @Override // com.duowan.hiyo.virtualscene.base.d
    @NotNull
    public VirtualSceneModuleData a() {
        return this.c;
    }

    public final void e(boolean r1) {
        this.b = r1;
    }

    public void f(@NotNull String r2, @NotNull t r3) {
        Intrinsics.checkNotNullParameter(r2, "sessionId");
        Intrinsics.checkNotNullParameter(r3, "bridge");
        c().o(r2, r3);
    }

    /*  JADX ERROR: ConcurrentModificationException in pass: ConstructorVisitor
        java.util.ConcurrentModificationException
        	at java.base/java.util.ArrayList$Itr.checkForComodification(Unknown Source)
        	at java.base/java.util.ArrayList$Itr.next(Unknown Source)
        	at jadx.core.dex.visitors.ConstructorVisitor.insertPhiInsn(ConstructorVisitor.java:139)
        	at jadx.core.dex.visitors.ConstructorVisitor.processInvoke(ConstructorVisitor.java:91)
        	at jadx.core.dex.visitors.ConstructorVisitor.replaceInvoke(ConstructorVisitor.java:56)
        	at jadx.core.dex.visitors.ConstructorVisitor.visit(ConstructorVisitor.java:42)
        */
    @Override // com.duowan.hiyo.virtualscene.base.d
    public boolean hm(
    /*  JADX ERROR: ConcurrentModificationException in pass: ConstructorVisitor
        java.util.ConcurrentModificationException
        	at java.base/java.util.ArrayList$Itr.checkForComodification(Unknown Source)
        	at java.base/java.util.ArrayList$Itr.next(Unknown Source)
        	at jadx.core.dex.visitors.ConstructorVisitor.insertPhiInsn(ConstructorVisitor.java:139)
        	at jadx.core.dex.visitors.ConstructorVisitor.processInvoke(ConstructorVisitor.java:91)
        	at jadx.core.dex.visitors.ConstructorVisitor.replaceInvoke(ConstructorVisitor.java:56)
        */
    /*  JADX ERROR: Method generation error
        jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r8v0 ??
        	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
        	at jadx.core.codegen.MethodGen.addMethodArguments(MethodGen.java:215)
        	at jadx.core.codegen.MethodGen.addDefinition(MethodGen.java:150)
        	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:415)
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

    @Override // com.duowan.hiyo.virtualscene.base.d
    public boolean iI(@NotNull String r11) {
        Intrinsics.checkNotNullParameter(r11, "sceneId");
        com.yy.appbase.unifyconfig.config.a r12 = UnifyConfig.INSTANCE.getConfigData(BssCode.VIRTUAL_ACTION_CONFIG);
        if ((r12 instanceof fd) == false) goto L38;
        fd r13 = (fd) r12;
        gd r0 = r13.a();
        if (r0 != null) goto L7;
    L9:
        boolean r1 = false;
    L10:
        if (r1 == true) goto L12;
        return false;
    L12:
        gd r2 = r13.a();
        if (r2 == null) goto L15;
        int r3 = r2.l();
    L17:
        if (r3 != (-1)) goto L23;
        if (l.I() == false) goto L23;
        com.yy.base.logger.m.l("VirtualSceneService", "命中超低端机 level:" + r3 + ",不使用节奏", new Object[0]);
        return false;
    L23:
        if (com.yy.base.g.e > r3) goto L26;
        com.yy.base.logger.m.l("VirtualSceneService", "命中手机等级 level:" + r3 + ",不使用节奏", new Object[0]);
        return false;
    L26:
        gd r14 = r13.a();
        if (r14 == null) goto L37;
        List<String> r15 = r14.n();
        if (r15 == null) goto L37;
        Iterator<T> r16 = r15.iterator();
    L32:
        if (r16.hasNext() == false) goto L37;
        String r4 = (String) r16.next();
        Locale r5 = Locale.ENGLISH;
        Intrinsics.checkNotNullExpressionValue(r5, "ENGLISH");
        String r6 = r4.toLowerCase(r5);
        Intrinsics.checkNotNullExpressionValue(r6, "this as java.lang.String).toLowerCase(locale)");
        String r8 = Build.MODEL;
        Intrinsics.checkNotNullExpressionValue(r8, "MODEL");
        Intrinsics.checkNotNullExpressionValue(r5, "ENGLISH");
        String r7 = r8.toLowerCase(r5);
        Intrinsics.checkNotNullExpressionValue(r7, "this as java.lang.String).toLowerCase(locale)");
        if (Intrinsics.c(r6, r7) == false) goto L32;
        com.yy.base.logger.m.l("VirtualSceneService", "命中机型 model:" + r8 + ",不使用节奏", new Object[0]);
        return false;
    L37:
        return true;
    L15:
        r3 = 0;
        goto L17
    L7:
        if (r0.b() != true) goto L9;
        r1 = true;
        goto L10
    L38:
        return false;
    }

    @FWEventAnnotation(name = FWEventActionKey.FWAction_On_ChannelAgreementDialogExitClick, thread = 1)
    public final void onChannelAgreementDialogExit(@NotNull com.yy.base.event.core.d r2) {
        Intrinsics.checkNotNullParameter(r2, "event");
        this.d.a();
    }

    @Override // com.duowan.hiyo.virtualscene.base.d
    public boolean ot(@NotNull String r13) {
        Intrinsics.checkNotNullParameter(r13, "sceneId");
        com.yy.appbase.unifyconfig.config.a r0 = UnifyConfig.INSTANCE.getConfigData(BssCode.VIRTUAL_ACTION_CONFIG);
        if ((r0 instanceof fd) == false) goto L58;
        fd r1 = (fd) r0;
        gd r2 = r1.a();
        if (r2 != null) goto L7;
    L9:
        boolean r3 = false;
    L10:
        if (r3 == true) goto L12;
        return false;
    L12:
        gd r4 = r1.a();
        if (r4 == null) goto L19;
        Map<String, b7> r5 = r4.g();
        if (r5 == null) goto L19;
        b7 r6 = r5.get(r13);
        if (r6 == null) goto L19;
        int r7 = r6.c();
    L21:
        if (r7 != (-1)) goto L27;
        if (l.I() == false) goto L27;
        com.yy.base.logger.m.l("VirtualSceneService", r13 + " 命中超低端机 level:" + r7 + ",降低唇形数据", new Object[0]);
        return false;
    L27:
        if (com.yy.base.g.e > r7) goto L30;
        com.yy.base.logger.m.l("VirtualSceneService", r13 + " 命中手机等级 level:" + r7 + ",降低唇形数据", new Object[0]);
        return false;
    L30:
        gd r8 = r1.a();
        if (r8 == null) goto L45;
        Map<String, b7> r9 = r8.g();
        if (r9 == null) goto L45;
        b7 r10 = r9.get(r13);
        if (r10 == null) goto L45;
        List<String> r11 = r10.e();
        if (r11 == null) goto L45;
        Iterator<T> r12 = r11.iterator();
    L40:
        if (r12.hasNext() == false) goto L45;
        String r14 = (String) r12.next();
        Locale r15 = Locale.ENGLISH;
        Intrinsics.checkNotNullExpressionValue(r15, "ENGLISH");
        String r16 = r14.toLowerCase(r15);
        Intrinsics.checkNotNullExpressionValue(r16, "this as java.lang.String).toLowerCase(locale)");
        String r17 = Build.MODEL;
        Intrinsics.checkNotNullExpressionValue(r17, "MODEL");
        Intrinsics.checkNotNullExpressionValue(r15, "ENGLISH");
        String r18 = r17.toLowerCase(r15);
        Intrinsics.checkNotNullExpressionValue(r18, "this as java.lang.String).toLowerCase(locale)");
        if (Intrinsics.c(r16, r18) == false) goto L40;
        com.yy.base.logger.m.l("VirtualSceneService", r13 + " 命中机型 model:" + r17 + ",降低唇形数据", new Object[0]);
        return false;
    L45:
        int r19 = com.yy.base.utils.xml.a.c();
        gd r20 = r1.a();
        if (r20 == null) goto L52;
        Map<String, b7> r21 = r20.g();
        if (r21 == null) goto L52;
        b7 r22 = r21.get(r13);
        if (r22 == null) goto L52;
        int r23 = r22.d();
    L53:
        if (r19 >= r23) goto L56;
        com.yy.base.logger.m.l("VirtualSceneService", r13 + " 低内存 totalMemory:" + r19 + ",降低唇形数据", new Object[0]);
        return false;
    L56:
        com.yy.base.logger.m.l("VirtualSceneService", r13 + " 正常唇形数据", new Object[0]);
        return true;
    L52:
        r23 = 2048;
    L19:
        r7 = 0;
        goto L21
    L7:
        if (r2.a() != true) goto L9;
        r3 = true;
        goto L10
    L58:
        com.yy.base.logger.m.l("VirtualSceneService", r13 + " 没有拉到配置 默认不开启唇形", new Object[0]);
        return false;
    }

    @Override // com.duowan.hiyo.virtualscene.base.d
    @Nullable
    public p qc(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "sceneId");
        return c().g(r2);
    }

    @Override // com.duowan.hiyo.virtualscene.base.d
    public void uL(@NotNull String r2, @NotNull d r3) {
        Intrinsics.checkNotNullParameter(r2, "sessionId");
        Intrinsics.checkNotNullParameter(r3, "virtualSceneLife");
        c().p(r2, r3);
    }

    @Override // com.duowan.hiyo.virtualscene.base.d
    public void wk(@NotNull final com.duowan.hiyo.virtualscene.base.bean.b r4, @Nullable final com.duowan.hiyo.virtualscene.base.a r5, @Nullable final t r6) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.MessageBody.PARAM);
        com.yy.base.logger.m.l("VirtualSceneService", "joinVirtualScene param: " + r4, new Object[0]);
        d(r4.d(), new VirtualSceneService$joinVirtualScene$1(r5, r4, this, r6));
    }

    @Override // com.duowan.hiyo.virtualscene.base.d
    public void yB(@NotNull String r2, @NotNull AppNotifyGameDefine r3) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.MessageBody.PARAM);
        Intrinsics.checkNotNullParameter(r3, "baseGameNotify");
        c().n(r2, r3);
    }

    @Override // com.duowan.hiyo.virtualscene.base.d
    public boolean zv(@NotNull String r6) {
        Intrinsics.checkNotNullParameter(r6, "sceneId");
        com.yy.appbase.unifyconfig.config.a r0 = UnifyConfig.INSTANCE.getConfigData(BssCode.VIRTUAL_ACTION_CONFIG);
        if ((r0 instanceof fd) == false) goto L24;
        fd r1 = (fd) r0;
        gd r2 = r1.a();
        if (r2 != null) goto L7;
    L9:
        boolean r3 = false;
    L10:
        if (r3 == false) goto L13;
        com.yy.base.logger.m.l("SpaceSound", "总开关关闭", new Object[0]);
        return false;
    L13:
        gd r4 = r1.a();
        if (r4 == null) goto L24;
        List<String> r5 = r4.o();
        if (r5 == null) goto L24;
        Iterator<T> r7 = r5.iterator();
    L19:
        if (r7.hasNext() == false) goto L24;
        if (Intrinsics.c((String) r7.next(), r6) == false) goto L19;
        com.yy.base.logger.m.l("SpaceSound", "场景:" + r6 + "支持空间音效", new Object[0]);
        return true;
    L7:
        if (r2.c() == true) goto L9;
        r3 = true;
    L24:
        com.yy.base.logger.m.l("SpaceSound", "没有配置场景:" + r6 + " 或者没有拉到配置", new Object[0]);
        return false;
    }
}
