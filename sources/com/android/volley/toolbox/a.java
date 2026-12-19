package com.android.volley.toolbox;

import com.android.volley.AuthFailureError;
import com.android.volley.Request;
import java.io.IOException;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public abstract class a implements g {
    public a() {
    }

    public abstract f a(Request<?> r1, Map<String, String> r2) throws IOException, AuthFailureError;
}
