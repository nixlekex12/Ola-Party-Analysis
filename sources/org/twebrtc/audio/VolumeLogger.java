package org.twebrtc.audio;

import android.media.AudioManager;
import androidx.annotation.Nullable;
import com.inmobi.commons.core.configs.CrashConfig;
import java.util.Timer;
import java.util.TimerTask;
import org.twebrtc.Logging;

/* JADX INFO: loaded from: classes12.dex */
public class VolumeLogger {
    public final AudioManager audioManager;

    @Nullable
    public Timer timer;

    public class LogVolumeTask extends TimerTask {
        public final int maxRingVolume;
        public final int maxVoiceCallVolume;
        public final /* synthetic */ VolumeLogger this$0;

        public LogVolumeTask(VolumeLogger r1, int r2, int r3) {
            this.this$0 = r1;
            this.maxRingVolume = r2;
            this.maxVoiceCallVolume = r3;
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            int r0 = VolumeLogger.access$000(this.this$0).getMode();
            if (r0 != 1) goto L7;
            StringBuilder r1 = com.android.tools.r8.a.a("STREAM_RING stream volume: ");
            r1.append(VolumeLogger.access$000(this.this$0).getStreamVolume(2));
            r1.append(" (max=");
            int r3 = this.maxRingVolume;
        L5:
            r1.append(r3);
            r1.append(")");
            Logging.d("VolumeLogger", r1.toString());
            return;
        L7:
            if (r0 != 3) goto L10;
            r1 = com.android.tools.r8.a.a("VOICE_CALL stream volume: ");
            r1.append(VolumeLogger.access$000(this.this$0).getStreamVolume(0));
            r1.append(" (max=");
            r3 = this.maxVoiceCallVolume;
            goto L5
        }
    }

    public VolumeLogger(AudioManager r1) {
        this.audioManager = r1;
    }

    public static /* synthetic */ AudioManager access$000(VolumeLogger r0) {
        return r0.audioManager;
    }

    public void start() {
        StringBuilder r0 = com.android.tools.r8.a.a("start");
        r0.append(WebRtcAudioUtils.getThreadInfo());
        Logging.d("VolumeLogger", r0.toString());
        if (this.timer == null) goto L5;
        return;
    L5:
        StringBuilder r1 = com.android.tools.r8.a.a("audio mode is: ");
        r1.append(WebRtcAudioUtils.modeToString(this.audioManager.getMode()));
        Logging.d("VolumeLogger", r1.toString());
        com.yy.base.taskexecutor.hook.h r2 = new com.yy.base.taskexecutor.hook.h("WebRtcVolumeLevelLoggerThread", "\u200borg.twebrtc.audio.VolumeLogger", "org.twebrtc.audio.VolumeLogger#start");
        this.timer = r2;
        r2.schedule(new LogVolumeTask(this, this.audioManager.getStreamMaxVolume(2), this.audioManager.getStreamMaxVolume(0)), 0, CrashConfig.DEFAULT_INCOMPLETE_LOG_THRESHOLD_INTERVAL);
    }

    public void stop() {
        StringBuilder r0 = com.android.tools.r8.a.a("stop");
        r0.append(WebRtcAudioUtils.getThreadInfo());
        Logging.d("VolumeLogger", r0.toString());
        Timer r1 = this.timer;
        if (r1 == null) goto L6;
        r1.cancel();
        this.timer = null;
        return;
    }
}
