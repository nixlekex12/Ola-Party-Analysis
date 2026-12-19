package com.yy.hiyo.bbs.base.service;

import com.yy.hiyo.bbs.base.bean.postinfo.BasePostInfo;
import java.util.List;
import kotlin.collections.r;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public interface h extends com.hgrouter.service.b {

    public static final class a {
        public static void a(@NotNull h r0, @Nullable String r1) {
            if (r1 == null) goto L5;
            r0.Zk(r.e(r1));
            return;
        }
    }

    void DM(@NotNull List<String> r1);

    void Ef(@Nullable String r1);

    void Zk(@NotNull List<String> r1);

    void bj(@NotNull BasePostInfo r1, int r2, long r3, int r5, int r6);

    void rf(@NotNull String r1);
}
