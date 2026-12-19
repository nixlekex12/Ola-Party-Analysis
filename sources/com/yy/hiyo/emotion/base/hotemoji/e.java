package com.yy.hiyo.emotion.base.hotemoji;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import com.hiyo.hgimage.api.ImageData;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.imageloader.g;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.h;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@SourceDebugExtension
public final class e extends BaseItemBinder.ViewHolder<a> {

    @Nullable
    private View.OnClickListener b;

    public e(@NotNull View r2) {
        Intrinsics.checkNotNullParameter(r2, "itemView");
        super(r2);
    }

    public static /* synthetic */ void s(e r0, View r1) {
        u(r0, r1);
    }

    private static final void u(e r1, View r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        View.OnClickListener r3 = r1.b;
        if (r3 == null) goto L6;
        r3.onClick(r2);
        return;
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(a r1) {
        t(r1);
    }

    public void t(@NotNull a r8) {
        Intrinsics.checkNotNullParameter(r8, RemoteMessageConst.DATA);
        super.setData(r8);
        RecycleImageView r0 = (RecycleImageView) this.itemView.findViewById(R.id.mEmojiView);
        this.itemView.findViewById(R.id.mClickLayout).setOnClickListener(new d(this));
        Drawable r1 = x0.e(R.drawable.icon_default_photo);
        String r2 = r8.c;
        Intrinsics.checkNotNullExpressionValue(r2, "data.url");
        boolean r3 = h.y(r2, "gif", false, 2, null);
        ImageData.c r9 = g.s0(r0, r8.c);
        if (r3 == false) goto L5;
        ImageData.Builder<Drawable> r10 = r9.g(true).d(true).i(r1).q(r1).C(new com.bumptech.glide.load.resource.bitmap.e[]{new com.yy.base.imageloader.transform.c(3)});
    L6:
        r10.m();
        int r11 = (w0.j(this.itemView.getContext()) - w0.d(15.0f)) / 4;
        View r4 = this.itemView;
        Intrinsics.checkNotNullExpressionValue(r4, "itemView");
        ViewGroup.LayoutParams r5 = r4.getLayoutParams();
        if (r5 == null) goto L11;
        r5.width = r11;
        r5.height = r11;
        r4.setLayoutParams(r5);
        return;
    L11:
        throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
    L5:
        r10 = r9.i(r1).q(r1).C(new com.bumptech.glide.load.resource.bitmap.e[]{new com.yy.base.imageloader.transform.c(w0.d(3.0f))});
        goto L6
    }

    public final void v(@Nullable View.OnClickListener r1) {
        this.b = r1;
    }
}
