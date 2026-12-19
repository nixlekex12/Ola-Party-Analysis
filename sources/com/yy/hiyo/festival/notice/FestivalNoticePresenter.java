package com.yy.hiyo.festival.notice;

import android.view.View;
import com.yy.hiyo.channel.component.announcement.NoticePresenter;
import com.yy.hiyo.channel.component.announcement.ui.NoticeView;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class FestivalNoticePresenter extends NoticePresenter {
    public FestivalNoticePresenter() {
    }

    @Override // com.yy.hiyo.channel.component.announcement.NoticePresenter, com.yy.hiyo.channel.cbase.context.e
    public void ta(@NotNull View r2) {
        Intrinsics.checkNotNullParameter(r2, "container");
        super.ta(r2);
        NoticeView r3 = this.h;
        if (r3 == null) goto L6;
        r3.s(true);
        return;
    }
}
