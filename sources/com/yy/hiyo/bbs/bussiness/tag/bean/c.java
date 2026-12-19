package com.yy.hiyo.bbs.bussiness.tag.bean;

import com.live.party.R;
import com.yy.hiyo.bbs.base.bean.e0;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes6.dex */
public final class c implements e0 {
    private final int a;

    public c() {
        this(0, 1, null);
    }

    public c(int r1) {
        this.a = r1;
    }

    public /* synthetic */ c(int r1, int r2, DefaultConstructorMarker r3) {
        if ((r2 & 1) == 0) goto L5;
        r1 = R.string.tips_post_list_all_loaded;
    L5:
        this(r1);
    }

    public final int a() {
        return this.a;
    }
}
