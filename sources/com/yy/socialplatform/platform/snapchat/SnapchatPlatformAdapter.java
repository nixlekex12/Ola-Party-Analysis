package com.yy.socialplatform.platform.snapchat;

import android.content.Context;
import com.live.party.R;
import com.yy.base.utils.x0;
import com.yy.socialplatformbase.callback.s;
import com.yy.socialplatformbase.data.ShareData;
import kotlin.j;
import kotlin.jvm.internal.Intrinsics;
import kotlin.k;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class SnapchatPlatformAdapter extends com.yy.socialplatformbase.a {

    @NotNull
    private final String d;

    @NotNull
    private final j e;

    @NotNull
    private final j f;

    public SnapchatPlatformAdapter(@NotNull Context r2, int r3) {
        Intrinsics.checkNotNullParameter(r2, "context");
        super(r2, r3);
        this.d = "SnapchatPlatformAdapter";
        this.e = k.b(new SnapchatPlatformAdapter$mLoginManager$2(this));
        this.f = k.b(SnapchatPlatformAdapter$mShareManager$2.INSTANCE);
    }

    public static final /* synthetic */ Context B(SnapchatPlatformAdapter r0) {
        return r0.b;
    }

    private final g C() {
        return (g) this.e.getValue();
    }

    private final i D() {
        return (i) this.f.getValue();
    }

    @Override // com.yy.socialplatformbase.a
    public void A(@Nullable ShareData r4, @Nullable com.yy.socialplatformbase.callback.k r5) {
        super.A(r4, r5);
        if (r4 == null) goto L6;
        i r0 = D();
        Context r1 = this.b;
        Intrinsics.checkNotNullExpressionValue(r1, "mContext");
        r0.b(r1, r4, r5);
        return;
    }

    @Override // com.yy.socialplatformbase.a
    @NotNull
    public String f() {
        String r0 = x0.k(R.string.share_platform_snapchat);
        Intrinsics.checkNotNullExpressionValue(r0, "getString(R.string.share_platform_snapchat)");
        return r0;
    }

    @Override // com.yy.socialplatformbase.a
    @NotNull
    public String g() {
        return "com.snapchat.android";
    }

    @Override // com.yy.socialplatformbase.a
    public void j(@Nullable s r2) {
        g r0 = C();
        if (r2 != null) goto L5;
        return;
    L5:
        r0.p(r2);
    }

    @Override // com.yy.socialplatformbase.a
    public void p(@Nullable com.yy.socialplatformbase.callback.i r2) {
        g r0 = C();
        if (r2 != null) goto L5;
        return;
    L5:
        r0.y(r2);
    }

    @Override // com.yy.socialplatformbase.a
    public void q() {
        C().A();
    }
}
