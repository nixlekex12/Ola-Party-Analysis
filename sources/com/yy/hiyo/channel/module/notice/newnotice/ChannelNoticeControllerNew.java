package com.yy.hiyo.channel.module.notice.newnotice;

import android.content.Context;
import android.os.Message;
import com.yy.framework.core.l;
import com.yy.framework.core.m;
import com.yy.framework.core.ui.AbstractWindow;
import com.yy.framework.core.ui.DefaultWindow;
import com.yy.framework.core.y;
import com.yy.hiyo.proto.p0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.channel.srv.mgr.GetUnreadNoticeCountsReq;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class ChannelNoticeControllerNew extends l {

    @Nullable
    private DefaultWindow a;

    @Nullable
    private com.yy.hiyo.channel.module.notice.b b;

    public ChannelNoticeControllerNew(@NotNull m r2) {
        Intrinsics.checkNotNullParameter(r2, "env");
        super(r2);
    }

    private final void hideWindow() {
        DefaultWindow r0 = this.a;
        if (r0 == null) goto L6;
        this.mWindowMgr.p(true, r0);
        this.a = null;
        return;
    }

    private final void tO() {
        p0.a r0 = p0.a;
        Object r1 = net.ihago.channel.srv.mgr.a.class.newInstance();
        Intrinsics.checkNotNullExpressionValue(r1, "T::class.java.newInstance()");
        GetUnreadNoticeCountsReq r2 = new GetUnreadNoticeCountsReq.Builder().build();
        Intrinsics.checkNotNullExpressionValue(r2, "Builder().build()");
        ((net.ihago.channel.srv.mgr.a) ((com.yy.hiyo.proto.l) r1)).k(r2).a().a(ChannelNoticeControllerNew$fetchChannelNoticeUnreadCount$1.INSTANCE).a(ChannelNoticeControllerNew$fetchChannelNoticeUnreadCount$2.INSTANCE);
    }

    private final void uO() {
        com.yy.hiyo.channel.module.notice.b r0 = new com.yy.hiyo.channel.module.notice.b();
        this.b = r0;
        r0.e();
    }

    @Override // com.yy.framework.core.b
    public void handleMessage(@Nullable Message r4) {
        super.handleMessage(r4);
        boolean r1 = false;
        if (r4 != null) goto L5;
    L7:
        if (r1 == true) goto L9;
        return;
    L9:
        if (this.a != null) goto L11;
        Context r2 = this.mContext;
        Intrinsics.checkNotNullExpressionValue(r2, "mContext");
        this.a = new ChannelNoticeWindowNew(r2, this);
    L11:
        this.mWindowMgr.r(this.a, true);
        return;
    L5:
        if (r4.what != com.yy.framework.core.d.OPEN_CHANNEL_NOTICE_PAGE_NEW) goto L7;
        r1 = true;
        goto L7
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.t
    public void notify(@Nullable y r5) {
        super.notify(r5);
        boolean r0 = true;
        if (r5 != null) goto L5;
    L7:
        boolean r2 = false;
    L8:
        if (r2 == true) goto L16;
        if (r5 != null) goto L11;
    L13:
        r0 = false;
    L14:
        if (r0 == true) goto L16;
        return;
    L11:
        if (r5.a != com.yy.framework.core.e.s) goto L13;
    L16:
        if (com.yy.appbase.account.b.n() <= 0) goto L20;
        uO();
        tO();
        return;
    L20:
        return;
    L5:
        if (r5.a != com.yy.framework.core.e.j) goto L7;
        r2 = true;
        goto L8
    }

    public final void onBack() {
        hideWindow();
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowDetach(@Nullable AbstractWindow r2) {
        super.onWindowDetach(r2);
        if (this.a != r2) goto L6;
        this.a = null;
        return;
    }
}
