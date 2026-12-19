package com.yy.hiyo.im.base.data;

import com.yy.appbase.data.ImMessageDBBean;
import com.yy.hiyo.im.base.data.a;
import com.yy.hiyo.im.base.data.b;
import com.yy.hiyo.im.base.o;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public abstract class g<CONTENT extends a, PUSH extends b> implements d {

    @Nullable
    private CONTENT a;

    @Nullable
    private PUSH b;
    private boolean c;

    @Nullable
    private ImMessageDBBean d;

    public g() {
        this.c = true;
    }

    @NotNull
    public final ImMessageDBBean b(@NotNull o r4) {
        Intrinsics.checkNotNullParameter(r4, "item");
        ImMessageDBBean r0 = new ImMessageDBBean();
        r0.setSessionId(r4.n());
        r0.setSendByMe(false);
        r0.setClientSendTime(r4.l());
        r0.setSendTime(r4.l());
        String r1 = r4.m();
        Intrinsics.checkNotNullExpressionValue(r1, "item.seq");
        r0.setMsgId(Long.parseLong(r1));
        r0.setContent(r4.d());
        r0.setToUserId(r4.b());
        return r0;
    }

    public final void c(@Nullable CONTENT r1) {
        this.a = r1;
    }

    public void d(@Nullable ImMessageDBBean r1) {
        this.d = r1;
    }

    public final void e(@Nullable PUSH r1) {
        this.b = r1;
    }
}
