package com.applovin.impl;

import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class wj extends ke {
    public wj(Map r1, JSONObject r2, JSONObject r3, com.applovin.impl.sdk.k r4) {
        super(r1, r2, r3, r4);
    }

    public uj.b s() {
        int r0 = a("signal_cache_level", ((Integer) this.a.a(qe.j7)).intValue());
        return uj.b.values()[r0];
    }

    public long t() {
        return a("signal_expiration_ms", ((Long) this.a.a(qe.i7)).longValue());
    }

    @Override // com.applovin.impl.ke
    public String toString() {
        return "SignalProviderSpec{adObject=" + a() + '}';
    }

    public boolean u() {
        return a("initialize_before_collecting_signal", Boolean.TRUE).booleanValue();
    }

    public boolean v() {
        return a("only_collect_signal_when_initialized", Boolean.FALSE).booleanValue();
    }

    public boolean w() {
        return a("use_cached_adapter", Boolean.TRUE).booleanValue();
    }
}
