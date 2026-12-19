package com.yy.hiyo.channel.plugins.radio.debug;

import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYTextView;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class DebugInfoAdapter extends BaseQuickAdapter<a, BaseViewHolder> {

    @NotNull
    private List<a> i;

    public DebugInfoAdapter(@NotNull List<a> r2) {
        Intrinsics.checkNotNullParameter(r2, "datas");
        super(R.layout.item_radio_debug_info, r2);
        this.i = r2;
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    public /* bridge */ /* synthetic */ void convert(BaseViewHolder r1, a r2) {
        r(r1, r2);
    }

    protected void r(@NotNull BaseViewHolder r3, @Nullable a r4) {
        Intrinsics.checkNotNullParameter(r3, "helper");
        YYTextView r0 = (YYTextView) r3.getView(R.id.tvVideoDebugKey);
        YYTextView r5 = (YYTextView) r3.getView(R.id.tvVideoDebugValue);
        if (r4 == null) goto L6;
        r0.setText(r4.a());
        r5.setText(r4.b());
        return;
    }
}
