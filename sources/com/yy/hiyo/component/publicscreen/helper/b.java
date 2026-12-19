package com.yy.hiyo.component.publicscreen.helper;

import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.hiyo.channel.base.EnterParam;
import com.yy.hiyo.channel.base.l;
import com.yy.hiyo.channel.base.service.j;
import com.yy.hiyo.component.publicscreen.msg.FollowGuideMsg;
import com.yy.yylite.commonbase.hiido.i;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.act.api.lowactive.NotifyFollowGuideMsg;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final class b {

    @NotNull
    public static final b a = null;

    static {
        a = new b();
    }

    private b() {
    }

    public final void a(@NotNull FollowGuideMsg r4, @NotNull String r5) {
        Intrinsics.checkNotNullParameter(r4, "followGuideMsg");
        Intrinsics.checkNotNullParameter(r5, "functionId");
        l r0 = (l) ServiceManagerProxy.getService(l.class);
        if (r0 == null) goto L11;
        j r1 = r0.T0();
        if (r1 == null) goto L11;
        EnterParam r2 = r1.v();
        if (r2 == null) goto L11;
        com.yy.hiyo.channel.base.c r3 = r2.gameInfo;
        if (r3 == null) goto L11;
        String r6 = r3.a;
    L12:
        if (r6 != null) goto L14;
        r6 = "";
    L14:
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20032439").p("function_id", r5).p("room_id", r4.getChanneldId()).p("follow_uid", String.valueOf(r4.getFollowUid())).p("gid", r6));
        return;
    L11:
        r6 = null;
        goto L12
    }

    public final void b(@NotNull NotifyFollowGuideMsg r5) {
        Intrinsics.checkNotNullParameter(r5, "followGuide");
        l r0 = (l) ServiceManagerProxy.getService(l.class);
        if (r0 == null) goto L11;
        j r1 = r0.T0();
        if (r1 == null) goto L11;
        EnterParam r2 = r1.v();
        if (r2 == null) goto L11;
        com.yy.hiyo.channel.base.c r3 = r2.gameInfo;
        if (r3 == null) goto L11;
        String r4 = r3.a;
    L12:
        if (r4 != null) goto L14;
        r4 = "";
    L14:
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20032439").p("function_id", "interactive_follow_show").p("room_id", r5.cid).p("follow_uid", String.valueOf(r5.follow_uid)).p("gid", r4));
        return;
    L11:
        r4 = null;
        goto L12
    }
}
