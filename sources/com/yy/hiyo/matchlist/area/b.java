package com.yy.hiyo.matchlist.area;

import android.content.Context;
import android.os.Message;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.framework.core.k;
import com.yy.framework.core.m;
import com.yy.framework.core.ui.AbstractWindow;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class b extends k {

    @NotNull
    public static final a b = null;

    @Nullable
    private FilterAreaWindow a;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        b = new a(null);
    }

    public b(@NotNull m r2) {
        Intrinsics.checkNotNullParameter(r2, "env");
        super(r2);
    }

    private final void tO() {
        com.yy.base.logger.m.l("MatchListController", "onBackWindow", new Object[0]);
        FilterAreaWindow r0 = this.a;
        if (r0 == null) goto L6;
        this.mWindowMgr.p(true, r0);
        this.a = null;
        return;
    }

    @Override // com.yy.framework.core.b
    public void handleMessage(@NotNull Message r4) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.MessageBody.MSG);
        if (r4.what != com.yy.appbase.a.o.d) goto L21;
        com.yy.base.logger.m.l("FilterAreaController", "OPEN_SOUL_PAGE", new Object[0]);
        if (this.a != null) goto L7;
        Context r1 = this.mContext;
        Intrinsics.checkNotNullExpressionValue(r1, "mContext");
        this.a = new FilterAreaWindow(r1, this);
    L7:
        Object r0 = r4.getData().get("selectId");
        FilterAreaWindow r2 = this.a;
        if (r2 != null) goto L10;
    L14:
        Object r5 = r4.obj;
        if ((r5 instanceof com.yy.hiyo.matchlistbase.screening.b) == false) goto L19;
        FilterAreaWindow r3 = this.a;
        if (r3 == null) goto L19;
        Intrinsics.f(r5, "null cannot be cast to non-null type com.yy.hiyo.matchlistbase.screening.ICityInfoCallback");
        r3.setCallback((com.yy.hiyo.matchlistbase.screening.b) r5);
    L19:
        this.mWindowMgr.r(this.a, true);
        return;
    L10:
        if ((r0 instanceof String) == false) goto L12;
        String r6 = (String) r0;
    L13:
        r2.setSelectId(r6);
        goto L14
    L12:
        r6 = null;
        goto L13
    }

    public void onBack() {
        tO();
    }

    @Override // com.yy.framework.core.b
    public boolean onWindowBackKeyEvent() {
        com.yy.base.logger.m.l("MatchListController", "onWindowBackKeyEvent", new Object[0]);
        tO();
        return true;
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowDetach(@Nullable AbstractWindow r1) {
        super.onWindowDetach(r1);
        this.a = null;
    }
}
