package com.yy.game.module.matchgame.service;

import com.yy.base.event.kvo.e;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.hiyo.game.service.PkEventData;
import com.yy.hiyo.game.service.bean.i;
import com.yy.hiyo.game.service.v;
import com.yy.hiyo.proto.l;
import com.yy.hiyo.proto.p0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.j0;
import kotlin.collections.r;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.ymicro.api.pkgameactivity.DanInfo;
import net.ihago.ymicro.api.pkgameactivity.GetDanConfReq;
import net.ihago.ymicro.api.pkgameactivity.GetDanConfRes;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
@SourceDebugExtension
public final class d implements v {

    @NotNull
    private final PkEventData a;

    @SourceDebugExtension
    public static final class a implements Runnable {
        final /* synthetic */ d a;

        public a(d r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public final void run() {
            p0.a r0 = p0.a;
            Object r1 = net.ihago.ymicro.api.pkgameactivity.a.class.newInstance();
            Intrinsics.checkNotNullExpressionValue(r1, "T::class.java.newInstance()");
            GetDanConfRes r2 = (GetDanConfRes) ((net.ihago.ymicro.api.pkgameactivity.a) ((l) r1)).a(new GetDanConfReq()).e().getRes();
            if (r2 == null) goto L16;
            PkEventData r3 = this.a.b();
            List<DanInfo> r4 = r2.dans;
            Intrinsics.checkNotNullExpressionValue(r4, "dans");
            LinkedHashMap r5 = new LinkedHashMap(kotlin.ranges.l.c(j0.d(r.w(r4, 10)), 16));
            Iterator<T> r6 = r4.iterator();
        L6:
            if (r6.hasNext() == false) goto L8;
            Object r7 = r6.next();
            Integer r8 = ((DanInfo) r7).value;
            Intrinsics.checkNotNullExpressionValue(r8, "it.value");
            r5.put(Integer.valueOf(r8.intValue()), r7);
            goto L6
        L8:
            r3.setLevels(r5);
            this.a.b().setCoinsForPk((int) r2.coin_for_pk.longValue());
            StringBuilder r9 = new StringBuilder();
            r9.append("requestPkDanInfo: coinsForPk ");
            r9.append(r2.coin_for_pk);
            r9.append(", ");
            Map<Integer, DanInfo> r10 = this.a.b().getLevels();
            ArrayList r11 = new ArrayList(r10.size());
            Iterator<Map.Entry<Integer, DanInfo>> r12 = r10.entrySet().iterator();
        L10:
            if (r12.hasNext() == false) goto L12;
            Map.Entry<Integer, DanInfo> r13 = r12.next();
            r11.add('(' + r13.getValue().value + ", " + r13.getValue().name + ", " + r13.getValue().icon + ')');
            goto L10
        L12:
            r9.append(r11);
            r9.append('}');
            m.l("PkEventService", r9.toString(), new Object[0]);
            return;
        }
    }

    public d() {
        this.a = new PkEventData();
    }

    @Override // com.yy.appbase.service.x
    public /* bridge */ /* synthetic */ e M() {
        return b();
    }

    @NotNull
    public PkEventData b() {
        return this.a;
    }

    @Override // com.yy.hiyo.game.service.v
    public void fo() {
        com.yy.weight.extensions.a.C2724a r0 = com.yy.weight.extensions.a.C2724a.b;
        u.T(new a(this), 0, r0.a());
    }

    @Override // com.yy.hiyo.game.service.v
    public boolean gf(@Nullable i r5) {
        if (r5 != null) goto L5;
        return false;
    L5:
        Object r6 = r5.getExtendValue("js_paylod", "");
        if ((r6 instanceof String) == false) goto L8;
        String r7 = (String) r6;
    L9:
        m.l("PkEventMatchService", "isPkEventMatch " + r7, new Object[0]);
        if (r7 != null) goto L12;
    L15:
        boolean r2 = true;
    L16:
        if (r2 == false) goto L23;
        return false;
    L23:
        return Intrinsics.c("platform", new JSONObject(r7).optString("src"));
    L20:
        e = move-exception;
        m.l("PkEventMatchService", "isPkEventMatch", new Object[]{e});
        return false;
    L12:
        if (r7.length() == 0) goto L15;
        r2 = false;
        goto L16
    L8:
        r7 = null;
        goto L9
    }
}
