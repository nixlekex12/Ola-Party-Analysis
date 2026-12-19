package com.yy.hiyo.channel.plugins.audiopk.pk.surrender;

import android.os.Handler;
import android.os.SystemClock;
import androidx.annotation.MainThread;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.t;
import com.facebook.ads.AdError;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.hiyo.channel.plugins.audiopk.invite.data.g;
import com.yy.hiyo.channel.plugins.audiopk.invite.data.h;
import com.yy.hiyo.channel.plugins.audiopk.pk.AbsAudioPkPresenter;
import com.yy.hiyo.channel.plugins.audiopk.room.AudioPkContext;
import com.yy.hiyo.channel.plugins.audiopk.service.AudioPkService;
import com.yy.hiyo.mvp.base.callback.n;
import com.yy.hiyo.pk.base.audio.bean.j;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.collections.r;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.z;
import net.ihago.channel.srv.roompk.AcceptSurrenderNotify;
import net.ihago.channel.srv.roompk.RejectSurrenderNotify;
import net.ihago.channel.srv.roompk.SurrenderNotify;
import net.ihago.channel.srv.roompk.TeamTheme;
import net.ihago.channel.srv.roompk.TeamsNotify;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class PkSurrenderPresenter extends AbsAudioPkPresenter {
    private t<Boolean> h;
    private t<Unit> i;
    private t<Triple<Long, String, Long>> j;
    private t<Set<Long>> k;

    @NotNull
    private final Handler l;

    @NotNull
    private volatile SurrenderTransitionState m;

    @NotNull
    private final Object n;

    @NotNull
    private final Set<Long> o;

    @NotNull
    private volatile SurrenderTransitionState p;

    @NotNull
    private final Object q;

    @NotNull
    private final Set<Long> r;

    @Nullable
    private Function0<Unit> s;

    @Nullable
    private Runnable t;

    @SourceDebugExtension
    public static final class a implements com.yy.hiyo.pk.base.audio.f {
        final /* synthetic */ PkSurrenderPresenter a;

        a(PkSurrenderPresenter r1) {
            this.a = r1;
        }

        private final void e(boolean r10, long r11, boolean r13) {
            if (r10 == true) goto L4;
        L7:
            if (r10 == false) goto L9;
        L12:
            PkSurrenderPresenter r0 = this.a;
            if (r10 == false) goto L15;
            Set r1 = PkSurrenderPresenter.wf(r0);
        L16:
            if (r13 == true) goto L18;
            r1.add(Long.valueOf(r11));
        L18:
            com.yy.hiyo.pk.base.audio.a r4 = this.a.jf();
            Intrinsics.f(r4, "null cannot be cast to non-null type com.yy.hiyo.channel.plugins.audiopk.pk.data.AudioPkDataImpl");
            com.yy.hiyo.channel.plugins.audiopk.pk.data.b r5 = (com.yy.hiyo.channel.plugins.audiopk.pk.data.b) r4;
            if (r10 == false) goto L29;
            List<j> r2 = r5.n();
            ArrayList r6 = new ArrayList();
            Iterator<T> r3 = r2.iterator();
        L22:
            if (r3.hasNext() == false) goto L38;
            Object r7 = r3.next();
            Long r8 = ((j) r7).d().uid;
            Intrinsics.checkNotNullExpressionValue(r8, "it.user.uid");
            if (r8.longValue() <= 0) goto L26;
            boolean r9 = true;
        L27:
            if (r9 == false) goto L22;
            r6.add(r7);
            goto L22
        L26:
            r9 = false;
        L38:
            Iterator r12 = r6.iterator();
        L39:
            Object r14 = null;
            if (r12.hasNext() == false) goto L47;
            Object r15 = r12.next();
            if (((j) r15).c() != 2) goto L44;
            boolean r16 = true;
        L45:
            if (r16 == false) goto L39;
        L48:
            if (r15 == null) goto L51;
            SurrenderResult r17 = SurrenderResult.Waiting.INSTANCE;
        L65:
            PkSurrenderPresenter.Af(this.a, r10, r17);
            return;
        L51:
            if ((!r1.isEmpty()) == false) goto L53;
            r17 = new SurrenderResult.NoSurrender(r1);
            goto L65
        L53:
            Iterator r18 = r6.iterator();
        L55:
            if (r18.hasNext() == false) goto L62;
            Object r19 = r18.next();
            if (((j) r19).c() != 0) goto L59;
            boolean r20 = true;
        L60:
            if (r20 == false) goto L55;
            r14 = r19;
            goto L62
        L59:
            r20 = false;
        L62:
            if (r14 == null) goto L64;
            r17 = SurrenderResult.Unknown.INSTANCE;
            goto L65
        L64:
            r17 = SurrenderResult.Surrender.INSTANCE;
            goto L65
        L44:
            r16 = false;
            goto L45
        L47:
            r15 = null;
            goto L48
        L29:
            List<j> r21 = r5.m();
            r6 = new ArrayList();
            Iterator<T> r22 = r21.iterator();
        L31:
            if (r22.hasNext() == false) goto L38;
            Object r23 = r22.next();
            Long r24 = ((j) r23).d().uid;
            Intrinsics.checkNotNullExpressionValue(r24, "it.user.uid");
            if (r24.longValue() <= 0) goto L35;
            boolean r25 = true;
        L36:
            if (r25 == false) goto L31;
            r6.add(r23);
            goto L31
        L35:
            r25 = false;
            goto L36
        L15:
            r1 = PkSurrenderPresenter.uf(r0);
            goto L16
        L9:
            if ((PkSurrenderPresenter.tf(this.a) instanceof SurrenderTransitionState.None) == false) goto L12;
            PkSurrenderPresenter.Af(this.a, r10, SurrenderResult.None.INSTANCE);
            return;
        L4:
            if ((PkSurrenderPresenter.vf(this.a) instanceof SurrenderTransitionState.None) == false) goto L7;
            PkSurrenderPresenter.Af(this.a, r10, SurrenderResult.None.INSTANCE);
        }

        @Override // com.yy.hiyo.pk.base.audio.f
        public void a(@NotNull TeamsNotify r9) {
            Intrinsics.checkNotNullParameter(r9, "notify");
            m.l("FTAPk_PkSurrenderPresenter", "team update", new Object[0]);
            String r2 = "";
            if ((PkSurrenderPresenter.vf(this.a) instanceof SurrenderTransitionState.None) == false) goto L23;
            com.yy.hiyo.pk.base.audio.a r0 = this.a.jf();
            Intrinsics.f(r0, "null cannot be cast to non-null type com.yy.hiyo.channel.plugins.audiopk.pk.data.AudioPkDataImpl");
            Iterator<T> r1 = ((com.yy.hiyo.channel.plugins.audiopk.pk.data.b) r0).n().iterator();
        L6:
            if (r1.hasNext() == false) goto L13;
            Object r6 = r1.next();
            if (((j) r6).c() == 0) goto L10;
            boolean r7 = true;
        L11:
            if (r7 == false) goto L6;
        L14:
            j r8 = (j) r6;
            if (r8 == null) goto L23;
            m.d("FTAPk_PkSurrenderPresenter", "ownseat surrender state is not none!! " + r8, new Object[0]);
            com.yy.hiyo.pk.base.audio.a r3 = this.a.jf();
            Intrinsics.f(r3, "null cannot be cast to non-null type com.yy.hiyo.channel.plugins.audiopk.pk.data.AudioPkDataImpl");
            com.yy.hiyo.channel.plugins.audiopk.pk.data.b r4 = (com.yy.hiyo.channel.plugins.audiopk.pk.data.b) r3;
            com.yy.hiyo.pk.base.audio.bean.m r10 = this.a.jf().getOwnTeam();
            if (r10 == null) goto L20;
            String r11 = r10.b();
            if (r11 == null) goto L20;
        L21:
            r4.l(r11);
        L20:
            r11 = "";
            goto L21
        L10:
            r7 = false;
            goto L11
        L13:
            r6 = null;
        L23:
            if ((PkSurrenderPresenter.tf(this.a) instanceof SurrenderTransitionState.None) == false) goto L44;
            com.yy.hiyo.pk.base.audio.a r5 = this.a.jf();
            Intrinsics.f(r5, "null cannot be cast to non-null type com.yy.hiyo.channel.plugins.audiopk.pk.data.AudioPkDataImpl");
            Iterator<T> r12 = ((com.yy.hiyo.channel.plugins.audiopk.pk.data.b) r5).m().iterator();
        L26:
            if (r12.hasNext() == false) goto L33;
            Object r13 = r12.next();
            if (((j) r13).c() == 0) goto L30;
            boolean r14 = true;
        L31:
            if (r14 == false) goto L26;
        L34:
            j r15 = (j) r13;
            if (r15 == null) goto L44;
            m.d("FTAPk_PkSurrenderPresenter", "otherseat surrender state is not none!! " + r15, new Object[0]);
            com.yy.hiyo.pk.base.audio.a r16 = this.a.jf();
            Intrinsics.f(r16, "null cannot be cast to non-null type com.yy.hiyo.channel.plugins.audiopk.pk.data.AudioPkDataImpl");
            com.yy.hiyo.channel.plugins.audiopk.pk.data.b r17 = (com.yy.hiyo.channel.plugins.audiopk.pk.data.b) r16;
            com.yy.hiyo.pk.base.audio.bean.m r18 = this.a.jf().getOtherTeam();
            if (r18 == null) goto L42;
            String r19 = r18.b();
            if (r19 == null) goto L42;
            r2 = r19;
        L42:
            r17.l(r2);
            goto L44
        L30:
            r14 = false;
            goto L31
        L33:
            r13 = null;
        L44:
            if ((PkSurrenderPresenter.vf(this.a) instanceof SurrenderTransitionState.Started) == true) goto L46;
            return;
        L46:
            if (this.a.O8() == false) goto L48;
            return;
        L48:
            if (this.a.Hf().f() == null) goto L63;
            this.a.Hf().q(null);
            return;
        }

        @Override // com.yy.hiyo.pk.base.audio.f
        public void b(@NotNull AcceptSurrenderNotify r8) {
            Intrinsics.checkNotNullParameter(r8, "notify");
            m.l("FTAPk_PkSurrenderPresenter", "notify: " + r8.uid + " accept surrender", new Object[0]);
            PkSurrenderPresenter r0 = this.a;
            String r1 = r8.cid;
            Intrinsics.checkNotNullExpressionValue(r1, "notify.cid");
            boolean r2 = PkSurrenderPresenter.yf(r0, r1);
            PkSurrenderPresenter r3 = this.a;
            if (r2 == false) goto L5;
            SurrenderTransitionState r4 = PkSurrenderPresenter.vf(r3);
        L7:
            if ((r4 instanceof SurrenderTransitionState.Started) == false) goto L10;
            com.yy.hiyo.pk.base.audio.a r5 = this.a.jf();
            Intrinsics.f(r5, "null cannot be cast to non-null type com.yy.hiyo.channel.plugins.audiopk.pk.data.AudioPkDataImpl");
            String r6 = r8.cid;
            Intrinsics.checkNotNullExpressionValue(r6, "notify.cid");
            Long r7 = r8.uid;
            Intrinsics.checkNotNullExpressionValue(r7, "notify.uid");
            ((com.yy.hiyo.channel.plugins.audiopk.pk.data.b) r5).Y(r6, r7.longValue(), 1);
            Long r9 = r8.uid;
            Intrinsics.checkNotNullExpressionValue(r9, "notify.uid");
            e(r2, r9.longValue(), true);
            return;
        L10:
            return;
        L5:
            r4 = PkSurrenderPresenter.tf(r3);
            goto L7
        }

        @Override // com.yy.hiyo.pk.base.audio.f
        public void c(@NotNull RejectSurrenderNotify r9) {
            Intrinsics.checkNotNullParameter(r9, "notify");
            m.l("FTAPk_PkSurrenderPresenter", "notify: " + r9.uid + " reject surrender", new Object[0]);
            PkSurrenderPresenter r0 = this.a;
            String r2 = r9.cid;
            Intrinsics.checkNotNullExpressionValue(r2, "notify.cid");
            boolean r1 = PkSurrenderPresenter.yf(r0, r2);
            PkSurrenderPresenter r3 = this.a;
            if (r1 == false) goto L5;
            SurrenderTransitionState r4 = PkSurrenderPresenter.vf(r3);
        L7:
            if ((r4 instanceof SurrenderTransitionState.Started) == false) goto L10;
            com.yy.hiyo.pk.base.audio.a r5 = this.a.jf();
            Intrinsics.f(r5, "null cannot be cast to non-null type com.yy.hiyo.channel.plugins.audiopk.pk.data.AudioPkDataImpl");
            String r6 = r9.cid;
            Intrinsics.checkNotNullExpressionValue(r6, "notify.cid");
            Long r7 = r9.uid;
            Intrinsics.checkNotNullExpressionValue(r7, "notify.uid");
            ((com.yy.hiyo.channel.plugins.audiopk.pk.data.b) r5).Y(r6, r7.longValue(), 3);
            Long r10 = r9.uid;
            Intrinsics.checkNotNullExpressionValue(r10, "notify.uid");
            e(r1, r10.longValue(), false);
            return;
        L10:
            return;
        L5:
            r4 = PkSurrenderPresenter.tf(r3);
            goto L7
        }

        @Override // com.yy.hiyo.pk.base.audio.f
        public void d(@NotNull SurrenderNotify r7) {
            Intrinsics.checkNotNullParameter(r7, "notify");
            m.l("FTAPk_PkSurrenderPresenter", "notify: show surrender dialog " + r7, new Object[0]);
            PkSurrenderPresenter r0 = this.a;
            String r2 = r7.cid;
            Intrinsics.checkNotNullExpressionValue(r2, "notify.cid");
            if (PkSurrenderPresenter.yf(r0, r2) == false) goto L16;
            if ((PkSurrenderPresenter.vf(this.a) instanceof SurrenderTransitionState.Started) == false) goto L7;
            return;
        L7:
            PkSurrenderPresenter r1 = this.a;
            String r5 = r7.cid;
            Intrinsics.checkNotNullExpressionValue(r5, "notify.cid");
            Long r3 = r7.uid;
            Intrinsics.checkNotNullExpressionValue(r3, "notify.uid");
            PkSurrenderPresenter.Bf(r1, true, new SurrenderTransitionState.Started(r5, r3.longValue()));
            if (this.a.O8() == false) goto L20;
            Long r4 = r7.uid;
            long r6 = com.yy.appbase.account.b.n();
            if (r4 != null) goto L13;
        L14:
            this.a.Hf().q(new Triple(r7.uid, r7.surrender_id, Long.valueOf(SystemClock.elapsedRealtime())));
            PkSurrenderPresenter r8 = this.a;
            String r9 = r7.surrender_id;
            Intrinsics.checkNotNullExpressionValue(r9, "notify.surrender_id");
            PkSurrenderPresenter.Cf(r8, r9);
            return;
        L13:
            if (r4.longValue() != r6) goto L14;
            return;
        L20:
            return;
        L16:
            if ((PkSurrenderPresenter.tf(this.a) instanceof SurrenderTransitionState.Started) == false) goto L18;
            return;
        L18:
            PkSurrenderPresenter r10 = this.a;
            String r11 = r7.cid;
            Intrinsics.checkNotNullExpressionValue(r11, "notify.cid");
            Long r12 = r7.uid;
            Intrinsics.checkNotNullExpressionValue(r12, "notify.uid");
            PkSurrenderPresenter.Bf(r10, false, new SurrenderTransitionState.Started(r11, r12.longValue()));
        }
    }

    @SourceDebugExtension
    public static final class b implements Runnable {
        final /* synthetic */ PkSurrenderPresenter a;

        public b(PkSurrenderPresenter r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public final void run() {
            u.Z(PkSurrenderPresenter.xf(this.a));
            PkSurrenderPresenter.zf(this.a, null);
        }
    }

    public PkSurrenderPresenter() {
        this.l = new Handler();
        SurrenderTransitionState.None r0 = SurrenderTransitionState.None.INSTANCE;
        this.m = r0;
        this.n = new Object();
        this.o = new LinkedHashSet();
        this.p = r0;
        this.q = new Object();
        this.r = new LinkedHashSet();
    }

    public static final /* synthetic */ void Af(PkSurrenderPresenter r0, boolean r1, SurrenderResult r2) {
        r0.Sf(r1, r2);
    }

    public static final /* synthetic */ void Bf(PkSurrenderPresenter r0, boolean r1, SurrenderTransitionState r2) {
        r0.Tf(r1, r2);
    }

    public static final /* synthetic */ void Cf(PkSurrenderPresenter r0, String r1) {
        r0.Vf(r1);
    }

    private final void Df() {
        if ((this.m instanceof SurrenderTransitionState.Started) == false) goto L6;
        m.l("FTAPk_PkSurrenderPresenter", "My side is in surrender transition...force close!!!", new Object[0]);
        Sf(true, SurrenderResult.Unknown.INSTANCE);
    L6:
        if ((this.p instanceof SurrenderTransitionState.Started) == false) goto L8;
        m.l("FTAPk_PkSurrenderPresenter", "other side is in surrender transition...force close!!!", new Object[0]);
        Sf(false, SurrenderResult.Unknown.INSTANCE);
    L8:
        Ff().q(null);
        Gf().q(null);
        Hf().q(null);
    }

    private final boolean Mf(String r2) {
        return Intrinsics.c(e(), r2);
    }

    private static final void Of(PkSurrenderPresenter r0, Integer r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        if (r0.isDestroyed() == false) goto L5;
        return;
    L5:
        r0.Xf();
    }

    private final void Sf(boolean r5, SurrenderResult r6) {
        m.l("FTAPk_PkSurrenderPresenter", "surrender result " + z.b(r6.getClass()).f(), new Object[0]);
        if (isDestroyed() == false) goto L5;
        return;
    L5:
        boolean r0 = true;
        if (r5 == false) goto L29;
        if ((this.m instanceof SurrenderTransitionState.None) == false) goto L10;
        return;
    L10:
        m.l("FTAPk_PkSurrenderPresenter", "surrender result b: " + z.b(r6.getClass()).f(), new Object[0]);
        if ((r6 instanceof SurrenderResult.NoSurrender) == false) goto L19;
        if (O8() == false) goto L17;
        SurrenderResult.NoSurrender r7 = (SurrenderResult.NoSurrender) r6;
        if ((!r7.getNoSurrenderUid().isEmpty()) == false) goto L17;
        Ff().n(r7.getNoSurrenderUid());
    L17:
        Tf(true, SurrenderTransitionState.None.INSTANCE);
        return;
    L19:
        if (Intrinsics.c(r6, SurrenderResult.Surrender.INSTANCE) == false) goto L21;
        boolean r8 = true;
    L22:
        if (r8 == true) goto L17;
        if (Intrinsics.c(r6, SurrenderResult.Waiting.INSTANCE) == true) goto L46;
    L27:
        Intrinsics.c(r6, SurrenderResult.None.INSTANCE);
        return;
    L46:
        return;
    L21:
        r8 = Intrinsics.c(r6, SurrenderResult.Unknown.INSTANCE);
        goto L22
    L29:
        if ((this.p instanceof SurrenderTransitionState.None) == false) goto L31;
        return;
    L31:
        m.l("FTAPk_PkSurrenderPresenter", "surrender result c", new Object[0]);
        if ((r6 instanceof SurrenderResult.NoSurrender) == false) goto L34;
        boolean r9 = true;
    L35:
        if (r9 == true) goto L38;
        r0 = Intrinsics.c(r6, SurrenderResult.Unknown.INSTANCE);
    L38:
        if (r0 == false) goto L41;
        Tf(false, SurrenderTransitionState.None.INSTANCE);
        return;
    L41:
        if (Intrinsics.c(r6, SurrenderResult.Waiting.INSTANCE) == false) goto L27;
        return;
    L34:
        r9 = Intrinsics.c(r6, SurrenderResult.Surrender.INSTANCE);
        goto L35
    }

    @MainThread
    private final void Tf(final boolean r9, SurrenderTransitionState r10) {
        if (r9 == false) goto L8;
        if (this.m.getClass() != r10.getClass()) goto L6;
        return;
    L6:
        this.m = r10;
    L11:
        m.l("FTAPk_PkSurrenderPresenter", "transition state update. ourself:" + r9 + " state:" + z.b(r10.getClass()).f(), new Object[0]);
        Xf();
        if (r9 == false) goto L14;
        Object r0 = this.n;
    L15:
        this.l.removeCallbacksAndMessages(r0);
        if ((r10 instanceof SurrenderTransitionState.Started) == false) goto L22;
        this.l.postAtTime(new com.yy.hiyo.channel.plugins.audiopk.pk.surrender.a(r9, this), r0, SystemClock.uptimeMillis() + Kf());
        com.yy.hiyo.pk.base.audio.a r1 = jf();
        Intrinsics.f(r1, "null cannot be cast to non-null type com.yy.hiyo.channel.plugins.audiopk.pk.data.AudioPkDataImpl");
        SurrenderTransitionState.Started r11 = (SurrenderTransitionState.Started) r10;
        ((com.yy.hiyo.channel.plugins.audiopk.pk.data.b) r1).p(r11.getSurrenderCid(), r11.getSurrenderUid());
        if (r9 == false) goto L20;
        Set<Long> r12 = this.o;
    L21:
        r12.clear();
        return;
    L20:
        r12 = this.r;
        goto L21
    L22:
        this.l.removeCallbacksAndMessages(r0);
        if (r9 == false) goto L25;
        String r13 = e();
    L30:
        com.yy.hiyo.pk.base.audio.a r14 = jf();
        Intrinsics.f(r14, "null cannot be cast to non-null type com.yy.hiyo.channel.plugins.audiopk.pk.data.AudioPkDataImpl");
        ((com.yy.hiyo.channel.plugins.audiopk.pk.data.b) r14).l(r13);
        Hf().q(null);
        return;
    L25:
        com.yy.hiyo.pk.base.audio.bean.m r15 = jf().getOtherTeam();
        if (r15 == null) goto L29;
        r13 = r15.b();
        if (r13 != null) goto L30;
    L29:
        r13 = "";
        goto L30
    L14:
        r0 = this.q;
        goto L15
    L8:
        if (this.p.getClass() != r10.getClass()) goto L10;
        return;
    L10:
        this.p = r10;
        goto L11
    }

    private static final void Uf(boolean r7, PkSurrenderPresenter r8) {
        Intrinsics.checkNotNullParameter(r8, "this$0");
        if (r7 == false) goto L5;
        SurrenderTransitionState r0 = r8.m;
    L7:
        if ((r0 instanceof SurrenderTransitionState.None) == false) goto L9;
        return;
    L9:
        m.l("FTAPk_PkSurrenderPresenter", "count down change state to none.", new Object[0]);
        if (r7 == true) goto L12;
    L28:
        r8.Sf(r7, SurrenderResult.Unknown.INSTANCE);
        return;
    L12:
        if (r8.O8() == false) goto L28;
        com.yy.hiyo.pk.base.audio.a r9 = r8.jf();
        Intrinsics.f(r9, "null cannot be cast to non-null type com.yy.hiyo.channel.plugins.audiopk.pk.data.AudioPkDataImpl");
        List<j> r10 = ((com.yy.hiyo.channel.plugins.audiopk.pk.data.b) r9).n();
        ArrayList r1 = new ArrayList();
        Iterator<T> r11 = r10.iterator();
    L15:
        if (r11.hasNext() == false) goto L24;
        j r2 = (j) r11.next();
        Long r3 = r2.d().uid;
        Intrinsics.checkNotNullExpressionValue(r3, "it.user.uid");
        if (r3.longValue() > 0) goto L19;
    L21:
        Long r4 = null;
    L22:
        if (r4 == null) goto L15;
        r1.add(r4);
        goto L15
    L19:
        if (r2.c() != 3) goto L21;
        r4 = r2.d().uid;
        goto L22
    L24:
        Set r12 = r.Z0(r1);
        if (r12.isEmpty() == false) goto L27;
        r8.Sf(true, SurrenderResult.Unknown.INSTANCE);
        return;
    L27:
        r8.Sf(true, new SurrenderResult.NoSurrender(r12));
        return;
    L5:
        r0 = r8.p;
        goto L7
    }

    private final void Vf(final String r5) {
        Runnable r6 = n.f(this, new c(this, r5));
        this.t = r6;
        u.X(r6, Math.max(28000, Kf() - ((long) AdError.SERVER_ERROR_CODE)));
    }

    private static final void Wf(PkSurrenderPresenter r1, String r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "$surrenderId");
        r1.Pf(false, r2);
    }

    private final void Xf() {
        if (O8() == true) goto L5;
    L9:
        boolean r0 = false;
    L10:
        Lf().n(Boolean.valueOf(r0));
        return;
    L5:
        if (jf().getPkState() != 100) goto L9;
        if ((this.m instanceof SurrenderTransitionState.None) == false) goto L9;
        r0 = true;
        goto L10
    }

    public static /* synthetic */ void qf(boolean r0, PkSurrenderPresenter r1) {
        Uf(r0, r1);
    }

    public static /* synthetic */ void rf(PkSurrenderPresenter r0, String r1) {
        Wf(r0, r1);
    }

    public static /* synthetic */ void sf(PkSurrenderPresenter r0, Integer r1) {
        Of(r0, r1);
    }

    public static final /* synthetic */ SurrenderTransitionState tf(PkSurrenderPresenter r0) {
        return r0.p;
    }

    public static final /* synthetic */ Set uf(PkSurrenderPresenter r0) {
        return r0.r;
    }

    public static final /* synthetic */ SurrenderTransitionState vf(PkSurrenderPresenter r0) {
        return r0.m;
    }

    public static final /* synthetic */ Set wf(PkSurrenderPresenter r0) {
        return r0.o;
    }

    public static final /* synthetic */ Runnable xf(PkSurrenderPresenter r0) {
        return r0.t;
    }

    public static final /* synthetic */ boolean yf(PkSurrenderPresenter r0, String r1) {
        return r0.Mf(r1);
    }

    public static final /* synthetic */ void zf(PkSurrenderPresenter r0, Runnable r1) {
        r0.t = r1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void Ef() {
        m.l("FTAPk_PkSurrenderPresenter", "confirm surrender", new Object[0]);
        if ((this.m instanceof SurrenderTransitionState.Started) == false) goto L5;
        return;
    L5:
        if (isDestroyed() == false) goto L7;
        return;
    L7:
        if (O8() == false) goto L19;
        String r1 = e();
        String r3 = ((AudioPkContext) getMvpContext()).n().getPkId();
        m.l("FTAPk_PkSurrenderPresenter", "request surrender", new Object[0]);
        com.yy.hiyo.pk.base.audio.d r0 = ((AudioPkContext) getMvpContext()).o();
        if ((r0 instanceof com.yy.hiyo.pk.base.audio.c) == false) goto L12;
        com.yy.hiyo.pk.base.audio.c r2 = (com.yy.hiyo.pk.base.audio.c) r0;
    L13:
        if (r2 == null) goto L18;
        r2.c(r1, r3, PkSurrenderPresenter$confirmSurrender$1.INSTANCE);
        return;
    L18:
        return;
    L12:
        r2 = null;
        goto L13
    }

    @NotNull
    public final t<Set<Long>> Ff() {
        t<Set<Long>> r0 = this.k;
        if (r0 == null) goto L5;
        return r0;
    L5:
        Intrinsics.x("dialogCanNotSurrender");
        return null;
    }

    @NotNull
    public final t<Unit> Gf() {
        t<Unit> r0 = this.i;
        if (r0 == null) goto L5;
        return r0;
    L5:
        Intrinsics.x("dialogSurrenderConfirm");
        return null;
    }

    @NotNull
    public final t<Triple<Long, String, Long>> Hf() {
        t<Triple<Long, String, Long>> r0 = this.j;
        if (r0 == null) goto L5;
        return r0;
    L5:
        Intrinsics.x("dialogSurrenderVote");
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final int If() {
        com.yy.hiyo.pk.base.audio.bean.m r0 = ((AudioPkContext) getMvpContext()).n().getOwnTeam();
        if (r0 == null) goto L6;
        return r0.d();
    L6:
        return TeamTheme.TEAM_THEME_NONE.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final int Jf() {
        com.yy.hiyo.pk.base.audio.bean.m r0 = ((AudioPkContext) getMvpContext()).n().getOtherTeam();
        if (r0 == null) goto L6;
        return r0.d();
    L6:
        return TeamTheme.TEAM_THEME_NONE.getValue();
    }

    public final long Kf() {
        com.yy.hiyo.channel.base.service.pluginservice.a r0 = getChannel().c3(com.yy.hiyo.channel.service.audiopk.a.class);
        Integer r2 = null;
        if ((r0 instanceof AudioPkService) == false) goto L5;
        AudioPkService r1 = (AudioPkService) r0;
    L6:
        if (r1 == null) goto L21;
        h r3 = r1.bi();
        if (r3 == null) goto L21;
        com.yy.appbase.safelivedata.a<g> r4 = r3.a();
        if (r4 == null) goto L21;
        g r5 = r4.f();
        if (r5 == null) goto L21;
        Integer r6 = Integer.valueOf(r5.j());
        boolean r7 = true;
        if (r6.intValue() >= 1) goto L17;
        r7 = false;
    L17:
        if (r7 == false) goto L19;
        r2 = r6;
    L19:
        if (r2 == null) goto L21;
        int r8 = r2.intValue();
    L23:
        return ((long) r8) * 1000;
    L21:
        r8 = 15;
        goto L23
    L5:
        r1 = null;
        goto L6
    }

    @NotNull
    public final t<Boolean> Lf() {
        t<Boolean> r0 = this.h;
        if (r0 == null) goto L5;
        return r0;
    L5:
        Intrinsics.x("viewVisibleSurrender");
        return null;
    }

    public void Nf(@NotNull AudioPkContext r5) {
        Intrinsics.checkNotNullParameter(r5, "mvpContext");
        super.mo751if(r5);
        this.h = new t();
        this.i = new t();
        this.j = new t();
        this.k = new t();
        com.yy.hiyo.pk.base.audio.a r0 = jf();
        Intrinsics.f(r0, "null cannot be cast to non-null type com.yy.hiyo.channel.plugins.audiopk.pk.data.AudioPkDataImpl");
        com.yy.hiyo.channel.plugins.audiopk.pk.data.b r1 = (com.yy.hiyo.channel.plugins.audiopk.pk.data.b) r0;
        com.yy.hiyo.pk.base.audio.bean.m r2 = jf().getOwnTeam();
        String r3 = "";
        if (r2 == null) goto L6;
        String r4 = r2.b();
        if (r4 == null) goto L6;
    L7:
        r1.l(r4);
        com.yy.hiyo.pk.base.audio.a r6 = jf();
        Intrinsics.f(r6, "null cannot be cast to non-null type com.yy.hiyo.channel.plugins.audiopk.pk.data.AudioPkDataImpl");
        com.yy.hiyo.channel.plugins.audiopk.pk.data.b r7 = (com.yy.hiyo.channel.plugins.audiopk.pk.data.b) r6;
        com.yy.hiyo.pk.base.audio.bean.m r8 = jf().getOtherTeam();
        if (r8 == null) goto L13;
        String r9 = r8.b();
        if (r9 == null) goto L13;
        r3 = r9;
    L13:
        r7.l(r3);
        com.yy.hiyo.pk.base.audio.a r10 = jf();
        Intrinsics.f(r10, "null cannot be cast to non-null type com.yy.hiyo.channel.plugins.audiopk.pk.data.AudioPkDataImpl");
        ((com.yy.hiyo.channel.plugins.audiopk.pk.data.b) r10).a().j(r5, new com.yy.hiyo.channel.plugins.audiopk.pk.surrender.b(this));
        com.yy.hiyo.pk.base.audio.d r11 = r5.o();
        if ((r11 instanceof com.yy.hiyo.pk.base.audio.c) == false) goto L16;
        com.yy.hiyo.pk.base.audio.c r12 = (com.yy.hiyo.pk.base.audio.c) r11;
    L17:
        if (r12 == null) goto L19;
        r12.a(new a(this));
    L19:
        FragmentActivity r13 = r5.getContext();
        Intrinsics.checkNotNullExpressionValue(r13, "mvpContext.context");
        new SurrenderView(r13).f(r5, this);
        return;
    L16:
        r12 = null;
    L6:
        r4 = "";
        goto L7
    }

    public final boolean O8() {
        com.yy.hiyo.pk.base.audio.a r0 = jf();
        Intrinsics.f(r0, "null cannot be cast to non-null type com.yy.hiyo.channel.plugins.audiopk.pk.data.AudioPkDataImpl");
        Iterator<T> r1 = ((com.yy.hiyo.channel.plugins.audiopk.pk.data.b) r0).n().iterator();
    L4:
        if (r1.hasNext() == false) goto L14;
        Object r2 = r1.next();
        Long r4 = ((j) r2).d().uid;
        long r5 = com.yy.appbase.account.b.n();
        if (r4 != null) goto L9;
    L11:
        boolean r6 = false;
    L12:
        if (r6 == false) goto L4;
    L15:
        if (r2 != null) goto L24;
        return false;
    L24:
        return true;
    L9:
        if (r4.longValue() != r5) goto L11;
        r6 = true;
        goto L12
    L14:
        r2 = null;
        goto L15
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void Pf(boolean r6, @NotNull String r7) {
        Intrinsics.checkNotNullParameter(r7, "surrenderId");
        m.l("FTAPk_PkSurrenderPresenter", "other confirm surrender", new Object[0]);
        if ((this.m instanceof SurrenderTransitionState.None) == false) goto L5;
        return;
    L5:
        if (isDestroyed() == false) goto L7;
        return;
    L7:
        if (O8() == false) goto L31;
        com.yy.hiyo.pk.base.audio.bean.m r1 = ((AudioPkContext) getMvpContext()).n().getOwnTeam();
        if (r1 == null) goto L30;
        String r2 = r1.b();
        if (r2 == null) goto L32;
        m.l("FTAPk_PkSurrenderPresenter", "other confirm surrender request " + r6, new Object[0]);
        com.yy.hiyo.pk.base.audio.c r0 = null;
        if (r6 == false) goto L21;
        com.yy.hiyo.pk.base.audio.d r8 = ((AudioPkContext) getMvpContext()).o();
        if ((r8 instanceof com.yy.hiyo.pk.base.audio.c) == false) goto L19;
        r0 = (com.yy.hiyo.pk.base.audio.c) r8;
    L19:
        if (r0 == null) goto L26;
        r0.b(r2, r7, new PkSurrenderPresenter$otherConfirmSurrender$1(this));
    L26:
        u.X(new b(this), 0);
        return;
    L21:
        com.yy.hiyo.pk.base.audio.d r9 = ((AudioPkContext) getMvpContext()).o();
        if ((r9 instanceof com.yy.hiyo.pk.base.audio.c) == false) goto L24;
        r0 = (com.yy.hiyo.pk.base.audio.c) r9;
    L24:
        if (r0 == null) goto L26;
        r0.d(r2, r7, new PkSurrenderPresenter$otherConfirmSurrender$2(this));
        goto L26
    L32:
        return;
    L30:
        return;
    }

    public final void Qf(@Nullable Function0<Unit> r1) {
        this.s = r1;
    }

    public final void Rf() {
        m.l("FTAPk_PkSurrenderPresenter", "req surrender", new Object[0]);
        if ((this.m instanceof SurrenderTransitionState.Started) == false) goto L5;
    L11:
        m.l("FTAPk_PkSurrenderPresenter", "has been req surrender", new Object[0]);
        return;
    L5:
        if (isDestroyed() == true) goto L11;
        if (O8() == false) goto L11;
        Gf().q(Unit.a);
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter
    /* JADX INFO: renamed from: if */
    public /* bridge */ /* synthetic */ void mo751if(com.yy.hiyo.channel.cbase.context.c r1) {
        Nf((AudioPkContext) r1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
        SurrenderTransitionState.None r0 = SurrenderTransitionState.None.INSTANCE;
        Tf(true, r0);
        Tf(false, r0);
        com.yy.hiyo.pk.base.audio.d r1 = ((AudioPkContext) getMvpContext()).o();
        if ((r1 instanceof com.yy.hiyo.pk.base.audio.c) == false) goto L5;
        com.yy.hiyo.pk.base.audio.c r2 = (com.yy.hiyo.pk.base.audio.c) r1;
    L6:
        if (r2 == null) goto L8;
        r2.a(null);
    L8:
        Function0<Unit> r3 = this.s;
        if (r3 == null) goto L12;
        r3.invoke();
        return;
    L12:
        return;
    L5:
        r2 = null;
        goto L6
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public /* bridge */ /* synthetic */ void onInit(com.yy.hiyo.mvp.base.h r1) {
        Nf((AudioPkContext) r1);
    }

    @Override // com.yy.hiyo.channel.plugins.audiopk.pk.AbsAudioPkPresenter, com.yy.hiyo.channel.plugins.audiopk.pk.a
    public void onPkEnd(@NotNull String r3) {
        Intrinsics.checkNotNullParameter(r3, "pkId");
        super.onPkEnd(r3);
        m.l("FTAPk_PkSurrenderPresenter", "on pk end", new Object[0]);
        Df();
        Xf();
    }

    @Override // com.yy.hiyo.channel.plugins.audiopk.pk.AbsAudioPkPresenter, com.yy.hiyo.channel.plugins.audiopk.pk.a
    public void onPkPunish(@NotNull String r3) {
        Intrinsics.checkNotNullParameter(r3, "pkId");
        super.onPkPunish(r3);
        m.l("FTAPk_PkSurrenderPresenter", "on pk punish", new Object[0]);
        Df();
        Xf();
    }

    @Override // com.yy.hiyo.channel.plugins.audiopk.pk.AbsAudioPkPresenter, com.yy.hiyo.channel.plugins.audiopk.pk.a
    public void onPkShowResult(@NotNull String r3) {
        Intrinsics.checkNotNullParameter(r3, "pkId");
        super.onPkShowResult(r3);
        m.l("FTAPk_PkSurrenderPresenter", "on pk show result", new Object[0]);
        Df();
        Xf();
    }

    @Override // com.yy.hiyo.channel.plugins.audiopk.pk.AbsAudioPkPresenter, com.yy.hiyo.channel.plugins.audiopk.pk.a
    public void onPkStart(@NotNull String r3) {
        Intrinsics.checkNotNullParameter(r3, "pkId");
        super.onPkStart(r3);
        m.l("FTAPk_PkSurrenderPresenter", "on pk start", new Object[0]);
        Xf();
    }

    @Override // com.yy.hiyo.channel.plugins.audiopk.pk.AbsAudioPkPresenter, com.yy.hiyo.channel.plugins.audiopk.pk.a
    public void onPking(@NotNull String r3) {
        Intrinsics.checkNotNullParameter(r3, "pkId");
        super.onPking(r3);
        m.l("FTAPk_PkSurrenderPresenter", "on pking", new Object[0]);
        Xf();
    }
}
