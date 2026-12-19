package com.yy.hiyo.videorecord.video.preload;

import com.yy.base.utils.d1;
import kotlin.jvm.JvmStatic;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public final class f {

    @NotNull
    public static final f a = null;

    static {
        a = new f();
    }

    private f() {
    }

    @JvmStatic
    public static final boolean e() {
        return com.yy.base.utils.network.g.Q(com.yy.base.g.b);
    }

    public final int a() {
        if (d1.g("video_player_enable_cronet", false) == false) goto L5;
        return 1;
    L5:
        return 100;
    }

    public final boolean b() {
        return d1.g("video_dash_play_enable", false);
    }

    public final boolean c() {
        return d1.g("key_low_phone_video_h264_switch", false);
    }

    public final boolean d() {
        if (d1.g("video_preload_only_wifi_switch", false) == true) goto L5;
        return true;
    L5:
        return com.yy.base.utils.network.g.Q(com.yy.base.g.b);
    }
}
