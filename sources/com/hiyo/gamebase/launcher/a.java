package com.hiyo.gamebase.launcher;

import android.app.Activity;
import android.os.Message;
import android.view.MotionEvent;
import android.view.View;
import androidx.annotation.MainThread;
import java.util.Map;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata
public interface a {

    /* JADX INFO: renamed from: com.hiyo.gamebase.launcher.a$a, reason: collision with other inner class name */
    @Metadata
    public interface InterfaceC0482a {
        @MainThread
        void onExitGameFailure(int r1, @Nullable String r2);

        @MainThread
        void onExitGameSuccess();
    }

    @Metadata
    public interface b {
        @MainThread
        void onExitGameError(int r1);

        void onHttpConnectionAbort(int r1);

        void onHttpConnectionSend(int r1, @Nullable String r2, @Nullable byte[] r3, @Nullable String r4, int r5, int r6, int r7, int r8);

        void onNotifyNetProxySendData(@Nullable String r1, @Nullable byte[] r2, @Nullable byte[] r3);

        boolean onPreHandleTouchEvent(@Nullable MotionEvent r1);

        void onReceiveMessage(@Nullable String r1, @Nullable Map<String, ? extends Object> r2, int r3);

        @Nullable
        Object onReceiveMessageSync(@Nullable String r1, @Nullable Map<String, ? extends Object> r2, int r3);

        void onReportException(int r1, @Nullable String r2, @Nullable String r3, @Nullable String r4, @Nullable String r5);

        void onSetCrashExtensionField(@Nullable String r1);

        void onStatisticEvent(@Nullable String r1, @Nullable String r2);

        void onTryDownloadFile(@Nullable String r1, int r2);

        void onWebSocketRequestClose(int r1);

        void onWebSocketRequestOpen(@Nullable String r1, @Nullable String r2, int r3);

        void onWebSocketRequestSendBinary(@Nullable byte[] r1, int r2);

        void onWebSocketRequestSendString(@Nullable String r1, int r2);
    }

    @Metadata
    public interface c {
        @MainThread
        void onGameReady();

        @MainThread
        void onStartGameFailure(int r1, @Nullable String r2);

        @MainThread
        void onStartGameSuccess();
    }

    @Metadata
    public interface d {
        @MainThread
        void onStartRuntimeFailure(int r1, @Nullable String r2);

        @MainThread
        void onStartRuntimeSuccess();
    }

    void a(@NotNull String r1, @NotNull Message r2);

    @Nullable
    Object b(@NotNull String r1, @NotNull Message r2);

    void c(@Nullable Activity r1, @NotNull Map<String, ? extends Object> r2, @Nullable d r3);

    void d(@Nullable Activity r1, @NotNull Map<String, ? extends Object> r2, @Nullable c r3);

    void e(int r1, long r2, @Nullable byte[] r4, int r5);

    void evalString(@Nullable String r1);

    void f(@Nullable b r1);

    void g(@Nullable InterfaceC0482a r1);

    @Nullable
    View getGameView();

    @Nullable
    View getSurfaceView();

    int h();

    void notifyDownloadFileFailure(int r1);

    void notifyDownloadFileSuccess(@Nullable String r1, boolean r2, int r3);

    void notifyHttpConnectionFailure(@Nullable String r1, int r2);

    void notifyHttpConnectionResponse(int r1, @Nullable String r2, @Nullable byte[] r3, int r4);

    void notifyNotDownloadFileRequest(int r1);

    void notifyReceiveDataFromNetProxy(@NotNull String r1, @NotNull byte[] r2, @NotNull byte[] r3);

    void notifyWebSocketOnBinaryMessage(@NotNull byte[] r1, int r2);

    void notifyWebSocketOnClose(@Nullable String r1, int r2);

    void notifyWebSocketOnError(@Nullable String r1, int r2);

    void notifyWebSocketOnOpen(@Nullable String r1, int r2);

    void notifyWebSocketOnStringMessage(@NotNull String r1, int r2);

    void onDestroy();

    void onLowMemory();

    void onPause();

    void onResume();

    void sendMessage(@NotNull String r1, @NotNull Map<String, ? extends Object> r2, int r3);
}
