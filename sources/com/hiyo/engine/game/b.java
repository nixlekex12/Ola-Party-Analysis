package com.hiyo.engine.game;

import android.app.Activity;
import android.os.Message;
import android.view.View;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata
public final class b implements com.hiyo.gamebase.launcher.a {

    @NotNull
    public static final a e = null;
    private final boolean a;

    @Nullable
    private volatile Boolean b;

    @Nullable
    private com.hiyo.gamebase.launcher.a.b c;

    @Nullable
    private volatile com.hiyo.gamebase.launcher.a d;

    @Metadata
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        e = new a(null);
    }

    public b(boolean r1) {
        this.a = r1;
    }

    private final com.hiyo.gamebase.launcher.a i(EngineType r2, boolean r3) {
        if (this.d != null) goto L20;
        monitor-enter(this);
    L16:
        th = move-exception;
        throw th;
    L6:
        if (this.d == null) goto L21;
    L13:
        Unit r4 = Unit.a;     // Catch: Throwable -> L16
        monitor-exit(this);
        goto L20
    L21:
        com.hiyo.gamebase.launcher.a r5 = com.hiyo.engine.game.a.b(r2, l());     // Catch: ModuleNotInitException -> L9 Throwable -> L16
        r5.f(this.c);     // Catch: ModuleNotInitException -> L9 Throwable -> L16
        Unit r0 = Unit.a;     // Catch: ModuleNotInitException -> L9 Throwable -> L16
        this.d = r5;     // Catch: ModuleNotInitException -> L9 Throwable -> L16
    L9:
        e = move-exception;
        if (r3 == true) goto L13;
        throw e;     // Catch: Throwable -> L16
    L20:
        return this.d;
    }

    private final com.hiyo.gamebase.launcher.a j(boolean r4) {
        if (this.b != null) goto L6;
        com.hiyo.gamebase.log.a.b("HiyoGameLauncher", "find launcher fail, It needs to invoke startRuntime first", null, new Object[0]);
        return null;
    L6:
        if (Intrinsics.c(this.b, Boolean.TRUE) == false) goto L8;
        EngineType r0 = EngineType.UNITY;
    L10:
        return i(r0, r4);
    L8:
        r0 = EngineType.COCOS;
        goto L10
    }

    static /* synthetic */ com.hiyo.gamebase.launcher.a k(b r0, boolean r1, int r2, Object r3) {
        if ((r2 & 1) == 0) goto L6;
        r1 = true;
    L6:
        return r0.j(r1);
    }

    @Override // com.hiyo.gamebase.launcher.a
    public void a(@NotNull String r4, @NotNull Message r5) {
        Intrinsics.checkNotNullParameter(r4, "handleId");
        Intrinsics.checkNotNullParameter(r5, "gameMsg");
        com.hiyo.gamebase.launcher.a r0 = k(this, false, 1, null);
        if (r0 == null) goto L7;
        r0.a(r4, r5);
        return;
    }

    @Override // com.hiyo.gamebase.launcher.a
    @Nullable
    public Object b(@NotNull String r4, @NotNull Message r5) {
        Intrinsics.checkNotNullParameter(r4, "handleId");
        Intrinsics.checkNotNullParameter(r5, "gameMsg");
        com.hiyo.gamebase.launcher.a r0 = k(this, false, 1, null);
        if (r0 != null) goto L6;
        return null;
    L6:
        return r0.b(r4, r5);
    }

    @Override // com.hiyo.gamebase.launcher.a
    public void c(@Nullable Activity r4, @NotNull Map<String, ? extends Object> r5, @Nullable com.hiyo.gamebase.launcher.a.d r6) {
        Intrinsics.checkNotNullParameter(r5, "config");
        if (this.b == null) goto L6;
        com.hiyo.gamebase.log.a.b("HiyoGameLauncher", Intrinsics.o("GameLauncher was initialized, instanceID: ", Integer.valueOf(h())), null, new Object[0]);
        return;
    L6:
        this.b = Boolean.valueOf(Intrinsics.c(r5.get("engineType"), "unityEngine"));
        com.hiyo.gamebase.launcher.a r0 = j(false);     // Catch: ModuleNotInitException -> L12
        if (r0 == null) goto L22;
        r0.c(r4, r5, r6);     // Catch: ModuleNotInitException -> L12
        return;
    L22:
        return;
    L12:
        e = move-exception;
        if (r6 == null) goto L24;
        String r7 = e.getMessage();
        if (r7 != null) goto L18;
        r7 = "";
    L18:
        r6.onStartRuntimeFailure(50, r7);
        return;
    }

    @Override // com.hiyo.gamebase.launcher.a
    public void d(@Nullable Activity r2, @NotNull Map<String, ? extends Object> r3, @Nullable com.hiyo.gamebase.launcher.a.c r4) {
        Intrinsics.checkNotNullParameter(r3, "config");
        com.hiyo.gamebase.launcher.a r0 = j(false);     // Catch: ModuleNotInitException -> L8
        if (r0 == null) goto L18;
        r0.d(r2, r3, r4);     // Catch: ModuleNotInitException -> L8
        return;
    L18:
        return;
    L8:
        e = move-exception;
        if (r4 == null) goto L20;
        String r5 = e.getMessage();
        if (r5 != null) goto L14;
        r5 = "";
    L14:
        r4.onStartGameFailure(50, r5);
        return;
    }

    @Override // com.hiyo.gamebase.launcher.a
    public void e(int r10, long r11, @Nullable byte[] r13, int r14) {
        com.hiyo.gamebase.launcher.a r3 = k(this, false, 1, null);
        if (r3 == null) goto L7;
        r3.e(r10, r11, r13, r14);
        return;
    }

    @Override // com.hiyo.gamebase.launcher.a
    public void evalString(@Nullable String r4) {
        com.hiyo.gamebase.launcher.a r0 = k(this, false, 1, null);
        if (r0 == null) goto L7;
        r0.evalString(r4);
        return;
    }

    @Override // com.hiyo.gamebase.launcher.a
    public synchronized void f(@Nullable com.hiyo.gamebase.launcher.a.b r2) {
        monitor-enter(this);
        this.c = r2;     // Catch: Throwable -> L9
        com.hiyo.gamebase.launcher.a r0 = this.d;     // Catch: Throwable -> L9
        if (r0 == null) goto L7;
        r0.f(r2);     // Catch: Throwable -> L9
    L7:
        monitor-exit(this);
        return;
    L9:
        th = move-exception;
        throw th;
    }

    @Override // com.hiyo.gamebase.launcher.a
    public void g(@Nullable com.hiyo.gamebase.launcher.a.InterfaceC0482a r3) {
        com.hiyo.gamebase.launcher.a r0 = j(false);     // Catch: ModuleNotInitException -> L8
        if (r0 == null) goto L18;
        r0.g(r3);     // Catch: ModuleNotInitException -> L8
        return;
    L18:
        return;
    L8:
        e = move-exception;
        if (r3 == null) goto L20;
        String r1 = e.getMessage();
        if (r1 != null) goto L14;
        r1 = "";
    L14:
        r3.onExitGameFailure(50, r1);
        return;
    }

    @Override // com.hiyo.gamebase.launcher.a
    @Nullable
    public View getGameView() {
        com.hiyo.gamebase.launcher.a r0 = k(this, false, 1, null);
        if (r0 != null) goto L6;
        return null;
    L6:
        return r0.getGameView();
    }

    @Override // com.hiyo.gamebase.launcher.a
    @Nullable
    public View getSurfaceView() {
        com.hiyo.gamebase.launcher.a r0 = k(this, false, 1, null);
        if (r0 != null) goto L6;
        return null;
    L6:
        return r0.getSurfaceView();
    }

    @Override // com.hiyo.gamebase.launcher.a
    public int h() {
        com.hiyo.gamebase.launcher.a r0 = k(this, false, 1, null);
        if (r0 != null) goto L6;
        return -1;
    L6:
        return r0.h();
    }

    public final boolean l() {
        return this.a;
    }

    @Override // com.hiyo.gamebase.launcher.a
    public void notifyDownloadFileFailure(int r4) {
        com.hiyo.gamebase.launcher.a r0 = k(this, false, 1, null);
        if (r0 == null) goto L7;
        r0.notifyDownloadFileFailure(r4);
        return;
    }

    @Override // com.hiyo.gamebase.launcher.a
    public void notifyDownloadFileSuccess(@Nullable String r4, boolean r5, int r6) {
        com.hiyo.gamebase.launcher.a r0 = k(this, false, 1, null);
        if (r0 == null) goto L7;
        r0.notifyDownloadFileSuccess(r4, r5, r6);
        return;
    }

    @Override // com.hiyo.gamebase.launcher.a
    public void notifyHttpConnectionFailure(@Nullable String r4, int r5) {
        com.hiyo.gamebase.launcher.a r0 = k(this, false, 1, null);
        if (r0 == null) goto L7;
        r0.notifyHttpConnectionFailure(r4, r5);
        return;
    }

    @Override // com.hiyo.gamebase.launcher.a
    public void notifyHttpConnectionResponse(int r4, @Nullable String r5, @Nullable byte[] r6, int r7) {
        com.hiyo.gamebase.launcher.a r0 = k(this, false, 1, null);
        if (r0 == null) goto L7;
        r0.notifyHttpConnectionResponse(r4, r5, r6, r7);
        return;
    }

    @Override // com.hiyo.gamebase.launcher.a
    public void notifyNotDownloadFileRequest(int r4) {
        com.hiyo.gamebase.launcher.a r0 = k(this, false, 1, null);
        if (r0 == null) goto L7;
        r0.notifyNotDownloadFileRequest(r4);
        return;
    }

    @Override // com.hiyo.gamebase.launcher.a
    public void notifyReceiveDataFromNetProxy(@NotNull String r4, @NotNull byte[] r5, @NotNull byte[] r6) {
        Intrinsics.checkNotNullParameter(r4, "context");
        Intrinsics.checkNotNullParameter(r5, "header");
        Intrinsics.checkNotNullParameter(r6, "body");
        com.hiyo.gamebase.launcher.a r0 = k(this, false, 1, null);
        if (r0 == null) goto L7;
        r0.notifyReceiveDataFromNetProxy(r4, r5, r6);
        return;
    }

    @Override // com.hiyo.gamebase.launcher.a
    public void notifyWebSocketOnBinaryMessage(@NotNull byte[] r4, int r5) {
        Intrinsics.checkNotNullParameter(r4, CrashHianalyticsData.MESSAGE);
        com.hiyo.gamebase.launcher.a r0 = k(this, false, 1, null);
        if (r0 == null) goto L7;
        r0.notifyWebSocketOnBinaryMessage(r4, r5);
        return;
    }

    @Override // com.hiyo.gamebase.launcher.a
    public void notifyWebSocketOnClose(@Nullable String r4, int r5) {
        com.hiyo.gamebase.launcher.a r0 = k(this, false, 1, null);
        if (r0 == null) goto L7;
        r0.notifyWebSocketOnClose(r4, r5);
        return;
    }

    @Override // com.hiyo.gamebase.launcher.a
    public void notifyWebSocketOnError(@Nullable String r4, int r5) {
        com.hiyo.gamebase.launcher.a r0 = k(this, false, 1, null);
        if (r0 == null) goto L7;
        r0.notifyWebSocketOnError(r4, r5);
        return;
    }

    @Override // com.hiyo.gamebase.launcher.a
    public void notifyWebSocketOnOpen(@Nullable String r4, int r5) {
        com.hiyo.gamebase.launcher.a r0 = k(this, false, 1, null);
        if (r0 == null) goto L7;
        r0.notifyWebSocketOnOpen(r4, r5);
        return;
    }

    @Override // com.hiyo.gamebase.launcher.a
    public void notifyWebSocketOnStringMessage(@NotNull String r4, int r5) {
        Intrinsics.checkNotNullParameter(r4, CrashHianalyticsData.MESSAGE);
        com.hiyo.gamebase.launcher.a r0 = k(this, false, 1, null);
        if (r0 == null) goto L7;
        r0.notifyWebSocketOnStringMessage(r4, r5);
        return;
    }

    @Override // com.hiyo.gamebase.launcher.a
    public void onDestroy() {
        com.hiyo.gamebase.launcher.a r0 = k(this, false, 1, null);
        if (r0 == null) goto L6;
        r0.onDestroy();
    L6:
        this.c = null;
    }

    @Override // com.hiyo.gamebase.launcher.a
    public void onLowMemory() {
        com.hiyo.gamebase.launcher.a r0 = k(this, false, 1, null);
        if (r0 == null) goto L7;
        r0.onLowMemory();
        return;
    }

    @Override // com.hiyo.gamebase.launcher.a
    public void onPause() {
        com.hiyo.gamebase.launcher.a r0 = k(this, false, 1, null);
        if (r0 == null) goto L7;
        r0.onPause();
        return;
    }

    @Override // com.hiyo.gamebase.launcher.a
    public void onResume() {
        com.hiyo.gamebase.launcher.a r0 = k(this, false, 1, null);
        if (r0 == null) goto L7;
        r0.onResume();
        return;
    }

    @Override // com.hiyo.gamebase.launcher.a
    public void sendMessage(@NotNull String r4, @NotNull Map<String, ? extends Object> r5, int r6) {
        Intrinsics.checkNotNullParameter(r4, "action");
        Intrinsics.checkNotNullParameter(r5, "extra");
        com.hiyo.gamebase.launcher.a r0 = k(this, false, 1, null);
        if (r0 == null) goto L7;
        r0.sendMessage(r4, r5, r6);
        return;
    }
}
