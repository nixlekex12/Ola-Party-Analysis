package com.yy.hiyo.channel.plugins.voiceroom.plugin;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.t;
import com.yy.appbase.common.FacePoint;
import com.yy.base.logger.m;
import com.yy.hiyo.channel.cbase.context.BaseChannelPresenter;
import com.yy.hiyo.channel.component.seat.SeatPresenter;
import com.yy.hiyo.game.base.bean.GameInfo;
import java.util.Map;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public abstract class AbsPluginPresenter extends BaseChannelPresenter<com.yy.hiyo.channel.cbase.c, com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c>> implements d, com.yy.hiyo.channel.cbase.context.e, b {
    private e h;
    protected final t<Boolean> i;
    private t<Boolean> j;
    protected t<Map<Long, FacePoint>> k;

    public AbsPluginPresenter() {
        this.i = new t();
        this.j = new com.yy.hiyo.channel.component.seat.d();
        this.k = new t();
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.channel.cbase.context.d
    public void Fc(com.yy.hiyo.channel.cbase.c r1, boolean r2) {
        super.Fc(r1, r2);
        if (r2 == true) goto L6;
        lf(df().getGameInfo().mode);
        e r3 = new e(this);
        this.h = r3;
        r3.b(df().getGameInfo());
        return;
    }

    public void M5(boolean r3) {
        m.l("AbsPluginPresenter", "handleGameStateChange started %b, this %s", new Object[]{Boolean.valueOf(r3), this});
    }

    @Override // com.yy.hiyo.channel.plugins.voiceroom.plugin.b
    public LiveData<Boolean> R2() {
        return this.j;
    }

    public /* synthetic */ d.a jf(GameInfo r1, GameInfo r2) {
        return c.a(this, r1, r2);
    }

    public t<Map<Long, FacePoint>> kf() {
        return this.k;
    }

    public void lf(long r2) {
        m.l("AbsPluginPresenter", "handleModeChange mode: %s, this %s", new Object[]{Long.valueOf(r2), this});
        if (d8() == true) goto L6;
        this.i.q(Boolean.TRUE);
        return;
    }

    public boolean mf() {
        return true;
    }

    @NonNull
    public LiveData<Boolean> nf() {
        return this.i;
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
        e r0 = this.h;
        if (r0 == null) goto L6;
        r0.a();
        return;
    }

    public void pf() {
    }

    public void qf() {
        M5(false);
    }

    protected void rf(boolean r2) {
        this.j.q(Boolean.valueOf(r2));
    }

    protected void sf(boolean r2) {
        ((SeatPresenter) getPresenter(SeatPresenter.class)).Gg(r2);
    }

    public void ta(@NotNull View r1) {
    }
}
