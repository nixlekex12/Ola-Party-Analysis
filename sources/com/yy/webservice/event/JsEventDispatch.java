package com.yy.webservice.event;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.yy.base.g;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.json.a;
import com.yy.webservice.client.IWebBusinessHandler;
import com.yy.webservice.event.parqam.IJsParam;
import com.yy.webservice.event.parqam.JsReturn;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes10.dex */
public class JsEventDispatch {
    private final Map<JsMethod, JsEvent> mJsEvents;

    public JsEventDispatch() {
        this.mJsEvents = new ConcurrentHashMap();
    }

    public void addJsEvent(@NonNull JsEvent r4) {
        if (this.mJsEvents.containsValue(r4) == false) goto L5;
        return;
    L5:
        m.o();
        if (g.f == false) goto L12;
        JsMethod r0 = r4.method();
        if (this.mJsEvents.containsKey(r0) == false) goto L12;
        throw new IllegalStateException("js call can only be handle by one, you may add two different handle event with the same method: " + r0.toString());
    L12:
        this.mJsEvents.put(r4.method(), r4);
    }

    public String allSupportMethod() {
        HashMap r0 = new HashMap();
        Iterator<Map.Entry<JsMethod, JsEvent>> r1 = this.mJsEvents.entrySet().iterator();
    L4:
        if (r1.hasNext() == false) goto L9;
        JsMethod r2 = r1.next().getKey();
        String r3 = r2.getModule();
        JSONArray r4 = (JSONArray) r0.get(r3);
        if (r4 != null) goto L8;
        r4 = new JSONArray();
        r0.put(r3, r4);
    L8:
        r4.put(r2.getMethod());
        goto L4
    L9:
        JSONObject r5 = a.e();
        Iterator r6 = r0.entrySet().iterator();
    L11:
        if (r6.hasNext() == false) goto L18;
        Map.Entry r7 = (Map.Entry) r6.next();
        r5.put((String) r7.getKey(), r7.getValue());     // Catch: Exception -> L15
    L15:
        e = move-exception;
        m.e("JsEventDispatch", e);
        goto L11
    L18:
        return r5.toString();
    }

    public IJsParam dispatchEvent(@NonNull final IWebBusinessHandler r7, String r8, String r9, String r10, final String r11, String r12) {
        m.o();
        if (TextUtils.isEmpty(r8) == true) goto L17;
        if (TextUtils.isEmpty(r9) == true) goto L17;
        JsMethod r13 = JsMethod.jsMethod(r8, r9);
        final JsEvent r2 = this.mJsEvents.get(r13);
        if (r2 == null) goto L10;
        JsEventCallback r14 = null;
        if (TextUtils.isEmpty(r12) == true) goto L14;
        r14 = new JsEventCallback(r7, r10, r12);
    L14:
        final JsEventCallback r5 = r14;
        u.W(new AnonymousClass1(this, r2, r7, r11, r5));
        return JsReturn.DEFAULT;
    L10:
        return JsReturn.DEFAULT_ERROR;
    L17:
        return JsReturn.DEFAULT_ERROR;
    }

    public void removeJsEvent(@NonNull JsEvent r2) {
        m.o();
        this.mJsEvents.remove(r2.method());
    }
}
