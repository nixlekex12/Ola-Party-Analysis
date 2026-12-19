package com.yy.im.recharge;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.live.party.R;
import com.yy.appbase.data.ImMessageDBBean;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.e;
import com.yy.hiyo.im.v;
import com.yy.im.chatim.OfficialContext;
import com.yy.im.module.room.i;
import com.yy.im.module.room.utils.n;
import com.yy.weight.YYPlaceHolderView;
import java.util.ArrayList;
import java.util.List;
import kotlin.j;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.k;
import me.drakeet.multitype.f;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class RechargeAccountPage extends YYFrameLayout implements i {

    @NotNull
    private com.yy.im.module.room.callback.c a;
    private long b;

    @NotNull
    private final OfficialContext c;
    private RecyclerView d;
    private YYImageView f;
    private f g;
    public YYPlaceHolderView h;
    public YYPlaceHolderView i;
    private YYFrameLayout j;

    @NotNull
    private final List<com.yy.hiyo.im.base.data.c> k;

    @Nullable
    private String l;

    @NotNull
    private final j m;

    @Nullable
    private com.yy.im.report.a n;

    public RechargeAccountPage(@Nullable Context r2, @NotNull com.yy.im.module.room.callback.c r3, long r4, @NotNull OfficialContext r6) {
        Intrinsics.checkNotNullParameter(r3, "mMsgUiCallback");
        Intrinsics.checkNotNullParameter(r6, "officialContext");
        super(r2);
        this.a = r3;
        this.b = r4;
        this.c = r6;
        this.k = new ArrayList();
        this.m = k.b(RechargeAccountPage$officialAdapterHelper$2.INSTANCE);
        this.l = v.e(com.yy.appbase.account.b.n(), this.b);
        this.n = new com.yy.im.report.a();
        initView();
        lc();
    }

    public static /* synthetic */ void gc(RechargeAccountPage r0, View r1) {
        mc(r0, r1);
    }

    private final n getOfficialAdapterHelper() {
        return (n) this.m.getValue();
    }

    private final int hc(long r7) {
        List<com.yy.hiyo.im.base.data.c> r0 = this.k;
        int r1 = r0.size();
        int r2 = 0;
    L3:
        if (r2 >= r1) goto L10;
        com.yy.hiyo.im.base.data.c r3 = r0.get(r2);
        if ((r3 instanceof com.yy.im.model.a) == false) goto L9;
        if (((com.yy.im.model.a) r3).a.getClientSendTime() != r7) goto L9;
        return r2;
    L9:
        r2 = r2 + 1;
        goto L3
    L10:
        return -1;
    }

    private final void initView() {
        LayoutInflater.from(getContext()).inflate(R.layout.layout_recharge_account, this, true);
        View r0 = findViewById(R.id.rv_chat);
        Intrinsics.checkNotNullExpressionValue(r0, "findViewById(R.id.rv_chat)");
        this.d = (RecyclerView) r0;
        View r1 = findViewById(R.id.iv_back);
        Intrinsics.checkNotNullExpressionValue(r1, "findViewById(R.id.iv_back)");
        YYImageView r2 = (YYImageView) r1;
        this.f = r2;
        if (r2 != null) goto L5;
        Intrinsics.x("mBack");
        r2 = null;
    L5:
        r2.setOnClickListener(new c(this));
        View r3 = findViewById(R.id.tab_holder);
        Intrinsics.checkNotNullExpressionValue(r3, "findViewById(R.id.tab_holder)");
        setMTabHolder((YYPlaceHolderView) r3);
        View r4 = findViewById(R.id.banner_holder);
        Intrinsics.checkNotNullExpressionValue(r4, "findViewById(R.id.banner_holder)");
        setMBannerHolder((YYPlaceHolderView) r4);
        View r5 = findViewById(R.id.chat_layout);
        Intrinsics.checkNotNullExpressionValue(r5, "findViewById(R.id.chat_layout)");
        this.j = (YYFrameLayout) r5;
    }

    private final int jc(String r7) {
        if (r7 == null) goto L18;
        int r2 = 0;
        if (r7.length() != 0) goto L7;
        boolean r1 = true;
    L8:
        if (r1 == true) goto L24;
        List<com.yy.hiyo.im.base.data.c> r3 = this.k;
        int r4 = r3.size();
    L11:
        if (r2 >= r4) goto L25;
        com.yy.hiyo.im.base.data.c r5 = r3.get(r2);
        if ((r5 instanceof com.yy.im.model.a) == false) goto L17;
        if (Intrinsics.c(r7, ((com.yy.im.model.a) r5).a.getTag()) == false) goto L17;
        return r2;
    L17:
        r2 = r2 + 1;
        goto L11
    L25:
        return -1;
    L24:
        return -1;
    L7:
        r1 = false;
        goto L8
    L18:
        return -1;
    }

    private final void lc() {
        this.g = new f(this.k);
        n r0 = getOfficialAdapterHelper();
        f r1 = this.g;
        f r3 = null;
        if (r1 != null) goto L5;
        Intrinsics.x("mChatMessageAdapter");
        r1 = null;
    L5:
        r0.b(r1, this.c);
        RecyclerView r2 = this.d;
        if (r2 != null) goto L8;
        Intrinsics.x("mRvChat");
        r2 = null;
    L8:
        r2.setItemAnimator(null);
        RecyclerView r4 = this.d;
        if (r4 != null) goto L11;
        Intrinsics.x("mRvChat");
        r4 = null;
    L11:
        r4.setLayoutManager(new LinearLayoutManager(getContext(), 1, false));
        RecyclerView r5 = this.d;
        if (r5 != null) goto L14;
        Intrinsics.x("mRvChat");
        r5 = null;
    L14:
        f r6 = this.g;
        if (r6 != null) goto L17;
        Intrinsics.x("mChatMessageAdapter");
    L18:
        r5.setAdapter(r3);
        pc();
        return;
    L17:
        r3 = r6;
        goto L18
    }

    private static final void mc(RechargeAccountPage r1, View r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.a.L9(r2);
    }

    @NotNull
    public final YYPlaceHolderView getMBannerHolder() {
        YYPlaceHolderView r0 = this.i;
        if (r0 == null) goto L5;
        return r0;
    L5:
        Intrinsics.x("mBannerHolder");
        return null;
    }

    @NotNull
    public final YYPlaceHolderView getMTabHolder() {
        YYPlaceHolderView r0 = this.h;
        if (r0 == null) goto L5;
        return r0;
    L5:
        Intrinsics.x("mTabHolder");
        return null;
    }

    public final long getMTargetUid() {
        return this.b;
    }

    @NotNull
    public final List<com.yy.hiyo.im.base.data.c> getMsgData() {
        return this.k;
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    public final void pc() {
        this.a.OL(this.l, this);
    }

    public final void qc(@NotNull ImMessageDBBean r5) {
        Intrinsics.checkNotNullParameter(r5, "imMessage");
        if (r5.getContentType() != 2) goto L9;
        if (jc(r5.getTag()) < 0) goto L9;
        uc(r5);
        return;
    L9:
        if (hc(r5.getClientSendTime()) < 0) goto L12;
        m.w("RechargeAccountPage", "this id of the message has bean added :%d", new Object[]{Long.valueOf(r5.getClientSendTime())});
        return;
    L12:
        this.k.add(new com.yy.im.model.a(r5));
        f r6 = this.g;
        if (r6 != null) goto L15;
        Intrinsics.x("mChatMessageAdapter");
        r6 = null;
    L15:
        r6.notifyDataSetChanged();
        wc();
    }

    @Override // com.yy.im.module.room.i
    public void r8(@Nullable List<com.yy.im.model.a> r2) {
        this.k.clear();
        if (r2 == null) goto L5;
        this.k.addAll(r2);
    L5:
        f r3 = this.g;
        if (r3 != null) goto L8;
        Intrinsics.x("mChatMessageAdapter");
        r3 = null;
    L8:
        r3.notifyDataSetChanged();
        wc();
    }

    public final void setMBannerHolder(@NotNull YYPlaceHolderView r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.i = r2;
    }

    public final void setMTabHolder(@NotNull YYPlaceHolderView r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.h = r2;
    }

    public final void setMTargetUid(long r1) {
        this.b = r1;
    }

    public final void uc(@NotNull ImMessageDBBean r6) {
        Intrinsics.checkNotNullParameter(r6, "imMessage");
        if (r6.getContentType() == 2) goto L5;
        int r0 = hc(r6.getClientSendTime());
    L10:
        if (r0 <= (-1)) goto L16;
        this.k.remove(r0);
        com.yy.im.model.a r1 = new com.yy.im.model.a(r6);
        this.k.add(r0, r1);
        f r7 = this.g;
        if (r7 != null) goto L14;
        Intrinsics.x("mChatMessageAdapter");
        r7 = null;
    L14:
        r7.notifyDataSetChanged();
        return;
    L16:
        return;
    L5:
        if (r6.getToUserId() == this.b) goto L7;
        return;
    L7:
        r0 = jc(r6.getTag());
        goto L10
    }

    public final void wc() {
        f r0 = this.g;
        f r2 = null;
        if (r0 != null) goto L6;
        Intrinsics.x("mChatMessageAdapter");
        r0 = null;
    L6:
        if (r0.getItemCount() < 1) goto L16;
        RecyclerView r1 = this.d;
        if (r1 != null) goto L10;
        Intrinsics.x("mRvChat");
        r1 = null;
    L10:
        f r4 = this.g;
        if (r4 != null) goto L13;
        Intrinsics.x("mChatMessageAdapter");
    L14:
        r1.scrollToPosition(r2.getItemCount() - 1);
        return;
    L13:
        r2 = r4;
        goto L14
    }
}
