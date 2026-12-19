package com.yy.hiyo.channel.component.bottombar.v2.add.share;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.Group;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.unifyconfig.config.GroupChatClassificationData;
import com.yy.base.imageloader.g;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.i;
import com.yy.hiyo.channel.base.bean.MyJoinChannelItem;
import com.yy.location.e;
import com.yy.weight.image.RoundImageView;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class b extends RecyclerView.Adapter<a> {

    @Nullable
    private Function1<? super String, Unit> i;

    @NotNull
    private final List<c> j;
    private final LayoutInflater k;
    private double l;
    private double m;

    public static final class a extends RecyclerView.a0 {

        @NotNull
        public static final C1271a n = null;
        private final double b;
        private final double c;

        @Nullable
        private final Function1<String, Unit> d;

        @Nullable
        private c f;
        private final Group g;
        private final TextView h;
        private final TextView i;
        private final TextView j;
        private final YYTextView k;
        private final TextView l;
        private final RoundImageView m;

        /* JADX INFO: renamed from: com.yy.hiyo.channel.component.bottombar.v2.add.share.b$a$a, reason: collision with other inner class name */
        public static final class C1271a {
            private C1271a() {
            }

            public /* synthetic */ C1271a(DefaultConstructorMarker r1) {
                this();
            }
        }

        static {
            n = new C1271a(null);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public a(@NotNull View r2, double r3, double r5, @Nullable Function1<? super String, Unit> r7) {
            Intrinsics.checkNotNullParameter(r2, "item");
            super(r2);
            this.b = r3;
            this.c = r5;
            this.d = r7;
            this.g = (Group) r2.findViewById(R.id.region_group);
            this.h = (TextView) r2.findViewById(R.id.tv_group_user_count);
            this.i = (TextView) r2.findViewById(R.id.tv_group_name);
            this.j = (TextView) r2.findViewById(R.id.tv_group_region);
            this.k = (YYTextView) r2.findViewById(R.id.tv_group_type);
            TextView r4 = (TextView) r2.findViewById(R.id.tv_share_button);
            this.l = r4;
            this.m = (RoundImageView) r2.findViewById(R.id.img_cover);
            r4.setOnClickListener(new com.yy.hiyo.channel.component.bottombar.v2.add.share.a(this));
        }

        public static /* synthetic */ void s(a r0, View r1) {
            t(r0, r1);
        }

        private static final void t(a r1, View r2) {
            Intrinsics.checkNotNullParameter(r1, "this$0");
            c r3 = r1.f;
            if (r3 == null) goto L15;
            Function1<String, Unit> r4 = r1.d;
            if (r4 == null) goto L16;
            MyJoinChannelItem r5 = r3.a();
            if (r5 == null) goto L9;
            String r6 = r5.cid;
        L10:
            if (r6 != null) goto L12;
            r6 = "";
        L13:
            r4.invoke(r6);
            return;
        L12:
            Intrinsics.checkNotNullExpressionValue(r6, "it.info?.cid ?: \"\"");
            goto L13
        L9:
            r6 = null;
            goto L10
        L16:
            return;
        }

        public final void u(@NotNull c r6) {
            Intrinsics.checkNotNullParameter(r6, RemoteMessageConst.DATA);
            this.f = r6;
            MyJoinChannelItem r0 = r6.a();
            if (r0 == null) goto L5;
            this.h.setText(r0.roleCount + " / " + r0.roleLimit);
            this.i.setText(r0.name);
            g.R(this.m, r0.channelAvatar, R.drawable.ico_default_channel_cover);
        L5:
            GroupChatClassificationData r7 = r6.b();
            if (r7 == null) goto L18;
            String r1 = r7.getName();
            if (r1 != null) goto L10;
        L13:
            boolean r2 = true;
        L14:
            if (r2 == true) goto L16;
            this.k.setVisibility(0);
            this.k.setText(r7.getName());
            this.k.setTextColor(i.e(r7.getTextColor()));
            this.k.setBackgroundColor(i.e(r7.getBgColor()));
            return;
        L16:
            this.k.setVisibility(8);
            return;
        L10:
            if (r1.length() == 0) goto L13;
            r2 = false;
            goto L14
        }
    }

    public b(@NotNull Context r3) {
        Intrinsics.checkNotNullParameter(r3, "cxt");
        this.j = new ArrayList();
        this.k = LayoutInflater.from(r3);
        e r4 = com.yy.location.d.f(true);
        if (r4 == null) goto L6;
        this.l = r4.f();
        this.m = r4.e();
        return;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.j.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.a0 r1, int r2) {
        s((a) r1, r2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public /* bridge */ /* synthetic */ RecyclerView.a0 onCreateViewHolder(ViewGroup r1, int r2) {
        return t(r1, r2);
    }

    public final void r(int r1) {
        notifyItemChanged(r1);
    }

    public void s(@NotNull a r2, int r3) {
        Intrinsics.checkNotNullParameter(r2, "holder");
        r2.u(this.j.get(r3));
    }

    public final void setData(@NotNull List<c> r2) {
        Intrinsics.checkNotNullParameter(r2, "list");
        this.j.clear();
        this.j.addAll(r2);
        notifyDataSetChanged();
    }

    @NotNull
    public a t(@NotNull ViewGroup r10, int r11) {
        Intrinsics.checkNotNullParameter(r10, "parent");
        View r3 = this.k.inflate(R.layout.item_share_group, r10, false);
        Intrinsics.checkNotNullExpressionValue(r3, "root");
        return new a(r3, this.l, this.m, this.i);
    }

    public final void u(@Nullable Function1<? super String, Unit> r1) {
        this.i = r1;
    }
}
