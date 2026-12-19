package com.yy.hiyo.pk.video.business.invite.ui;

import com.yy.hiyo.pk.video.data.entity.PkUserData;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public interface a extends b {

    /* JADX INFO: renamed from: com.yy.hiyo.pk.video.business.invite.ui.a$a, reason: collision with other inner class name */
    public static final class C2215a {
        public static void a(@NotNull a r1, @NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, "activityId");
            b.a.b(r1, r2);
        }

        public static void b(@NotNull a r0) {
            b.a.g(r0);
        }

        public static void c(@NotNull a r0) {
            b.a.h(r0);
        }

        public static void d(@NotNull a r0, boolean r1) {
            b.a.j(r0, r1);
        }
    }

    void b(@Nullable PkUserData r1);

    void d(@Nullable PkUserData r1);
}
