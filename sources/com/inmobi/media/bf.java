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
public final class bf extends ye {

    @NotNull
    public final s9 e;

    @Nullable
    public final l5 f;
    public boolean g;

    public bf(@NotNull s9 r2, @Nullable l5 r3) {
        Intrinsics.checkNotNullParameter(r2, "mNativeVideoAdContainer");
        super(r2);
        this.e = r2;
        this.f = r3;
    }

    @Override // com.inmobi.media.ye
    @Nullable
    public View a(@Nullable View r8, @NotNull ViewGroup r9, boolean r10) {
        Intrinsics.checkNotNullParameter(r9, "parent");
        if (this.g == false) goto L5;
        return null;
    L5:
        Context r2 = this.e.k();
        if (r2 != null) goto L8;
        return null;
    L8:
        AdConfig r3 = this.d;
        s9 r4 = this.e;
        z8 r11 = new z8(r2, r3, r4, r4.b, this.f);
        this.b = r11;
        b(r11.a(r8, r9, false, null));
        s9 r12 = this.e;
        r12.getClass();
        p4.a(new i8.a(r12, r12), "EndCardBuilderTask");
        return b();
    }

    @Override // com.inmobi.media.ye
    public void a() {
        if (this.g == false) goto L5;
        return;
    L5:
        this.g = true;
        ye.a r0 = this.b;
        if (r0 == null) goto L9;
        r0.a();
    L9:
        this.b = null;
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
