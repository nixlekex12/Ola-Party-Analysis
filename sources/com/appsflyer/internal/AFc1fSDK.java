package com.appsflyer.internal;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.appsflyer.internal.components.network.http.ResponseNetwork;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class AFc1fSDK<Body> implements ResponseNetwork<Body> {

    @NonNull
    final Map<String, List<String>> AFInAppEventParameterName;

    @NonNull
    private final Body AFInAppEventType;

    @NonNull
    public final AFc1mSDK AFKeystoreWrapper;
    final boolean valueOf;
    final int values;

    public AFc1fSDK(@NonNull Body r1, int r2, boolean r3, Map<String, List<String>> r4, @NonNull AFc1mSDK r5) {
        this.AFInAppEventType = r1;
        this.values = r2;
        this.valueOf = r3;
        this.AFInAppEventParameterName = new HashMap(r4);
        this.AFKeystoreWrapper = r5;
    }

    @Nullable
    public final String AFInAppEventParameterName(@NonNull String r3) {
        List<String> r4 = getHeaderField(r3);
        if (r4 != null) goto L5;
        return null;
    L5:
        if (r4.isEmpty() == true) goto L15;
        Iterator<String> r5 = r4.iterator();
        StringBuilder r0 = new StringBuilder(r5.next());
    L8:
        if (r5.hasNext() == false) goto L11;
        r0.append(", ");
        r0.append(r5.next());
        goto L8
    L11:
        return r0.toString();
    L15:
        return null;
    }

    public boolean equals(Object r4) {
        if (this != r4) goto L6;
        return true;
    L6:
        if (r4 != null) goto L8;
    L24:
        return false;
    L8:
        if (getClass() != r4.getClass()) goto L24;
        AFc1fSDK r5 = (AFc1fSDK) r4;
        if (this.values == r5.values) goto L14;
        return false;
    L14:
        if (this.valueOf == r5.valueOf) goto L17;
        return false;
    L17:
        if (this.AFInAppEventType.equals(r5.AFInAppEventType) == true) goto L20;
        return false;
    L20:
        if (this.AFInAppEventParameterName.equals(r5.AFInAppEventParameterName) == true) goto L23;
        return false;
    L23:
        return this.AFKeystoreWrapper.equals(r5.AFKeystoreWrapper);
    }

    @Override // com.appsflyer.internal.components.network.http.ResponseNetwork
    @NonNull
    public Body getBody() {
        return this.AFInAppEventType;
    }

    @Override // com.appsflyer.internal.components.network.http.ResponseNetwork
    @Nullable
    public List<String> getHeaderField(@NonNull String r4) {
        Iterator<String> r0 = this.AFInAppEventParameterName.keySet().iterator();
    L4:
        if (r0.hasNext() == false) goto L11;
        String r1 = r0.next();
        if (r1 == null) goto L4;
        if (r1.equalsIgnoreCase(r4) == false) goto L4;
        return this.AFInAppEventParameterName.get(r1);
    L11:
        return null;
    }

    @Override // com.appsflyer.internal.components.network.http.ResponseNetwork
    public int getStatusCode() {
        return this.values;
    }

    public int hashCode() {
        return (((((((this.AFInAppEventType.hashCode() * 31) + this.values) * 31) + (this.valueOf ? 1 : 0)) * 31) + this.AFInAppEventParameterName.hashCode()) * 31) + this.AFKeystoreWrapper.hashCode();
    }

    @Override // com.appsflyer.internal.components.network.http.ResponseNetwork
    public boolean isSuccessful() {
        return this.valueOf;
    }
}
