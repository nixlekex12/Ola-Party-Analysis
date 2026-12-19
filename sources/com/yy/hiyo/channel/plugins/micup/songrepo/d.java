package com.yy.hiyo.channel.plugins.micup.songrepo;

import android.animation.ObjectAnimator;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.base.utils.FontUtils;
import com.yy.base.utils.w0;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class d extends RecyclerView.Adapter<b> {

    @NotNull
    private final List<g> i;

    @Nullable
    private a j;

    public interface a {
        void Pb(@NotNull g r1);
    }

    public static final class b extends RecyclerView.a0 {

        @Nullable
        private TextView b;

        @Nullable
        private TextView c;

        public /* synthetic */ class a {
            public static final /* synthetic */ int[] a = null;

            static {
                int[] r0 = new int[SongRepoTag.values().length];
                r0[SongRepoTag.NEW.ordinal()] = 1;     // Catch: NoSuchFieldError -> L7
            L9:
                r0[SongRepoTag.HOT.ordinal()] = 2;     // Catch: NoSuchFieldError -> L8
            L5:
                a = r0;
            }
        }

        public b(@NotNull View r3) {
            Intrinsics.checkNotNullParameter(r3, "itemView");
            super(r3);
            this.b = (TextView) r3.findViewById(R.id.tv_name);
            this.c = (TextView) r3.findViewById(R.id.tv_tag);
            FontUtils.d(this.b, FontUtils.b(FontUtils.FontType.WenYueXinQingNianTi));
            r3.setOnTouchListener(new e(this));
        }

        public static /* synthetic */ boolean s(b r0, View r1, MotionEvent r2) {
            return t(r0, r1, r2);
        }

        private static final boolean t(b r2, View r3, MotionEvent r4) {
            Intrinsics.checkNotNullParameter(r2, "this$0");
            int r5 = r4.getAction();
            if (r5 != 0) goto L5;
            Intrinsics.checkNotNullExpressionValue(r3, "v");
            r2.u(r3);
            return false;
        L5:
            if (r5 != 1) goto L7;
        L9:
            Intrinsics.checkNotNullExpressionValue(r3, "v");
            r2.v(r3);
            return false;
        L7:
            if (r5 == 3) goto L9;
            return false;
        }

        private final void u(View r4) {
            r4.setPivotX(r4.getMeasuredWidth() / 2);
            r4.setPivotY(r4.getMeasuredHeight() / 2);
            ObjectAnimator r0 = com.yy.base.ani.g.b(r4, "scaleX", new float[]{1.0f, 0.9f});
            ObjectAnimator r5 = com.yy.base.ani.g.b(r4, "scaleY", new float[]{1.0f, 0.9f});
            r0.setDuration(50);
            r5.setDuration(50);
            r0.start();
            r5.start();
        }

        private final void v(View r8) {
            r8.setPivotX(r8.getMeasuredWidth() / 2);
            r8.setPivotY(r8.getMeasuredHeight() / 2);
            float r0 = r8.getScaleX();
            float r2 = r8.getScaleY();
            ObjectAnimator r3 = com.yy.base.ani.g.b(r8, "scaleX", new float[]{r0, 1.0f});
            ObjectAnimator r9 = com.yy.base.ani.g.b(r8, "scaleY", new float[]{r2, 1.0f});
            r3.setDuration(60);
            r9.setDuration(60);
            r3.start();
            r9.start();
        }

        public final void w(int r3, @NotNull g r4) {
            Intrinsics.checkNotNullParameter(r4, "songRepo");
            TextView r0 = this.b;
            if (r0 == null) goto L6;
            r0.setText(r4.b());
        L6:
            SongRepoTag r5 = r4.c();
            int r6 = a.a[r5.ordinal()];
            if (r6 != 1) goto L9;
            TextView r7 = this.c;
            if (r7 == null) goto L29;
            r7.setVisibility(0);
        L29:
            TextView r8 = this.c;
            if (r8 == null) goto L33;
            r8.setText("NEW");
        L33:
            TextView r9 = this.c;
            if (r9 == null) goto L37;
            int r1 = R.drawable.bg_song_repo_list_item_tag_new;
        L36:
            r9.setBackgroundResource(r1);
        L37:
            ViewGroup.LayoutParams r10 = this.itemView.getLayoutParams();
            Intrinsics.f(r10, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView.LayoutParams");
            RecyclerView.LayoutParams r11 = (RecyclerView.LayoutParams) r10;
            if (r3 <= 0) goto L40;
            ((ViewGroup.MarginLayoutParams) r11).topMargin = -w0.d(9.0f);
            return;
        L40:
            ((ViewGroup.MarginLayoutParams) r11).topMargin = 0;
            return;
        L9:
            if (r6 == 2) goto L14;
            TextView r12 = this.c;
            if (r12 == null) goto L37;
            r12.setVisibility(8);
            goto L37
        L14:
            TextView r13 = this.c;
            if (r13 == null) goto L18;
            r13.setVisibility(0);
        L18:
            TextView r14 = this.c;
            if (r14 == null) goto L22;
            r14.setText("HOT");
        L22:
            r9 = this.c;
            if (r9 == null) goto L37;
            r1 = R.drawable.bg_song_repo_list_item_tag_hot;
            goto L36
        }

        public final void x(@NotNull View.OnClickListener r2) {
            Intrinsics.checkNotNullParameter(r2, "listener");
            this.itemView.setOnClickListener(r2);
        }
    }

    public d() {
        this.i = new ArrayList();
    }

    public static /* synthetic */ void r(d r0, g r1, View r2) {
        t(r0, r1, r2);
    }

    private static final void t(d r0, g r1, View r2) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        Intrinsics.checkNotNullParameter(r1, "$itemData");
        a r3 = r0.j;
        if (r3 == null) goto L6;
        Intrinsics.e(r3);
        r3.Pb(r1);
        return;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.i.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.a0 r1, int r2) {
        s((b) r1, r2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public /* bridge */ /* synthetic */ RecyclerView.a0 onCreateViewHolder(ViewGroup r1, int r2) {
        return u(r1, r2);
    }

    public void s(@NotNull b r2, int r3) {
        Intrinsics.checkNotNullParameter(r2, "holder");
        final g r0 = this.i.get(r3);
        r2.w(r3, r0);
        r2.x(new c(this, r0));
    }

    public final void setData(@NotNull List<g> r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
        this.i.clear();
        this.i.addAll(r2);
        notifyDataSetChanged();
    }

    @NotNull
    public b u(@NotNull ViewGroup r3, int r4) {
        Intrinsics.checkNotNullParameter(r3, "parent");
        View r5 = LayoutInflater.from(r3.getContext()).inflate(R.layout.layout_song_repo_list_item_channel, r3, false);
        Intrinsics.checkNotNullExpressionValue(r5, "itemView");
        return new b(r5);
    }

    public final void v(@Nullable a r1) {
        this.j = r1;
    }
}
