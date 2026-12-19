package com.yy.hiyo.gamelist.home.adapter.item.bbspost;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.hiyo.bbs.base.bean.TagBean;
import com.yy.hiyo.bbs.base.bean.postinfo.BasePostInfo;
import com.yy.hiyo.gamelist.home.data.parse.BbsTagItemData;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class j {

    @NotNull
    public static final j a = null;

    static {
        a = new j();
    }

    private j() {
    }

    public final void a(@NotNull BbsTagItemData r5, @Nullable String r6, int r7) {
        Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.DATA);
        TagBean r0 = r5.getTagBean();
        BasePostInfo r8 = r5.getPost();
        com.yy.yylite.commonbase.hiido.a r9 = com.yy.yylite.commonbase.hiido.a.o().d("20036879").p("function_id", "hot_tag_click").p("num_id", String.valueOf(r7)).p("token", r0.getToken());
        if (r6 != null) goto L5;
        r6 = "";
    L5:
        com.yy.yylite.commonbase.hiido.a r10 = r9.p("module_name", r6).p("post_pg_source", com.yy.hiyo.bbs.base.d.a.b(22));
        if (r8 == null) goto L8;
        r10.p("post_id", r8.getPostId());
    L8:
        com.yy.yylite.commonbase.hiido.i.O(r10);
    }

    public final void b(@NotNull BbsTagItemData r5, @Nullable String r6, int r7) {
        Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.DATA);
        TagBean r0 = r5.getTagBean();
        BasePostInfo r8 = r5.getPost();
        com.yy.yylite.commonbase.hiido.a r9 = com.yy.yylite.commonbase.hiido.a.o().d("20036879").p("function_id", "hot_tag_module_show").p("tag_id", r0.getMId()).p("num_id", String.valueOf(r7)).p("token", r0.getToken());
        if (r6 != null) goto L5;
        r6 = "";
    L5:
        com.yy.yylite.commonbase.hiido.a r10 = r9.p("module_name", r6).p("post_pg_source", com.yy.hiyo.bbs.base.d.a.b(22));
        if (r8 == null) goto L8;
        r10.p("post_id", r8.getPostId());
    L8:
        com.yy.yylite.commonbase.hiido.i.O(r10);
    }
}
