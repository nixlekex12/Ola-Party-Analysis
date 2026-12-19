package com.facebook.ads.redexgen.X;

import java.util.Collection;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.ba, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C3914ba implements InterfaceC29400k {
    public final /* synthetic */ C3780Yn A00;
    public final /* synthetic */ String A01;
    public final /* synthetic */ JSONObject A02;

    public C3914ba(JSONObject r1, C3780Yn r2, String r3) {
        this.A02 = r1;
        this.A00 = r2;
        this.A01 = r3;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC29400k
    public final String A6T() {
        return this.A01;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC29400k
    public final Collection<String> A6n() {
        return AbstractC29410l.A03(this.A00, this.A02);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC29400k
    public final EnumC29390j A7E() {
        return AbstractC29410l.A00(this.A02);
    }
}
