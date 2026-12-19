package com.duowan.hiyo.dress.innner.business.preview;

import android.os.Message;
import com.duowan.hiyo.soloshow.base.SoloShowEntrance;
import com.duowan.hiyo.soloshow.base.SoloShowType;
import com.duowan.hiyo.soloshow.base.e;
import com.duowan.hiyo.soloshow.base.g;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.framework.core.d;
import com.yy.framework.core.l;
import com.yy.framework.core.m;
import com.yy.framework.core.ui.AbstractWindow;
import com.yy.yylite.commonbase.hiido.i;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@SourceDebugExtension
public final class b extends l {

    @NotNull
    private final String a;

    @Nullable
    private DressPreviewWindow b;

    public b(@NotNull m r2) {
        Intrinsics.checkNotNullParameter(r2, "env");
        super(r2);
        this.a = "DressPreviewController";
    }

    public static /* synthetic */ void tO(long r0) {
        vO(r0);
    }

    public static final /* synthetic */ void uO(b r0, boolean r1) {
        r0.wO(r1);
    }

    private static final void vO(long r5) {
        com.yy.yylite.commonbase.hiido.a r0 = com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "space_ride_click");
        if (r5 != 0) goto L5;
        String r2 = "0";
    L6:
        i.O(r0.p("if_soloshow", r2).p("soloshow_page_source", "1").p("other_uid", com.yy.appbase.account.b.n() + "").p("subject_object", "1").p("soloshow_id", String.valueOf(r5)));
        return;
    L5:
        r2 = "1";
        goto L6
    }

    private final void wO(boolean r3) {
        DressPreviewWindow r0 = this.b;
        if (r0 == null) goto L6;
        this.mWindowMgr.p(r3, r0);
        return;
    }

    @Override // com.yy.framework.core.b
    public void handleMessage(@Nullable Message r7) {
        super.handleMessage(r7);
        boolean r2 = false;
        if (r7 != null) goto L5;
    L7:
        if (r2 == false) goto L15;
        Object r8 = r7.obj;
        if ((r8 instanceof com.yy.appbase.dress.a) == false) goto L11;
        com.yy.appbase.dress.a r9 = (com.yy.appbase.dress.a) r8;
    L12:
        if (r9 == null) goto L16;
        g r3 = new g(SoloShowType.OpenFashionShow, r9.b(), "DressPreviewController");
        HashMap r10 = new HashMap();
        r10.put("source", 2);
        r3.w(r10);
        r3.x(true);
        r3.s(SoloShowEntrance.ProfilePage);
        ((e) ServiceManagerProxy.getService(e.class)).Rm(r3);
        ((e) ServiceManagerProxy.getService(e.class)).UN(com.yy.appbase.account.b.n(), new a());
        return;
    L16:
        return;
    L11:
        r9 = null;
        goto L12
    L15:
        return;
    L5:
        if (r7.what != d.OPEN_DRESS_PREVIEW_WINDOW) goto L7;
        r2 = true;
        goto L7
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowDetach(@Nullable AbstractWindow r1) {
        super.onWindowDetach(r1);
        this.b = null;
    }
}
