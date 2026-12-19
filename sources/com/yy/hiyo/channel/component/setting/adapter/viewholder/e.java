package com.yy.hiyo.channel.component.setting.adapter.viewholder;

import android.view.View;
import android.widget.ImageView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.utils.p1;
import com.yy.base.utils.x1;
import com.yy.hiyo.bbs.base.bean.TagBean;
import com.yy.hiyo.channel.base.bean.plugins.ChannelPluginData;
import com.yy.hiyo.channel.base.z;
import com.yy.hiyo.channel.component.setting.callback.j;
import com.yy.hiyo.channel.databinding.p;
import com.yy.weight.extensions.k;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class e extends BaseItemBinder.ViewHolder<z> {

    @NotNull
    private final p b;

    @Nullable
    private j c;

    @NotNull
    private ArrayList<String> d;

    @Nullable
    private TagBean f;

    public e(@NotNull p r2, @NotNull ArrayList<String> r3, @Nullable TagBean r4) {
        Intrinsics.checkNotNullParameter(r2, "binding");
        Intrinsics.checkNotNullParameter(r3, "channelIdList");
        super(r2.b());
        this.b = r2;
        new ArrayList();
        this.f = r4;
        this.d = r3;
        this.itemView.setOnClickListener(new d(this));
    }

    public static /* synthetic */ void s(e r0, View r1) {
        t(r0, r1);
    }

    private static final void t(e r3, View r4) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        if (r3.b.d.getTag() == null) goto L5;
        Object r5 = r3.b.d.getTag();
        Intrinsics.f(r5, "null cannot be cast to non-null type kotlin.Boolean");
        boolean r6 = ((Boolean) r5).booleanValue();
    L6:
        RecycleImageView r0 = r3.b.d;
        if (r6 == false) goto L9;
        int r1 = R.drawable.bg_channel_setting;
    L10:
        r0.setBackgroundResource(r1);
        r3.b.d.setTag(Boolean.valueOf(!r6));
        j r2 = r3.c;
        if (r2 == null) goto L14;
        z r7 = r3.getData();
        Intrinsics.checkNotNullExpressionValue(r7, RemoteMessageConst.DATA);
        r2.a(r7, !r6, r3.f);
        return;
    L14:
        return;
    L9:
        r1 = R.drawable.bbs_icon_tag_selected;
        goto L10
    L5:
        r6 = false;
        goto L6
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(z r1) {
        u(r1);
    }

    public void u(@NotNull z r8) {
        Intrinsics.checkNotNullParameter(r8, RemoteMessageConst.DATA);
        super.setData(r8);
        if (r8.e().mPluginData == null) goto L13;
        ChannelPluginData r0 = r8.e().mPluginData;
        if (r0 == null) goto L7;
        String r1 = r0.getPluginId();
    L9:
        if (Intrinsics.c(r1, "base") == true) goto L13;
        this.b.b.setVisibility(0);
        this.b.c.setVisibility(4);
        String r2 = r8.a + x1.s(75);
        ImageView r3 = this.b.b;
    L12:
        com.yy.base.imageloader.g.K(r3, r2, R.drawable.icon_default_photo);
        if (r8.e().version != 0) goto L24;
        this.b.g.setVisibility(0);
    L25:
        this.b.i.setText(r8.name);
        if (p1.E(r8.cvid) == true) goto L29;
        this.b.h.setText(p1.o("ID: %s", new Object[]{r8.cvid}));
    L29:
        if (r8.h() == false) goto L31;
        this.b.j.setVisibility(8);
    L33:
        if (r8.g() == false) goto L35;
        RecycleImageView r4 = this.b.d;
        Intrinsics.checkNotNullExpressionValue(r4, "binding.ivChannelListSelected");
        k.Y(r4);
    L37:
        if (this.d.contains(r8.cid) == false) goto L39;
        RecycleImageView r9 = this.b.d;
        int r5 = R.drawable.bbs_icon_tag_selected;
    L40:
        r9.setBackgroundResource(r5);
        return;
    L39:
        r9 = this.b.d;
        r5 = R.drawable.bg_channel_setting;
        goto L40
    L35:
        RecycleImageView r6 = this.b.d;
        Intrinsics.checkNotNullExpressionValue(r6, "binding.ivChannelListSelected");
        k.E(r6);
        goto L37
    L31:
        this.b.j.setVisibility(0);
        goto L33
    L24:
        this.b.g.setVisibility(8);
        goto L25
    L7:
        r1 = null;
    L13:
        this.b.b.setVisibility(4);
        this.b.c.setVisibility(0);
        String r7 = r8.e().channelAvatar;
        Intrinsics.checkNotNullExpressionValue(r7, "it.channelItem.channelAvatar");
        if (r7.length() <= 0) goto L16;
        boolean r10 = true;
    L17:
        if (r10 == false) goto L19;
        StringBuilder r11 = new StringBuilder();
        String r12 = r8.e().channelAvatar;
    L20:
        r11.append(r12);
        r11.append(x1.s(75));
        r2 = r11.toString();
        r3 = this.b.c;
        goto L12
    L19:
        r11 = new StringBuilder();
        r12 = r8.a;
        goto L20
    L16:
        r10 = false;
        goto L17
    }

    public final void v(@Nullable j r1) {
        this.c = r1;
    }
}
