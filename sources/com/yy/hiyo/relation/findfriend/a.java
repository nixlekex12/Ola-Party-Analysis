package com.yy.hiyo.relation.findfriend;

import android.os.Message;
import com.yy.framework.core.k;
import com.yy.framework.core.m;
import com.yy.hiyo.relation.findfriend.v2.FindFriendControllerV2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class a extends k {

    @NotNull
    private final m a;

    @Nullable
    private b b;

    public a(@NotNull m r2) {
        Intrinsics.checkNotNullParameter(r2, "env");
        super(r2);
        this.a = r2;
    }

    @Override // com.yy.framework.core.b
    @Nullable
    public Object handleMessageSync(@Nullable Message r3) {
        if (r3 == null) goto L4;
        Integer r0 = Integer.valueOf(r3.what);
    L5:
        int r1 = com.yy.hiyo.im.m.k;
        if (r0 == null) goto L17;
        if (r0.intValue() != r1) goto L17;
        if (this.b != null) goto L13;
        this.b = new FindFriendControllerV2(this.a);
    L13:
        b r2 = this.b;
        if (r2 == null) goto L17;
        r2.i9();
    L17:
        return super.handleMessageSync(r3);
    L4:
        r0 = null;
        goto L5
    }
}
