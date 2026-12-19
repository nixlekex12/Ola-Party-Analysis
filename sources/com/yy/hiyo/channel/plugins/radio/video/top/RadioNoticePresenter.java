package com.yy.hiyo.channel.plugins.radio.video.top;

import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.yy.base.utils.w0;
import com.yy.hiyo.channel.component.announcement.NoticePresenter;
import com.yy.hiyo.channel.component.announcement.ui.NoticeView;
import com.yy.weight.YYPlaceHolderView;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public class RadioNoticePresenter extends NoticePresenter {
    public RadioNoticePresenter() {
    }

    public static /* synthetic */ void Ff(RadioNoticePresenter r0, View r1) {
        Hf(r0, r1);
    }

    private static final void Hf(RadioNoticePresenter r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.vf();
    }

    public void Gf(boolean r4) {
        NoticeView r0 = this.h;
        if (r0 == null) goto L9;
        ViewGroup.LayoutParams r1 = r0.getLayoutParams();
        Intrinsics.f(r1, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        ConstraintLayout.LayoutParams r2 = (ConstraintLayout.LayoutParams) r1;
        if (r4 == true) goto L7;
        r2.setMarginEnd(w0.d(10.0f));
    L7:
        r0.setLayoutParams(r2);
        return;
    }

    @Override // com.yy.hiyo.channel.component.announcement.NoticePresenter, com.yy.hiyo.channel.cbase.context.e
    public void ta(@NotNull View r3) {
        Intrinsics.checkNotNullParameter(r3, "container");
        if ((r3 instanceof YYPlaceHolderView) == false) goto L6;
        YYPlaceHolderView r4 = (YYPlaceHolderView) r3;
        NoticeView r0 = new NoticeView(r4.getContext());
        this.h = r0;
        Intrinsics.e(r0);
        r4.c(r0);
    L13:
        NoticeView r5 = this.h;
        if (r5 == null) goto L16;
        r5.setClickListener(new a(this));
    L16:
        Gf(com.yy.hiyo.channel.plugins.radio.i.a.b(getChannel().R2().yf().isVideoMode()));
        Ef();
        return;
    L6:
        if (ff() == true) goto L8;
        return;
    L8:
        if (this.h == null) goto L11;
        return;
    L11:
        if ((r3 instanceof NoticeView) == false) goto L13;
        this.h = (NoticeView) r3;
        goto L13
    }
}
