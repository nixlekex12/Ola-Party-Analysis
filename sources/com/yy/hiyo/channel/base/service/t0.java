package com.yy.hiyo.channel.base.service;

import com.yy.hiyo.channel.base.bean.MediaData;
import com.yy.hiyo.channel.base.bean.plugins.ChannelPluginData;
import com.yy.hiyo.voice.base.SceneAudioConfig;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public interface t0 {

    public static final class a {
        public static /* synthetic */ void a(t0 r0, int r1, com.yy.appbase.permission.helper.a r2, int r3, Object r4) {
            if (r4 != null) goto L9;
            if ((r3 & 2) == 0) goto L6;
            r2 = null;
        L6:
            r0.T8(r1, r2);
            return;
        L9:
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: disablePublishMic");
        }

        public static /* synthetic */ void b(t0 r0, int r1, com.yy.appbase.permission.helper.a r2, int r3, Object r4) {
            if (r4 != null) goto L9;
            if ((r3 & 2) == 0) goto L6;
            r2 = null;
        L6:
            r0.p7(r1, r2);
            return;
        L9:
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: enablePublishMic");
        }

        public static /* synthetic */ void c(t0 r0, SceneAudioConfig r1, boolean r2, int r3, Object r4) {
            if (r4 != null) goto L9;
            if ((r3 & 2) == 0) goto L6;
            r2 = true;
        L6:
            r0.xd(r1, r2);
            return;
        L9:
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setSceneAudioConfig");
        }
    }

    @NotNull
    MediaData E8();

    @Nullable
    com.yy.hiyo.channel.base.service.intercepter.a M7();

    @Nullable
    com.yy.mediaservice.room.a N8();

    void P();

    void T8(int r1, @Nullable com.yy.appbase.permission.helper.a r2);

    void a3(@Nullable com.yy.hiyo.channel.base.service.intercepter.a r1);

    void a6(@Nullable com.yy.appbase.permission.helper.a r1);

    void d9(@NotNull ChannelPluginData r1);

    void f4(long r1, boolean r3, @Nullable z0 r4);

    @Nullable
    com.yy.mediaservice.g h();

    void p7(int r1, @Nullable com.yy.appbase.permission.helper.a r2);

    @Nullable
    SceneAudioConfig pc();

    @Nullable
    com.yy.mediaservice.c s();

    void sf(@Nullable com.yy.hiyo.channel.base.service.intercepter.b r1);

    @Nullable
    com.yy.mediaservice.d t();

    @Nullable
    com.yy.mediaservice.f v();

    void xd(@NotNull SceneAudioConfig r1, boolean r2);
}
