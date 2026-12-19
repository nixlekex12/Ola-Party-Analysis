package com.yy.hiyo.channel.plugins.audiopk.pk.result;

import android.content.Context;
import android.view.View;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.hiyo.channel.plugins.audiopk.pk.AbsAudioPkPresenter;
import com.yy.weight.YYPlaceHolderView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.j0;
import kotlin.collections.r;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.o;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public class PkResultViewModel extends AbsAudioPkPresenter implements com.yy.hiyo.channel.cbase.context.e {

    @NotNull
    private final com.yy.appbase.safelivedata.a<Boolean> h;

    @NotNull
    private final com.yy.appbase.safelivedata.a<b> i;

    @NotNull
    private final com.yy.appbase.safelivedata.a<List<com.yy.hiyo.pk.base.audio.bean.a>> j;

    public PkResultViewModel() {
        this.h = new com.yy.appbase.safelivedata.a();
        this.i = new com.yy.appbase.safelivedata.a();
        this.j = new com.yy.appbase.safelivedata.a();
    }

    private static final void Af(PkResultViewModel r1, View r2, Boolean r3) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "$container");
        if (com.yy.appbase.extension.a.a(r3) == false) goto L6;
        YYPlaceHolderView r4 = (YYPlaceHolderView) r2;
        Context r5 = r4.getContext();
        Intrinsics.checkNotNullExpressionValue(r5, "container.context");
        PkResultView r6 = r1.wf(r5);
        r4.c(r6);
        r6.setViewModel(r1);
        return;
    }

    public static /* synthetic */ void qf(PkResultViewModel r0, View r1, Boolean r2) {
        Af(r0, r1, r2);
    }

    public static /* synthetic */ void rf(PkResultViewModel r0) {
        zf(r0);
    }

    private static final void zf(PkResultViewModel r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.h.q(Boolean.FALSE);
    }

    @Override // com.yy.hiyo.channel.plugins.audiopk.pk.AbsAudioPkPresenter, com.yy.hiyo.channel.plugins.audiopk.pk.a
    public void onPkEnd(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "pkId");
        this.h.q(Boolean.FALSE);
    }

    @Override // com.yy.hiyo.channel.plugins.audiopk.pk.AbsAudioPkPresenter, com.yy.hiyo.channel.plugins.audiopk.pk.a
    public void onPkPunish(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "pkId");
        this.h.q(Boolean.FALSE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.yy.hiyo.channel.plugins.audiopk.pk.AbsAudioPkPresenter, com.yy.hiyo.channel.plugins.audiopk.pk.a
    public void onPkShowResult(@NotNull String r8) {
        Intrinsics.checkNotNullParameter(r8, "pkId");
        super.onPkShowResult(r8);
        com.yy.hiyo.pk.base.audio.a r9 = jf();
        String r0 = jf().getPkResultCid();
        if (Intrinsics.c(e(), r0) == false) goto L5;
        long r1 = jf().getPkResultWinNumber();
    L6:
        this.i.q(vf(r0, r9, r1));
        List<com.yy.hiyo.pk.base.audio.bean.a> r10 = sf();
        ArrayList r2 = new ArrayList(r.w(r10, 10));
        Iterator<T> r11 = r10.iterator();
    L8:
        if (r11.hasNext() == false) goto L10;
        com.yy.hiyo.pk.base.audio.bean.a r3 = (com.yy.hiyo.pk.base.audio.bean.a) r11.next();
        r2.add(o.a(Integer.valueOf(r3.b()), r3));
        goto L8
    L10:
        Map r12 = j0.t(r2);
        this.j.q(r.p(new com.yy.hiyo.pk.base.audio.bean.a[]{r12.get(1), r12.get(2), r12.get(3)}));
        this.h.q(Boolean.TRUE);
        if (jf().getStateLeftSeconds() <= 2) goto L13;
        long r4 = jf().getStateLeftSeconds() * ((long) 1000);
    L14:
        m.l("FTAPk.PkResult", "onPkResult pkResult " + this.i.f() + ", contributors " + this.j.f() + ", delay " + r4 + " ms", new Object[0]);
        u.X(new h(this), r4);
        return;
    L13:
        r4 = 3000;
        goto L14
    L5:
        r1 = 0;
        goto L6
    }

    @Override // com.yy.hiyo.channel.plugins.audiopk.pk.AbsAudioPkPresenter, com.yy.hiyo.channel.plugins.audiopk.pk.a
    public void onPkStart(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "pkId");
        this.h.q(Boolean.FALSE);
    }

    @NotNull
    public List<com.yy.hiyo.pk.base.audio.bean.a> sf() {
        return jf().getOwnContributionUsers();
    }

    @Override // com.yy.hiyo.channel.cbase.context.e
    public void ta(@NotNull final View r4) {
        Intrinsics.checkNotNullParameter(r4, "container");
        if ((r4 instanceof YYPlaceHolderView) == true) goto L5;
        return;
    L5:
        this.h.j(mo770getLifeCycleOwner(), new g(this, r4));
    }

    @NotNull
    public final com.yy.appbase.safelivedata.a<List<com.yy.hiyo.pk.base.audio.bean.a>> tf() {
        return this.j;
    }

    @NotNull
    public final com.yy.appbase.safelivedata.a<b> uf() {
        return this.i;
    }

    @NotNull
    public b vf(@Nullable String r2, @NotNull com.yy.hiyo.pk.base.audio.a r3, long r4) {
        Intrinsics.checkNotNullParameter(r3, "pkData");
        if (r2 != null) goto L5;
    L8:
        boolean r0 = true;
    L9:
        if (r0 == true) goto L20;
        com.yy.hiyo.pk.base.audio.bean.m r5 = r3.getOwnTeam();
        if (r5 == null) goto L14;
        String r6 = r5.b();
    L16:
        if (Intrinsics.c(r2, r6) == false) goto L19;
        return new j(r4);
    L19:
        return a.a;
    L14:
        r6 = null;
        goto L16
    L20:
        return i.a;
    L5:
        if (r2.length() == 0) goto L8;
        r0 = false;
        goto L9
    }

    @NotNull
    public PkResultView wf(@NotNull Context r8) {
        Intrinsics.checkNotNullParameter(r8, "context");
        return new PkResultView(r8, null, 0, 6, null);
    }

    public final void xf() {
        this.h.n(Boolean.FALSE);
    }

    @NotNull
    public final com.yy.appbase.safelivedata.a<Boolean> yf() {
        return this.h;
    }
}
