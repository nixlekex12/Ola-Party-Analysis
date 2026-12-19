package com.facebook.ads.redexgen.X;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.cb, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C3965cb<ModelType, StateType> {
    public C3964ca A00;
    public List<InterfaceC3967cd<ModelType, StateType>> A01;
    public final ModelType A02;
    public final StateType A03;
    public final String A04;

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.cb != com.instagram.common.viewpoint.core.ViewpointData$Builder<ModelType, StateType> */
    public C3965cb(ModelType model, StateType state, String r4) {
        this.A01 = null;
        this.A00 = C3964ca.A08;
        this.A02 = model;
        this.A03 = state;
        this.A04 = r4;
    }

    public static /* synthetic */ C3964ca A00(C3965cb r0) {
        return r0.A00;
    }

    public static /* synthetic */ Object A01(C3965cb r0) {
        return r0.A02;
    }

    public static /* synthetic */ Object A02(C3965cb r0) {
        return r0.A03;
    }

    public static /* synthetic */ String A03(C3965cb r0) {
        return r0.A04;
    }

    public static /* synthetic */ List A04(C3965cb r0) {
        return r0.A01;
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.cb != com.instagram.common.viewpoint.core.ViewpointData$Builder<ModelType, StateType> */
    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.cd != com.instagram.common.viewpoint.core.ViewpointAction<ModelType, StateType> */
    public final C3965cb<ModelType, StateType> A05(InterfaceC3967cd<ModelType, StateType> r2) {
        if (this.A01 != null) goto L5;
        this.A01 = new ArrayList();
    L5:
        this.A01.add(r2);
        return this;
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.cb != com.instagram.common.viewpoint.core.ViewpointData$Builder<ModelType, StateType> */
    public final C3964ca<ModelType, StateType> A06() {
        return new C3964ca(this);
    }
}
