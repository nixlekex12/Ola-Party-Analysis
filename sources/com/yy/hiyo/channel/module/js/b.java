package com.yy.hiyo.channel.module.js;

import com.yy.framework.core.m;
import com.yy.hiyo.channel.module.js.event.GiftPanelSeatJsEvent;
import com.yy.hiyo.channel.module.js.event.SendGiftJoinFansClubJsEvent;
import com.yy.hiyo.channel.module.js.event.a0;
import com.yy.hiyo.channel.module.js.event.f0;
import com.yy.hiyo.channel.module.js.event.g0;
import com.yy.hiyo.channel.module.js.event.h0;
import com.yy.hiyo.channel.module.js.event.i0;
import com.yy.hiyo.channel.module.js.event.j;
import com.yy.hiyo.channel.module.js.event.l;
import com.yy.hiyo.channel.module.js.event.o;
import com.yy.hiyo.channel.module.js.event.p;
import com.yy.hiyo.channel.module.js.event.r;
import com.yy.hiyo.channel.module.js.event.s;
import com.yy.hiyo.channel.module.js.event.t;
import com.yy.hiyo.channel.module.js.event.u;
import com.yy.hiyo.channel.module.js.event.v;
import com.yy.hiyo.channel.module.js.event.x;
import com.yy.hiyo.channel.module.js.event.y;
import com.yy.hiyo.channel.module.js.event.z;
import com.yy.webservice.event.JsEvent;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class b extends com.yy.appbase.web.a {
    public b(@Nullable m r1) {
        super(r1);
    }

    @NotNull
    public JsEvent[] tO() {
        return new JsEvent[]{new j(), new SendGiftJoinFansClubJsEvent(), new p(), new x(), new com.yy.hiyo.channel.module.js.event.b(), new f0(), new y(), new g0(), new GiftPanelSeatJsEvent(), new o(), new h0(), new com.yy.hiyo.channel.module.js.event.m(), new s(), new u(), new t(), new v(), new z(), new r(), new l(), new i0(), new a0()};
    }
}
