package com.yy.hiyo.channel.widget;

import android.content.Context;
import android.text.Layout;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.e0;
import com.yy.base.utils.m;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.base.bean.plugins.ChannelPluginData;
import com.yy.hiyo.channel.base.l;
import com.yy.hiyo.channel.base.service.d1;
import com.yy.weight.extensions.k;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.money.api.familyparty.Act;
import net.ihago.money.api.familyparty.ActStatus;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class FamilyPartyActivityJoinLayout extends YYConstraintLayout {

    @NotNull
    private final com.yy.hiyo.channel.base.databinding.d d;

    @Nullable
    private a f;
    private boolean g;
    private int h;

    public interface a {

        /* JADX INFO: renamed from: com.yy.hiyo.channel.widget.FamilyPartyActivityJoinLayout$a$a, reason: collision with other inner class name */
        public static final class C1777a {
            public static void a(@NotNull a r0) {
            }
        }

        void a();

        void b();

        void c();

        void d();

        void e();
    }

    public FamilyPartyActivityJoinLayout(@Nullable Context r4) {
        super(r4);
        Context r5 = getContext();
        Intrinsics.checkNotNullExpressionValue(r5, "context");
        LayoutInflater r1 = LayoutInflater.from(r5);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r1, "from(context)");     // Catch: Exception -> L5
        com.yy.hiyo.channel.base.databinding.d r6 = com.yy.hiyo.channel.base.databinding.d.b(r1, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r6, "bindingInflate(\n        …inding::inflate\n        )");
        this.d = r6;
        this.h = ActStatus.UNRECOGNIZED.getValue();
        y3();
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r5, e);
        LayoutInflater r7 = LayoutInflater.from(r5);
        Intrinsics.checkNotNullExpressionValue(r7, "from(context)");
        r6 = com.yy.hiyo.channel.base.databinding.d.b(r7, this);
        goto L7
    }

    public FamilyPartyActivityJoinLayout(@Nullable Context r3, @Nullable AttributeSet r4) {
        super(r3, r4);
        Context r5 = getContext();
        Intrinsics.checkNotNullExpressionValue(r5, "context");
        LayoutInflater r6 = LayoutInflater.from(r5);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r6, "from(context)");     // Catch: Exception -> L5
        com.yy.hiyo.channel.base.databinding.d r7 = com.yy.hiyo.channel.base.databinding.d.b(r6, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r7, "bindingInflate(\n        …inding::inflate\n        )");
        this.d = r7;
        this.h = ActStatus.UNRECOGNIZED.getValue();
        y3();
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r5, e);
        LayoutInflater r8 = LayoutInflater.from(r5);
        Intrinsics.checkNotNullExpressionValue(r8, "from(context)");
        r7 = com.yy.hiyo.channel.base.databinding.d.b(r8, this);
        goto L7
    }

    public FamilyPartyActivityJoinLayout(@Nullable Context r2, @Nullable AttributeSet r3, int r4) {
        super(r2, r3, r4);
        Context r5 = getContext();
        Intrinsics.checkNotNullExpressionValue(r5, "context");
        LayoutInflater r6 = LayoutInflater.from(r5);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r6, "from(context)");     // Catch: Exception -> L5
        com.yy.hiyo.channel.base.databinding.d r7 = com.yy.hiyo.channel.base.databinding.d.b(r6, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r7, "bindingInflate(\n        …inding::inflate\n        )");
        this.d = r7;
        this.h = ActStatus.UNRECOGNIZED.getValue();
        y3();
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r5, e);
        LayoutInflater r8 = LayoutInflater.from(r5);
        Intrinsics.checkNotNullExpressionValue(r8, "from(context)");
        r7 = com.yy.hiyo.channel.base.databinding.d.b(r8, this);
        goto L7
    }

    private static final void B3(FamilyPartyActivityJoinLayout r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.J3();
    }

    private static final void C3(FamilyPartyActivityJoinLayout r1, View r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        boolean r3 = !r1.g;
        r1.g = r3;
        if (r3 == false) goto L9;
        YYTextView r4 = r1.d.i;
        if (r4 == null) goto L8;
        r4.setMaxLines(20);
    L8:
        r1.d.l.setText(R.string.family_party_activity_pack_up);
        com.yy.hiyo.channel.base.service.familypartyactivity.b.a.h();
        return;
    L9:
        YYTextView r5 = r1.d.i;
        if (r5 == null) goto L13;
        r5.setMaxLines(1);
    L13:
        r1.d.l.setText(R.string.family_party_activity_more);
    }

    private static final void D3(FamilyPartyActivityJoinLayout r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        k.E(r0);
        a r2 = r0.f;
        if (r2 == null) goto L6;
        r2.c();
        return;
    }

    private final int H3(com.yy.hiyo.bbs.base.bean.sectioninfo.d r6) {
        long r0 = System.currentTimeMillis() / ((long) 1000);
        if (r0 >= r6.h()) goto L7;
        ActStatus r7 = ActStatus.Planning;
    L12:
        return r7.getValue();
    L7:
        if (r0 >= r6.h()) goto L9;
    L11:
        r7 = ActStatus.End;
        goto L12
    L9:
        if (r0 > r6.c()) goto L11;
        r7 = ActStatus.Beginning;
        goto L12
    }

    private final void J3() {
        if (w3() == true) goto L20;
        int r0 = this.h;
        if (r0 != ActStatus.Planning.getValue()) goto L10;
        a r1 = this.f;
        if (r1 == null) goto L21;
        r1.b();
        return;
    L21:
        return;
    L10:
        if (r0 != ActStatus.Beginning.getValue()) goto L15;
        a r2 = this.f;
        if (r2 == null) goto L23;
        r2.a();
        return;
    L23:
        return;
    L15:
        if (r0 != ActStatus.End.getValue()) goto L25;
        a r3 = this.f;
        if (r3 == null) goto L26;
        r3.d();
        return;
    L26:
        return;
    L25:
        return;
    }

    private final void K3() {
        YYTextView r0 = this.d.i;
        if (r0 != null) goto L5;
        return;
    L5:
        boolean r1 = true;
        if (r0 == null) goto L10;
        Layout r2 = r0.getLayout();
        if (r2 == null) goto L10;
        int r3 = r2.getEllipsisCount(this.d.i.getLineCount() - 1);
    L11:
        if (r3 <= 0) goto L23;
        YYTextView r4 = this.d.i;
        if (r4 != null) goto L15;
    L17:
        r1 = false;
    L18:
        if (r1 == false) goto L24;
        YYTextView r5 = this.d.l;
        if (r5 == null) goto L25;
        k.Y(r5);
        return;
    L25:
        return;
    L24:
        return;
    L15:
        if (r4.getMaxLines() != 1) goto L17;
    L23:
        return;
    L10:
        r3 = 0;
        goto L11
    }

    private final void L3(String r8, String r9, String r10, long r11, long r13) {
        com.yy.base.imageloader.g.R(this.d.g, r8, R.drawable.icon_default_photo);
        YYTextView r12 = this.d.j;
        if (r12 == null) goto L6;
        r12.setText(r9);
    L6:
        YYTextView r14 = this.d.i;
        if (r14 == null) goto L10;
        r14.setText(r10);
    L10:
        long r15 = 1000;
        String r0 = m.b(r11 * r15, "MM-dd-yyyy HH:mm");
        String r16 = m.b(r13 * r15, "MM-dd-yyyy HH:mm");
        Intrinsics.checkNotNullExpressionValue(r0, "startTime");
        List r17 = kotlin.text.h.J0(r0, new String[]{" "}, false, 0, 6, null);
        Intrinsics.checkNotNullExpressionValue(r16, "endTime");
        List r18 = kotlin.text.h.J0(r16, new String[]{" "}, false, 0, 6, null);
        YYTextView r19 = this.d.m;
        if (r19 != null) goto L14;
    L18:
        YYTextView r20 = this.d.k;
        if (r20 == null) goto L31;
        int r21 = this.h;
        if (r21 != ActStatus.Planning.getValue()) goto L26;
        int r22 = R.string.family_party_activity_book;
    L29:
        r20.setText(x0.k(r22));
        return;
    L26:
        if (r21 != ActStatus.Beginning.getValue()) goto L28;
        r22 = R.string.family_party_activity_join;
        goto L29
    L28:
        r22 = R.string.family_party_activity_end;
        goto L29
    L31:
        return;
    L14:
        if (e0.f() == false) goto L16;
        StringBuilder r110 = new StringBuilder();
        r110.append(x0.k(R.string.family_party_activity_time));
        r110.append(' ');
        r110.append((String) r17.get(0));
        r110.append(' ');
        r110.append((String) r17.get(1));
        r110.append('~');
        String r23 = (String) r18.get(1);
    L17:
        r110.append(r23);
        r19.setText(r110.toString());
        goto L18
    L16:
        r110 = new StringBuilder();
        r110.append((String) r18.get(1));
        r110.append('~');
        r110.append((String) r17.get(1));
        r110.append(' ');
        r110.append((String) r17.get(0));
        r110.append(' ');
        r23 = x0.k(R.string.family_party_activity_time);
        goto L17
    }

    private final boolean M3() {
        com.yy.hiyo.channel.base.service.j r0 = ((l) ServiceManagerProxy.getService(l.class)).T0();
        if (r0 == null) goto L11;
        com.yy.hiyo.channel.base.service.plugin.a r1 = r0.R2();
        if (r1 == null) goto L11;
        ChannelPluginData r2 = r1.yf();
        if (r2 == null) goto L11;
        if (r2.mode != 1) goto L11;
        return true;
    L11:
        return false;
    }

    private final boolean N3() {
        com.yy.hiyo.channel.base.service.j r0 = ((l) ServiceManagerProxy.getService(l.class)).T0();
        if (r0 == null) goto L9;
        d1 r1 = r0.t3();
        if (r1 == null) goto L9;
        if (r1.d4() != 1) goto L9;
        return true;
    L9:
        return false;
    }

    private static final void O3(FamilyPartyActivityJoinLayout r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.K3();
    }

    public static /* synthetic */ void r3(FamilyPartyActivityJoinLayout r0, View r1) {
        D3(r0, r1);
    }

    public static /* synthetic */ void s3(FamilyPartyActivityJoinLayout r0, View r1) {
        B3(r0, r1);
    }

    public static /* synthetic */ void t3(FamilyPartyActivityJoinLayout r0) {
        O3(r0);
    }

    public static /* synthetic */ void u3(FamilyPartyActivityJoinLayout r0, View r1) {
        C3(r0, r1);
    }

    public static /* synthetic */ void v3(FamilyPartyActivityJoinLayout r0, View r1) {
        z3(r0, r1);
    }

    private final boolean w3() {
        if (N3() == true) goto L5;
    L8:
        return false;
    L5:
        if (M3() == false) goto L8;
        ToastUtils.m(getContext(), R.string.tips_family_party_join_family, 0);
        return true;
    }

    private final void y3() {
        this.d.f.setOnClickListener(new e(this));
        this.d.k.setOnClickListener(new f(this));
        this.d.l.setOnClickListener(new g(this));
        this.d.d.setOnClickListener(new h(this));
        if (com.yy.base.g.f == false) goto L5;
        YYTextView r0 = this.d.h;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.mTvActId");
        k.Y(r0);
        return;
    L5:
        YYTextView r1 = this.d.h;
        Intrinsics.checkNotNullExpressionValue(r1, "binding.mTvActId");
        k.E(r1);
    }

    private static final void z3(FamilyPartyActivityJoinLayout r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        a r2 = r0.f;
        if (r2 == null) goto L6;
        r2.e();
        return;
    }

    @Nullable
    public final a getMListener() {
        return this.f;
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // android.view.View
    protected void onVisibilityChanged(@NotNull View r2, int r3) {
        Intrinsics.checkNotNullParameter(r2, "changedView");
        if (r3 == 0) goto L8;
        YYTextView r4 = this.d.i;
        if (r4 == null) goto L11;
        r4.setMaxLines(1);
        return;
    L11:
        return;
    L8:
        u.U(new i(this));
    }

    public final void setData(@Nullable com.yy.hiyo.bbs.base.bean.sectioninfo.d r10) {
        if (r10 == null) goto L5;
        this.h = H3(r10);
        L3(r10.d(), r10.f(), r10.b(), r10.h(), r10.c());
        return;
    }

    public final void setData(@Nullable com.yy.hiyo.channel.base.service.familypartyactivity.a r10) {
        if (r10 == null) goto L8;
        this.h = r10.h();
        L3(r10.e().a(), r10.f(), r10.c(), r10.g(), r10.d());
        YYTextView r0 = this.d.h;
        if (r0 == null) goto L9;
        r0.setText(r10.a());
        return;
    L9:
        return;
    }

    public final void setData(@Nullable Act r10) {
        if (r10 == null) goto L8;
        this.h = (int) r10.status.longValue();
        String r2 = r10.family.avatar;
        String r3 = r10.name;
        String r4 = r10.desc;
        Long r0 = r10.start_at;
        Intrinsics.checkNotNullExpressionValue(r0, "it.start_at");
        long r5 = r0.longValue();
        Long r1 = r10.end_at;
        Intrinsics.checkNotNullExpressionValue(r1, "it.end_at");
        L3(r2, r3, r4, r5, r1.longValue());
        YYTextView r6 = this.d.h;
        if (r6 == null) goto L9;
        r6.setText(r10.act_id);
        return;
    L9:
        return;
    }

    public final void setFromBBS(boolean r3) {
        if (r3 == false) goto L5;
        YYImageView r4 = this.d.f;
        Intrinsics.checkNotNullExpressionValue(r4, "binding.mIvBtnReport");
        k.E(r4);
        YYImageView r5 = this.d.d;
        Intrinsics.checkNotNullExpressionValue(r5, "binding.ivClose");
        k.E(r5);
        return;
    L5:
        YYImageView r6 = this.d.f;
        Intrinsics.checkNotNullExpressionValue(r6, "binding.mIvBtnReport");
        k.Y(r6);
        YYImageView r7 = this.d.d;
        Intrinsics.checkNotNullExpressionValue(r7, "binding.ivClose");
        k.Y(r7);
    }

    public final void setMListener(@Nullable a r1) {
        this.f = r1;
    }
}
