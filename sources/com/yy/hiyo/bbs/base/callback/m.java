package com.yy.hiyo.bbs.base.callback;

import com.yy.hiyo.bbs.base.bean.postinfo.BasePostInfo;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public interface m {

    public static final class a {
        public static void a(@NotNull m r0) {
        }

        public static void b(@NotNull m r0, int r1, int r2, int r3, @Nullable BasePostInfo r4, @NotNull CharSequence r5) {
            Intrinsics.checkNotNullParameter(r5, "text");
        }

        public static void c(@NotNull m r0, long r1, @NotNull String r3, int r4, int r5, @Nullable BasePostInfo r6, @NotNull CharSequence r7) {
            Intrinsics.checkNotNullParameter(r3, "atNick");
            Intrinsics.checkNotNullParameter(r7, "text");
        }
    }

    void onBack();

    void onBbsMentionAllFetch(int r1, int r2, int r3, @Nullable BasePostInfo r4, @NotNull CharSequence r5);

    void onBbsMentionDataFetch(long r1, @NotNull String r3, int r4, int r5, @Nullable BasePostInfo r6, @NotNull CharSequence r7);

    void onMentionAllFetch(int r1, int r2);

    void onMentionDataFetch(long r1, @NotNull String r3, int r4);
}
