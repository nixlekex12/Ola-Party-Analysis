package com.iab.omid.library.bytedance2.adsession;

import com.iab.omid.library.bytedance2.utils.c;
import com.iab.omid.library.bytedance2.utils.g;
import java.net.URL;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public final class VerificationScriptResource {
    private final URL resourceUrl;
    private final String vendorKey;
    private final String verificationParameters;

    private VerificationScriptResource(String r1, URL r2, String r3) {
        this.vendorKey = r1;
        this.resourceUrl = r2;
        this.verificationParameters = r3;
    }

    public static VerificationScriptResource createVerificationScriptResourceWithParameters(String r1, URL r2, String r3) {
        g.a(r1, "VendorKey is null or empty");
        g.a(r2, "ResourceURL is null");
        g.a(r3, "VerificationParameters is null or empty");
        return new VerificationScriptResource(r1, r2, r3);
    }

    public static VerificationScriptResource createVerificationScriptResourceWithoutParameters(URL r2) {
        g.a(r2, "ResourceURL is null");
        return new VerificationScriptResource(null, r2, null);
    }

    public URL getResourceUrl() {
        return this.resourceUrl;
    }

    public String getVendorKey() {
        return this.vendorKey;
    }

    public String getVerificationParameters() {
        return this.verificationParameters;
    }

    public JSONObject toJsonObject() {
        JSONObject r0 = new JSONObject();
        c.a(r0, "vendorKey", this.vendorKey);
        c.a(r0, "resourceUrl", this.resourceUrl.toString());
        c.a(r0, "verificationParameters", this.verificationParameters);
        return r0;
    }
}
