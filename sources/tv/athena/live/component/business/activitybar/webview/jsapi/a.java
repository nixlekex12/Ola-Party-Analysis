package tv.athena.live.component.business.activitybar.webview.jsapi;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import tv.athena.live.api.activitybar.service.IJsApiModule;

/* JADX INFO: loaded from: classes12.dex */
public class a {
    private Map<String, IJsApiModule> a;

    public a() {
        this.a = new LinkedHashMap();
    }

    public void a(IJsApiModule r3) {
        if (r3.moduleName() != null) goto L5;
    L7:
        tv.athena.live.utils.a.g("ApiModuleManager", "invalid module name, skip mapping.");
        return;
    L5:
        if (r3.moduleName().length() <= 0) goto L7;
        this.a.put(r3.moduleName(), r3);
    }

    public IJsApiModule b(String r2) {
        return this.a.get(r2);
    }

    public void c() {
        Iterator<Map.Entry<String, IJsApiModule>> r0 = this.a.entrySet().iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        r0.next().getValue().release();
        goto L4
    L6:
        this.a.clear();
    }
}
