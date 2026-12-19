package com.yy.hiyo.channel.plugins.radio.service.notify;

import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.base.logger.m;
import com.yy.base.utils.p1;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.channel.srv.carousel.Notify;
import net.ihago.channel.srv.carousel.ShowStartNotify;
import net.ihago.channel.srv.carousel.Uri;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public class b {

    @NotNull
    private final String a;

    @Nullable
    private c b;

    public b() {
        this.a = "CarouselNotify";
    }

    @NotNull
    public final String a() {
        return this.a;
    }

    public final boolean b(@NotNull Notify r5) {
        Intrinsics.checkNotNullParameter(r5, "notify");
        String r0 = com.yy.appbase.extensions.a.a();
        if (CommonExtensionsKt.k(r0) == true) goto L5;
        return true;
    L5:
        if (CommonExtensionsKt.k(r5.header.roomid) == true) goto L7;
        return true;
    L7:
        if (p1.k(r0, r5.header.roomid) == true) goto L12;
        m.d(this.a, "onNotify %s", new Object[]{"主播轮麦广播非当前房间 cur: " + r0 + ", notify: " + r5.header.roomid + ", uris: " + r5.uris});
        return false;
    L12:
        return true;
    }

    public void c(int r8, @NotNull Notify r9) {
        Intrinsics.checkNotNullParameter(r9, "notify");
        if (r8 != Uri.UriShowStart.getValue()) goto L8;
        c r10 = this.b;
        if (r10 == null) goto L23;
        ShowStartNotify r0 = r9.show_start_notify;
        Intrinsics.checkNotNullExpressionValue(r0, "notify.show_start_notify");
        r10.ea(r0, String.valueOf(r9.header.seqid));
        return;
    L23:
        return;
    L8:
        if (r8 != Uri.UriAutoShowRemind.getValue()) goto L13;
        c r11 = this.b;
        if (r11 == null) goto L25;
        Long r12 = r9.auto_show_remind_notify.wait_time;
        Intrinsics.checkNotNullExpressionValue(r12, "notify.auto_show_remind_notify.wait_time");
        r11.bd(r12.longValue());
        return;
    L25:
        return;
    L13:
        if (r8 != Uri.UriAutoShow.getValue()) goto L18;
        c r1 = this.b;
        if (r1 == null) goto L27;
        String r2 = r9.auto_show_notify.cid;
        Intrinsics.checkNotNullExpressionValue(r2, "notify.auto_show_notify.cid");
        c.a.a(r1, r2, 0, 2, null);
        return;
    L27:
        return;
    L18:
        if (r8 != Uri.UriStopShowRemind.getValue()) goto L29;
        c r13 = this.b;
        if (r13 == null) goto L30;
        Long r14 = r9.stop_show_remind_notify.wait_time;
        Intrinsics.checkNotNullExpressionValue(r14, "notify.stop_show_remind_notify.wait_time");
        r13.p4(r14.longValue());
        return;
    L30:
        return;
    }

    public final void d(@Nullable c r1) {
        this.b = r1;
    }
}
