package com.yy.im.parse.item;

import android.util.Pair;
import androidx.annotation.Nullable;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.base.bean.GameInfoSource;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes9.dex */
public class g0 extends com.yy.im.parse.a {
    private com.yy.im.parse.b a;

    public g0(com.yy.im.parse.b r1) {
        this.a = r1;
    }

    @Override // com.yy.im.parse.a
    @Nullable
    public com.yy.hiyo.im.base.data.f a(com.yy.hiyo.im.base.o r6) {
        Pair<JSONObject, JSONObject> r1 = com.yy.hiyo.im.p.c(r6);
        JSONObject r2 = (JSONObject) r1.first;
        JSONObject r3 = (JSONObject) r1.second;
        com.yy.hiyo.im.base.data.f r4 = com.yy.hiyo.im.base.data.f.F();
        String r5 = r3.optString("txt");
        String r7 = r3.optString("gameId");
        if (this.a.getServiceManager().U(com.yy.hiyo.game.service.i.class) == null) goto L7;
        GameInfo r0 = ((com.yy.hiyo.game.service.i) this.a.getServiceManager().U(com.yy.hiyo.game.service.i.class)).getGameInfoByIdWithType(r7, GameInfoSource.SINGLE);
        if (r0 == null) goto L7;
        r4.g0(r0.getGname());
        r4.h0(r0.getSingleGameIMBanner());
    L7:
        r4.k(r5).j(r6.l()).z0(r6.l()).y0(false).D(com.yy.base.utils.p1.P(r6.m())).B0(r6.n()).l(1).K0(r6.b()).E(9).f0(r7);
        this.a.c(r6, r6.g(), "", "10");
        return r4;
    }
}
