package com.yy.hiyo.proto.rpc;

import com.squareup.wire.AndroidMessage;
import com.squareup.wire.ProtoAdapter;

/* JADX INFO: loaded from: classes9.dex */
public final class a<REQ extends AndroidMessage, RES extends AndroidMessage> {
    public final String a;
    public final String b;
    public final String c;
    public final Class<REQ> d;
    public final Class<RES> e;
    public final int f;
    private ProtoAdapter<RES> g;

    public a(String r1, String r2, String r3, Class<REQ> r4, Class<RES> r5, int r6) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.e = r5;
        this.f = r6;
    }

    public ProtoAdapter<RES> a() {
        if (this.g != null) goto L6;
        this.g = ProtoAdapter.newMessageAdapter(this.e);
    L6:
        return this.g;
    }

    public String b() {
        return this.b + "." + this.c;
    }
}
