package com.yy.im.module.room.post;

import com.huawei.hms.push.HmsMessageService;
import com.yy.hiyo.bbs.base.bean.TagBean;
import com.yy.hiyo.bbs.base.bean.postinfo.BasePostInfo;
import com.yy.yylite.commonbase.hiido.i;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public final class b {

    @NotNull
    public static final b a = null;

    static {
        a = new b();
    }

    private b() {
    }

    private final String a(BasePostInfo r3) {
        Integer r4 = r3.getPostType();
        if (r4 == null) goto L9;
        if (r4.intValue() != 3) goto L9;
        return "2";
    L9:
        if (r4 == null) goto L15;
        if (r4.intValue() != 5) goto L15;
        return "3";
    L15:
        if (r4 == null) goto L21;
        if (r4.intValue() != 2) goto L21;
        return "7";
    L21:
        if (r4 != null) goto L24;
    L26:
        return "";
    L24:
        if (r4.intValue() != 4) goto L26;
        return "9";
    }

    private final TagBean b(BasePostInfo r3) {
        ArrayList<TagBean> r4 = r3.getMTags();
        if (r4 != null) goto L5;
    L8:
        boolean r1 = true;
    L9:
        if (r1 == false) goto L12;
        return null;
    L12:
        return r4.get(0);
    L5:
        if (r4.isEmpty() == true) goto L8;
        r1 = false;
        goto L9
    }

    public final void c(@NotNull BasePostInfo r9) {
        Intrinsics.checkNotNullParameter(r9, "postInfo");
        Long r0 = r9.getCreatorUid();
        if (r0 == null) goto L5;
        long r1 = r0.longValue();
    L6:
        String r2 = r9.getPostId();
        String r3 = "";
        if (r2 != null) goto L9;
        r2 = "";
    L9:
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023799").p("function_id", "im_posts_likebtn_click").p("act_uid", String.valueOf(r1)).p("recommend_post_id", r2));
        com.yy.yylite.commonbase.hiido.a r4 = com.yy.yylite.commonbase.hiido.a.o().d("20036879").p("function_id", "post_good_click").p("post_pg_source", "15");
        TagBean r5 = b(r9);
        if (r5 == null) goto L13;
        String r6 = r5.getMTopicId();
        if (r6 == null) goto L13;
    L14:
        com.yy.yylite.commonbase.hiido.a r7 = r4.p(HmsMessageService.SUBJECT_ID, r6);
        TagBean r8 = b(r9);
        if (r8 == null) goto L20;
        String r10 = r8.getMId();
        if (r10 == null) goto L20;
        r3 = r10;
    L20:
        i.O(r7.p("tag_id", r3).p("send_post_uid", String.valueOf(r1)).p("post_type", a(r9)).p("post_id", r2).p("activity_id", r9.getActivityId()).p("good_type", "1").p("request_source", String.valueOf(r9.getRequestSource())));
        return;
    L13:
        r6 = "";
        goto L14
    L5:
        r1 = 0;
        goto L6
    }
}
