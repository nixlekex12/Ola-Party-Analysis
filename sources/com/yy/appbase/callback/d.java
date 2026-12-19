package com.yy.appbase.callback;

import android.widget.FrameLayout;
import com.huawei.hms.push.constant.RemoteMessageConst;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public interface d {

    public static final class a {
        public static void a(@NotNull d r0, @NotNull String r1) {
            Intrinsics.checkNotNullParameter(r1, RemoteMessageConst.Notification.CONTENT);
        }

        public static void b(@NotNull d r0, @NotNull FrameLayout r1) {
            Intrinsics.checkNotNullParameter(r1, "container");
        }

        public static void c(@NotNull d r0) {
        }
    }

    void a(@NotNull String r1);

    void b();

    void c(@NotNull String r1);

    void d(@NotNull FrameLayout r1);

    @NotNull
    String getText();
}
