package com.yy.hiyo.channel.pk;

import android.annotation.SuppressLint;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import com.live.party.R;
import com.yy.base.utils.x0;
import java.util.Arrays;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.d0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class f extends BaseAdapter {

    @NotNull
    private final Context a;

    @NotNull
    private final List<Integer> b;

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

    public f(@NotNull Context r2, @NotNull List<Integer> r3) {
        Intrinsics.checkNotNullParameter(r2, "context");
        Intrinsics.checkNotNullParameter(r3, "list");
        this.a = r2;
        this.b = r3;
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
    public View getView(int r6, @Nullable View r7, @NotNull ViewGroup r8) {
        Intrinsics.checkNotNullParameter(r8, "parent");
        if (this.b.size() <= 0) goto L5;
        int r9 = r6 % this.b.size();
    L6:
        TextView r10 = null;
        if (r7 != null) goto L9;
        a r11 = new a();
        View r1 = LayoutInflater.from(this.a).inflate(R.layout.layout_picker_list_item, null);
        View r2 = r1.findViewById(R.id.f849tv);
        Intrinsics.f(r2, "null cannot be cast to non-null type android.widget.TextView");
        r11.b((TextView) r2);
        r1.setTag(r11);
    L11:
        if (this.b.size() > 0) goto L13;
    L27:
        Intrinsics.e(r1);
        return r1;
    L13:
        if (r9 >= this.b.size()) goto L27;
        int r12 = this.b.get(r9).intValue();
        if (r12 <= 60) goto L21;
        if (r11 == null) goto L18;
        r10 = r11.a();
    L18:
        if (r10 == null) goto L27;
        String r13 = (r12 / 60) + ' ' + x0.k(R.string.tip_wemeet_minute);
    L26:
        r10.setText(r13);
        goto L27
    L21:
        if (r11 == null) goto L23;
        r10 = r11.a();
    L23:
        if (r10 == null) goto L27;
        d0 r14 = d0.a;
        String r15 = x0.k(R.string.tips_ktv_ending_coundown);
        Intrinsics.checkNotNullExpressionValue(r15, "getString(R.string.tips_ktv_ending_coundown)");
        r13 = String.format(r15, Arrays.copyOf(new Object[]{Integer.valueOf(r12)}, 1));
        Intrinsics.checkNotNullExpressionValue(r13, "format(format, *args)");
        goto L26
    L9:
        r1 = r7;
        r11 = (a) r7.getTag();
        goto L11
    L5:
        r9 = 0;
        goto L6
    }
}
