package com.zing.zalo.devicetrackingsdk;

import android.content.Context;
import android.location.Location;
import android.os.Build;
import android.text.TextUtils;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.zing.zalo.devicetrackingsdk.model.PreloadInfo;
import com.zing.zalo.zalosdk.core.helper.AppInfo;
import com.zing.zalo.zalosdk.core.helper.DeviceHelper;
import com.zing.zalo.zalosdk.core.helper.Utils;
import com.zing.zalo.zalosdk.core.http.HttpClientFactory;
import com.zing.zalo.zalosdk.core.http.HttpClientRequest;
import com.zing.zalo.zalosdk.core.servicemap.ServiceMapManager;
import com.zing.zalo.zalosdk.core.type.FromSourceType;
import com.zing.zalo.zalosdk.core.type.PlatformType;
import java.util.Locale;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes10.dex */
class Api {
    String appId;
    boolean isPreInstalled;
    HttpClientFactory requestFactory;
    String sdkId;
    String viewer;

    static class DeviceIdResponse {
        String deviceId;
        long expireTime;

        DeviceIdResponse(String r1, long r2) {
            this.deviceId = r1;
            this.expireTime = r2;
        }
    }

    static class SDKIdResponse {
        String privateKey;
        String sdkId;

        SDKIdResponse(String r1, String r2) {
            this.sdkId = r1;
            this.privateKey = r2;
        }
    }

    Api() {
        this.requestFactory = new HttpClientFactory();
    }

    Api(HttpClientFactory r1) {
        this.requestFactory = r1;
    }

    DeviceIdResponse getDeviceId(Context r3, String r4) throws JSONException {
        return getDeviceId(r3, r4, System.currentTimeMillis());
    }

    DeviceIdResponse getDeviceId(Context r10, String r11, long r12) throws JSONException {
        JSONObject r0 = prepareDeviceIdData(r10);
        JSONObject r13 = prepareTrackingData(r10, r11, r12);
        if (this.sdkId != null) goto L5;
        this.sdkId = "";
    L5:
        String r14 = Utils.getSignature(new String[]{"pl", "appId", "viewer", "device", RemoteMessageConst.DATA, "ts", "sdkId"}, new String[]{"android", this.appId, this.viewer, r0.toString(), r13.toString(), "" + r12, this.sdkId}, "@#centralize#@");
        HttpClientRequest r2 = this.requestFactory.newRequest(HttpClientRequest.Type.POST, ServiceMapManager.getInstance().urlFor("centralized_http_s", "/id/mobile/android"));
        r2.addParams("pl", "android");
        r2.addParams("appId", this.appId);
        r2.addParams("viewer", this.viewer);
        r2.addParams("device", r0.toString());
        r2.addParams(RemoteMessageConst.DATA, r13.toString());
        r2.addParams("ts", "" + r12);
        r2.addParams("sig", r14);
        r2.addParams("sdkId", this.sdkId);
        JSONObject r15 = r2.getJSON();
        if (r15 != null) goto L8;
        return null;
    L8:
        if (r15.getInt("error") != 0) goto L13;
        JSONObject r16 = r15.getJSONObject(RemoteMessageConst.DATA);
        return new DeviceIdResponse(r16.optString("deviceId"), r16.optLong("expiredTime") + System.currentTimeMillis());
    L13:
        return null;
    }

    SDKIdResponse getSdkId(Context r5) throws JSONException {
        JSONObject r0 = prepareDeviceIdData(r5);
        String r1 = ServiceMapManager.getInstance().urlFor("centralized_http_s", "/sdk/mobile/android");
        HttpClientRequest r2 = this.requestFactory.newRequest(HttpClientRequest.Type.POST, r1);
        r2.addParams("appId", this.appId);
        r2.addParams("sdkv", Utils.getSDKVersion());
        r2.addParams("pl", "android");
        r2.addParams("osv", DeviceHelper.getOSVersion());
        r2.addParams("model", DeviceHelper.getModel());
        r2.addParams("screenSize", DeviceHelper.getScreenSize(r5));
        r2.addParams("device", r0.toString());
        r2.addParams("ref", AppInfo.getReferrer(r5));
        JSONObject r6 = r2.getJSON();
        if (r6 != null) goto L5;
        return null;
    L5:
        if (r6.getInt("error") != 0) goto L10;
        JSONObject r7 = r6.getJSONObject(RemoteMessageConst.DATA);
        return new SDKIdResponse(r7.optString("sdkId"), r7.optString("privateKey"));
    L10:
        return null;
    }

    JSONObject prepareCommonHeaderData(Context r6) {
        JSONObject r1 = new JSONObject();
        r1.put("fs", "" + FromSourceType.SDK.getCode());     // Catch: Exception -> L23
        r1.put("sdkv", "" + Utils.getSDKVersionCode());     // Catch: Exception -> L23
        r1.put("av", AppInfo.getVersionName(r6));     // Catch: Exception -> L23
        r1.put("an", AppInfo.getAppName(r6));     // Catch: Exception -> L23
        r1.put("plf", "" + PlatformType.ANDROID.getCode());     // Catch: Exception -> L23
        r1.put("osv", DeviceHelper.getOSVersion());     // Catch: Exception -> L23
        r1.put("conn", DeviceHelper.getNetworkType(r6));     // Catch: Exception -> L23
        r1.put("mno", DeviceHelper.getMobileNetworkCode(r6));     // Catch: Exception -> L23
        r1.put("mod", DeviceHelper.getModel());     // Catch: Exception -> L23
        r1.put("dId", DeviceHelper.getAdvertiseID(r6));     // Catch: Exception -> L23
    L25:
        return r1;
    L23:
        e = move-exception;
        e.printStackTrace();
        goto L25
    }

    JSONObject prepareDeviceIdData(Context r4) {
        JSONObject r0 = new JSONObject();
        r0.put("dId", DeviceHelper.getAdvertiseID(r4));     // Catch: Exception -> L11
        r0.put("aId", DeviceHelper.getAndroidId(r4));     // Catch: Exception -> L11
        r0.put("ser", DeviceHelper.getSerial());     // Catch: Exception -> L11
        r0.put("mod", DeviceHelper.getModel());     // Catch: Exception -> L11
    L13:
        return r0;
    L11:
        e = move-exception;
        e.printStackTrace();
        goto L13
    }

    public JSONObject prepareExtraInfo(int r5) {
        JSONObject r1 = new JSONObject();
        r1.put("from_source", "" + r5);     // Catch: JSONException -> L7
        r1.put(HiAnalyticsConstant.BI_KEY_SDK_VER, "" + Utils.getSDKVersionCode());     // Catch: JSONException -> L7
    L9:
        return r1;
    L7:
        e = move-exception;
        e.printStackTrace();
        goto L9
    }

    JSONObject prepareTrackingData(Context r4, String r5, long r6) {
        JSONObject r0 = new JSONObject();
        r0.put("pkg", AppInfo.getPackageName(r4));     // Catch: Exception -> L81
        r0.put("pl", "android");     // Catch: Exception -> L81
        r0.put("osv", DeviceHelper.getOSVersion());     // Catch: Exception -> L81
        r0.put("sdkv", Utils.getSDKVersion());     // Catch: Exception -> L81
        r0.put("an", AppInfo.getAppName(r4));     // Catch: Exception -> L81
        r0.put("av", AppInfo.getVersionName(r4));     // Catch: Exception -> L81
        r0.put("dId", DeviceHelper.getAdvertiseID(r4));     // Catch: Exception -> L81
        r0.put("aId", DeviceHelper.getAndroidId(r4));     // Catch: Exception -> L81
        r0.put("ser", DeviceHelper.getSerial());     // Catch: Exception -> L81
        r0.put("mod", DeviceHelper.getModel());     // Catch: Exception -> L81
        r0.put("ss", DeviceHelper.getScreenSize(r4));     // Catch: Exception -> L81
        r0.put("mac", DeviceHelper.getWLANMACAddress(r4));     // Catch: Exception -> L81
        r0.put("conn", DeviceHelper.getConnectionType(r4));     // Catch: Exception -> L81
        r0.put("mno", DeviceHelper.getMobileNetworkCode(r4));     // Catch: Exception -> L81
        if (TextUtils.isEmpty(r5) == true) goto L31;
        r0.put("sId", r5);     // Catch: Exception -> L81
    L31:
        r0.put("adId", DeviceHelper.getAdvertiseID(r4));     // Catch: Exception -> L81
        r0.put("ins_pkg", AppInfo.getInstallerPackageName(r4));     // Catch: Exception -> L81
        if (TextUtils.isEmpty(AppInfo.getReferrer(r4)) == true) goto L38;
        r0.put("ref", AppInfo.getReferrer(r4));     // Catch: Exception -> L81
    L38:
        r0.put("ins_dte", AppInfo.getInstallDate(r4));     // Catch: Exception -> L81
        r0.put("fst_ins_dte", AppInfo.getFirstInstallDate(r4));     // Catch: Exception -> L81
        r0.put("lst_ins_dte", AppInfo.getLastUpdateDate(r4));     // Catch: Exception -> L81
        r0.put("fst_run_dte", AppInfo.getFirstRunDate(r4));     // Catch: Exception -> L81
        r0.put("ts", String.valueOf(r6));     // Catch: Exception -> L81
        r0.put("brd", DeviceHelper.getBrand());     // Catch: Exception -> L81
        r0.put("dev", Build.DEVICE);     // Catch: Exception -> L81
        r0.put("prd", DeviceHelper.getProduct());     // Catch: Exception -> L81
        r0.put("adk_ver", Build.VERSION.SDK_INT);     // Catch: Exception -> L81
        r0.put("mnft", DeviceHelper.getManufacturer());     // Catch: Exception -> L81
        r0.put("dev_type", Build.TYPE);     // Catch: Exception -> L81
        r0.put("avc", AppInfo.getVersionCode(r4));     // Catch: Exception -> L81
        r0.put("was_ins", String.valueOf(this.isPreInstalled));     // Catch: Exception -> L81
        r0.put("lang", Locale.getDefault().toString());     // Catch: Exception -> L81
        r0.put("dpi", r4.getResources().getDisplayMetrics().density);     // Catch: Exception -> L81
        PreloadInfo r7 = DeviceHelper.getPreloadInfo(r4);     // Catch: Exception -> L81
        r0.put("preload", r7.preload);     // Catch: Exception -> L81
        r0.put("preloadDefault", AppInfo.getPreloadChannel(r4));     // Catch: Exception -> L81
        if (r7.isPreloaded() == false) goto L73;
    L74:
        Location r8 = DeviceHelper.getLocation(r4);     // Catch: Exception -> L81
        if (r8 != null) goto L77;
    L83:
        return r0;
    L77:
        r0.put("lat", String.valueOf(r8.getLatitude()));     // Catch: Exception -> L81
        r0.put("lng", String.valueOf(r8.getLongitude()));     // Catch: Exception -> L81
        goto L83
    L73:
        r0.put("preloadFailed", r7.error);     // Catch: Exception -> L81
    L81:
        e = move-exception;
        e.printStackTrace();
        goto L83
    }
}
