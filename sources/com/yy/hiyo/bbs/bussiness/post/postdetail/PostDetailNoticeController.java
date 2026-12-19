package com.yy.hiyo.bbs.bussiness.post.postdetail;

import android.os.Message;

/* JADX INFO: loaded from: classes6.dex */
public class PostDetailNoticeController extends PostDetailBaseController {
    public PostDetailNoticeController(com.yy.framework.core.m r1) {
        super(r1);
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postdetail.PostDetailBaseController, com.yy.framework.core.b
    public void handleMessage(Message r3) {
        super.handleMessage(r3);
        if (r3.what != com.yy.appbase.a.C0726a.b) goto L6;
        openDetailPage(r3);
        return;
    }
}
