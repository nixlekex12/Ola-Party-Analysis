package com.yy.hiyo.match_game;

import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.utils.x0;
import com.yy.base.utils.y0;
import com.yy.hiyo.channel.base.bean.a2;
import com.yy.hiyo.channel.base.bean.b2;
import com.yy.hiyo.channel.base.service.m1;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.r;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class u {

    @NotNull
    public static final a b = null;

    @NotNull
    private final Map<String, y0<List<a2>>> a;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public interface b {
        void a(@NotNull String r1, @NotNull y0<List<a2>> r2);
    }

    @SourceDebugExtension
    public static final class c implements com.yy.appbase.callback.b<Boolean> {
        final /* synthetic */ String a;
        final /* synthetic */ u b;
        final /* synthetic */ b c;

        c(String r1, u r2, b r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        public static /* synthetic */ void a(b r0, String r1, y0 r2) {
            c(r0, r1, r2);
        }

        private static final void c(b r1, String r2, y0 r3) {
            Intrinsics.checkNotNullParameter(r1, "$callback");
            Intrinsics.checkNotNullParameter(r2, "$gid");
            Intrinsics.checkNotNullParameter(r3, "$result");
            r1.a(r2, r3);
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(Boolean r1, Object[] r2) {
            b(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r1, @Nullable String r2, @NotNull Object... r3) {
            Intrinsics.checkNotNullParameter(r3, "ext");
            com.yy.base.logger.m.l("TeamUpConfigManager", "getGameMatchConfig fail gid = " + this.a, new Object[0]);
        }

        public void b(@Nullable Boolean r3, @NotNull Object... r4) {
            Intrinsics.checkNotNullParameter(r4, "ext");
            com.yy.base.logger.m.l("TeamUpConfigManager", "getGameMatchConfig success gid = " + this.a, new Object[0]);
            List<a2> r5 = ((m1) ServiceManagerProxy.getService(m1.class)).a().getMatchConfigMap().get(this.a);
            if (r5 == null) goto L6;
            List r6 = r.U0(r5);
            if (r6 == null) goto L6;
        L7:
            final y0 r7 = new y0(r6);
            u.b(this.b).put(this.a, r7);
            final b r8 = this.c;
            final String r0 = this.a;
            com.yy.base.taskexecutor.u.W(new v(r8, r0, r7));
            return;
        L6:
            r6 = r.m();
            goto L7
        }
    }

    static {
        b = new a(null);
    }

    public u() {
        LinkedHashMap r0 = new LinkedHashMap();
        this.a = r0;
        b2 r1 = new b2();
        r1.h(true);
        r1.j("0");
        String r3 = x0.k(R.string.teamup_filter_none);
        Intrinsics.checkNotNullExpressionValue(r3, "getString(R.string.teamup_filter_none)");
        r1.i(r3);
        b2 r4 = new b2();
        r4.h(false);
        r4.j("1");
        String r6 = x0.k(R.string.teamup_filter_gender_male);
        Intrinsics.checkNotNullExpressionValue(r6, "getString(R.string.teamup_filter_gender_male)");
        r4.i(r6);
        b2 r7 = new b2();
        r7.h(false);
        r7.j("2");
        String r8 = x0.k(R.string.teamup_filter_gender_female);
        Intrinsics.checkNotNullExpressionValue(r8, "getString(R.string.teamup_filter_gender_female)");
        r7.i(r8);
        a2 r9 = new a2();
        r9.j("selector");
        r9.h("local_gender");
        String r10 = x0.k(R.string.teamup_filter_category_gender);
        Intrinsics.checkNotNullExpressionValue(r10, "getString(R.string.teamup_filter_category_gender)");
        r9.i(r10);
        r9.g(r.r(new b2[]{r1, r4, r7}));
        b2 r5 = new b2();
        r5.h(false);
        r5.j("1");
        String r11 = x0.k(R.string.dialog_btn_yes);
        Intrinsics.checkNotNullExpressionValue(r11, "getString(R.string.dialog_btn_yes)");
        r5.i(r11);
        b2 r12 = new b2();
        r12.h(false);
        r12.j("2");
        String r13 = x0.k(R.string.dialog_btn_no);
        Intrinsics.checkNotNullExpressionValue(r13, "getString(R.string.dialog_btn_no)");
        r12.i(r13);
        a2 r14 = new a2();
        r14.j("selector");
        r14.h("get_seat");
        String r15 = x0.k(R.string.teamup_filter_get_seat);
        Intrinsics.checkNotNullExpressionValue(r15, "getString(R.string.teamup_filter_get_seat)");
        r14.i(r15);
        r14.g(r.r(new b2[]{r5, r12}));
        r0.put("chat", new y0(r.p(new a2[]{r9, r14})));
        r0.put("multivideo", new y0(r.p(new a2[]{r9, r14})));
    }

    public static /* synthetic */ void a(b r0, String r1, y0 r2) {
        d(r0, r1, r2);
    }

    public static final /* synthetic */ Map b(u r0) {
        return r0.a;
    }

    private static final void d(b r1, String r2, y0 r3) {
        Intrinsics.checkNotNullParameter(r1, "$callback");
        Intrinsics.checkNotNullParameter(r2, "$gid");
        r1.a(r2, r3);
    }

    public final void c(@NotNull final String r3, @NotNull final b r4) {
        Intrinsics.checkNotNullParameter(r3, "gid");
        Intrinsics.checkNotNullParameter(r4, "callback");
        final y0<List<a2>> r0 = this.a.get(r3);
        if (r0 == null) goto L6;
        com.yy.base.taskexecutor.u.W(new t(r4, r3, r0));
        return;
    L6:
        ((m1) ServiceManagerProxy.getService(m1.class)).WI(r3, new c(r3, this, r4));
    }
}
