package com.duowan.hiyo.dress.innner.business.page.entrancedialog.h5;

import com.duowan.hiyo.dress.innner.business.page.entrancedialog.a;
import com.duowan.hiyo.dress.innner.business.send.services.b;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.hiyo.channel.cbase.guide.queue.MutualTaskQueue;
import com.yy.hiyo.channel.cbase.guide.queue.d;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
@SourceDebugExtension
public final class DressActivityH5Presenter extends a {
    public DressActivityH5Presenter(@NotNull MutualTaskQueue r2, @NotNull d r3) {
        Intrinsics.checkNotNullParameter(r2, "taskQueue");
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.MessageBody.PARAM);
        super(r2, r3);
    }

    private final void e() {
        ((b) ServiceManagerProxy.getService(b.class)).tE(new DressActivityH5Presenter$reqDressPop$1(this));
    }

    @Override // com.duowan.hiyo.dress.innner.business.page.entrancedialog.a
    public boolean c() {
        e();
        return true;
    }

    @Override // com.duowan.hiyo.dress.innner.business.page.entrancedialog.a
    public void d() {
    }
}
