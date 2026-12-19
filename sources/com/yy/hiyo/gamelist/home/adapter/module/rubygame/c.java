package com.yy.hiyo.gamelist.home.adapter.module.rubygame;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import com.live.party.R;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class c extends BaseAdapter {

    @NotNull
    private final ArrayList<d> a;

    public final class a {

        @NotNull
        private final TextView a;

        @NotNull
        private final TextView b;
        final /* synthetic */ c c;

        public a(@NotNull c r2, @NotNull TextView r3, TextView r4) {
            Intrinsics.checkNotNullParameter(r3, "tvNickname");
            Intrinsics.checkNotNullParameter(r4, "tvInfo");
            this.c = r2;
            this.a = r3;
            this.b = r4;
        }

        @NotNull
        public final TextView a() {
            return this.b;
        }

        @NotNull
        public final TextView b() {
            return this.a;
        }
    }

    public c() {
        this.a = new ArrayList();
    }

    @NotNull
    public d a(int r2) {
        d r3 = this.a.get(r2);
        Intrinsics.checkNotNullExpressionValue(r3, "mDataList[position]");
        return r3;
    }

    public final void b(@NotNull ArrayList<d> r2) {
        Intrinsics.checkNotNullParameter(r2, "list");
        if (r2.size() > 0) goto L5;
        return;
    L5:
        this.a.clear();
        this.a.addAll(r2);
        notifyDataSetChanged();
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.a.size();
    }

    @Override // android.widget.Adapter
    public /* bridge */ /* synthetic */ Object getItem(int r1) {
        return a(r1);
    }

    @Override // android.widget.Adapter
    public long getItemId(int r3) {
        return r3;
    }

    @Override // android.widget.Adapter
    @NotNull
    public View getView(int r4, @Nullable View r5, @Nullable ViewGroup r6) {
        if (r5 != null) goto L7;
        if (r6 == null) goto L5;
        Context r7 = r6.getContext();
    L6:
        r5 = LayoutInflater.from(r7).inflate(R.layout.home_ruby_game_title_flipper_layout, r6, false);
        View r0 = r5.findViewById(R.id.mTvNickname);
        Intrinsics.checkNotNullExpressionValue(r0, "view.findViewById(R.id.mTvNickname)");
        View r1 = r5.findViewById(R.id.mTvInfo);
        Intrinsics.checkNotNullExpressionValue(r1, "view.findViewById(R.id.mTvInfo)");
        a r8 = new a(this, (TextView) r0, (TextView) r1);
        r5.setTag(r8);
    L8:
        d r9 = this.a.get(r4);
        Intrinsics.checkNotNullExpressionValue(r9, "mDataList[position]");
        d r10 = r9;
        r8.b().setText(r10.b());
        r8.a().setText(r10.a());
        Intrinsics.checkNotNullExpressionValue(r5, "itemView");
        return r5;
    L5:
        r7 = null;
        goto L6
    L7:
        Object r11 = r5.getTag();
        Intrinsics.f(r11, "null cannot be cast to non-null type com.yy.hiyo.gamelist.home.adapter.module.rubygame.RubyGameTitleAdapter.VH");
        r8 = (a) r11;
        goto L8
    }
}
