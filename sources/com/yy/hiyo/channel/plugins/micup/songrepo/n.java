package com.yy.hiyo.channel.plugins.micup.songrepo;

import android.content.Context;
import android.os.Bundle;
import android.os.Message;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.service.h0;
import com.yy.base.utils.d1;
import com.yy.framework.core.ui.AbstractWindow;
import com.yy.framework.core.ui.DefaultWindow;
import com.yy.hiyo.game.base.bean.GameInfo;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class n extends com.yy.framework.core.l implements k {

    @NotNull
    public static final a b = null;

    @Nullable
    private SongRepoWindow a;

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

    public n(@NotNull com.yy.framework.core.m r2) {
        Intrinsics.checkNotNullParameter(r2, "env");
        super(r2);
    }

    public static /* synthetic */ void tO(n r0, Message r1) {
        vO(r0, r1);
    }

    private final void uO() {
        SongRepoWindow r0 = this.a;
        if (r0 == null) goto L6;
        this.mWindowMgr.p(true, r0);
        return;
    }

    private static final void vO(n r2, Message r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        d1.u("key_voice_room_agreement_showed", true);
        Object r0 = r3.obj;
        Intrinsics.checkNotNullExpressionValue(r0, "msg.obj");
        Bundle r4 = r3.getData();
        Intrinsics.checkNotNullExpressionValue(r4, "msg.data");
        r2.wO(r0, r4);
    }

    private final void wO(Object r12, Bundle r13) {
        int r14 = r13.getInt(RemoteMessageConst.FROM, 0);
        if (r14 == 1) goto L7;
        if (r14 == 2) goto L6;
        int r3 = 9;
    L9:
        if (r14 == 1) goto L19;
        if (r14 != 2) goto L12;
    L18:
        int r9 = 12;
    L20:
        SongRepoWindow r15 = this.a;
        if (r15 == null) goto L24;
        this.mWindowMgr.p(false, r15);
    L24:
        if ((r12 instanceof GameInfo) == false) goto L28;
        Context r6 = getEnvironment().getContext();
        Intrinsics.checkNotNullExpressionValue(r6, "environment.context");
        SongRepoWindow r16 = new SongRepoWindow(r6, (GameInfo) r12, null, r9, this);
    L26:
        this.a = r16;
    L31:
        this.mWindowMgr.r(this.a, true);
        com.yy.hiyo.channel.plugins.micup.j.j("", r3);
        return;
    L28:
        if ((r12 instanceof String) == false) goto L30;
        Context r7 = getEnvironment().getContext();
        Intrinsics.checkNotNullExpressionValue(r7, "environment.context");
        r16 = new SongRepoWindow(r7, null, (String) r12, r9, this);
        goto L26
    L30:
        Context r8 = getEnvironment().getContext();
        Intrinsics.checkNotNullExpressionValue(r8, "environment.context");
        this.a = new SongRepoWindow(r8, null, null, r9, this);
        goto L31
    L12:
        if (r14 != 3) goto L14;
        r9 = 26;
        goto L20
    L14:
        if (r14 != 4) goto L18;
        r9 = 158;
        goto L20
    L19:
        r9 = 5;
        goto L20
    L6:
        r3 = 2;
        goto L9
    L7:
        r3 = 1;
        goto L9
    }

    private final void xO(Bundle r3) {
        int r4 = r3.getInt(RemoteMessageConst.FROM, 0);
        int r0 = 2;
        if (r4 == 1) goto L6;
        if (r4 == 2) goto L7;
        r0 = 9;
    L7:
        com.yy.hiyo.channel.plugins.micup.j.j("", r0);
        return;
    L6:
        r0 = 1;
        goto L7
    }

    @Override // com.yy.framework.core.b
    public void handleMessage(@Nullable final Message r5) {
        if (r5 != null) goto L4;
        return;
    L4:
        int r0 = r5.what;
        if (r0 != com.yy.hiyo.channel.cbase.d.m) goto L15;
        if (r5.obj != null) goto L9;
        com.yy.base.logger.m.d("SongRepoWindowController", "msg need game info or channelId", new Object[0]);
        return;
    L9:
        if (d1.g("key_voice_room_agreement_showed", false) == false) goto L11;
        Object r1 = r5.obj;
        Intrinsics.checkNotNullExpressionValue(r1, "msg.obj");
        Bundle r2 = r5.getData();
        Intrinsics.checkNotNullExpressionValue(r2, "msg.data");
        wO(r1, r2);
    L12:
        Bundle r6 = r5.getData();
        Intrinsics.checkNotNullExpressionValue(r6, "msg.data");
        xO(r6);
        return;
    L11:
        com.yy.hiyo.channel.module.main.enter.agreement.g r3 = new com.yy.hiyo.channel.module.main.enter.agreement.g(this.mContext, getCurrentWindow().getName());
        r3.K((h0) getServiceManager().U(h0.class));
        r3.I(new m(this, r5));
        r3.show();
        goto L12
    L15:
        if (r0 != com.yy.hiyo.channel.cbase.d.n) goto L20;
        uO();
        return;
    }

    @Override // com.yy.hiyo.channel.plugins.micup.songrepo.k
    public void i0(@NotNull DefaultWindow r2) {
        Intrinsics.checkNotNullParameter(r2, "window");
        uO();
    }

    @Override // com.yy.framework.core.b
    protected boolean onWindowBackKeyEvent() {
        uO();
        com.yy.hiyo.channel.plugins.micup.j.g("");
        return true;
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowDetach(@Nullable AbstractWindow r1) {
        this.a = null;
    }
}
