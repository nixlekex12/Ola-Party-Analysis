package com.yy.hiyo.channel.component.bottombar.v2.bigface;

import android.content.Context;
import android.view.LayoutInflater;
import android.widget.RelativeLayout;
import com.google.android.gms.common.util.CollectionUtils;
import com.live.party.R;
import com.yy.appbase.data.FaceDbBean;
import com.yy.appbase.ui.widget.tablayout.SlidingTabLayout;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.e0;
import com.yy.framework.core.ui.l;
import com.yy.hiyo.channel.cbase.AbsChannelWindow;
import com.yy.hiyo.channel.cbase.channelhiido.RoomTrack;
import com.yy.hiyo.channel.component.bottombar.InputDialog;
import com.yy.hiyo.channel.component.bottombar.c0;
import com.yy.hiyo.channel.component.play.g;
import com.yy.weight.viewpager.YYViewPager;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.room.api.bigemoji.EmojiCase;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class e extends YYConstraintLayout {

    @NotNull
    private final Context d;

    @NotNull
    private final String f;

    @Nullable
    private com.yy.hiyo.channel.component.bottombar.v2.bigface.a g;

    @Nullable
    private com.yy.hiyo.channel.component.bottombar.v2.bigface.a h;

    @Nullable
    private InputDialog.b i;

    @Nullable
    private g j;

    @NotNull
    private ArrayList<com.yy.hiyo.channel.component.play.common.b> k;

    @Nullable
    private SlidingTabLayout l;

    @Nullable
    private YYViewPager m;

    @Nullable
    private l n;

    @Nullable
    private AbsChannelWindow o;

    @Nullable
    private c0 p;

    public static final class a implements com.yy.hiyo.channel.component.bottombar.v2.bigface.a.b {
        final /* synthetic */ e a;

        a(e r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.component.bottombar.v2.bigface.a.b
        public void a(@NotNull List<? extends FaceDbBean> r2) {
            Intrinsics.checkNotNullParameter(r2, "paymentList");
            e.v3(this.a, r2);
        }
    }

    public static final class b implements com.yy.hiyo.channel.base.callback.bigface.a {
        final /* synthetic */ e a;

        b(e r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.base.callback.bigface.a
        public boolean a(@NotNull FaceDbBean r4) {
            Intrinsics.checkNotNullParameter(r4, "faceBean");
            c0 r0 = e.t3(this.a);
            if (r0 != null) goto L5;
        L7:
            boolean r1 = false;
        L8:
            int r5 = r4.getCases();
            if (r1 == false) goto L16;
            if (r5 == EmojiCase.EMOJI_CASE_VIDEO_ROOM.getValue()) goto L20;
            return false;
        L20:
            return true;
        L16:
            if (r5 != EmojiCase.EMOJI_CASE_VIDEO_ROOM.getValue()) goto L21;
            return false;
        L21:
            return true;
        L5:
            if (r0.Le() != true) goto L7;
            r1 = true;
            goto L8
        }
    }

    public static final class c extends l.f {
        final /* synthetic */ e a;

        c(e r1) {
            this.a = r1;
        }

        @Override // com.yy.framework.core.ui.l.f, com.yy.framework.core.ui.l.e
        public void N8(@Nullable l r1, boolean r2) {
            SlidingTabLayout r3 = e.u3(this.a);
            if (r3 == null) goto L7;
            r3.setCurrentTab(0);
            return;
        }
    }

    public e(@NotNull Context r2, @NotNull String r3) {
        Intrinsics.checkNotNullParameter(r2, "mContext");
        Intrinsics.checkNotNullParameter(r3, "channleId");
        super(r2);
        this.d = r2;
        this.f = r3;
        this.k = new ArrayList();
        LayoutInflater.from(r2).inflate(R.layout.layout_bigface_dialog_channel, this, true);
        setBackgroundResource(R.color.color_f105272735);
        this.l = (SlidingTabLayout) findViewById(R.id.tabs);
        this.m = (YYViewPager) findViewById(R.id.viewPager);
        this.j = new g(this.k);
        YYViewPager r4 = this.m;
        Intrinsics.e(r4);
        r4.setAdapter(this.j);
        SlidingTabLayout r5 = this.l;
        Intrinsics.e(r5);
        r5.setViewPager(this.m);
        w3();
    }

    private static final void B3(e r3, FaceDbBean r4) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        InputDialog.b r0 = r3.i;
        if (r0 == null) goto L5;
        r0.Y7(r4);
    L5:
        if (r4 == null) goto L7;
        RoomTrack.INSTANCE.onFaceItemClick(r3.f, r4.getFaceId(), "2");
    L7:
        r3.n7(r3.o);
    }

    public static /* synthetic */ void r3(e r0, FaceDbBean r1) {
        y3(r0, r1);
    }

    public static /* synthetic */ void s3(e r0, FaceDbBean r1) {
        B3(r0, r1);
    }

    public static final /* synthetic */ c0 t3(e r0) {
        return r0.p;
    }

    public static final /* synthetic */ SlidingTabLayout u3(e r0) {
        return r0.l;
    }

    public static final /* synthetic */ void v3(e r0, List r1) {
        r0.z3(r1);
    }

    private final void w3() {
        if (this.g != null) goto L5;
        com.yy.hiyo.channel.component.bottombar.v2.bigface.a r0 = new com.yy.hiyo.channel.component.bottombar.v2.bigface.a(this.d, new com.yy.hiyo.channel.component.bottombar.v2.bigface.c(this), com.yy.hiyo.channel.component.bottombar.v2.bigface.a.z.a(), new a(this));
        this.g = r0;
        Intrinsics.e(r0);
        r0.setChannelId(this.f);
        com.yy.hiyo.channel.component.bottombar.v2.bigface.a r1 = this.g;
        Intrinsics.e(r1);
        r1.setBigFaceFilter(new b(this));
    L5:
        com.yy.hiyo.channel.component.bottombar.v2.bigface.a r2 = this.g;
        if (r2 == null) goto L9;
        r2.Kc();
        return;
    }

    private static final void y3(e r3, FaceDbBean r4) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        InputDialog.b r0 = r3.i;
        if (r0 == null) goto L5;
        r0.Y7(r4);
    L5:
        if (r4 == null) goto L7;
        RoomTrack.INSTANCE.onFaceItemClick(r3.f, r4.getFaceId(), "2");
    L7:
        r3.n7(r3.o);
    }

    private final void z3(List<? extends FaceDbBean> r10) {
        ArrayList r0 = new ArrayList();
        r0.add(new com.yy.hiyo.channel.component.play.common.b(this.g, x0.k(R.string.daily)));
        if (CollectionUtils.isEmpty(r10) == false) goto L5;
    L10:
        g r11 = this.j;
        Intrinsics.e(r11);
        r11.b(r0);
        SlidingTabLayout r12 = this.l;
        Intrinsics.e(r12);
        r12.r();
        return;
    L5:
        if (this.h != null) goto L9;
        com.yy.hiyo.channel.component.bottombar.v2.bigface.a r1 = new com.yy.hiyo.channel.component.bottombar.v2.bigface.a(this.d, new d(this), com.yy.hiyo.channel.component.bottombar.v2.bigface.a.z.b(), null, 8, null);
        this.h = r1;
        r1.setChannelId(this.f);
        com.yy.hiyo.channel.component.bottombar.v2.bigface.a r2 = this.h;
        if (r2 == null) goto L9;
        Intrinsics.f(r10, "null cannot be cast to non-null type java.util.ArrayList<com.yy.appbase.data.FaceDbBean>");
        r2.setData((ArrayList) r10);
    L9:
        r0.add(new com.yy.hiyo.channel.component.play.common.b(this.h, x0.k(R.string.hago)));
        goto L10
    }

    public final void a0(@Nullable AbsChannelWindow r4) {
        this.o = r4;
        RelativeLayout.LayoutParams r0 = new RelativeLayout.LayoutParams(-1, -2);
        r0.addRule(12);
        if (this.n != null) goto L5;
        l r1 = new l(getContext());
        this.n = r1;
        Intrinsics.e(r1);
        l r2 = this.n;
        Intrinsics.e(r2);
        r1.setShowAnim(r2.createBottomShowAnimation());
        l r3 = this.n;
        Intrinsics.e(r3);
        l r5 = this.n;
        Intrinsics.e(r5);
        r3.setHideAnim(r5.createBottomHideAnimation());
        l r6 = this.n;
        Intrinsics.e(r6);
        r6.setListener(new c(this));
    L5:
        l r7 = this.n;
        Intrinsics.e(r7);
        r7.setContent(this, r0);
        if (r4 == null) goto L11;
        e0 r8 = r4.getPanelLayer();
        if (r8 == null) goto L12;
        r8.xc(this.n, true);
        return;
    L12:
        return;
    }

    @NotNull
    public final String getChannleId() {
        return this.f;
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void n7(@Nullable AbsChannelWindow r3) {
        if (this.n == null) goto L10;
        if (r3 == null) goto L8;
        e0 r4 = r3.getPanelLayer();
        if (r4 == null) goto L8;
        r4.jc(this.n, true);
    L8:
        this.n = null;
        return;
    }

    public final void setOnDialogListener(@NotNull InputDialog.b r2) {
        Intrinsics.checkNotNullParameter(r2, "callback");
        this.i = r2;
    }

    public final void setPresenter(@NotNull c0 r2) {
        Intrinsics.checkNotNullParameter(r2, "presenter");
        this.p = r2;
    }
}
