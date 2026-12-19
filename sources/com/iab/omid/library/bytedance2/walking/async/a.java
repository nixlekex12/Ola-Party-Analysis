package com.iab.omid.library.bytedance2.walking.async;

import java.util.HashSet;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public abstract class a extends b {
    protected final HashSet<String> c;
    protected final JSONObject d;
    protected final long e;

    public a(b.InterfaceC0542b r1, HashSet<String> r2, JSONObject r3, long r4) {
        super(r1);
        this.c = new HashSet(r2);
        this.d = r3;
        this.e = r4;
    }
}
