package com.yy.im.module.room.refactor.viewmodel;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.data.ImMessageDBBean;
import com.yy.im.chatim.IMContext;
import com.yy.im.chatim.IMViewModel;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class ImPushVM extends IMViewModel implements com.yy.framework.core.t {

    @NotNull
    public static final a h = null;
    private boolean f;
    private int g;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements com.yy.im.chatim.d {
        final /* synthetic */ ImPushVM a;
        final /* synthetic */ IMContext b;

        b(ImPushVM r1, IMContext r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.im.chatim.d
        public void a(@NotNull List<com.yy.hiyo.im.base.data.c> r2, @NotNull com.yy.hiyo.im.base.data.c r3) {
            Intrinsics.checkNotNullParameter(r2, "imList");
            Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.MessageBody.MSG);
            com.yy.im.chatim.d.a.a(this, r2, r3);
            ImPushVM.ef(this.a, true);
        }

        @Override // com.yy.im.chatim.d
        public void b(@NotNull List<com.yy.hiyo.im.base.data.c> r2, boolean r3) {
            Intrinsics.checkNotNullParameter(r2, "imList");
            if (ImPushVM.cf(this.a) == false) goto L5;
        L9:
            ImPushVM.ff(this.a, r2.size());
            return;
        L5:
            if (r2.size() < 4) goto L9;
            if (ImPushVM.df(this.a) == false) goto L9;
            ImMessageDBBean r4 = ImPushVM.bf(this.a);
            this.b.r().cg();
            this.b.A().qf(r4);
            r2.add(new com.yy.im.model.a(r4));
            ImPushVM.ef(this.a, true);
            goto L9
        }
    }

    static {
        h = new a(null);
    }

    public ImPushVM() {
    }

    public static final /* synthetic */ ImMessageDBBean bf(ImPushVM r0) {
        return r0.gf();
    }

    public static final /* synthetic */ boolean cf(ImPushVM r0) {
        return r0.f;
    }

    public static final /* synthetic */ boolean df(ImPushVM r0) {
        return r0.hf();
    }

    public static final /* synthetic */ void ef(ImPushVM r0, boolean r1) {
        r0.f = r1;
    }

    public static final /* synthetic */ void ff(ImPushVM r0, int r1) {
        r0.g = r1;
    }

    private final ImMessageDBBean gf() {
        long r0 = System.currentTimeMillis();
        ImMessageDBBean r2 = new ImMessageDBBean();
        r2.setContent(Xe().getString(R.string.push_pemission_tips));
        r2.setMsgType(11);
        r2.setSessionId(com.yy.hiyo.im.v.e(com.yy.appbase.account.b.n(), Ye()));
        r2.setSendTime(r0);
        r2.setClientSendTime(r0);
        return r2;
    }

    private final boolean hf() {
        androidx.core.app.u0 r0 = androidx.core.app.u0.d(Xe());
        Intrinsics.checkNotNullExpressionValue(r0, "from(mContext)");
        boolean r1 = r0.a();
        com.yy.base.logger.m.l("IMViewModel", "areNotificationsEnabled: " + r1, new Object[0]);
        return !r1;
    }

    /* JADX INFO: renamed from: if, reason: not valid java name */
    public void m818if(@NotNull IMContext r3) {
        Intrinsics.checkNotNullParameter(r3, "mvpContext");
        super.onInit(r3);
        com.yy.framework.core.z.i().p(com.yy.hiyo.im.q.f, this);
        r3.A().sf(new b(this, r3));
    }

    @Override // com.yy.framework.core.t
    public void notify(@Nullable com.yy.framework.core.y r5) {
        if (r5 != null) goto L5;
        return;
    L5:
        if (r5.a != com.yy.hiyo.im.q.f) goto L14;
        int r6 = this.g + 1;
        this.g = r6;
        if (this.f == false) goto L9;
        return;
    L9:
        if (r6 >= 4) goto L11;
        return;
    L11:
        if (hf() == false) goto L17;
        ImMessageDBBean r7 = gf();
        this.f = true;
        ImMsgVM.pf(getMvpContext().A(), new com.yy.im.model.a(r7), false, 2, null);
        return;
    L17:
        return;
    }

    @Override // com.yy.hiyo.mvp.base.BasePresenter
    public /* bridge */ /* synthetic */ void onInit(com.yy.hiyo.mvp.base.h r1) {
        m818if((IMContext) r1);
    }
}
