package com.yy.hiyo.channel.plugins.audiopk.pk.start;

import android.content.Context;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;
import biz.CInfo;
import biz.UserInfo;
import com.live.party.R;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.w0;
import com.yy.hiyo.channel.component.theme.ThemePresenter;
import com.yy.hiyo.channel.plugins.audiopk.pk.AbsAudioPkPresenter;
import com.yy.hiyo.channel.plugins.audiopk.pk.contribution.PkContributionPresenter;
import com.yy.hiyo.channel.plugins.audiopk.room.AudioPkContext;
import com.yy.hiyo.channel.plugins.audiopk.room.seat.AudioPkSeatPresenter;
import com.yy.weight.YYPlaceHolderView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Triple;
import kotlin.collections.g0;
import kotlin.collections.r;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;
import net.ihago.channel.srv.roompk.TeamTheme;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public class PkStartAnimPresenter extends AbsAudioPkPresenter implements com.yy.hiyo.channel.cbase.context.e {

    @NotNull
    private static final a m = null;
    private int h;

    @Nullable
    private com.yy.hiyo.channel.plugins.audiopk.widget.theme.a i;

    @NotNull
    private final com.yy.appbase.safelivedata.a<d> j;

    @NotNull
    private final com.yy.appbase.safelivedata.a<d> k;

    @NotNull
    private final com.yy.appbase.safelivedata.a<Triple<Boolean, Boolean, String>> l;

    private static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements com.yy.hiyo.channel.plugins.audiopk.widget.theme.f {
        final /* synthetic */ PkStartAnimPresenter a;

        b(PkStartAnimPresenter r1) {
            this.a = r1;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.yy.hiyo.channel.plugins.audiopk.widget.theme.f
        public void a(int r2, boolean r3, @Nullable com.yy.hiyo.dyres.inner.d r4, @Nullable Integer r5) {
            if (PkStartAnimPresenter.uf(this.a) != r2) goto L5;
            return;
        L5:
            if (this.a.isDestroyed() == true) goto L14;
            PkStartAnimPresenter.vf(this.a, r2);
            if (r2 != TeamTheme.TEAM_THEME_ICE.getValue()) goto L10;
            int r6 = R.drawable.audio_pk_blue_vs_red_bg_min;
        L11:
            ((ThemePresenter) ((AudioPkContext) this.a.getMvpContext()).getPresenter(ThemePresenter.class)).Q9().q(new com.yy.hiyo.channel.base.bean.theme.a(r6, r4, true));
            return;
        L10:
            r6 = R.drawable.audio_pk_red_vs_blue_bg_min;
            goto L11
        }
    }

    static {
        m = new a(null);
    }

    public PkStartAnimPresenter() {
        this.h = TeamTheme.TEAM_THEME_NONE.getValue();
        this.j = new com.yy.appbase.safelivedata.a();
        this.k = new com.yy.appbase.safelivedata.a();
        com.yy.appbase.safelivedata.a.C0763a r0 = com.yy.appbase.safelivedata.a.m;
        Boolean r2 = Boolean.FALSE;
        this.l = r0.a(new Triple(r2, r2, ""));
    }

    private static final void Cf(final PkStartAnimPresenter r3, final View r4) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        Intrinsics.checkNotNullParameter(r4, "$container");
        r3.l.j(r3.mo770getLifeCycleOwner(), new g(r3, r4));
        com.yy.hiyo.channel.plugins.audiopk.widget.theme.b r5 = com.yy.hiyo.channel.plugins.audiopk.widget.theme.b.a;
        int r0 = r5.i();
        com.yy.hiyo.pk.base.audio.bean.m r1 = r3.jf().getOwnTeam();
        if (r1 == null) goto L5;
        int r2 = r1.d();
    L6:
        com.yy.hiyo.channel.plugins.audiopk.widget.theme.a r6 = r5.B(r0, r2).a();
        r3.i = r6;
        if (r6 == null) goto L10;
        r6.a(new b(r3));
        return;
    L10:
        return;
    L5:
        r2 = TeamTheme.TEAM_THEME_NONE.getValue();
        goto L6
    }

    private static final void Df(PkStartAnimPresenter r1, View r2, Triple r3) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "$container");
        if (com.yy.appbase.extension.a.a((Boolean) r3.getFirst()) == false) goto L6;
        r1.Af((YYPlaceHolderView) r2);
        return;
    }

    private static final void Ff(PkStartAnimPresenter r14, YYPlaceHolderView r15) {
        Intrinsics.checkNotNullParameter(r14, "this$0");
        Intrinsics.checkNotNullParameter(r15, "$container");
        if (r14.jf().getPkState() == 100) goto L5;
    L7:
        boolean r0 = false;
    L8:
        StringBuilder r4 = new StringBuilder();
        r4.append("startGuide state ");
        r4.append(r14.jf().getPkState());
        r4.append(", flag ");
        com.yy.hiyo.channel.cbase.e r5 = com.yy.hiyo.channel.cbase.e.b;
        r4.append(r5.getBoolean("SHOW_GUIDE", true));
        r4.append(", canShow ");
        r4.append(r0);
        com.yy.base.logger.m.l("FTAPk.PkStartAnim", r4.toString(), new Object[0]);
        if (r0 == true) goto L11;
        return;
    L11:
        r5.putBoolean("SHOW_GUIDE", false);
        Context r9 = r15.getContext();
        Intrinsics.checkNotNullExpressionValue(r9, "container.context");
        final PkGuideView r1 = new PkGuideView(r9, null, 0, 6, null);
        IntRange r2 = new IntRange(0, 3);
        final ArrayList r6 = new ArrayList(r.w(r2, 10));
        Iterator<Integer> r3 = r2.iterator();
    L13:
        if (r3.hasNext() == false) goto L15;
        View r7 = ((AudioPkSeatPresenter) r14.getPresenter(AudioPkSeatPresenter.class)).Kf(((g0) r3).nextInt());
        int[] r8 = new int[2];
        Intrinsics.checkNotNullExpressionValue(r7, "seatView");
        r14.wf(r7, r8);
        float r10 = r8[0];
        float r11 = r8[1];
        r6.add(new RectF(r10, r11, r7.getMeasuredWidth() + r10, r7.getMeasuredHeight() + r11));
        goto L13
    L15:
        com.yy.hiyo.channel.plugins.audiopk.pk.contribution.m r12 = ((PkContributionPresenter) r14.getPresenter(PkContributionPresenter.class)).Jf();
        int[] r13 = new int[2];
        Intrinsics.e(r12);
        r14.wf(r12, r13);
        final RectF r16 = new RectF(0.0f, r13[1] - CommonExtensionsKt.d(Float.valueOf(8.0f)).floatValue(), w0.i(), (r13[1] + r12.getMeasuredHeight()) + CommonExtensionsKt.d(16).floatValue());
        r15.c(r1);
        r1.post(new h(r1, r6, r16));
        return;
    L5:
        if (com.yy.hiyo.channel.cbase.e.b.getBoolean("SHOW_GUIDE", true) == false) goto L7;
        r0 = true;
        goto L8
    }

    private static final void Gf(PkGuideView r1, List r2, RectF r3) {
        Intrinsics.checkNotNullParameter(r1, "$guideView");
        Intrinsics.checkNotNullParameter(r2, "$seatLocation");
        Intrinsics.checkNotNullParameter(r3, "$contributeLocation");
        r1.B3(r2, r3);
        r1.u3();
    }

    private final void Hf(String r12, boolean r13) {
        com.yy.base.logger.m.l("FTAPk.PkStartAnim", "updateStartInfo " + r12 + ", countDownAnim " + r13, new Object[0]);
        com.yy.hiyo.pk.base.audio.a r0 = jf();
        com.yy.appbase.safelivedata.a<d> r2 = this.j;
        com.yy.hiyo.pk.base.audio.bean.m r5 = r0.getOwnTeam();
        String r6 = null;
        if (r5 == null) goto L7;
        CInfo r7 = r5.a();
        if (r7 == null) goto L7;
        Long r8 = r7.creator;
    L8:
        long r9 = CommonExtensionsKt.p(r8);
        com.yy.hiyo.pk.base.audio.bean.m r10 = r0.getOwnTeam();
        if (r10 == null) goto L13;
        UserInfo r11 = r10.c();
        if (r11 == null) goto L13;
        String r14 = r11.avatar;
    L14:
        String r15 = "";
        if (r14 != null) goto L17;
        r14 = "";
    L17:
        com.yy.hiyo.pk.base.audio.bean.m r16 = r0.getOwnTeam();
        if (r16 == null) goto L22;
        CInfo r17 = r16.a();
        if (r17 == null) goto L22;
        String r18 = r17.name;
    L23:
        if (r18 != null) goto L25;
        r18 = "";
    L25:
        r2.q(new d(r9, r14, r18));
        com.yy.appbase.safelivedata.a<d> r3 = this.k;
        com.yy.hiyo.pk.base.audio.bean.m r19 = r0.getOtherTeam();
        if (r19 == null) goto L30;
        CInfo r20 = r19.a();
        if (r20 == null) goto L30;
        Long r21 = r20.creator;
    L31:
        long r22 = CommonExtensionsKt.p(r21);
        com.yy.hiyo.pk.base.audio.bean.m r23 = r0.getOtherTeam();
        if (r23 == null) goto L36;
        UserInfo r24 = r23.c();
        if (r24 == null) goto L36;
        String r25 = r24.avatar;
    L37:
        if (r25 != null) goto L39;
        r25 = "";
    L39:
        com.yy.hiyo.pk.base.audio.bean.m r1 = r0.getOtherTeam();
        if (r1 == null) goto L44;
        CInfo r4 = r1.a();
        if (r4 == null) goto L44;
        r6 = r4.name;
    L44:
        if (r6 == null) goto L47;
        r15 = r6;
    L47:
        r3.q(new d(r22, r25, r15));
        this.l.q(new Triple(Boolean.TRUE, Boolean.valueOf(r13), r12));
        com.yy.base.logger.m.l("FTAPk.PkStartAnim", "ownInfo " + this.j.f() + ", otherInfo " + this.k.f(), new Object[0]);
        return;
    L36:
        r25 = null;
    L30:
        r21 = null;
    L22:
        r18 = null;
    L13:
        r14 = null;
    L7:
        r8 = null;
        goto L8
    }

    public static /* synthetic */ void qf(PkStartAnimPresenter r0, View r1, Triple r2) {
        Df(r0, r1, r2);
    }

    public static /* synthetic */ void rf(PkGuideView r0, List r1, RectF r2) {
        Gf(r0, r1, r2);
    }

    public static /* synthetic */ void sf(PkStartAnimPresenter r0, View r1) {
        Cf(r0, r1);
    }

    public static /* synthetic */ void tf(PkStartAnimPresenter r0, YYPlaceHolderView r1) {
        Ff(r0, r1);
    }

    public static final /* synthetic */ int uf(PkStartAnimPresenter r0) {
        return r0.h;
    }

    public static final /* synthetic */ void vf(PkStartAnimPresenter r0, int r1) {
        r0.h = r1;
    }

    private final void wf(View r1, int[] r2) {
        r1.getLocationOnScreen(r2);
    }

    public void Af(@NotNull final YYPlaceHolderView r9) {
        Intrinsics.checkNotNullParameter(r9, "container");
        Context r2 = r9.getContext();
        Intrinsics.checkNotNullExpressionValue(r2, "container.context");
        AttributeSet r3 = null;
        int r4 = 0;
        PkStartAnimView r0 = new PkStartAnimView(r2, r3, r4, new PkStartAnimPresenter$initStartAnimView$animView$1(this, r9), 6, null);
        r9.c(r0);
        r0.setPresenter(this);
    }

    public final void Bf(@NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, "pkId");
        com.yy.base.logger.m.l("FTAPk.PkStartAnim", "onAnimEnd pkId " + r4 + ", playAnim: " + this.l.f(), new Object[0]);
        Triple<Boolean, Boolean, String> r0 = this.l.f();
        Boolean r1 = null;
        if (r0 == null) goto L5;
        String r2 = r0.getThird();
    L7:
        if (Intrinsics.c(r4, r2) == false) goto L15;
        Triple<Boolean, Boolean, String> r3 = this.l.f();
        if (r3 == null) goto L12;
        r1 = r3.getFirst();
    L12:
        if (com.yy.appbase.extension.a.a(r1) == false) goto L16;
        com.yy.appbase.safelivedata.a<Triple<Boolean, Boolean, String>> r5 = this.l;
        Boolean r6 = Boolean.FALSE;
        r5.q(new Triple(r6, r6, r4));
        return;
    L16:
        return;
    L15:
        return;
    L5:
        r2 = null;
        goto L7
    }

    protected final void Ef(@NotNull final YYPlaceHolderView r3) {
        Intrinsics.checkNotNullParameter(r3, "container");
        u.X(com.yy.hiyo.mvp.base.callback.n.f(this, new e(this, r3)), 500);
    }

    @Override // com.yy.hiyo.channel.plugins.audiopk.pk.AbsAudioPkPresenter, com.yy.hiyo.channel.plugins.audiopk.pk.a
    public void T5(@NotNull String r2, int r3, int r4) {
        Intrinsics.checkNotNullParameter(r2, "pkId");
        Triple<Boolean, Boolean, String> r5 = this.l.f();
        if (r5 == null) goto L5;
        String r6 = r5.getThird();
    L7:
        if (Intrinsics.c(r2, r6) == false) goto L9;
        return;
    L9:
        if (r4 != 99) goto L11;
    L20:
        if (r4 != 99) goto L22;
        boolean r7 = true;
    L23:
        Hf(r2, r7);
        return;
    L22:
        r7 = false;
        goto L23
    L11:
        if (r4 == 100) goto L20;
        if (r4 == 101) goto L20;
        if (r4 == 102) goto L20;
        if (r4 == 301) goto L20;
        if (r4 == 500) goto L20;
        return;
    L5:
        r6 = null;
        goto L7
    }

    @Override // com.yy.hiyo.channel.cbase.context.e
    public void ta(@NotNull final View r3) {
        Intrinsics.checkNotNullParameter(r3, "container");
        if ((r3 instanceof YYPlaceHolderView) == true) goto L5;
        return;
    L5:
        u.X(com.yy.hiyo.mvp.base.callback.n.f(this, new f(this, r3)), 1600);
    }

    @NotNull
    public final com.yy.appbase.safelivedata.a<d> xf() {
        return this.k;
    }

    @NotNull
    public final com.yy.appbase.safelivedata.a<d> yf() {
        return this.j;
    }

    @NotNull
    public final com.yy.appbase.safelivedata.a<Triple<Boolean, Boolean, String>> zf() {
        return this.l;
    }
}
