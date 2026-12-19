package org.cocos2dx.lib.common.launcher;

import android.app.Activity;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes12.dex */
public class GameRestartHelper {
    private final LauncherEventCallback mEventCallback;
    private final BaseGameLauncher mLauncher;
    private byte restartStage;
    private long startTime;

    public GameRestartHelper(BaseGameLauncher r1, LauncherEventCallback r2) {
        this.mLauncher = r1;
        this.mEventCallback = r2;
    }

    public static /* synthetic */ byte access$002(GameRestartHelper r0, byte r1) {
        r0.restartStage = r1;
        return r1;
    }

    public static /* synthetic */ void access$100(GameRestartHelper r0) {
        r0.doRestartStat();
    }

    public static /* synthetic */ BaseGameLauncher access$200(GameRestartHelper r0) {
        return r0.mLauncher;
    }

    public static /* synthetic */ LauncherEventCallback access$300(GameRestartHelper r0) {
        return r0.mEventCallback;
    }

    private void doRestartStat() {
        JSONObject r0 = new JSONObject();
        r0.put("function_id", "sp_restart");     // Catch: JSONException -> L14
        r0.put("stage", String.valueOf(this.restartStage));     // Catch: JSONException -> L14
        r0.put("launcher_stage", this.mLauncher.mCurrentStage);     // Catch: JSONException -> L14
        r0.put("gid", this.mLauncher.mGameId);     // Catch: JSONException -> L14
        r0.put("use_time", String.valueOf(System.currentTimeMillis() - this.startTime));     // Catch: JSONException -> L14
    L12:
        this.mEventCallback.doReport(r0);
    }

    private void initRestartInterceptor(final Activity r3) {
        BaseGameLauncher r0 = this.mLauncher;
        r0.mGameStageCallbackInterceptor = new AnonymousClass1(this, r3);
    }

    public boolean doRestartLogic(Activity r5) {
        this.startTime = System.currentTimeMillis();
        this.restartStage = 1;
        initRestartInterceptor(r5);
        this.mEventCallback.beforeStartRuntime();
        Map<String, Object> r1 = this.mEventCallback.getStartRuntimeConfig();
        if (r1.isEmpty() == false) goto L6;
        return false;
    L6:
        BaseGameLauncher r2 = this.mLauncher;
        r2.mEngineBridge.onStartRuntime(r5, r1, r2.getLauncherId());
        this.mEventCallback.afterStartRuntime();
        return true;
    }
}
