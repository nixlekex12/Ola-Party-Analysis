package com.yy.hiyo.newchannellist;

import androidx.annotation.Keep;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.money.api.globalmetadata.Resource;
import okio.ByteString;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class PartyFrame {

    @NotNull
    private final Resource a;

    @NotNull
    private final Resource b;

    /* JADX WARN: Multi-variable type inference failed */
    public PartyFrame() {
        Object[] r0 = 0 == true ? 1 : 0;
        this(null, r0, 3, 0 == true ? 1 : 0);
    }

    public PartyFrame(@NotNull Resource r2, @NotNull Resource r3) {
        Intrinsics.checkNotNullParameter(r2, "square");
        Intrinsics.checkNotNullParameter(r3, "rectangle");
        this.a = r2;
        this.b = r3;
    }

    public /* synthetic */ PartyFrame(Resource r2, Resource r3, int r4, DefaultConstructorMarker r5) {
        if ((r4 & 1) == 0) goto L6;
        Resource r6 = Resource.ADAPTER.decode(ByteString.EMPTY);
        Intrinsics.checkNotNullExpressionValue(r6, "ADAPTER.decode(ByteString.EMPTY)");
        r2 = r6;
    L6:
        if ((r4 & 2) == 0) goto L8;
        Resource r7 = Resource.ADAPTER.decode(ByteString.EMPTY);
        Intrinsics.checkNotNullExpressionValue(r7, "ADAPTER.decode(ByteString.EMPTY)");
        r3 = r7;
    L8:
        this(r2, r3);
    }

    @NotNull
    public final Resource a() {
        return this.b;
    }

    @NotNull
    public final Resource b() {
        return this.a;
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof PartyFrame) == true) goto L8;
        return false;
    L8:
        PartyFrame r6 = (PartyFrame) r5;
        if (Intrinsics.c(this.a, r6.a) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.b, r6.b) == true) goto L14;
        return false;
    L14:
        return true;
    }

    public int hashCode() {
        return (this.a.hashCode() * 31) + this.b.hashCode();
    }

    @Keep
    @NotNull
    public String toString() {
        return "PartyFrame(" + this.a.resource_url + ", " + this.b.resource_url + ')';
    }
}
