package com.yy.hiyo.channel.plugins.voiceroom.plugin.common.followbubble;

import android.view.View;
import androidx.lifecycle.LiveData;
import kotlin.Triple;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public interface c extends com.yy.hiyo.mvp.base.e {
    @NotNull
    LiveData<Triple<View, LiveData<FollowBubble.FollowState>, Long>> E6();

    void S1();

    @NotNull
    String getFollowText();

    void n3();

    void x0(long r1);
}
