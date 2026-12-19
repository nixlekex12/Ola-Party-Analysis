package com.yy.hiyo.channel.creator.widget;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AnimationUtils;
import android.widget.BaseAdapter;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.p1;
import com.yy.base.utils.x0;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.r;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class j extends com.yy.framework.core.ui.l implements View.OnClickListener {

    @NotNull
    private final com.yy.hiyo.channel.creator.base.databinding.a a;

    @Nullable
    private View b;
    private int c;

    @NotNull
    private b d;

    @Nullable
    private a f;

    public interface a {
        void a(int r1);
    }

    public final class b extends BaseAdapter {

        @NotNull
        private List<Long> a;
        final /* synthetic */ j b;

        public b(@NotNull j r2, List<Long> r3) {
            Intrinsics.checkNotNullParameter(r3, "list");
            this.b = r2;
            r.m();
            this.a = r3;
        }

        @NotNull
        public final List<Long> a() {
            return this.a;
        }

        public final void b(@NotNull List<Long> r2) {
            Intrinsics.checkNotNullParameter(r2, "<set-?>");
            this.a = r2;
        }

        @Override // android.widget.Adapter
        public int getCount() {
            return Integer.MAX_VALUE;
        }

        @Override // android.widget.Adapter
        @Nullable
        public Object getItem(int r1) {
            return null;
        }

        @Override // android.widget.Adapter
        public long getItemId(int r3) {
            return r3;
        }

        @Override // android.widget.Adapter
        @NotNull
        public View getView(int r5, @Nullable View r6, @NotNull ViewGroup r7) {
            Intrinsics.checkNotNullParameter(r7, "parent");
            int r8 = r5 % this.a.size();
            TextView r9 = null;
            if (r6 != null) goto L5;
            c r10 = new c(this.b);
            View r0 = LayoutInflater.from(this.b.getContext()).inflate(R.layout.level_picker_list_item, null);
            View r1 = r0.findViewById(R.id.f849tv);
            Intrinsics.f(r1, "null cannot be cast to non-null type android.widget.TextView");
            r10.b((TextView) r1);
            r0.setTag(r10);
        L7:
            if (this.b.getStringId() <= (-1)) goto L13;
            if (r10 == null) goto L10;
            r9 = r10.a();
        L10:
            if (r9 == null) goto L19;
            String r11 = p1.o(x0.l(this.b.getStringId(), new Object[]{this.a.get(r8)}), new Object[0]);
        L18:
            r9.setText(r11);
        L19:
            Intrinsics.e(r0);
            return r0;
        L13:
            if (r10 == null) goto L15;
            r9 = r10.a();
        L15:
            if (r9 == null) goto L19;
            r11 = String.valueOf(this.a.get(r8).longValue());
            goto L18
        L5:
            r0 = r6;
            r10 = (c) r6.getTag();
            goto L7
        }
    }

    public final class c {

        @Nullable
        private TextView a;
        final /* synthetic */ j b;

        public c(j r1) {
            this.b = r1;
        }

        @Nullable
        public final TextView a() {
            return this.a;
        }

        public final void b(@Nullable TextView r1) {
            this.a = r1;
        }
    }

    public j(@NotNull Context r6) {
        Intrinsics.checkNotNullParameter(r6, "context");
        super(r6);
        Context r2 = getContext();
        Intrinsics.checkNotNullExpressionValue(r2, "context");
        LayoutInflater r3 = LayoutInflater.from(r2);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r3, "from(context)");     // Catch: Exception -> L5
        com.yy.hiyo.channel.creator.base.databinding.a r0 = com.yy.hiyo.channel.creator.base.databinding.a.c(r3, this, false);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r0, "bindingInflate(\n        …inding::inflate\n        )");
        this.a = r0;
        this.c = -1;
        this.d = new b(this, new ArrayList());
        createView(r6);
        setCanHideOutside(false);
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r2, e);
        LayoutInflater r4 = LayoutInflater.from(r2);
        Intrinsics.checkNotNullExpressionValue(r4, "from(context)");
        r0 = com.yy.hiyo.channel.creator.base.databinding.a.c(r4, this, false);
        goto L7
    }

    public static /* synthetic */ void U(j r0, View r1) {
        V(r0, r1);
    }

    private static final void V(j r2, View r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        a r4 = r2.f;
        if (r4 == null) goto L5;
        r4.a(r2.a.b.b(r2.d.a().size()));
    L5:
        r2.hide(false);
    }

    private final void createView(Context r3) {
        setShowAnim(AnimationUtils.loadAnimation(r3, R.anim.dialog_bottom_in));
        setHideAnim(AnimationUtils.loadAnimation(r3, R.anim.dialog_bottom_out));
        this.b = this.a.b();
        RelativeLayout.LayoutParams r4 = new RelativeLayout.LayoutParams(-1, -2);
        r4.addRule(12);
        setContent(this.b, r4);
        this.a.b.setAdapter(this.d);
        this.a.b.setShowCount(5);
        this.a.b.setSelection(1);
        this.a.b.setClickable(false);
        YYTextView r5 = this.a.c;
        if (r5 == null) goto L6;
        r5.setOnClickListener(new i(this));
        return;
    }

    @Nullable
    public final a getMCallback() {
        return this.f;
    }

    public final int getStringId() {
        return this.c;
    }

    @Nullable
    public final View getView() {
        return this.b;
    }

    @Override // com.yy.framework.core.ui.l, com.yy.base.memoryrecycle.views.YYRelativeLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(@NotNull View r2) {
        Intrinsics.checkNotNullParameter(r2, "v");
    }

    public final void setData(@NotNull List<Long> r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
        this.d.b(r2);
        this.d.notifyDataSetChanged();
    }

    public final void setMCallback(@Nullable a r1) {
        this.f = r1;
    }

    public final void setSelection(long r2) {
        this.a.b.e(Long.valueOf(r2), this.d.a().size());
    }

    public final void setStringId(int r1) {
        this.c = r1;
    }

    public final void setTitle(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "title");
        YYTextView r0 = this.a.d;
        if (r0 == null) goto L7;
        r0.setText(r2);
        return;
    }

    public final void setView(@Nullable View r1) {
        this.b = r1;
    }
}
