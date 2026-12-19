package com.yy.hiyo.app.push;

import android.os.Bundle;
import android.os.Message;
import ikxd.msg.PushJumpActionType;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
class b {
    public static /* synthetic */ void a(Message r0) {
        c(r0);
    }

    static boolean b(long r4, JSONObject r6) {
        if (r6.has("action") == false) goto L7;
        int r0 = r6.optInt("action", PushJumpActionType.ActionUnknown.getValue());
        if (PushJumpActionType.ActionAIInvite.getValue() != r0) goto L7;
        int r1 = r6.optInt("delay", 3);
        d(r4, r6.optLong("from_uid"), r1);
        return true;
    L7:
        return false;
    }

    private static /* synthetic */ void c(Message r1) {
        com.yy.framework.core.v.r().n(r1);
    }

    private static void d(long r4, long r6, int r8) {
        final Message r0 = Message.obtain();
        Bundle r1 = new Bundle();
        r1.putBoolean("bundle_ai_push_invation_type", true);
        r1.putInt("bundle_ai_push_invation_delay", r8);
        r1.putLong("target_uid", r4);
        r1.putLong("bundle_ai_push_invation_from_uid", r6);
        r0.setData(r1);
        r0.what = com.yy.framework.core.d.IM_ROOM_SHOW;
        com.yy.base.taskexecutor.u.W(new a(r0));
    }
}
