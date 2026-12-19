package com.yy.hiyo.cactivity;

import com.yy.base.logger.m;
import com.yy.hiyo.proto.l;
import com.yy.hiyo.proto.p0;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.channel.srv.callact.ActInfo;
import net.ihago.channel.srv.callact.AwardConfig;
import net.ihago.channel.srv.callact.GetReq;
import net.ihago.channel.srv.callact.GetRes;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class a implements com.yy.hiyo.cactivity.base.service.c {

    @NotNull
    private final ConcurrentHashMap<String, ActInfo> a;

    public a() {
        this.a = new ConcurrentHashMap();
    }

    @Override // com.yy.hiyo.cactivity.base.service.c
    @Nullable
    public ActInfo a(@NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, "actId");
        ActInfo r0 = this.a.get(r4);
        if (r0 == null) goto L5;
        return r0;
    L5:
        p0.a r1 = p0.a;
        Object r2 = net.ihago.channel.srv.callact.a.class.newInstance();
        Intrinsics.checkNotNullExpressionValue(r2, "T::class.java.newInstance()");
        GetReq r3 = new GetReq.Builder().act_id(r4).build();
        Intrinsics.checkNotNullExpressionValue(r3, "Builder(\n            ).a…\n                .build()");
        GetRes r5 = (GetRes) ((net.ihago.channel.srv.callact.a) ((l) r2)).h(r3).e().getRes();
        if (r5 == null) goto L10;
        ActInfo r6 = r5.act_info;
        if (r6 == null) goto L10;
        m.l("ActInfoService", "getActInfoSync " + r4 + ", award_config.size " + r6.award_config.size(), new Object[0]);
        b(r6);
        return r6;
    L10:
        return null;
    }

    @Override // com.yy.hiyo.cactivity.base.service.c
    public void b(@NotNull ActInfo r4) {
        Intrinsics.checkNotNullParameter(r4, "actInfo");
        StringBuilder r0 = new StringBuilder();
        r0.append("addActInfo ");
        r0.append(r4.act_id);
        r0.append(", award ");
        List<AwardConfig> r1 = r4.award_config;
        Intrinsics.checkNotNullExpressionValue(r1, "actInfo.award_config");
        r0.append(!r1.isEmpty());
        m.l("ActInfoService", r0.toString(), new Object[0]);
        ConcurrentHashMap<String, ActInfo> r2 = this.a;
        String r3 = r4.act_id;
        Intrinsics.checkNotNullExpressionValue(r3, "actInfo.act_id");
        r2.put(r3, r4);
    }
}
