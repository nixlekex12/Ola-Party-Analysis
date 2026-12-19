package com.yy.pushsvc.receiver;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.google.android.gms.common.GoogleApiAvailabilityLight;
import com.google.firebase.iid.FirebaseInstanceId;
import com.xiaomi.channel.commonutils.android.Region;
import com.xiaomi.mipush.sdk.MiPushClient;
import com.yy.pushsvc.report.YYPushDeviceInfoHttp;
import com.yy.pushsvc.report.YYTokenLoginHttp;
import com.yy.pushsvc.simplify.AppPushInfo;
import com.yy.pushsvc.simplify.TokenStore;
import com.yy.pushsvc.util.NetUtil;
import com.yy.pushsvc.util.PushLog;
import com.yy.pushsvc.util.SystemUtil;
import java.util.concurrent.ExecutorService;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes10.dex */
public class NetworkChangeReceiver extends BroadcastReceiver {
    ExecutorService executorService;

    /* JADX INFO: renamed from: com.yy.pushsvc.receiver.NetworkChangeReceiver$1, reason: invalid class name */
    class AnonymousClass1 implements Runnable {
        final /* synthetic */ NetworkChangeReceiver this$0;
        final /* synthetic */ Context val$context;

        AnonymousClass1(NetworkChangeReceiver r1, Context r2) {
            this.this$0 = r1;
            this.val$context = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
        L28:
            e = move-exception;
            PushLog.inst().log("NetworkChangeReceiver.onReceive, exception:" + e.toString());
            return;
        L4:
            if (NetUtil.isNetworkAvailable(this.val$context) == false) goto L26;
            PushLog.inst().log("NetworkChangeReceiver.onReceive, network changed, network is avaiable");     // Catch: Exception -> L28
            if (TokenStore.getInstance().getFcmToken().equals("") == true) goto L8;
        L12:
            PushLog.inst().log("NetworkChangeReceiver.onReceive network is available try upload DeviceInfo again");     // Catch: Exception -> L28
            YYPushDeviceInfoHttp.getInstance().retryUpload();     // Catch: Exception -> L28
            if (TextUtils.isEmpty(AppPushInfo.getXiaomiID()) == true) goto L24;
            if (TextUtils.isEmpty(AppPushInfo.getXiaomiKey()) == true) goto L24;
            if (SystemUtil.isXiaoMi() == false) goto L24;
            if (SystemUtil.isMiUi() == false) goto L24;
            if (TokenStore.getInstance().getSysToken().equals("") == false) goto L24;
            PushLog.inst().log("NetworkChangeReceiver.onReceive, current xiaomitoken is null, net is connected, call the RegisterXiaomiSdk again");     // Catch: Exception -> L28
            MiPushClient.setRegion(Region.Global);     // Catch: Exception -> L28
            MiPushClient.registerPush(this.val$context, AppPushInfo.getXiaomiID(), AppPushInfo.getXiaomiKey());     // Catch: Exception -> L28
        L24:
            if (TokenStore.getInstance().getTokenID().equals("") == false) goto L32;
            YYTokenLoginHttp.getinstance().registerYYPush(this.val$context);     // Catch: Exception -> L28
            return;
        L32:
            return;
        L8:
            if (GoogleApiAvailabilityLight.getInstance().isGooglePlayServicesAvailable(this.val$context) != 0) goto L10;
        L11:
            FirebaseInstanceId.getInstance().getInstanceId().addOnCompleteListener(new AnonymousClass2(this)).addOnFailureListener(new C26791(this));     // Catch: Exception -> L28
            goto L12
        L10:
            if (GoogleApiAvailabilityLight.getInstance().isGooglePlayServicesAvailable(this.val$context) != 2) goto L12;
        L26:
            PushLog.inst().log("NetworkChangeReceiver.onReceive, network changed, network is disable");     // Catch: Exception -> L28
        }
    }

    public NetworkChangeReceiver() {
        this.executorService = com.yy.base.taskexecutor.hook.a.h("\u200bcom.yy.pushsvc.receiver.NetworkChangeReceiver", "com.yy.pushsvc.receiver.NetworkChangeReceiver#<init>");
    }

    static /* synthetic */ boolean access$000(NetworkChangeReceiver r0, String r1) {
        return r0.isJsonObject(r1);
    }

    private boolean isJsonObject(String r6) {
        JSONObject r2 = new JSONObject(r6);     // Catch: Exception -> L9
        if (r2.has("token") == false) goto L8;
        PushLog.inst().log("NetworkChangeReceiver.isJsonObject getToken from fcm , token:" + r2.getString("token"));     // Catch: Exception -> L9
        return true;
    L8:
        return false;
    L9:
        e = move-exception;
        PushLog.inst().log("NetworkChangeReceiver.isJsonObject exception:" + e);
        return false;
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context r2, Intent r3) {
        this.executorService.execute(new AnonymousClass1(this, r2));
    }
}
