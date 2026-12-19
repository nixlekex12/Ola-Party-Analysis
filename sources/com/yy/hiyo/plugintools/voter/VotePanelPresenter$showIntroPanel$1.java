package com.yy.hiyo.plugintools.voter;

import com.yy.hiyo.channel.base.service.j;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class VotePanelPresenter$showIntroPanel$1 implements com.yy.hiyo.plugintools.voter.ui.creator.a {
    final /* synthetic */ VotePanelPresenter a;

    VotePanelPresenter$showIntroPanel$1(VotePanelPresenter r1) {
        this.a = r1;
    }

    @Override // com.yy.hiyo.plugintools.voter.ui.creator.a
    public double Q() {
        return 1.064d;
    }

    @Override // com.yy.hiyo.plugintools.voter.ui.creator.a
    @NotNull
    public com.yy.hiyo.plugintools.voter.service.a a() {
        com.yy.hiyo.plugintools.voter.service.a r0 = VotePanelPresenter.nf(this.a);
        Intrinsics.checkNotNullExpressionValue(r0, "mService");
        return r0;
    }

    @Override // com.yy.hiyo.plugintools.voter.ui.creator.a
    public void b(int r13, int r14, boolean r15, long r16, @NotNull String r18, @Nullable List<Long> r19, @Nullable List<String> r20) {
        Intrinsics.checkNotNullParameter(r18, "theme");
        if (VotePanelPresenter.pf(this.a, r13, r14, r16, r18, r19, r20) == false) goto L6;
        c.a.j(c(), 2);
        return;
    L6:
        com.yy.hiyo.plugintools.voter.service.a r2 = VotePanelPresenter.nf(this.a);
        final VotePanelPresenter r1 = this.a;
        r2.t9(r13, r14, r15, r16, r18, r19, r20, new VotePanelPresenter$showIntroPanel$1$createVote$1(this, r1));
    }

    @Override // com.yy.hiyo.plugintools.voter.ui.creator.a
    @NotNull
    public String c() {
        return this.a.cf();
    }

    @Override // com.yy.hiyo.plugintools.voter.ui.creator.a
    public void g() {
    }

    @Override // com.yy.hiyo.plugintools.voter.ui.creator.a
    @NotNull
    public j getChannel() {
        return this.a.getChannel();
    }
}
