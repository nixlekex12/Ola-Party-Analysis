package com.yy.hiyo.channel.plugins.audiopk.pk.surrender;

import android.content.Context;
import android.os.SystemClock;
import androidx.lifecycle.n;
import com.live.party.R;
import com.yy.base.logger.m;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.dialog.frame.h;
import com.yy.hiyo.channel.plugins.audiopk.widget.theme.dialog.g;
import com.yy.hiyo.channel.plugins.audiopk.widget.theme.dialog.j;
import java.util.Set;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.collections.s0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class SurrenderView {

    @NotNull
    private final h a;
    private PkSurrenderPresenter b;

    public SurrenderView(@NotNull Context r2) {
        Intrinsics.checkNotNullParameter(r2, "context");
        this.a = new h(r2);
    }

    public static /* synthetic */ void a(SurrenderView r0, Unit r1) {
        g(r0, r1);
    }

    public static /* synthetic */ void b(SurrenderView r0, Set r1) {
        i(r0, r1);
    }

    public static /* synthetic */ void c(SurrenderView r0, Triple r1) {
        h(r0, r1);
    }

    public static final /* synthetic */ h d(SurrenderView r0) {
        return r0.a;
    }

    public static final /* synthetic */ PkSurrenderPresenter e(SurrenderView r0) {
        return r0.b;
    }

    private static final void g(SurrenderView r1, Unit r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        if (r2 == null) goto L5;
        boolean r3 = true;
    L6:
        r1.k(r3);
        return;
    L5:
        r3 = false;
        goto L6
    }

    private static final void h(SurrenderView r8, Triple r9) {
        Intrinsics.checkNotNullParameter(r8, "this$0");
        if (r9 == null) goto L5;
        boolean r2 = true;
        long r3 = ((Number) r9.getFirst()).longValue();
        String r5 = (String) r9.getSecond();
        long r6 = ((Number) r9.getThird()).longValue();
    L6:
        r8.l(r2, r3, r5, r6);
        return;
    L5:
        r2 = false;
        r3 = 0;
        r6 = 0;
        r5 = "";
        goto L6
    }

    private static final void i(SurrenderView r1, Set r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        if (r2 == null) goto L5;
        r1.j(true, r2);
        return;
    L5:
        r1.j(false, s0.d());
    }

    private final void j(boolean r4, Set<Long> r5) {
        if (r4 == false) goto L11;
        com.yy.hiyo.channel.plugins.audiopk.widget.theme.dialog.c r6 = new com.yy.hiyo.channel.plugins.audiopk.widget.theme.dialog.c(3);
        r6.m(x0.k(R.string.title_audio_pk_cannot_surrender));
        r6.s(r5);
        PkSurrenderPresenter r7 = this.b;
        PkSurrenderPresenter r0 = null;
        if (r7 != null) goto L6;
        Intrinsics.x("presenter");
        r7 = null;
    L6:
        int r8 = r7.If();
        PkSurrenderPresenter r2 = this.b;
        if (r2 != null) goto L9;
        Intrinsics.x("presenter");
    L10:
        r6.l(r8, r0.Jf());
        this.a.y(r6);
        return;
    L9:
        r0 = r2;
        goto L10
    L11:
        this.a.a();
    }

    private final void k(boolean r5) {
        if (r5 == false) goto L11;
        j r6 = new j(1);
        r6.m(x0.k(R.string.title_surrender_appeal));
        String r0 = x0.k(R.string.tips_surrender_confirm);
        Intrinsics.checkNotNullExpressionValue(r0, "getString(R.string.tips_surrender_confirm)");
        r6.s(r0);
        r6.w(x0.k(R.string.cancel));
        r6.u(x0.k(R.string.tips_surrender_text));
        r6.t(new SurrenderView$showSurrenderConfirmDialog$surrenderConfirmDialog$1$1(this));
        PkSurrenderPresenter r1 = this.b;
        PkSurrenderPresenter r2 = null;
        if (r1 != null) goto L6;
        Intrinsics.x("presenter");
        r1 = null;
    L6:
        int r3 = r1.If();
        PkSurrenderPresenter r4 = this.b;
        if (r4 != null) goto L9;
        Intrinsics.x("presenter");
    L10:
        r6.l(r3, r2.Jf());
        this.a.y(r6);
        return;
    L9:
        r2 = r4;
        goto L10
    L11:
        this.a.a();
    }

    private final void l(boolean r10, long r11, final String r13, long r14) {
        if (r10 == false) goto L25;
        PkSurrenderPresenter r12 = this.b;
        PkSurrenderPresenter r2 = null;
        if (r12 != null) goto L6;
        Intrinsics.x("presenter");
        r12 = null;
    L6:
        long r4 = r12.Kf() - (SystemClock.elapsedRealtime() - r14);
        m.l("SurrenderView", "showSurrenderVoteDialog receiveAt " + r14 + ", countDown " + r4, new Object[0]);
        long r0 = r4 - 3000;
        if (r0 <= 1000) goto L10;
        r4 = r0;
    L10:
        if (r4 > 1000) goto L17;
        this.a.a();
        PkSurrenderPresenter r15 = this.b;
        if (r15 != null) goto L14;
        Intrinsics.x("presenter");
    L15:
        r2.Pf(false, r13);
        m.w("SurrenderView", "showSurrenderVoteDialog time out，" + r4, new Object[0]);
        return;
    L14:
        r2 = r15;
        goto L15
    L17:
        g r16 = new g(2, r4);
        r16.m(x0.k(R.string.title_audio_pk_req_surrender));
        r16.B(r11);
        PkSurrenderPresenter r17 = this.b;
        if (r17 != null) goto L20;
        Intrinsics.x("presenter");
        r17 = null;
    L20:
        int r18 = r17.If();
        PkSurrenderPresenter r19 = this.b;
        if (r19 != null) goto L23;
        Intrinsics.x("presenter");
    L24:
        r16.l(r18, r2.Jf());
        r16.A(new SurrenderView$showSurrenderVoteDialog$dialog$1$1(this, r13));
        this.a.y(r16);
        return;
    L23:
        r2 = r19;
        goto L24
    L25:
        this.a.a();
    }

    public final void f(@NotNull n r3, @NotNull PkSurrenderPresenter r4) {
        Intrinsics.checkNotNullParameter(r3, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(r4, "presenter");
        this.b = r4;
        r4.Gf().j(r3, new d(this));
        r4.Hf().j(r3, new e(this));
        r4.Ff().j(r3, new f(this));
        r4.Qf(new SurrenderView$setPresenter$4(this));
    }
}
