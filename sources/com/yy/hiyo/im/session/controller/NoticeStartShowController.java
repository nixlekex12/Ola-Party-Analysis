package com.yy.hiyo.im.session.controller;

import android.content.Context;
import android.os.Message;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.data.NoticeStartShowDBBean;
import com.yy.appbase.data.j;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.o;
import com.yy.framework.core.k;
import com.yy.framework.core.m;
import com.yy.framework.core.ui.AbstractWindow;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import com.yy.hiyo.im.q;
import com.yy.hiyo.im.session.noticestart.NoticeStartShowWindow;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.r;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class NoticeStartShowController extends k {

    @NotNull
    public static final a d = null;

    @Nullable
    private j<NoticeStartShowDBBean> a;

    @Nullable
    private NoticeStartShowWindow b;

    @NotNull
    private List<NoticeStartShowDBBean> c;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        d = new a(null);
    }

    public NoticeStartShowController(@NotNull m r3) {
        Intrinsics.checkNotNullParameter(r3, "env");
        super(r3);
        com.yy.base.logger.m.l("NoticeStartShowController", "NoticeStartShowController init", new Object[0]);
        this.c = new ArrayList();
    }

    private final void showWindow() {
        com.yy.base.logger.m.l("NoticeStartShowController", "showWindow", new Object[0]);
        if (this.b != null) goto L5;
        Context r1 = this.mContext;
        Intrinsics.checkNotNullExpressionValue(r1, "mContext");
        this.b = new NoticeStartShowWindow(r1, this, new AnonymousClass1(this));
    L5:
        this.mWindowMgr.r(this.b, true);
        wO();
    }

    public static /* synthetic */ int tO(NoticeStartShowDBBean r0, NoticeStartShowDBBean r1) {
        return yO(r0, r1);
    }

    public static /* synthetic */ void uO(NoticeStartShowController r0, ArrayList r1) {
        xO(r0, r1);
    }

    public static final /* synthetic */ com.yy.framework.core.ui.f vO(NoticeStartShowController r0) {
        return r0.mWindowMgr;
    }

    private final void wO() {
        j<NoticeStartShowDBBean> r0 = this.a;
        if (r0 != null) goto L6;
        com.yy.base.logger.m.d("NoticeStartShowController", "DBService is not available.", new Object[0]);
        return;
    L6:
        if (r0 == null) goto L9;
        r0.F(new d(this));
        return;
    }

    private static final void xO(NoticeStartShowController r1, ArrayList r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        if (r2 == null) goto L9;
        r1.c.clear();
        r1.c.addAll(r2);
        r.z(r1.c, new e());
        NoticeStartShowWindow r3 = r1.b;
        if (r3 == null) goto L7;
        r3.setData(r1.c);
    L7:
        z.i().l(y.a(q.p));
        return;
    }

    private static final int yO(NoticeStartShowDBBean r2, NoticeStartShowDBBean r3) {
        return (int) (r3.getTs() - r2.getTs());
    }

    @Override // com.yy.framework.core.b
    public void handleMessage(@NotNull Message r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.MessageBody.MSG);
        super.handleMessage(r2);
        if (r2.what != com.yy.framework.core.d.OPEN_NOTICE_START_SHOW_LIST) goto L6;
        j<NoticeStartShowDBBean> r3 = ((o) ServiceManagerProxy.c().U(o.class)).Pk(NoticeStartShowDBBean.class);
        Intrinsics.f(r3, "null cannot be cast to non-null type com.yy.appbase.data.MyBox<com.yy.appbase.data.NoticeStartShowDBBean>");
        this.a = r3;
        showWindow();
        return;
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowDetach(@Nullable AbstractWindow r1) {
        super.onWindowDetach(r1);
        this.b = null;
    }
}
