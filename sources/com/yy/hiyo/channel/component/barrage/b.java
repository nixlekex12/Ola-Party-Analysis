package com.yy.hiyo.channel.component.barrage;

import androidx.lifecycle.t;
import androidx.lifecycle.u;
import com.live.party.R;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.appbase.service.i0;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.appbase.unifyconfig.config.q2;
import com.yy.appbase.unifyconfig.config.r2;
import com.yy.base.logger.m;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.base.service.k;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class b {

    @NotNull
    public static final C1247b i = null;

    @NotNull
    private final a a;
    private boolean b;

    @NotNull
    private final Map<Boolean, String> c;

    @Nullable
    private com.yy.hiyo.channel.base.bean.video.a d;
    private final int e;
    private long f;

    @NotNull
    private String g;

    @NotNull
    private final u<com.yy.hiyo.channel.base.bean.video.a> h;

    public interface a {
        void a(@NotNull String r1);

        void c();

        void e(boolean r1, @Nullable String r2, @NotNull String r3, int r4, boolean r5);

        @Nullable
        k u();
    }

    /* JADX INFO: renamed from: com.yy.hiyo.channel.component.barrage.b$b, reason: collision with other inner class name */
    public static final class C1247b {
        private C1247b() {
        }

        public /* synthetic */ C1247b(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        i = new C1247b(null);
    }

    public b(@NotNull a r2) {
        Intrinsics.checkNotNullParameter(r2, "callback");
        this.a = r2;
        this.c = new LinkedHashMap();
        this.e = 30;
        this.g = "";
        this.h = new com.yy.hiyo.channel.component.barrage.a(this);
    }

    public static /* synthetic */ void a(b r0, com.yy.hiyo.channel.base.bean.video.a r1) {
        g(r0, r1);
    }

    private final void b() {
        boolean r2 = !this.b;
        this.b = r2;
        a r1 = this.a;
        String r3 = this.c.get(Boolean.valueOf(r2));
        String r4 = d();
        Intrinsics.checkNotNullExpressionValue(r4, "getEditHintContent()");
        int r5 = this.e;
        com.yy.hiyo.channel.base.bean.video.a r0 = this.d;
        if (r0 == null) goto L5;
        boolean r6 = r0.e();
    L6:
        r1.e(r2, r3, r4, r5, r6);
        return;
    L5:
        r6 = false;
        goto L6
    }

    private final String d() {
        if (this.b == true) goto L5;
        int r0 = R.string.tips_input_hint;
    L6:
        Object[] r1 = new Object[1];
        com.yy.hiyo.channel.base.bean.video.a r3 = this.d;
        if (r3 == null) goto L9;
        Integer r4 = Integer.valueOf(r3.c());
    L10:
        r1[0] = r4;
        return x0.l(r0, r1);
    L9:
        r4 = null;
        goto L10
    L5:
        r0 = R.string.short_tips_barrage_edit_hint;
        goto L6
    }

    private final boolean e() {
        com.yy.hiyo.channel.base.bean.video.a r1 = this.d;
        if (r1 != null) goto L5;
    L7:
        boolean r2 = false;
    L8:
        if (r2 == true) goto L10;
    L19:
        com.yy.hiyo.channel.base.bean.video.a r3 = this.d;
        if (r3 != null) goto L22;
    L24:
        boolean r4 = false;
    L25:
        if (r4 == true) goto L35;
        com.yy.hiyo.channel.base.bean.video.a r5 = this.d;
        if (r5 != null) goto L28;
    L17:
        this.a.c();
    L18:
        return false;
    L28:
        String r6 = r5.b();
        if (r6 == null) goto L17;
        c0 r7 = ServiceManagerProxy.d();
        if (r7 == null) goto L17;
        i0 r0 = (i0) r7.U(i0.class);
        if (r0 == null) goto L17;
    L16:
        r0.nO(r6);
        goto L17
    L35:
        com.yy.hiyo.channel.base.bean.video.a r8 = this.d;
        if (r8 == null) goto L38;
        int r9 = r8.c();
    L39:
        if (r9 > 0) goto L43;
        ToastUtils.q(com.yy.base.g.b, x0.l(R.string.short_tips_barrage_edit_hint, new Object[]{0}), 0);
        goto L18
    L43:
        return true;
    L38:
        r9 = 0;
        goto L39
    L22:
        if (r3.a() != true) goto L24;
        r4 = true;
        goto L25
    L10:
        if (CommonExtensionsKt.k(this.g) == false) goto L19;
        c0 r10 = ServiceManagerProxy.d();
        if (r10 == null) goto L17;
        r0 = (i0) r10.U(i0.class);
        if (r0 == null) goto L17;
        r6 = this.g;
        goto L16
    L5:
        if (r1.e() != true) goto L7;
        r2 = true;
        goto L8
    }

    private static final void g(b r1, com.yy.hiyo.channel.base.bean.video.a r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.d = r2;
        if (r2.c() <= 0) goto L7;
        if (r2.a() == false) goto L7;
        return;
    L7:
        if (r1.b == false) goto L11;
        r1.b();
        return;
    }

    public final void c() {
        k r0 = this.a.u();
        if (r0 == null) goto L8;
        t r1 = k.b.a(r0, null, false, 3, null);
        if (r1 == null) goto L9;
        r1.o(this.h);
        return;
    L9:
        return;
    }

    public final boolean f(@Nullable String r3) {
        if (this.b == true) goto L5;
        return false;
    L5:
        if (r3 == null) goto L7;
        int r4 = r3.length();
    L9:
        if (r4 < this.e) goto L12;
        return true;
    L12:
        return false;
    L7:
        r4 = 0;
        goto L9
    }

    public final void h(@Nullable String r3) {
        if (e() == false) goto L5;
    L7:
        this.c.put(Boolean.valueOf(this.b), r3);
        b();
        return;
    L5:
        if (this.b == true) goto L7;
    }

    public final boolean i(@Nullable String r3) {
        if (this.b == false) goto L8;
        if (r3 == null) goto L8;
        if (e() == false) goto L8;
        this.a.a(r3);
    L8:
        this.c.put(Boolean.valueOf(this.b), "");
        return this.b;
    }

    public final void j(@Nullable String r12) {
        k r0 = this.a.u();
        if (r0 == null) goto L7;
        t r1 = k.b.a(r0, null, false, 3, null);
        if (r1 == null) goto L7;
        r1.o(this.h);
    L7:
        k r2 = this.a.u();
        if (r2 == null) goto L12;
        t r3 = k.b.a(r2, null, false, 3, null);
        if (r3 == null) goto L12;
        r3.k(this.h);
    L12:
        com.yy.appbase.unifyconfig.config.a r4 = UnifyConfig.INSTANCE.getConfigData(BssCode.COMMON_CONFIG);
        if ((r4 instanceof q2) == false) goto L15;
        q2 r5 = (q2) r4;
    L16:
        if (r5 == null) goto L18;
        r2 r6 = r5.a();
    L19:
        if (r6 == null) goto L21;
        String r7 = r6.t0;
    L22:
        if (r7 != null) goto L24;
        r7 = "";
    L24:
        this.g = r7;
        if (r6 == null) goto L27;
        int r8 = r6.R1;
    L28:
        if (r8 != 0) goto L30;
        return;
    L30:
        if (r8 != 2) goto L40;
        com.yy.hiyo.channel.base.bean.video.a r9 = this.d;
        if (r9 != null) goto L35;
    L37:
        boolean r10 = false;
    L38:
        if (r10 == true) goto L40;
        return;
    L35:
        if (r9.f() != true) goto L37;
        r10 = true;
    L40:
        com.yy.hiyo.channel.base.bean.video.a r11 = this.d;
        if (r11 == null) goto L43;
        long r13 = r11.d();
    L44:
        long r14 = System.currentTimeMillis();
        m.l("BarrageHandler", "show refresh resetSeconds " + r13 + ", current" + (r14 - this.f), new Object[0]);
        com.yy.hiyo.channel.base.bean.video.a r15 = this.d;
        if (r15 != null) goto L47;
    L49:
        boolean r16 = false;
    L50:
        if (r16 == true) goto L52;
    L57:
        this.c.put(Boolean.valueOf(this.b), r12);
        a r17 = this.a;
        boolean r18 = this.b;
        String r19 = this.c.get(Boolean.valueOf(r18));
        String r20 = d();
        Intrinsics.checkNotNullExpressionValue(r20, "getEditHintContent()");
        int r21 = this.e;
        com.yy.hiyo.channel.base.bean.video.a r110 = this.d;
        if (r110 == null) goto L60;
        boolean r22 = r110.e();
    L61:
        r17.e(r18, r19, r20, r21, r22);
        return;
    L60:
        r22 = false;
        goto L61
    L52:
        if ((r14 - this.f) < (r13 * ((long) 1000))) goto L57;
        k r23 = this.a.u();
        if (r23 == null) goto L56;
        r23.e(null, true);
    L56:
        this.f = r14;
        goto L57
    L47:
        if (r15.a() != true) goto L49;
        r16 = true;
        goto L50
    L43:
        r13 = 0;
        goto L44
    L27:
        r8 = 0;
        goto L28
    L21:
        r7 = null;
        goto L22
    L18:
        r6 = null;
        goto L19
    L15:
        r5 = null;
        goto L16
    }
}
