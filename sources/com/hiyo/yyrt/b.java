package com.hiyo.yyrt;

import android.app.Activity;
import android.os.Message;
import android.view.MotionEvent;
import android.view.View;
import com.hiyo.gamebase.GameBaseThreadHandler;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.yy.webgame.runtime.GameLauncher;
import com.yy.webgame.runtime.IGameLauncherCallback;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
public final class b implements com.hiyo.gamebase.launcher.a {
    private final boolean a;

    @NotNull
    private final GameLauncher b;

    @Nullable
    private volatile com.hiyo.gamebase.launcher.a.b c;

    @Metadata
    public static final class a implements IGameLauncherCallback {
        final /* synthetic */ b a;

        a(b r1) {
            this.a = r1;
        }

        @Override // com.yy.webgame.runtime.IGameLauncherCallback
        public void onExitGameError(int r2) {
            com.hiyo.gamebase.launcher.a.b r0 = this.a.k();
            if (r0 == null) goto L7;
            r0.onExitGameError(r2);
            return;
        }

        @Override // com.yy.webgame.runtime.IGameLauncherCallback
        public void onHttpConnectionAbort(int r2) {
            com.hiyo.gamebase.launcher.a.b r0 = this.a.k();
            if (r0 == null) goto L7;
            r0.onHttpConnectionAbort(r2);
            return;
        }

        @Override // com.yy.webgame.runtime.IGameLauncherCallback
        public void onHttpConnectionSend(int r12, @Nullable String r13, @Nullable byte[] r14, @Nullable String r15, int r16, int r17, int r18, int r19) {
            com.hiyo.gamebase.launcher.a.b r2 = this.a.k();
            if (r2 == null) goto L7;
            r2.onHttpConnectionSend(r12, r13, r14, r15, r16, r17, r18, r19);
            return;
        }

        @Override // com.yy.webgame.runtime.IGameLauncherCallback
        public void onNotifyNetProxySendData(@Nullable String r2, @Nullable byte[] r3, @Nullable byte[] r4) {
            com.hiyo.gamebase.launcher.a.b r0 = this.a.k();
            if (r0 == null) goto L7;
            r0.onNotifyNetProxySendData(r2, r3, r4);
            return;
        }

        @Override // com.yy.webgame.runtime.IGameLauncherCallback
        public boolean onPreHandleTouchEvent(@Nullable MotionEvent r2) {
            com.hiyo.gamebase.launcher.a.b r0 = this.a.k();
            if (r0 != null) goto L6;
            return false;
        L6:
            return r0.onPreHandleTouchEvent(r2);
        }

        @Override // com.yy.webgame.runtime.IGameLauncherCallback
        public void onReceiveMessage(@Nullable String r2, @Nullable Map<String, Object> r3, int r4) {
            com.hiyo.gamebase.launcher.a.b r0 = this.a.k();
            if (r0 == null) goto L7;
            r0.onReceiveMessage(r2, r3, r4);
            return;
        }

        @Override // com.yy.webgame.runtime.IGameLauncherCallback
        @Nullable
        public Object onReceiveMessageSync(@Nullable String r2, @Nullable Map<String, Object> r3, int r4) {
            com.hiyo.gamebase.launcher.a.b r0 = this.a.k();
            if (r0 != null) goto L6;
            return null;
        L6:
            return r0.onReceiveMessageSync(r2, r3, r4);
        }

        @Override // com.yy.webgame.runtime.IGameLauncherCallback
        public void onReportException(int r8, @Nullable String r9, @Nullable String r10, @Nullable String r11, @Nullable String r12) {
            com.hiyo.gamebase.launcher.a.b r1 = this.a.k();
            if (r1 == null) goto L7;
            r1.onReportException(r8, r9, r10, r11, r12);
            return;
        }

        @Override // com.yy.webgame.runtime.IGameLauncherCallback
        public void onSetCrashExtensionField(@Nullable String r2) {
            com.hiyo.gamebase.launcher.a.b r0 = this.a.k();
            if (r0 == null) goto L7;
            r0.onSetCrashExtensionField(r2);
            return;
        }

        @Override // com.yy.webgame.runtime.IGameLauncherCallback
        public void onStatisticEvent(@Nullable String r2, @Nullable String r3) {
            com.hiyo.gamebase.launcher.a.b r0 = this.a.k();
            if (r0 == null) goto L7;
            r0.onStatisticEvent(r2, r3);
            return;
        }

        @Override // com.yy.webgame.runtime.IGameLauncherCallback
        public void onTryDownloadFile(@Nullable String r2, int r3) {
            com.hiyo.gamebase.launcher.a.b r0 = this.a.k();
            if (r0 == null) goto L7;
            r0.onTryDownloadFile(r2, r3);
            return;
        }

        @Override // com.yy.webgame.runtime.IGameLauncherCallback
        public void onWebSocketRequestClose(int r2) {
            com.hiyo.gamebase.launcher.a.b r0 = this.a.k();
            if (r0 == null) goto L7;
            r0.onWebSocketRequestClose(r2);
            return;
        }

        @Override // com.yy.webgame.runtime.IGameLauncherCallback
        public void onWebSocketRequestOpen(@Nullable String r2, @Nullable String r3, int r4) {
            com.hiyo.gamebase.launcher.a.b r0 = this.a.k();
            if (r0 == null) goto L7;
            r0.onWebSocketRequestOpen(r2, r3, r4);
            return;
        }

        @Override // com.yy.webgame.runtime.IGameLauncherCallback
        public void onWebSocketRequestSendBinary(@Nullable byte[] r2, int r3) {
            com.hiyo.gamebase.launcher.a.b r0 = this.a.k();
            if (r0 == null) goto L7;
            r0.onWebSocketRequestSendBinary(r2, r3);
            return;
        }

        @Override // com.yy.webgame.runtime.IGameLauncherCallback
        public void onWebSocketRequestSendString(@Nullable String r2, int r3) {
            com.hiyo.gamebase.launcher.a.b r0 = this.a.k();
            if (r0 == null) goto L7;
            r0.onWebSocketRequestSendString(r2, r3);
            return;
        }
    }

    /* JADX INFO: renamed from: com.hiyo.yyrt.b$b, reason: collision with other inner class name */
    @Metadata
    public static final class C0530b implements GameLauncher.IExitGameCallback {
        final /* synthetic */ com.hiyo.gamebase.launcher.a.InterfaceC0482a a;

        C0530b(com.hiyo.gamebase.launcher.a.InterfaceC0482a r1) {
            this.a = r1;
        }

        @Override // com.yy.webgame.runtime.GameLauncher.IExitGameCallback
        public void onExitGameFailure(int r2, @Nullable String r3) {
            com.hiyo.gamebase.launcher.a.InterfaceC0482a r0 = this.a;
            if (r0 == null) goto L7;
            r0.onExitGameFailure(r2, r3);
            return;
        }

        @Override // com.yy.webgame.runtime.GameLauncher.IExitGameCallback
        public void onExitGameSuccess() {
            com.hiyo.gamebase.launcher.a.InterfaceC0482a r0 = this.a;
            if (r0 == null) goto L7;
            r0.onExitGameSuccess();
            return;
        }
    }

    @Metadata
    public static final class c implements GameLauncher.IStartGameCallback {
        final /* synthetic */ com.hiyo.gamebase.launcher.a.c a;

        c(com.hiyo.gamebase.launcher.a.c r1) {
            this.a = r1;
        }

        @Override // com.yy.webgame.runtime.GameLauncher.IStartGameCallback
        public void onGameReady() {
            com.hiyo.gamebase.launcher.a.c r0 = this.a;
            if (r0 == null) goto L7;
            r0.onGameReady();
            return;
        }

        @Override // com.yy.webgame.runtime.GameLauncher.IStartGameCallback
        public void onStartGameFailure(int r2, @Nullable String r3) {
            com.hiyo.gamebase.launcher.a.c r0 = this.a;
            if (r0 == null) goto L7;
            r0.onStartGameFailure(r2, r3);
            return;
        }

        @Override // com.yy.webgame.runtime.GameLauncher.IStartGameCallback
        public void onStartGameSuccess() {
            com.hiyo.gamebase.launcher.a.c r0 = this.a;
            if (r0 == null) goto L7;
            r0.onStartGameSuccess();
            return;
        }
    }

    @Metadata
    public static final class d implements GameLauncher.IStartRuntimeCallback {
        final /* synthetic */ com.hiyo.gamebase.launcher.a.d a;

        d(com.hiyo.gamebase.launcher.a.d r1) {
            this.a = r1;
        }

        @Override // com.yy.webgame.runtime.GameLauncher.IStartRuntimeCallback
        public void onStartRuntimeFailure(int r2, @Nullable String r3) {
            com.hiyo.gamebase.launcher.a.d r0 = this.a;
            if (r0 == null) goto L7;
            r0.onStartRuntimeFailure(r2, r3);
            return;
        }

        @Override // com.yy.webgame.runtime.GameLauncher.IStartRuntimeCallback
        public void onStartRuntimeSuccess() {
            com.hiyo.gamebase.launcher.a.d r0 = this.a;
            if (r0 == null) goto L7;
            r0.onStartRuntimeSuccess();
            return;
        }
    }

    public b(boolean r2) {
        this.a = r2;
        this.b = new GameLauncher();
        GameBaseThreadHandler.a.c(new com.hiyo.yyrt.a(this));
    }

    public static /* synthetic */ void i(b r0) {
        j(r0);
    }

    private static final void j(b r2) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        r2.b.setGameLauncherCallback(new a(r2));
    }

    @Override // com.hiyo.gamebase.launcher.a
    public void a(@NotNull String r2, @NotNull Message r3) {
        Intrinsics.checkNotNullParameter(r2, "handleId");
        Intrinsics.checkNotNullParameter(r3, "gameMsg");
    }

    @Override // com.hiyo.gamebase.launcher.a
    @Nullable
    public Object b(@NotNull String r2, @NotNull Message r3) {
        Intrinsics.checkNotNullParameter(r2, "handleId");
        Intrinsics.checkNotNullParameter(r3, "gameMsg");
        return null;
    }

    @Override // com.hiyo.gamebase.launcher.a
    public void c(@Nullable Activity r3, @NotNull Map<String, ? extends Object> r4, @Nullable com.hiyo.gamebase.launcher.a.d r5) {
        Intrinsics.checkNotNullParameter(r4, "config");
        HashMap r0 = new HashMap(r4);
        r0.put("sepProcess", Boolean.valueOf(this.a));
        this.b.startRuntime(r3, r0, new d(r5));
    }

    @Override // com.hiyo.gamebase.launcher.a
    public void d(@Nullable Activity r3, @NotNull Map<String, ? extends Object> r4, @Nullable com.hiyo.gamebase.launcher.a.c r5) {
        Intrinsics.checkNotNullParameter(r4, "config");
        this.b.startGame(r3, r4, new c(r5));
    }

    @Override // com.hiyo.gamebase.launcher.a
    public void e(int r2, long r3, @Nullable byte[] r5, int r6) {
        this.b.notifyDownloadFileProgress(r2, (int) r3, r5, r6);
    }

    @Override // com.hiyo.gamebase.launcher.a
    public void evalString(@Nullable String r2) {
        this.b.evalString(r2);
    }

    @Override // com.hiyo.gamebase.launcher.a
    public void f(@Nullable com.hiyo.gamebase.launcher.a.b r1) {
        this.c = r1;
    }

    @Override // com.hiyo.gamebase.launcher.a
    public void g(@Nullable com.hiyo.gamebase.launcher.a.InterfaceC0482a r3) {
        this.b.exitGame(new C0530b(r3));
    }

    @Override // com.hiyo.gamebase.launcher.a
    @Nullable
    public View getGameView() {
        return this.b.getGameView();
    }

    @Override // com.hiyo.gamebase.launcher.a
    @Nullable
    public View getSurfaceView() {
        return this.b.getSurfaceView();
    }

    @Override // com.hiyo.gamebase.launcher.a
    public int h() {
        return this.b.getInstanceID();
    }

    @Nullable
    public com.hiyo.gamebase.launcher.a.b k() {
        return this.c;
    }

    @Override // com.hiyo.gamebase.launcher.a
    public void notifyDownloadFileFailure(int r2) {
        this.b.notifyDownloadFileFailure(r2);
    }

    @Override // com.hiyo.gamebase.launcher.a
    public void notifyDownloadFileSuccess(@Nullable String r2, boolean r3, int r4) {
        this.b.notifyDownloadFileSuccess(r2, r3, r4);
    }

    @Override // com.hiyo.gamebase.launcher.a
    public void notifyHttpConnectionFailure(@Nullable String r2, int r3) {
        this.b.notifyHttpConnectionFailure(r2, r3);
    }

    @Override // com.hiyo.gamebase.launcher.a
    public void notifyHttpConnectionResponse(int r2, @Nullable String r3, @Nullable byte[] r4, int r5) {
        this.b.notifyHttpConnectionResponse(r2, r3, r4, r5);
    }

    @Override // com.hiyo.gamebase.launcher.a
    public void notifyNotDownloadFileRequest(int r2) {
        this.b.notifyNotDownloadFileRequest(r2);
    }

    @Override // com.hiyo.gamebase.launcher.a
    public void notifyReceiveDataFromNetProxy(@NotNull String r2, @NotNull byte[] r3, @NotNull byte[] r4) {
        Intrinsics.checkNotNullParameter(r2, "context");
        Intrinsics.checkNotNullParameter(r3, "header");
        Intrinsics.checkNotNullParameter(r4, "body");
        this.b.notifyReceiveDataFromNetProxy(r2, r3, r4);
    }

    @Override // com.hiyo.gamebase.launcher.a
    public void notifyWebSocketOnBinaryMessage(@NotNull byte[] r2, int r3) {
        Intrinsics.checkNotNullParameter(r2, CrashHianalyticsData.MESSAGE);
        this.b.notifyWebSocketOnBinaryMessage(r2, r3);
    }

    @Override // com.hiyo.gamebase.launcher.a
    public void notifyWebSocketOnClose(@Nullable String r2, int r3) {
        this.b.notifyWebSocketOnClose(r2, r3);
    }

    @Override // com.hiyo.gamebase.launcher.a
    public void notifyWebSocketOnError(@Nullable String r2, int r3) {
        this.b.notifyWebSocketOnError(r2, r3);
    }

    @Override // com.hiyo.gamebase.launcher.a
    public void notifyWebSocketOnOpen(@Nullable String r2, int r3) {
        this.b.notifyWebSocketOnOpen(r2, r3);
    }

    @Override // com.hiyo.gamebase.launcher.a
    public void notifyWebSocketOnStringMessage(@NotNull String r2, int r3) {
        Intrinsics.checkNotNullParameter(r2, CrashHianalyticsData.MESSAGE);
        this.b.notifyWebSocketOnStringMessage(r2, r3);
    }

    @Override // com.hiyo.gamebase.launcher.a
    public void onDestroy() {
        this.b.onDestroy();
    }

    @Override // com.hiyo.gamebase.launcher.a
    public void onLowMemory() {
    }

    @Override // com.hiyo.gamebase.launcher.a
    public void onPause() {
        this.b.onPause();
    }

    @Override // com.hiyo.gamebase.launcher.a
    public void onResume() {
        this.b.onResume();
    }

    @Override // com.hiyo.gamebase.launcher.a
    public void sendMessage(@NotNull String r2, @NotNull Map<String, ? extends Object> r3, int r4) {
        Intrinsics.checkNotNullParameter(r2, "action");
        Intrinsics.checkNotNullParameter(r3, "extra");
        this.b.sendMessage(r2, r3, r4);
    }
}
