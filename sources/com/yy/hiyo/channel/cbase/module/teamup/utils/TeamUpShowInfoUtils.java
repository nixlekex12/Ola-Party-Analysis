package com.yy.hiyo.channel.cbase.module.teamup.utils;

import android.graphics.Color;
import android.text.Spannable;
import android.text.style.TextAppearanceSpan;
import android.widget.TextView;
import com.yy.appbase.callback.b;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.appbase.unifyconfig.config.tb;
import com.yy.hiyo.channel.base.bean.TeamUpGameInfoBean;
import com.yy.hiyo.channel.base.bean.c2;
import com.yy.hiyo.channel.base.service.m1;
import com.yy.weight.span.ChainSpan;
import com.yy.weight.span.IChainSpan;
import com.yy.weight.span.f;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.r;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class TeamUpShowInfoUtils {

    @NotNull
    public static final TeamUpShowInfoUtils a = null;
    private static final int b = 0;
    private static final int c = 0;
    private static final int d = 0;
    private static final int e = 0;
    private static final int f = 0;

    @SourceDebugExtension
    public static final class a implements b<Boolean> {
        final /* synthetic */ TeamUpGameInfoBean a;
        final /* synthetic */ List<TextView> b;
        final /* synthetic */ int c;
        final /* synthetic */ int d;

        /* JADX WARN: Multi-variable type inference failed */
        a(TeamUpGameInfoBean r1, List<? extends TextView> r2, int r3, int r4) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r4;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(Boolean r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r1, @Nullable String r2, @NotNull Object... r3) {
            Intrinsics.checkNotNullParameter(r3, "ext");
        }

        public void a(@Nullable Boolean r7, @NotNull Object... r8) {
            Intrinsics.checkNotNullParameter(r8, "ext");
            c0 r9 = ServiceManagerProxy.d();
            if (r9 == null) goto L15;
            m1 r10 = (m1) r9.U(m1.class);
            if (r10 == null) goto L16;
            List<c2> r3 = r10.Dq(this.a);
            if (r3 == null) goto L17;
            List<TextView> r11 = this.b;
            int r1 = this.c;
            TeamUpGameInfoBean r12 = this.a;
            int r5 = this.d;
            ArrayList r4 = new ArrayList();
            Iterator<T> r13 = r11.iterator();
        L10:
            if (r13.hasNext() == false) goto L12;
            r4.add(new WeakReference((TextView) r13.next()));
            goto L10
        L12:
            TeamUpShowInfoUtils.a.j(r1, r12.getGid(), r3, r4, r5);
            return;
        L17:
            return;
        L16:
            return;
        }
    }

    static {
        a = new TeamUpShowInfoUtils();
        b = 1;
        c = 2;
        d = 3;
        e = 4;
        f = 5;
    }

    private TeamUpShowInfoUtils() {
    }

    public static /* synthetic */ void a(String r0, int r1, int r2, List r3, List r4, tb r5) {
        k(r0, r1, r2, r3, r4, r5);
    }

    public static /* synthetic */ void c(TeamUpShowInfoUtils r0, int r1, TeamUpGameInfoBean r2, List r3, int r4, int r5, Object r6) {
        if ((r5 & 8) == 0) goto L5;
        r4 = b;
    L5:
        r0.b(r1, r2, r3, r4);
    }

    private final c2 d(String r4, List<c2> r5) {
        ArrayList r0 = new ArrayList();
        Iterator<T> r6 = r5.iterator();
    L4:
        if (r6.hasNext() == false) goto L9;
        Object r1 = r6.next();
        if (Intrinsics.c(((c2) r1).c(), r4) == false) goto L4;
        r0.add(r1);
        goto L4
    L9:
        return (c2) r.k0(r0, 0);
    }

    private final String e(List<String> r6) {
        StringBuilder r0 = new StringBuilder();
        Iterator<T> r1 = r6.iterator();
        int r2 = 0;
    L4:
        if (r1.hasNext() == false) goto L12;
        Object r3 = r1.next();
        int r4 = r2 + 1;
        if (r2 >= 0) goto L8;
        r.v();
    L8:
        r0.append((String) r3);
        if (r2 == (r6.size() - 1)) goto L11;
        r0.append("/");
    L11:
        r2 = r4;
        goto L4
    L12:
        String r7 = r0.toString();
        Intrinsics.checkNotNullExpressionValue(r7, "sb.toString()");
        return r7;
    }

    private final List<String> f(String r3, tb r4, int r5) {
        if (r5 != b) goto L7;
        if (r4 != null) goto L24;
        return null;
    L24:
        return r4.f(r3);
    L7:
        if (r5 != c) goto L11;
        if (r4 != null) goto L26;
        return null;
    L26:
        return r4.c(r3);
    L11:
        if (r5 != d) goto L15;
        if (r4 != null) goto L28;
        return null;
    L28:
        return r4.e(r3);
    L15:
        if (r5 != e) goto L19;
        if (r4 != null) goto L30;
        return null;
    L30:
        return r4.b(r3);
    L19:
        if (r5 != f) goto L31;
        if (r4 != null) goto L22;
        return null;
    L22:
        return r4.d(r3);
    L31:
        return null;
    }

    private static final void k(String r3, int r4, int r5, List r6, List r7, tb r8) {
        Intrinsics.checkNotNullParameter(r3, "$gid");
        Intrinsics.checkNotNullParameter(r6, "$textViewList");
        Intrinsics.checkNotNullParameter(r7, "$labelList");
        TeamUpShowInfoUtils r0 = a;
        List<String> r1 = r0.f(r3, r8, r4);
        if (r4 != b) goto L6;
    L4:
        r0.m(r5, r1, r6, r7);
        return;
    L6:
        if (r4 == c) goto L4;
        if (r4 != d) goto L13;
        if (r8 == null) goto L17;
        r8.e(r3);
        return;
    L17:
        return;
    L13:
        if (r4 != f) goto L19;
        r0.l(r1, r6, r7);
        return;
    }

    private final void l(List<String> r12, List<? extends WeakReference<TextView>> r13, List<c2> r14) {
        StringBuilder r0 = new StringBuilder();
        boolean r2 = true;
        if (r12 == null) goto L16;
        Iterator<T> r4 = r12.iterator();
        int r5 = 0;
    L6:
        if (r4.hasNext() == false) goto L16;
        Object r6 = r4.next();
        int r7 = r5 + 1;
        if (r5 >= 0) goto L10;
        r.v();
    L10:
        TeamUpShowInfoUtils r8 = a;
        c2 r9 = r8.d((String) r6, r14);
        if (r9 == null) goto L15;
        r0.append(r9.a() + ": " + r8.e(r9.b()));
        if (r5 == (r12.size() - 1)) goto L15;
        r0.append("   |   ");
    L15:
        r5 = r7;
    L16:
        if (r12 != null) goto L18;
    L21:
        if (r2 == false) goto L25;
        c2 r15 = (c2) r.k0(r14, 0);
        if (r15 == null) goto L25;
        r0.append(r15.a() + ": " + a.e(r15.b()));
    L25:
        WeakReference<TextView> r16 = r13.get(0);
        if (r16 == null) goto L35;
        TextView r17 = r16.get();
        if (r17 == null) goto L36;
        r17.setText(r0.toString());
        return;
    L36:
        return;
    L35:
        return;
    L18:
        if (r12.isEmpty() == true) goto L21;
        r2 = false;
        goto L21
    }

    private final void m(int r10, List<String> r11, final List<? extends WeakReference<TextView>> r12, List<c2> r13) {
        if (r11 == null) goto L23;
        Iterator<T> r3 = r11.iterator();
        int r4 = 0;
    L6:
        if (r3.hasNext() == false) goto L23;
        Object r5 = r3.next();
        int r6 = r4 + 1;
        if (r4 >= 0) goto L10;
        r.v();
    L10:
        String r7 = (String) r5;
        if (r4 == 0) goto L18;
        if (r4 != 1) goto L14;
        WeakReference<TextView> r8 = r12.get(1);
    L19:
        final TextView r9 = r8.get();
    L20:
        if (r9 == null) goto L22;
        a.i(r10, r7, r13, new TeamUpShowInfoUtils$setTeamUpInfoTextForPublicScreen$1$1$1(r9));
    L22:
        r4 = r6;
        goto L6
    L14:
        if (r4 == 2) goto L16;
        r9 = null;
        goto L20
    L16:
        r8 = r12.get(2);
        goto L19
    L18:
        r8 = r12.get(0);
    L23:
        if (r11 != null) goto L25;
    L28:
        boolean r14 = true;
    L29:
        if (r14 == false) goto L40;
        Iterator<T> r15 = r13.iterator();
        final int r16 = 0;
    L32:
        if (r15.hasNext() == false) goto L46;
        Object r17 = r15.next();
        int r18 = r16 + 1;
        if (r16 >= 0) goto L36;
        r.v();
    L36:
        c2 r19 = (c2) r17;
        if (r16 == (r12.size() - 1)) goto L47;
        IChainSpan r20 = ChainSpan.b.c(ChainSpan.h, null, 1, null).append(r19.a() + ": ");
        String r21 = a.e(r19.b());
        TextAppearanceSpan r22 = f.d().e(r10).c(Color.parseColor("#0B0505")).a(true).b();
        Intrinsics.checkNotNullExpressionValue(r22, "of().size(textSize).colo…505\")).bold(true).build()");
        r20.w(r21, new Object[]{r22}).h(new TeamUpShowInfoUtils$setTeamUpInfoTextForPublicScreen$2$1$1$1(r12, r16));
        r16 = r18;
        goto L32
    L47:
        return;
    L46:
        return;
    L40:
        return;
    L25:
        if (r11.isEmpty() == true) goto L28;
        r14 = false;
        goto L29
    }

    public final void b(int r4, @NotNull TeamUpGameInfoBean r5, @NotNull List<? extends TextView> r6, int r7) {
        Intrinsics.checkNotNullParameter(r5, "info");
        Intrinsics.checkNotNullParameter(r6, "textViewList");
        c0 r0 = ServiceManagerProxy.d();
        if (r0 == null) goto L8;
        m1 r1 = (m1) r0.U(m1.class);
        if (r1 == null) goto L9;
        r1.F9(r5.getGid(), new a(r5, r6, r4, r7));
        return;
    L9:
        return;
    }

    public final int g() {
        return c;
    }

    public final int h() {
        return f;
    }

    public final void i(int r5, @NotNull String r6, @NotNull List<c2> r7, @NotNull final Function1<? super Spannable, Unit> r8) {
        Intrinsics.checkNotNullParameter(r6, "type");
        Intrinsics.checkNotNullParameter(r7, "labelList");
        Intrinsics.checkNotNullParameter(r8, "callback");
        c2 r9 = d(r6, r7);
        if (r9 == null) goto L6;
        IChainSpan r10 = ChainSpan.b.c(ChainSpan.h, null, 1, null).append(r9.a() + ": ");
        String r11 = a.e(r9.b());
        TextAppearanceSpan r12 = f.d().e(r5).c(Color.parseColor("#0B0505")).a(true).b();
        Intrinsics.checkNotNullExpressionValue(r12, "of().size(textSize).colo…505\")).bold(true).build()");
        r10.w(r11, new Object[]{r12}).h(new TeamUpShowInfoUtils$getTeamUpShowText$1$1(r8));
        return;
    }

    public final void j(final int r10, @NotNull final String r11, @NotNull final List<c2> r12, @NotNull final List<? extends WeakReference<TextView>> r13, final int r14) {
        Intrinsics.checkNotNullParameter(r11, "gid");
        Intrinsics.checkNotNullParameter(r12, "labelList");
        Intrinsics.checkNotNullParameter(r13, "textViewList");
        UnifyConfig.INSTANCE.registerListener(BssCode.TEAM_UP_GAME_CARD_SHOW_INFO_CONFIG, new com.yy.hiyo.channel.cbase.module.teamup.utils.a(r11, r14, r10, r13, r12));
    }
}
