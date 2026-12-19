package com.yy.hiyo.teamup.list.bean;

import com.live.party.R;
import com.yy.base.utils.x0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes9.dex */
public final class Female extends FilterContentBean {
    public Female() {
        String r3 = x0.k(R.string.teamup_filter_gender_female);
        Intrinsics.checkNotNullExpressionValue(r3, "getString(R.string.teamup_filter_gender_female)");
        super("female", r3, false, false, 12, null);
    }
}
