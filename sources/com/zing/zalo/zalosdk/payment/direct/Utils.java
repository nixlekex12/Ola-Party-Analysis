package com.zing.zalo.zalosdk.payment.direct;

import android.content.Context;
import com.zing.zalo.zalosdk.core.log.Log;
import com.zing.zalo.zalosdk.core.type.FromSourceType;
import com.zing.zalo.zalosdk.core.type.LangType;
import com.zing.zalo.zalosdk.oauth.ZaloSDK;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.Iterator;
import java.util.Locale;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes10.dex */
public class Utils {
    private static LangType language;

    static {
    }

    public Utils() {
    }

    public static String getExtInfo(JSONObject r1) throws UnsupportedEncodingException, JSONException {
        return getExtInfo(r1, true);
    }

    public static String getExtInfo(JSONObject r4, boolean r5) throws UnsupportedEncodingException, JSONException {
        JSONObject r0 = ZaloSDK.Instance.getBaseAppInfo().prepareExtraInfo(FromSourceType.SDK.getCode());
        if (r4 != null) goto L5;
        String r6 = r0.toString();
    L10:
        if (r5 == true) goto L12;
        return r6;
    L12:
        return URLEncoder.encode(r6, "UTF-8");
    L5:
        Iterator<String> r1 = r0.keys();
    L7:
        if (r1.hasNext() == false) goto L9;
        String r2 = r1.next();
        r4.put(r2, r0.get(r2));
        goto L7
    L9:
        r6 = r4.toString();
        goto L10
    }

    public static String getLanguage(Context r1) {
        if (language == null) goto L15;
        Log.i("debuglog", "AAAA----current.getLanguage() : " + language);
        if (language != LangType.MY) goto L9;
        return "my";
    L9:
        if (language == LangType.VN) goto L12;
        return "en";
    L12:
        return "vi";
    L15:
        return Locale.getDefault().getLanguage();
    }

    public static void setLanguage(Context r0, LangType r1) {
        language = r1;
    }

    public static void showAlertDialog(Context r1, String r2, PaymentAlertDialog.OnOkListener r3) {
        new PaymentAlertDialog(r1, r3).showAlert(r2);
    }

    public static void showAlertDialog(Context r1, String r2, String r3, PaymentAlertDialog.OnOkListener r4, PaymentAlertDialog.OnCancelListener r5) {
        PaymentAlertDialog r0 = new PaymentAlertDialog(r1, r4, r5);
        r0.setOkButtonTitle(r3);
        r0.showAlert(r2);
    }
}
