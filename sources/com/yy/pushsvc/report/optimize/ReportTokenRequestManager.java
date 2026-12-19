package com.yy.pushsvc.report.optimize;

import android.content.SharedPreferences;
import androidx.annotation.NonNull;
import com.yy.hiidostatis.inner.util.hdid.f;
import com.yy.pushsvc.YYPush;
import com.yy.pushsvc.simplify.AppPushInfo;
import com.yy.pushsvc.util.PushLog;
import com.yy.pushsvc.util.StringUtil;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes10.dex */
public class ReportTokenRequestManager {
    private final AtomicBoolean hasInitTokens;
    private String mLastHdid;
    private SharedPreferences sharedPreferences;
    private final Map<String, TokenInfo> tokens;

    private static class Holder {
        private static final ReportTokenRequestManager sInstance = null;

        static {
            sInstance = new ReportTokenRequestManager();
        }

        private Holder() {
        }

        static /* synthetic */ ReportTokenRequestManager access$000() {
            return sInstance;
        }
    }

    public ReportTokenRequestManager() {
        this.hasInitTokens = new AtomicBoolean(false);
        this.tokens = new ConcurrentHashMap();
        this.mLastHdid = "";
    }

    private static Map<String, TokenInfo> fromJson(String r10) {
        HashMap r2 = new HashMap();
        if (StringUtil.isNullOrEmpty(r10) == false) goto L12;
    L11:
        return r2;
    L12:
        JSONArray r3 = new JSONArray(r10);     // Catch: Exception -> L9
        int r4 = 0;
    L6:
        if (r4 >= r3.length()) goto L11;
        JSONObject r5 = (JSONObject) r3.get(r4);     // Catch: Exception -> L9
        TokenInfo r6 = new TokenInfo();     // Catch: Exception -> L9
        r6.setType(r5.optString("type", ""));     // Catch: Exception -> L9
        r6.setToken(r5.optString("token", ""));     // Catch: Exception -> L9
        r6.setHasUploaded(r5.optBoolean("hasUploaded", false));     // Catch: Exception -> L9
        r6.setTimeMills(r5.optLong("timeMills", 0));     // Catch: Exception -> L9
        r2.put(r5.optString("type", ""), r6);     // Catch: Exception -> L9
        r4 = r4 + 1;
    L9:
        e = move-exception;
        e.printStackTrace();
        goto L11
    }

    public static ReportTokenRequestManager getInstance() {
        return Holder.access$000();
    }

    private boolean hasTokenExpired() {
        String r0 = f.d(YYPush.getInstance().getContext());
        if (this.mLastHdid.equals(r0) == true) goto L6;
        saveHdid(r0);
        return true;
    L6:
        long r1 = AppPushInfo.getThirdTokenReportOption().getReportInterval();
        Iterator<Map.Entry<String, TokenInfo>> r3 = this.tokens.entrySet().iterator();
    L8:
        if (r3.hasNext() == false) goto L12;
        if (System.currentTimeMillis() <= (r3.next().getValue().getTimeMills() + r1)) goto L8;
        return true;
    L12:
        return false;
    }

    private void saveHdid(String r3) {
        SharedPreferences r0 = this.sharedPreferences;
        if (r0 != null) goto L5;
        return;
    L5:
        SharedPreferences.Editor r1 = r0.edit();
        r1.putString("hdid", r3);
        r1.apply();
        this.mLastHdid = r3;
        PushLog.inst().log("ReportTokenRequestManager, [save hdid]");
    }

    private void saveTokens(Map<String, TokenInfo> r3) {
        SharedPreferences r0 = this.sharedPreferences;
        if (r0 != null) goto L5;
        return;
    L5:
        SharedPreferences.Editor r1 = r0.edit();
        r1.putString("token", toJson(r3));
        r1.apply();
        PushLog.inst().log("ReportTokenRequestManager, [save token]");
    }

    private String toJson(Map<String, TokenInfo> r8) {
        JSONArray r1 = new JSONArray();     // Catch: Exception -> L9
        Iterator<TokenInfo> r9 = r8.values().iterator();     // Catch: Exception -> L9
    L5:
        if (r9.hasNext() == false) goto L7;
        TokenInfo r2 = r9.next();     // Catch: Exception -> L9
        JSONObject r3 = new JSONObject();     // Catch: Exception -> L9
        r3.putOpt("type", r2.getType() + "");     // Catch: Exception -> L9
        r3.put("token", r2.getToken() + "");     // Catch: Exception -> L9
        r3.put("hasUploaded", r2.isHasUploaded());     // Catch: Exception -> L9
        r3.put("timeMills", r2.getTimeMills());     // Catch: Exception -> L9
        r1.put(r3);     // Catch: Exception -> L9
        goto L5
    L7:
        return r1.toString();
    L9:
        e = move-exception;
        e.printStackTrace();
        return "";
    }

    public void addToken(@NonNull String r8, @NonNull String r9) {
        boolean r1 = true;
        if (this.tokens.containsKey(r8) == false) goto L10;
        TokenInfo r0 = this.tokens.get(r8);     // Catch: Throwable -> L14
        String r4 = r0.getToken();     // Catch: Throwable -> L14
        if (r9.equals(r4) == true) goto L9;
        r0.setToken(r9);     // Catch: Throwable -> L14
        r0.setTimeMills(System.currentTimeMillis());     // Catch: Throwable -> L14
        r0.setHasUploaded(false);     // Catch: Throwable -> L14
        this.tokens.put(r8, r0);     // Catch: Throwable -> L14
        PushLog r2 = PushLog.inst();     // Catch: Throwable -> L14
        StringBuilder r3 = new StringBuilder();     // Catch: Throwable -> L14
        r3.append("ReportTokenRequestManager, change token:");     // Catch: Throwable -> L14
        r3.append(r8);     // Catch: Throwable -> L14
        r3.append(",");     // Catch: Throwable -> L14
        r3.append(r9);     // Catch: Throwable -> L14
        r3.append(",");     // Catch: Throwable -> L14
        r3.append(r4);     // Catch: Throwable -> L14
    L8:
        r2.log(r3.toString());     // Catch: Throwable -> L14
    L11:
        if (r1 == false) goto L17;
        PushLog.inst().log("ReportTokenRequestManager, save tokens:" + this.tokens.size());     // Catch: Throwable -> L14
        saveTokens(this.tokens);     // Catch: Throwable -> L14
        return;
    L17:
        return;
    L9:
        r1 = false;
        goto L11
    L10:
        TokenInfo r5 = new TokenInfo();     // Catch: Throwable -> L14
        r5.setToken(r9);     // Catch: Throwable -> L14
        r5.setType(r8);     // Catch: Throwable -> L14
        r5.setTimeMills(System.currentTimeMillis());     // Catch: Throwable -> L14
        r5.setHasUploaded(false);     // Catch: Throwable -> L14
        this.tokens.put(r8, r5);     // Catch: Throwable -> L14
        r2 = PushLog.inst();     // Catch: Throwable -> L14
        r3 = new StringBuilder();     // Catch: Throwable -> L14
        r3.append("ReportTokenRequestManager, new token:");     // Catch: Throwable -> L14
        r3.append(r8);     // Catch: Throwable -> L14
        r3.append(",");     // Catch: Throwable -> L14
        r3.append(r9);     // Catch: Throwable -> L14
    }

    public void checkTokenExpired() {
        if (hasTokenExpired() == false) goto L9;
        PushLog.inst().log("ReportTokenRequestManager, checkTokenExpired,true");     // Catch: Throwable -> L11
        Iterator<Map.Entry<String, TokenInfo>> r0 = this.tokens.entrySet().iterator();     // Catch: Throwable -> L11
    L6:
        if (r0.hasNext() == false) goto L8;
        Map.Entry<String, TokenInfo> r1 = r0.next();     // Catch: Throwable -> L11
        r1.getValue().setHasUploaded(false);     // Catch: Throwable -> L11
        r1.getValue().setTimeMills(System.currentTimeMillis());     // Catch: Throwable -> L11
        goto L6
    L8:
        saveTokens(this.tokens);     // Catch: Throwable -> L11
        return;
    L9:
        PushLog.inst().log("ReportTokenRequestManager, checkTokenExpired,false");     // Catch: Throwable -> L11
        return;
    }

    public Map<String, TokenInfo> getTokens() {
        return this.tokens;
    }

    public void init() {
        if (YYPush.getInstance().getContext() != null) goto L7;
        return;
    L7:
        if (this.hasInitTokens.get() == true) goto L12;
        SharedPreferences r2 = YYPush.getInstance().getContext().getSharedPreferences("third_token", 0);     // Catch: Throwable -> L14
        this.sharedPreferences = r2;     // Catch: Throwable -> L14
        if (AppPushInfo.isTestEnv() == r2.getBoolean("testenv", false)) goto L11;
        this.sharedPreferences.edit().clear().apply();     // Catch: Throwable -> L14
        this.sharedPreferences.edit().putBoolean("testenv", AppPushInfo.isTestEnv()).apply();     // Catch: Throwable -> L14
    L11:
        this.tokens.putAll(fromJson(this.sharedPreferences.getString("token", "")));     // Catch: Throwable -> L14
        PushLog.inst().log("ReportTokenRequestManager, read tokens:" + this.tokens.size());     // Catch: Throwable -> L14
        this.mLastHdid = this.sharedPreferences.getString("hdid", "");     // Catch: Throwable -> L14
        this.hasInitTokens.set(true);     // Catch: Throwable -> L14
    L12:
        ThreadQueueManager.getInstance().init();     // Catch: Throwable -> L14
        return;
    }

    public void setTokenState(String r2, Boolean r3) {
        TokenInfo r4 = this.tokens.get(r2);     // Catch: Throwable -> L6
        if (r4 == null) goto L9;
        r4.setHasUploaded(r3.booleanValue());     // Catch: Throwable -> L6
        saveTokens(this.tokens);     // Catch: Throwable -> L6
        return;
    L9:
        return;
    }

    public void updateAllTokenState(Boolean r4) {
        Iterator<Map.Entry<String, TokenInfo>> r0 = this.tokens.entrySet().iterator();     // Catch: Throwable -> L8
    L4:
        if (r0.hasNext() == false) goto L6;
        r0.next().getValue().setHasUploaded(r4.booleanValue());     // Catch: Throwable -> L8
        goto L4
    L6:
        saveTokens(this.tokens);     // Catch: Throwable -> L8
        return;
    }
}
