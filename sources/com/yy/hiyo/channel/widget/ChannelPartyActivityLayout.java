package com.yy.hiyo.channel.widget;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.os.Bundle;
import android.os.Message;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import biz.UserInfo;
import com.bumptech.glide.load.DataSource;
import com.live.party.R;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.base.imageloader.k;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.p1;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.framework.core.v;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.r;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.bbs.srv.mgr.ChannelAct;
import net.ihago.channel.srv.callact.ActStatus;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class ChannelPartyActivityLayout extends YYConstraintLayout {

    @Nullable
    private a d;

    @NotNull
    private final com.yy.hiyo.channel.base.databinding.a f;

    @Nullable
    private com.yy.hiyo.bbs.base.bean.sectioninfo.c g;

    @NotNull
    private final ArrayList<RecycleImageView> h;

    @NotNull
    private final ArrayList<String> i;
    private final int j;
    private final int k;

    public interface a {
        void a();
    }

    public static final class b implements com.yy.base.imageloader.g.d {
        final /* synthetic */ ChannelPartyActivityLayout a;

        b(ChannelPartyActivityLayout r1) {
            this.a = r1;
        }

        @Override // com.hiyo.hgimage.api.g
        public void onLoadFailed(@NotNull Exception r2) {
            Intrinsics.checkNotNullParameter(r2, "e");
        }

        @Override // com.yy.base.imageloader.g.d
        public void onResourceReady(@Nullable Bitmap r6) {
            if (r6 == null) goto L5;
            ChannelPartyActivityLayout r0 = this.a;
            ViewGroup.LayoutParams r1 = ChannelPartyActivityLayout.t3(r0).j.getLayoutParams();
            ViewGroup.LayoutParams r2 = ChannelPartyActivityLayout.t3(r0).j.getLayoutParams();
            r2.height = ((w0.i() - CommonExtensionsKt.d(30).intValue()) * r6.getHeight()) / r6.getWidth();
            ChannelPartyActivityLayout.t3(r0).j.setLayoutParams(r1);
            ChannelPartyActivityLayout.t3(r0).j.setImageBitmap(r6);
            return;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.yy.base.imageloader.g.d
        public /* synthetic */ void onResourceReady(Bitmap r1, boolean r2, DataSource r3) {
            k.a(this, r1, r2, r3);
        }

        @Override // com.hiyo.hgimage.api.g
        public /* bridge */ /* synthetic */ void onResourceReady(Bitmap r1, boolean r2, DataSource r3) {
            k.b(this, r1, r2, r3);
        }
    }

    public ChannelPartyActivityLayout(@Nullable Context r4) {
        super(r4);
        Context r5 = getContext();
        Intrinsics.checkNotNullExpressionValue(r5, "context");
        LayoutInflater r1 = LayoutInflater.from(r5);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r1, "from(context)");     // Catch: Exception -> L5
        com.yy.hiyo.channel.base.databinding.a r6 = com.yy.hiyo.channel.base.databinding.a.b(r1, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r6, "bindingInflate(this, Cha…tyLayoutBinding::inflate)");
        this.f = r6;
        this.h = new ArrayList(5);
        this.i = new ArrayList(5);
        this.j = Color.parseColor("#00C96A");
        this.k = Color.parseColor("#999999");
        u3();
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r5, e);
        LayoutInflater r7 = LayoutInflater.from(r5);
        Intrinsics.checkNotNullExpressionValue(r7, "from(context)");
        r6 = com.yy.hiyo.channel.base.databinding.a.b(r7, this);
        goto L7
    }

    public ChannelPartyActivityLayout(@Nullable Context r3, @Nullable AttributeSet r4) {
        super(r3, r4);
        Context r5 = getContext();
        Intrinsics.checkNotNullExpressionValue(r5, "context");
        LayoutInflater r6 = LayoutInflater.from(r5);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r6, "from(context)");     // Catch: Exception -> L5
        com.yy.hiyo.channel.base.databinding.a r7 = com.yy.hiyo.channel.base.databinding.a.b(r6, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r7, "bindingInflate(this, Cha…tyLayoutBinding::inflate)");
        this.f = r7;
        this.h = new ArrayList(5);
        this.i = new ArrayList(5);
        this.j = Color.parseColor("#00C96A");
        this.k = Color.parseColor("#999999");
        u3();
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r5, e);
        LayoutInflater r8 = LayoutInflater.from(r5);
        Intrinsics.checkNotNullExpressionValue(r8, "from(context)");
        r7 = com.yy.hiyo.channel.base.databinding.a.b(r8, this);
        goto L7
    }

    public ChannelPartyActivityLayout(@Nullable Context r2, @Nullable AttributeSet r3, int r4) {
        super(r2, r3, r4);
        Context r5 = getContext();
        Intrinsics.checkNotNullExpressionValue(r5, "context");
        LayoutInflater r6 = LayoutInflater.from(r5);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r6, "from(context)");     // Catch: Exception -> L5
        com.yy.hiyo.channel.base.databinding.a r7 = com.yy.hiyo.channel.base.databinding.a.b(r6, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r7, "bindingInflate(this, Cha…tyLayoutBinding::inflate)");
        this.f = r7;
        this.h = new ArrayList(5);
        this.i = new ArrayList(5);
        this.j = Color.parseColor("#00C96A");
        this.k = Color.parseColor("#999999");
        u3();
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r5, e);
        LayoutInflater r8 = LayoutInflater.from(r5);
        Intrinsics.checkNotNullExpressionValue(r8, "from(context)");
        r7 = com.yy.hiyo.channel.base.databinding.a.b(r8, this);
        goto L7
    }

    public static /* synthetic */ void r3(ChannelPartyActivityLayout r0, View r1) {
        w3(r0, r1);
    }

    public static /* synthetic */ void s3(ChannelPartyActivityLayout r0, View r1) {
        v3(r0, r1);
    }

    public static final /* synthetic */ com.yy.hiyo.channel.base.databinding.a t3(ChannelPartyActivityLayout r0) {
        return r0.f;
    }

    private final void u3() {
        this.f.n.setOnClickListener(new com.yy.hiyo.channel.widget.a(this));
        this.f.j.setOnClickListener(new com.yy.hiyo.channel.widget.b(this));
        ArrayList<RecycleImageView> r0 = this.h;
        r0.add(this.f.b.c);
        r0.add(this.f.b.d);
        r0.add(this.f.b.f);
        r0.add(this.f.b.g);
        r0.add(this.f.b.h);
    }

    private static final void v3(ChannelPartyActivityLayout r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        a r2 = r0.d;
        if (r2 == null) goto L6;
        r2.a();
        return;
    }

    private static final void w3(ChannelPartyActivityLayout r4, View r5) {
        Intrinsics.checkNotNullParameter(r4, "this$0");
        com.yy.hiyo.bbs.base.bean.sectioninfo.c r6 = r4.g;
        if (r6 == null) goto L6;
        Message r7 = Message.obtain();
        Bundle r0 = new Bundle();
        r0.putLong("uid", com.yy.appbase.account.b.n());
        r0.putInt("index", 0);
        r0.putStringArrayList("photo_list", r.g(new String[]{r6.a()}));
        r0.putBoolean("add_water_mark", true);
        r0.putInt("from_entrance", 6);
        r7.what = com.yy.framework.core.d.OPEN_WINDOW_PHOTO;
        r7.setData(r0);
        v.r().v(r7);
        return;
    }

    @Nullable
    public final a getMListener() {
        return this.d;
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void setAvatar(@NotNull List<UserInfo> r10) {
        Intrinsics.checkNotNullParameter(r10, "list");
        this.i.clear();
        Iterator<T> r0 = this.h.iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        com.yy.weight.extensions.k.E((RecycleImageView) r0.next());
        goto L4
    L6:
        Iterator<T> r11 = r10.iterator();
        int r1 = 0;
        int r2 = 0;
    L8:
        if (r11.hasNext() == false) goto L17;
        Object r3 = r11.next();
        int r4 = r2 + 1;
        if (r2 >= 0) goto L12;
        r.v();
    L12:
        UserInfo r5 = (UserInfo) r3;
        if (r2 > 4) goto L16;
        this.i.add(r5.avatar);
    L16:
        r2 = r4;
        goto L8
    L17:
        Iterator<T> r12 = this.h.iterator();
    L19:
        if (r12.hasNext() == false) goto L27;
        Object r6 = r12.next();
        int r7 = r1 + 1;
        if (r1 >= 0) goto L23;
        r.v();
    L23:
        RecycleImageView r8 = (RecycleImageView) r6;
        String r9 = (String) r.k0(this.i, r1);
        if (p1.G(r9) == false) goto L26;
        com.yy.weight.extensions.k.Y(r8);
        com.yy.base.imageloader.g.R(r8, CommonExtensionsKt.C(r9, 24, 24, false, 4, null), R.drawable.icon_avatar_default_female);
    L26:
        r1 = r7;
        goto L19
    }

    public final void setMListener(@Nullable a r1) {
        this.d = r1;
    }

    public final void y3(@Nullable com.yy.hiyo.bbs.base.bean.sectioninfo.c r6, @Nullable ChannelAct r7) {
        this.g = r6;
        if (r7 == null) goto L32;
        this.f.b.i.setText(x0.l(R.string.c_a_bbs_btn_text_joined_count, new Object[]{r7.book_total}));
        List<UserInfo> r0 = r7.users;
        if (r0 == null) goto L7;
        Intrinsics.checkNotNullExpressionValue(r0, "users");
        setAvatar(r0);
    L7:
        Long r8 = r7.status;
        long r1 = ActStatus.ACT_STATUS_PROCESSING.getValue();
        if (r8 != null) goto L11;
    L14:
        long r2 = ActStatus.ACT_STATUS_PLANNING.getValue();
        if (r8 != null) goto L18;
    L20:
        long r3 = ActStatus.ACT_STATUS_END.getValue();
        if (r8 != null) goto L24;
    L26:
        long r4 = ActStatus.ACT_STATUS_CANCELED.getValue();
        if (r8 == null) goto L32;
        if (r8.longValue() != r4) goto L32;
        this.f.o.setTextColor(this.k);
        YYTextView r9 = this.f.o;
        int r5 = R.string.c_a_status_cancel;
    L13:
        r9.setText(x0.k(r5));
        goto L32
    L24:
        if (r8.longValue() != r3) goto L26;
        this.f.o.setTextColor(this.k);
        r9 = this.f.o;
        r5 = R.string.c_a_status_end;
        goto L13
    L18:
        if (r8.longValue() != r2) goto L20;
        this.f.o.setTextColor(this.k);
        r9 = this.f.o;
        r5 = R.string.c_a_status_no_start;
        goto L13
    L11:
        if (r8.longValue() != r1) goto L14;
        this.f.o.setTextColor(this.j);
        r9 = this.f.o;
        r5 = R.string.c_a_status_onging;
    L32:
        if (r6 == null) goto L35;
        this.f.m.setText(r6.e());
        this.f.l.setText(r6.b());
        com.yy.base.imageloader.g.H(this.f.j.getContext(), r6.a(), new b(this));
        YYTextView r10 = this.f.q;
        StringBuilder r11 = new StringBuilder();
        com.yy.base.utils.d r12 = com.yy.base.utils.d.a;
        r11.append(r12.e(r6.f(), "yyyyMMdd HHmm"));
        r11.append(" - ");
        r11.append(r12.e(r6.c(), "yyyyMMdd HHmm"));
        r10.setText(r11.toString());
        return;
    }
}
