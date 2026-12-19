package com.yy.hiyo.matchlist;

import android.content.Context;
import android.os.Bundle;
import android.os.Message;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.framework.core.ui.AbstractWindow;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class h extends com.yy.framework.core.k {

    @NotNull
    public static final a b = null;

    @Nullable
    private MatchListWindow a;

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

    public h(@NotNull com.yy.framework.core.m r2) {
        Intrinsics.checkNotNullParameter(r2, "env");
        super(r2);
    }

    private final void uO() {
        com.yy.base.logger.m.l("MatchListController", "onBackWindow", new Object[0]);
        MatchListWindow r0 = this.a;
        if (r0 == null) goto L6;
        r0.Md();
        this.mWindowMgr.p(true, r0);
        this.a = null;
        return;
    }

    @Override // com.yy.framework.core.b
    public void handleMessage(@NotNull Message r6) {
        Intrinsics.checkNotNullParameter(r6, RemoteMessageConst.MessageBody.MSG);
        int r7 = r6.what;
        if (r7 != com.yy.appbase.a.o.a) goto L11;
        com.yy.base.logger.m.l("MatchListController", "OPEN_SOUL_PAGE", new Object[0]);
        if (this.a != null) goto L7;
        Context r0 = this.mContext;
        Intrinsics.checkNotNullExpressionValue(r0, "mContext");
        this.a = new MatchListWindow(r0, this, 1);
    L7:
        this.mWindowMgr.r(this.a, true);
        MatchListWindow r8 = this.a;
        if (r8 == null) goto L26;
    L9:
        r8.Kd();
        return;
    L26:
        return;
    L11:
        if (r7 != com.yy.appbase.a.o.b) goto L19;
        com.yy.base.logger.m.l("MatchListController", "OPEN_NEARBY_PAGE", new Object[0]);
        if (this.a != null) goto L15;
        Context r1 = this.mContext;
        Intrinsics.checkNotNullExpressionValue(r1, "mContext");
        this.a = new MatchListWindow(r1, this, 2);
    L15:
        this.mWindowMgr.r(this.a, true);
        r8 = this.a;
        if (r8 != null) goto L9;
        return;
    L19:
        if (r7 != com.yy.appbase.a.o.c) goto L29;
        com.yy.base.logger.m.l("MatchListController", "OPEN_MASK_PAGE", new Object[0]);
        if (this.a != null) goto L23;
        Context r2 = this.mContext;
        Intrinsics.checkNotNullExpressionValue(r2, "mContext");
        this.a = new MatchListWindow(r2, this, 3);
    L23:
        this.mWindowMgr.r(this.a, true);
        r8 = this.a;
        if (r8 != null) goto L9;
        return;
    }

    public void onBack() {
        uO();
    }

    @Override // com.yy.framework.core.b
    public boolean onWindowBackKeyEvent() {
        com.yy.base.logger.m.l("MatchListController", "onWindowBackKeyEvent", new Object[0]);
        uO();
        return true;
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowDetach(@Nullable AbstractWindow r1) {
        super.onWindowDetach(r1);
        MatchListWindow r2 = this.a;
        if (r2 == null) goto L5;
        r2.zd();
    L5:
        MatchListWindow r3 = this.a;
        if (r3 == null) goto L8;
        r3.yd();
    L8:
        this.a = null;
    }

    public final void tO(long r4, int r6, boolean r7) {
        if (r4 > 0) goto L5;
        uO();
        return;
    L5:
        Message r0 = Message.obtain();
        Bundle r1 = new Bundle();
        r1.putLong("target_uid", r4);
        r1.putInt("im_page_match_source", r6);
        r1.putBoolean("mt_profile_card", true);
        r1.putBoolean("mt_vip_match_user", r7);
        r0.setData(r1);
        r0.what = com.yy.framework.core.d.IM_ROOM_SHOW;
        com.yy.framework.core.v.r().n(r0);
    }
}
