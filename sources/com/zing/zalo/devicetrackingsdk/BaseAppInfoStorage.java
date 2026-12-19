package com.zing.zalo.devicetrackingsdk;

import android.content.Context;
import android.os.Environment;
import android.text.TextUtils;
import com.zing.zalo.devicetrackingsdk.model.DeviceIdInfo;
import com.zing.zalo.devicetrackingsdk.model.SDKIDInfo;
import com.zing.zalo.zalosdk.core.helper.Storage;
import com.zing.zalo.zalosdk.core.log.Log;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes10.dex */
public class BaseAppInfoStorage extends Storage {
    private final String PREF_PRIVATE_KEY;
    private final String PREF_SDK_ID;
    private final String PREF_TRACKING_APP_INSTALL_EXP_TIME;
    private final String PREF_VIEWER;
    private DeviceIdInfo deviceIdInfo;
    private SDKIDInfo sdkIdInfo;

    public BaseAppInfoStorage(Context r1) {
        super(r1);
        this.PREF_VIEWER = "PREFERECE_VIEWER";
        this.PREF_SDK_ID = "PREF_SDK_ID";
        this.PREF_PRIVATE_KEY = "PREF_PRIVATE_KEY";
        this.PREF_TRACKING_APP_INSTALL_EXP_TIME = "PREF_TRACKING_APP_INSTALL_EXP_TIME";
        this.deviceIdInfo = new DeviceIdInfo();
        this.sdkIdInfo = new SDKIDInfo();
    }

    private File prepareFileInExternalStore(String r3, boolean r4) {
        File r0 = new File(Environment.getExternalStorageDirectory().getAbsolutePath() + "/Android/data/com.google.android.zdt.data/" + r3);
        r0.getParentFile().mkdirs();
        if (r4 == true) goto L5;
    L7:
        return r0;
    L5:
        if (r0.exists() == false) goto L7;
        r0.delete();
        goto L7
    }

    private StringBuilder readFileData(File r4) throws IOException {
        FileInputStream r0 = new FileInputStream(r4);
        BufferedReader r1 = new BufferedReader(new InputStreamReader(r0));
        StringBuilder r5 = new StringBuilder(256);
    L3:
        String r2 = r1.readLine();
        if (r2 == null) goto L6;
        r5.append(r2);
        goto L3
    L6:
        r0.close();
        return r5;
    }

    private String readFromFile(Context r4, String r5) {
    L9:
        e = move-exception;
        Log.e(e);
    L20:
        return readFileData(new File(r4.getNoBackupFilesDir(), r5)).toString();
    L15:
        Log.v("ZDK", "file %s not found in internal storage", new Object[]{r5});
    L16:
        Log.v("can't read file " + r5);
        return null;
    L13:
        e = move-exception;
        Log.e(e);
        goto L16
    L4:
        if (isExternalStorageReadable() == false) goto L20;
        File r1 = prepareFileInExternalStore(r5, false);     // Catch: Exception -> L9
        if (r1.exists() == false) goto L20;
        return readFileData(r1).toString();
    }

    private void writeFileData(String r2, File r3) throws IOException {
        FileOutputStream r0 = new FileOutputStream(r3);
        OutputStreamWriter r4 = new OutputStreamWriter(r0);
        r4.write(r2);
        r4.close();
        r0.flush();
        r0.close();
    }

    private void writeToFile(Context r2, String r3, String r4) {
    L6:
        e = move-exception;
        Log.e(e);
    L13:
        writeFileData(r3, new File(r2.getNoBackupFilesDir(), r4));     // Catch: Exception -> L10
        return;
    L10:
        e = move-exception;
        Log.e(e);
        Log.v("can't write file " + r4);
        return;
    L3:
        if (isExternalStorageWritable() == false) goto L13;
        File r0 = prepareFileInExternalStore(r4, true);     // Catch: Exception -> L6
        r0.createNewFile();     // Catch: Exception -> L6
        writeFileData(r3, r0);     // Catch: Exception -> L6
    }

    public String getDeviceId() {
        return this.deviceIdInfo.getDeviceId();
    }

    public long getDeviceIdExpiredTime() {
        return this.deviceIdInfo.getDeviceIdExpiredTime();
    }

    public String getPrivateKey() {
        return this.sdkIdInfo.getPrivateKey();
    }

    public String getSDKId() {
        return this.sdkIdInfo.getSdkId();
    }

    public long getTrackingAppInstallExpireTime() {
        return getLong("PREF_TRACKING_APP_INSTALL_EXP_TIME");
    }

    public String getViewer() {
        return getString("PREFERECE_VIEWER");
    }

    public boolean isExternalStorageReadable() {
        if (ZPermissionManager.isPermissionGranted(this.context, "android.permission.WRITE_EXTERNAL_STORAGE") == true) goto L5;
        return false;
    L5:
        String r0 = Environment.getExternalStorageState();
        if ("mounted".equals(r0) == false) goto L8;
        return true;
    L8:
        if ("mounted_ro".equals(r0) == true) goto L13;
        return false;
    L13:
        return true;
    }

    public boolean isExternalStorageWritable() {
        if (ZPermissionManager.isPermissionGranted(this.context, "android.permission.WRITE_EXTERNAL_STORAGE") == true) goto L6;
        return false;
    L6:
        if ("mounted".equals(Environment.getExternalStorageState()) == false) goto L9;
        return true;
    L9:
        return false;
    }

    public boolean ispreInstalled() {
        if (isExternalStorageReadable() == false) goto L10;
        File r1 = prepareFileInExternalStore(this.context.getPackageName(), false);     // Catch: Exception -> L11
        if (r1.exists() == false) goto L9;
        return true;
    L9:
        r1.createNewFile();     // Catch: Exception -> L11
    L10:
        return false;
    }

    public void loadDeviceId() {
        String r0 = readFromFile(this.context, "ddinfo2");
        if (TextUtils.isEmpty(r0) == false) goto L8;
    L5:
        Log.v("Loaded device info: " + this.deviceIdInfo.toString());
        return;
    L8:
        JSONObject r1 = new JSONObject(r0);     // Catch: JSONException -> L7
        this.deviceIdInfo.setDeviceId(r1.optString("deviceId"));     // Catch: JSONException -> L7
        this.deviceIdInfo.setDeviceIdExpiredTime(r1.optLong("expiredTime"));     // Catch: JSONException -> L7
        goto L5
    }

    public void loadSDKId() {
        if (this.sdkIdInfo != null) goto L5;
        this.sdkIdInfo = new SDKIDInfo();
    L5:
        this.sdkIdInfo.setSdkId(this.localPref.getString("PREF_SDK_ID", ""));
        this.sdkIdInfo.setPrivateKey(this.localPref.getString("PREF_PRIVATE_KEY", ""));
        Log.v("Loaded sdk info: " + this.sdkIdInfo.toString());
    }

    public void setDeviceId(String r4, long r5) {
        this.deviceIdInfo.setDeviceId(r4);
        this.deviceIdInfo.setDeviceIdExpiredTime(r5);
        writeToFile(this.context, "{\"deviceId\":\"" + r4 + "\",\"expiredTime\":\"" + r5 + "\"}", "ddinfo2");
        StringBuilder r6 = new StringBuilder();
        r6.append("write device info: ");
        r6.append(this.deviceIdInfo.toString());
        Log.v(r6.toString());
    }

    public void setSDKId(String r2, String r3) {
        setString("PREF_SDK_ID", r2);
        setString("PREF_PRIVATE_KEY", r3);
        loadSDKId();
        Log.v("write sdkid info: " + this.sdkIdInfo.toString());
    }

    public void setTrackingAppInstallExpireTime(long r2) {
        setLong("PREF_TRACKING_APP_INSTALL_EXP_TIME", r2);
    }
}
