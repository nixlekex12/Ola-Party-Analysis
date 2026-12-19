package com.yy.hiyo.relation.findfriend.v2.ui.viewholder;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.DrawableRes;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.hiyo.relation.databinding.i;
import com.yy.hiyo.relation.findfriend.v2.data.l;
import com.yy.weight.extensions.k;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public final class ShareChannelViewHolder extends com.yy.hiyo.relation.findfriend.v2.ui.viewholder.a<l> {

    @NotNull
    public static final a f = null;

    @NotNull
    private final i b;
    private final YYLinearLayout c;

    @NotNull
    private final LinearLayout.LayoutParams d;

    public static final class a {

        /* JADX INFO: renamed from: com.yy.hiyo.relation.findfriend.v2.ui.viewholder.ShareChannelViewHolder$a$a, reason: collision with other inner class name */
        public static final class C2295a extends BaseItemBinder<l, ShareChannelViewHolder> {
            C2295a() {
            }

            @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
            public /* bridge */ /* synthetic */ RecyclerView.a0 f(LayoutInflater r1, ViewGroup r2) {
                return q(r1, r2);
            }

            @Override // com.yy.appbase.ui.adapter.BaseItemBinder
            public /* bridge */ /* synthetic */ BaseItemBinder.ViewHolder n(LayoutInflater r1, ViewGroup r2) {
                return q(r1, r2);
            }

            @NotNull
            protected ShareChannelViewHolder q(@NotNull LayoutInflater r3, @NotNull ViewGroup r4) {
                Intrinsics.checkNotNullParameter(r3, "inflater");
                Intrinsics.checkNotNullParameter(r4, "parent");
                i r5 = i.c(r3, r4, false);
                Intrinsics.checkNotNullExpressionValue(r5, "inflate(inflater, parent, false)");
                return new ShareChannelViewHolder(r5);
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final BaseItemBinder<l, ShareChannelViewHolder> a() {
            return new C2295a();
        }
    }

    static {
        f = new a(null);
    }

    public ShareChannelViewHolder(@NotNull i r3) {
        Intrinsics.checkNotNullParameter(r3, "binding");
        YYLinearLayout r0 = r3.b();
        Intrinsics.checkNotNullExpressionValue(r0, "binding.root");
        super(r0);
        this.b = r3;
        this.c = (YYLinearLayout) this.itemView.findViewById(R.id.share_channel_container);
        LinearLayout.LayoutParams r4 = new LinearLayout.LayoutParams(-2, -2);
        r4.setMarginStart(w0.d(15.0f));
        r4.setMarginEnd(w0.d(15.0f));
        this.d = r4;
    }

    private final void u(int r10, String r11, @DrawableRes int r12) {
        View r0 = View.inflate(this.c.getContext(), R.layout.view_find_friend_share_channel, null);
        r0.setId(r10);
        View r13 = r0.findViewById(R.id.iv_icon);
        Intrinsics.checkNotNullExpressionValue(r13, "itemView.findViewById(R.id.iv_icon)");
        View r1 = r0.findViewById(R.id.tv_name);
        Intrinsics.checkNotNullExpressionValue(r1, "itemView.findViewById(R.id.tv_name)");
        ((RecycleImageView) r13).setImageResource(r12);
        ((YYTextView) r1).setText(r11);
        k.k(r0, 0, ShareChannelViewHolder$addShareItem$1.INSTANCE, 1, null);
        this.c.addView(r0, this.d);
    }

    private final void v(List<? extends com.yy.hiyo.share.base.a> r5) {
        if (r5.isEmpty() == false) goto L5;
        return;
    L5:
        Iterator<? extends com.yy.hiyo.share.base.a> r6 = r5.iterator();
    L7:
        if (r6.hasNext() == false) goto L24;
        int r1 = 0;
        switch(r6.next().b()) {
            case 0: goto L20;
            case 1: goto L19;
            case 2: goto L18;
            case 3: goto L17;
            case 4: goto L10;
            case 5: goto L16;
            case 6: goto L15;
            case 7: goto L14;
            case 8: goto L10;
            case 9: goto L13;
            case 10: goto L12;
            case 11: goto L11;
            default: goto L10;
        };
    L10:
        String r2 = "";
        int r0 = 0;
    L22:
        if (r1 <= 0) goto L7;
        u(r1, r2, r0);
        goto L7
    L11:
        r1 = R.id.share_platform_zalo;
        r0 = R.drawable.ico_share_zalo;
        r2 = x0.k(R.string.share_platform_zalo);
        String r3 = "getString(R.string.share_platform_zalo)";
    L21:
        Intrinsics.checkNotNullExpressionValue(r2, r3);
        goto L22
    L12:
        r1 = R.id.share_copy_link;
        r0 = R.drawable.ico_share_copy_link;
        r2 = x0.k(R.string.title_share_copy_link);
        r3 = "getString(R.string.title_share_copy_link)";
        goto L21
    L13:
        r1 = R.id.share_platform_vk;
        r0 = R.drawable.ico_share_vk;
        r2 = x0.k(R.string.share_platform_vk);
        r3 = "getString(R.string.share_platform_vk)";
        goto L21
    L14:
        r1 = R.id.share_platform_snapchat;
        r0 = R.drawable.ico_share_snapchat;
        r2 = x0.k(R.string.share_platform_snapchat);
        r3 = "getString(R.string.share_platform_snapchat)";
        goto L21
    L15:
        r1 = R.id.share_platform_messenger;
        r0 = R.drawable.ico_share_messenger;
        r2 = x0.k(R.string.share_platform_messenger);
        r3 = "getString(R.string.share_platform_messenger)";
        goto L21
    L16:
        r1 = R.id.share_platform_facebook;
        r0 = R.drawable.ico_share_facebook;
        r2 = x0.k(R.string.share_platform_facebook);
        r3 = "getString(R.string.share_platform_facebook)";
        goto L21
    L17:
        r1 = R.id.share_platform_instagram;
        r0 = R.drawable.ico_share_ins;
        r2 = x0.k(R.string.share_platform_instagram);
        r3 = "getString(R.string.share_platform_instagram)";
        goto L21
    L18:
        r1 = R.id.share_platform_whatsapp;
        r0 = R.drawable.ico_share_whatsapp;
        r2 = x0.k(R.string.share_platform_whatsapp);
        r3 = "getString(R.string.share_platform_whatsapp)";
        goto L21
    L19:
        r1 = R.id.share_platform_line;
        r0 = R.drawable.ico_share_line;
        r2 = x0.k(R.string.share_platform_line);
        r3 = "getString(R.string.share_platform_line)";
        goto L21
    L20:
        r1 = R.id.share_system;
        r0 = R.drawable.ico_share_other;
        r2 = x0.k(R.string.title_share_others);
        r3 = "getString(R.string.title_share_others)";
        goto L21
    }

    private final void x(l r3) {
        if (r3.b() == false) goto L5;
        this.b.b.setVisibility(0);
        this.b.c.setVisibility(8);
        return;
    L5:
        this.b.b.setVisibility(8);
        this.b.c.setVisibility(0);
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        w((l) r1);
    }

    public void w(@NotNull l r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
        super.setData(r2);
        this.c.removeAllViews();
        x(r2);
        v(r2.a());
    }
}
