package com.yy.hiyo.relation.follow;

import android.content.Context;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.ui.dialog.f0;
import com.yy.appbase.ui.dialog.g0;
import com.yy.appbase.ui.dialog.h0;
import com.yy.appbase.ui.dialog.l;
import com.yy.base.g;
import com.yy.base.logger.m;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.dialog.frame.h;
import kotlin.j;
import kotlin.jvm.internal.Intrinsics;
import kotlin.k;
import net.ihago.room.srv.follow.ECode;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public final class FollowResultHandler {

    @NotNull
    private final Context a;

    @NotNull
    private final j b;

    public static final class a implements h0 {
        a() {
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public void onCancel() {
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public /* synthetic */ void onClose() {
            g0.a(this);
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public /* synthetic */ void onDismiss() {
            g0.b(this);
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public void onOk() {
        }
    }

    public FollowResultHandler(@NotNull Context r2) {
        Intrinsics.checkNotNullParameter(r2, "context");
        this.a = r2;
        this.b = k.b(new FollowResultHandler$dialogLinkManager$2(this));
    }

    public static final /* synthetic */ Context a(FollowResultHandler r0) {
        return r0.a;
    }

    private final h b() {
        return (h) this.b.getValue();
    }

    private final void e(long r6) {
        com.yy.appbase.service.g0 r0 = (com.yy.appbase.service.g0) ServiceManagerProxy.getService(com.yy.appbase.service.g0.class);
        if (r0 == null) goto L5;
        UserInfoKS r7 = r0.u3(r6);
    L6:
        l.c r8 = l.c().k(true).l(true).m(x0.k(R.string.btn_ok));
        Object[] r1 = new Object[1];
        if (r7 == null) goto L9;
        long r3 = r7.vid;
    L10:
        r1[0] = Long.valueOf(r3);
        l r9 = r8.p(x0.l(R.string.tips_follow_fail_by_in_black, r1)).j();
        b().x(r9);
        return;
    L9:
        r3 = 0;
        goto L10
    L5:
        r7 = null;
        goto L6
    }

    private final void f() {
        f0 r0 = new f0.e().e(x0.k(R.string.btn_dialog_follow_limit_tip)).f(x0.k(R.string.btn_ok)).h(x0.k(R.string.btn_dialog_follow_open_following_list)).c(true).g(true).d(new a()).a();
        b().x(r0);
    }

    public final void c(long r5, int r7, @NotNull String r8) {
        Intrinsics.checkNotNullParameter(r8, RemoteMessageConst.MessageBody.MSG);
        m.d("FollowFailHandler", "handleFollowError uid: %d, code: %d, msg: %s", new Object[]{Long.valueOf(r5), Integer.valueOf(r7), r8});
        if (r7 != ECode.ErrMaxFollowExceed.getValue()) goto L6;
        f();
        return;
    L6:
        if (r7 != ECode.ErrNotAllowed.getValue()) goto L10;
        Context r6 = this.a;
        int r9 = R.string.tips_follow_not_allow;
    L8:
        ToastUtils.q(r6, x0.k(r9), 0);
        return;
    L10:
        if (r7 != ECode.ErrInBlackList.getValue()) goto L13;
        e(r5);
        return;
    L13:
        if (r7 != ECode.ErrOperationTooBusy.getValue()) goto L16;
        r6 = g.b;
        r9 = R.string.tips_follow_operation_too_busy;
        goto L8
    L16:
        if (r7 == (-1)) goto L21;
        r6 = g.b;
        r9 = R.string.short_tips_follow_failed;
        goto L8
    }

    public final void d(long r3, boolean r5) {
        m.l("FollowFailHandler", "handleSuccess uid: " + r3, new Object[0]);
        if (r5 == false) goto L6;
        ToastUtils.l(g.b, R.string.tips_follow_success);
        return;
    }
}
