package com.yy.hiyo.search.dfm;

import android.content.Context;
import android.os.Message;
import com.yy.appbase.service.ServiceManagerProxy;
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
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.e0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class SearchAabLoadingController extends k {

    @Nullable
    private AabLoadingWindow a;

    @Nullable
    private Function1<? super Integer, Unit> b;

    @NotNull
    private final j c;

    public SearchAabLoadingController(@NotNull m r2) {
        Intrinsics.checkNotNullParameter(r2, "env");
        super(r2);
        this.c = kotlin.k.b(new SearchAabLoadingController$kvoBinder$2(this));
    }

    private final void i9() {
        if (this.a == null) goto L5;
        return;
    L5:
        IDFMService r0 = (IDFMService) ServiceManagerProxy.getService(IDFMService.class);
        DFM r1 = DFM.SEARCH;
        DFMInfo r2 = r0.SN(r1, 1);
        yO().e(r1.getModuleName(), r2);
        Context r3 = this.mContext;
        Intrinsics.checkNotNullExpressionValue(r3, "mContext");
        AabLoadingWindow r4 = new AabLoadingWindow(r3, this);
        this.a = r4;
        this.mWindowMgr.r(r4, true);
    }

    public static /* synthetic */ void tO(SearchAabLoadingController r0) {
        xO(r0);
    }

    public static /* synthetic */ void uO(SearchAabLoadingController r0) {
        zO(r0);
    }

    private final void vO() {
        DFMInfo r0 = ((IDFMService) ServiceManagerProxy.getService(IDFMService.class)).Yl(DFM.SEARCH);
        if (r0.isComplete() == false) goto L6;
        wO();
        return;
    L6:
        if (r0.getState() != DFMInfo.State.Fail) goto L8;
    L9:
        AabLoadingWindow r1 = this.a;
        if (r1 == null) goto L15;
        r1.Cc();
        return;
    L15:
        return;
    L8:
        if (r0.getState() == DFMInfo.State.LOAD_MODULE_FAIL) goto L9;
    }

    private final void wO() {
        Function1<? super Integer, Unit> r0 = this.b;
        if (r0 == null) goto L5;
        r0.invoke(1);
    L5:
        u.X(new d(this), 500);
    }

    private static final void xO(SearchAabLoadingController r2) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        AabLoadingWindow r0 = r2.a;
        if (r0 == null) goto L6;
        r2.mWindowMgr.p(false, r0);
        return;
    }

    private final com.yy.base.event.kvo.helper.a yO() {
        return (com.yy.base.event.kvo.helper.a) this.c.getValue();
    }

    private static final void zO(SearchAabLoadingController r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.vO();
    }

    public final void f() {
        AabLoadingWindow r0 = this.a;
        if (r0 == null) goto L5;
        this.mWindowMgr.p(true, r0);
    L5:
        Function1<? super Integer, Unit> r1 = this.b;
        if (r1 == null) goto L9;
        r1.invoke(10);
        return;
    }

    @Override // com.yy.framework.core.b
    public void handleMessage(@Nullable Message r5) {
        boolean r1 = false;
        if (r5 != null) goto L5;
    L7:
        if (r1 == false) goto L14;
        Object r6 = r5.obj;
        if (e0.m(r6, 1) == false) goto L11;
        Function1<? super Integer, Unit> r7 = (Function1) r6;
    L12:
        this.b = r7;
        i9();
        return;
    L11:
        r7 = null;
        goto L12
    L14:
        return;
    L5:
        if (r5.what != com.yy.appbase.a.Z) goto L7;
        r1 = true;
        goto L7
    }

    @KvoMethodAnnotation(name = "kvo_dfm_state", priority = 0, sourceClass = DFMInfo.class, thread = 1)
    public final void onAabDfStatusChanged(@NotNull com.yy.base.event.kvo.b r3) {
        Intrinsics.checkNotNullParameter(r3, "event");
        e r4 = r3.t();
        Intrinsics.f(r4, "null cannot be cast to non-null type com.yy.hiyo.aab.DFMInfo");
        com.yy.base.logger.m.l("DFM", "kvo_dfm_state  search loading onDFMStatusChanged info: " + ((DFMInfo) r4), new Object[0]);
        u.V(200, new c(this));
    }

    @Override // com.yy.framework.core.b
    protected boolean onWindowBackKeyEvent() {
        f();
        return super.onWindowBackKeyEvent();
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowDetach(@Nullable AbstractWindow r2) {
        super.onWindowDetach(r2);
        if (Intrinsics.c(r2, this.a) == false) goto L6;
        this.a = null;
        return;
    }
}
