package com.yy.hiyo.bbs.bussiness.tag.topicsquare.squares;

import android.annotation.SuppressLint;
import android.view.View;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.x0;
import com.yy.base.utils.x1;
import com.yy.hiyo.bbs.base.bean.TagBean;
import com.yy.hiyo.bbs.databinding.o2;
import com.yy.weight.image.RoundImageView;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
final class o extends BaseItemBinder.ViewHolder<TagBean> {

    @NotNull
    private final o2 b;
    private final boolean c;

    @Nullable
    private final i d;
    private final boolean f;
    public Function1<? super TagBean, Unit> g;
    private final String h;

    @NotNull
    private final RoundImageView i;

    @NotNull
    private final RecycleImageView j;

    @NotNull
    private final YYTextView k;

    @NotNull
    private final YYTextView l;

    @NotNull
    private final RecycleImageView m;

    @SourceDebugExtension
    public static final class a implements Runnable {
        final /* synthetic */ TagBean a;
        final /* synthetic */ o b;

        public a(TagBean r1, o r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.a.setVisited();
            o.t(this.b, this.a);
        }
    }

    public o(@NotNull o2 r2, boolean r3, @Nullable i r4, boolean r5) {
        Intrinsics.checkNotNullParameter(r2, "itemBinding");
        super(r2.b());
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
        this.h = x1.s(48);
        RoundImageView r6 = r2.c;
        Intrinsics.checkNotNullExpressionValue(r6, "itemBinding.iconView");
        this.i = r6;
        RecycleImageView r7 = r2.d;
        Intrinsics.checkNotNullExpressionValue(r7, "itemBinding.selectedIcon");
        this.j = r7;
        YYTextView r8 = r2.g;
        Intrinsics.checkNotNullExpressionValue(r8, "itemBinding.tagText");
        this.k = r8;
        YYTextView r9 = r2.f;
        Intrinsics.checkNotNullExpressionValue(r9, "itemBinding.subTitle");
        this.l = r9;
        RecycleImageView r10 = r2.b;
        Intrinsics.checkNotNullExpressionValue(r10, "itemBinding.groupIcon");
        this.m = r10;
    }

    public static /* synthetic */ void s(o r0, TagBean r1, View r2) {
        w(r0, r1, r2);
    }

    public static final /* synthetic */ void t(o r0, TagBean r1) {
        r0.z(r1);
    }

    private static final void w(o r0, TagBean r1, View r2) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        Intrinsics.checkNotNullParameter(r1, "$data");
        r0.u().invoke(r1);
        com.yy.base.taskexecutor.u.X(new a(r1, r0), 0);
    }

    private final void y(TagBean r4) {
        String r1 = null;
        if (this.f == false) goto L14;
        String r5 = r4.getMId();
        i r0 = this.d;
        if (r0 == null) goto L10;
        TagBean r2 = r0.getSelectedItem();
        if (r2 == null) goto L10;
        r1 = r2.getMId();
    L10:
        if (Intrinsics.c(r5, r1) == false) goto L12;
        this.itemView.setBackgroundColor(x0.b(R.color.color_FFF8E5));
        RecycleImageView r6 = this.j;
        int r3 = R.drawable.bbs_icon_tag_selected;
    L21:
        com.yy.weight.extensions.k.r(r6, r3);
        com.yy.weight.extensions.k.Y(this.j);
        return;
    L12:
        com.yy.weight.extensions.k.E(this.j);
        this.itemView.setBackgroundColor(x0.b(R.color.white));
        return;
    L14:
        if (this.c == false) goto L22;
        RecycleImageView r7 = this.j;
        String r8 = r4.getMId();
        i r9 = this.d;
        if (r9 == null) goto L20;
        TagBean r10 = r9.getSelectedItem();
        if (r10 == null) goto L20;
        r1 = r10.getMId();
    L20:
        r7.setSelected(Intrinsics.c(r8, r1));
        r6 = this.j;
        r3 = R.drawable.bbs_icon_tag_selector;
        goto L21
    L22:
        com.yy.weight.extensions.k.E(this.j);
    }

    private final void z(TagBean r10) {
        YYTextView r0 = this.l;
        if (r10.getMNewPost() <= 0) goto L9;
        Object[] r2 = new Object[1];
        if (r10.getMNewPost() >= 99) goto L7;
        String r11 = String.valueOf(r10.getMNewPost());
    L8:
        r2[0] = r11;
        String r12 = x0.l(R.string.title_bbs_tag_square_item_new_posts, r2);
    L10:
        r0.setText(r12);
        return;
    L7:
        r11 = "99+";
        goto L8
    L9:
        r12 = x0.l(R.string.title_bbs_tag_square_item_post_follow, new Object[]{Long.valueOf(Math.max(0, r10.getMTotalPost())), Long.valueOf(Math.max(0, r10.getMFansNum()))});
        goto L10
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(TagBean r1) {
        v(r1);
    }

    @NotNull
    public final Function1<TagBean, Unit> u() {
        Function1 r0 = this.g;
        if (r0 == null) goto L5;
        return r0;
    L5:
        Intrinsics.x("onClickListener");
        return null;
    }

    @SuppressLint({"SetTextI18n"})
    public void v(@NotNull final TagBean r6) {
        Intrinsics.checkNotNullParameter(r6, RemoteMessageConst.DATA);
        super.setData(r6);
        com.yy.weight.extensions.k.t(this.i, r6.getMImage() + this.h, R.mipmap.ic_launcher);
        this.k.setText('#' + r6.getMText());
        z(r6);
        y(r6);
        if (com.yy.hiyo.bbs.base.bean.x0.a.a(r6.getMode(), 2) == false) goto L5;
        com.yy.weight.extensions.k.Y(this.m);
    L6:
        this.itemView.setOnClickListener(new n(this, r6));
        return;
    L5:
        com.yy.weight.extensions.k.E(this.m);
        goto L6
    }

    public final void x(@NotNull Function1<? super TagBean, Unit> r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.g = r2;
    }
}
