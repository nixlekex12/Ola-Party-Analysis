package com.inmobi.media;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.iab.omid.library.inmobi.adsession.FriendlyObstructionPurpose;
import com.inmobi.commons.core.configs.AdConfig;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public final class af extends ye {

    @NotNull
    public final i8 e;

    @Nullable
    public ub f;

    @Nullable
    public final l5 g;

    @NotNull
    public final String h;
    public boolean i;

    public af(@NotNull i8 r2, @Nullable ub r3, @Nullable l5 r4) {
        Intrinsics.checkNotNullParameter(r2, "mNativeAdContainer");
        super(r2);
        this.e = r2;
        this.f = r3;
        this.g = r4;
        this.h = "InMobi";
    }

    @Override // com.inmobi.media.ye
    @Nullable
    public View a(@Nullable View r9, @NotNull ViewGroup r10, boolean r11) {
        Intrinsics.checkNotNullParameter(r10, "parent");
        View r1 = null;
        if (this.i == false) goto L5;
        return null;
    L5:
        Context r3 = this.e.k();
        if (r3 != null) goto L8;
        return null;
    L8:
        AdConfig r4 = this.d;
        i8 r5 = this.e;
        this.b = new z8(r3, r4, r5, r5.b, this.g);
        l5 r0 = this.g;
        if (r0 == null) goto L12;
        r0.b(this.h, "Ad markup loaded into the container will be inflated into a View.");
    L12:
        ye.a r2 = this.b;
        if (r2 == null) goto L16;
        r1 = r2.a(r9, r10, r11, this.f);
    L16:
        b(r1);
        i8 r12 = this.e;
        r12.getClass();
        p4.a(new i8.a(r12, r12), "EndCardBuilderTask");
        return b();
    }

    @Override // com.inmobi.media.ye
    public void a() {
        if (this.i == false) goto L5;
        return;
    L5:
        this.i = true;
        ye.a r0 = this.b;
        if (r0 == null) goto L9;
        r0.a();
    L9:
        this.b = null;
        ub r1 = this.f;
        if (r1 == null) goto L13;
        r1.b();
    L13:
        this.f = null;
        super.a();
    }

    @Override // com.inmobi.media.ye
    public void a(byte r1) {
    }

    @Override // com.inmobi.media.ye
    public void a(@NotNull Context r1, byte r2) {
        Intrinsics.checkNotNullParameter(r1, "context");
    }

    @Override // com.inmobi.media.ye
    public void a(@NotNull View r2) {
        Intrinsics.checkNotNullParameter(r2, "childView");
    }

    @Override // com.inmobi.media.ye
    public void a(@NotNull View r2, @NotNull FriendlyObstructionPurpose r3) {
        Intrinsics.checkNotNullParameter(r2, "childView");
        Intrinsics.checkNotNullParameter(r3, "obstructionCode");
    }

    @Override // com.inmobi.media.ye
    public void a(@Nullable Map<View, ? extends FriendlyObstructionPurpose> r1) {
    }

    @Override // com.inmobi.media.ye
    public void e() {
    }
}
