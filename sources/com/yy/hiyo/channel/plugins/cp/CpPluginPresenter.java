package com.yy.hiyo.channel.plugins.cp;

import androidx.lifecycle.t;
import com.live.party.R;
import com.yy.base.logger.m;
import com.yy.hiyo.channel.component.theme.ThemePresenter;
import com.yy.hiyo.channel.plugins.voiceroom.plugin.normal.EmptyPluginPresenter;
import com.yy.hiyo.game.base.bean.GameInfo;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class CpPluginPresenter extends EmptyPluginPresenter {

    @NotNull
    public static final a l = null;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        l = new a(null);
    }

    public CpPluginPresenter() {
    }

    @Override // com.yy.hiyo.channel.plugins.voiceroom.plugin.AbsPluginPresenter
    @NotNull
    public com.yy.hiyo.channel.plugins.voiceroom.plugin.d.a jf(@Nullable GameInfo r1, @Nullable GameInfo r2) {
        return new com.yy.hiyo.channel.plugins.voiceroom.plugin.d.a();
    }

    @Override // com.yy.hiyo.channel.plugins.voiceroom.plugin.AbsPluginPresenter
    public void lf(long r4) {
        super.lf(r4);
        if (isDestroyed() == false) goto L6;
        return;
    L6:
        if (Ze().baseInfo.theme != null) goto L8;
    L11:
        t<com.yy.hiyo.channel.base.bean.theme.a> r5 = ((ThemePresenter) getPresenter(ThemePresenter.class)).Q9();
        com.yy.hiyo.channel.base.bean.theme.a r0 = new com.yy.hiyo.channel.base.bean.theme.a(R.drawable.icon_cp_theme_bg, d.d);
        r0.g(true);
        r0.h(true);
        r5.q(r0);
        return;
    L8:
        if (Ze().baseInfo.theme.getThemeId() <= 0) goto L11;
        m.l("CpPluginPresenter", "handleModeChange: %d", new Object[]{Integer.valueOf(Ze().baseInfo.theme.getThemeId())});
    }
}
