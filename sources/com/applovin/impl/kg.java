package com.applovin.impl;

import android.view.View;
import com.iab.omid.library.applovin.adsession.FriendlyObstructionPurpose;

/* JADX INFO: loaded from: classes.dex */
public class kg {
    private final View a;
    private final FriendlyObstructionPurpose b;
    private final String c;

    public kg(View r1, FriendlyObstructionPurpose r2, String r3) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
    }

    public String a() {
        return this.c;
    }

    public FriendlyObstructionPurpose b() {
        return this.b;
    }

    public View c() {
        return this.a;
    }

    public boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if (r5 != null) goto L8;
    L28:
        return false;
    L8:
        if (getClass() != r5.getClass()) goto L28;
        kg r6 = (kg) r5;
        View r2 = this.a;
        if (r2 == null) goto L16;
        if (r2.equals(r6.a) == true) goto L19;
    L17:
        return false;
    L19:
        if (this.b == r6.b) goto L21;
        return false;
    L21:
        String r3 = this.c;
        String r7 = r6.c;
        if (r3 != null) goto L29;
        if (r7 == null) goto L30;
        return false;
    L30:
        return true;
    L29:
        return r3.equals(r7);
    L16:
        if (r6.a == null) goto L19;
        goto L17
    }

    public int hashCode() {
        View r0 = this.a;
        int r1 = 0;
        if (r0 == null) goto L5;
        int r2 = r0.hashCode();
    L6:
        int r3 = r2 * 31;
        FriendlyObstructionPurpose r4 = this.b;
        if (r4 == null) goto L9;
        int r5 = r4.hashCode();
    L10:
        int r6 = (r3 + r5) * 31;
        String r7 = this.c;
        if (r7 == null) goto L14;
        r1 = r7.hashCode();
    L14:
        return r6 + r1;
    L9:
        r5 = 0;
        goto L10
    L5:
        r2 = 0;
        goto L6
    }
}
