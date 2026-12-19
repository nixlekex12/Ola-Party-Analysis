package com.yy.hiyo.record.record;

import android.content.Context;
import android.os.Message;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.framework.core.e;
import com.yy.framework.core.f;
import com.yy.framework.core.k;
import com.yy.framework.core.m;
import com.yy.framework.core.ui.AbstractWindow;
import com.yy.framework.core.v;
import com.yy.framework.core.y;
import com.yy.hiyo.record.common.music.b0;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class a extends k {

    @NotNull
    public static final C2272a b = null;

    @Nullable
    private NewRecordWindow a;

    /* JADX INFO: renamed from: com.yy.hiyo.record.record.a$a, reason: collision with other inner class name */
    public static final class C2272a {
        private C2272a() {
        }

        public /* synthetic */ C2272a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        b = new C2272a(null);
    }

    public a(@Nullable m r1) {
        super(r1);
    }

    private final void tO(Map<?, ?> r5) {
        com.yy.base.logger.m.l("NewRecordController", "showRecordWindow, " + r5, new Object[0]);
        if (this.a == null) goto L9;
        if (Intrinsics.c(this.mWindowMgr.f(), this.a) == false) goto L9;
        com.yy.base.logger.m.l("NewRecordController", "currentWindow is NEW_RECORD_WINDOW and return", new Object[0]);
        return;
    L9:
        if (this.a != null) goto L11;
        Context r2 = this.mContext;
        Intrinsics.checkNotNullExpressionValue(r2, "mContext");
        this.a = new NewRecordWindow(r2, this, "NewRecordWindow");
    L11:
        NewRecordWindow r0 = this.a;
        if (r0 == null) goto L14;
        Intrinsics.e(r0);
        r0.setData(r5);
        this.mWindowMgr.n(this.a, false);
    L14:
        this.mWindowMgr.r(this.a, true);
    }

    @Override // com.yy.framework.core.b
    public void handleMessage(@NotNull Message r5) {
        Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.MessageBody.MSG);
        super.handleMessage(r5);
        int r0 = r5.what;
        if (r0 != com.yy.appbase.a.G) goto L9;
        Object r6 = r5.obj;
        if ((r6 instanceof Map) == false) goto L7;
        Intrinsics.f(r6, "null cannot be cast to non-null type kotlin.collections.Map<*, *>");
        tO((Map) r6);
        com.yy.hiyo.videorecord.utils.a.a.t("shooting");
        return;
    L7:
        com.yy.base.logger.m.d("NewRecordController", "Invalid Argument", new Object[0]);
        return;
    L9:
        if (r0 != com.yy.appbase.a.I) goto L19;
        NewRecordWindow r1 = this.a;
        if (r1 == null) goto L20;
        this.mWindowMgr.p(false, r1);
        if (r5.arg1 != 1000) goto L15;
        com.yy.base.logger.m.l("NewRecordController", "ondir back press", new Object[0]);
        v.r().a(f.g);
    L15:
        this.a = null;
        return;
    L20:
        return;
    }

    @Override // com.yy.framework.core.b
    @Nullable
    public Object handleMessageSync(@NotNull Message r3) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.MessageBody.MSG);
        if (com.yy.appbase.a.f870J != r3.what) goto L9;
        NewRecordWindow r0 = this.a;
        if (r0 == null) goto L9;
        if (r0 == null) goto L9;
        r0.xc();
    L9:
        return super.handleMessageSync(r3);
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.t
    public void notify(@NotNull y r3) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.NOTIFICATION);
        if (r3.a != e.q) goto L6;
        com.yy.base.logger.m.l("NewRecordController", "receiver login success notify", new Object[0]);
        b0.a.n();
        return;
    }

    @Override // com.yy.framework.core.b
    protected boolean onWindowBackKeyEvent() {
        com.yy.base.logger.m.l("NewRecordController", "onWindowBackKeyEvent", new Object[0]);
        NewRecordWindow r1 = this.a;
        if (r1 == null) goto L8;
        Intrinsics.e(r1);
        boolean r2 = r1.Bc();
        com.yy.base.logger.m.l("NewRecordController", "onWindowBackKeyEvent self result = " + r2, new Object[0]);
        if (r2 == true) goto L7;
        v.r().a(f.g);
    L7:
        return r2;
    L8:
        v.r().a(f.g);
        return false;
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowDetach(@Nullable AbstractWindow r2) {
        super.onWindowDetach(r2);
        if (Intrinsics.c(r2, this.a) == false) goto L5;
        this.a = null;
    L5:
        v.r().a(com.yy.appbase.a.K);
    }
}
