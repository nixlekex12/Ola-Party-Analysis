package com.bumptech.glide.load.model;

import java.util.Collections;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public interface h {

    @Deprecated
    public static final h a = null;
    public static final h b = null;

    class a implements h {
        a() {
        }

        @Override // com.bumptech.glide.load.model.h
        public Map<String, String> getHeaders() {
            return Collections.emptyMap();
        }
    }

    static {
        a = new a();
        b = new j.a().a();
    }

    Map<String, String> getHeaders();
}
