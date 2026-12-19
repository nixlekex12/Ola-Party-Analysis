package com.yy.im.module.room.refactor.viewmodel;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.data.ImMessageDBBean;
import com.yy.im.chatim.IMContext;
import com.yy.im.chatim.IMViewModel;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class FriendShipVM extends IMViewModel {

    @NotNull
    private final com.yy.im.guide.e f;
    private int g;

    public static final class a implements com.yy.hiyo.im.session.base.interfaces.c {
        final /* synthetic */ FriendShipVM a;

        a(FriendShipVM r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.im.session.base.interfaces.c
        public void a(@NotNull List<Long> r2, @Nullable List<Integer> r3) {
            Intrinsics.checkNotNullParameter(r2, "uids");
            if (r3 != null) goto L5;
        L8:
            boolean r0 = true;
        L9:
            if (r0 == false) goto L11;
            return;
        L11:
            FriendShipVM.ef(this.a, r3.get(0).intValue());
            return;
        L5:
            if (r3.isEmpty() == true) goto L8;
            r0 = false;
            goto L9
        }

        @Override // com.yy.hiyo.im.session.base.interfaces.c
        public void b(@NotNull List<Long> r1, int r2) {
            Intrinsics.checkNotNullParameter(r1, "uids");
        }
    }

    public static final class b implements com.yy.im.chatim.d {
        final /* synthetic */ FriendShipVM a;

        b(FriendShipVM r1) {
            this.a = r1;
        }

        @Override // com.yy.im.chatim.d
        public void a(@NotNull List<com.yy.hiyo.im.base.data.c> r4, @NotNull com.yy.hiyo.im.base.data.c r5) {
            Intrinsics.checkNotNullParameter(r4, "imList");
            Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.MessageBody.MSG);
            com.yy.im.chatim.d.a.a(this, r4, r5);
            ImMessageDBBean r0 = r5.a();
            boolean r1 = false;
            if (r0 != null) goto L5;
        L7:
            if (r1 == false) goto L12;
            com.yy.im.model.a r6 = FriendShipVM.df(this.a).e(r5.a(), this.a.Ye());
            if (r6 == null) goto L13;
            r4.add(r6);
            return;
        L13:
            return;
        L12:
            return;
        L5:
            if (r0.getMsgType() != 40) goto L7;
            r1 = true;
            goto L7
        }

        @Override // com.yy.im.chatim.d
        public void b(@NotNull List<com.yy.hiyo.im.base.data.c> r1, boolean r2) {
            com.yy.im.chatim.d.a.b(this, r1, r2);
        }
    }

    public FriendShipVM() {
        this.f = new com.yy.im.guide.e();
    }

    public static /* synthetic */ void bf(List r0, FriendShipVM r1) {
        gf(r0, r1);
    }

    public static /* synthetic */ void cf(IMContext r0, ImMessageDBBean r1) {
        m808if(r0, r1);
    }

    public static final /* synthetic */ com.yy.im.guide.e df(FriendShipVM r0) {
        return r0.f;
    }

    public static final /* synthetic */ void ef(FriendShipVM r0, int r1) {
        r0.jf(r1);
    }

    private static final void gf(List r4, FriendShipVM r5) {
        Intrinsics.checkNotNullParameter(r4, "$uidList");
        Intrinsics.checkNotNullParameter(r5, "this$0");
        com.yy.framework.core.z.i().l(com.yy.framework.core.y.b(com.yy.hiyo.im.q.t, new com.yy.hiyo.im.session.base.data.f(new a(r5), r4)));
    }

    /* JADX INFO: renamed from: if, reason: not valid java name */
    private static final void m808if(IMContext r1, ImMessageDBBean r2) {
        Intrinsics.checkNotNullParameter(r1, "$mvpContext");
        ImPublicScreenVM r3 = r1.D();
        Intrinsics.checkNotNullExpressionValue(r2, "imMessageDBBean");
        r3.zf(r2);
    }

    private final void jf(int r2) {
        if (1 != r2) goto L5;
        this.g = 1;
        return;
    L5:
        this.g = 2;
    }

    public final void ff(long r2) {
        final ArrayList r0 = new ArrayList();
        r0.add(Long.valueOf(r2));
        com.yy.base.taskexecutor.u.W(new c(r0, this));
    }

    public void hf(@NotNull final IMContext r3) {
        Intrinsics.checkNotNullParameter(r3, "mvpContext");
        super.onInit(r3);
        this.f.i(new d(r3));
        r3.A().sf(new b(this));
    }

    @Override // com.yy.hiyo.mvp.base.BasePresenter
    public /* bridge */ /* synthetic */ void onInit(com.yy.hiyo.mvp.base.h r1) {
        hf((IMContext) r1);
    }
}
