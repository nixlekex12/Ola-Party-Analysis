package com.yy.hiyo.component.publicscreen.transform;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.base.utils.p1;
import com.yy.hiyo.channel.base.bean.MsgSection;
import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import com.yy.hiyo.component.publicscreen.msg.KtvBbsMsg;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public final class e0 extends d {

    @NotNull
    private final String a;

    public e0() {
        this.a = "KtvBbsMsgTransform";
    }

    private final void g(KtvBbsMsg r7) {
        List<MsgSection> r0 = r7.getSections();
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.isEmpty() == true) goto L18;
        MsgSection r1 = r0.get(0);
        if (r1 == null) goto L19;
        String r2 = r1.getContent();
        com.yy.base.logger.m.l(this.a, "ktv bbs msg content:%s", new Object[]{r2});
        if (p1.G(r2) == false) goto L20;
        JSONObject r3 = com.yy.base.utils.json.a.f(r2);     // Catch: JSONException -> L12
        String r4 = r3.optString("songName");     // Catch: JSONException -> L12
        String r5 = r3.optString("postId");     // Catch: JSONException -> L12
        r7.setSongName(r4);     // Catch: JSONException -> L12
        r7.setPostId(r5);     // Catch: JSONException -> L12
        return;
    L12:
        e = move-exception;
        e.printStackTrace();
        com.yy.base.logger.m.d(this.a, "ktv bbs msg parse error!!!content:%s", new Object[]{r2});
        return;
    L20:
        return;
    L19:
        return;
    }

    @NotNull
    public BaseImMsg f(@NotNull String r2, @NotNull BaseImMsg r3) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.MSGID);
        Intrinsics.checkNotNullParameter(r3, "msgItem");
        KtvBbsMsg r4 = new KtvBbsMsg(r3);
        g(r4);
        return r4;
    }
}
