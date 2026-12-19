package com.yy.im.module.room;

import androidx.recyclerview.widget.RecyclerView;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public final class s implements com.yy.weight.utils.a.InterfaceC2729a {

    @NotNull
    public static final a f = null;

    @NotNull
    private final RecyclerView a;
    private final boolean b;

    @NotNull
    private final me.drakeet.multitype.f c;

    @NotNull
    private final com.yy.weight.utils.a d;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        f = new a(null);
    }

    public s(@NotNull RecyclerView r4, boolean r5, @NotNull me.drakeet.multitype.f r6) {
        Intrinsics.checkNotNullParameter(r4, "recycleView");
        Intrinsics.checkNotNullParameter(r6, "adapter");
        this.a = r4;
        this.b = r5;
        this.c = r6;
        com.yy.weight.utils.a r7 = new com.yy.weight.utils.a(0, 1, null);
        this.d = r7;
        r7.q(r4, this);
    }

    @Override // com.yy.weight.utils.a.InterfaceC2729a
    public void T0(int r1, boolean r2, long r3) {
        boolean r4 = false;
        if (r1 >= 0) goto L5;
    L7:
        if (r4 == true) goto L9;
        return;
    L9:
        if ((this.c.s().get(r1) instanceof com.yy.im.model.a) == false) goto L17;
        Object r5 = this.c.s().get(r1);
        Intrinsics.f(r5, "null cannot be cast to non-null type com.yy.im.model.ChatMessageData");
        com.yy.im.model.a r6 = (com.yy.im.model.a) r5;
        com.yy.yylite.commonbase.hiido.a r7 = com.yy.yylite.commonbase.hiido.a.o().d("20026441").p("function_id", "show_message").p("message_id", r6.a.getUuid()).p("jump_url", r6.a.getJumpUrl()).p("push_id", String.valueOf(r6.a.getPushid())).p("from_uid", String.valueOf(r6.a.getUid())).p("message_source", String.valueOf(r6.a.getSource())).p("msg_inner_type", String.valueOf(r6.a.getMsgInnertype()));
        if (this.b == false) goto L13;
        String r8 = "1";
    L14:
        com.yy.yylite.commonbase.hiido.i.O(r7.p("from_push", r8));
        return;
    L13:
        r8 = "0";
        goto L14
    L17:
        return;
    L5:
        if (r1 >= this.c.s().size()) goto L7;
        r4 = true;
        goto L7
    }

    public final void a(@NotNull RecyclerView r2, int r3) {
        Intrinsics.checkNotNullParameter(r2, "recyclerView");
        this.d.onScrollStateChanged(r2, r3);
    }
}
