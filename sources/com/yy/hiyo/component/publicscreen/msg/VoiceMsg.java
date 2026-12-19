package com.yy.hiyo.component.publicscreen.msg;

import com.live.party.R;
import com.yy.base.utils.p1;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import com.yy.hiyo.voice.base.offlinevoice.VoiceChatInfo;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class VoiceMsg extends BaseImMsg {

    @NotNull
    private String audioUrl;
    private long duration;

    @Nullable
    private VoiceChatInfo voiceInfo;

    public VoiceMsg() {
        this.audioUrl = "";
    }

    public VoiceMsg(@Nullable BaseImMsg r1) {
        super(r1);
        this.audioUrl = "";
    }

    @NotNull
    public final String getAudioUrl() {
        return this.audioUrl;
    }

    public final long getDuration() {
        return this.duration;
    }

    @Override // com.yy.hiyo.channel.publicscreen.BaseImMsg
    @Nullable
    public CharSequence getSessionTips() {
        if (isRevokeMsg() == false) goto L7;
        return super.getSessionTips();
    L7:
        return p1.o("%s: %s", new Object[]{getNick(), x0.k(R.string.title_audio_voice_tag)});
    }

    @Nullable
    public final VoiceChatInfo getVoiceInfo() {
        return this.voiceInfo;
    }

    public final void setAudioUrl(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.audioUrl = r2;
    }

    public final void setDuration(long r1) {
        this.duration = r1;
    }

    public final void setVoiceInfo(@Nullable VoiceChatInfo r1) {
        this.voiceInfo = r1;
    }
}
