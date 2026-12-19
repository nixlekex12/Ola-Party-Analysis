package com.yy.hiyo.channel.creator.selecttemplate;

import android.content.Context;
import android.os.Message;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.framework.core.l;
import com.yy.framework.core.m;
import com.yy.framework.core.ui.AbstractWindow;
import com.yy.framework.core.y;
import com.yy.hiyo.channel.cbase.channelhiido.RoomTrack;
import com.yy.hiyo.channel.creator.bean.ChannelTemplateData;
import com.yy.hiyo.im.session.base.data.ChatPageModuleData;
import com.yy.hiyo.newhome.v5.d;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.h;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class a extends l {

    @Nullable
    private SelectTemplateWindow a;

    @Nullable
    private com.yy.hiyo.channel.base.bean.create.a b;

    public a(@NotNull m r2) {
        Intrinsics.checkNotNullParameter(r2, "env");
        super(r2);
    }

    private final void uO(String r5, String r6) {
        ChatPageModuleData r0 = ((com.yy.hiyo.im.session.base.service.a) ServiceManagerProxy.getService(com.yy.hiyo.im.session.base.service.a.class)).a();
        com.yy.hiyo.im.session.base.data.a r1 = new com.yy.hiyo.im.session.base.data.a(0, true);
        r1.g(r5);
        r1.f(r6);
        r0.setEnterChannelTabParam(r1);
        d.a.c((d) ServiceManagerProxy.getService(d.class), null, 1, null);
    }

    private final void vO() {
        if (this.a != null) goto L5;
        Context r1 = this.mContext;
        Intrinsics.checkNotNullExpressionValue(r1, "mContext");
        this.a = new SelectTemplateWindow(r1, this);
    L5:
        this.mWindowMgr.r(this.a, true);
    }

    @Override // com.yy.framework.core.b
    public void handleMessage(@Nullable Message r4) {
        super.handleMessage(r4);
        boolean r0 = false;
        if (r4 != null) goto L5;
    L7:
        if (r0 == false) goto L14;
        Object r5 = r4.obj;
        if ((r5 instanceof com.yy.hiyo.channel.base.bean.create.a) == false) goto L11;
        com.yy.hiyo.channel.base.bean.create.a r6 = (com.yy.hiyo.channel.base.bean.create.a) r5;
    L12:
        this.b = r6;
        vO();
        return;
    L11:
        r6 = null;
        goto L12
    L14:
        return;
    L5:
        if (r4.what != com.yy.hiyo.channel.cbase.d.B) goto L7;
        r0 = true;
        goto L7
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.t
    public void notify(@Nullable y r5) {
        super.notify(r5);
        boolean r0 = false;
        if (r5 != null) goto L5;
    L7:
        if (r0 == false) goto L20;
        Object r6 = r5.b;
        if ((r6 instanceof com.yy.appbase.notify.notifyobj.a) == false) goto L11;
        com.yy.appbase.notify.notifyobj.a r7 = (com.yy.appbase.notify.notifyobj.a) r6;
    L12:
        if (r7 != null) goto L15;
        return;
    L15:
        if ((!h.C(r7.a())) == true) goto L17;
        return;
    L17:
        if ((!h.C(r7.b())) == false) goto L22;
        uO(r7.a(), r7.b());
        return;
    L22:
        return;
    L11:
        r7 = null;
        goto L12
    L20:
        return;
    L5:
        if (r5.a != com.yy.appbase.notify.a.x0) goto L7;
        r0 = true;
        goto L7
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowDetach(@Nullable AbstractWindow r1) {
        super.onWindowDetach(r1);
        this.b = null;
        this.a = null;
    }

    public final void tO(@NotNull ChannelTemplateData r4) {
        Intrinsics.checkNotNullParameter(r4, "template");
        com.yy.hiyo.channel.base.bean.create.a r0 = this.b;
        if (r0 == null) goto L5;
        String r1 = r0.n;
    L7:
        if (r1 != null) goto L9;
    L12:
        boolean r2 = true;
    L13:
        if (r2 == false) goto L18;
        com.yy.hiyo.channel.base.bean.create.a r3 = this.b;
        if (r3 == null) goto L18;
        r3.n = ((com.yy.hiyo.channel.creator.service.c) ServiceManagerProxy.getService(com.yy.hiyo.channel.creator.service.c.class)).a().getChannelAvatar();
    L18:
        com.yy.hiyo.channel.base.bean.create.a r5 = this.b;
        if (r5 == null) goto L22;
        r5.P = r4.getId();
    L22:
        com.yy.hiyo.channel.base.bean.create.a r6 = this.b;
        if (r6 == null) goto L26;
        r6.E = false;
    L26:
        Message r7 = Message.obtain();
        r7.what = com.yy.hiyo.channel.cbase.d.C;
        r7.obj = this.b;
        sendMessage(r7);
        RoomTrack.INSTANCE.onCreateChannelTemplateItemClick(r4.getId());
        return;
    L9:
        if (h.C(r1) == true) goto L12;
        r2 = false;
        goto L13
    L5:
        r1 = null;
        goto L7
    }

    public final void wO() {
        if (this.a == null) goto L6;
        this.mWindowMgr.o(true);
        return;
    }
}
