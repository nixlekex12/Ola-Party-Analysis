package com.yy.hiyo.im.session.friend.fans;

import android.content.Context;
import com.yy.appbase.ui.adapter.d;
import com.yy.base.memoryrecycle.views.e;
import com.yy.hiyo.im.session.friend.base.k;
import com.yy.hiyo.im.session.friend.base.l;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class a extends com.yy.hiyo.im.session.friend.base.b {
    private d k;

    public a(@Nullable k r1, @Nullable Context r2, int r3, @Nullable l r4) {
        super(r1, r2, r3, r4);
    }

    @Override // com.yy.hiyo.im.session.friend.base.b
    public void Bc() {
        d r0 = this.k;
        d r1 = null;
        if (r0 != null) goto L5;
        Intrinsics.x("adapter");
        r0 = null;
    L5:
        r0.w(com.yy.hiyo.im.session.friend.bean.a.class, c.v.a(getListener(), getEntryType$im_session_release()));
        d r2 = this.k;
        if (r2 != null) goto L8;
        Intrinsics.x("adapter");
    L9:
        setListAdapter(r1);
        return;
    L8:
        r1 = r2;
        goto L9
    }

    @Override // com.yy.hiyo.im.session.friend.base.b
    public void Cc() {
        this.k = new d();
    }

    @Override // com.yy.hiyo.im.session.friend.base.b, com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }
}
