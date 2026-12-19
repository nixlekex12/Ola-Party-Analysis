package com.duowan.hiyo.virtualscene.dfm;

import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.logger.m;
import com.yy.base.utils.u;
import com.yy.framework.core.ui.DefaultWindow;
import com.yy.hiyo.aab.DFM;
import com.yy.hiyo.aab.DFMInfo;
import com.yy.hiyo.aab.IDFMService;
import kotlin.j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.h;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
@SourceDebugExtension
public final class VirtualDFMLoadingWindow extends DefaultWindow implements com.yy.appbase.room.b {

    @NotNull
    public static final a f = null;

    @NotNull
    private final VirtualDFMLoadingController a;

    @NotNull
    private final j b;
    private int c;
    private boolean d;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        f = new a(null);
    }

    public static /* synthetic */ void Ac(VirtualDFMLoadingWindow r0, DFM r1, int r2, boolean r3, int r4, Object r5) {
        if ((r4 & 4) == 0) goto L5;
        r3 = false;
    L5:
        r0.xc(r1, r2, r3);
    }

    private final int getDfmTotalSize() {
        DFMInfo r0 = ((IDFMService) ServiceManagerProxy.getService(IDFMService.class)).Yl(DFM.LIBIL2CPP);
        String r1 = u.e();
        Intrinsics.checkNotNullExpressionValue(r1, "getCpuArch()");
        if (h.U(r1, "64", false, 2, null) == false) goto L5;
        int r2 = 14554112;
    L7:
        if (r0.isComplete() == false) goto L9;
        return 0;
    L9:
        return 0 + r2;
    L5:
        r2 = 14349312;
        goto L7
    }

    private final com.duowan.hiyo.virtualscene.base.bean.b getStartParam() {
        return (com.duowan.hiyo.virtualscene.base.bean.b) this.b.getValue();
    }

    public static final /* synthetic */ VirtualDFMLoadingController uc(VirtualDFMLoadingWindow r0) {
        return r0.a;
    }

    @Override // com.yy.framework.core.ui.r, com.yy.framework.core.ui.AbstractWindow
    public boolean isTranslucentBar() {
        return true;
    }

    @Override // com.yy.appbase.room.b
    public /* synthetic */ boolean s7() {
        return com.yy.appbase.room.a.a(this);
    }

    public final void wc() {
        throw null;
    }

    public final void xc(@NotNull DFM r3, int r4, boolean r5) {
        Intrinsics.checkNotNullParameter(r3, "dfm");
        if (this.d == true) goto L5;
        return;
    L5:
        m.l("VirtualDFMLoadingWindow", "updateDownloadProgress: dfm = " + r3 + ", progress = " + r4, new Object[0]);
        if (r3 != DFM.LIBIL2CPP) goto L9;
        this.c = r4;
    L9:
        throw null;
    }
}
