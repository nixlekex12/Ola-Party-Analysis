package defpackage;

import com.yy.base.logger.m;
import com.yy.hiyo.channel.plugins.radio.video.live.LiveHeartBeatMonitorPresenter;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class LoopMicLiveHeartBeatPresenter extends LiveHeartBeatMonitorPresenter {
    public LoopMicLiveHeartBeatPresenter() {
    }

    @Override // com.yy.hiyo.channel.plugins.radio.video.live.LiveHeartBeatMonitorPresenter
    @NotNull
    public String lf() {
        return "Lunmic_";
    }

    @Override // com.yy.hiyo.channel.plugins.radio.video.live.LiveHeartBeatMonitorPresenter
    @NotNull
    public String nf() {
        return "1";
    }

    @Override // com.yy.hiyo.channel.plugins.radio.video.live.LiveHeartBeatMonitorPresenter
    public void sf(long r4) {
        super.sf(r4);
        m.l(getTAG(), "onStartRadioLive uid:" + r4, new Object[0]);
        pf();
    }

    @Override // com.yy.hiyo.channel.plugins.radio.video.live.LiveHeartBeatMonitorPresenter
    public void tf(long r4) {
        super.tf(r4);
        m.l(getTAG(), "onStopRadioLive anchorUid:" + r4, new Object[0]);
        wf();
    }
}
