package com.yy.hiyo.channel.plugins.party3d.setting;

import com.live.party.R;
import com.yy.appbase.unifyconfig.config.lb;
import com.yy.hiyo.channel.component.music.musicplayer.MusicPlayerPresenter;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
final class Party3dSettingPresenter$buildSettingItem$2 extends Lambda implements Function2<List<p>, com.yy.base.taskexecutor.job.e<List<p>>, Unit> {
    final /* synthetic */ Party3dSettingPresenter this$0;

    Party3dSettingPresenter$buildSettingItem$2(Party3dSettingPresenter r1) {
        this.this$0 = r1;
        super(2);
    }

    public static /* synthetic */ void a(Party3dSettingPresenter r0, List r1, com.yy.base.taskexecutor.job.e r2, Boolean r3) {
        invoke$lambda$0(r0, r1, r2, r3);
    }

    private static final void invoke$lambda$0(Party3dSettingPresenter r8, List r9, com.yy.base.taskexecutor.job.e r10, Boolean r11) {
        Intrinsics.checkNotNullParameter(r8, "this$0");
        Intrinsics.checkNotNullParameter(r10, "$callback");
        Intrinsics.checkNotNullExpressionValue(r11, "show");
        if (r11.booleanValue() == false) goto L8;
        if (r8.getChannel().R2().yf().isKtv3D() == true) goto L8;
        r9.add(new p(Type.MUSIC, R.drawable.party3d_icon_music, R.string.party3d_menu_music, false, false, 24, null));
    L8:
        if (com.yy.base.utils.g.e() == false) goto L10;
        r9.add(new p(Type.DEBUG, R.drawable.party3d_icon_music, R.string.party3d_menu_debug, false, false, 24, null));
    L10:
        lb.a r12 = lb.b;
        if (r12.g() == true) goto L16;
        if (r12.e() == true) goto L16;
        r9.add(new p(Type.SOLO_SHOW, R.drawable.party3d_icon_solo_show, R.string.party3d_solo_show_setting_title, false, false, 24, null));
    L16:
        if (r8.getChannel().R2().yf().isCamp() == true) goto L18;
    L20:
        r10.onResult(r9);
        return;
    L18:
        if (r8.getChannel().t3().S1() == false) goto L20;
        r9.add(new p(Type.RESET_SCORE, R.drawable.party3d_icon_reset_score, R.string.camp_reset_score, false, false, 24, null));
        goto L20
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(List<p> r1, com.yy.base.taskexecutor.job.e<List<p>> r2) {
        invoke2(r1, r2);
        return Unit.a;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(final List<p> r4, @NotNull final com.yy.base.taskexecutor.job.e<List<p>> r5) {
        Intrinsics.checkNotNullParameter(r5, "callback");
        MusicPlayerPresenter r0 = (MusicPlayerPresenter) this.this$0.getPresenter(MusicPlayerPresenter.class);
        final Party3dSettingPresenter r1 = this.this$0;
        r0.Jf(new o(r1, r4, r5));
    }
}
