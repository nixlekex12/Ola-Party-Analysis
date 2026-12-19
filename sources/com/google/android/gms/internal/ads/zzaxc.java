package com.google.android.gms.internal.ads;

import android.content.Context;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class zzaxc extends zzaxb {
    protected zzaxc(Context r1, String r2, boolean r3) {
        super(r1, r2, r3);
    }

    public static zzaxc zzt(String r1, Context r2, boolean r3) {
        zzaxb.zzr(r2, false);
        return new zzaxc(r2, r1, false);
    }

    @Deprecated
    public static zzaxc zzu(String r0, Context r1, boolean r2, int r3) {
        zzaxb.zzr(r1, r2);
        return new zzaxc(r1, r0, r2);
    }

    @Override // com.google.android.gms.internal.ads.zzaxb
    protected final List zzp(zzaye r9, Context r10, zzatp r11, zzatg r12) {
        if (r9.zzk() == null) goto L10;
        if (this.zzu == false) goto L10;
        int r6 = r9.zza();
        ArrayList r13 = new ArrayList();
        r13.addAll(super.zzp(r9, r10, r11, null));
        r13.add(new zzayw(r9, "FLgp79R6LGLnWDio6G1XBjsjORgKSjLkdakyn5bigQludVyQtVZMhDAlppvakfKf", "oPDFFWKd1EuWWR8iem/Fb2LK/5grpy+LhaDBlMcgIHs=", r11, r6, 24));
        return r13;
    L10:
        return super.zzp(r9, r10, r11, null);
    }
}
