package com.yy.hiyo.bbs.bussiness.tag.channels;

import android.os.Message;
import com.yy.hiyo.mvp.base.r;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class a extends r implements m {
    public a(@NotNull com.yy.framework.core.m r2) {
        Intrinsics.checkNotNullParameter(r2, "env");
        super(r2);
    }

    private final void xO(String r4) {
        if (kotlin.text.h.C(r4) == false) goto L5;
        return;
    L5:
        com.yy.hiyo.mvp.base.h r1 = vO();
        Intrinsics.checkNotNullExpressionValue(r1, "mvpContext");
        ChannelsGroupWindow r0 = new ChannelsGroupWindow(r4, r1, this);
        this.mWindowMgr.r(r0, true);
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "bbs_tag_pg_channel_show"));
    }

    @Override // com.yy.framework.core.b
    public void handleMessage(@Nullable Message r3) {
        if (r3 != null) goto L4;
        super.handleMessage(r3);
        return;
    L4:
        if (r3.what != com.yy.appbase.a.s.b) goto L13;
        Object r4 = r3.obj;
        if ((r4 instanceof String) == false) goto L8;
        String r5 = (String) r4;
    L9:
        if (r5 == null) goto L14;
        xO(r5);
        return;
    L14:
        return;
    L8:
        r5 = null;
        goto L9
    }
}
