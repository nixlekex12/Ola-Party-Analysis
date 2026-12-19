package com.yy.hiyo.channel.plugins.innerpk.pk.result;

import android.content.Context;
import com.yy.hiyo.channel.plugins.audiopk.pk.result.PkResultView;
import com.yy.hiyo.channel.plugins.audiopk.pk.result.PkResultViewModel;
import com.yy.hiyo.channel.plugins.audiopk.pk.result.i;
import com.yy.hiyo.channel.plugins.audiopk.pk.result.j;
import com.yy.hiyo.channel.plugins.innerpk.services.b;
import com.yy.hiyo.pk.base.audio.bean.a;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.channel.srv.innerpk.TeamFlag;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class InnerPkResultPresenter extends PkResultViewModel {
    public InnerPkResultPresenter() {
    }

    @Override // com.yy.hiyo.channel.plugins.audiopk.pk.result.PkResultViewModel
    @NotNull
    public List<a> sf() {
        int r0 = ((b) getChannel().c3(b.class)).Nh(e()).getPkResultTeam();
        if (r0 != TeamFlag.TF_LEFT.getValue()) goto L6;
        return jf().getOwnContributionUsers();
    L6:
        if (r0 != TeamFlag.TF_RIGHT.getValue()) goto L10;
        return jf().getOtherContributionUsers();
    L10:
        return super.sf();
    }

    @Override // com.yy.hiyo.channel.plugins.audiopk.pk.result.PkResultViewModel
    @NotNull
    public com.yy.hiyo.channel.plugins.audiopk.pk.result.b vf(@Nullable String r1, @NotNull com.yy.hiyo.pk.base.audio.a r2, long r3) {
        Intrinsics.checkNotNullParameter(r2, "pkData");
        int r4 = ((b) getChannel().c3(b.class)).Nh(e()).getPkResultTeam();
        if (r4 != TeamFlag.TF_LEFT.getValue()) goto L6;
        return new j(r3, true);
    L6:
        if (r4 != TeamFlag.TF_RIGHT.getValue()) goto L9;
        return new j(r3, false);
    L9:
        return i.a;
    }

    @Override // com.yy.hiyo.channel.plugins.audiopk.pk.result.PkResultViewModel
    @NotNull
    public PkResultView wf(@NotNull Context r8) {
        Intrinsics.checkNotNullParameter(r8, "context");
        return new InnerPkResultView(r8, null, 0, 6, null);
    }
}
