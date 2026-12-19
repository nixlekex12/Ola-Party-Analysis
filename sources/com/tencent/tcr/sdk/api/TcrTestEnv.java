package com.tencent.tcr.sdk.api;

import android.content.Context;
import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import android.util.Log;
import androidx.annotation.NonNull;
import com.android.volley.RequestQueue;
import com.android.volley.VolleyError;
import com.android.volley.c;
import com.android.volley.i;
import com.android.volley.toolbox.j;
import com.android.volley.toolbox.p;
import com.google.gson.annotations.SerializedName;
import com.google.gson.e;
import java.util.UUID;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class TcrTestEnv {
    private boolean mInit;
    private RequestQueue mQueue;
    private String mUserID;

    public static final class Holder {
        private static final TcrTestEnv sINSTANCE = null;

        static {
            sINSTANCE = new TcrTestEnv(null);
        }

        private Holder() {
        }

        public static /* synthetic */ TcrTestEnv access$100() {
            return sINSTANCE;
        }
    }

    public static class RequestParam {

        @SerializedName("ExperienceCode")
        public final String experienceCode;

        @SerializedName("RequestId")
        public final String requestId;

        @SerializedName("UserId")
        public final String userId;

        public RequestParam(String r2, String r3) {
            this.requestId = UUID.randomUUID().toString();
            this.userId = r2;
            this.experienceCode = r3;
        }
    }

    public static class ServerResponse {

        @SerializedName("Code")
        public int code;

        @SerializedName("Message")
        public String message;

        @SerializedName("ServerSession")
        public String serverSession;

        private ServerResponse() {
        }

        public String toString() {
            return "ServerResponse{code=" + this.code + ", message='" + this.message + "', serverSession='" + this.serverSession + "'}";
        }
    }

    public static class StartParam extends RequestParam {

        @SerializedName("ClientSession")
        public final String clientSession;

        public StartParam(String r1, String r2, String r3) {
            super(r1, r2);
            this.clientSession = r3;
        }
    }

    private TcrTestEnv() {
        this.mInit = false;
    }

    public /* synthetic */ TcrTestEnv(AnonymousClass1 r1) {
        this();
    }

    public static /* synthetic */ void a(i.b r0, i.a r1, JSONObject r2) {
        lambda$startSession$0(r0, r1, r2);
    }

    public static /* synthetic */ void b(i.a r0, VolleyError r1) {
        lambda$startSession$1(r0, r1);
    }

    private static j createRequest(String r7, RequestParam r8, i.b<JSONObject> r9, i.a r10) {
        JSONObject r0 = new JSONObject(new e().u(r8));     // Catch: JSONException -> L4
    L6:
        j r11 = new j(1, r7, r0, r9, r10);
        r11.setRetryPolicy(new c(12500, 0, 1.0f));
        return r11;
    L4:
        e = move-exception;
        Log.e("CloudRenderTestEnv", "createRequest() e=" + e.getMessage());
        r0 = null;
        goto L6
    }

    private static String getIdentity(Context r2) {
        SharedPreferences r3 = PreferenceManager.getDefaultSharedPreferences(r2);
        String r1 = r3.getString("identity", null);
        if (r1 != null) goto L6;
        String r4 = UUID.randomUUID().toString();
        SharedPreferences.Editor r5 = r3.edit();
        r5.putString("identity", r4);
        r5.apply();
        return r4;
    L6:
        return r1;
    }

    public static TcrTestEnv getInstance() {
        return Holder.access$100();
    }

    private void init(Context r2) {
        this.mQueue = p.a(r2);
        this.mUserID = getIdentity(r2);
    }

    private static /* synthetic */ void lambda$startSession$0(i.b r3, i.a r4, JSONObject r5) {
        Log.i("CloudRenderTestEnv", "onResponse() response=" + r5);
        ServerResponse r0 = (ServerResponse) new e().l(r5.toString(), ServerResponse.class);
        if (r0.code != 0) goto L5;
        r3.onResponse(r0.serverSession);
        return;
    L5:
        r4.onErrorResponse(new VolleyError(r5.toString()));
    }

    private static /* synthetic */ void lambda$startSession$1(i.a r2, VolleyError r3) {
        Log.e("CloudRenderTestEnv", "onErrorResponse() error=" + r3);
        r2.onErrorResponse(r3);
    }

    public void startSession(@NonNull Context r2, @NonNull String r3, @NonNull String r4, @NonNull final i.b<String> r5, @NonNull final i.a r6) {
        if (this.mInit == true) goto L5;
        this.mInit = true;
        init(r2);
    L5:
        Log.i("CloudRenderTestEnv", "startSession() experienceCode=" + r3);
        this.mQueue.a(createRequest("https://code.cloud-gaming.myqcloud.com/CreateExperienceSession", new StartParam(this.mUserID, r3, r4), new a(r5, r6), new b(r6)));
    }

    public void stopSession(@NonNull String r4) {
        if (this.mInit == true) goto L6;
        Log.w("CloudRenderTestEnv", "stopSession() mInit=false");
        return;
    L6:
        j r5 = createRequest("https://code.cloud-gaming.myqcloud.com/StopExperienceSession", new RequestParam(this.mUserID, r4), new AnonymousClass1(this), new AnonymousClass2(this));
        this.mQueue.a(r5);
    }
}
