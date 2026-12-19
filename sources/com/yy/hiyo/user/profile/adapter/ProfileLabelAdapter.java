package com.yy.hiyo.user.profile.adapter;

import android.view.View;
import android.widget.TextView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.live.party.R;
import com.yy.appbase.unifyconfig.config.data.ProfileLabel;
import com.yy.weight.extensions.k;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class ProfileLabelAdapter extends BaseQuickAdapter<ProfileLabel, BaseViewHolder> {
    public ProfileLabelAdapter(@NotNull List<? extends ProfileLabel> r2) {
        Intrinsics.checkNotNullParameter(r2, "dataList");
        super(R.layout.layout_profile_label_owner_item, r2);
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    public /* bridge */ /* synthetic */ void convert(BaseViewHolder r1, ProfileLabel r2) {
        r(r1, r2);
    }

    protected void r(@NotNull BaseViewHolder r9, @Nullable ProfileLabel r10) {
        Intrinsics.checkNotNullParameter(r9, "helper");
        String r0 = null;
        if (r10 == null) goto L5;
        String r1 = r10.getName();
    L7:
        if (Intrinsics.c("+", r1) == false) goto L10;
        r9.setVisible(R.id.iconLayout, true);
        r9.setVisible(R.id.tvGuestText, false);
        int r11 = R.drawable.icon_expand;
    L9:
        r9.setImageResource(R.id.icon, r11);
        return;
    L10:
        if (r10 == null) goto L12;
        String r2 = r10.getName();
    L14:
        if (Intrinsics.c("-", r2) == false) goto L16;
        r9.setVisible(R.id.iconLayout, true);
        r9.setVisible(R.id.tvGuestText, false);
        r11 = R.drawable.icon_shrink;
        goto L9
    L16:
        r9.setVisible(R.id.iconLayout, false);
        r9.setVisible(R.id.tvGuestText, true);
        if (r10 == null) goto L19;
        r0 = r10.getName();
    L19:
        r9.setText(R.id.tvGuestText, r0);
        View r12 = r9.getView(R.id.tvGuestText);
        Intrinsics.checkNotNullExpressionValue(r12, "helper.getView<TextView>(R.id.tvGuestText)");
        k.T((TextView) r12);
        return;
    L12:
        r2 = null;
        goto L14
    L5:
        r1 = null;
        goto L7
    }
}
