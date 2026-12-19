package com.yy.hiyo.component.publicscreen.transform;

import biz.IMSecType;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.hiyo.channel.base.bean.MsgSection;
import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import com.yy.hiyo.component.publicscreen.msg.ChannelLevelBean;
import com.yy.hiyo.component.publicscreen.msg.ChannelLevelMsg;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.ymicro.srv.fmgrowup.ISTGrowUpMsg;
import net.ihago.ymicro.srv.fmgrowup.MsgLevelUp;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@SourceDebugExtension
public final class j extends d {
    public j() {
    }

    @NotNull
    public ChannelLevelMsg f(@NotNull String r6, @NotNull BaseImMsg r7) {
        Intrinsics.checkNotNullParameter(r6, RemoteMessageConst.MSGID);
        Intrinsics.checkNotNullParameter(r7, "msgItem");
        ChannelLevelMsg r8 = new ChannelLevelMsg(r7);
        List<MsgSection> r9 = r7.getSections();
        Intrinsics.checkNotNullExpressionValue(r9, "msgItem.sections");
        Iterator<T> r10 = r9.iterator();
    L3:
        int r1 = 0;
        Integer r2 = null;
        if (r10.hasNext() == false) goto L11;
        Object r0 = r10.next();
        if (((MsgSection) r0).getType() != IMSecType.IST_FM_GROWUP_MSG.getValue()) goto L8;
        boolean r3 = true;
    L9:
        if (r3 == false) goto L3;
    L12:
        MsgSection r4 = (MsgSection) r0;
        if (r4 == null) goto L23;
        ISTGrowUpMsg r11 = (ISTGrowUpMsg) com.yy.base.utils.json.a.j(r4.getContent(), ISTGrowUpMsg.class);
        if (r11 == null) goto L19;
        MsgLevelUp r12 = r11.msg_levelup;
        if (r12 == null) goto L19;
        r2 = r12.new_level;
    L19:
        if (r2 == null) goto L22;
        Intrinsics.checkNotNullExpressionValue(r2, "growUpMsg?.msg_levelup?.new_level ?: 0");
        r1 = r2.intValue();
    L22:
        r8.setBean(new ChannelLevelBean(r1));
    L23:
        return r8;
    L8:
        r3 = false;
        goto L9
    L11:
        r0 = null;
        goto L12
    }
}
