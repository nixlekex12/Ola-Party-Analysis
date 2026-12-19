package com.yy.im.pushnotify.im;

import android.os.Message;
import android.util.Pair;
import com.yy.appbase.data.ImMessageDBBean;
import com.yy.appbase.kvomodule.module.ImModule;
import com.yy.appbase.notify.NotifyPushToastInfo;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.p1;
import com.yy.framework.core.ui.AbstractWindow;
import com.yy.framework.core.v;
import com.yy.hiyo.emotion.base.emoji.EmojiManager;
import com.yy.hiyo.newhome.v5.HomeNaviType;
import com.yy.hiyo.newhome.v5.NaviItemV5;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
final class ImFloatMsgController$onReceiveImMessage$1 extends Lambda implements Function1<Boolean, Unit> {
    final /* synthetic */ ImMessageDBBean $bean;
    final /* synthetic */ ImFloatMsgController this$0;

    ImFloatMsgController$onReceiveImMessage$1(ImFloatMsgController r1, ImMessageDBBean r2) {
        this.this$0 = r1;
        this.$bean = r2;
        super(1);
    }

    public static /* synthetic */ void a(ImMessageDBBean r0) {
        invoke$lambda$1(r0);
    }

    private static final void invoke$lambda$1(ImMessageDBBean r6) {
        Intrinsics.checkNotNullParameter(r6, "$bean");
        Pair<Integer, Integer> r0 = ((ImModule) com.yy.appbase.kvomodule.e.i(ImModule.class)).l(r6.getSessionId());
        Integer r1 = (Integer) r0.second;
        if (r1 != null) goto L6;
    L8:
        Message r2 = Message.obtain();
        r2.what = com.yy.framework.core.d.SHOW_MESSAGE_TOAST;
        NotifyPushToastInfo r3 = new NotifyPushToastInfo();
        r3.setPushType(6);
        r3.setTargetUid(r6.getUid());
        r3.setPushContent(EmojiManager.INSTANCE.getExpressionString(r6.getContent()));
        r3.setExt("unRead", r0.first);
        r3.setPriority(1);
        r3.setDuration(3000);
        r3.minShowTime = 3000;
        r3.setExt("tags", r6.getTags());
        r2.obj = r3;
        v.r().v(r2);
        return;
    L6:
        if (r1.intValue() != 1) goto L8;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Boolean r1) {
        invoke(r1.booleanValue());
        return Unit.a;
    }

    public final void invoke(boolean r4) {
        if (r4 == false) goto L4;
        return;
    L4:
        AbstractWindow r5 = this.this$0.getCurrentWindow();
        String r0 = null;
        if (r5 == null) goto L7;
        String r6 = r5.getName();
    L8:
        if (r6 != null) goto L11;
        r6 = "";
    L11:
        if (com.yy.appbase.constant.b.c(r6) == false) goto L19;
        NaviItemV5 r7 = ((com.yy.hiyo.newhome.v5.d) ServiceManagerProxy.getService(com.yy.hiyo.newhome.v5.d.class)).M().getSelectedItem();
        if (r7 == null) goto L15;
        HomeNaviType r8 = r7.getType();
    L17:
        if (r8 != HomeNaviType.CHAT) goto L19;
        return;
    L15:
        r8 = null;
    L19:
        AbstractWindow r9 = this.this$0.getCurrentWindow();
        if (r9 == null) goto L22;
        String r10 = r9.getName();
    L24:
        if (p1.k("MessagePage", r10) == true) goto L45;
        AbstractWindow r11 = this.this$0.getCurrentWindow();
        if (r11 == null) goto L28;
        String r12 = r11.getName();
    L30:
        if (p1.k("MatchGame", r12) == true) goto L46;
        AbstractWindow r13 = this.this$0.getCurrentWindow();
        if (r13 == null) goto L34;
        String r14 = r13.getName();
    L36:
        if (p1.k("GameResult", r14) == true) goto L47;
        AbstractWindow r15 = this.this$0.getCurrentWindow();
        if (r15 == null) goto L41;
        r0 = r15.getName();
    L41:
        if (p1.k("GameCoinsWindow", r0) == true) goto L48;
        final ImMessageDBBean r16 = this.$bean;
        u.X(new l(r16), 200);
        return;
    L48:
        return;
    L47:
        return;
    L34:
        r14 = null;
        goto L36
    L46:
        return;
    L28:
        r12 = null;
        goto L30
    L45:
        return;
    L22:
        r10 = null;
        goto L24
    L7:
        r6 = null;
        goto L8
    }
}
