package com.yy.hiyo.module.webbussiness.ui;

import android.os.Bundle;
import android.os.Message;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.base.utils.p1;
import com.yy.webservice.client.IWebBusinessHandler;
import com.yy.webservice.event.IJsEventCallback;
import com.yy.webservice.event.JsEvent;
import com.yy.webservice.event.JsMethod;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public final class z implements JsEvent {

    @NotNull
    public static final a a = null;
    private static final int b = 0;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        a = new a(null);
        b = 1;
    }

    public z() {
    }

    @Override // com.yy.webservice.event.JsEvent
    public void jsCall(@NotNull IWebBusinessHandler r5, @NotNull String r6, @Nullable IJsEventCallback r7) {
        Intrinsics.checkNotNullParameter(r5, "webHandler");
        Intrinsics.checkNotNullParameter(r6, RemoteMessageConst.MessageBody.PARAM);
        int r8 = -1;
        String r0 = "";
        long r1 = 0;
        if (p1.G(r6) == true) goto L15;
    L9:
        Message r9 = Message.obtain();
        r9.what = com.yy.framework.core.d.IM_ROOM_SHOW;
        Bundle r10 = new Bundle();
        r10.putLong("target_uid", r1);
        r10.putString("im_game_id", r0);
        if (r8 != b) goto L12;
        r10.putBoolean("im_room_invation", true);
    L12:
        r9.setData(r10);
        com.yy.framework.core.v.r().n(r9);
        return;
    L15:
        JSONObject r11 = com.yy.base.utils.json.a.f(r6);     // Catch: Exception -> L14
        r8 = r11.optInt("type");     // Catch: Exception -> L14
        String r12 = r11.optString("gid");     // Catch: Exception -> L14
        Intrinsics.checkNotNullExpressionValue(r12, "jsonObject.optString(\"gid\")");     // Catch: Exception -> L14
        r1 = r11.optLong("targetUid");     // Catch: Exception -> L7
        r0 = r12;
    L7:
        r0 = r12;
    L8:
        com.yy.base.logger.m.d(com.yy.appbase.extensions.b.a(this), "parse json error", new Object[0]);
        goto L9
    }

    @Override // com.yy.webservice.event.JsEvent
    @NotNull
    public JsMethod method() {
        JsMethod r0 = com.yy.appbase.web.j.x;
        Intrinsics.checkNotNullExpressionValue(r0, "openMessagePage");
        return r0;
    }
}
