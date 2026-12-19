package com.tencent.tcr.sdk.api;

import android.annotation.SuppressLint;
import android.content.Context;
import android.opengl.EGLContext;
import android.os.Build;
import android.os.Handler;
import android.os.Process;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.UiThread;
import com.tencent.component.utils.d;
import com.tencent.tcr.sdk.api.view.TcrRenderView;
import com.tencent.tcr.sdk.hide.e;
import com.tencent.tcr.sdk.hide.f;
import com.tencent.tcr.sdk.hide.h;
import com.tencent.tcr.sdk.plugin.impl.TcrSdkPlugin;
import java.text.SimpleDateFormat;

/* JADX INFO: loaded from: classes4.dex */
public class TcrSdk {
    private ClassLoader mDexClassLoader;
    private final e mLogProxyImpl;
    private f mPlugin;
    private volatile State mState;

    /* JADX INFO: renamed from: com.tencent.tcr.sdk.api.TcrSdk$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
    }

    public static final class Holder {

        @SuppressLint({"StaticFieldLeak"})
        private static final TcrSdk INSTANCE = null;

        static {
            INSTANCE = new TcrSdk(null);
        }

        private Holder() {
        }

        public static /* synthetic */ TcrSdk access$100() {
            return INSTANCE;
        }
    }

    public static final enum State extends Enum<State> {
        private static final /* synthetic */ State[] $VALUES = null;
        public static final State INIT = null;
        public static final State INITED = null;
        public static final State INITING = null;

        static {
            State r0 = new State("INIT", 0);
            INIT = r0;
            State r1 = new State("INITING", 1);
            INITING = r1;
            State r3 = new State("INITED", 2);
            INITED = r3;
            $VALUES = new State[]{r0, r1, r3};
        }

        private State(String r1, int r2) {
            super(r1, r2);
        }

        public static State valueOf(String r1) {
            return (State) Enum.valueOf(State.class, r1);
        }

        public static State[] values() {
            return (State[]) $VALUES.clone();
        }
    }

    private TcrSdk() {
        this.mState = State.INIT;
        this.mLogProxyImpl = new e();
    }

    public /* synthetic */ TcrSdk(AnonymousClass1 r1) {
        this();
    }

    public static TcrSdk getInstance() {
        return Holder.access$100();
    }

    public static String getPluginUrl() {
        if (TextUtils.isEmpty("") == false) goto L6;
        return null;
    L6:
        return "https://cg-sdk-1258344699.cos.ap-nanjing.myqcloud.com/tcrsdk/plugins/";
    }

    private void initFailed(@NonNull AsyncCallback<Void> r1, int r2, String r3) {
        r1.onFailure(r2, r3);
        this.mState = State.INIT;
    }

    private void initSuccess(AsyncCallback<Void> r10) {
        d.a("TcrSdk", "init success.");
        com.tencent.tcr.sdk.hide.utils.a.a("com.tencent.tcr.sdk.plugin.impl.TcrSdkPlugin", "init", null, null, null, 1, this.mDexClassLoader);
        this.mState = State.INITED;
        if (r10 == null) goto L6;
        r10.onSuccess(null);
        return;
    }

    @Nullable
    @UiThread
    public TcrRenderView createTcrRenderView(@NonNull Context r9, @NonNull TcrSession r10, @NonNull TcrRenderView.TcrRenderViewType r11) {
        if (this.mState == State.INITED) goto L7;
        d.l("TcrSdk", "createTcrRenderView() failed, TcrSdk is not initialized,mState=+ " + this.mState);
        return null;
    L7:
        return (TcrRenderView) com.tencent.tcr.sdk.hide.utils.a.a("com.tencent.tcr.sdk.plugin.impl.TcrSdkPlugin", "createTcrRenderView", new Class[]{Context.class, TcrSession.class, TcrRenderView.TcrRenderViewType.class}, null, new Object[]{r9, r10, r11}, 1, this.mDexClassLoader);
    }

    public TcrSession createTcrSession(TcrSessionConfig r7) {
        if (this.mState == State.INITED) goto L7;
        d.l("TcrSdk", "createTcrSession() failed, TcrSdk is not initialized, mState= " + this.mState);
        return null;
    L7:
        return (TcrSession) com.tencent.tcr.sdk.hide.utils.a.a("com.tencent.tcr.sdk.plugin.impl.TcrSdkPlugin", "createTcrSession", null, new Object[]{r7, ""}, 1, this.mDexClassLoader);
    }

    @RequiresApi
    public EGLContext getEGLContext() {
        return (EGLContext) com.tencent.tcr.sdk.hide.utils.a.a("com.tencent.tcr.sdk.plugin.impl.TcrSdkPlugin", "getEGLContext", null, null, 1, this.mDexClassLoader);
    }

    public synchronized void init(@NonNull Context r7, String r8, @NonNull AsyncCallback<Void> r9) {
        monitor-enter(this);
    L27:
        th = move-exception;
        throw th;
    L4:
        if (this.mState != State.INITED) goto L8;
        d.l("TcrSdk", "TcrSdk already init");     // Catch: Throwable -> L27
        r9.onSuccess(null);     // Catch: Throwable -> L27
        monitor-exit(this);
        return;
    L8:
        State r0 = this.mState;     // Catch: Throwable -> L27
        State r1 = State.INITING;     // Catch: Throwable -> L27
        if (r0 != r1) goto L13;
        d.l("TcrSdk", "sdk is initializing");     // Catch: Throwable -> L27
        r9.onFailure(103006, "sdk is initializing");     // Catch: Throwable -> L27
        monitor-exit(this);
        return;
    L13:
        this.mState = r1;     // Catch: Throwable -> L27
        if (h.a != null) goto L17;
        if (r7 == null) goto L17;
        h.a = r7.getApplicationContext();     // Catch: Throwable -> L27
    L17:
        e r2 = this.mLogProxyImpl;     // Catch: Throwable -> L27
        r2.getClass();     // Catch: Throwable -> L27
        r2.c = "true".equals(com.tencent.component.utils.h.a("log.tag.tcr.enable-log", null));     // Catch: Throwable -> L27
        r2.b = com.tencent.tcr.sdk.hide.a.a();     // Catch: Throwable -> L27
        String r3 = "3.17.0_" + Process.myPid();     // Catch: Throwable -> L27
        SimpleDateFormat r4 = com.tencent.tcr.sdk.hide.d.h;     // Catch: Throwable -> L27
        com.tencent.tcr.sdk.hide.d r5 = com.tencent.tcr.sdk.hide.d.c.a;     // Catch: Throwable -> L27
        Context r6 = h.a;     // Catch: Throwable -> L27
        r5.getClass();     // Catch: Throwable -> L27
        r5.d = r6.getApplicationContext();     // Catch: Throwable -> L27
        r5.b = "tcrlogs";     // Catch: Throwable -> L27
        r5.a = r3;     // Catch: Throwable -> L27
        r5.g = "tcr.log-level";     // Catch: Throwable -> L27
        com.yy.base.taskexecutor.hook.b r10 = new com.yy.base.taskexecutor.hook.b("LogWriter-Thread", "\u200bcom.tencent.tcr.sdk.api.TcrSdk", "com.tencent.tcr.sdk.api.TcrSdk#init");     // Catch: Throwable -> L27
        com.yy.base.taskexecutor.hook.f.h(r10, "\u200bcom.tencent.tcr.sdk.api.TcrSdk").start();     // Catch: Throwable -> L27
        r5.c = new Handler(r10.getLooper());     // Catch: Throwable -> L27
        d.j(this.mLogProxyImpl);     // Catch: Throwable -> L27
        d.g("TcrSdk", "version=3.17.0, plugin=, time=20231117_1057, git=ea2550f9f, level=4, pkg=" + r7.getApplicationContext().getApplicationInfo().packageName + ", deviceId=" + com.tencent.tcr.sdk.hide.utils.b.a(r7) + ", board=" + com.tencent.component.utils.h.a("ro.board.platform", Build.BOARD) + ", brand=" + Build.BRAND + ", model=" + Build.MODEL + ", memInGb=" + com.tencent.tcr.sdk.hide.utils.b.b(r7));     // Catch: Throwable -> L27
        if (TextUtils.isEmpty(r8) == true) goto L31;
    L25:
        monitor-exit(this);
        return;
    L31:
        Class<TcrSdkPlugin> r11 = TcrSdkPlugin.class;
        int r12 = TcrSdkPlugin.a;     // Catch: ClassNotFoundException -> L21 Throwable -> L27
    L22:
        if (r11 != null) goto L24;
        initFailed(r9, 103001, null);     // Catch: Throwable -> L27
        goto L25
    L24:
        this.mDexClassLoader = getClass().getClassLoader();     // Catch: Throwable -> L27
        initSuccess(r9);     // Catch: Throwable -> L27
        goto L25
    L21:
        d.b("TcrSdk", "init() TcrSdkPlugin ClassNotFound");     // Catch: Throwable -> L27
        r11 = null;
        goto L22
    }

    public void setEGLContext(EGLContext r8) {
        if (r8 != null) goto L5;
        d.l("TcrSdk", "setEGLContext() failed, eglContext should not be null");
        return;
    L5:
        com.tencent.tcr.sdk.hide.utils.a.a("com.tencent.tcr.sdk.plugin.impl.TcrSdkPlugin", "setEGLContext", null, new Object[]{r8}, 1, this.mDexClassLoader);
    }

    public void setLogger(@NonNull TcrLogger r2) {
        this.mLogProxyImpl.a = r2;
    }
}
