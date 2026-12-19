package com.yy.hiyo.emotion.base.customemoji.edit;

import android.view.View;
import android.view.ViewGroup;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.utils.w0;
import com.yy.hiyo.camera.base.ablum_select.mulitablumselect.internal.ui.widget.CheckView;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@SourceDebugExtension
public final class l extends BaseItemBinder.a<b> {

    @Nullable
    private View.OnClickListener b;

    public l(@NotNull View r2) {
        Intrinsics.checkNotNullParameter(r2, "itemView");
        super(r2);
    }

    public static /* synthetic */ void v(b r0, l r1, View r2) {
        y(r0, r1, r2);
    }

    private static final void y(b r1, l r2, View r3) {
        Intrinsics.checkNotNullParameter(r1, "$data");
        Intrinsics.checkNotNullParameter(r2, "this$0");
        if (r1.b() == false) goto L5;
    L6:
        View.OnClickListener r4 = r2.b;
        if (r4 == null) goto L11;
        r4.onClick(r3);
        return;
    L11:
        return;
    L5:
        if (r1.c() == true) goto L6;
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        x((b) r1);
    }

    public final void w(@NotNull View.OnClickListener r2) {
        Intrinsics.checkNotNullParameter(r2, "l");
        this.b = r2;
    }

    public void x(@NotNull final b r5) {
        Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.DATA);
        super.setData(r5);
        int r0 = w0.j(this.itemView.getContext()) / 4;
        View r1 = this.itemView;
        Intrinsics.checkNotNullExpressionValue(r1, "itemView");
        ViewGroup.LayoutParams r2 = r1.getLayoutParams();
        if (r2 == null) goto L21;
        r2.height = r0;
        r2.width = r0;
        r1.setLayoutParams(r2);
        com.yy.base.imageloader.g.K((RecycleImageView) this.itemView.findViewById(R.id.mCustomEmojiView), r5.a().url, R.drawable.icon_default_photo);
        CheckView r3 = (CheckView) this.itemView.findViewById(R.id.mEmojiCheckView);
        r3.setCountable(false);
        r3.setOnClickListener(new k(r5, this));
        if (r5.b() == false) goto L10;
        Intrinsics.checkNotNullExpressionValue(r3, "mCheckView");
        if (r3.getVisibility() == 0) goto L9;
        r3.setVisibility(0);
    L9:
        r3.setChecked(false);
        return;
    L10:
        boolean r6 = r5.c();
        Intrinsics.checkNotNullExpressionValue(r3, "mCheckView");
        if (r6 == false) goto L17;
        if (r3.getVisibility() == 0) goto L15;
        r3.setVisibility(0);
    L15:
        r3.setChecked(true);
        return;
    L17:
        if (r3.getVisibility() == 8) goto L24;
        r3.setVisibility(8);
        return;
    L24:
        return;
    L21:
        throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
    }
}
