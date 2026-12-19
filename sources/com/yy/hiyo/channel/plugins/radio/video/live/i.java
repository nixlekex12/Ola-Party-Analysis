package com.yy.hiyo.channel.plugins.radio.video.live;

import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public interface i extends com.yy.hiyo.channel.cbase.module.ktv.live.j {

    public static final class a {
        public static /* synthetic */ void a(i r0, boolean r1, boolean r2, com.yy.hiyo.voice.base.channelvoice.f r3, int r4, Object r5) {
            if (r5 != null) goto L12;
            if ((r4 & 2) == 0) goto L7;
            r2 = false;
        L7:
            if ((r4 & 4) == 0) goto L9;
            r3 = null;
        L9:
            r0.O1(r1, r2, r3);
            return;
        L12:
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: showOrHideAnchorLagTip");
        }
    }

    void O1(boolean r1, boolean r2, @Nullable com.yy.hiyo.voice.base.channelvoice.f r3);
}
