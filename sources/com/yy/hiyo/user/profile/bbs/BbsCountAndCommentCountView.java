package com.yy.hiyo.user.profile.bbs;

import android.content.Context;
import android.view.View;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.h0;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.x0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public final class BbsCountAndCommentCountView extends YYConstraintLayout {

    @NotNull
    private final YYTextView d;

    @NotNull
    private final YYTextView f;

    @NotNull
    private final RecycleImageView g;

    @NotNull
    private String h;

    public BbsCountAndCommentCountView(@NotNull Context r7) {
        Intrinsics.checkNotNullParameter(r7, "context");
        super(r7);
        this.h = "";
        View.inflate(r7, R.layout.view_bbs_count_and_comment_count, this);
        setBackgroundColor(x0.b(R.color.color_fafafa));
        View r8 = findViewById(R.id.post_count_tv);
        Intrinsics.checkNotNullExpressionValue(r8, "findViewById(R.id.post_count_tv)");
        this.d = (YYTextView) r8;
        View r9 = findViewById(R.id.comment_count_tv);
        Intrinsics.checkNotNullExpressionValue(r9, "findViewById(R.id.comment_count_tv)");
        this.f = (YYTextView) r9;
        View r10 = findViewById(R.id.arrow_iv);
        Intrinsics.checkNotNullExpressionValue(r10, "findViewById(R.id.arrow_iv)");
        this.g = (RecycleImageView) r10;
        com.yy.weight.extensions.k.k(this, 0, new AnonymousClass1(this), 1, null);
    }

    public static final /* synthetic */ void r3(BbsCountAndCommentCountView r0) {
        r0.s3();
    }

    private final void s3() {
        if (kotlin.text.h.C(this.h) == false) goto L5;
        return;
    L5:
        ((h0) ServiceManagerProxy.getService(h0.class)).sw(this.h, "");
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20036879").p("function_id", "click_its_good_comment"));
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void t3(long r3) {
        this.d.setText(x0.l(R.string.title_profile_all_posts, new Object[]{Long.valueOf(r3)}));
    }

    public final void u3(@NotNull com.yy.hiyo.bbs.base.bean.d r8) {
        Intrinsics.checkNotNullParameter(r8, RemoteMessageConst.DATA);
        t3(r8.c());
        long r0 = r8.a();
        if (r0 <= 0) goto L5;
        com.yy.weight.extensions.k.Y(this.f);
        com.yy.weight.extensions.k.Y(this.g);
        this.f.setText(x0.l(R.string.title_profile_bbs_quality_comments, new Object[]{Long.valueOf(r0)}));
        setClickable(true);
    L6:
        this.h = r8.b();
        return;
    L5:
        com.yy.weight.extensions.k.E(this.f);
        com.yy.weight.extensions.k.E(this.g);
        setClickable(false);
        goto L6
    }
}
