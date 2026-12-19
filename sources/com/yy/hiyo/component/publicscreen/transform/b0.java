package com.yy.hiyo.component.publicscreen.transform;

import com.yy.hiyo.channel.base.bean.MsgSection;
import com.yy.hiyo.channel.cbase.publicscreen.msg.IndieGameMsg;
import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class b0 extends d {
    public b0() {
    }

    private final void g(IndieGameMsg r3) {
        r3.setValid(false);
        List<MsgSection> r0 = r3.getSections();
        Intrinsics.checkNotNullExpressionValue(r0, "msg.sections");
        MsgSection r1 = (MsgSection) kotlin.collections.r.j0(r0);
        if (r1 == null) goto L12;
        String r2 = r1.getContent();
        if (r2 == null) goto L13;
        com.yy.hiyo.channel.cbase.publicscreen.msg.e r4 = (com.yy.hiyo.channel.cbase.publicscreen.msg.e) com.yy.base.utils.json.a.j(r2, com.yy.hiyo.channel.cbase.publicscreen.msg.e.class);
        r3.setInviteData(r4);
        if (r4 != null) goto L9;
        return;
    L9:
        if (r4.d() == false) goto L15;
        r3.setValid(true);
        return;
    L15:
        return;
    L13:
        return;
    }

    @NotNull
    public BaseImMsg f(@Nullable String r1, @Nullable BaseImMsg r2) {
        IndieGameMsg r3 = new IndieGameMsg(r2);
        g(r3);
        return r3;
    }
}
