package com.yy.hiyo.bbs.bussiness.post.postdetail.viewholder.postdetail;

import android.view.View;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.h0;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.hiyo.bbs.b1;
import com.yy.hiyo.bbs.base.bean.postinfo.QualityCommentTitleInfo;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class QualityCommentTitleHolder extends BaseItemBinder.ViewHolder<QualityCommentTitleInfo> {
    private final RecycleImageView b;

    public QualityCommentTitleHolder(@NotNull View r7) {
        Intrinsics.checkNotNullParameter(r7, "itemView");
        super(r7);
        RecycleImageView r0 = (RecycleImageView) r7.findViewById(R.id.rules_iv);
        this.b = r0;
        com.yy.weight.extensions.k.k(r0, 0, new AnonymousClass1(this), 1, null);
    }

    public static final /* synthetic */ void s(QualityCommentTitleHolder r0) {
        r0.t();
    }

    private final void t() {
        com.yy.hiyo.bbs.base.bean.b r0 = ((com.yy.hiyo.bbs.base.service.g) ServiceManagerProxy.getService(com.yy.hiyo.bbs.base.service.g.class)).w1().f();
        if (r0 == null) goto L6;
        String r1 = r0.g();
        if (r1 == null) goto L6;
    L8:
        if (kotlin.text.h.C(r1) == false) goto L10;
        return;
    L10:
        ((h0) ServiceManagerProxy.getService(h0.class)).sw(r1, "");
        b1.a.P();
        return;
    L6:
        r1 = "";
        goto L8
    }
}
