package com.yy.hiyo.channel.module.endpage.viewmodel;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.base.logger.m;
import com.yy.hiyo.channel.module.endpage.ChannelEndPageModel;
import com.yy.hiyo.mvp.base.BasePresenter;
import com.yy.hiyo.mvp.base.h;
import common.Result;
import kotlin.Pair;
import kotlin.collections.r;
import kotlin.j;
import kotlin.jvm.internal.Intrinsics;
import kotlin.k;
import net.ihago.money.api.anchorlevel.GetShowAnchorCurrentLiveCharmRes;
import net.ihago.money.api.starry.GetLiveResultRes;
import net.ihago.money.api.starry.TaskResult;
import net.ihago.money.api.starry.TaskType;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class EndVM extends BasePresenter<EndContext> {

    @NotNull
    private final ChannelEndPageModel a;

    @NotNull
    private final com.yy.appbase.safelivedata.a<Boolean> b;

    @NotNull
    private final j c;

    @NotNull
    private final com.yy.appbase.safelivedata.a<com.yy.hiyo.channel.module.endpage.data.b> d;

    @NotNull
    private final com.yy.appbase.safelivedata.a<GetLiveResultRes> f;

    @NotNull
    private Pair<GetShowAnchorCurrentLiveCharmRes, GetLiveResultRes> g;

    public EndVM() {
        this.a = new ChannelEndPageModel();
        this.b = new com.yy.appbase.safelivedata.a();
        this.c = k.b(new EndVM$starVM$2(this));
        this.d = new com.yy.appbase.safelivedata.a();
        this.f = new com.yy.appbase.safelivedata.a();
        this.g = new Pair(null, null);
    }

    public static /* synthetic */ void Xe(EndVM r0, Boolean r1) {
        cf(r0, r1);
    }

    public static final /* synthetic */ void Ye(EndVM r0) {
        r0.bf();
    }

    public static final /* synthetic */ Pair Ze(EndVM r0) {
        return r0.g;
    }

    public static final /* synthetic */ void af(EndVM r0, Pair r1) {
        r0.g = r1;
    }

    private final void bf() {
        m.l("EndVM", "checkCombineData " + this.g.getFirst() + ", " + this.g.getSecond(), new Object[0]);
        if (this.g.getFirst() != null) goto L5;
        return;
    L5:
        if (this.g.getSecond() == null) goto L9;
        cc().ef().j(mo770getLifeCycleOwner(), new a(this));
        return;
    }

    private static final void cf(EndVM r8, Boolean r9) {
        Intrinsics.checkNotNullParameter(r8, "this$0");
        GetLiveResultRes r0 = r8.g.getSecond();
        if (r0 == null) goto L7;
        Result r1 = r0.result;
        if (r1 == null) goto L7;
        Long r2 = r1.errcode;
    L8:
        m.l("EndVM", "checkCombineData isOpen " + r9 + ", " + r2 + ", " + r8.g.getFirst() + ", " + r8.g.getSecond(), new Object[0]);
        if (com.yy.appbase.extension.a.a(r9) == true) goto L11;
    L18:
        m.l("EndVM", "checkCombineData 使用 旧接口 数据", new Object[0]);
        com.yy.hiyo.channel.module.endpage.data.b r10 = r8.getMvpContext().g();
        GetShowAnchorCurrentLiveCharmRes r3 = r8.g.getFirst();
        Intrinsics.f(r3, "null cannot be cast to non-null type net.ihago.money.api.anchorlevel.GetShowAnchorCurrentLiveCharmRes");
        GetShowAnchorCurrentLiveCharmRes r4 = r3;
        GetLiveResultRes r11 = new GetLiveResultRes.Builder().add_jin_dou(Long.valueOf(CommonExtensionsKt.p(r4.video_beans))).add_jin_dou_today(Long.valueOf(CommonExtensionsKt.p(r4.today_total_beans))).task_results(r.p(new TaskResult[]{new TaskResult(Integer.valueOf(TaskType.TASK_RECEIVE_GIFT.getValue()), Long.valueOf(CommonExtensionsKt.p(r4.charm))), new TaskResult(Integer.valueOf(TaskType.TASK_FANS.getValue()), Long.valueOf(CommonExtensionsKt.o(Integer.valueOf(r10.m())))), new TaskResult(Integer.valueOf(TaskType.TASK_LIVE_TIME.getValue()), Long.valueOf(CommonExtensionsKt.o(Integer.valueOf(r10.n()))))})).build();
    L19:
        r8.cc().ff(r11.info);
        r8.df().q(r11);
        return;
    L11:
        if (r2 == null) goto L18;
        if (r2.longValue() != 0) goto L18;
        m.l("EndVM", "checkCombineData 使用 新接口 数据", new Object[0]);
        r11 = r8.g.getSecond();
        if (r11 != null) goto L19;
        return;
    L7:
        r2 = null;
        goto L8
    }

    private final void gf(String r3) {
        this.a.d(r3, new EndVM$requestLiveInfo$1(this));
    }

    @NotNull
    public StarInfoVM cc() {
        Object r0 = this.c.getValue();
        Intrinsics.checkNotNullExpressionValue(r0, "<get-starVM>(...)");
        return (StarInfoVM) r0;
    }

    @NotNull
    public com.yy.appbase.safelivedata.a<GetLiveResultRes> df() {
        return this.f;
    }

    @NotNull
    public com.yy.appbase.safelivedata.a<com.yy.hiyo.channel.module.endpage.data.b> ef() {
        return this.d;
    }

    public void ff(@NotNull EndContext r2) {
        Intrinsics.checkNotNullParameter(r2, "mvpContext");
        super.onInit(r2);
        if (r2.i() == false) goto L5;
        gf(r2.h().a());
    L5:
        ef().q(r2.g());
    }

    public final void hf(@NotNull GetShowAnchorCurrentLiveCharmRes r4) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.DATA);
        m.l("EndVM", "setLiveCharmRes " + r4, new Object[0]);
        this.g = new Pair(r4, this.g.getSecond());
        bf();
    }

    @Override // com.yy.hiyo.mvp.base.BasePresenter
    public /* bridge */ /* synthetic */ void onInit(h r1) {
        ff((EndContext) r1);
    }
}
