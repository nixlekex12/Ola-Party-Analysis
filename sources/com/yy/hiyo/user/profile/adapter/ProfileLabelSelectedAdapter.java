package com.yy.hiyo.user.profile.adapter;

import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.live.party.R;
import com.yy.appbase.unifyconfig.config.data.ProfileLabel;
import com.yy.base.utils.i;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class ProfileLabelSelectedAdapter extends BaseQuickAdapter<ProfileLabel, BaseViewHolder> {
    public ProfileLabelSelectedAdapter(@NotNull List<? extends ProfileLabel> r2) {
        Intrinsics.checkNotNullParameter(r2, "dataList");
        super(R.layout.layout_profile_label_selected_item, r2);
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    public /* bridge */ /* synthetic */ void convert(BaseViewHolder r1, ProfileLabel r2) {
        r(r1, r2);
    }

    protected void r(@NotNull BaseViewHolder r4, @Nullable ProfileLabel r5) {
        Intrinsics.checkNotNullParameter(r4, "helper");
        String r0 = null;
        if (r5 == null) goto L5;
        String r1 = r5.getName();
    L6:
        BaseViewHolder r2 = r4.setText(R.id.tvText, r1);
        if (r5 == null) goto L9;
        r0 = r5.getColor();
    L9:
        r2.setBackgroundColor(R.id.tvText, i.e(r0));
        com.yy.weight.press.c.b(r4.itemView);
        return;
    L5:
        r1 = null;
        goto L6
    }
}
