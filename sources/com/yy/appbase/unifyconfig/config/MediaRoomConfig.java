package com.yy.appbase.unifyconfig.config;

import androidx.annotation.Keep;
import com.google.gson.annotations.SerializedName;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class MediaRoomConfig extends com.yy.appbase.unifyconfig.config.a {

    @NotNull
    public static final a b = null;

    @NotNull
    private static final BssCode c = null;

    @NotNull
    private MediaConfig a;

    @Keep
    public static final class MediaConfig {

        @SerializedName("voice_media_coding_rate")
        private int defaultKtvProfile;

        @SerializedName("enable_opus")
        private boolean enableOpus;

        @SerializedName("non_multiroom_media_mode")
        private int nonMultiRoomMediaMode;

        @SerializedName("request_audio_focus_3d_party")
        private boolean requestAudioFocus3dParty;

        public MediaConfig() {
            this.defaultKtvProfile = -1;
            this.enableOpus = true;
        }

        public final int getDefaultKtvProfile() {
            return this.defaultKtvProfile;
        }

        public final boolean getEnableOpus() {
            return this.enableOpus;
        }

        public final int getNonMultiRoomMediaMode() {
            return this.nonMultiRoomMediaMode;
        }

        public final boolean getRequestAudioFocus3dParty() {
            return this.requestAudioFocus3dParty;
        }

        public final void setDefaultKtvProfile(int r1) {
            this.defaultKtvProfile = r1;
        }

        public final void setEnableOpus(boolean r1) {
            this.enableOpus = r1;
        }

        public final void setNonMultiRoomMediaMode(int r1) {
            this.nonMultiRoomMediaMode = r1;
        }

        public final void setRequestAudioFocus3dParty(boolean r1) {
            this.requestAudioFocus3dParty = r1;
        }
    }

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        private final MediaConfig c() {
            com.yy.appbase.unifyconfig.config.a r0 = UnifyConfig.INSTANCE.getConfigData(MediaRoomConfig.a());
            if ((r0 instanceof MediaRoomConfig) == true) goto L7;
            return null;
        L7:
            return MediaRoomConfig.b((MediaRoomConfig) r0);
        }

        public final int a() {
            MediaConfig r0 = c();
            if (r0 != null) goto L7;
            return -1;
        L7:
            return r0.getDefaultKtvProfile();
        }

        public final boolean b() {
            MediaConfig r0 = c();
            if (r0 != null) goto L7;
            return false;
        L7:
            return r0.getRequestAudioFocus3dParty();
        }

        public final int d() {
            MediaConfig r0 = c();
            if (r0 != null) goto L7;
            return 0;
        L7:
            return r0.getNonMultiRoomMediaMode();
        }

        public final boolean e() {
            MediaConfig r0 = c();
            if (r0 != null) goto L7;
            return true;
        L7:
            return r0.getEnableOpus();
        }
    }

    static {
        b = new a(null);
        c = BssCode.MEDIA_ROOM_CONFIG;
    }

    public MediaRoomConfig() {
        this.a = new MediaConfig();
    }

    public static final /* synthetic */ BssCode a() {
        return c;
    }

    public static final /* synthetic */ MediaConfig b(MediaRoomConfig r0) {
        return r0.a;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    @NotNull
    public BssCode getBssCode() {
        return c;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public void parseConfig(@Nullable String r4) {
        if (r4 == null) goto L12;
        MediaConfig r0 = (MediaConfig) com.yy.base.utils.json.a.j(r4, MediaConfig.class);     // Catch: Exception -> L7
        if (r0 == null) goto L13;
        Intrinsics.checkNotNullExpressionValue(r0, "parseJsonObject(it, MediaConfig::class.java)");     // Catch: Exception -> L7
        this.a = r0;     // Catch: Exception -> L7
        Unit r5 = Unit.a;     // Catch: Exception -> L7
        return;
    L13:
        return;
    L7:
        e = move-exception;
        com.yy.base.logger.m.d("MediaRoomConfig", "parseConfig: " + r4 + ", error: " + e, new Object[0]);
        Unit r6 = Unit.a;
        return;
    }
}
