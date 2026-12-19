package com.tencent.tcr.sdk.api;

import android.annotation.TargetApi;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tencent.tcr.sdk.api.data.MultiUser;
import com.tencent.tcr.sdk.api.view.TcrRenderView;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes4.dex */
public interface TcrSession {

    public static final enum Event extends Enum<Event> {
        private static final /* synthetic */ Event[] $VALUES = null;
        public static final Event ARCHIVE_LOAD_STATUS = null;
        public static final Event ARCHIVE_SAVE_STATUS = null;
        public static final Event CLIENT_IDLE = null;
        public static final Event CLIENT_LOW_FPS = null;
        public static final Event CLIENT_STATS = null;
        public static final Event CURSOR_IMAGE_INFO = null;
        public static final Event CURSOR_STATE_CHANGE = null;
        public static final Event GAME_PROCESS_STOPPED = null;
        public static final Event GAME_START_COMPLETE = null;
        public static final Event INPUT_STATE_CHANGE = null;
        public static final Event INPUT_STATUS_CHANGED = null;
        public static final Event MULTI_USER_ROLE_APPLY = null;
        public static final Event MULTI_USER_SEAT_INFO = null;
        public static final Event REMOTE_DESKTOP_INFO = null;
        public static final Event SCREEN_CONFIG_CHANGE = null;
        public static final Event START_AUTO_LOGIN = null;
        public static final Event STATE_CLOSED = null;
        public static final Event STATE_CONNECTED = null;
        public static final Event STATE_INITED = null;
        public static final Event STATE_RECONNECTING = null;
        public static final Event VIDEO_STREAM_CONFIG_CHANGED = null;

        static {
            Event r0 = new Event("STATE_INITED", 0);
            STATE_INITED = r0;
            Event r1 = new Event("STATE_CONNECTED", 1);
            STATE_CONNECTED = r1;
            Event r3 = new Event("STATE_RECONNECTING", 2);
            STATE_RECONNECTING = r3;
            Event r5 = new Event("STATE_CLOSED", 3);
            STATE_CLOSED = r5;
            Event r7 = new Event("CLIENT_STATS", 4);
            CLIENT_STATS = r7;
            Event r9 = new Event("CLIENT_IDLE", 5);
            CLIENT_IDLE = r9;
            Event r11 = new Event("CLIENT_LOW_FPS", 6);
            CLIENT_LOW_FPS = r11;
            Event r13 = new Event("GAME_START_COMPLETE", 7);
            GAME_START_COMPLETE = r13;
            Event r15 = new Event("GAME_PROCESS_STOPPED", 8);
            GAME_PROCESS_STOPPED = r15;
            Event r14 = new Event("ARCHIVE_LOAD_STATUS", 9);
            ARCHIVE_LOAD_STATUS = r14;
            Event r12 = new Event("ARCHIVE_SAVE_STATUS", 10);
            ARCHIVE_SAVE_STATUS = r12;
            Event r10 = new Event("INPUT_STATUS_CHANGED", 11);
            INPUT_STATUS_CHANGED = r10;
            Event r8 = new Event("REMOTE_DESKTOP_INFO", 12);
            REMOTE_DESKTOP_INFO = r8;
            Event r6 = new Event("SCREEN_CONFIG_CHANGE", 13);
            SCREEN_CONFIG_CHANGE = r6;
            Event r4 = new Event("VIDEO_STREAM_CONFIG_CHANGED", 14);
            VIDEO_STREAM_CONFIG_CHANGED = r4;
            Event r2 = new Event("CURSOR_IMAGE_INFO", 15);
            CURSOR_IMAGE_INFO = r2;
            Event r16 = new Event("CURSOR_STATE_CHANGE", 16);
            CURSOR_STATE_CHANGE = r16;
            Event r17 = new Event("MULTI_USER_SEAT_INFO", 17);
            MULTI_USER_SEAT_INFO = r17;
            Event r18 = new Event("MULTI_USER_ROLE_APPLY", 18);
            MULTI_USER_ROLE_APPLY = r18;
            Event r19 = new Event("INPUT_STATE_CHANGE", 19);
            INPUT_STATE_CHANGE = r19;
            Event r20 = new Event("START_AUTO_LOGIN", 20);
            START_AUTO_LOGIN = r20;
            $VALUES = new Event[]{r0, r1, r3, r5, r7, r9, r11, r13, r15, r14, r12, r10, r8, r6, r4, r2, r16, r17, r18, r19, r20};
        }

        private Event(String r1, int r2) {
            super(r1, r2);
        }

        public static Event valueOf(String r1) {
            return (Event) Enum.valueOf(Event.class, r1);
        }

        public static Event[] values() {
            return (Event[]) $VALUES.clone();
        }
    }

    public interface Observer {
        void onEvent(Event r1, Object r2);
    }

    void changeSeat(String r1, MultiUser.Role r2, int r3, AsyncCallback<Void> r4);

    CustomDataChannel createCustomDataChannel(int r1, @NonNull CustomDataChannel.Observer r2);

    Gamepad getGamepad();

    Keyboard getKeyboard();

    Mouse getMouse();

    String getRequestId();

    TouchScreen getTouchScreen();

    void pasteText(String r1);

    void pauseStreaming();

    void release();

    void requestChangeSeat(String r1, MultiUser.Role r2, int r3, AsyncCallback<Void> r4);

    void restartCloudApp();

    void resumeStreaming();

    void sendCustomAudioData(@NonNull ByteBuffer r1, long r2);

    void setAudioSink(@Nullable AudioSink r1);

    void setDisableCloudInput(boolean r1);

    void setEnableAudioPlaying(boolean r1);

    void setEnableLocalAudio(boolean r1);

    void setEnableLocalVideo(boolean r1);

    void setLocalVideoProfile(int r1, int r2, int r3, int r4, int r5, boolean r6);

    void setMicMute(String r1, int r2, AsyncCallback<Void> r3);

    void setRemoteAudioPlayProfile(float r1);

    void setRemoteDesktopResolution(int r1, int r2);

    @Deprecated
    void setRemoteVideoProfile(int r1, int r2, int r3, AsyncCallback<String> r4);

    void setRenderView(@Nullable TcrRenderView r1);

    @TargetApi(17)
    void setVideoSink(@Nullable VideoSink r1);

    boolean start(@NonNull String r1);

    void syncRoomInfo();
}
