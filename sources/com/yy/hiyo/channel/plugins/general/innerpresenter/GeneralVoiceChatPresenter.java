package com.yy.hiyo.channel.plugins.general.innerpresenter;

import android.graphics.Rect;
import com.yy.hiyo.channel.component.voicechat.VoiceChatPresenter;
import com.yy.hiyo.channel.plugins.general.bottombar.BasicBottomPresenter;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class GeneralVoiceChatPresenter extends VoiceChatPresenter {
    public GeneralVoiceChatPresenter() {
    }

    @Override // com.yy.hiyo.channel.component.voicechat.VoiceChatPresenter, com.yy.hiyo.voice.base.offlinevoice.a
    @NotNull
    public Rect getRecordIconRect() {
        Rect r0 = ((BasicBottomPresenter) getPresenter(BasicBottomPresenter.class)).getRecordIconRect();
        if (r0 == null) goto L5;
        return r0;
    L5:
        return new Rect();
    }
}
