package com.yy.hiyo.bbs.home.header;

import android.os.Bundle;
import android.os.Message;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.base.logger.m;
import com.yy.framework.core.v;
import com.yy.hiyo.channel.base.EnterParam;
import com.yy.hiyo.channel.base.EntryInfo;
import com.yy.hiyo.channel.base.FirstEntType;
import com.yy.hiyo.channel.base.t;
import com.yy.yylite.commonbase.hiido.i;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class e {

    @NotNull
    public static final e a = null;

    static {
        a = new e();
    }

    private e() {
    }

    private final com.yy.yylite.commonbase.hiido.a a() {
        com.yy.yylite.commonbase.hiido.a r0 = com.yy.yylite.commonbase.hiido.a.o().d("20042169");
        Intrinsics.checkNotNullExpressionValue(r0, "obtain().eventId(\"20042169\")");
        return r0;
    }

    public static /* synthetic */ void c(e r0, com.yy.hiyo.bbs.home.bean.b r1, int r2, int r3, Object r4) {
        if ((r3 & 2) == 0) goto L5;
        r2 = -1;
    L5:
        r0.b(r1, r2);
    }

    private final void e() {
        i.O(a().p("function_id", "follow_into_room_avatar_click").p("group_type", "2"));
    }

    public final void b(@NotNull com.yy.hiyo.bbs.home.bean.b r9, int r10) {
        Intrinsics.checkNotNullParameter(r9, "bean");
        if (CommonExtensionsKt.k(r9.a().getId()) == false) goto L11;
        EntryInfo r0 = new EntryInfo(FirstEntType.FRIENDS, "4", "4");
        if (r9.a().isRadio() == false) goto L7;
        Message r2 = Message.obtain();
        r2.what = com.yy.appbase.a.d.f;
        EnterParam r5 = EnterParam.obtain(r9.a().getId(), 73);
        r5.enterUid = r9.b().c();
        r5.setExtra("follow_uid", String.valueOf(r9.b().c()));
        r5.entryInfo = r0;
        r5.entry = 73;
        r2.obj = r5;
        v.r().v(r2);
    L8:
        if (r10 != 1) goto L16;
        e();
        return;
    L16:
        return;
    L7:
        EnterParam r1 = EnterParam.of(r9.a().getId()).Z(73).a0(r0).Z(73).y0(r9.b().c()).V();
        r1.enterUid = r9.b().c();
        r1.setExtra("follow_uid", String.valueOf(r9.b().c()));
        c0 r11 = ServiceManagerProxy.d();
        Intrinsics.e(r11);
        ((t) r11.U(t.class)).zd(r1);
        goto L8
    L11:
        if (CommonExtensionsKt.k(r9.c()) == false) goto L13;
        Message r12 = Message.obtain();
        r12.what = com.yy.framework.core.d.IM_ROOM_SHOW;
        Bundle r4 = new Bundle();
        r4.putLong("target_uid", r9.b().c());
        r4.putInt("im_panel_type", 1);
        r4.putInt("im_page_source", 14);
        r12.setData(r4);
    L14:
        v.r().n(r12);
        return;
    L13:
        m.m("FollowOnlineRoute", "click to im default", new Object[0]);
        r12 = Message.obtain();
        r12.what = com.yy.framework.core.d.IM_ROOM_SHOW;
        Bundle r3 = new Bundle();
        r3.putLong("target_uid", r9.b().c());
        r3.putInt("im_page_source", 14);
        r12.setData(r3);
        goto L14
    }

    public final void d(@NotNull com.yy.hiyo.bbs.home.bean.b r8) {
        Intrinsics.checkNotNullParameter(r8, "bean");
        if (CommonExtensionsKt.k(r8.a().getId()) == false) goto L9;
        EntryInfo r0 = new EntryInfo(FirstEntType.FRIENDS, "4", "4");
        if (r8.a().isRadio() == false) goto L7;
        Message r1 = Message.obtain();
        r1.what = com.yy.appbase.a.d.f;
        EnterParam r3 = EnterParam.obtain(r8.a().getId(), 73);
        r3.enterUid = r8.b().c();
        r3.setExtra("follow_uid", String.valueOf(r8.b().c()));
        r3.entryInfo = r0;
        r1.obj = r3;
        v.r().v(r1);
        return;
    L7:
        EnterParam r2 = EnterParam.of(r8.a().getId()).Z(73).a0(r0).y0(r8.b().c()).V();
        r2.enterUid = r8.b().c();
        r2.setExtra("follow_uid", String.valueOf(r8.b().c()));
        c0 r9 = ServiceManagerProxy.d();
        Intrinsics.e(r9);
        ((t) r9.U(t.class)).zd(r2);
        return;
    L9:
        if (CommonExtensionsKt.k(r8.c()) == false) goto L11;
        Message r4 = Message.obtain();
        r4.what = com.yy.framework.core.d.IM_ROOM_SHOW;
        Bundle r5 = new Bundle();
        r5.putLong("target_uid", r8.b().c());
        r5.putInt("im_panel_type", 1);
    L12:
        r5.putInt("im_page_source", 14);
        r4.setData(r5);
        v.r().n(r4);
        return;
    L11:
        m.m("FollowOnlineRoute", "click to im default", new Object[0]);
        r4 = Message.obtain();
        r4.what = com.yy.framework.core.d.IM_ROOM_SHOW;
        r5 = new Bundle();
        r5.putLong("target_uid", r8.b().c());
        goto L12
    }
}
