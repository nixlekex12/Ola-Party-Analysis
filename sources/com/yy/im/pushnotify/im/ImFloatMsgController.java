package com.yy.im.pushnotify.im;

import android.os.Message;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.data.ImMessageDBBean;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.s1;
import com.yy.framework.core.m;
import com.yy.framework.core.ui.AbstractWindow;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import com.yy.hiyo.im.q;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class ImFloatMsgController extends com.yy.framework.core.k {

    @Nullable
    private BlockWindow a;

    public ImFloatMsgController(@Nullable m r3) {
        super(r3);
        com.yy.base.logger.m.l("ImFloatMsgController_TAG", "init", new Object[0]);
        z.i().p(q.a, this);
    }

    private static final void AO(final Function1<? super Boolean, Unit> r1) {
        u.W(new j(r1));
    }

    private static final void BO(Function1 r1) {
        Intrinsics.checkNotNullParameter(r1, "$callback");
        r1.invoke(Boolean.TRUE);
    }

    private final void CO(ImMessageDBBean r6) {
        if (com.yy.base.g.t == true) goto L6;
        return;
    L6:
        if (r6.isSendByMe() == false) goto L8;
        return;
    L8:
        if (com.yy.appbase.account.b.n() > 0) goto L10;
        return;
    L10:
        if (r6.getUid() > 100) goto L13;
        return;
    L13:
        if (r6.getMsgType() == 0) goto L15;
        return;
    L15:
        if (r6.getContentType() != 1) goto L23;
        wO(r6, new ImFloatMsgController$onReceiveImMessage$1(this, r6));
        return;
    }

    public static /* synthetic */ void tO(Function1 r0) {
        BO(r0);
    }

    public static /* synthetic */ void uO(ImMessageDBBean r0, Function1 r1) {
        xO(r0, r1);
    }

    public static /* synthetic */ void vO(Function1 r0) {
        zO(r0);
    }

    private final void wO(final ImMessageDBBean r2, final Function1<? super Boolean, Unit> r3) {
        u.q(new i(r2, r3));
    }

    private static final void xO(ImMessageDBBean r8, Function1 r9) {
        Intrinsics.checkNotNullParameter(r8, "$bean");
        Intrinsics.checkNotNullParameter(r9, "$callback");
        boolean r2 = true;
        List r0 = com.yy.base.utils.json.a.i(com.yy.base.utils.filestorage.b.l().t(true, "key_shield_im_float_msg_uid" + com.yy.appbase.account.b.n()), a.class);
        Intrinsics.checkNotNullExpressionValue(r0, "uidList");
        Iterator r1 = r0.iterator();
    L3:
        boolean r3 = false;
        if (r1.hasNext() == false) goto L10;
        if (((a) r1.next()).b() != r8.getUid()) goto L8;
        r3 = true;
    L8:
        if (r3 == false) goto L3;
    L11:
        if (r2 == false) goto L14;
        AO(r9);
        return;
    L14:
        long r4 = com.yy.appbase.account.a.a().getLong("key_shield_im_float_msg_today", -1);
        if (r4 != (-1)) goto L17;
    L21:
        yO(r9);
        return;
    L17:
        if (s1.r(r4, System.currentTimeMillis()) == false) goto L20;
        AO(r9);
        return;
    L20:
        com.yy.appbase.account.a.a().putLong("key_shield_im_float_msg_today", -1);
        goto L21
    L10:
        r2 = false;
        goto L11
    }

    private static final void yO(final Function1<? super Boolean, Unit> r1) {
        u.W(new k(r1));
    }

    private static final void zO(Function1 r1) {
        Intrinsics.checkNotNullParameter(r1, "$callback");
        r1.invoke(Boolean.FALSE);
    }

    @Override // com.yy.framework.core.b
    public void handleMessage(@Nullable Message r3) {
        super.handleMessage(r3);
        if (r3 == null) goto L5;
        Integer r4 = Integer.valueOf(r3.what);
    L6:
        int r0 = com.yy.hiyo.im.m.C;
        if (r4 != null) goto L10;
        return;
    L10:
        if (r4.intValue() == r0) goto L12;
        return;
    L12:
        if (this.a != null) goto L14;
        this.a = new BlockWindow(this.mContext, this);
    L14:
        com.yy.framework.core.ui.f r5 = this.mWindowMgr;
        BlockWindow r1 = this.a;
        Intrinsics.e(r1);
        r5.r(r1, true);
        return;
    L5:
        r4 = null;
        goto L6
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.t
    public void notify(@NotNull y r3) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.NOTIFICATION);
        if (r3.a != q.a) goto L15;
        Object r4 = r3.b;
        if ((r4 instanceof ImMessageDBBean) == false) goto L8;
        CO((ImMessageDBBean) r4);
        return;
    L8:
        if ((r4 instanceof List) == false) goto L18;
        List r5 = (List) r4;
        if (r5.isEmpty() == true) goto L19;
        Iterator r6 = r5.iterator();
    L13:
        if (r6.hasNext() == false) goto L20;
        CO((ImMessageDBBean) r6.next());
        goto L13
    L20:
        return;
    L19:
        return;
    L18:
        return;
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowDetach(@Nullable AbstractWindow r2) {
        super.onWindowDetach(r2);
        if (Intrinsics.c(this.a, r2) == false) goto L6;
        this.a = null;
        return;
    }
}
