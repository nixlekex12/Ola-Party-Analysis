package com.yy.hiyo.channel.plugins.audiopk.pk.pkgift;

import android.annotation.SuppressLint;
import android.os.SystemClock;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.t;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.unifyconfig.config.SceneOptConfigItem;
import com.yy.base.g;
import com.yy.base.taskexecutor.u;
import com.yy.hiyo.channel.plugins.audiopk.pk.AbsAudioPkPresenter;
import com.yy.hiyo.channel.plugins.audiopk.pk.contribution.PkContributionPresenter;
import com.yy.hiyo.channel.plugins.audiopk.pk.contribution.m;
import com.yy.hiyo.channel.plugins.audiopk.room.AudioPkContext;
import com.yy.hiyo.mvp.base.BasePresenter;
import com.yy.hiyo.pk.base.gift.PkGiftActionType;
import com.yy.weight.YYPlaceHolderView;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.channel.srv.roompk.TeamTheme;
import net.ihago.show.api.pk.ActionType;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SuppressLint({"ClassComment"})
@SourceDebugExtension
public class AudioPKGiftPresenter extends AbsAudioPkPresenter implements com.yy.hiyo.channel.cbase.context.e {

    @Nullable
    private com.yy.hiyo.channel.plugins.audiopk.pk.pkgift.a h;

    @NotNull
    private final Queue<com.yy.hiyo.pk.base.gift.a> i;

    @NotNull
    private final Queue<com.yy.hiyo.pk.base.gift.a> j;

    @Nullable
    private com.yy.hiyo.pk.base.gift.a k;

    @Nullable
    private com.yy.hiyo.pk.base.gift.a l;

    @NotNull
    private final Runnable m;

    @NotNull
    private final Runnable n;

    public static final class a implements f {
        final /* synthetic */ AudioPKGiftPresenter a;

        a(AudioPKGiftPresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.plugins.audiopk.pk.pkgift.f
        public void a() {
            if (this.a.isDestroyed() == false) goto L5;
            return;
        L5:
            ((PkContributionPresenter) this.a.getPresenter(PkContributionPresenter.class)).Pf();
        }

        @Override // com.yy.hiyo.channel.plugins.audiopk.pk.pkgift.f
        public void b() {
            if (this.a.isDestroyed() == false) goto L5;
            return;
        L5:
            ((PkContributionPresenter) this.a.getPresenter(PkContributionPresenter.class)).Qf();
        }

        @Override // com.yy.hiyo.channel.plugins.audiopk.pk.pkgift.f
        public void c(long r4, float r6, int r7) {
            if (this.a.isDestroyed() == false) goto L5;
            return;
        L5:
            ((PkContributionPresenter) this.a.getPresenter(PkContributionPresenter.class)).hg(r4 * ((long) 1000), r6, r7);
        }

        @Override // com.yy.hiyo.channel.plugins.audiopk.pk.pkgift.f
        public void d(long r4, float r6, int r7) {
            if (this.a.isDestroyed() == false) goto L5;
            return;
        L5:
            ((PkContributionPresenter) this.a.getPresenter(PkContributionPresenter.class)).gg(r4 * ((long) 1000), r6, r7);
        }
    }

    public AudioPKGiftPresenter() {
        this.i = new LinkedList();
        this.j = new LinkedList();
        this.m = new b(this);
        this.n = new c(this);
    }

    private static final void Af(AudioPKGiftPresenter r9) {
        Intrinsics.checkNotNullParameter(r9, "this$0");
        r9.hiddenRightAllAnim();
        com.yy.hiyo.pk.base.gift.a r0 = r9.l;
        if (r0 == null) goto L5;
        int r1 = r0.d();
    L6:
        int r4 = r1;
        boolean r2 = true;
        if (r4 != PkGiftActionType.ACTION_TYPE_BONUS.getValue()) goto L10;
    L13:
        if (r2 == false) goto L18;
        if (r9.isDestroyed() == true) goto L18;
        BasePresenter r3 = r9.getPresenter(PkContributionPresenter.class);
        Intrinsics.checkNotNullExpressionValue(r3, "getPresenter(PkContributionPresenter::class.java)");
        PkContributionPresenter.qg((PkContributionPresenter) r3, 0, r4, 0, 0.0f, 12, null);
    L18:
        if (r9.isDestroyed() == true) goto L21;
        r9.updateOtherCurrentPropAction();
        return;
    L21:
        return;
    L10:
        if (r4 == PkGiftActionType.ACTION_TYPE_FREEZE.getValue()) goto L13;
        r2 = false;
        goto L13
    L5:
        r1 = PkGiftActionType.ACTION_TYPE_NONE.getValue();
        goto L6
    }

    private static final void Bf(AudioPKGiftPresenter r10) {
        Intrinsics.checkNotNullParameter(r10, "this$0");
        r10.hiddenLeftAllAnim();
        com.yy.hiyo.pk.base.gift.a r1 = r10.k;
        if (r1 == null) goto L5;
        int r2 = r1.d();
    L6:
        int r5 = r2;
        boolean r3 = true;
        if (r5 != PkGiftActionType.ACTION_TYPE_BONUS.getValue()) goto L10;
    L13:
        if (r3 == false) goto L18;
        if (r10.isDestroyed() == true) goto L18;
        BasePresenter r4 = r10.getPresenter(PkContributionPresenter.class);
        Intrinsics.checkNotNullExpressionValue(r4, "getPresenter(PkContributionPresenter::class.java)");
        PkContributionPresenter.sg((PkContributionPresenter) r4, 0, r5, 0, 0.0f, 12, null);
    L18:
        if (r10.isDestroyed() == true) goto L21;
        ((PkContributionPresenter) r10.getPresenter(PkContributionPresenter.class)).Rf();
        r10.updateOwnerCurrentPropAction();
        return;
    L21:
        return;
    L10:
        if (r5 == PkGiftActionType.ACTION_TYPE_FREEZE.getValue()) goto L13;
        r3 = false;
        goto L13
    L5:
        r2 = PkGiftActionType.ACTION_TYPE_NONE.getValue();
        goto L6
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final boolean Df() {
        if (g.f == false) goto L5;
        return true;
    L5:
        com.yy.appbase.degrade.a r0 = (com.yy.appbase.degrade.a) ServiceManagerProxy.getService(com.yy.appbase.degrade.a.class);
        if (r0 != null) goto L8;
    L17:
        return true;
    L8:
        if (r0.j5() == false) goto L17;
        SceneOptConfigItem r1 = r0.PA("pk");
        boolean r2 = false;
        if (r1 != null) goto L12;
    L14:
        if (r2 == false) goto L17;
        return ((AudioPkContext) getMvpContext()).getChannel().T2().d6().contains(Long.valueOf(com.yy.appbase.account.b.n()));
    L12:
        if (r1.unconventionalSwitchOn != true) goto L14;
        r2 = true;
        goto L14
    }

    private final void Ef(com.yy.hiyo.pk.base.gift.a r4) {
        boolean r1 = false;
        if (r4 != null) goto L5;
    L7:
        PkContributionPresenter r5 = (PkContributionPresenter) getPresenter(PkContributionPresenter.class);
        if (r1 == false) goto L10;
        r5.ig();
        return;
    L10:
        r5.Rf();
        return;
    L5:
        if (r4.d() != ActionType.ACTION_TYPE_FREEZE.getValue()) goto L7;
        r1 = true;
        goto L7
    }

    private final void clearPropActionQueue(boolean r2) {
        u.Z(this.m);
        u.Z(this.n);
        if (r2 == true) goto L6;
        hiddenLeftAllAnim();
        hiddenRightAllAnim();
        this.i.clear();
        this.j.clear();
        return;
    }

    private final com.yy.hiyo.pk.base.gift.a getValidPropAction(Queue<com.yy.hiyo.pk.base.gift.a> r8) {
        com.yy.hiyo.pk.base.gift.a r0 = r8.poll();
        if (r0 != null) goto L6;
        return null;
    L6:
        if (SystemClock.elapsedRealtime() > r0.a()) goto L8;
        return r0;
    L8:
        if (r8.size() <= 0) goto L11;
        return getValidPropAction(r8);
    L11:
        return null;
    }

    private final void hiddenLeftAllAnim() {
        com.yy.hiyo.channel.plugins.audiopk.pk.pkgift.a r0 = this.h;
        if (r0 == null) goto L5;
        r0.N3();
    L5:
        this.k = null;
        updateOwnerProgressAnim(null);
    }

    private final void hiddenRightAllAnim() {
        com.yy.hiyo.channel.plugins.audiopk.pk.pkgift.a r0 = this.h;
        if (r0 == null) goto L5;
        r0.O3();
    L5:
        this.l = null;
        updateOtherProgressAnim(null);
    }

    private final boolean isThawOrReductionAnimPlaying(com.yy.hiyo.pk.base.gift.a r6) {
        if (SystemClock.elapsedRealtime() < r6.a()) goto L5;
        return false;
    L5:
        if (r6.d() != PkGiftActionType.ACTION_TYPE_THAW.getValue()) goto L7;
        return true;
    L7:
        if (r6.d() != PkGiftActionType.ACTION_TYPE_REDUCTION.getValue()) goto L13;
        return true;
    L13:
        return false;
    }

    public static /* synthetic */ void qf(AudioPKGiftPresenter r0, com.yy.hiyo.pk.base.audio.bean.c r1) {
        yf(r0, r1);
    }

    public static /* synthetic */ void rf(AudioPKGiftPresenter r0) {
        Af(r0);
    }

    public static /* synthetic */ void sf(AudioPKGiftPresenter r0) {
        Bf(r0);
    }

    public static final /* synthetic */ com.yy.hiyo.pk.base.gift.a tf(AudioPKGiftPresenter r0) {
        return r0.l;
    }

    public static final /* synthetic */ com.yy.hiyo.pk.base.gift.a uf(AudioPKGiftPresenter r0) {
        return r0.k;
    }

    private final void updateCurrentPropAction() {
        updateOwnerCurrentPropAction();
        updateOtherCurrentPropAction();
        Ef(this.k);
    }

    private final void updateOtherCurrentPropAction() {
        com.yy.hiyo.pk.base.gift.a r0 = this.l;
        if (r0 == null) goto L8;
        Intrinsics.e(r0);
        if (isThawOrReductionAnimPlaying(r0) == false) goto L8;
        return;
    L8:
        if (this.j.isEmpty() == true) goto L10;
        u.Z(this.n);
        com.yy.hiyo.pk.base.gift.a r1 = getValidPropAction(this.j);
        this.l = r1;
        if (r1 != null) goto L16;
        return;
    L16:
        if (Df() == false) goto L20;
        com.yy.hiyo.channel.plugins.audiopk.pk.pkgift.a r2 = this.h;
        if (r2 == null) goto L20;
        r2.X3(r1, new AudioPKGiftPresenter$updateOtherCurrentPropAction$1$1(this));
    L20:
        long r3 = r1.c();
        if (r3 <= 0) goto L24;
        u.X(this.n, r3 * ((long) 1000));
    L24:
        if (r1.d() != PkGiftActionType.ACTION_TYPE_BONUS.getValue()) goto L26;
        return;
    L26:
        if (r1.d() != PkGiftActionType.ACTION_TYPE_FREEZE.getValue()) goto L28;
        return;
    L28:
        if (r1.d() == PkGiftActionType.ACTION_TYPE_THAW.getValue()) goto L35;
        updateOtherProgressAnim(this.l);
        return;
    L35:
        return;
    L10:
        if (this.l == null) goto L31;
        hiddenRightAllAnim();
        return;
    }

    private final void updateOtherProgressAnim(com.yy.hiyo.pk.base.gift.a r10) {
        if (isDestroyed() == false) goto L5;
        return;
    L5:
        if (r10 == null) goto L7;
        ((PkContributionPresenter) getPresenter(PkContributionPresenter.class)).pg(r10.c() * ((long) 1000), r10.d(), r10.b(), r10.e());
        return;
    L7:
        BasePresenter r11 = getPresenter(PkContributionPresenter.class);
        Intrinsics.checkNotNullExpressionValue(r11, "getPresenter(PkContributionPresenter::class.java)");
        PkContributionPresenter.qg((PkContributionPresenter) r11, 0, PkGiftActionType.ACTION_TYPE_NONE.getValue(), 0, 0.0f, 12, null);
    }

    private final void updateOwnerCurrentPropAction() {
        com.yy.hiyo.pk.base.gift.a r0 = this.k;
        if (r0 == null) goto L8;
        Intrinsics.e(r0);
        if (isThawOrReductionAnimPlaying(r0) == false) goto L8;
        return;
    L8:
        if (this.i.isEmpty() == true) goto L10;
        u.Z(this.m);
        com.yy.hiyo.pk.base.gift.a r1 = getValidPropAction(this.i);
        this.k = r1;
        if (r1 != null) goto L16;
        return;
    L16:
        if (Df() == false) goto L20;
        com.yy.hiyo.channel.plugins.audiopk.pk.pkgift.a r2 = this.h;
        if (r2 == null) goto L20;
        r2.Y3(r1, new AudioPKGiftPresenter$updateOwnerCurrentPropAction$1$1(this));
    L20:
        long r3 = r1.c();
        if (r3 <= 0) goto L24;
        u.X(this.m, r3 * ((long) 1000));
    L24:
        if (r1.d() != PkGiftActionType.ACTION_TYPE_BONUS.getValue()) goto L26;
        return;
    L26:
        if (r1.d() != PkGiftActionType.ACTION_TYPE_FREEZE.getValue()) goto L28;
        return;
    L28:
        if (r1.d() == PkGiftActionType.ACTION_TYPE_THAW.getValue()) goto L35;
        updateOwnerProgressAnim(this.k);
        return;
    L35:
        return;
    L10:
        if (this.k == null) goto L31;
        hiddenLeftAllAnim();
        return;
    }

    private final void updateOwnerProgressAnim(com.yy.hiyo.pk.base.gift.a r10) {
        if (isDestroyed() == false) goto L5;
        return;
    L5:
        if (r10 == null) goto L7;
        ((PkContributionPresenter) getPresenter(PkContributionPresenter.class)).rg(r10.c() * ((long) 1000), r10.d(), r10.b(), r10.e());
        return;
    L7:
        BasePresenter r11 = getPresenter(PkContributionPresenter.class);
        Intrinsics.checkNotNullExpressionValue(r11, "getPresenter(PkContributionPresenter::class.java)");
        PkContributionPresenter.sg((PkContributionPresenter) r11, 0, PkGiftActionType.ACTION_TYPE_NONE.getValue(), 0, 0.0f, 12, null);
    }

    public static final /* synthetic */ void vf(AudioPKGiftPresenter r0, com.yy.hiyo.pk.base.gift.a r1) {
        r0.updateOtherProgressAnim(r1);
    }

    public static final /* synthetic */ void wf(AudioPKGiftPresenter r0, com.yy.hiyo.pk.base.gift.a r1) {
        r0.updateOwnerProgressAnim(r1);
    }

    private static final void yf(AudioPKGiftPresenter r1, com.yy.hiyo.pk.base.audio.bean.c r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.Cf(r2);
    }

    private final com.yy.hiyo.pk.base.gift.a zf(com.yy.hiyo.pk.base.audio.bean.g r14, long r15, long r17) {
        long r0 = r14.a();
        if (r14.b() != PkGiftActionType.ACTION_TYPE_THAW.getValue()) goto L8;
        if (r0 >= 2) goto L8;
        com.yy.hiyo.pk.base.audio.bean.g r2 = new com.yy.hiyo.pk.base.audio.bean.g(r14.b(), 2, r14.c());
        r0 = 2;
    L13:
        long r10 = SystemClock.elapsedRealtime() + (r0 * ((long) 1000));
        if (r14.b() != PkGiftActionType.ACTION_TYPE_REDUCTION.getValue()) goto L19;
        m r1 = ((PkContributionPresenter) getPresenter(PkContributionPresenter.class)).Jf();
        if (r1 == null) goto L19;
        int r12 = r1.r0(r15, r17);
    L21:
        return new com.yy.hiyo.pk.base.gift.a(r2.b(), r2.a(), r2.c(), r10, r12);
    L19:
        r12 = 0;
    L8:
        if (r14.b() == PkGiftActionType.ACTION_TYPE_REDUCTION.getValue()) goto L10;
    L12:
        r2 = r14;
        goto L13
    L10:
        if (r0 >= 4) goto L12;
        r2 = new com.yy.hiyo.pk.base.audio.bean.g(r14.b(), 4, r14.c());
        r0 = 4;
        goto L13
    }

    protected final void Cf(@Nullable com.yy.hiyo.pk.base.audio.bean.c r9) {
        if (isDestroyed() == false) goto L5;
        return;
    L5:
        ((PkContributionPresenter) getPresenter(PkContributionPresenter.class)).og(r9);
        if (r9 != null) goto L8;
        return;
    L8:
        this.i.clear();
        this.j.clear();
        List<com.yy.hiyo.pk.base.audio.bean.g> r0 = r9.h();
        if (r0 == null) goto L14;
        Iterator<T> r1 = r0.iterator();
    L12:
        if (r1.hasNext() == false) goto L14;
        com.yy.hiyo.pk.base.audio.bean.g r3 = (com.yy.hiyo.pk.base.audio.bean.g) r1.next();
        this.i.offer(zf(r3, r9.g(), r9.c()));
    L14:
        List<com.yy.hiyo.pk.base.audio.bean.g> r2 = r9.d();
        if (r2 == null) goto L20;
        Iterator<T> r4 = r2.iterator();
    L18:
        if (r4.hasNext() == false) goto L20;
        com.yy.hiyo.pk.base.audio.bean.g r5 = (com.yy.hiyo.pk.base.audio.bean.g) r4.next();
        this.j.offer(zf(r5, r9.g(), r9.c()));
    L20:
        updateCurrentPropAction();
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
        clearPropActionQueue(true);
        com.yy.hiyo.channel.plugins.audiopk.pk.pkgift.a r0 = this.h;
        if (r0 == null) goto L6;
        r0.destroy();
        return;
    }

    @Override // com.yy.hiyo.channel.plugins.audiopk.pk.AbsAudioPkPresenter, com.yy.hiyo.channel.plugins.audiopk.pk.a
    public void onPkShowResult(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "pkId");
        super.onPkShowResult(r2);
        clearPropActionQueue(false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.yy.hiyo.channel.cbase.context.e
    public void ta(@NotNull View r4) {
        Intrinsics.checkNotNullParameter(r4, "container");
        if ((r4 instanceof YYPlaceHolderView) == true) goto L5;
        return;
    L5:
        FragmentActivity r1 = ((AudioPkContext) getMvpContext()).getContext();
        Intrinsics.checkNotNullExpressionValue(r1, "mvpContext.context");
        com.yy.hiyo.channel.plugins.audiopk.pk.pkgift.a r0 = new com.yy.hiyo.channel.plugins.audiopk.pk.pkgift.a(r1, new a(this));
        this.h = r0;
        Intrinsics.e(r0);
        ((YYPlaceHolderView) r4).c(r0);
        com.yy.hiyo.channel.plugins.audiopk.widget.theme.b r5 = com.yy.hiyo.channel.plugins.audiopk.widget.theme.b.a;
        int r2 = r5.k();
        com.yy.hiyo.pk.base.audio.bean.m r3 = jf().getOwnTeam();
        if (r3 == null) goto L8;
        int r6 = r3.d();
    L9:
        com.yy.hiyo.channel.plugins.audiopk.widget.theme.e r7 = r5.C(r2, r6);
        com.yy.hiyo.channel.plugins.audiopk.pk.pkgift.a r8 = this.h;
        if (r8 == null) goto L12;
        r8.setThemeBuilder(r7);
    L12:
        xf();
        return;
    L8:
        r6 = TeamTheme.TEAM_THEME_NONE.getValue();
        goto L9
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [androidx.lifecycle.n, com.yy.hiyo.mvp.base.h] */
    public void xf() {
        com.yy.hiyo.pk.base.audio.b r0 = kf();
        if (r0 == null) goto L8;
        t<com.yy.hiyo.pk.base.audio.bean.c> r1 = r0.e();
        if (r1 == null) goto L9;
        r1.j(getMvpContext(), new d(this));
        return;
    L9:
        return;
    }
}
