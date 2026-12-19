package com.yy.hiyo.bbs.bussiness.post.postitem.posttype;

import com.yy.hiyo.bbs.base.bean.TagBean;
import com.yy.hiyo.bbs.base.bean.a1;
import com.yy.hiyo.bbs.base.bean.postinfo.BasePostInfo;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public interface m {

    public static final class a {
        public static void a(@NotNull m r0, boolean r1) {
        }

        public static void b(@NotNull m r0, @Nullable String r1) {
        }
    }

    void P(@NotNull com.yy.hiyo.share.base.bean.c r1, boolean r2);

    void e2(boolean r1);

    void f3(@NotNull BasePostInfo r1);

    void h0(boolean r1, long r2, @NotNull List<String> r4);

    void l0(boolean r1, long r2, @NotNull List<String> r4);

    void m0(@NotNull a1 r1);

    void o0(long r1);

    void setKtvPlayView(boolean r1);

    void setTagView(@NotNull TagBean r1);

    void setViewEventListener(@NotNull com.yy.hiyo.bbs.bussiness.post.postitem.view.a r1);

    boolean w0();
}
