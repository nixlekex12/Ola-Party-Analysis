package com.yy.hiyo.im.session.report;

import com.yy.appbase.thirdreport.ThirdTrackEvent;
import com.yy.base.utils.d1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class a {

    @NotNull
    public static final a a = null;

    static {
        a = new a();
    }

    private a() {
    }

    public final void a() {
        int r1 = d1.l("key_message_tab", 0) + 1;
        d1.w("key_message_tab", r1);
        if ((r1 % 5) != 0) goto L6;
        com.yy.appbase.thirdreport.h.a.f(new ThirdTrackEvent().a("click_message_total_5"));
    L6:
        if ((r1 % 6) != 0) goto L9;
        com.yy.appbase.thirdreport.h.a.f(new ThirdTrackEvent().a("click_message_total_6"));
    L9:
        if ((r1 % 7) != 0) goto L12;
        com.yy.appbase.thirdreport.h.a.f(new ThirdTrackEvent().a("click_message_total_7"));
    L12:
        if ((r1 % 8) != 0) goto L15;
        com.yy.appbase.thirdreport.h.a.f(new ThirdTrackEvent().a("click_message_total_8"));
    L15:
        if ((r1 % 9) != 0) goto L18;
        com.yy.appbase.thirdreport.h.a.f(new ThirdTrackEvent().a("click_message_total_9"));
        return;
    }
}
