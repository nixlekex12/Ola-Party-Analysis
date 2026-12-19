package com.yy.hiyo.channel.component.contribution.rolling;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.widget.TextView;
import com.inmobi.commons.core.configs.AdConfig;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.FontUtils;
import com.yy.hiyo.channel.component.contribution.rolling.strategy.Direction;
import com.yy.weight.extensions.k;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class e {

    @Nullable
    private RollingTextView a;

    @Nullable
    private TextView b;

    @Nullable
    private TextView c;

    @Nullable
    private TextView d;

    @NotNull
    private List<Long> e;

    @NotNull
    private List<Boolean> f;
    private int g;

    @NotNull
    private final LinkedList<Pair<Long, Long>> h;
    private boolean i;

    @Nullable
    private com.yy.hiyo.channel.component.contribution.rolling.callback.a j;

    @NotNull
    private Runnable k;

    public static final class a extends AnimatorListenerAdapter {
        final /* synthetic */ e a;

        a(e r1) {
            this.a = r1;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(@NotNull Animator r7) {
            Intrinsics.checkNotNullParameter(r7, "animation");
            e r8 = this.a;
            e.g(r8, e.c(r8) + 1);
            if (e.c(this.a) >= (e.e(this.a).size() - 1)) goto L14;
            if (((Number) e.e(this.a).get(e.c(this.a))).longValue() != 999) goto L14;
            RollingTextView r9 = e.f(this.a);
            if (r9 == null) goto L9;
            r9.setText("");
        L9:
            RollingTextView r10 = e.f(this.a);
            if (r10 == null) goto L28;
            String r0 = "999";
        L12:
            r10.setText(r0);
        L28:
            u.Z(e.b(this.a));
            u.W(e.b(this.a));
            return;
        L14:
            if (e.c(this.a) >= (e.e(this.a).size() - 1)) goto L24;
            if (((Number) e.e(this.a).get(e.c(this.a))).longValue() != 999999) goto L24;
            RollingTextView r11 = e.f(this.a);
            if (r11 == null) goto L20;
            r11.setText("");
        L20:
            r10 = e.f(this.a);
            if (r10 == null) goto L28;
            r0 = "999999L";
        L24:
            if (e.c(this.a) >= e.d(this.a).size()) goto L28;
            if (((Boolean) e.d(this.a).get(e.c(this.a))).booleanValue() == false) goto L28;
            e.h(this.a);
            u.Z(e.b(this.a));
            u.X(e.b(this.a), 800);
        }
    }

    public static final class b extends AnimatorListenerAdapter {
        final /* synthetic */ RollingTextView a;
        final /* synthetic */ AnimatorListenerAdapter b;

        b(RollingTextView r1, AnimatorListenerAdapter r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(@NotNull Animator r2) {
            Intrinsics.checkNotNullParameter(r2, "animation");
            super.onAnimationEnd(r2);
            this.a.p(this);
            AnimatorListenerAdapter r0 = this.b;
            if (r0 == null) goto L6;
            r0.onAnimationEnd(r2);
            return;
        }
    }

    public e(@NotNull RollingTextView r2, @NotNull TextView r3, @NotNull TextView r4, @NotNull TextView r5, @NotNull com.yy.hiyo.channel.component.contribution.rolling.callback.a r6) {
        Intrinsics.checkNotNullParameter(r2, "rollingTextView");
        Intrinsics.checkNotNullParameter(r3, "unitTv");
        Intrinsics.checkNotNullParameter(r4, "normalTv");
        Intrinsics.checkNotNullParameter(r5, "bigTv");
        Intrinsics.checkNotNullParameter(r6, "callback");
        this.e = new ArrayList();
        this.f = new ArrayList();
        this.h = new LinkedList();
        this.k = new d(this);
        this.a = r2;
        this.b = r3;
        this.c = r4;
        this.d = r5;
        this.j = r6;
        if (r2 == null) goto L6;
        r2.setTextColor(-1);
    L6:
        RollingTextView r7 = this.a;
        if (r7 == null) goto L10;
        r7.setTypeface(FontUtils.b(FontUtils.FontType.DINMittelschriftAlternate));
    L10:
        TextView r8 = this.b;
        if (r8 == null) goto L14;
        r8.setTypeface(FontUtils.b(FontUtils.FontType.DINMittelschriftAlternate));
    L14:
        TextView r9 = this.d;
        if (r9 == null) goto L18;
        r9.setTextSize(18.0f);
    L18:
        v(14.0f);
        RollingTextView r10 = this.a;
        if (r10 == null) goto L22;
        r10.setAnimationDuration(1000);
        r10.f("0123456789");
        r10.setCharStrategy(com.yy.hiyo.channel.component.contribution.rolling.strategy.e.a(Direction.SCROLL_UP));
        return;
    }

    public static /* synthetic */ void a(e r0) {
        q(r0);
    }

    public static final /* synthetic */ Runnable b(e r0) {
        return r0.k;
    }

    public static final /* synthetic */ int c(e r0) {
        return r0.g;
    }

    public static final /* synthetic */ List d(e r0) {
        return r0.f;
    }

    public static final /* synthetic */ List e(e r0) {
        return r0.e;
    }

    public static final /* synthetic */ RollingTextView f(e r0) {
        return r0.a;
    }

    public static final /* synthetic */ void g(e r0, int r1) {
        r0.g = r1;
    }

    public static final /* synthetic */ void h(e r0) {
        r0.w();
    }

    private final void k() {
        Pair<Long, Long> r0 = this.h.poll();
        if (r0 == null) goto L6;
        this.i = true;
        n(r0.getFirst().longValue(), r0.getSecond().longValue());
        t();
        return;
    }

    private final String l(String r7) {
        StringBuilder r0 = new StringBuilder();
        int r1 = r7.length();
        int r3 = 0;
    L3:
        if (r3 >= r1) goto L11;
        char r4 = r7.charAt(r3);
        if (r4 == '.') goto L7;
        boolean r5 = true;
    L8:
        if (r5 == false) goto L10;
        r0.append(r4);
    L10:
        r3 = r3 + 1;
        goto L3
    L7:
        r5 = false;
        goto L8
    L11:
        String r8 = r0.toString();
        Intrinsics.checkNotNullExpressionValue(r8, "filterTo(StringBuilder(), predicate).toString()");
        return r8;
    }

    private final int m(String r5) {
        int r0 = r5.length();
        int r1 = 0;
    L3:
        if (r1 >= r0) goto L8;
        if ('.' == r5.charAt(r1)) goto L6;
        r1 = r1 + 1;
        goto L3
    L6:
        return r1;
    L8:
        return -1;
    }

    private final void n(long r22, long r24) {
        List<Long> r3 = this.e;
        r3.add(Long.valueOf(r22));
        if (p(r22) == false) goto L5;
        List<Boolean> r4 = this.f;
        Boolean r5 = Boolean.TRUE;
    L6:
        r4.add(r5);
        if (r24 >= 1000000) goto L34;
        if (r22 < 1000) goto L11;
    L13:
        if (r22 < 1000) goto L15;
    L17:
        long r7 = AdConfig.DEFAULT_AD_QUALITY_RETRY_INTERVAL;
        long r12 = r22 / r7;
        long r14 = r24 / r7;
        if (r12 >= r14) goto L57;
        if (r12 > r14) goto L57;
    L21:
        if (r12 == 0) goto L31;
        long r16 = r12 * r7;
        if ((r22 + 1) <= r16) goto L25;
    L27:
        boolean r18 = false;
    L28:
        if (r18 == false) goto L31;
        r3.add(Long.valueOf(r16));
        this.f.add(Boolean.TRUE);
        goto L31
    L25:
        if (r16 >= r24) goto L27;
        r18 = true;
    L31:
        if (r12 == r14) goto L57;
        r12 = r12 + 1;
    L57:
        if (this.e.size() <= 0) goto L68;
        List<Long> r6 = this.e;
        if (r6.get(r6.size() - 1).longValue() == r24) goto L69;
        r3.add(Long.valueOf(r24));
        if (p(r24) == false) goto L63;
        List<Boolean> r1 = this.f;
        Boolean r2 = Boolean.TRUE;
    L64:
        r1.add(r2);
        return;
    L63:
        r1 = this.f;
        r2 = Boolean.FALSE;
        goto L64
    L69:
        return;
    L68:
        return;
    L15:
        if (r24 <= 1000) goto L17;
        r3.add(1000L);
        this.f.add(Boolean.TRUE);
        goto L17
    L11:
        if (r24 < 1000) goto L13;
        r3.add(999L);
        this.f.add(Boolean.FALSE);
        goto L13
    L34:
        if (r22 >= 1000000) goto L37;
        if (r24 < 1000000) goto L37;
        r3.add(999999L);
        this.f.add(Boolean.FALSE);
    L37:
        if (r22 >= 1000000) goto L40;
        if (r24 <= 1000000) goto L40;
        r3.add(1000000L);
        this.f.add(Boolean.TRUE);
    L40:
        long r8 = 5000000;
        long r9 = r22 / r8;
        long r13 = r24 / r8;
        if (r9 >= r13) goto L57;
        if (r9 > r13) goto L57;
    L44:
        if (r9 == 0) goto L54;
        long r15 = r9 * r8;
        if ((r22 + 1) <= r15) goto L48;
    L50:
        boolean r17 = false;
    L51:
        if (r17 == false) goto L54;
        r3.add(Long.valueOf(r15));
        this.f.add(Boolean.TRUE);
        goto L54
    L48:
        if (r15 >= r24) goto L50;
        r17 = true;
    L54:
        if (r9 == r13) goto L57;
        r9 = r9 + 1;
        goto L44
    L5:
        r4 = this.f;
        r5 = Boolean.FALSE;
        goto L6
    }

    private final boolean p(long r10) {
        if (r10 != 1000) goto L6;
        return true;
    L6:
        if (5000 <= r10) goto L8;
    L10:
        boolean r6 = false;
    L12:
        if (r6 == false) goto L17;
        if ((r10 % 5000) != 0) goto L24;
        return true;
    L24:
        return false;
    L17:
        if (r10 != 1000000) goto L20;
        return true;
    L20:
        if (r10 <= 5000000) goto L24;
        if ((r10 % ((long) 5000000)) != 0) goto L24;
        return true;
    L8:
        if (r10 >= 1000000) goto L10;
        r6 = true;
        goto L12
    }

    private static final void q(e r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.t();
    }

    private final void r() {
        if (this.i == false) goto L5;
        return;
    L5:
        k();
    }

    private final void t() {
        if (this.g <= (this.e.size() - 2)) goto L19;
        this.e.clear();
        this.f.clear();
        this.i = false;
        this.g = 0;
        RollingTextView r0 = this.a;
        if (r0 == null) goto L7;
        k.J(r0);
    L7:
        TextView r1 = this.b;
        if (r1 == null) goto L10;
        k.J(r1);
    L10:
        TextView r2 = this.c;
        if (r2 == null) goto L13;
        k.Y(r2);
    L13:
        TextView r3 = this.d;
        if (r3 == null) goto L16;
        k.J(r3);
    L16:
        r();
        return;
    L19:
        if (this.e.get(this.g).longValue() != 999) goto L25;
        if (this.e.get(this.g + 1).longValue() != 1000) goto L25;
        long r8 = 1000;
        long r10 = 1000;
    L23:
        u(r8, r10, null);
        w();
        this.g++;
        u.Z(this.k);
        u.X(this.k, 800);
        return;
    L25:
        if (this.e.get(this.g).longValue() == 999999) goto L27;
    L29:
        u(this.e.get(this.g).longValue(), this.e.get(this.g + 1).longValue(), new a(this));
        return;
    L27:
        if (this.e.get(this.g + 1).longValue() != 1000000) goto L29;
        r8 = 1000000;
        r10 = 1000000;
        goto L23
    }

    private final void u(long r5, long r7, AnimatorListenerAdapter r9) {
        Pair<String, String> r0 = x(r5);
        Pair<String, String> r8 = x(r7);
        TextView r10 = this.b;
        if (r10 == null) goto L5;
        r10.setText(r0.getSecond());
        k.Y(r10);
    L5:
        String r11 = r8.getFirst() + r8.getSecond();
        TextView r1 = this.c;
        if (r1 == null) goto L8;
        r1.setText(r11);
        k.J(r1);
    L8:
        TextView r2 = this.d;
        if (r2 == null) goto L11;
        r2.setText(r11);
        k.J(r2);
    L11:
        RollingTextView r12 = this.a;
        if (r12 == null) goto L20;
        long r3 = 1000;
        if (r5 < 1000) goto L16;
        r3 = 500;
    L16:
        r12.setAnimationDuration(r3);
        r12.setVisibility(0);
        r12.i();
        int r6 = m(r8.getFirst());
        if (r6 < 0) goto L19;
        r12.g(r6, '.');
    L19:
        r12.setText("");
        r12.setText(l(r0.getFirst()));
        r12.setText(l(r8.getFirst()));
        r12.e(new b(r12, r9));
    L20:
        com.yy.hiyo.channel.component.contribution.rolling.callback.a r13 = this.j;
        if (r13 == null) goto L24;
        r13.a();
        return;
    }

    private final void v(float r2) {
        RollingTextView r0 = this.a;
        if (r0 == null) goto L5;
        r0.setTextSize(r2);
    L5:
        TextView r1 = this.b;
        if (r1 == null) goto L10;
        r1.setTextSize(r2);
        return;
    }

    private final void w() {
        RollingTextView r0 = this.a;
        if (r0 == null) goto L5;
        k.J(r0);
    L5:
        TextView r1 = this.b;
        if (r1 == null) goto L8;
        k.J(r1);
    L8:
        TextView r2 = this.c;
        if (r2 == null) goto L11;
        k.J(r2);
    L11:
        TextView r3 = this.d;
        if (r3 == null) goto L15;
        k.Y(r3);
        return;
    }

    private final Pair<String, String> x(long r8) {
        boolean r2 = false;
        if (1000 <= r8) goto L5;
    L7:
        String r5 = "";
        if (r2 == false) goto L11;
        String r9 = String.valueOf(new BigDecimal(r8 / 1000.0d).setScale(1, 4).doubleValue());
        r5 = "K";
    L18:
        return new Pair(r9, r5);
    L11:
        if (r8 < 1000000) goto L14;
        r9 = String.valueOf(new BigDecimal(r8 / 1000000.0d).setScale(1, 4).doubleValue());
        r5 = "M";
        goto L18
    L14:
        if (r8 != 0) goto L16;
        r9 = "";
        goto L18
    L16:
        r9 = String.valueOf(r8);
        goto L18
    L5:
        if (r8 >= 1000000) goto L7;
        r2 = true;
        goto L7
    }

    public final void i(long r3, long r5) {
        this.h.offer(new Pair(Long.valueOf(r3), Long.valueOf(r5)));
        r();
    }

    public final void j(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "numStr");
        RollingTextView r0 = this.a;
        if (r0 == null) goto L5;
        k.J(r0);
    L5:
        TextView r1 = this.b;
        if (r1 == null) goto L8;
        k.J(r1);
    L8:
        TextView r3 = this.d;
        if (r3 == null) goto L11;
        k.J(r3);
        r3.setText(r2);
    L11:
        TextView r4 = this.c;
        if (r4 == null) goto L17;
        k.Y(r4);
        r4.setText(r2);
        com.yy.hiyo.channel.component.contribution.rolling.callback.a r5 = this.j;
        if (r5 == null) goto L18;
        r5.a();
        return;
    L18:
        return;
    }

    public final int o() {
        return this.h.size();
    }

    public final void s() {
        RollingTextView r0 = this.a;
        if (r0 == null) goto L5;
        r0.s();
    L5:
        u.Z(this.k);
        this.h.clear();
        this.e.clear();
        this.f.clear();
    }
}
