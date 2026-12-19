package com.xiaomi.push;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class w {
    public int a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public String f790a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public Map<String, String> f791a;

    public w() {
        this.f791a = new HashMap();
    }

    public String a() {
        return this.f790a;
    }

    public String toString() {
        return String.format("resCode = %1$d, headers = %2$s, response = %3$s", new Object[]{Integer.valueOf(this.a), this.f791a.toString(), this.f790a});
    }
}
