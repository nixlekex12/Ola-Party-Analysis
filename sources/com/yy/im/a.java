package com.yy.im;

import android.os.Bundle;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class a {

    @Nullable
    private Bundle a;

    public a() {
    }

    public final void a(long r1, @NotNull Function1<? super Boolean, Unit> r3) {
        Intrinsics.checkNotNullParameter(r3, "block");
        r3.invoke(Boolean.TRUE);
    }

    public final void b(long r4, @Nullable Map<String, ? extends Object> r6) {
        if (r4 <= 0) goto L14;
        if (r6 != null) goto L6;
    L9:
        boolean r0 = true;
    L10:
        if (r0 == true) goto L15;
        Bundle r1 = new Bundle();
        r1.putString("roomId", (String) r6.get("roomId"));
        r1.putLong("fromUid", r4);
        r1.putString("roomPwdToken", (String) r6.get("roomToken"));
        r1.putString("source", (String) r6.get("source"));
        r1.putString("push_source", (String) r6.get("push_source"));
        r1.putString("room_source", (String) r6.get("roomSource"));
        r1.putString("inviteUrl", (String) r6.get("inviteUrl"));
        this.a = r1;
        return;
    L15:
        return;
    L6:
        if (r6.isEmpty() == true) goto L9;
        r0 = false;
        goto L10
    }
}
