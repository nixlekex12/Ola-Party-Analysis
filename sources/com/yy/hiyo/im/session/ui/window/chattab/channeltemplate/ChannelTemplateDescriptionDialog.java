package com.yy.hiyo.im.session.ui.window.chattab.channeltemplate;

import android.annotation.SuppressLint;
import android.app.Dialog;
import android.content.DialogInterface;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import com.live.party.R;
import com.yy.base.imageloader.g;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.w0;
import com.yy.framework.core.ui.dialog.frame.f;
import com.yy.hiyo.bbs.base.bean.e0;
import com.yy.hiyo.channel.base.bean.MyJoinChannelItem;
import com.yy.hiyo.channel.cbase.channelhiido.RoomTrack;
import com.yy.hiyo.channel.creator.bean.ChannelTemplateData;
import com.yy.hiyo.channel.creator.bean.ChannelTemplatePartyData;
import com.yy.weight.extensions.k;
import com.yy.weight.image.RoundImageView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.r;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class ChannelTemplateDescriptionDialog implements f {
    private View a;
    private RoundImageView b;
    private YYTextView c;
    private YYRecyclerView d;
    private YYTextView f;

    @NotNull
    private final List<e0> g;

    @NotNull
    private final me.drakeet.multitype.f h;

    public ChannelTemplateDescriptionDialog() {
        ArrayList r0 = new ArrayList();
        this.g = r0;
        this.h = new me.drakeet.multitype.f(r0);
    }

    public static /* synthetic */ void a(DialogInterface r0) {
        b(r0);
    }

    private static final void b(DialogInterface r0) {
        RoomTrack.INSTANCE.onChannelTemplateDescriptionDialogDismiss();
    }

    @SuppressLint({"NotifyDataSetChanged"})
    private final void d(ChannelTemplateData r5) {
        this.g.clear();
        this.g.add(new d(r5.getDialogTitle()));
        List<ChannelTemplatePartyData> r0 = r5.getPartyList();
        ArrayList r1 = new ArrayList(r.w(r0, 10));
        Iterator<T> r2 = r0.iterator();
    L4:
        if (r2.hasNext() == false) goto L6;
        r1.add(new b((ChannelTemplatePartyData) r2.next()));
        goto L4
    L6:
        this.g.addAll(r1);
        this.g.add(new d(r5.getDialogDesc()));
        this.h.notifyDataSetChanged();
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public /* synthetic */ void beforeShow(Dialog r1) {
        com.yy.framework.core.ui.dialog.frame.e.a(this, r1);
    }

    public final void c(@NotNull MyJoinChannelItem r6, @NotNull ChannelTemplateData r7) {
        Intrinsics.checkNotNullParameter(r6, "channelInfo");
        Intrinsics.checkNotNullParameter(r7, "template");
        RoundImageView r0 = this.b;
        YYTextView r1 = null;
        if (r0 != null) goto L5;
        Intrinsics.x("channelAvatarIv");
        r0 = null;
    L5:
        g.D(r0, r6.channelAvatar, 80, 80, R.drawable.ico_default_channel_cover);
        YYTextView r2 = this.c;
        if (r2 != null) goto L8;
        Intrinsics.x("channelNameTv");
    L9:
        r1.setText(r6.name);
        d(r7);
        return;
    L8:
        r1 = r2;
        goto L9
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public int getId() {
        return com.yy.framework.core.ui.dialog.frame.g.i1;
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public void init(@NotNull final Dialog r11) {
        Intrinsics.checkNotNullParameter(r11, "dialog");
        Window r0 = r11.getWindow();
        if (r0 != null) goto L5;
        return;
    L5:
        r11.setCancelable(true);
        r11.setCanceledOnTouchOutside(true);
        YYRecyclerView r3 = null;
        View r1 = View.inflate(r11.getContext(), R.layout.dialog_channel_template_description, null);
        Intrinsics.checkNotNullExpressionValue(r1, "inflate(context, R.layou…mplate_description, null)");
        this.a = r1;
        if (r1 != null) goto L8;
        Intrinsics.x("contentView");
        r1 = null;
    L8:
        r11.setContentView(r1);
        WindowManager.LayoutParams r2 = r0.getAttributes();
        r2.width = -1;
        r2.height = w0.d(395.0f);
        r0.setGravity(80);
        r0.setAttributes(r2);
        r0.setWindowAnimations(R.style.DialogAnimation);
        r11.setOnDismissListener(new a());
        View r4 = this.a;
        if (r4 != null) goto L11;
        Intrinsics.x("contentView");
        r4 = null;
    L11:
        View r5 = r4.findViewById(R.id.iv_channel_avatar);
        Intrinsics.checkNotNullExpressionValue(r5, "findViewById(R.id.iv_channel_avatar)");
        this.b = (RoundImageView) r5;
        View r6 = r4.findViewById(R.id.tv_channel_name);
        Intrinsics.checkNotNullExpressionValue(r6, "findViewById(R.id.tv_channel_name)");
        this.c = (YYTextView) r6;
        View r7 = r4.findViewById(R.id.list_view);
        Intrinsics.checkNotNullExpressionValue(r7, "findViewById(R.id.list_view)");
        this.d = (YYRecyclerView) r7;
        View r8 = r4.findViewById(R.id.tv_enter_channel);
        Intrinsics.checkNotNullExpressionValue(r8, "findViewById(R.id.tv_enter_channel)");
        YYTextView r9 = (YYTextView) r8;
        this.f = r9;
        if (r9 != null) goto L14;
        Intrinsics.x("enterChannelTv");
        YYTextView r10 = null;
    L15:
        k.k(r10, 0, new AnonymousClass3(r11), 1, null);
        YYRecyclerView r12 = this.d;
        if (r12 != null) goto L18;
        Intrinsics.x("listView");
    L19:
        r3.setAdapter(this.h);
        this.h.w(d.class, e.c.a());
        this.h.w(b.class, c.f.a());
        return;
    L18:
        r3 = r12;
        goto L19
    L14:
        r10 = r9;
        goto L15
    }
}
