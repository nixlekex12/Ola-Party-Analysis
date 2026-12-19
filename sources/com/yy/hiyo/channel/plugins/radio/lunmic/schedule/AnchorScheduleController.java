package com.yy.hiyo.channel.plugins.radio.lunmic.schedule;

import android.os.Message;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.framework.core.k;
import com.yy.framework.core.m;
import com.yy.framework.core.ui.AbstractWindow;
import com.yy.hiyo.channel.plugins.radio.lunmic.data.AnchorScheduleInfo;
import com.yy.hiyo.channel.plugins.radio.lunmic.schedule.time.ScheduleTimeItem;
import com.yy.hiyo.channel.plugins.radio.lunmic.schedule.time.TimeOption;
import com.yy.hiyo.channel.plugins.radio.lunmic.utils.LoopMicReportTrack;
import com.yy.hiyo.user.base.profilesource.ProfileReportBean;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.r;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class AnchorScheduleController extends k implements i {

    @Nullable
    private AnchorScheduleWindow a;

    @NotNull
    private String b;

    public AnchorScheduleController(@Nullable m r1) {
        super(r1);
        this.b = "";
    }

    public static final /* synthetic */ String tO(AnchorScheduleController r0) {
        return r0.b;
    }

    public static final /* synthetic */ AnchorScheduleWindow uO(AnchorScheduleController r0) {
        return r0.a;
    }

    private final void vO(a r8) {
        final com.yy.hiyo.channel.plugins.radio.lunmic.service.b r1 = ((com.yy.hiyo.channel.plugins.radio.lunmic.service.c) ServiceManagerProxy.getService(com.yy.hiyo.channel.plugins.radio.lunmic.service.c.class)).LI();
        r1.a(this.b, r8.a(), r8.c(), new AnchorScheduleController$addAnchor$1$1(this, r1));
    }

    private final void wO(String r4) {
        this.b = r4;
        if (this.a != null) goto L5;
    L8:
        AnchorScheduleWindow r0 = new AnchorScheduleWindow(this.mContext, r4, this);
        this.a = r0;
        this.mWindowMgr.r(r0, true);
        LoopMicReportTrack.a.O(r4);
        return;
    L5:
        if (Intrinsics.c(this.mWindowMgr.f(), this.a) == false) goto L7;
        return;
    L7:
        this.mWindowMgr.u(this.a, false);
        goto L8
    }

    @Override // com.yy.hiyo.channel.plugins.radio.lunmic.schedule.i
    public void clickBack() {
        this.mWindowMgr.p(true, this.a);
    }

    @Override // com.yy.hiyo.channel.plugins.radio.lunmic.schedule.i
    public void cw(@NotNull AnchorScheduleInfo r4) {
        Intrinsics.checkNotNullParameter(r4, "item");
        final com.yy.hiyo.channel.plugins.radio.lunmic.service.b r0 = ((com.yy.hiyo.channel.plugins.radio.lunmic.service.c) ServiceManagerProxy.getService(com.yy.hiyo.channel.plugins.radio.lunmic.service.c.class)).LI();
        r0.e(this.b, r4, new AnchorScheduleController$onDeleteAnchor$1$1(this, r0));
    }

    @Override // com.yy.framework.core.b
    public void handleMessage(@Nullable Message r4) {
        if (r4 == null) goto L4;
        Integer r0 = Integer.valueOf(r4.what);
    L5:
        int r1 = com.yy.appbase.a.d.B0;
        if (r0 != null) goto L9;
    L11:
        int r2 = com.yy.appbase.a.d.C0;
        if (r0 != null) goto L15;
        return;
    L15:
        if (r0.intValue() != r2) goto L19;
        Object r5 = r4.obj;
        Intrinsics.f(r5, "null cannot be cast to non-null type com.yy.hiyo.channel.plugins.radio.lunmic.schedule.AddAnchorScheduleParam");
        vO((a) r5);
        return;
    L19:
        return;
    L9:
        if (r0.intValue() != r1) goto L11;
        Object r6 = r4.obj;
        Intrinsics.f(r6, "null cannot be cast to non-null type kotlin.String");
        wO((String) r6);
        return;
    L4:
        r0 = null;
        goto L5
    }

    @Override // com.yy.framework.core.b
    protected void onCreate(@Nullable m r1) {
        super.onCreate(r1);
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowDetach(@Nullable AbstractWindow r2) {
        super.onWindowDetach(r2);
        if (r2 != this.a) goto L6;
        this.a = null;
        return;
    }

    @Override // com.yy.hiyo.channel.plugins.radio.lunmic.schedule.i
    public void qH(@NotNull TimeOption r4, @NotNull com.yy.hiyo.channel.plugins.radio.lunmic.schedule.time.d r5, @NotNull List<ScheduleTimeItem> r6) {
        Intrinsics.checkNotNullParameter(r4, "option");
        Intrinsics.checkNotNullParameter(r5, "info");
        Intrinsics.checkNotNullParameter(r6, "selectedList");
        LoopMicReportTrack.a.N(this.b);
        if (r4 != TimeOption.EDITOR) goto L17;
        if (r5.e() != null) goto L11;
        com.yy.base.logger.m.d("AnchorScheduleController", "select anchor is null", new Object[0]);
        if (com.yy.base.g.f == true) goto L10;
        return;
    L10:
        throw new IllegalStateException("select anchor is null");
    L11:
        final com.yy.hiyo.channel.plugins.radio.lunmic.service.b r7 = ((com.yy.hiyo.channel.plugins.radio.lunmic.service.c) ServiceManagerProxy.getService(com.yy.hiyo.channel.plugins.radio.lunmic.service.c.class)).LI();
        String r0 = this.b;
        AnchorScheduleInfo r8 = r5.e();
        ArrayList r2 = new ArrayList(r.w(r6, 10));
        Iterator<T> r9 = r6.iterator();
    L13:
        if (r9.hasNext() == false) goto L15;
        r2.add(((ScheduleTimeItem) r9.next()).getTimeSection());
        goto L13
    L15:
        r7.c(r0, r8, r2, new AnchorScheduleController$onTimeSelectedClick$1$2(this, r7));
        return;
    L17:
        if (r4 != TimeOption.SELECT) goto L27;
        String r10 = this.b;
        ArrayList r11 = new ArrayList(r.w(r6, 10));
        Iterator<T> r12 = r6.iterator();
    L20:
        if (r12.hasNext() == false) goto L22;
        r11.add(((ScheduleTimeItem) r12.next()).getTimeSection());
        goto L20
    L22:
        a r13 = new a(r10, r11);
        sendMessage(com.yy.appbase.a.d.z0, 0, 0, r13);
        return;
    }

    @Override // com.yy.hiyo.channel.plugins.radio.lunmic.schedule.i
    public void v0() {
        LoopMicReportTrack.a.J(this.b);
    }

    @Override // com.yy.hiyo.channel.plugins.radio.lunmic.schedule.i
    public void xC(@NotNull AnchorScheduleInfo r4) {
        Intrinsics.checkNotNullParameter(r4, "item");
        ProfileReportBean r0 = new ProfileReportBean();
        r0.setUid(Long.valueOf(r4.getUid()));
        r0.setShowSource(Integer.valueOf(ProfileReportBean.ShowSource.h()));
        r0.setChannelId(this.b);
        r0.setSource(25);
        sendMessage(com.yy.framework.core.d.MSG_OPEN_PROFILE_NEW_WINDOW, -1, -1, r0);
    }
}
