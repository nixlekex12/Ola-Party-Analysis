package com.hiyo.networkcronet;

import com.hiyo.grace.Request;
import com.hiyo.grace.y1;
import com.hiyo.netlibbase.NetLibDef;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.chromium.net.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
public final class h implements y1 {

    @NotNull
    private final k a;

    @NotNull
    private final f0 b;

    @NotNull
    private final Request<?> c;

    @NotNull
    private final f0.a d;

    public h(@NotNull k r2, @NotNull f0 r3, @NotNull Request<?> r4, @NotNull f0.a r5) {
        Intrinsics.checkNotNullParameter(r2, "mNetworkCronet");
        Intrinsics.checkNotNullParameter(r3, "mRawSocket");
        Intrinsics.checkNotNullParameter(r4, "mGraceReq");
        Intrinsics.checkNotNullParameter(r5, "mOriginCallback");
        this.a = r2;
        this.b = r3;
        this.c = r4;
        this.d = r5;
    }

    @Override // com.hiyo.grace.y1
    @NotNull
    public String a() {
        return NetLibDef.CRONET.getNetLibName();
    }

    @Override // com.hiyo.grace.y1
    public boolean b(@NotNull byte[] r2) {
        Intrinsics.checkNotNullParameter(r2, "bytes");
        return this.b.c(r2);
    }

    @Override // com.hiyo.grace.y1
    public boolean close(int r2, @Nullable String r3) {
        return this.b.a(r2, r3);
    }

    public boolean equals(@Nullable Object r3) {
        if (this != r3) goto L5;
        return true;
    L5:
        if (r3 != null) goto L7;
        return false;
    L7:
        if (Intrinsics.c(h.class, r3.getClass()) == true) goto L10;
        return false;
    L10:
        return Intrinsics.c(this.b, ((h) r3).b);
    }

    public int hashCode() {
        return this.b.hashCode();
    }

    @Override // com.hiyo.grace.y1
    @NotNull
    public Request<?> request() {
        return this.c;
    }

    @Override // com.hiyo.grace.y1
    public boolean send(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "text");
        return this.b.b(r2);
    }
}
