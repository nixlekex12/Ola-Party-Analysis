package com.yy.webservice.event;

import android.text.TextUtils;
import com.yy.base.utils.json.a;
import com.yy.base.utils.p1;

/* JADX INFO: loaded from: classes10.dex */
public class JsEventUtils {
    public JsEventUtils() {
    }

    public static String formatLoadJs(String r5, String r6, String r7) {
        if (isJsonString(r7) == false) goto L7;
        return p1.p("javascript:try{callWebviewMethod('%s', '%s', %s)}catch(e){if(console)console.log(e)}", new Object[]{r5, r6, r7});
    L7:
        return p1.p("javascript:try{callWebviewMethod('%s', '%s', '%s')}catch(e){if(console)console.log(e)}", new Object[]{r5, r6, r7});
    }

    public static final String formatPreRequestResJs(String r2) {
        return p1.p("if(!window.PREFETCH_RES_DATA){window.PREFETCH_RES_DATA=[]};window.PREFETCH_RES_DATA.push(%s)", new Object[]{r2});
    }

    public static final String formatPureLoadJs(String r2) {
        return p1.p("javascript:try{%s}catch(e){if(console)console.log(e)}", new Object[]{r2});
    }

    public static String formatString(String r1) {
        if (TextUtils.isEmpty(r1) == false) goto L6;
        return r1;
    L6:
        if (isJsonString(r1) == true) goto L8;
        return r1;
    L8:
        return a.o(r1);
    }

    public static String formatYYJs(String r2, String r3) {
        return p1.p("window.YYApiCore.invokeWebMethod('%s', %s)", new Object[]{r2, r3});
    }

    public static boolean isJsonString(String r1) {
        if (TextUtils.isEmpty(r1) == false) goto L5;
        return false;
    L5:
        if (r1.startsWith("{") == false) goto L9;
        if (r1.endsWith("}") == false) goto L9;
        return true;
    L9:
        if (r1.startsWith("[") == true) goto L11;
        return false;
    L11:
        if (r1.endsWith("]") == false) goto L18;
        return true;
    L18:
        return false;
    }
}
