package com.yy.hiyo.channel.cbase.publicscreen;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.g0;
import com.yy.base.logger.m;
import com.yy.base.utils.p1;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.cbase.publicscreen.msg.ImageMsg;
import com.yy.hiyo.channel.cbase.publicscreen.msg.PureTextMsg;
import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class d {

    @NotNull
    public static final d a = null;

    static {
        a = new d();
    }

    private d() {
    }

    @NotNull
    public final String a(@NotNull BaseImMsg r4) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.MessageBody.MSG);
        String r0 = ((g0) ServiceManagerProxy.getService(g0.class)).u3(r4.getFrom()).nick;     // Catch: Exception -> L14
        Intrinsics.checkNotNullExpressionValue(r0, "serviceOf<IUserInfoServi…etUserInfo(msg.from).nick");     // Catch: Exception -> L14
        String r1 = r0 + ": ";     // Catch: Exception -> L14
        if ((r4 instanceof PureTextMsg) == false) goto L7;
        r1 = r1 + ((PureTextMsg) r4).getMsgText();     // Catch: Exception -> L14
    L10:
        if (r1.length() <= 50) goto L13;
        return p1.b0(r1, 50) + 8230;
    L13:
        return r1;
    L7:
        if ((r4 instanceof ImageMsg) == false) goto L10;
        r1 = r1 + x0.k(R.string.img_tag);     // Catch: Exception -> L14
    L14:
        e = move-exception;
        m.d("QuoteMsgTool", "generateQuoteText error: " + kotlin.e.b(e), new Object[0]);
        return "";
    }
}
