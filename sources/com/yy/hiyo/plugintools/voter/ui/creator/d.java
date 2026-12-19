package com.yy.hiyo.plugintools.voter.ui.creator;

import android.annotation.SuppressLint;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import com.live.party.R;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class d extends BaseAdapter {

    @NotNull
    private final Context a;

    @NotNull
    private final List<Integer> b;

    @NotNull
    private final String c;

    public static final class a {

        @Nullable
        private TextView a;

        public a() {
        }

        @Nullable
        public final TextView a() {
            return this.a;
        }

        public final void b(@Nullable TextView r1) {
            this.a = r1;
        }
    }

    public d(@NotNull Context r2, @NotNull List<Integer> r3, @NotNull String r4) {
        Intrinsics.checkNotNullParameter(r2, "context");
        Intrinsics.checkNotNullParameter(r3, "list");
        Intrinsics.checkNotNullParameter(r4, "unit");
        this.a = r2;
        this.b = r3;
        this.c = r4;
    }

    @Nullable
    public Integer a(int r1) {
        return null;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return Integer.MAX_VALUE;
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
    @SuppressLint({"SetTextI18n"})
    @NotNull
    public View getView(int r5, @Nullable View r6, @NotNull ViewGroup r7) {
        Intrinsics.checkNotNullParameter(r7, "parent");
        if (this.b.size() <= 0) goto L5;
        int r8 = r5 % this.b.size();
    L6:
        TextView r9 = null;
        if (r6 != null) goto L9;
        a r10 = new a();
        View r0 = LayoutInflater.from(this.a).inflate(R.layout.layout_picker_list_item, null);
        View r1 = r0.findViewById(R.id.f849tv);
        Intrinsics.f(r1, "null cannot be cast to non-null type android.widget.TextView");
        r10.b((TextView) r1);
        r0.setTag(r10);
    L11:
        if (this.b.size() > 0) goto L13;
    L20:
        Intrinsics.e(r0);
        return r0;
    L13:
        if (r8 >= this.b.size()) goto L20;
        int r11 = this.b.get(r8).intValue();
        if (r10 == null) goto L17;
        r9 = r10.a();
    L17:
        if (r9 == null) goto L20;
        r9.setText(r11 + this.c);
        goto L20
    L9:
        r0 = r6;
        r10 = (a) r6.getTag();
        goto L11
    L5:
        r8 = 0;
        goto L6
    }
}
