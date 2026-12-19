package com.yy.pushsvc.undisturb;

import com.yy.pushsvc.IAcquireAppState;
import com.yy.pushsvc.YYPush;
import com.yy.pushsvc.util.PushLog;
import java.util.HashMap;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes10.dex */
public class UndisturbManager {
    private static UndisturbEntity entity;

    public UndisturbManager() {
    }

    public static boolean isUndisturb(JSONObject r4) {
        int r5 = r4.optInt("push_source");     // Catch: Throwable -> L17
        IAcquireAppState r1 = YYPush.getInstance().getAcquireAppState();     // Catch: Throwable -> L17
        if (entity != null) goto L7;
        entity = r1.getUndisturbEntity();     // Catch: Throwable -> L17
    L7:
        if (entity == null) goto L22;
        PushLog.inst().log("UndisturbManager,UndisturbEntity = " + entity);     // Catch: Throwable -> L17
        UndisturbEntity r2 = entity;     // Catch: Throwable -> L17
        if (r2.unDisturbOn == true) goto L23;
        HashMap<Integer, Boolean> r3 = r2.pushSourceOn;     // Catch: Throwable -> L17
        if (r3 != null) goto L14;
        return false;
    L14:
        if (r3.containsKey(Integer.valueOf(r5)) == false) goto L25;
        return r3.get(Integer.valueOf(r5)).booleanValue();
    L25:
        return false;
    L23:
        return true;
    L22:
        return false;
    L17:
        th = move-exception;
        PushLog.inst().log("UndisturbManager,isUndisturb,erro = " + th);
        return false;
    }
}
