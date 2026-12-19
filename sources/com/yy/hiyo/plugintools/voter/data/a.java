package com.yy.hiyo.plugintools.voter.data;

import com.yy.appbase.kvo.UserInfoKS;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class a {

    @NotNull
    private final UserInfoKS a;

    @Nullable
    private List<Integer> b;

    public a(@NotNull UserInfoKS r2, @Nullable List<Integer> r3) {
        Intrinsics.checkNotNullParameter(r2, "userInfoKS");
        this.a = r2;
        this.b = r3;
    }

    public /* synthetic */ a(UserInfoKS r1, List r2, int r3, DefaultConstructorMarker r4) {
        if ((r3 & 2) == 0) goto L5;
        r2 = null;
    L5:
        this(r1, r2);
    }

    @NotNull
    public final UserInfoKS a() {
        return this.a;
    }
}
