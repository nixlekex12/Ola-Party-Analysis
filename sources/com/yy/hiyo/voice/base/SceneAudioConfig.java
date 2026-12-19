package com.yy.hiyo.voice.base;

import androidx.annotation.Keep;
import com.google.gson.annotations.SerializedName;
import com.yy.appbase.unifyconfig.config.MediaRoomConfig;
import kotlin.j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.k;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
@Keep
public final class SceneAudioConfig {

    @NotNull
    public static final a Companion = null;

    @NotNull
    private static final String TAG = "SceneAudioConfig";

    @NotNull
    private static final j<Integer> mDefaultLiveCommuteMode$delegate = null;

    @SerializedName("commute")
    private final int commuteMode;

    @SerializedName("profile")
    private final int profile;

    @SerializedName("roommode")
    private final int roomMode;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        private final int c() {
            return ((Number) SceneAudioConfig.access$getMDefaultLiveCommuteMode$delegate$cp().getValue()).intValue();
        }

        public final int a() {
            int r0 = MediaRoomConfig.b.a();
            if (r0 < 0) goto L5;
            return r0;
        L5:
            return b.a.a();
        }

        public final int b() {
            return 1;
        }

        @NotNull
        public final SceneAudioConfig d() {
            return new SceneAudioConfig(0, 11, c());
        }

        @NotNull
        public final SceneAudioConfig e() {
            return new SceneAudioConfig(0, a(), c());
        }

        @NotNull
        public final SceneAudioConfig f() {
            return new SceneAudioConfig(4, 1, 1);
        }

        @NotNull
        public final SceneAudioConfig g() {
            return new SceneAudioConfig(6, 7, 0);
        }

        @NotNull
        public final SceneAudioConfig h() {
            return new SceneAudioConfig(6, 11, 0);
        }

        @NotNull
        public final SceneAudioConfig i() {
            return new SceneAudioConfig(0, b.a.c(), 1);
        }
    }

    static {
        Companion = new a(null);
        mDefaultLiveCommuteMode$delegate = k.b(SceneAudioConfig$Companion$mDefaultLiveCommuteMode$2.INSTANCE);
    }

    public SceneAudioConfig(int r1, int r2, int r3) {
        this.roomMode = r1;
        this.profile = r2;
        this.commuteMode = r3;
    }

    public static final /* synthetic */ j access$getMDefaultLiveCommuteMode$delegate$cp() {
        return mDefaultLiveCommuteMode$delegate;
    }

    public final int getCommuteMode() {
        return this.commuteMode;
    }

    public final int getProfile() {
        return this.profile;
    }

    public final int getRoomMode() {
        return this.roomMode;
    }

    @NotNull
    public String toString() {
        return "roomMode: " + this.roomMode + ", profile: " + this.profile + ", commuteMode: " + this.commuteMode;
    }
}
