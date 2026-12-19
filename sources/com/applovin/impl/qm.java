package com.applovin.impl;

import android.net.Uri;
import com.applovin.impl.mediation.MaxErrorImpl;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.mediation.MaxError;
import com.applovin.mediation.adapter.MaxAdapterError;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class qm extends xl {
    private final String h;
    private final List i;
    private final ke j;
    private final Map k;
    private final Map l;
    private final Map m;
    private final MaxError n;

    public qm(String r3, List r4, Map r5, Map r6, MaxError r7, ke r8, com.applovin.impl.sdk.k r9, boolean r10) {
        super("TaskFireMediationPostbacks", r9);
        this.h = r3 + "_urls";
        this.i = r4;
        this.k = zp.a(r5, r9);
        if (r6 != null) goto L6;
        r6 = new HashMap();
    L6:
        this.l = r6;
        if (r7 == null) goto L9;
        MaxError r11 = r7;
    L10:
        this.n = r11;
        this.j = r8;
        HashMap r12 = new HashMap(7);
        r12.put("AppLovin-Event-Type", r3);
        if (r10 == false) goto L15;
        if (r8 == null) goto L15;
        r12.put("AppLovin-Ad-Network-Name", r8.c());
    L15:
        if ((r8 instanceof be) == false) goto L19;
        be r13 = (be) r8;
        r12.put("AppLovin-Ad-Unit-Id", r13.getAdUnitId());
        r12.put("AppLovin-Ad-Format", r13.getFormat().getLabel());
        if (r10 == false) goto L19;
        r12.put("AppLovin-Third-Party-Ad-Placement-Id", r13.S());
    L19:
        if (r7 == null) goto L21;
        r12.put("AppLovin-Error-Code", String.valueOf(r7.getCode()));
        r12.put("AppLovin-Error-Message", r7.getMessage());
    L21:
        this.m = r12;
        return;
    L9:
        r11 = new MaxErrorImpl(-1);
        goto L10
    }

    private String a(String r5, MaxError r6) {
        if ((r6 instanceof MaxAdapterError) == false) goto L5;
        MaxAdapterError r0 = (MaxAdapterError) r6;
        int r1 = r0.getMediatedNetworkErrorCode();
        String r2 = r0.getMediatedNetworkErrorMessage();
    L7:
        return r5.replace("{ERROR_CODE}", String.valueOf(r6.getCode())).replace("{ERROR_MESSAGE}", StringUtils.encodeUriString(r6.getMessage())).replace("{THIRD_PARTY_SDK_ERROR_CODE}", String.valueOf(r1)).replace("{THIRD_PARTY_SDK_ERROR_MESSAGE}", StringUtils.encodeUriString(r2));
    L5:
        r1 = 0;
        r2 = "";
        goto L7
    }

    private void a(String r2, Map r3) {
        com.applovin.impl.sdk.network.d r4 = com.applovin.impl.sdk.network.d.b().d(r2).c("POST").a(this.m).a(false).c(r3).c(((Boolean) this.a.a(qe.O7)).booleanValue()).a();
        b().Z().e(r4);
    }

    private String b(String r4, Map r5) {
        Iterator r0 = r5.keySet().iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        String r1 = (String) r0.next();
        r4 = r4.replace(r1, StringUtils.emptyIfNull((String) r5.get(r1)));
        goto L4
    L6:
        return r4;
    }

    private Map e() {
        return JsonUtils.toStringMap(new JSONObject((String) this.a.a(qe.O6)));
    L6:
        return Collections.EMPTY_MAP;
    }

    private List f() {
        List r0 = this.i;
        if (r0 == null) goto L5;
        return r0;
    L5:
        ke r1 = this.j;
        if (r1 != null) goto L8;
        return null;
    L8:
        return r1.b(this.h);
    }

    @Override // java.lang.Runnable
    public void run() {
        List r0 = f();
        if (CollectionUtils.isEmpty(r0) == false) goto L5;
        return;
    L5:
        Map r1 = e();
        Iterator r2 = r0.iterator();
    L7:
        if (r2.hasNext() == false) goto L26;
        Uri r3 = Uri.parse(a(b((String) r2.next(), this.k), this.n));
        Uri.Builder r4 = r3.buildUpon().clearQuery();
        HashMap r5 = new HashMap(this.l);
        Iterator<String> r6 = r3.getQueryParameterNames().iterator();
    L10:
        if (r6.hasNext() == false) goto L19;
        String r7 = r6.next();
        String r8 = r3.getQueryParameter(r7);
        if (r1.containsKey(r8) == true) goto L13;
        r4.appendQueryParameter(r7, r8);
        goto L10
    L13:
        ke r9 = this.j;
        if (r9 == null) goto L10;
        r5.put(r7, r9.a((String) r1.get(r8)));
        goto L10
    L19:
        if (((Boolean) this.a.a(qe.I7)).booleanValue() == false) goto L25;
        if (this.a.y() == null) goto L23;
        Map r10 = this.a.y().a();
    L24:
        r5.putAll(r10);
        goto L25
    L23:
        r10 = this.a.x().e();
    L25:
        a(r4.build().toString(), r5);
        goto L7
    }
}
