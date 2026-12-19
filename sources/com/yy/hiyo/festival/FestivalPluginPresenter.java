package com.yy.hiyo.festival;

import com.yy.hiyo.channel.plugins.voiceroom.plugin.normal.EmptyPluginPresenter;
import com.yy.hiyo.game.base.bean.GameInfo;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class FestivalPluginPresenter extends EmptyPluginPresenter {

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

    public FestivalPluginPresenter() {
    }

    @Override // com.yy.hiyo.channel.plugins.voiceroom.plugin.AbsPluginPresenter
    @NotNull
    public com.yy.hiyo.channel.plugins.voiceroom.plugin.d.a jf(@Nullable GameInfo r1, @Nullable GameInfo r2) {
        return new com.yy.hiyo.channel.plugins.voiceroom.plugin.d.a();
    }

    @Override // com.yy.hiyo.channel.plugins.voiceroom.plugin.AbsPluginPresenter
    public void lf(long r1) {
        super.lf(r1);
        isDestroyed();
    }
}
