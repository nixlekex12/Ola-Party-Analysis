package com.yy.hiyo.videorecord.view;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.SystemUtils;
import com.yy.hiyo.sticker.StickerData;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes9.dex */
public final class k extends RecyclerView.Adapter<b> {

    @NotNull
    private Context i;

    @NotNull
    private final List<StickerData> j;

    @Nullable
    private a k;

    public interface a {
        void a(@NotNull StickerData r1, int r2);
    }

    public static final class b extends RecyclerView.a0 {

        @NotNull
        private RecycleImageView b;

        @NotNull
        private YYTextView c;

        @NotNull
        private YYFrameLayout d;

        @NotNull
        private View f;

        @NotNull
        private YYImageView g;

        @NotNull
        private YYImageView h;

        @NotNull
        private final ObjectAnimator i;

        public b(@NotNull View r3) {
            Intrinsics.checkNotNullParameter(r3, "itemView");
            super(r3);
            View r0 = r3.findViewById(R.id.stickerIm);
            Intrinsics.checkNotNullExpressionValue(r0, "itemView.findViewById(R.id.stickerIm)");
            this.b = (RecycleImageView) r0;
            View r1 = r3.findViewById(R.id.stickerTv);
            Intrinsics.checkNotNullExpressionValue(r1, "itemView.findViewById(R.id.stickerTv)");
            this.c = (YYTextView) r1;
            View r2 = r3.findViewById(R.id.frameBg);
            Intrinsics.checkNotNullExpressionValue(r2, "itemView.findViewById(R.id.frameBg)");
            this.d = (YYFrameLayout) r2;
            View r4 = r3.findViewById(R.id.view_red_point);
            Intrinsics.checkNotNullExpressionValue(r4, "itemView.findViewById(R.id.view_red_point)");
            this.f = r4;
            View r5 = r3.findViewById(R.id.stickerDown);
            Intrinsics.checkNotNullExpressionValue(r5, "itemView.findViewById(R.id.stickerDown)");
            this.g = (YYImageView) r5;
            View r6 = r3.findViewById(R.id.maskStateIcon);
            Intrinsics.checkNotNullExpressionValue(r6, "itemView.findViewById(R.id.maskStateIcon)");
            YYImageView r7 = (YYImageView) r6;
            this.h = r7;
            ObjectAnimator r8 = com.yy.base.ani.g.b(r7, "rotation", new float[]{0.0f, 359.0f});
            Intrinsics.checkNotNullExpressionValue(r8, "ofFloat(maskStateIcon, \"rotation\", 0f, 359f)");
            this.i = r8;
        }

        @NotNull
        public final ObjectAnimator s() {
            return this.i;
        }

        @NotNull
        public final YYImageView t() {
            return this.h;
        }

        @NotNull
        public final YYImageView u() {
            return this.g;
        }

        @NotNull
        public final YYFrameLayout v() {
            return this.d;
        }

        @NotNull
        public final RecycleImageView w() {
            return this.b;
        }

        @NotNull
        public final View x() {
            return this.f;
        }

        @NotNull
        public final YYTextView y() {
            return this.c;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public k(@NotNull Context r2, @NotNull List<? extends StickerData> r3) {
        Intrinsics.checkNotNullParameter(r2, "mContext");
        Intrinsics.checkNotNullParameter(r3, "mDataList");
        this.i = r2;
        this.j = r3;
    }

    public static /* synthetic */ void r(k r0, int r1, View r2) {
        u(r0, r1, r2);
    }

    private final String s(String r5) {
        String r1 = "";
        if (TextUtils.isEmpty(r5) == false) goto L25;
        return "";
    L25:
        JSONObject r6 = com.yy.base.utils.json.a.f(r5).optJSONObject("name");     // Catch: Exception -> L21
        String r0 = null;
        if (r6 == null) goto L9;
        String r2 = r6.optString(SystemUtils.f());     // Catch: Exception -> L21
    L10:
        if (r2 != null) goto L27;
        r2 = "";
    L27:
    L19:
        e = e;
        r1 = r2;
    L22:
        com.yy.base.logger.m.e("StickerAdapter", e);
    L24:
        return r1;
    L13:
        if (TextUtils.isEmpty(r2) == false) goto L29;
        if (r6 == null) goto L16;
        r0 = r6.getString("default");     // Catch: Exception -> L19
    L16:
        if (r0 == null) goto L24;
        r1 = r0;
        goto L24
    L29:
        return r2;
    L9:
        r2 = null;
    L21:
        e = e;
        goto L22
    }

    private static final void u(k r0, int r1, View r2) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        a r3 = r0.k;
        if (r3 == null) goto L6;
        r3.a(r0.j.get(r1), r1);
        return;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.j.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.a0 r1, int r2) {
        t((b) r1, r2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public /* bridge */ /* synthetic */ RecyclerView.a0 onCreateViewHolder(ViewGroup r1, int r2) {
        return v(r1, r2);
    }

    public void t(@NotNull b r7, final int r8) {
        Intrinsics.checkNotNullParameter(r7, "holder");
        if (r8 != 0) goto L7;
        com.yy.base.imageloader.g.P(r7.w(), R.drawable.sticker_unselect);
        r7.v().setSelected(false);
        r7.y().setText("");
        r7.u().setVisibility(8);
    L5:
        r7.x().setVisibility(8);
    L29:
        r7.itemView.setOnClickListener(new j(this, r8));
        return;
    L7:
        if (TextUtils.isEmpty(s(this.j.get(r8).getExpendJson())) == true) goto L9;
        YYTextView r3 = r7.y();
        String r4 = s(this.j.get(r8).getExpendJson());
    L10:
        r3.setText(r4);
        com.yy.base.imageloader.g.Q(r7.w(), this.j.get(r8).getThumb());
        YYFrameLayout r5 = r7.v();
        Boolean r6 = this.j.get(r8).getIsChecked();
        if (r6 != null) goto L13;
        boolean r9 = false;
    L14:
        r5.setSelected(r9);
        if (TextUtils.isEmpty(((com.yy.hiyo.sticker.a) ServiceManagerProxy.c().U(com.yy.hiyo.sticker.a.class)).Ik(this.j.get(r8).getId())) == true) goto L17;
        r7.u().setVisibility(8);
        r7.t().setVisibility(8);
        r7.s().cancel();
    L27:
        if (((com.yy.hiyo.sticker.a) ServiceManagerProxy.c().U(com.yy.hiyo.sticker.a.class)).Cw(this.j.get(r8).getId()) == false) goto L5;
        r7.x().setVisibility(0);
        goto L29
    L17:
        Integer r10 = this.j.get(r8).getDownloadStatus().f();
        if (r10 != null) goto L21;
    L25:
        r7.u().setVisibility(0);
        goto L27
    L21:
        if (r10.intValue() != 1) goto L25;
        r7.u().setVisibility(8);
        r7.t().setVisibility(0);
        r7.t().setImageResource(R.drawable.item_mask_down_loading);
        ObjectAnimator r11 = r7.s();
        if (r11.isRunning() == true) goto L27;
        r11.setRepeatCount(-1);
        r11.setDuration(2000);
        r11.start();
        goto L27
    L13:
        r9 = r6.booleanValue();
        goto L14
    L9:
        r3 = r7.y();
        r4 = this.j.get(r8).getName();
        goto L10
    }

    @NotNull
    public b v(@NotNull ViewGroup r4, int r5) {
        Intrinsics.checkNotNullParameter(r4, "parent");
        View r6 = LayoutInflater.from(this.i).inflate(R.layout.layout_sticker_item_view, r4, false);
        Intrinsics.checkNotNullExpressionValue(r6, "from(mContext).inflate(R…item_view, parent, false)");
        return new b(r6);
    }

    public final void w(@Nullable a r1) {
        this.k = r1;
    }
}
