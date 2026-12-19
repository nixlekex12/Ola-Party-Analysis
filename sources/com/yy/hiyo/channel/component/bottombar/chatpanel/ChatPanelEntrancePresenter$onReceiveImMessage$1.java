package com.yy.hiyo.channel.component.bottombar.chatpanel;

import com.yy.appbase.data.ImMessageDBBean;
import com.yy.base.taskexecutor.u;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes6.dex */
final class ChatPanelEntrancePresenter$onReceiveImMessage$1 extends Lambda implements Function1<Boolean, Unit> {
    final /* synthetic */ ImMessageDBBean $bean;
    final /* synthetic */ ChatPanelEntrancePresenter this$0;

    ChatPanelEntrancePresenter$onReceiveImMessage$1(ChatPanelEntrancePresenter r1, ImMessageDBBean r2) {
        this.this$0 = r1;
        this.$bean = r2;
        super(1);
    }

    public static /* synthetic */ void a(Map r0) {
        invoke$lambda$1$lambda$0(r0);
    }

    private static final void invoke$lambda$1$lambda$0(Map r4) {
        Intrinsics.checkNotNullParameter(r4, "$it");
        String r5 = com.yy.base.utils.json.a.o(r4);
        com.yy.base.utils.filestorage.b.l().D(true, r5, "key_shield_im_float_msg_uid" + com.yy.appbase.account.b.n());
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Boolean r1) {
        invoke(r1.booleanValue());
        return Unit.a;
    }

    public final void invoke(boolean r5) {
        if (this.this$0.isDestroyed() == false) goto L5;
        return;
    L5:
        if (r5 == false) goto L7;
        return;
    L7:
        final Map r6 = ChatPanelEntrancePresenter.lf(this.this$0);
        if (r6 == null) goto L11;
        r6.put(Long.valueOf(this.$bean.getUid()), Long.valueOf(System.currentTimeMillis()));
        u.q(new c(r6));
    L11:
        if (this.this$0.hf() == true) goto L13;
        return;
    L13:
        ChatPanelEntrancePresenter r7 = this.this$0;
        long r0 = this.$bean.getUid();
        final ChatPanelEntrancePresenter r3 = this.this$0;
        ChatPanelEntrancePresenter.kf(r7, r0, new AnonymousClass2(r3));
    }
}
