package com.yy.hiyo.channel.plugins.voiceroom.plugin.interactivegame;

import biz.IMSecType;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.hiyo.channel.base.bean.MsgSection;
import com.yy.hiyo.channel.component.interactivegame.AbsInteractiveGamePresenter;
import com.yy.hiyo.channel.plugins.voiceroom.plugin.game.GamePlayPresenter;
import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import com.yy.hiyo.game.base.module.appcallgamemodle.AppNotifyGameDefine;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.h;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class InteractiveGamePresenter extends AbsInteractiveGamePresenter {
    public InteractiveGamePresenter() {
    }

    @Override // com.yy.hiyo.channel.component.interactivegame.AbsInteractiveGamePresenter
    public void jf(@NotNull BaseImMsg r5) {
        Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.MessageBody.MSG);
        if (((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).isDestroy() == false) goto L5;
        return;
    L5:
        List<MsgSection> r6 = r5.getSections();
        Intrinsics.checkNotNullExpressionValue(r6, "msg.sections");
        Iterator<T> r7 = r6.iterator();
    L6:
        String r1 = null;
        if (r7.hasNext() == false) goto L14;
        Object r0 = r7.next();
        if (((MsgSection) r0).getType() != IMSecType.IST_TEXT.getValue()) goto L11;
        boolean r2 = true;
    L12:
        if (r2 == false) goto L6;
    L15:
        MsgSection r3 = (MsgSection) r0;
        if (r3 == null) goto L18;
        r1 = r3.getContent();
    L18:
        if (r1 != null) goto L20;
        r1 = "";
    L20:
        String r8 = ((com.yy.hiyo.channel.plugins.voiceroom.plugin.interactivegame.worldfighting.service.b) ServiceManagerProxy.getService(com.yy.hiyo.channel.plugins.voiceroom.plugin.interactivegame.worldfighting.service.b.class)).M().getCurrentBarrage();
        if (h.C(r1) == false) goto L23;
        return;
    L23:
        if (h.C(r8) == false) goto L26;
        return;
    L26:
        if (Intrinsics.c(r1, r8) == true) goto L28;
        return;
    L28:
        JSONObject r9 = com.yy.base.utils.json.a.e();
        r9.putOpt(RemoteMessageConst.Notification.CONTENT, r1);
        ((GamePlayPresenter) getPresenter(GamePlayPresenter.class)).hd(AppNotifyGameDefine.WorldFightingSendBarrage, r9.toString());
        return;
    L11:
        r2 = false;
        goto L12
    L14:
        r0 = null;
        goto L15
    }
}
