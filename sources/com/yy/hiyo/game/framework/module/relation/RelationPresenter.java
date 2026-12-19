package com.yy.hiyo.game.framework.module.relation;

import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.taskexecutor.j;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.d1;
import com.yy.hiyo.game.base.module.appcallgamemodle.AppNotifyGameDefine;
import com.yy.hiyo.game.framework.core.base.BaseGamePresenter;
import com.yy.hiyo.game.framework.core.base.GameMvpContext;
import com.yy.hiyo.mvp.base.h;
import com.yy.hiyo.relation.base.RelationModuleData;
import com.yy.hiyo.relation.base.b;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public final class RelationPresenter extends BaseGamePresenter {

    @NotNull
    private final com.yy.base.event.kvo.helper.a i;
    private final j j;

    public RelationPresenter() {
        this.i = new com.yy.base.event.kvo.helper.a(this);
        this.j = u.k();
    }

    public static /* synthetic */ void kf(b r0, RelationPresenter r1) {
        lf(r0, r1);
    }

    private static final void lf(b r4, RelationPresenter r5) {
        Intrinsics.checkNotNullParameter(r4, "$notify");
        Intrinsics.checkNotNullParameter(r5, "this$0");
        JSONObject r0 = com.yy.base.utils.json.a.e();
        r0.put("uid", r4.b());
        r0.put("isFollow", r4.c());
        r5.Ye().a(r0, AppNotifyGameDefine.NotifyFollowStatusChange);
    }

    @Override // com.yy.hiyo.game.framework.core.base.BaseGamePresenter
    public void hf(@NotNull GameMvpContext r2) {
        Intrinsics.checkNotNullParameter(r2, "mvpContext");
        super.hf(r2);
        com.yy.hiyo.relation.base.a r3 = (com.yy.hiyo.relation.base.a) ServiceManagerProxy.getService(com.yy.hiyo.relation.base.a.class);
        if (r3 == null) goto L5;
        RelationModuleData r4 = r3.M();
    L6:
        if (r4 == null) goto L9;
        this.i.d(r4);
        return;
    L9:
        return;
    L5:
        r4 = null;
        goto L6
    }

    @Override // com.yy.hiyo.game.framework.core.base.BaseGamePresenter, com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
        this.i.a();
    }

    @Override // com.yy.hiyo.game.framework.core.base.BaseGamePresenter, com.yy.hiyo.mvp.base.BasePresenter
    public /* bridge */ /* synthetic */ void onInit(h r1) {
        hf((GameMvpContext) r1);
    }

    @KvoMethodAnnotation(name = "followOtherNotify", sourceClass = RelationModuleData.class, thread = 1)
    public final void onRelationChanged(@NotNull com.yy.base.event.kvo.b r4) {
        Intrinsics.checkNotNullParameter(r4, "eventIntent");
        if (r4.i() == false) goto L5;
        return;
    L5:
        final b r5 = (b) r4.o();
        if (r5 != null) goto L9;
        return;
    L9:
        if (r5.d() == false) goto L11;
        return;
    L11:
        Runnable r0 = new a(r5, this);
        if (d1.g("relation_change_notify_asyn", true) == false) goto L14;
        this.j.execute(r0, 0);
        return;
    L14:
        r0.run();
    }
}
