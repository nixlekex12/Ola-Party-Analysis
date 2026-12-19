package com.bytedance.sdk.openadsdk.core.settings;

import java.util.Set;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public interface NB {
    public static final icD<Set<String>> icD = null;
    public static final icD<JSONObject> pvs = null;

    public interface icD<T> {
        T icD(String r1);
    }

    public interface pvs {
        pvs pvs(String r1);

        pvs pvs(String r1, float r2);

        pvs pvs(String r1, int r2);

        pvs pvs(String r1, long r2);

        pvs pvs(String r1, String r2);

        pvs pvs(String r1, boolean r2);

        void pvs();
    }

    static {
        pvs = new AnonymousClass1();
        icD = new AnonymousClass2();
    }

    void pvs(JSONObject r1);
}
