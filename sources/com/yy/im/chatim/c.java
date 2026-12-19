package com.yy.im.chatim;

import com.yy.im.chatim.adapter.AbsMsgAdapter;
import com.yy.im.chatim.adapter.RechargeOrderAdapter;
import com.yy.im.chatim.adapter.VoiceMsgAdapter;
import ikxd.msg.MsgInnerType;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class c {

    @NotNull
    private final Map<Integer, AbsMsgAdapter> a;

    @NotNull
    private final Map<Integer, AbsMsgAdapter> b;

    @NotNull
    private final com.yy.im.chatim.adapter.b c;

    public c(@NotNull e r3, @NotNull List<com.yy.hiyo.im.base.e> r4) {
        Intrinsics.checkNotNullParameter(r3, "msgModel");
        Intrinsics.checkNotNullParameter(r4, "listeners");
        this.a = new LinkedHashMap();
        this.b = new LinkedHashMap();
        this.c = new com.yy.im.chatim.adapter.b(r3, r4);
        d(MsgInnerType.kMsgInnerPic.getValue(), new com.yy.im.chatim.adapter.d(r3, r4));
        d(MsgInnerType.kMsgInnerVoice.getValue(), new VoiceMsgAdapter(r3, r4));
        c(66, new com.yy.im.chatim.adapter.c(r3, r4));
        c(26, new RechargeOrderAdapter(r3, r4));
    }

    private final void c(int r2, AbsMsgAdapter r3) {
        Integer r4 = Integer.valueOf(r2);
        this.b.put(r4, r3);
    }

    private final void d(int r2, AbsMsgAdapter r3) {
        Integer r4 = Integer.valueOf(r2);
        this.a.put(r4, r3);
    }

    @Nullable
    public final com.yy.im.chatim.inter.a a(int r3) {
        if (this.b.containsKey(Integer.valueOf(r3)) == false) goto L6;
        return this.b.get(Integer.valueOf(r3));
    L6:
        return this.c;
    }

    @Nullable
    public final com.yy.im.chatim.inter.b b(int r3) {
        if (this.a.containsKey(Integer.valueOf(r3)) == false) goto L6;
        return this.a.get(Integer.valueOf(r3));
    L6:
        return this.c;
    }
}
