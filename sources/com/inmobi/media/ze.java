package com.inmobi.media;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.iab.omid.library.inmobi.adsession.FriendlyObstructionPurpose;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public final class ze extends ye {

    @NotNull
    public final ub e;

    public ze(@NotNull ub r2) {
        Intrinsics.checkNotNullParameter(r2, "mRenderView");
        super(r2);
        this.e = r2;
    }

    @Override // com.inmobi.media.ye
    @NotNull
    public View a(@Nullable View r1, @NotNull ViewGroup r2, boolean r3) {
        Intrinsics.checkNotNullParameter(r2, "parent");
        return d();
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
    @NotNull
    public View d() {
        b(this.e);
        return this.e;
    }

    @Override // com.inmobi.media.ye
    public void e() {
    }
}
