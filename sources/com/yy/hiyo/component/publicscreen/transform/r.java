package com.yy.hiyo.component.publicscreen.transform;

import com.yy.hiyo.channel.base.bean.MsgSection;
import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import com.yy.hiyo.component.publicscreen.msg.GameChannelImgMsg;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class r extends d {
    static final /* synthetic */ kotlin.reflect.l<Object>[] b = null;

    @NotNull
    private final com.yy.appbase.util.w a;

    static {
        b = new kotlin.reflect.l[]{kotlin.jvm.internal.z.i(new PropertyReference1Impl(r.class, "gameCenterService", "getGameCenterService()Lcom/yy/hiyo/game/service/IGameCenterService;", 0))};
    }

    public r() {
        this.a = new com.yy.appbase.util.w(com.yy.hiyo.game.service.f.class);
    }

    private final com.yy.hiyo.game.service.f f() {
        return (com.yy.hiyo.game.service.f) this.a.a(this, b[0]);
    }

    private final void h(GameChannelImgMsg r9) {
        List<MsgSection> r0 = r9.getSections();
        Intrinsics.checkNotNullExpressionValue(r0, "msg.sections");
        MsgSection r1 = (MsgSection) kotlin.collections.r.j0(r0);
        boolean r2 = false;
        if (r1 == null) goto L22;
        String r3 = r1.getContent();
        if (r3 == null) goto L22;
        com.yy.hiyo.component.publicscreen.msg.a r4 = (com.yy.hiyo.component.publicscreen.msg.a) com.yy.base.utils.json.a.j(r3, com.yy.hiyo.component.publicscreen.msg.a.class);
        com.yy.hiyo.game.service.f r5 = f();
        if (r5 != null) goto L9;
    L11:
        boolean r6 = false;
    L12:
        if (r6 == false) goto L14;
    L20:
        r2 = true;
    L21:
        r9.setExpired(r2);
        r9.setContentData(r4);
        return;
    L14:
        if (r4.g().length() <= 0) goto L16;
        boolean r7 = true;
    L17:
        if (r7 == false) goto L21;
        if (((System.currentTimeMillis() / 1000) - r9.getTs()) <= 43200) goto L21;
    L16:
        r7 = false;
        goto L17
    L9:
        if (r5.ab(r4.g()) != true) goto L11;
        r6 = true;
    L22:
        r9.setValid(false);
    }

    @NotNull
    public BaseImMsg g(@Nullable String r1, @Nullable BaseImMsg r2) {
        GameChannelImgMsg r3 = new GameChannelImgMsg(r2);
        h(r3);
        return r3;
    }
}
