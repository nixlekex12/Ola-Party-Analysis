package com.yy.hiyo.component.publicscreen.transform;

import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import com.yy.hiyo.component.publicscreen.msg.RoomActivityMsg;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.channel.srv.callact.ActMsg;
import net.ihago.channel.srv.callact.Uri;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class s0 extends d {
    public s0() {
    }

    private final void g(RoomActivityMsg r4) {
        r4.setChannelActivityBean((ActMsg) com.yy.base.utils.json.a.j(r4.getSections().get(0).getContent(), ActMsg.class));     // Catch: Exception -> L17
        if (r4.getChannelActivityBean() == null) goto L15;
        ActMsg r1 = r4.getChannelActivityBean();     // Catch: Exception -> L17
        Intrinsics.e(r1);     // Catch: Exception -> L17
        Integer r2 = r1.uri;     // Catch: Exception -> L17
        int r3 = Uri.UriActCreate.getValue();     // Catch: Exception -> L17
        if (r2 != null) goto L9;
    L10:
        ActMsg r5 = r4.getChannelActivityBean();     // Catch: Exception -> L17
        Intrinsics.e(r5);     // Catch: Exception -> L17
        Integer r6 = r5.uri;     // Catch: Exception -> L17
        int r7 = Uri.UriActBook.getValue();     // Catch: Exception -> L17
        if (r6 == null) goto L15;
        if (r6.intValue() != r7) goto L15;
        return;
    L9:
        if (r2.intValue() != r3) goto L10;
        return;
    L15:
        r4.setValid(false);     // Catch: Exception -> L17
        return;
    L17:
        e = move-exception;
        if (com.yy.base.utils.g.e() == true) goto L22;
        com.yy.base.logger.m.w("RoomActivityMsgTransform", e.toString(), new Object[0]);
        return;
    L22:
        throw e;
    }

    @Nullable
    public BaseImMsg f(@Nullable String r1, @Nullable BaseImMsg r2) {
        Intrinsics.e(r2);
        RoomActivityMsg r3 = new RoomActivityMsg(r2);
        g(r3);
        return r3;
    }
}
