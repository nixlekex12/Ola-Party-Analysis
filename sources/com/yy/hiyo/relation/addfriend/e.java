package com.yy.hiyo.relation.addfriend;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public interface e extends com.yy.hiyo.mvp.base.g<d> {

    public static final class a {
        public static void a(@NotNull e r0, @NotNull d r1) {
            Intrinsics.checkNotNullParameter(r1, "presenter");
        }
    }

    void setFriendRedPoint(@NotNull com.yy.hiyo.relation.base.addfriend.b r1);
}
