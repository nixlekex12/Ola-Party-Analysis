package com.yy.appbase.aab;

import android.os.Message;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.framework.core.v;
import com.yy.hiyo.aab.DFMInfo;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes5.dex */
final class DMFLaunchController$handleMessageOnNotInstalled$1 extends Lambda implements Function1<Boolean, Unit> {
    final /* synthetic */ DFMInfo $dfmInfo;
    final /* synthetic */ Message $msg;

    DMFLaunchController$handleMessageOnNotInstalled$1(DFMInfo r1, Message r2) {
        this.$dfmInfo = r1;
        this.$msg = r2;
        super(1);
    }

    public static /* synthetic */ void a(Message r0) {
        invoke$lambda$0(r0);
    }

    private static final void invoke$lambda$0(Message r1) {
        v.r().v(r1);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Boolean r1) {
        invoke(r1.booleanValue());
        return Unit.a;
    }

    public final void invoke(boolean r4) {
        if (r4 == false) goto L5;
        m.l("DMFLaunchController", "handleMessage: " + this.$dfmInfo.getDfm() + " 安装成功", new Object[0]);
        final Message r5 = this.$msg;
        u.X(new a(r5), 200);
        return;
    L5:
        m.d("DMFLaunchController", "handleMessage: 安装失败", new Object[0]);
    }
}
