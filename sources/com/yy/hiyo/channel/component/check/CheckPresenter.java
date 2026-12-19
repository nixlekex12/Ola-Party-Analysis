package com.yy.hiyo.channel.component.check;

import com.live.party.R;
import com.yy.appbase.ui.dialog.l;
import com.yy.appbase.ui.toast.a;
import com.yy.base.utils.p1;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.framework.core.t;
import com.yy.framework.core.ui.dialog.frame.h;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import com.yy.hiyo.channel.cbase.c;
import com.yy.hiyo.channel.cbase.context.BaseChannelPresenter;
import com.yy.hiyo.channel.v2;
import ikxd.informAgainst.RoomDynamicPunishNotify;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class CheckPresenter extends BaseChannelPresenter<c, com.yy.hiyo.channel.cbase.context.c<c>> implements t {
    public CheckPresenter() {
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter
    /* JADX INFO: renamed from: if */
    public void mo751if(@NotNull com.yy.hiyo.channel.cbase.context.c<c> r2) {
        Intrinsics.checkNotNullParameter(r2, "mvpContext");
        super.mo751if(r2);
        z.i().p(v2.e, this);
        z.i().p(v2.f, this);
    }

    @Override // com.yy.framework.core.t
    public void notify(@Nullable y r6) {
        if (r6 != null) goto L4;
        return;
    L4:
        int r0 = r6.a;
        if (r0 != v2.e) goto L12;
        if ((r6.b instanceof String) == false) goto L19;
        String r1 = e();
        Object r7 = r6.b;
        Intrinsics.f(r7, "null cannot be cast to non-null type kotlin.String");
        if (p1.k(r1, (String) r7) == false) goto L20;
        a.b(x0.k(R.string.tips_audio_warn), 5000, (w0.f() / 2) - w0.d(100.0f), false);
        return;
    L20:
        return;
    L19:
        return;
    L12:
        if (r0 == v2.f) goto L14;
        return;
    L14:
        if ((r6.b instanceof RoomDynamicPunishNotify) == false) goto L23;
        String r2 = e();
        Object r3 = r6.b;
        Intrinsics.f(r3, "null cannot be cast to non-null type ikxd.informAgainst.RoomDynamicPunishNotify");
        if (p1.k(r2, ((RoomDynamicPunishNotify) r3).c_id) == false) goto L24;
        h r4 = new h(((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext());
        l.c r5 = l.c();
        Object r8 = r6.b;
        Intrinsics.f(r8, "null cannot be cast to non-null type ikxd.informAgainst.RoomDynamicPunishNotify");
        r4.x(r5.p(((RoomDynamicPunishNotify) r8).msg).k(false).l(false).j());
        return;
    L24:
        return;
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
        z.i().t(v2.e, this);
        z.i().t(v2.f, this);
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public /* bridge */ /* synthetic */ void onInit(com.yy.hiyo.mvp.base.h r1) {
        mo751if((com.yy.hiyo.channel.cbase.context.c) r1);
    }
}
