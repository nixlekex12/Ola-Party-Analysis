package com.yy.hiyo.channel.component.channelactivity.detail;

import android.os.Message;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.framework.core.m;
import com.yy.hiyo.cactivity.base.service.d;
import com.yy.hiyo.mvp.base.r;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class a extends r {

    @NotNull
    private final String b;

    public a(@NotNull m r2) {
        Intrinsics.checkNotNullParameter(r2, "env");
        super(r2);
        this.b = "ActivityDetailController";
    }

    @Override // com.yy.framework.core.b
    public void handleMessage(@NotNull Message r6) {
        Intrinsics.checkNotNullParameter(r6, RemoteMessageConst.MessageBody.MSG);
        super.handleMessage(r6);
        if (r6.what != com.yy.appbase.a.d.V0) goto L6;
        Object r7 = r6.obj;
        Intrinsics.f(r7, "null cannot be cast to non-null type com.yy.hiyo.channel.base.service.channelpartyactivity.ActivityDetailEnterParam");
        com.yy.hiyo.channel.base.service.channelpartyactivity.a r8 = (com.yy.hiyo.channel.base.service.channelpartyactivity.a) r7;
        String r0 = r8.b();
        String r1 = r8.a();
        int r9 = r8.c();
        ((d) ServiceManagerProxy.getService(d.class)).VG().b(r1, 0);
        com.yy.base.logger.m.l(this.b, "enter activity detail page source: " + r9 + " , cid: " + r0, new Object[0]);
        return;
    }
}
