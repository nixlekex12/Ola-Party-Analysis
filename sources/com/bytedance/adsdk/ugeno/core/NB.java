package com.bytedance.adsdk.ugeno.core;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class NB implements vG {
    public NB() {
    }

    @Override // com.bytedance.adsdk.ugeno.core.vG
    public List<icD> pvs() {
        ArrayList r0 = new ArrayList();
        final String r2 = "Text";
        r0.add(new AnonymousClass1(this, r2));
        final String r3 = "Image";
        r0.add(new AnonymousClass4(this, r3));
        final String r4 = "FlexLayout";
        r0.add(new AnonymousClass5(this, r4));
        final String r5 = "FrameLayout";
        r0.add(new AnonymousClass6(this, r5));
        final String r6 = "ScrollLayout";
        r0.add(new AnonymousClass7(this, r6));
        final String r7 = "RichText";
        r0.add(new AnonymousClass8(this, r7));
        final String r8 = "Input";
        r0.add(new AnonymousClass9(this, r8));
        final String r9 = "Dislike";
        r0.add(new AnonymousClass10(this, r9));
        final String r10 = "RatingBar";
        r0.add(new AnonymousClass11(this, r10));
        final String r11 = "UgenProgressView";
        r0.add(new AnonymousClass2(this, r11));
        final String r12 = "ProgressButton";
        r0.add(new AnonymousClass3(this, r12));
        return r0;
    }
}
