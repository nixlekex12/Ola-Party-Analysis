package com.yy.hiyo.bbs.bussiness.post.postdetail.viewholder;

import androidx.recyclerview.widget.RecyclerView;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.hiyo.bbs.bussiness.post.postdetail.bean.LikeAndComment;
import com.yy.hiyo.bbs.bussiness.post.postdetail.f;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class b extends BaseItemBinder.ViewHolder<LikeAndComment> implements com.yy.hiyo.bbs.bussiness.post.postdetail.widget.b {

    @NotNull
    private final f b;

    public b(@NotNull f r2) {
        Intrinsics.checkNotNullParameter(r2, "view");
        super(r2);
        this.b = r2;
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postdetail.widget.b
    @Nullable
    public RecyclerView n() {
        return this.b.getCurrRecyclerView();
    }
}
