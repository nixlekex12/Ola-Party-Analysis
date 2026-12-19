package com.yy.hiyo.newhome.homgdialog.rate.ratescene;

import com.yy.appbase.unifyconfig.config.r2;
import com.yy.base.utils.d1;
import com.yy.base.utils.l;
import com.yy.base.utils.p1;
import com.yy.base.utils.r;
import java.util.Calendar;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class a extends RateAbstractScene {

    @NotNull
    public static final C2197a e = null;

    @NotNull
    private final r2 c;
    private int d;

    /* JADX INFO: renamed from: com.yy.hiyo.newhome.homgdialog.rate.ratescene.a$a, reason: collision with other inner class name */
    public static final class C2197a {
        private C2197a() {
        }

        public /* synthetic */ C2197a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        e = new C2197a(null);
    }

    public a(@NotNull r2 r2) {
        Intrinsics.checkNotNullParameter(r2, "configData");
        this.c = r2;
        this.d = f();
    }

    private final String e() {
        return "key_bbs_post_count" + c();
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
        return Integer.parseInt((String) r0.get(1));
    }

    private final void g() {
        h(0);
    }

    private final void h(int r3) {
        d1.y(e(), l.a(Calendar.getInstance().getTime(), "yyyy-MM-dd") + ' ' + r3);
    }

    public boolean d() {
        if (this.d < this.c.D1) goto L5;
        boolean r0 = true;
    L6:
        if (r0 == false) goto L8;
        this.d = 0;
        g();
    L8:
        return r0;
    L5:
        r0 = false;
        goto L6
    }

    public final void i() {
        int r0 = this.d + 1;
        this.d = r0;
        h(r0);
    }
}
