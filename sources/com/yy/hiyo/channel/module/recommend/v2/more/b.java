package com.yy.hiyo.channel.module.recommend.v2.more;

import android.os.Message;
import androidx.lifecycle.LiveData;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.hiyo.channel.module.recommend.base.bean.c1;
import com.yy.hiyo.channel.module.recommend.base.bean.d1;
import com.yy.hiyo.channel.module.recommend.base.bean.i1;
import com.yy.hiyo.channel.module.recommend.v2.data.DataBeanFactory;
import com.yy.hiyo.mvp.base.r;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class b extends r implements o {

    @Nullable
    private ChannelListMoreWindow b;

    @NotNull
    private final String c;

    public b(@NotNull com.yy.framework.core.m r2) {
        Intrinsics.checkNotNullParameter(r2, "env");
        super(r2);
        this.c = "ChannelListMoreController";
    }

    private static final void AO(b r4, c1 r5) {
        Intrinsics.checkNotNullParameter(r4, "this$0");
        String r0 = null;
        if (r5 == null) goto L5;
        String r1 = r5.a();
    L7:
        if (r1 != null) goto L9;
    L12:
        boolean r2 = true;
    L13:
        if (r2 == true) goto L20;
        String r3 = r4.c;
        Object[] r6 = new Object[1];
        if (r5 == null) goto L17;
        r0 = r5.a();
    L17:
        r6[0] = r0;
        com.yy.base.logger.m.l(r3, "ChannelCreatePermitPresenter roomId not null:%s", r6);
        ChannelListMoreWindow r7 = r4.b;
        if (r7 == null) goto L33;
    L19:
        r7.setCreateAble(false);
        return;
    L33:
        return;
    L20:
        if (r5 != null) goto L22;
    L24:
        boolean r8 = false;
    L25:
        if (r8 == false) goto L29;
        com.yy.base.logger.m.l(r4.c, "ChannelCreatePermitPresenter isPermit:%s", new Object[]{Boolean.valueOf(r5.c())});
        r7 = r4.b;
        if (r7 != null) goto L19;
        return;
    L29:
        ChannelListMoreWindow r9 = r4.b;
        if (r9 == null) goto L36;
        r9.setCreateAble(true);
        return;
    L36:
        return;
    L22:
        if (r5.c() == true) goto L24;
        r8 = true;
        goto L25
    L9:
        if (kotlin.text.h.C(r1) == true) goto L12;
        r2 = false;
        goto L13
    L5:
        r1 = null;
        goto L7
    }

    public static /* synthetic */ void xO(b r0, c1 r1) {
        AO(r0, r1);
    }

    private final void yO() {
        ChannelListMoreWindow r0 = this.b;
        if (r0 == null) goto L5;
        this.mWindowMgr.p(true, r0);
    L5:
        this.b = null;
    }

    private final void zO(com.yy.hiyo.channel.module.recommend.base.bean.n r4) {
        if (this.b == null) goto L5;
        yO();
    L5:
        com.yy.hiyo.mvp.base.h r1 = vO();
        Intrinsics.checkNotNullExpressionValue(r1, "mvpContext");
        ChannelListMoreWindow r0 = new ChannelListMoreWindow(r1, r4, this);
        this.b = r0;
        this.mWindowMgr.r(r0, true);
        if ((r4 instanceof d1) == false) goto L13;
        com.yy.hiyo.channel.module.recommend.base.i r5 = (com.yy.hiyo.channel.module.recommend.base.i) ServiceManagerProxy.getService(com.yy.hiyo.channel.module.recommend.base.i.class);
        if (r5 == null) goto L14;
        LiveData<c1> r6 = r5.sG();
        if (r6 == null) goto L15;
        r6.j(vO().G2(), new a(this));
        return;
    L15:
        return;
    L14:
        return;
    }

    @Override // com.yy.framework.core.b
    public void handleMessage(@Nullable Message r9) {
        if (r9 == null) goto L24;
        int r0 = r9.what;
        if (r0 != c.b) goto L14;
        Object r1 = r9.obj;
        if ((r1 instanceof com.yy.hiyo.channel.module.recommend.base.bean.n) == false) goto L9;
        Intrinsics.f(r1, "null cannot be cast to non-null type com.yy.hiyo.channel.module.recommend.base.bean.Group");
        zO((com.yy.hiyo.channel.module.recommend.base.bean.n) r1);
        return;
    L9:
        if (r9.getData() != null) goto L11;
        return;
    L11:
        if (r9.getData().containsKey("group_id") == false) goto L28;
        long r2 = r9.getData().getLong("group_id", 0);
        String r3 = r9.getData().getString("group_name", "");
        int r10 = r9.getData().getInt("group_type", 0);
        DataBeanFactory r4 = DataBeanFactory.a;
        Intrinsics.checkNotNullExpressionValue(r3, "name");
        zO(r4.j(r2, r3, r10));
        return;
    L28:
        return;
    L14:
        if (r0 != c.c) goto L17;
        yO();
        return;
    L17:
        if (r0 != c.d) goto L22;
        ChannelListMoreWindow r11 = this.b;
        if (r11 == null) goto L31;
        r11.h();
        return;
    L31:
        return;
    L22:
        if (r0 != c.e) goto L24;
        long r5 = r9.getData().getLong("group_id", 0);
        String r12 = r9.getData().getString("group_name", "");
        i1 r6 = new i1(r5);
        Intrinsics.checkNotNullExpressionValue(r12, "name");
        r6.k(r12);
        zO(r6);
        return;
    L24:
        super.handleMessage(r9);
    }
}
