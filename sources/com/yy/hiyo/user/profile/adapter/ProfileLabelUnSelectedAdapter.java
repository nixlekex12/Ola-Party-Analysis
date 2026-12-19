package com.yy.hiyo.user.profile.adapter;

import com.chad.library.adapter.base.BaseMultiItemQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.live.party.R;
import com.yy.appbase.unifyconfig.config.data.ProfileLabel;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class ProfileLabelUnSelectedAdapter extends BaseMultiItemQuickAdapter<ProfileLabel, BaseViewHolder> {
    public ProfileLabelUnSelectedAdapter(@NotNull List<? extends ProfileLabel> r2) {
        Intrinsics.checkNotNullParameter(r2, "dataList");
        super(r2);
        addItemType(0, R.layout.layout_profile_label_title_item);
        addItemType(1, R.layout.layout_profile_label_selected_item);
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    public /* bridge */ /* synthetic */ void convert(BaseViewHolder r1, Object r2) {
        r(r1, (ProfileLabel) r2);
    }

    protected void r(@NotNull BaseViewHolder r4, @Nullable ProfileLabel r5) {
        Intrinsics.checkNotNullParameter(r4, "helper");
        StringBuilder r0 = new StringBuilder();
        r0.append(' ');
        if (r5 == null) goto L5;
        String r2 = r5.getName();
    L6:
        r0.append(r2);
        r0.append(' ');
        r4.setText(R.id.tvText, r0.toString());
        boolean r1 = true;
        if (r5 != null) goto L9;
    L11:
        r1 = false;
    L12:
        if (r1 == false) goto L15;
        r4.setVisible(R.id.ivDelete, false);
        return;
    L15:
        return;
    L9:
        if (r5.getType() != 1) goto L11;
    L5:
        r2 = null;
        goto L6
    }
}
