package com.yy.hiyo.bbs.bussiness.post.postdetail.data;

import com.yy.base.utils.r;
import com.yy.hiyo.bbs.base.bean.postinfo.BasePostInfo;
import com.yy.hiyo.bbs.base.bean.postinfo.CommentExpandPostInfo;
import com.yy.hiyo.bbs.base.bean.postinfo.CommentLoadingPostInfo;
import com.yy.hiyo.bbs.base.bean.postinfo.CommentReplyPostInfo;
import com.yy.hiyo.bbs.base.bean.postinfo.CommentReplyReplyPostInfo;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class a {
    public static int a(String r9, List<BasePostInfo> r10) {
        if (r10 != null) goto L5;
    L49:
        return -1;
    L5:
        if (r10.size() == 0) goto L49;
        if (r.e(r9) == false) goto L10;
        return -1;
    L10:
        int r1 = r10.size();
        int r2 = 0;
        boolean r3 = false;
        int r4 = -1;
    L11:
        if (r2 >= r1) goto L47;
        BasePostInfo r5 = r10.get(r2);
        if (r5.getPostType() != null) goto L29;
        if ((r5 instanceof CommentExpandPostInfo) == false) goto L22;
        CommentExpandPostInfo r6 = (CommentExpandPostInfo) r5;
        if (r6.getPostId() == null) goto L46;
        if (r6.getPostId().equals(r9) == false) goto L46;
    L20:
        r4 = r2;
    L46:
        r2 = r2 + 1;
        goto L11
    L22:
        if ((r5 instanceof CommentLoadingPostInfo) == false) goto L46;
        CommentLoadingPostInfo r7 = (CommentLoadingPostInfo) r5;
        if (r7.getPostId() == null) goto L46;
        if (r7.getPostId().equals(r9) == false) goto L46;
    L29:
        if (r5.getPostType().intValue() != 3) goto L38;
        if ((r5 instanceof CommentReplyPostInfo) == false) goto L46;
        CommentReplyPostInfo r8 = (CommentReplyPostInfo) r5;
        if (r8.getCommentId() == null) goto L46;
        if (r8.getCommentId().equals(r9) == false) goto L46;
    L45:
        r3 = true;
        goto L46
    L38:
        if (r5.getPostType().intValue() != 4) goto L46;
        if ((r5 instanceof CommentReplyReplyPostInfo) == false) goto L46;
        CommentReplyReplyPostInfo r11 = (CommentReplyReplyPostInfo) r5;
        if (r11.getCommentId() == null) goto L46;
        if (r11.getCommentId().equals(r9) == false) goto L46;
    L47:
        if (r3 == true) goto L49;
        return r4;
    }

    public static int b(BasePostInfo r5, List<BasePostInfo> r6) {
        if (r6 != null) goto L5;
        return -1;
    L5:
        if (r6.size() == 0) goto L27;
        if (r5 != null) goto L9;
        return -1;
    L9:
        int r1 = 0;
        int r2 = r6.size();
    L10:
        if (r1 >= r2) goto L28;
        BasePostInfo r3 = r6.get(r1);
        if (r3 == null) goto L19;
        if (r3.getPostId() == null) goto L19;
        if (r3.getPostId().equals(r5.getParentId()) == false) goto L19;
        return r1;
    L19:
        r1 = r1 + 1;
        goto L10
    L28:
        return -1;
    L27:
        return -1;
    }

    public static int c(BasePostInfo r6, List<BasePostInfo> r7) {
        if (r7 != null) goto L5;
        return -1;
    L5:
        if (r7.size() == 0) goto L30;
        if (r6 != null) goto L9;
        return -1;
    L9:
        int r1 = 0;
        int r2 = r7.size();
    L10:
        if (r1 >= r2) goto L31;
        BasePostInfo r3 = r7.get(r1);
        if (r3 == null) goto L21;
        if (r6.getPostType().intValue() != 4) goto L21;
        if (r3.getPostId() == null) goto L21;
        if (r3.getPostId().equals(((CommentReplyReplyPostInfo) r6).getCommentId()) == false) goto L21;
        return r1;
    L21:
        r1 = r1 + 1;
        goto L10
    L31:
        return -1;
    L30:
        return -1;
    }

    public static int d(String r5, List<BasePostInfo> r6) {
        if (r6 != null) goto L5;
        return -1;
    L5:
        if (r6.size() != 0) goto L8;
        return -1;
    L8:
        if (r.e(r5) == false) goto L10;
        return -1;
    L10:
        int r1 = 0;
        int r2 = r6.size();
    L11:
        if (r1 >= r2) goto L29;
        BasePostInfo r3 = r6.get(r1);
        if (r3 == null) goto L20;
        if (r3.getPostId() == null) goto L20;
        if (r3.getPostId().equals(r5) == false) goto L20;
        return r1;
    L20:
        r1 = r1 + 1;
        goto L11
    L29:
        return 2;
    }

    public static List<BasePostInfo> e(String r6, List<BasePostInfo> r7) {
        ArrayList r0 = new ArrayList();
        int r1 = r7.size();
        int r2 = 0;
    L3:
        if (r2 >= r1) goto L26;
        BasePostInfo r3 = r7.get(r2);
        if (r3.getPostType() == null) goto L25;
        if (r3.getPostType().intValue() != 3) goto L17;
        if ((r3 instanceof CommentReplyPostInfo) == false) goto L25;
        CommentReplyPostInfo r4 = (CommentReplyPostInfo) r3;
        if (r4.getParentId() == null) goto L25;
        if (r4.getParentId().equals(r6) == false) goto L25;
    L24:
        r0.add(r3);
        goto L25
    L17:
        if (r3.getPostType().intValue() != 4) goto L25;
        if ((r3 instanceof CommentReplyReplyPostInfo) == false) goto L25;
        CommentReplyReplyPostInfo r5 = (CommentReplyReplyPostInfo) r3;
        if (r5.getCommentId() == null) goto L25;
        if (r5.getCommentId().equals(r6) == true) goto L24;
    L25:
        r2 = r2 + 1;
        goto L3
    L26:
        return r0;
    }
}
