package com.yy.hiyo.bbs.base.bean.postinfo;

import com.yy.hiyo.bbs.base.bean.sectioninfo.TextSectionInfo;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public class CommentReplyReplyPostInfo extends CommentReplyPostInfo {
    public CommentReplyReplyPostInfo(@Nullable TextSectionInfo r1) {
        super(r1);
    }

    @Override // com.yy.hiyo.bbs.base.bean.postinfo.CommentReplyPostInfo, com.yy.hiyo.bbs.base.bean.postinfo.BasePostInfo
    public String toString() {
        return "CommentReplyReplyPostInfo{replyUid=" + this.replyUid + ", replyNick='" + this.replyNick + "', showHightLight=" + this.showHightLight + ", showGray=" + this.showGray + '}';
    }
}
