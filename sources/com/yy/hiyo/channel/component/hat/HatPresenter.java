package com.yy.hiyo.channel.component.hat;

import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.hiyo.channel.base.bean.SeatData;
import com.yy.hiyo.channel.cbase.context.BaseChannelPresenter;
import com.yy.hiyo.channel.cbase.model.bean.RoomData;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.r;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class HatPresenter extends BaseChannelPresenter<com.yy.hiyo.channel.cbase.c, com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c>> {

    @SourceDebugExtension
    public static final class a implements c.a {
        final /* synthetic */ HatPresenter a;

        a(HatPresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.component.hat.c.a
        @NotNull
        public List<Long> a() {
            RoomData r0 = this.a.df();
            if (r0 == null) goto L10;
            SeatData r1 = r0.getSeatData();
            if (r1 == null) goto L10;
            List<Long> r2 = r1.getSeatUidsList();
            if (r2 == null) goto L10;
            Iterable r3 = r.X0(r2);
            if (r3 == null) goto L10;
        L11:
            ArrayList r4 = new ArrayList();
            Iterator r5 = r3.iterator();
        L13:
            if (r5.hasNext() == false) goto L20;
            Object r6 = r5.next();
            Long r7 = (Long) r6;
            Intrinsics.checkNotNullExpressionValue(r7, "it");
            if (r7.longValue() <= 0) goto L17;
            boolean r8 = true;
        L18:
            if (r8 == false) goto L13;
            r4.add(r6);
            goto L13
        L17:
            r8 = false;
            goto L18
        L20:
            return r4;
        L10:
            r3 = new ArrayList();
            goto L11
        }
    }

    public HatPresenter() {
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.channel.cbase.context.d
    public void Fc(@NotNull com.yy.hiyo.channel.cbase.c r2, boolean r3) {
        Intrinsics.checkNotNullParameter(r2, "page");
        super.Fc(r2, r3);
        if (r3 == true) goto L6;
        ((c) ServiceManagerProxy.getService(c.class)).rL(e(), new a(this));
        return;
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        ((c) ServiceManagerProxy.getService(c.class)).destroy();
        super.onDestroy();
    }
}
