package com.facebook.ads.redexgen.X;

import android.view.accessibility.AccessibilityNodeInfo;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.3H, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C3H extends C30926k {
    public C3H() {
    }

    @Override // com.facebook.ads.redexgen.X.C30213o
    public Object A00(int r2, int r3, int r4, int r5, boolean r6, boolean r7) {
        return AccessibilityNodeInfo.CollectionItemInfo.obtain(r2, r3, r4, r5, r6);
    }

    @Override // com.facebook.ads.redexgen.X.C30213o
    public Object A01(int r2, int r3, boolean r4, int r5) {
        return AccessibilityNodeInfo.CollectionInfo.obtain(r2, r3, r4);
    }

    @Override // com.facebook.ads.redexgen.X.C30213o
    public final void A03(AccessibilityNodeInfo r1, Object r2) {
        r1.setCollectionInfo((AccessibilityNodeInfo.CollectionInfo) r2);
    }

    @Override // com.facebook.ads.redexgen.X.C30213o
    public final void A04(AccessibilityNodeInfo r1, Object r2) {
        r1.setCollectionItemInfo((AccessibilityNodeInfo.CollectionItemInfo) r2);
    }
}
