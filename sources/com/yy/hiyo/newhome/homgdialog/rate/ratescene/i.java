package com.yy.hiyo.newhome.homgdialog.rate.ratescene;

import com.huawei.hms.framework.common.ContainerUtils;
import com.yy.appbase.unifyconfig.config.r2;
import com.yy.base.utils.d1;
import com.yy.base.utils.l;
import com.yy.base.utils.p1;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;
import kotlin.collections.r;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class i extends RateAbstractScene {

    @NotNull
    public static final a f = null;

    @NotNull
    private final r2 c;

    @Nullable
    private List<String> d;

    @Nullable
    private String e;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        f = new a(null);
    }

    public i(@NotNull r2 r2) {
        Intrinsics.checkNotNullParameter(r2, "configData");
        this.c = r2;
        List<String> r3 = h();
        if (r3 == null) goto L5;
        List<String> r4 = r.X0(r3);
    L6:
        this.d = r4;
        this.e = g();
        return;
    L5:
        r4 = null;
        goto L6
    }

    private final String f() {
        return "key_send_msg_scene" + c();
    }

    private final String g() {
        String r0 = l.a(Calendar.getInstance().getTime(), "yyyy-MM-dd");
        Intrinsics.checkNotNullExpressionValue(r0, "dateToString(Calendar.ge…nce().time, \"yyyy-MM-dd\")");
        return r0;
    }

    private final List<String> h() {
        String r1 = d1.o(f());
        if (com.yy.base.utils.r.e(r1) == false) goto L5;
        return null;
    L5:
        Intrinsics.checkNotNullExpressionValue(r1, "timeAndCount");
        List r0 = kotlin.text.h.J0(r1, new String[]{ContainerUtils.FIELD_DELIMITER}, false, 0, 6, null);
        if (r0.size() == 2) goto L9;
        return null;
    L9:
        if (p1.n((String) r.h0(r0), g()) == true) goto L12;
        return null;
    L12:
        return kotlin.text.h.J0((CharSequence) r0.get(1), new String[]{"#"}, false, 0, 6, null);
    }

    private final void i() {
        List<String> r0 = this.d;
        if (r0 == null) goto L5;
        String r1 = r.r0(r0, "#", null, null, 0, null, null, 62, null);
    L6:
        if (r1 == null) goto L9;
        d1.y(f(), g() + '&' + r1);
        return;
    L9:
        return;
    L5:
        r1 = null;
        goto L6
    }

    public boolean d() {
        List<String> r0 = this.d;
        if (r0 != null) goto L5;
        return false;
    L5:
        if (r0.size() >= this.c.I1) goto L7;
        return false;
    L7:
        return true;
    }

    public final void e() {
        List<String> r0 = this.d;
        if (r0 == null) goto L5;
        r0.clear();
    L5:
        i();
    }

    public final void j(long r3) {
        if (this.d != null) goto L6;
        this.d = new ArrayList();
    L6:
        if (p1.n(this.e, g()) == true) goto L8;
        e();
    L8:
        List<String> r0 = this.d;
        Intrinsics.e(r0);
        if (r0.contains(String.valueOf(r3)) == false) goto L11;
        return;
    L11:
        List<String> r1 = this.d;
        Intrinsics.e(r1);
        if (r1.size() <= (this.c.I1 - 1)) goto L14;
        return;
    L14:
        List<String> r2 = this.d;
        if (r2 == null) goto L17;
        r2.add(String.valueOf(r3));
    L17:
        i();
    }
}
