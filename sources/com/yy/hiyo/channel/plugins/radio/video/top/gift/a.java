package com.yy.hiyo.channel.plugins.radio.video.top.gift;

import com.yy.hiyo.mvp.base.e;

/* JADX INFO: loaded from: classes7.dex */
public interface a extends e, com.yy.hiyo.channel.cbase.context.e {

    /* JADX INFO: renamed from: com.yy.hiyo.channel.plugins.radio.video.top.gift.a$a, reason: collision with other inner class name */
    public static final class C1653a {
        public static /* synthetic */ void a(a r0, boolean r1, int r2, Object r3) {
            if (r3 != null) goto L9;
            if ((r2 & 1) == 0) goto L6;
            r1 = false;
        L6:
            r0.S5(r1);
            return;
        L9:
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getShowAnchorHistoryCharm");
        }
    }

    void S5(boolean r1);

    void v7();
}
