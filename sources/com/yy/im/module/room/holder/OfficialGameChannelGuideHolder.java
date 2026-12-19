package com.yy.im.module.room.holder;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.data.ImMessageDBBean;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public final class OfficialGameChannelGuideHolder extends ChatBaseHolder {

    @NotNull
    public static final a Companion = null;

    @NotNull
    private final com.yy.hiyo.mvp.base.h baseRecyclerAdapter;

    @NotNull
    private final View container;

    @NotNull
    private final kotlin.j ivImage$delegate;

    @NotNull
    private final kotlin.j jumpTv$delegate;

    @NotNull
    private final kotlin.j tvContent$delegate;

    @NotNull
    private final kotlin.j tvTime$delegate;

    public static final class a {

        /* JADX INFO: renamed from: com.yy.im.module.room.holder.OfficialGameChannelGuideHolder$a$a, reason: collision with other inner class name */
        public static final class C2613a extends BaseItemBinder<com.yy.im.model.a, OfficialGameChannelGuideHolder> {
            final /* synthetic */ com.yy.hiyo.mvp.base.h b;

            C2613a(com.yy.hiyo.mvp.base.h r1) {
                this.b = r1;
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
            protected OfficialGameChannelGuideHolder q(@NotNull LayoutInflater r4, @NotNull ViewGroup r5) {
                Intrinsics.checkNotNullParameter(r4, "inflater");
                Intrinsics.checkNotNullParameter(r5, "parent");
                View r6 = r4.inflate(R.layout.layout_item_channel_guide, r5, false);
                Intrinsics.checkNotNullExpressionValue(r6, "inflater.inflate(R.layou…nel_guide, parent, false)");
                return new OfficialGameChannelGuideHolder(r6, this.b);
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final BaseItemBinder<com.yy.im.model.a, OfficialGameChannelGuideHolder> a(@NotNull com.yy.hiyo.mvp.base.h r2) {
            Intrinsics.checkNotNullParameter(r2, "provider");
            return new C2613a(r2);
        }
    }

    static {
        Companion = new a(null);
    }

    public OfficialGameChannelGuideHolder(@NotNull View r2, @NotNull com.yy.hiyo.mvp.base.h r3) {
        Intrinsics.checkNotNullParameter(r2, "container");
        Intrinsics.checkNotNullParameter(r3, "baseRecyclerAdapter");
        super(r2, r3);
        this.container = r2;
        this.baseRecyclerAdapter = r3;
        LazyThreadSafetyMode r4 = LazyThreadSafetyMode.NONE;
        this.tvContent$delegate = kotlin.k.a(r4, new OfficialGameChannelGuideHolder$tvContent$2(this));
        this.tvTime$delegate = kotlin.k.a(r4, new OfficialGameChannelGuideHolder$tvTime$2(this));
        this.ivImage$delegate = kotlin.k.a(r4, new OfficialGameChannelGuideHolder$ivImage$2(this));
        this.jumpTv$delegate = kotlin.k.b(new OfficialGameChannelGuideHolder$jumpTv$2(this));
    }

    private final RecycleImageView getIvImage() {
        return (RecycleImageView) this.ivImage$delegate.getValue();
    }

    private final YYTextView getJumpTv() {
        return (YYTextView) this.jumpTv$delegate.getValue();
    }

    private final YYTextView getTvContent() {
        return (YYTextView) this.tvContent$delegate.getValue();
    }

    private final YYTextView getTvTime() {
        return (YYTextView) this.tvTime$delegate.getValue();
    }

    @NotNull
    public final com.yy.hiyo.mvp.base.h getBaseRecyclerAdapter() {
        return this.baseRecyclerAdapter;
    }

    @NotNull
    public final View getContainer() {
        return this.container;
    }

    @Override // com.yy.im.module.room.holder.ChatBaseHolder, com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder, com.yy.base.memoryrecycle.views.g.a
    public /* bridge */ /* synthetic */ void onStartAnimation(com.yy.base.memoryrecycle.views.g r1, Animation r2) {
        com.yy.base.memoryrecycle.views.f.a(this, r1, r2);
    }

    public void setData(@NotNull com.yy.im.model.a r5) {
        Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.DATA);
        super.setData(r5);
        setFormatTimeInfo(getTvTime(), r5);
        RecycleImageView r0 = getIvImage();
        ImMessageDBBean r1 = r5.a;
        String r2 = null;
        if (r1 == null) goto L5;
        String r3 = r1.getImageUrl();
    L6:
        com.yy.base.imageloader.g.S(r0, r3, R.drawable.bg_official_sys_notice_loading, R.drawable.bg_official_sys_notice_loading);
        YYTextView r4 = getTvContent();
        ImMessageDBBean r6 = r5.a;
        if (r6 == null) goto L9;
        r2 = r6.getContent();
    L9:
        r4.setText(r2);
        getJumpTv().setText(com.yy.base.utils.x0.k(R.string.short_tips_tab_challenge));
        return;
    L5:
        r3 = null;
        goto L6
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        setData((com.yy.im.model.a) r1);
    }
}
