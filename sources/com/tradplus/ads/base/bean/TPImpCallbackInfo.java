package com.tradplus.ads.base.bean;

import android.text.TextUtils;
import com.tradplus.ads.base.adapter.TPBaseAdapter;
import com.tradplus.ads.base.util.SegmentUtils;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class TPImpCallbackInfo extends BaseTPCallbackInfo {
    private String ecpm;
    private String ecpm_cny;
    private String ecpm_precision;
    private String format;
    private String iso_code;

    public TPImpCallbackInfo(String r2, TPBaseAdapter r3, TPAdInfo r4) {
        super(r2, r3, r4);
        this.iso_code = r4.isoCode;
        this.ecpm = r4.ecpm;
        this.ecpm_cny = r4.ecpmcny;
        this.ecpm_precision = r4.ecpmPrecision;
        this.format = r4.format;
        HashMap r5 = new HashMap();
        Map<String, String> r6 = SegmentUtils.customMap;
        if (r6 == null) goto L5;
        r5.putAll(r6);
    L5:
        int r7 = 0;
    L6:
        String[] r8 = SegmentUtils.fieldProtection;
        if (r7 >= r8.length) goto L12;
        if (r5.get(r8[r7]) == null) goto L11;
        r5.remove(SegmentUtils.fieldProtection[r7]);
    L11:
        r7 = r7 + 1;
        goto L6
    L12:
        String r9 = (String) r5.get("user_id");
        String r0 = "";
        if (TextUtils.isEmpty(r9) == false) goto L15;
        r9 = "";
    L15:
        String r10 = (String) r5.get("custom_data");
        if (TextUtils.isEmpty(r10) == true) goto L19;
        r0 = r10;
    L19:
        setUser_id(r9);
        setExtra(r0);
    }

    public String getEcpm() {
        return this.ecpm;
    }

    public String getEcpm_cny() {
        return this.ecpm_cny;
    }

    public String getEcpm_precision() {
        return this.ecpm_precision;
    }

    public String getFormat() {
        return this.format;
    }

    public String getIso_code() {
        return this.iso_code;
    }

    public void setEcpm(String r1) {
        this.ecpm = r1;
    }

    public void setEcpm_cny(String r1) {
        this.ecpm_cny = r1;
    }

    public void setEcpm_precision(String r1) {
        this.ecpm_precision = r1;
    }

    public void setFormat(String r1) {
        this.format = r1;
    }

    public void setIso_code(String r1) {
        this.iso_code = r1;
    }
}
