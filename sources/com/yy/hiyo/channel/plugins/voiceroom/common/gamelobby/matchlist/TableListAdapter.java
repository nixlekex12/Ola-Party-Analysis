package com.yy.hiyo.channel.plugins.voiceroom.common.gamelobby.matchlist;

import android.content.Context;
import com.chad.library.adapter.base.BaseViewHolder;
import com.chad.library.adapter.base.MultipleItemRvAdapter;
import com.yy.hiyo.channel.base.bean.x1;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class TableListAdapter extends MultipleItemRvAdapter<x1, BaseViewHolder> {

    @NotNull
    public static final a k = null;

    @NotNull
    private final Context i;
    private final int j;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        k = new a(null);
    }

    public TableListAdapter(@NotNull Context r2, @NotNull List<? extends x1> r3, int r4) {
        Intrinsics.checkNotNullParameter(r2, "context");
        Intrinsics.checkNotNullParameter(r3, "datas");
        super(r3);
        this.i = r2;
        this.j = r4;
        finishInitialize();
    }

    public /* synthetic */ TableListAdapter(Context r1, List r2, int r3, int r4, DefaultConstructorMarker r5) {
        if ((r4 & 4) == 0) goto L5;
        r3 = 0;
    L5:
        this(r1, r2, r3);
    }

    @Override // com.chad.library.adapter.base.MultipleItemRvAdapter
    public /* bridge */ /* synthetic */ int getViewType(x1 r1) {
        return r(r1);
    }

    protected int r(@Nullable x1 r3) {
        if (r3 != null) goto L5;
        return 0;
    L5:
        if ((r3 instanceof com.yy.hiyo.channel.plugins.voiceroom.common.gamelobby.entity.a) == false) goto L8;
        return 1;
    L8:
        if ((r3 instanceof com.yy.hiyo.channel.plugins.voiceroom.common.gamelobby.entity.b) == false) goto L13;
        return 2;
    L13:
        return 0;
    }

    @Override // com.chad.library.adapter.base.MultipleItemRvAdapter
    public void registerItemProvider() {
        this.mProviderDelegate.registerProvider(new com.yy.hiyo.channel.plugins.voiceroom.common.gamelobby.matchlist.challenge.a(this.i, this.j));
        this.mProviderDelegate.registerProvider(new com.yy.hiyo.channel.plugins.voiceroom.common.gamelobby.matchlist.match.a(this.i, this.j));
    }
}
