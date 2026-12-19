package com.yy.hiyo.relation.base.follow.view;

import com.yy.appbase.data.relation.RelationInfo;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public interface a {

    /* JADX INFO: renamed from: com.yy.hiyo.relation.base.follow.view.a$a, reason: collision with other inner class name */
    public static final class C2278a {
        public static boolean a(@NotNull a r0, @NotNull RelationInfo r1) {
            Intrinsics.checkNotNullParameter(r1, "followStatus");
            return false;
        }
    }

    boolean a(@NotNull RelationInfo r1);
}
