package com.yy.hiyo.channel.module.recommend.friendbroadcast;

import android.os.Bundle;
import android.os.Message;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LiveData;
import com.yy.base.utils.ToastUtils;
import com.yy.framework.core.ui.AbstractWindow;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.channel.srv.friendbcst.PublishedItem;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class l extends com.yy.hiyo.mvp.base.r implements h0 {

    @Nullable
    private FriendBroadcastListMoreWindow b;

    @Nullable
    private FriendBroadcastListMorePresenter c;
    private boolean d;

    @Nullable
    private com.yy.appbase.common.k<PublishedItem> f;

    @NotNull
    private final String g;

    public l(@NotNull com.yy.framework.core.m r2) {
        Intrinsics.checkNotNullParameter(r2, "env");
        super(r2);
        this.g = "FriendBroadcastListMoreController";
    }

    public static /* synthetic */ void AO(l r0, Boolean r1) {
        EO(r0, r1);
    }

    private final void BO() {
        FriendBroadcastListMoreWindow r0 = this.b;
        if (r0 == null) goto L5;
        this.mWindowMgr.p(true, r0);
    L5:
        this.b = null;
    }

    private static final void CO(l r3, com.yy.appbase.common.m r4) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        FriendBroadcastListMoreWindow r0 = r3.b;
        if (r0 == null) goto L5;
        r0.Sc();
    L5:
        FriendBroadcastListMoreWindow r1 = r3.b;
        if (r1 == null) goto L9;
        r1.hideAllStatus();
    L9:
        if ((r4 instanceof com.yy.appbase.common.n) == false) goto L14;
        FriendBroadcastListMoreWindow r5 = r3.b;
        if (r5 == null) goto L19;
        r5.Yc((com.yy.appbase.common.k) ((com.yy.appbase.common.n) r4).a());
        return;
    L19:
        return;
    L14:
        if ((r4 instanceof com.yy.appbase.common.l) == true) goto L16;
        return;
    L16:
        if (com.yy.base.g.f == false) goto L22;
        FragmentActivity r6 = r3.getContext();
        StringBuilder r2 = new StringBuilder();
        r2.append("request load more error, code:");
        com.yy.appbase.common.l r7 = (com.yy.appbase.common.l) r4;
        r2.append(r7.a());
        r2.append(", msg:");
        r2.append(r7.b());
        ToastUtils.q(r6, r2.toString(), 0);
        return;
    }

    private static final void DO(l r4, com.yy.appbase.common.m r5) {
        Intrinsics.checkNotNullParameter(r4, "this$0");
        FriendBroadcastListMoreWindow r0 = r4.b;
        if (r0 == null) goto L6;
        r0.Tc();
    L6:
        if ((r5 instanceof com.yy.appbase.common.n) == false) goto L17;
        if (r4.d == false) goto L15;
        FriendBroadcastListMoreWindow r1 = r4.b;
        if (r1 == null) goto L12;
        r1.hideAllStatus();
    L12:
        FriendBroadcastListMoreWindow r6 = r4.b;
        if (r6 == null) goto L25;
        r6.Yc((com.yy.appbase.common.k) ((com.yy.appbase.common.n) r5).a());
        return;
    L25:
        return;
    L15:
        r4.f = (com.yy.appbase.common.k) ((com.yy.appbase.common.n) r5).a();
        return;
    L17:
        if ((r5 instanceof com.yy.appbase.common.l) == true) goto L19;
        return;
    L19:
        if (com.yy.base.g.f == false) goto L21;
        FragmentActivity r2 = r4.getContext();
        StringBuilder r3 = new StringBuilder();
        r3.append("request refresh error, code:");
        com.yy.appbase.common.l r7 = (com.yy.appbase.common.l) r5;
        r3.append(r7.a());
        r3.append(", msg:");
        r3.append(r7.b());
        ToastUtils.q(r2, r3.toString(), 0);
    L21:
        FriendBroadcastListMoreWindow r8 = r4.b;
        if (r8 == null) goto L29;
        r8.hideAllStatus();
        return;
    }

    private static final void EO(l r1, Boolean r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        if (r2 != null) goto L5;
        boolean r3 = false;
    L6:
        FriendBroadcastListMoreWindow r4 = r1.b;
        if (r4 == null) goto L10;
        r4.setHasMore(r3);
        return;
    L10:
        return;
    L5:
        r3 = r2.booleanValue();
        goto L6
    }

    private static final void FO(l r1, Integer r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        if (r2 != null) goto L6;
    L7:
        FriendBroadcastListMoreWindow r3 = r1.b;
        if (r3 == null) goto L12;
        Intrinsics.checkNotNullExpressionValue(r2, "it");
        r3.ad(r2.intValue());
        return;
    L12:
        return;
    L6:
        if (r2.intValue() != 0) goto L7;
    }

    private final void GO(Bundle r4) {
        if (this.b == null) goto L5;
        BO();
    L5:
        com.yy.hiyo.mvp.base.h r1 = vO();
        Intrinsics.checkNotNullExpressionValue(r1, "mvpContext");
        this.b = new FriendBroadcastListMoreWindow(r1, r4, this);
        this.c = (FriendBroadcastListMorePresenter) vO().getPresenter(FriendBroadcastListMorePresenter.class);
        this.mWindowMgr.r(this.b, true);
    }

    public static /* synthetic */ void xO(l r0, com.yy.appbase.common.m r1) {
        DO(r0, r1);
    }

    public static /* synthetic */ void yO(l r0, Integer r1) {
        FO(r0, r1);
    }

    public static /* synthetic */ void zO(l r0, com.yy.appbase.common.m r1) {
        CO(r0, r1);
    }

    @Override // com.yy.hiyo.channel.module.recommend.friendbroadcast.h0
    @Nullable
    public com.yy.appbase.common.event.b getEventHandler() {
        FriendBroadcastListMorePresenter r0 = this.c;
        if (r0 != null) goto L7;
        return null;
    L7:
        return r0.cf();
    }

    @Override // com.yy.hiyo.channel.module.recommend.friendbroadcast.h0
    public void h() {
        FriendBroadcastListMorePresenter r0 = this.c;
        if (r0 == null) goto L10;
        com.yy.hiyo.channel.module.recommend.friendbroadcast.data.a r1 = r0.bf();
        if (r1 == null) goto L11;
        LiveData<com.yy.appbase.common.m<com.yy.appbase.common.k<PublishedItem>>> r2 = r1.i();
        if (r2 == null) goto L12;
        r2.j(vO().G2(), new k(this));
        return;
    L12:
        return;
    L11:
        return;
    }

    @Override // com.yy.framework.core.b
    public void handleMessage(@Nullable Message r3) {
        if (r3 == null) goto L9;
        int r0 = r3.what;
        if (r0 != com.yy.appbase.a.l.a) goto L7;
        Bundle r4 = r3.getData();
        Intrinsics.checkNotNullExpressionValue(r4, "msg.data");
        GO(r4);
        return;
    L7:
        if (r0 != com.yy.appbase.a.l.b) goto L12;
        BO();
        return;
    L12:
        return;
    L9:
        super.handleMessage(r3);
    }

    @Override // com.yy.hiyo.channel.module.recommend.friendbroadcast.h0
    public void i() {
        FriendBroadcastListMorePresenter r0 = this.c;
        if (r0 == null) goto L10;
        com.yy.hiyo.channel.module.recommend.friendbroadcast.data.a r1 = r0.bf();
        if (r1 == null) goto L11;
        LiveData<com.yy.appbase.common.m<com.yy.appbase.common.k<PublishedItem>>> r2 = r1.k();
        if (r2 == null) goto L12;
        r2.j(vO().G2(), new h(this));
        return;
    L12:
        return;
    L11:
        return;
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowAttach(@Nullable AbstractWindow r3) {
        super.onWindowAttach(r3);
        FriendBroadcastListMorePresenter r4 = this.c;
        if (r4 == null) goto L9;
        com.yy.hiyo.channel.module.recommend.friendbroadcast.data.a r5 = r4.bf();
        if (r5 == null) goto L9;
        androidx.lifecycle.t<Boolean> r6 = r5.e();
        if (r6 == null) goto L9;
        r6.j(vO().G2(), new i(this));
    L9:
        FriendBroadcastListMorePresenter r7 = this.c;
        if (r7 == null) goto L17;
        com.yy.hiyo.channel.module.recommend.friendbroadcast.data.a r8 = r7.bf();
        if (r8 == null) goto L18;
        androidx.lifecycle.t<Integer> r9 = r8.g();
        if (r9 == null) goto L19;
        r9.j(vO().G2(), new j(this));
        return;
    L19:
        return;
    L18:
        return;
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowShown(@Nullable AbstractWindow r2) {
        super.onWindowShown(r2);
        this.d = true;
        com.yy.appbase.common.k<PublishedItem> r3 = this.f;
        if (r3 == null) goto L10;
        FriendBroadcastListMoreWindow r0 = this.b;
        if (r0 == null) goto L7;
        r0.hideAllStatus();
    L7:
        FriendBroadcastListMoreWindow r1 = this.b;
        if (r1 == null) goto L10;
        r1.Yc(r3);
    L10:
        this.f = null;
    }
}
