package com.yy.hiyo.search.dfm;

import android.os.Message;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.unifyconfig.config.AabDfmConfig;
import com.yy.base.taskexecutor.u;
import com.yy.framework.core.v;
import com.yy.hiyo.aab.DFM;
import com.yy.hiyo.aab.IDFMService;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes9.dex */
final class FakeSearchLaunchController$handleMessageOnNotInstalled$1 extends Lambda implements Function1<Integer, Unit> {
    final /* synthetic */ Message $msg;

    FakeSearchLaunchController$handleMessageOnNotInstalled$1(Message r1) {
        this.$msg = r1;
        super(1);
    }

    public static /* synthetic */ void a(Message r0) {
        invoke$lambda$0(r0);
    }

    private static final void invoke$lambda$0(Message r1) {
        v.r().v(r1);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Integer r1) {
        invoke(r1.intValue());
        return Unit.a;
    }

    public final void invoke(int r4) {
        if (r4 != 0) goto L4;
    L13:
        final Message r5 = this.$msg;
        u.X(new b(r5), 200);
        return;
    L4:
        if (r4 == 1) goto L13;
        if (r4 == 10) goto L9;
        return;
    L9:
        if (AabDfmConfig.a.a() == false) goto L15;
        IDFMService r6 = (IDFMService) ServiceManagerProxy.getService(IDFMService.class);
        if (r6 == null) goto L16;
        r6.zo(DFM.SEARCH);
        return;
    L16:
        return;
    }
}
