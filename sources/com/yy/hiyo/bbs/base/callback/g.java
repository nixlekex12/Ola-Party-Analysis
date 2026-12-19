package com.yy.hiyo.bbs.base.callback;

import com.yy.hiyo.bbs.base.bean.TagBean;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public interface g {

    public static final class a {
        public static void a(@NotNull g r0) {
        }
    }

    void a(@NotNull TagBean r1);

    void onError();
}
