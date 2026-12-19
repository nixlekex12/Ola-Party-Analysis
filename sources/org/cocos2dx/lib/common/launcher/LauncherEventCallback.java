package org.cocos2dx.lib.common.launcher;

import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes12.dex */
public interface LauncherEventCallback {
    void afterStartGame();

    void afterStartRuntime();

    void beforeStartGame();

    void beforeStartRuntime();

    void doReport(JSONObject r1);

    Map<String, Object> getStartGameConfig();

    Map<String, Object> getStartRuntimeConfig();
}
