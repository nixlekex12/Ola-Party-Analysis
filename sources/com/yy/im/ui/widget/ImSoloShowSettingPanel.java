package com.yy.im.ui.widget;

import android.os.Bundle;
import android.os.Message;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.data.FriendSymbolInfo;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.g0;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.dialog.frame.f;
import com.yy.framework.core.v;
import com.yy.hiyo.report.base.ReportOpenEvent;
import com.yy.hiyo.report.base.h;
import com.yy.im.chatim.IMContext;
import com.yy.weight.span.ChainSpan;
import com.yy.weight.span.IChainSpan;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.r;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class ImSoloShowSettingPanel {

    @NotNull
    private final UserInfoKS a;

    @NotNull
    private final IMContext b;

    public ImSoloShowSettingPanel(@NotNull UserInfoKS r2, @NotNull IMContext r3) {
        Intrinsics.checkNotNullParameter(r2, "userInfoKS");
        Intrinsics.checkNotNullParameter(r3, "mvpContext");
        this.a = r2;
        this.b = r3;
    }

    public static /* synthetic */ void a(ImSoloShowSettingPanel r0) {
        f(r0);
    }

    public static final /* synthetic */ void b(ImSoloShowSettingPanel r0) {
        r0.g();
    }

    public static final /* synthetic */ void c(ImSoloShowSettingPanel r0) {
        r0.k();
    }

    public static final /* synthetic */ void d(ImSoloShowSettingPanel r0) {
        r0.l();
    }

    private final void e(final List<com.yy.framework.core.ui.dialog.popmenu.a> r7, final Function0<Unit> r8) {
        FriendSymbolInfo r1 = ((com.yy.hiyo.relation.base.symbol.c) ServiceManagerProxy.getService(com.yy.hiyo.relation.base.symbol.c.class)).I6(this.a.uid);
        boolean r2 = ((com.yy.hiyo.relation.base.a) ServiceManagerProxy.getService(com.yy.hiyo.relation.base.a.class)).zE(this.a.uid).isFriend();
        if (r1.getHasShowPermit() == false) goto L12;
        if (r2 == false) goto L12;
        final com.yy.framework.core.ui.dialog.popmenu.a r3 = new com.yy.framework.core.ui.dialog.popmenu.a(x0.k(R.string.tip_im_setting_friend_symbol), 4, new a(this));
        boolean r5 = true;
        IChainSpan r4 = ChainSpan.b.c(ChainSpan.h, null, 1, null).append(x0.k(R.string.tip_im_setting_friend_symbol)).append(": ");
        String r0 = ((com.yy.hiyo.relation.base.symbol.c) ServiceManagerProxy.getService(com.yy.hiyo.relation.base.symbol.c.class)).I6(this.a.uid).getSymbolIcon();
        if (r0.length() > 0) goto L9;
        r5 = false;
    L9:
        if (r5 == false) goto L11;
        r4.r(r0, CommonExtensionsKt.d(18).intValue(), CommonExtensionsKt.d(18).intValue());
    L11:
        r4.h(new ImSoloShowSettingPanel$addSymbolBtn$2(r3, r7, r8));
        return;
    L12:
        r8.invoke();
    }

    private static final void f(ImSoloShowSettingPanel r3) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        ((com.yy.hiyo.relation.base.symbol.c) ServiceManagerProxy.getService(com.yy.hiyo.relation.base.symbol.c.class)).rO(r3.a.uid);
    }

    private final void g() {
        ((com.yy.hiyo.relation.base.a) ServiceManagerProxy.getService(com.yy.hiyo.relation.base.a.class)).l3(this.a.uid, new ImSoloShowSettingPanel$blackClick$1(this), new ImSoloShowSettingPanel$blackClick$2(this));
    }

    private final void h(Function1<? super f, Unit> r3) {
        ArrayList r0 = new ArrayList();
        e(r0, new ImSoloShowSettingPanel$getDialog$1(this, r0, r3));
    }

    private final void k() {
        ((com.yy.hiyo.relation.base.a) ServiceManagerProxy.getService(com.yy.hiyo.relation.base.a.class)).Gf(this.a.uid, ImSoloShowSettingPanel$onUnblockClick$1.INSTANCE, ImSoloShowSettingPanel$onUnblockClick$2.INSTANCE);
    }

    private final void l() {
        List<String> r0 = ((g0) ServiceManagerProxy.getService(g0.class)).u3(this.a.uid).album;
        if (r0 != null) goto L6;
        r0 = r.m();
    L6:
        if (r0.isEmpty() == true) goto L9;
        r0 = r.P(r0);
    L9:
        UserInfoKS r2 = this.a;
        ReportOpenEvent r1 = new ReportOpenEvent(r2.nick, r0, r2);
        LinkedHashMap r3 = new LinkedHashMap();
        r3.put("message_match_type", String.valueOf(this.b.Q().m()));
        r3.put("source", "1");
        r1.reportExtraMap = r3;
        Bundle r4 = new Bundle();
        Message r5 = Message.obtain();
        r5.what = h.b;
        r4.putSerializable(RemoteMessageConst.DATA, r1);
        r5.setData(r4);
        v.r().v(r5);
        this.b.r().eg();
    }

    @NotNull
    public final IMContext i() {
        return this.b;
    }

    @NotNull
    public final UserInfoKS j() {
        return this.a;
    }

    public final void m(@Nullable final com.yy.framework.core.ui.dialog.frame.h r2) {
        h(new ImSoloShowSettingPanel$showDialog$1(r2));
    }
}
