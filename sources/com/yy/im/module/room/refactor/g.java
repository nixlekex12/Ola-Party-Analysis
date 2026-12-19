package com.yy.im.module.room.refactor;

import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.base.taskexecutor.u;
import com.yy.yylite.commonbase.hiido.i;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public final class g implements com.yy.weight.utils.a.InterfaceC2729a {

    @NotNull
    private final RecyclerView a;

    @NotNull
    private final me.drakeet.multitype.f b;

    @NotNull
    private final com.yy.weight.utils.a c;

    @NotNull
    private final Runnable d;

    public g(@NotNull RecyclerView r6) {
        Intrinsics.checkNotNullParameter(r6, "recycleView");
        this.a = r6;
        RecyclerView.Adapter r0 = r6.getAdapter();
        Intrinsics.f(r0, "null cannot be cast to non-null type me.drakeet.multitype.MultiTypeAdapter");
        this.b = (me.drakeet.multitype.f) r0;
        com.yy.weight.utils.a r1 = new com.yy.weight.utils.a(0, 1, null);
        this.c = r1;
        this.d = new f(this);
        r1.q(r6, this);
    }

    public static /* synthetic */ void a(g r0) {
        d(r0);
    }

    private static final void d(g r2) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        r2.c.onScrollStateChanged(r2.a, 0);
    }

    @Override // com.yy.weight.utils.a.InterfaceC2729a
    public void T0(int r1, boolean r2, long r3) {
        boolean r4 = false;
        if (r1 >= 0) goto L5;
    L7:
        if (r4 == true) goto L9;
        return;
    L9:
        if ((this.b.s().get(r1) instanceof com.yy.im.model.a) == false) goto L13;
        Object r5 = this.b.s().get(r1);
        Intrinsics.f(r5, "null cannot be cast to non-null type com.yy.im.model.ChatMessageData");
        com.yy.im.model.a r6 = (com.yy.im.model.a) r5;
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023781").p("function_id", "message_content_show").p("message_id", r6.a.getUuid()).p(RemoteMessageConst.Notification.CONTENT, r6.a.getContent()).p("message_show_type", String.valueOf(r6.a.getMsgType())).p("content_type", String.valueOf(r6.a.getContentType())).p("send_by_me", String.valueOf(r6.a.isSendByMe())).p("jump_url", r6.a.getJumpUrl()).p("push_id", String.valueOf(r6.a.getPushid())).p("from_uid", String.valueOf(r6.a.getUid())).p("message_source", String.valueOf(r6.a.getSource())).p("msg_inner_type", String.valueOf(r6.a.getMsgInnertype())));
        return;
    L13:
        return;
    L5:
        if (r1 >= this.b.s().size()) goto L7;
        r4 = true;
        goto L7
    }

    public final void b() {
        u.Z(this.d);
        u.X(this.d, 1500);
    }

    public final void c() {
        u.Z(this.d);
    }
}
