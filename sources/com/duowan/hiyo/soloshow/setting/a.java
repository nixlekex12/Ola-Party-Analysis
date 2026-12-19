package com.duowan.hiyo.soloshow.setting;

import android.content.Context;
import android.os.Bundle;
import android.os.Message;
import com.duowan.hiyo.soloshow.report.SoloShowReport;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.framework.core.k;
import com.yy.framework.core.m;
import com.yy.framework.core.ui.AbstractWindow;
import com.yy.yylite.commonbase.hiido.i;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
public final class a extends k {

    @NotNull
    public static final C0281a b = null;

    @Nullable
    private SoloShowSettingWindow a;

    /* JADX INFO: renamed from: com.duowan.hiyo.soloshow.setting.a$a, reason: collision with other inner class name */
    public static final class C0281a {
        private C0281a() {
        }

        public /* synthetic */ C0281a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        b = new C0281a(null);
    }

    public a(@NotNull m r2) {
        Intrinsics.checkNotNullParameter(r2, "env");
        super(r2);
    }

    private final void tO() {
        SoloShowSettingWindow r0 = this.a;
        if (r0 == null) goto L6;
        this.mWindowMgr.p(true, r0);
        this.a = null;
        return;
    }

    private final void uO(String r5) {
        SoloShowSettingWindow r0 = this.a;
        if (r0 == null) goto L6;
        this.mWindowMgr.p(true, r0);
    L6:
        if (this.a != null) goto L8;
        Context r2 = this.mContext;
        Intrinsics.checkNotNullExpressionValue(r2, "mContext");
        this.a = new SoloShowSettingWindow(r2, this, r5);
        SoloShowReport.a.u();
    L8:
        this.mWindowMgr.r(this.a, true);
    }

    @Override // com.yy.framework.core.b
    public void handleMessage(@NotNull Message r4) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.MessageBody.MSG);
        if (r4.what != com.yy.appbase.a.q.e) goto L11;
        Bundle r5 = r4.getData();
        if (r5 == null) goto L8;
        String r6 = r5.getString("source");
        if (r6 == null) goto L8;
    L9:
        uO(r6);
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "switch_page_expose").p("switch_source", r6));
        return;
    L8:
        r6 = "";
        goto L9
    }

    public void onBack() {
        tO();
    }

    @Override // com.yy.framework.core.b
    public boolean onWindowBackKeyEvent() {
        com.yy.base.logger.m.l("SoloShowSettingController", "onWindowBackKeyEvent", new Object[0]);
        tO();
        return true;
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowDetach(@Nullable AbstractWindow r1) {
        super.onWindowDetach(r1);
        this.a = null;
    }
}
