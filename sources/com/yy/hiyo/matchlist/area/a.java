package com.yy.hiyo.matchlist.area;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.SectionIndexer;
import android.widget.TextView;
import com.live.party.R;
import com.yy.base.utils.p1;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class a extends BaseAdapter implements SectionIndexer {

    @NotNull
    public static final C2080a c = null;

    @NotNull
    private static final String d = null;

    @NotNull
    private final Context a;

    @NotNull
    private final List<com.yy.hiyo.matchlistbase.screening.a> b;

    /* JADX INFO: renamed from: com.yy.hiyo.matchlist.area.a$a, reason: collision with other inner class name */
    public static final class C2080a {
        private C2080a() {
        }

        public /* synthetic */ C2080a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        c = new C2080a(null);
        d = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
    }

    public a(@NotNull Context r2, @NotNull List<com.yy.hiyo.matchlistbase.screening.a> r3) {
        Intrinsics.checkNotNullParameter(r2, "context");
        Intrinsics.checkNotNullParameter(r3, "list");
        this.a = r2;
        this.b = r3;
    }

    @NotNull
    public String[] a() {
        String r0 = d;
        String[] r1 = new String[r0.length()];
        int r2 = r0.length();
        int r3 = 0;
    L3:
        if (r3 >= r2) goto L5;
        r1[r3] = String.valueOf(d.charAt(r3));
        r3 = r3 + 1;
        goto L3
    L5:
        return r1;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.b.size();
    }

    @Override // android.widget.Adapter
    @Nullable
    public Object getItem(int r2) {
        if (r2 < this.b.size()) goto L7;
        return null;
    L7:
        return this.b.get(r2);
    }

    @Override // android.widget.Adapter
    public long getItemId(int r3) {
        return r3;
    }

    @Override // android.widget.SectionIndexer
    public int getPositionForSection(int r6) {
        String r7 = a()[r6];
        Intrinsics.f(r7, "null cannot be cast to non-null type kotlin.String");
        char r8 = r7.charAt(0);
        int r1 = this.b.size();
        int r2 = 0;
    L3:
        if (r2 >= r1) goto L8;
        com.yy.hiyo.matchlistbase.screening.a r3 = this.b.get(r2);
        if (p1.n(String.valueOf(r8), String.valueOf(r3.b().charAt(0))) == true) goto L6;
        r2 = r2 + 1;
        goto L3
    L6:
        return r2;
    L8:
        return 0;
    }

    @Override // android.widget.SectionIndexer
    public int getSectionForPosition(int r1) {
        return 0;
    }

    @Override // android.widget.SectionIndexer
    public /* bridge */ /* synthetic */ Object[] getSections() {
        return a();
    }

    @Override // android.widget.Adapter
    @Nullable
    public View getView(int r4, @Nullable View r5, @Nullable ViewGroup r6) {
        if (r5 != null) goto L4;
        d r7 = new d();
        View r8 = LayoutInflater.from(this.a).inflate(R.layout.item_view_all_area_city, null);
        View r0 = r8.findViewById(R.id.cityName);
        Intrinsics.f(r0, "null cannot be cast to non-null type android.widget.TextView");
        r7.b((TextView) r0);
        r8.setTag(r7);
    L5:
        TextView r9 = r7.a();
        if (r9 == null) goto L9;
        r9.setText(this.b.get(r4).b());
    L9:
        return r8;
    L4:
        Object r10 = r5.getTag();
        Intrinsics.f(r10, "null cannot be cast to non-null type com.yy.hiyo.matchlist.area.ViewHolder");
        d r11 = (d) r10;
        r8 = r5;
        r7 = r11;
        goto L5
    }
}
