package com.yy.hiyo.bbs.base.callback;

import com.yy.hiyo.bbs.base.bean.TagBean;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public interface h {

    public static final class a {
        public static void a(@NotNull h r0, @NotNull List<TagBean> r1) {
            Intrinsics.checkNotNullParameter(r1, "tagBeanList");
        }
    }

    void a(@NotNull List<TagBean> r1, @Nullable String r2);

    void b(@NotNull List<TagBean> r1);

    void onError();
}
