package com.yy.hiyo.channel.plugins.general.innerpresenter;

import com.yy.base.taskexecutor.u;
import com.yy.base.utils.d1;
import com.yy.hiyo.channel.base.EnterParam;
import com.yy.hiyo.channel.base.bean.o;
import com.yy.hiyo.channel.cbase.context.BaseChannelPresenter;
import com.yy.hiyo.channel.component.bottombar.BottomPresenter;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class LevelGuidePresenter extends BaseChannelPresenter<com.yy.hiyo.channel.cbase.c, com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c>> {

    @NotNull
    private final kotlin.j h;

    public LevelGuidePresenter() {
        this.h = kotlin.k.b(new LevelGuidePresenter$dialogLinkManager$2(this));
    }

    private final com.yy.framework.core.ui.dialog.frame.h getDialogLinkManager() {
        return (com.yy.framework.core.ui.dialog.frame.h) this.h.getValue();
    }

    public static /* synthetic */ void jf(LevelGuidePresenter r0) {
        kf(r0);
    }

    private static final void kf(final LevelGuidePresenter r3) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        ((BottomPresenter) r3.getPresenter(BottomPresenter.class)).Jh();
        r3.getDialogLinkManager().x(new f(new LevelGuidePresenter$onPageAttach$1$1(r3)));
        d1.u("key_boolean_showed_channel_level_guide", true);
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.channel.cbase.context.d
    public void Fc(@NotNull com.yy.hiyo.channel.cbase.c r3, boolean r4) {
        Intrinsics.checkNotNullParameter(r3, "page");
        super.Fc(r3, r4);
        if (r4 == true) goto L27;
        o r5 = getChannel().x().A0();
        if (r5 == null) goto L7;
        Boolean r6 = Boolean.valueOf(r5.c());
    L9:
        if (com.yy.appbase.extension.a.a(r6) == false) goto L28;
        boolean r7 = true;
        if (B() == 1) goto L13;
        return;
    L13:
        if (getChannel().t3().S1() == true) goto L15;
        return;
    L15:
        if (getChannel().v() == null) goto L31;
        EnterParam r8 = getChannel().v();
        if (r8 != null) goto L19;
    L21:
        r7 = false;
    L22:
        if (r7 == false) goto L24;
        return;
    L24:
        if (d1.g("key_boolean_showed_channel_level_guide", false) == true) goto L33;
        u.X(new g(this), 100);
        ((BottomPresenter) getPresenter(BottomPresenter.class)).Jh();
        return;
    L33:
        return;
    L19:
        if (r8.entry != 23) goto L21;
    L31:
        return;
    L28:
        return;
    L7:
        r6 = null;
        goto L9
    }
}
