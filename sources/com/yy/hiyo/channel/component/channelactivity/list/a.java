package com.yy.hiyo.channel.component.channelactivity.list;

import android.os.Message;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.framework.core.m;
import com.yy.hiyo.cactivity.base.service.d;
import com.yy.hiyo.channel.b;
import com.yy.hiyo.mvp.base.r;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class a extends r {
    public a(@NotNull m r2) {
        Intrinsics.checkNotNullParameter(r2, "env");
        super(r2);
    }

    @Override // com.yy.framework.core.b
    public void handleMessage(@NotNull Message r3) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.MessageBody.MSG);
        super.handleMessage(r3);
        if (r3.what != b.B) goto L6;
        Object r4 = r3.obj;
        Intrinsics.f(r4, "null cannot be cast to non-null type com.yy.hiyo.channel.activity.OpenActivityListParams");
        ((d) ServiceManagerProxy.getService(d.class)).F3().c(new com.yy.hiyo.cactivity.base.param.d(((com.yy.hiyo.channel.activity.a) r4).a()));
        return;
    }
}
