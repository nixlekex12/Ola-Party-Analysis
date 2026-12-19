package com.hiyo.networkokhttp;

import com.hiyo.grace.Request;
import com.hiyo.grace.y1;
import com.hiyo.netlibbase.NetLibDef;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.WebSocket;
import okio.ByteString;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
public final class m implements y1 {

    @NotNull
    private final WebSocket a;

    @NotNull
    private final Request<?> b;

    public m(@NotNull WebSocket r2, @NotNull Request<?> r3) {
        Intrinsics.checkNotNullParameter(r2, "mRawSocket");
        Intrinsics.checkNotNullParameter(r3, "graceReq");
        this.a = r2;
        this.b = r3;
    }

    @Override // com.hiyo.grace.y1
    @NotNull
    public String a() {
        return NetLibDef.OKHTTP.getNetLibName();
    }

    @Override // com.hiyo.grace.y1
    public boolean b(@NotNull byte[] r4) {
        Intrinsics.checkNotNullParameter(r4, "bytes");
        return this.a.send(ByteString.Companion.of(Arrays.copyOf(r4, r4.length)));
    }

    @Override // com.hiyo.grace.y1
    public boolean close(int r2, @Nullable String r3) {
        return this.a.close(r2, r3);
    }

    public boolean equals(@Nullable Object r3) {
        if (this != r3) goto L5;
        return true;
    L5:
        if (r3 != null) goto L7;
        return false;
    L7:
        if (Intrinsics.c(m.class, r3.getClass()) == true) goto L10;
        return false;
    L10:
        return Intrinsics.c(this.a, ((m) r3).a);
    }

    public int hashCode() {
        return this.a.hashCode();
    }

    @Override // com.hiyo.grace.y1
    @NotNull
    public Request<?> request() {
        return this.b;
    }

    @Override // com.hiyo.grace.y1
    public boolean send(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "text");
        return this.a.send(r2);
    }
}
