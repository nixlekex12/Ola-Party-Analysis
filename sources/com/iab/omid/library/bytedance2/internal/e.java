package com.iab.omid.library.bytedance2.internal;

import android.view.View;
import androidx.annotation.Nullable;
import com.iab.omid.library.bytedance2.adsession.FriendlyObstructionPurpose;

/* JADX INFO: loaded from: classes4.dex */
public class e {
    private final com.iab.omid.library.bytedance2.weakreference.a a;
    private final String b;
    private final FriendlyObstructionPurpose c;
    private final String d;

    public e(View r2, FriendlyObstructionPurpose r3, @Nullable String r4) {
        this.a = new com.iab.omid.library.bytedance2.weakreference.a(r2);
        this.b = r2.getClass().getCanonicalName();
        this.c = r3;
        this.d = r4;
    }

    public String a() {
        return this.d;
    }

    public FriendlyObstructionPurpose b() {
        return this.c;
    }

    public com.iab.omid.library.bytedance2.weakreference.a c() {
        return this.a;
    }

    public String d() {
        return this.b;
    }
}
