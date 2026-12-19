package com.duowan.hiyo.virtualscene.dfm;

import android.os.Message;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.unifyconfig.config.AabDfmConfig;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.event.kvo.e;
import com.yy.base.taskexecutor.u;
import com.yy.framework.core.k;
import com.yy.framework.core.m;
import com.yy.framework.core.ui.AbstractWindow;
import com.yy.hiyo.aab.DFM;
import com.yy.hiyo.aab.DFMInfo;
import com.yy.hiyo.aab.IDFMService;
import kotlin.Unit;
import kotlin.j;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@SourceDebugExtension
public final class VirtualDFMLoadingController extends k {

    @NotNull
    public static final a i = null;

    @Nullable
    private VirtualDFMLoadingWindow a;

    @Nullable
    private com.duowan.hiyo.virtualscene.dfm.a b;
    private boolean c;
    private boolean d;

    @NotNull
    private final j f;
    private boolean g;

    @Nullable
    private com.duowan.hiyo.virtualscene.dfm.a h;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        i = new a(null);
    }

    public VirtualDFMLoadingController(@NotNull m r2) {
        Intrinsics.checkNotNullParameter(r2, "env");
        super(r2);
        this.f = kotlin.k.b(new VirtualDFMLoadingController$kvoBinder$2(this));
    }

    public static /* synthetic */ void BO(VirtualDFMLoadingController r0, boolean r1, int r2, Object r3) {
        if ((r2 & 1) == 0) goto L5;
        r1 = false;
    L5:
        r0.AO(r1);
    }

    public static /* synthetic */ void tO(VirtualDFMLoadingController r0) {
        yO(r0);
    }

    private final void uO(DFMInfo r6) {
        if (r6.getDfm() != DFM.LIBIL2CPP) goto L6;
        com.yy.hiyo.aab.a.c("VirtualDFMLoadingController", "onDFMStatusChanged: cpp installed", new Object[0]);
        this.c = true;
    L6:
        if (this.c == false) goto L21;
        com.yy.hiyo.aab.a.c("VirtualDFMLoadingController", "onDFMStatusChanged: all installed", new Object[0]);
        if (this.g == true) goto L14;
        com.duowan.hiyo.virtualscene.dfm.a r7 = this.b;
        if (r7 == null) goto L14;
        Function1<Integer, Unit> r8 = r7.a();
        if (r8 == null) goto L14;
        r8.invoke(1);
    L14:
        com.duowan.hiyo.virtualscene.dfm.a r9 = this.h;
        if (r9 == null) goto L19;
        Function1<Integer, Unit> r10 = r9.a();
        if (r10 == null) goto L19;
        r10.invoke(1);
    L19:
        vO();
        this.h = null;
        return;
    }

    private final void vO() {
        VirtualDFMLoadingWindow r0 = this.a;
        if (r0 == null) goto L6;
        this.mWindowMgr.p(false, r0);
        return;
    }

    private final com.yy.base.event.kvo.helper.a wO() {
        return (com.yy.base.event.kvo.helper.a) this.f.getValue();
    }

    private static final void yO(VirtualDFMLoadingController r3) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        BO(r3, false, 1, null);
    }

    public final void AO(boolean r3) {
        if (r3 == false) goto L4;
        int r4 = 3;
    L5:
        ((IDFMService) ServiceManagerProxy.getService(IDFMService.class)).SN(DFM.LIBIL2CPP, r4);
        return;
    L4:
        r4 = 1;
        goto L5
    }

    @Override // com.yy.framework.core.b
    public void handleMessage(@Nullable Message r8) {
        if (r8 != null) goto L5;
    L7:
        boolean r2 = false;
    L8:
        if (r2 == false) goto L28;
        Object r9 = r8.obj;
        if ((r9 instanceof com.duowan.hiyo.virtualscene.dfm.a) == false) goto L12;
        com.duowan.hiyo.virtualscene.dfm.a r10 = (com.duowan.hiyo.virtualscene.dfm.a) r9;
    L13:
        if (r10 == null) goto L17;
        com.duowan.hiyo.virtualscene.base.bean.b r3 = r10.b();
        if (r3 == null) goto L17;
        String r4 = r3.g();
    L18:
        boolean r5 = Intrinsics.c(r4, "soloshow");
        if (this.d == true) goto L21;
    L23:
        this.d = r5;
        this.b = r10;
        IDFMService r11 = (IDFMService) ServiceManagerProxy.getService(IDFMService.class);
        DFM r6 = DFM.LIBIL2CPP;
        DFMInfo r12 = r11.Yl(r6);
        wO().e(r6.getModuleName(), r12);
        com.yy.hiyo.aab.a.c("VirtualDFMLoadingController", "handleMessage: isSoloshow = " + this.d + ", isCppInstalled = " + r12.isComplete(), new Object[0]);
        if (AabDfmConfig.a.a() == false) goto L26;
        u.V(500, new c(this));
        return;
    L26:
        BO(this, false, 1, null);
        return;
    L21:
        if (this.b == null) goto L23;
        com.yy.hiyo.aab.a.c("VirtualDFMLoadingController", "handleMessage: soloshow is running, record this callback", new Object[0]);
        this.h = this.b;
    L17:
        r4 = null;
        goto L18
    L12:
        r10 = null;
        goto L13
    L28:
        return;
    L5:
        if (r8.what != com.yy.appbase.a.a0) goto L7;
        r2 = true;
        goto L8
    }

    @KvoMethodAnnotation(name = "kvo_dfm_curSize", sourceClass = DFMInfo.class, thread = 1)
    public final void onDFMProcessChanged(@NotNull com.yy.base.event.kvo.b r10) {
        Intrinsics.checkNotNullParameter(r10, "event");
        e r11 = r10.t();
        Intrinsics.f(r11, "null cannot be cast to non-null type com.yy.hiyo.aab.DFMInfo");
        DFMInfo r12 = (DFMInfo) r11;
        if (r12.getDfm() == DFM.LIBIL2CPP) goto L6;
        return;
    L6:
        if (r12.getCurSize() > 0) goto L8;
        return;
    L8:
        com.yy.hiyo.aab.a.c("VirtualDFMLoadingController", "onDFMProcessChanged: " + r12.getDfm() + " downloading, curSize = " + r12.getCurSize() + ", totalSize = " + r12.getTotalSize(), new Object[0]);
        VirtualDFMLoadingWindow r3 = this.a;
        if (r3 == null) goto L12;
        VirtualDFMLoadingWindow.Ac(r3, r12.getDfm(), (int) r12.getCurSize(), false, 4, null);
        return;
    }

    @KvoMethodAnnotation(name = "kvo_dfm_state", priority = 0, sourceClass = DFMInfo.class, thread = 1)
    public final void onDFMStatusChanged(@NotNull com.yy.base.event.kvo.b r3) {
        Intrinsics.checkNotNullParameter(r3, "event");
        e r4 = r3.t();
        Intrinsics.f(r4, "null cannot be cast to non-null type com.yy.hiyo.aab.DFMInfo");
        DFMInfo r5 = (DFMInfo) r4;
        if (r5.getDfm() == DFM.LIBIL2CPP) goto L6;
        return;
    L6:
        if (r5.isComplete() == false) goto L9;
        uO(r5);
        return;
    L9:
        if (r5.getState() == DFMInfo.State.Fail) goto L11;
        return;
    L11:
        if (this.d == false) goto L17;
        com.duowan.hiyo.virtualscene.dfm.a r6 = this.b;
        if (r6 == null) goto L29;
        Function1<Integer, Unit> r7 = r6.a();
        if (r7 == null) goto L30;
        r7.invoke(2);
        return;
    L30:
        return;
    L29:
        return;
    L17:
        VirtualDFMLoadingWindow r8 = this.a;
        if (r8 == null) goto L20;
        r8.wc();
    L20:
        com.duowan.hiyo.virtualscene.dfm.a r9 = this.h;
        if (r9 == null) goto L25;
        Function1<Integer, Unit> r10 = r9.a();
        if (r10 == null) goto L25;
        r10.invoke(2);
    L25:
        this.h = null;
    }

    @Override // com.yy.framework.core.b
    protected boolean onWindowBackKeyEvent() {
        zO();
        return super.onWindowBackKeyEvent();
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowDetach(@Nullable AbstractWindow r2) {
        super.onWindowDetach(r2);
        if (Intrinsics.c(r2, this.a) == false) goto L6;
        this.a = null;
        wO().a();
        return;
    }

    @Nullable
    public final com.duowan.hiyo.virtualscene.base.bean.b xO() {
        com.duowan.hiyo.virtualscene.dfm.a r0 = this.b;
        if (r0 != null) goto L7;
        return null;
    L7:
        return r0.b();
    }

    public final void zO() {
        vO();
        this.g = true;
        com.duowan.hiyo.virtualscene.dfm.a r0 = this.b;
        if (r0 == null) goto L8;
        Function1<Integer, Unit> r1 = r0.a();
        if (r1 == null) goto L9;
        r1.invoke(3);
        return;
    L9:
        return;
    }
}
