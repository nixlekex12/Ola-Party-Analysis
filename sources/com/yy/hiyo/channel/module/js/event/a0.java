package com.yy.hiyo.channel.module.js.event;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.webservice.client.IWebBusinessHandler;
import com.yy.webservice.event.IJsEventCallback;
import com.yy.webservice.event.JsEvent;
import com.yy.webservice.event.JsMethod;
import com.yy.webservice.event.parqam.BaseJsParam;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.channel.srv.callact.AwardRankType;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class a0 implements JsEvent {
    public a0() {
    }

    private final String a(AwardRankType r1) {
        return "{}";
    }

    private final String b() {
        AwardRankType r0 = c.a().c();
        String r1 = c.a().b().get(r0);
        if (r1 == null) goto L5;
        return r1;
    L5:
        return a(r0);
    }

    @Override // com.yy.webservice.event.JsEvent
    public void jsCall(@NotNull IWebBusinessHandler r8, @NotNull String r9, @Nullable IJsEventCallback r10) {
        Intrinsics.checkNotNullParameter(r8, "webHandler");
        Intrinsics.checkNotNullParameter(r9, RemoteMessageConst.MessageBody.PARAM);
        String r11 = b();
        Set<AwardRankType> r0 = c.a().b().keySet();
        ArrayList r1 = new ArrayList();
        Iterator<T> r2 = r0.iterator();
    L3:
        boolean r3 = false;
        if (r2.hasNext() == false) goto L12;
        Object r4 = r2.next();
        AwardRankType r5 = (AwardRankType) r4;
        if (r5 != AwardRankType.ART_NONE) goto L8;
    L10:
        if (r3 == false) goto L3;
        r1.add(r4);
        goto L3
    L8:
        if (r5 == AwardRankType.UNRECOGNIZED) goto L10;
        r3 = true;
        goto L10
    L12:
        ArrayList r6 = new ArrayList(kotlin.collections.r.w(r1, 10));
        Iterator r7 = r1.iterator();
    L14:
        if (r7.hasNext() == false) goto L17;
        r6.add(Integer.valueOf(((AwardRankType) r7.next()).getValue()));
        goto L14
    L17:
        if ((!r6.isEmpty()) == false) goto L19;
        JSONObject r12 = new JSONObject(r11);
        r12.put("settedAwardRuleTypes", r6);
        String r13 = r12.toString();
    L20:
        Intrinsics.checkNotNullExpressionValue(r13, "if (settedTypes.isNotEmp…           json\n        }");
        com.yy.base.logger.m.l("ChannelCreateActivityAward", "getActivityAward, param: " + r9 + ", type " + c.a().c() + ", settedTypes " + r6 + ", rewardJson: " + r11 + ",toJson: " + r13, new Object[0]);
        if (r10 == null) goto L30;
        r10.callJs(BaseJsParam.codeParam(1, r13));
        return;
    L30:
        return;
    L19:
        r13 = r11;
        goto L20
    }

    @Override // com.yy.webservice.event.JsEvent
    @NotNull
    public JsMethod method() {
        JsMethod r0 = com.yy.appbase.web.e.u;
        Intrinsics.checkNotNullExpressionValue(r0, "getActivityAward");
        return r0;
    }
}
