package com.yy.hiyo.bbs.bussiness.discovery.holder.share;

import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.hiyo.bbs.base.bean.c;
import com.yy.hiyo.bbs.bussiness.discovery.holder.BaseDiscoverHolder;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public abstract class c<DATA extends com.yy.hiyo.bbs.base.bean.c> extends BaseDiscoverHolder<DATA> {

    @NotNull
    private final Function2<Integer, com.yy.hiyo.bbs.base.bean.c, Unit> y;

    @NotNull
    private final YYTextView z;

    /* JADX WARN: Multi-variable type inference failed */
    public c(@NotNull ViewGroup r2, int r3, boolean r4, @NotNull Function2<? super Integer, ? super com.yy.hiyo.bbs.base.bean.c, Unit> r5) {
        Intrinsics.checkNotNullParameter(r2, "parent");
        Intrinsics.checkNotNullParameter(r5, "onInviteClickedListener");
        super(r2, r3, r4);
        this.y = r5;
        YYTextView r6 = new YYTextView(r2.getContext());
        r6.setLayoutParams(new ViewGroup.MarginLayoutParams(-2, w0.d(28)));
        r6.setGravity(17);
        float r7 = 12;
        r6.setPadding(w0.d(r7), 0, w0.d(r7), 0);
        r6.setMaxWidth(w0.d(80));
        r6.setMaxLines(1);
        r6.setEllipsize(TextUtils.TruncateAt.END);
        r6.setOnClickListener(new b(this));
        this.z = r6;
    }

    public static /* synthetic */ void Q(c r0, View r1) {
        R(r0, r1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static final void R(c r2, View r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        com.yy.hiyo.bbs.base.bean.c r4 = (com.yy.hiyo.bbs.base.bean.c) r2.getData();
        if (r4 != null) goto L6;
        return;
    L6:
        if (r2.getAdapterPosition() != (-1)) goto L8;
        return;
    L8:
        r2.y.invoke(Integer.valueOf(r2.getAdapterPosition()), r4);
    }

    @Override // com.yy.hiyo.bbs.bussiness.discovery.holder.BaseDiscoverHolder
    public void O(@NotNull DATA r3) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.DATA);
        super.O(r3);
        N(this.z);
        YYTextView r0 = this.z;
        if (r3.b() == false) goto L5;
        r0.setText(x0.k(R.string.btn_invite_friend_invited_capitalize));
        r0.setTextColor(-1);
        int r4 = R.drawable.shape_invite_friend_status_disable;
    L6:
        r0.setBackgroundResource(r4);
        return;
    L5:
        r0.setText(x0.k(R.string.btn_invite_friend_invitable_capitalize));
        r0.setTextColor(-1);
        r4 = R.drawable.shape_invite_friend_status_invitable;
        goto L6
    }

    @Override // com.yy.hiyo.bbs.bussiness.discovery.holder.BaseDiscoverHolder, com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        O((com.yy.hiyo.bbs.base.bean.c) r1);
    }
}
