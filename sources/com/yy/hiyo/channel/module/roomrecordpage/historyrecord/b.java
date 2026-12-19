package com.yy.hiyo.channel.module.roomrecordpage.historyrecord;

import android.os.Message;
import android.text.TextUtils;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.framework.core.m;
import com.yy.framework.core.z;
import com.yy.hiyo.channel.base.bean.ChannelDetailInfo;
import com.yy.hiyo.channel.base.bean.ChannelInfo;
import com.yy.hiyo.channel.base.l;
import com.yy.hiyo.channel.base.service.j;
import com.yy.hiyo.channel.base.service.y;
import com.yy.hiyo.channel.module.roomrecordpage.historyrecord.model.f;
import com.yy.hiyo.mvp.base.r;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class b extends r {

    @NotNull
    private f b;

    public static final class a implements y.c {
        final /* synthetic */ b a;
        final /* synthetic */ com.yy.framework.core.y b;

        a(b r1, com.yy.framework.core.y r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.hiyo.channel.base.service.y.c
        public void a(@Nullable String r1, int r2, @Nullable String r3, @Nullable Exception r4) {
        }

        @Override // com.yy.hiyo.channel.base.service.y.c
        public void b(@Nullable String r7, @Nullable ChannelDetailInfo r8) {
            String r0 = null;
            if (r8 == null) goto L7;
            ChannelInfo r1 = r8.baseInfo;
            if (r1 == null) goto L7;
            Long r2 = Long.valueOf(r1.ownerUid);
        L8:
            long r3 = com.yy.appbase.account.b.n();
            if (r2 == null) goto L20;
            if (r2.longValue() != r3) goto L20;
            if (r8 == null) goto L18;
            ChannelInfo r9 = r8.baseInfo;
            if (r9 == null) goto L18;
            r0 = r9.source;
        L18:
            if (Intrinsics.c("hago.amongus-user", r0) == true) goto L20;
            return;
        L20:
            if (TextUtils.isEmpty(r7) == true) goto L22;
            b.xO(this.a).y(r7);
        L22:
            z.i().l(com.yy.framework.core.y.b(com.yy.appbase.notify.a.X, this.b.b));
            return;
        L7:
            r2 = null;
            goto L8
        }
    }

    public b(@NotNull m r2) {
        Intrinsics.checkNotNullParameter(r2, "env");
        super(r2);
        this.b = new f(getServiceManager());
    }

    public static final /* synthetic */ f xO(b r0) {
        return r0.b;
    }

    @Override // com.yy.framework.core.b
    public void handleMessage(@NotNull Message r3) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.MessageBody.MSG);
        super.handleMessage(r3);
        if (r3.what != com.yy.appbase.a.f.a) goto L8;
        Object r4 = r3.obj;
        Intrinsics.f(r4, "null cannot be cast to non-null type kotlin.String");
        String r5 = (String) r4;
        if (TextUtils.isEmpty(r5) == true) goto L9;
        this.b.j(r5);
        z.i().l(com.yy.framework.core.y.b(com.yy.appbase.notify.a.Y, r5));
        return;
    L9:
        return;
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.t
    public void notify(@NotNull com.yy.framework.core.y r4) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.NOTIFICATION);
        super.notify(r4);
        int r0 = r4.a;
        if (r0 != com.yy.framework.core.e.s) goto L6;
        this.b.h();
        return;
    L6:
        if (r0 != com.yy.appbase.notify.a.H) goto L16;
        Object r1 = r4.b;
        if ((r1 instanceof String) == false) goto L17;
        Intrinsics.f(r1, "null cannot be cast to non-null type kotlin.String");
        l r2 = (l) getServiceManager().U(l.class);
        j r3 = r2.tm((String) r1);
        if (r3 == null) goto L18;
        y r5 = r3.x();
        if (r5 == null) goto L19;
        r5.zb(new a(this, r4));
        return;
    L19:
        return;
    L18:
        return;
    L17:
        return;
    }
}
