package com.duowan.hiyo.dress.innner.business.page.entrancedialog.receive;

import com.duowan.hiyo.dress.innner.business.page.entrancedialog.a;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.hiyo.channel.cbase.guide.queue.MutualTaskQueue;
import com.yy.hiyo.channel.cbase.guide.queue.d;
import com.yy.hiyo.proto.l;
import com.yy.hiyo.proto.p0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.money.api.dressup.GetLatestRecvReq;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
@SourceDebugExtension
public final class DressReceivePresenter extends a {
    public DressReceivePresenter(@NotNull MutualTaskQueue r2, @NotNull d r3) {
        Intrinsics.checkNotNullParameter(r2, "taskQueue");
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.MessageBody.PARAM);
        super(r2, r3);
    }

    private final void e() {
        long r0 = com.yy.appbase.account.a.a().getLong("key_show_receiver_dress_prop_ts", 0);
        p0.a r2 = p0.a;
        Object r3 = net.ihago.money.api.dressup.a.class.newInstance();
        Intrinsics.checkNotNullExpressionValue(r3, "T::class.java.newInstance()");
        GetLatestRecvReq r1 = new GetLatestRecvReq.Builder().last_ts(Long.valueOf(r0)).build();
        Intrinsics.checkNotNullExpressionValue(r1, "Builder().last_ts(lastTs).build()");
        ((net.ihago.money.api.dressup.a) ((l) r3)).j(r1).a().a(new DressReceivePresenter$reqLatestReceiveDress$1(this)).a(new DressReceivePresenter$reqLatestReceiveDress$2(this));
    }

    @Override // com.duowan.hiyo.dress.innner.business.page.entrancedialog.a
    public boolean c() {
        e();
        return true;
    }

    @Override // com.duowan.hiyo.dress.innner.business.page.entrancedialog.a
    public void d() {
        a();
    }
}
