package com.platform.riskcontrol.sdk.core;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.ResultReceiver;
import com.platform.riskcontrol.sdk.core.ui.H5Activity;
import java.util.Map;
import java.util.Queue;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
@SuppressLint({"StaticFieldLeak"})
public final class ChallengeHelper extends ResultReceiver {

    @NotNull
    public static final ChallengeHelper INSTANCE = null;
    public static com.platform.riskcontrol.sdk.core.anti.a antiFraud;
    private static Context appContext;

    @NotNull
    private static final Map<String, com.platform.riskcontrol.sdk.core.bean.b> riskMethodMap = null;

    @NotNull
    private static final Queue<String> taskQueue = null;

    static {
        INSTANCE = new ChallengeHelper();
        taskQueue = new ConcurrentLinkedQueue();
        riskMethodMap = new ConcurrentHashMap();
    }

    private ChallengeHelper() {
        super(null);
    }

    public static /* synthetic */ void a(String r0, int r1) {
        m32showVerifyViewWithInfoString$lambda0(r0, r1);
    }

    private final void checkTaskQueue(Context r9) {
        Queue<String> r0 = taskQueue;
        com.platform.riskcontrol.sdk.core.utils.d.b("Risk.ChallengeHelper", Intrinsics.o("checkTaskQueue: taskQueue.size = ", Integer.valueOf(r0.size())));
        String r1 = r0.peek();
        if (r1 != null) goto L5;
        return;
    L5:
        com.platform.riskcontrol.sdk.core.bean.b r2 = riskMethodMap.get(r1);
        if (r2 != null) goto L8;
        return;
    L8:
        com.platform.riskcontrol.sdk.core.bean.a r3 = r2.d;
        String r6 = r3.a;
        String r7 = r3.c;
        String r5 = r2.e;
        Intrinsics.checkNotNullExpressionValue(r5, "infoString");
        Intrinsics.checkNotNullExpressionValue(r6, "methods");
        Intrinsics.checkNotNullExpressionValue(r7, "purpose");
        toVerifyActivity(r9, this, r5, r6, r7);
    }

    @JvmStatic
    public static final void init(@NotNull Context r1, @NotNull com.platform.riskcontrol.sdk.core.anti.a r2) {
        Intrinsics.checkNotNullParameter(r1, "context");
        Intrinsics.checkNotNullParameter(r2, "antiFraud");
        Context r3 = r1.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(r3, "context.applicationContext");
        appContext = r3;
        INSTANCE.setAntiFraud(r2);
    }

    @JvmStatic
    public static final void showVerifyViewWithInfoString(@Nullable String r10, @Nullable d<String> r11) {
        long r0 = System.currentTimeMillis();
        if (r11 != null) goto L6;
        r11 = new a();
    L6:
        if (r10 != null) goto L9;
        r11.a("", -3);
        com.platform.riskcontrol.sdk.core.utils.d.e("Risk.ChallengeHelper", "showVerifyViewWithInfoString failed: infoString is null");
        return;
    L9:
        ChallengeHelper r4 = INSTANCE;
        com.platform.riskcontrol.sdk.core.bean.a r5 = r4.parseChallengeJsonInfo(r10);
        if (r5 != null) goto L13;
        r11.a("", -1);
        com.platform.riskcontrol.sdk.core.utils.d.e("Risk.ChallengeHelper", "showVerifyViewWithInfoString failed: challenge is null");
        return;
    L13:
        String r6 = r5.a();
        Intrinsics.checkNotNullExpressionValue(r6, "challenge.generateKey()");
        com.platform.riskcontrol.sdk.core.bean.b r7 = new com.platform.riskcontrol.sdk.core.bean.b(r0);
        r7.e = r10;
        r7.b = r6;
        r7.d = r5;
        r7.c = r11;
        Map<String, com.platform.riskcontrol.sdk.core.bean.b> r12 = riskMethodMap;
        com.platform.riskcontrol.sdk.core.bean.b r1 = r12.get(r6);
        if (r1 != null) goto L16;
    L20:
        r12.put(r6, r7);
        taskQueue.offer(r6);
        Context r13 = appContext;
        if (r13 == null) goto L24;
        r4.checkTaskQueue(r13);
        return;
    L24:
        Intrinsics.x("appContext");
        throw null;
    L16:
        if ((System.currentTimeMillis() - r1.a) > 60000) goto L20;
        com.platform.riskcontrol.sdk.core.utils.d.e("Risk.ChallengeHelper", "showVerifyViewWithInfoString failed: this methods already challenged!");
        r11.a("", -4);
    }

    /* JADX INFO: renamed from: showVerifyViewWithInfoString$lambda-0, reason: not valid java name */
    private static final void m32showVerifyViewWithInfoString$lambda0(String r2, int r3) {
        com.platform.riskcontrol.sdk.core.utils.d.b("Risk.ChallengeHelper", "onVerifyResult: result = " + r2 + ", code = " + r3);
    }

    private final void toVerifyActivity(Context r2, ResultReceiver r3, String r4, String r5, String r6) {
        String r7 = Intrinsics.o(r5, r6);
        Intent r8 = new Intent(r2, H5Activity.class);
        r8.putExtra(com.platform.riskcontrol.sdk.core.constant.a.a, r3);
        r8.putExtra(com.platform.riskcontrol.sdk.core.constant.a.g, r4);
        r8.putExtra(com.platform.riskcontrol.sdk.core.constant.a.e, r7);
        r8.setFlags(268435456);
        r2.startActivity(r8);
    }

    @NotNull
    public final com.platform.riskcontrol.sdk.core.anti.a getAntiFraud() {
        com.platform.riskcontrol.sdk.core.anti.a r0 = antiFraud;
        if (r0 == null) goto L5;
        return r0;
    L5:
        Intrinsics.x("antiFraud");
        throw null;
    }

    @NotNull
    public final Map<String, com.platform.riskcontrol.sdk.core.bean.b> getRiskMethodMap() {
        return riskMethodMap;
    }

    @Override // android.os.ResultReceiver
    protected void onReceiveResult(int r4, @Nullable Bundle r5) {
        super.onReceiveResult(r4, r5);
        com.platform.riskcontrol.sdk.core.utils.d.b("Risk.ChallengeHelper", Intrinsics.o("onReceiveResult: resultCode = ", Integer.valueOf(r4)));
        String r6 = "";
        if (r5 != null) goto L5;
    L4:
        String r1 = "";
    L8:
        if (r5 == null) goto L14;
        String r2 = r5.getString(com.platform.riskcontrol.sdk.core.constant.a.b);
        if (r2 == null) goto L14;
        r6 = r2;
    L14:
        if (r5 != null) goto L16;
        int r7 = 0;
    L17:
        taskQueue.remove(r1);
        com.platform.riskcontrol.sdk.core.bean.b r3 = riskMethodMap.remove(r1);
        if (r3 != null) goto L20;
    L19:
        Unit r8 = null;
    L24:
        if (r8 != null) goto L26;
        com.platform.riskcontrol.sdk.core.utils.d.e("Risk.ChallengeHelper", "onReceiveResult: riskInfo is null");
    L26:
        Context r9 = appContext;
        if (r9 == null) goto L30;
        checkTaskQueue(r9);
        return;
    L30:
        Intrinsics.x("appContext");
        throw null;
    L20:
        d<String> r10 = r3.c;
        if (r10 == null) goto L19;
        r10.a(r6, r7);
        r8 = Unit.a;
        goto L24
    L16:
        r7 = r5.getInt(com.platform.riskcontrol.sdk.core.constant.a.c);
        goto L17
    L5:
        r1 = r5.getString(com.platform.riskcontrol.sdk.core.constant.a.e);
        if (r1 != null) goto L8;
        goto L8
    }

    @Nullable
    public final com.platform.riskcontrol.sdk.core.bean.a parseChallengeJsonInfo(@NotNull String r8) {
        Intrinsics.checkNotNullParameter(r8, "infoString");
        boolean r4 = true;
        if (r8.length() != 0) goto L6;
        boolean r3 = true;
    L7:
        if (r3 == false) goto L9;
        return null;
    L9:
        JSONObject r5 = new JSONObject(r8);     // Catch: JSONException -> L30
        String r9 = r5.optString("cainfo");     // Catch: JSONException -> L30
        Intrinsics.checkNotNullExpressionValue(r9, "caInfo");     // Catch: JSONException -> L30
        if (r9.length() != 0) goto L12;
        boolean r6 = true;
    L13:
        if (r6 == false) goto L16;
        com.platform.riskcontrol.sdk.core.utils.d.e("Risk.ChallengeHelper", "parseChallengeJsonInfo failed: caInfo is empty");     // Catch: JSONException -> L30
        return null;
    L16:
        com.platform.riskcontrol.sdk.core.bean.a r7 = new com.platform.riskcontrol.sdk.core.bean.a();     // Catch: JSONException -> L30
        String r10 = r5.optString("extjson");     // Catch: JSONException -> L30
        JSONObject r11 = new JSONObject(r9);     // Catch: JSONException -> L30
        r7.a = String.valueOf(r11.optInt("methods"));     // Catch: JSONException -> L30
        String r12 = r11.optString("h5modeval");     // Catch: JSONException -> L30
        r7.b = r12;     // Catch: JSONException -> L30
        Intrinsics.checkNotNullExpressionValue(r12, "challenge.h5modeval");     // Catch: JSONException -> L30
        if (r12.length() != 0) goto L19;
        boolean r13 = true;
    L20:
        if (r13 == false) goto L23;
        com.platform.riskcontrol.sdk.core.utils.d.e("Risk.ChallengeHelper", "parseChallengeJsonInfo failed: h5modeval is empty");     // Catch: JSONException -> L30
        return null;
    L23:
        Intrinsics.checkNotNullExpressionValue(r10, "extJson");     // Catch: JSONException -> L30
        if (r10.length() > 0) goto L27;
        r4 = false;
    L27:
        if (r4 == false) goto L29;
        r7.c = new JSONObject(r10).optString("purpose");     // Catch: JSONException -> L30
    L29:
        return r7;
    L19:
        r13 = false;
        goto L20
    L12:
        r6 = false;
        goto L13
    L6:
        r3 = false;
    L30:
        e = move-exception;
        com.platform.riskcontrol.sdk.core.utils.d.c("Risk.ChallengeHelper", Intrinsics.o("parseChallengeJsonInfo failed: ", e), new Object[0]);
        return null;
    }

    public final void setAntiFraud(@NotNull com.platform.riskcontrol.sdk.core.anti.a r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        antiFraud = r2;
    }
}
