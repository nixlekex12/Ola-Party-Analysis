package com.yy.hiyo.channel.plugins.radio.star;

import com.yy.base.logger.m;
import com.yy.hiyo.proto.r;
import ikxd.through.KxdThrough;
import ikxd.through.WebMessageNotify;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class l extends com.yy.hiyo.mvp.base.b<KxdThrough> {
    public l() {
        r.o().B(this);
    }

    @Override // com.yy.hiyo.proto.notify.b
    @NotNull
    public String h1() {
        return "ikxd_through_d";
    }

    @Override // com.yy.hiyo.mvp.base.b
    public /* bridge */ /* synthetic */ boolean i(KxdThrough r1) {
        return j(r1);
    }

    protected boolean j(@NotNull KxdThrough r4) {
        Intrinsics.checkNotNullParameter(r4, "notify");
        WebMessageNotify r0 = r4.web_message_notify;
        String r1 = null;
        if (r0 == null) goto L5;
        String r2 = r0.service;
    L7:
        if (Intrinsics.c(r2, "net.ihago.money.api.starry") == false) goto L22;
        WebMessageNotify r3 = r4.web_message_notify;
        if (r3 == null) goto L11;
        String r5 = r3.name;
    L13:
        if (Intrinsics.c(r5, "kUriStarryInfoChange") == true) goto L20;
        WebMessageNotify r6 = r4.web_message_notify;
        if (r6 == null) goto L18;
        r1 = r6.name;
    L18:
        if (Intrinsics.c(r1, "kUriAnchorInfoChange") == false) goto L22;
    L20:
        if (r4.web_message_notify.data == null) goto L22;
        return true;
    L11:
        r5 = null;
    L22:
        return false;
    L5:
        r2 = null;
        goto L7
    }

    public final void k() {
        m.l("FTChannel.Star.StarNotify", "onDestroy", new Object[0]);
        r.o().S(this);
    }

    public void l(@NotNull KxdThrough r3) {
        Intrinsics.checkNotNullParameter(r3, "notify");
        super.u(r3);
        if (j(r3) == false) goto L12;
        StringBuilder r0 = new StringBuilder();
        r0.append("onNotify data size: ");
        WebMessageNotify r1 = r3.web_message_notify;
        if (r1 == null) goto L9;
        ByteString r2 = r1.data;
        if (r2 == null) goto L9;
        Integer r4 = Integer.valueOf(r2.size());
    L10:
        r0.append(r4);
        r0.append(", ");
        r0.append(r3.web_message_notify.data);
        m.l("FTChannel.Star.StarNotify", r0.toString(), new Object[0]);
        return;
    L9:
        r4 = null;
        goto L10
    }

    @Override // com.yy.hiyo.mvp.base.b, com.yy.hiyo.proto.notify.b
    public /* bridge */ /* synthetic */ void u(Object r1) {
        l((KxdThrough) r1);
    }
}
