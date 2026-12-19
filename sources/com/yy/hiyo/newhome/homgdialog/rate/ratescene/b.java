package com.yy.hiyo.newhome.homgdialog.rate.ratescene;

import com.yy.appbase.data.BbsNoticeDBBean;
import com.yy.appbase.unifyconfig.config.r2;
import com.yy.base.logger.m;
import com.yy.base.utils.d1;
import com.yy.base.utils.l;
import com.yy.base.utils.p1;
import com.yy.base.utils.r;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class b extends RateAbstractScene {

    @NotNull
    public static final a e = null;

    @NotNull
    private final r2 c;
    private int d;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        e = new a(null);
    }

    public b(@NotNull r2 r2) {
        Intrinsics.checkNotNullParameter(r2, "configData");
        this.c = r2;
    }

    private final String e() {
        return "key_bbs_unread_count" + c();
    }

    private final int f() {
        String r1 = d1.o(e());
        if (r.e(r1) == false) goto L5;
        return 0;
    L5:
        Intrinsics.checkNotNullExpressionValue(r1, "timeAndCount");
        List r0 = kotlin.text.h.J0(r1, new String[]{" "}, false, 0, 6, null);
        if (r0.size() == 2) goto L8;
        return 0;
    L8:
        String r2 = l.a(Calendar.getInstance().getTime(), "yyyy-MM-dd");
        if (p1.n((String) kotlin.collections.r.h0(r0), r2) == true) goto L12;
        return 0;
    L12:
        return Integer.parseInt((String) kotlin.collections.r.t0(r0));
    }

    private final void g(int r3) {
        d1.y(e(), l.a(Calendar.getInstance().getTime(), "yyyy-MM-dd") + ' ' + r3);
        this.d = r3;
    }

    public boolean d() {
        m.l("BbsReceivedLikeScene", "unreadCount = " + this.d, new Object[0]);
        if (f() < this.c.F1) goto L6;
        return true;
    L6:
        return false;
    }

    public final void h(@NotNull List<? extends com.yy.appbase.data.d> r5) {
        Intrinsics.checkNotNullParameter(r5, "bbsNoticeDBBeans");
        if (r5.isEmpty() == false) goto L5;
        return;
    L5:
        ArrayList r0 = new ArrayList();
        Iterator<T> r6 = r5.iterator();
    L7:
        if (r6.hasNext() == false) goto L16;
        Object r1 = r6.next();
        com.yy.appbase.data.d r2 = (com.yy.appbase.data.d) r1;
        if ((r2 instanceof BbsNoticeDBBean) == true) goto L11;
    L13:
        boolean r3 = false;
    L14:
        if (r3 == false) goto L7;
        r0.add(r1);
        goto L7
    L11:
        if (((BbsNoticeDBBean) r2).I() != 0) goto L13;
        r3 = true;
        goto L14
    L16:
        g(r0.size());
    }
}
