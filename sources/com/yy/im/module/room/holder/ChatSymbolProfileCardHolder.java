package com.yy.im.module.room.holder;

import android.graphics.Rect;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.flexbox.FlexboxLayoutManager;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.kvo.HeadFrameType;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.appbase.unifyconfig.config.data.ProfileLabel;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.im.chatim.IMContext;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.uinfo.api.uinfo.ESexType;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class ChatSymbolProfileCardHolder extends ChatBaseHolder {

    @NotNull
    public static final b Companion = null;

    @NotNull
    private final com.yy.im.databinding.m binding;

    @NotNull
    private final com.yy.base.event.kvo.helper.a kvoBinder;

    @NotNull
    private final me.drakeet.multitype.f labelAdapter;

    @NotNull
    private final IMContext mvpContext;

    public static final class a extends RecyclerView.l {
        private final int a;

        a() {
            this.a = com.yy.base.utils.w0.d(5.0f);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.l
        public void getItemOffsets(@NotNull Rect r2, @NotNull View r3, @NotNull RecyclerView r4, @NotNull RecyclerView.x r5) {
            Intrinsics.checkNotNullParameter(r2, "outRect");
            Intrinsics.checkNotNullParameter(r3, "view");
            Intrinsics.checkNotNullParameter(r4, "parent");
            Intrinsics.checkNotNullParameter(r5, "state");
            if (com.yy.base.utils.e0.i() == false) goto L5;
            int r6 = this.a;
            r2.set(r6, r6, 0, 0);
            return;
        L5:
            int r7 = this.a;
            r2.set(0, r7, r7, 0);
        }
    }

    public static final class b {

        public static final class a extends BaseItemBinder<com.yy.im.model.a, ChatSymbolProfileCardHolder> {
            final /* synthetic */ IMContext b;

            a(IMContext r1) {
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
            protected ChatSymbolProfileCardHolder q(@NotNull LayoutInflater r3, @NotNull ViewGroup r4) {
                Intrinsics.checkNotNullParameter(r3, "inflater");
                Intrinsics.checkNotNullParameter(r4, "parent");
                com.yy.im.databinding.m r5 = com.yy.im.databinding.m.c(r3, r4, false);
                Intrinsics.checkNotNullExpressionValue(r5, "inflate(inflater, parent, false)");
                return new ChatSymbolProfileCardHolder(r5, this.b);
            }
        }

        private b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final BaseItemBinder<com.yy.im.model.a, ChatSymbolProfileCardHolder> a(@NotNull IMContext r2) {
            Intrinsics.checkNotNullParameter(r2, "context");
            return new a(r2);
        }
    }

    public static final class c extends BaseItemBinder.ViewHolder<ProfileLabel> {

        @NotNull
        private final com.yy.im.databinding.n b;

        public c(@NotNull ViewGroup r2, @NotNull com.yy.im.databinding.n r3) {
            Intrinsics.checkNotNullParameter(r2, "parent");
            Intrinsics.checkNotNullParameter(r3, "vb");
            super(r3.b());
            this.b = r3;
        }

        public /* synthetic */ c(ViewGroup r1, com.yy.im.databinding.n r2, int r3, DefaultConstructorMarker r4) {
            if ((r3 & 2) == 0) goto L5;
            r2 = com.yy.im.databinding.n.c(LayoutInflater.from(r1.getContext()), r1, false);
            Intrinsics.checkNotNullExpressionValue(r2, "inflate(\n            Lay…          false\n        )");
        L5:
            this(r1, r2);
        }

        public void s(@NotNull ProfileLabel r2) {
            Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
            super.setData(r2);
            this.b.b.setText(r2.getName());
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
        public /* bridge */ /* synthetic */ void setData(ProfileLabel r1) {
            s(r1);
        }
    }

    @SourceDebugExtension
    public static final class d implements com.yy.appbase.service.callback.t {
        final /* synthetic */ ChatSymbolProfileCardHolder a;

        d(ChatSymbolProfileCardHolder r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.service.callback.t
        public void a(@Nullable String r1, long r2) {
        }

        @Override // com.yy.appbase.service.callback.t
        public void b(@NotNull List<UserInfoKS> r4) {
            Intrinsics.checkNotNullParameter(r4, "userInfoList");
            UserInfoKS r5 = (UserInfoKS) kotlin.collections.r.j0(r4);
            if (r5 == null) goto L10;
            ChatSymbolProfileCardHolder r0 = this.a;
            r0.getBinding().j.setText(r5.nick);
            r0.showAvatar(r0.getBinding().d.getCircleImageView(), r5);
            ChatSymbolProfileCardHolder.access$setUserSexLocation(r0, r5);
            r0.getBinding().o.setText(r5.sign);
            YYTextView r1 = r0.getBinding().o;
            Intrinsics.checkNotNullExpressionValue(r1, "binding.signatureTv");
            if (CommonExtensionsKt.k(r5.sign) == false) goto L7;
            int r2 = 0;
        L8:
            r1.setVisibility(r2);
            ChatSymbolProfileCardHolder.access$setLabels(r0, r5.label);
            return;
        L7:
            r2 = 8;
            goto L8
        }
    }

    static {
        Companion = new b(null);
    }

    public ChatSymbolProfileCardHolder(@NotNull com.yy.im.databinding.m r4, @NotNull IMContext r5) {
        Intrinsics.checkNotNullParameter(r4, "binding");
        Intrinsics.checkNotNullParameter(r5, "mvpContext");
        super(r4.b(), r5);
        this.binding = r4;
        this.mvpContext = r5;
        this.kvoBinder = new com.yy.base.event.kvo.helper.a(this);
        me.drakeet.multitype.f r6 = new me.drakeet.multitype.f();
        this.labelAdapter = r6;
        CommonExtensionsKt.s(r6, ProfileLabel.class, AnonymousClass1.INSTANCE);
        FlexboxLayoutManager r0 = new FlexboxLayoutManager(this.itemView.getContext());
        r0.setFlexDirection(0);
        r0.setFlexWrap(1);
        r0.setJustifyContent(0);
        r4.k.setLayoutManager(r0);
        r4.k.setAdapter(r6);
        r4.k.addItemDecoration(new a());
        r4.b().setOnClickListener(new u1(this));
    }

    private static final void _init_$lambda$0(ChatSymbolProfileCardHolder r2, View r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        r2.mvpContext.u().D(r2.getData().a.getToUserId(), 7);
    }

    public static final /* synthetic */ me.drakeet.multitype.f access$getLabelAdapter$p(ChatSymbolProfileCardHolder r0) {
        return r0.labelAdapter;
    }

    public static final /* synthetic */ void access$setLabels(ChatSymbolProfileCardHolder r0, String r1) {
        r0.setLabels(r1);
    }

    public static final /* synthetic */ void access$setUserSexLocation(ChatSymbolProfileCardHolder r0, UserInfoKS r1) {
        r0.setUserSexLocation(r1);
    }

    public static /* synthetic */ void s(ChatSymbolProfileCardHolder r0, View r1) {
        _init_$lambda$0(r0, r1);
    }

    private final void setLabels(String r4) {
        List<Integer> r5 = com.yy.base.utils.json.a.i(r4, Integer.TYPE);
        com.yy.base.logger.m.l("lzw-tag", "labelIds = " + r5, new Object[0]);
        com.yy.hiyo.user.base.a r0 = (com.yy.hiyo.user.base.a) ServiceManagerProxy.getService(com.yy.hiyo.user.base.a.class);
        Intrinsics.checkNotNullExpressionValue(r5, "labelIds");
        r0.gA(r5, new C40451(this));
    }

    private final void setUserSexLocation(UserInfoKS r7) {
        YYImageView r0 = this.binding.m;
        int r1 = r7.sex;
        ESexType r2 = ESexType.ESTFemale;
        if (r1 != r2.getValue()) goto L5;
        int r3 = R.drawable.icon_female_red_tag;
    L6:
        r0.setImageResource(r3);
        YYView r4 = this.binding.l;
        if (r7.sex != r2.getValue()) goto L9;
        int r5 = R.drawable.profile_personal_age_female;
    L10:
        r4.setBackgroundResource(r5);
        if (r7.sex != r2.getValue()) goto L13;
        String r6 = "#ff6892";
    L14:
        this.binding.n.setTextColor(com.yy.base.utils.i.e(r6));
        this.binding.n.setText(com.yy.base.utils.p1.p("%d", new Object[]{Integer.valueOf(com.yy.base.utils.m.e(r7.birthday))}));
        if (r7.hideLocation != 1) goto L17;
    L20:
        this.binding.g.setVisibility(8);
        this.binding.h.setVisibility(8);
        this.binding.i.setVisibility(8);
        return;
    L17:
        if (TextUtils.isEmpty(r7.lastLoginLocation) == true) goto L20;
        this.binding.g.setVisibility(0);
        this.binding.h.setVisibility(0);
        this.binding.i.setVisibility(0);
        this.binding.i.setText(r7.lastLoginLocation);
        return;
    L13:
        r6 = "#0091ff";
        goto L14
    L9:
        r5 = R.drawable.profile_personal_age_male;
        goto L10
    L5:
        r3 = R.drawable.icon_male_blue_tag;
        goto L6
    }

    private final void updateUserInfo() {
        long r0 = getData().a.getToUserId();
        ((com.yy.appbase.service.g0) ServiceManagerProxy.getService(com.yy.appbase.service.g0.class)).EB(r0, new d(this));
    }

    @NotNull
    public final com.yy.im.databinding.m getBinding() {
        return this.binding;
    }

    @NotNull
    public final IMContext getMvpContext() {
        return this.mvpContext;
    }

    @KvoMethodAnnotation(name = "headFrameType", sourceClass = HeadFrameType.class)
    public final void onOtherHeadFrameTypeUpdate(@NotNull com.yy.base.event.kvo.b r3) {
        Intrinsics.checkNotNullParameter(r3, "event");
        com.yy.base.event.kvo.e r4 = r3.t();
        Intrinsics.f(r4, "null cannot be cast to non-null type com.yy.appbase.kvo.HeadFrameType");
        int r5 = (int) ((HeadFrameType) r4).headFrameType;
        this.binding.d.setHeadFrame(((com.yy.appbase.service.t) ServiceManagerProxy.getService(com.yy.appbase.service.t.class)).JD(r5));
    }

    @Override // com.yy.im.module.room.holder.ChatBaseHolder, com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder, com.yy.base.memoryrecycle.views.g.a
    public /* bridge */ /* synthetic */ void onStartAnimation(com.yy.base.memoryrecycle.views.g r1, Animation r2) {
        com.yy.base.memoryrecycle.views.f.a(this, r1, r2);
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public void onViewShow() {
        super.onViewShow();
    }

    public void setData(@NotNull com.yy.im.model.a r4) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.DATA);
        super.setData(r4);
        if (r4.a != null) goto L5;
        return;
    L5:
        updateUserInfo();
        this.kvoBinder.a();
        this.kvoBinder.d(getOtherHeadFrameType());
        this.binding.p.i(r4.a.getToUserId());
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        setData((com.yy.im.model.a) r1);
    }
}
