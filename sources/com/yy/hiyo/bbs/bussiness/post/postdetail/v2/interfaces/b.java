package com.yy.hiyo.bbs.bussiness.post.postdetail.v2.interfaces;

import com.yy.hiyo.bbs.base.bean.a1;
import com.yy.hiyo.bbs.base.bean.postinfo.BasePostInfo;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public interface b {

    public static final class a {
        public static void a(@NotNull b r0, boolean r1) {
        }
    }

    void A2(@NotNull BasePostInfo r1);

    void c0();

    @Nullable
    com.yy.hiyo.bbs.bussiness.post.postdetail.c getUiCallback();

    void h0(boolean r1, long r2, @NotNull List<String> r4);

    void l0(boolean r1, long r2, @NotNull List<String> r4);

    void m0(@NotNull a1 r1);

    void o0(long r1);

    void setKtvPlayView(boolean r1);

    boolean w0();
}
