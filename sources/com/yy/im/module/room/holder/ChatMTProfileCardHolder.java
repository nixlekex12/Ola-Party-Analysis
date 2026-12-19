package com.yy.im.module.room.holder;

import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.data.ImMessageDBBean;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.kvo.HeadFrameType;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.base.utils.FontUtils;
import com.yy.hiyo.im.base.data.MtProfileData;
import com.yy.hiyo.matchlistbase.ac.AcData;
import com.yy.im.module.room.refactor.viewmodel.HiidoReportVM;
import com.yy.weight.FlowLayout;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.uinfo.api.uinfo.ESexType;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class ChatMTProfileCardHolder extends ChatBaseHolder {

    @NotNull
    public static final a Companion = null;

    @NotNull
    private final com.yy.im.databinding.l binding;

    @NotNull
    private final com.yy.base.event.kvo.helper.a kvoBinder;

    @NotNull
    private final kotlin.j mMatchService$delegate;

    @NotNull
    private final com.yy.hiyo.mvp.base.h mvpContext;

    @Nullable
    private MtProfileData profileData;

    public static final class a {

        /* JADX INFO: renamed from: com.yy.im.module.room.holder.ChatMTProfileCardHolder$a$a, reason: collision with other inner class name */
        public static final class C2592a extends BaseItemBinder<com.yy.im.model.a, ChatMTProfileCardHolder> {
            final /* synthetic */ com.yy.hiyo.mvp.base.h b;

            C2592a(com.yy.hiyo.mvp.base.h r1) {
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
            protected ChatMTProfileCardHolder q(@NotNull LayoutInflater r3, @NotNull ViewGroup r4) {
                Intrinsics.checkNotNullParameter(r3, "inflater");
                Intrinsics.checkNotNullParameter(r4, "parent");
                com.yy.im.databinding.l r5 = com.yy.im.databinding.l.c(r3, r4, false);
                Intrinsics.checkNotNullExpressionValue(r5, "inflate(inflater, parent, false)");
                return new ChatMTProfileCardHolder(r5, this.b);
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final BaseItemBinder<com.yy.im.model.a, ChatMTProfileCardHolder> a(@NotNull com.yy.hiyo.mvp.base.h r2) {
            Intrinsics.checkNotNullParameter(r2, "context");
            return new C2592a(r2);
        }
    }

    public static final class b implements com.yy.appbase.service.callback.t {
        final /* synthetic */ ChatMTProfileCardHolder a;

        b(ChatMTProfileCardHolder r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.service.callback.t
        public void a(@Nullable String r1, long r2) {
        }

        @Override // com.yy.appbase.service.callback.t
        public void b(@NotNull List<UserInfoKS> r4) {
            Intrinsics.checkNotNullParameter(r4, "userInfoList");
            UserInfoKS r5 = (UserInfoKS) kotlin.collections.r.j0(r4);
            if (r5 == null) goto L6;
            ChatMTProfileCardHolder r0 = this.a;
            r0.getBinding().o.setText(r5.nick);
            r0.showAvatar(r0.getBinding().i.getCircleImageView(), r5);
            ChatMTProfileCardHolder.access$setUserSexLocation(r0, r5);
        L6:
            if (this.a.getData().a.getReserve1().equals("5") == false) goto L9;
            ChatMTProfileCardHolder.access$updateMangePlanetView(this.a);
            return;
        }
    }

    static {
        Companion = new a(null);
    }

    public ChatMTProfileCardHolder(@NotNull com.yy.im.databinding.l r2, @NotNull com.yy.hiyo.mvp.base.h r3) {
        Intrinsics.checkNotNullParameter(r2, "binding");
        Intrinsics.checkNotNullParameter(r3, "mvpContext");
        super(r2.b(), r3);
        this.binding = r2;
        this.mvpContext = r3;
        this.kvoBinder = new com.yy.base.event.kvo.helper.a(this);
        this.mMatchService$delegate = kotlin.k.b(ChatMTProfileCardHolder$mMatchService$2.INSTANCE);
        YYTextView r4 = r2.d;
        Intrinsics.checkNotNullExpressionValue(r4, "binding.appealTv");
        com.yy.weight.extensions.k.D(r4, FontUtils.FontType.HagoNumber);
        r2.b.setOnClickListener(new t0(this));
        r2.n.setOnClickListener(new u0(this));
    }

    private static final void _init_$lambda$0(ChatMTProfileCardHolder r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        com.yy.im.module.room.refactor.a r2 = r0.getEventCallback();
        if (r2 == null) goto L5;
        r2.H();
    L5:
        com.yy.im.module.room.refactor.a r3 = r0.getEventCallback();
        if (r3 == null) goto L11;
        HiidoReportVM r4 = r3.e();
        if (r4 == null) goto L12;
        r4.vf();
        return;
    L12:
        return;
    }

    private static final void _init_$lambda$1(ChatMTProfileCardHolder r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        com.yy.im.module.room.refactor.a r2 = r0.getEventCallback();
        if (r2 == null) goto L6;
        r2.I();
        return;
    }

    public static final /* synthetic */ void access$setUserSexLocation(ChatMTProfileCardHolder r0, UserInfoKS r1) {
        r0.setUserSexLocation(r1);
    }

    public static final /* synthetic */ void access$updateMangePlanetView(ChatMTProfileCardHolder r0) {
        r0.updateMangePlanetView();
    }

    private final YYTextView createTextView(String r5) {
        YYTextView r0 = new YYTextView(getContext());
        r0.setLayoutParams(new ViewGroup.LayoutParams(-2, com.yy.base.utils.w0.d(22)));
        r0.setText(r5);
        r0.setTextColor(com.yy.base.utils.i.e("#333333"));
        r0.setGravity(17);
        r0.setBackgroundResource(R.drawable.shape_3_corner_f3f4f7);
        r0.setTextSize(12.0f);
        r0.setPadding(com.yy.base.utils.w0.d(10), 0, com.yy.base.utils.w0.d(8), 0);
        return r0;
    }

    private final com.yy.hiyo.matchlistbase.b getMMatchService() {
        return (com.yy.hiyo.matchlistbase.b) this.mMatchService$delegate.getValue();
    }

    public static /* synthetic */ void s(ChatMTProfileCardHolder r0, View r1) {
        _init_$lambda$1(r0, r1);
    }

    private static final void setData$lambda$5(ChatMTProfileCardHolder r2, com.yy.im.model.a r3, View r4) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        Intrinsics.checkNotNullParameter(r3, "$data");
        com.yy.im.module.room.refactor.a r5 = r2.getEventCallback();
        if (r5 == null) goto L5;
        r5.D(r3.a.getToUserId(), 31);
    L5:
        com.yy.im.module.room.refactor.a r6 = r2.getEventCallback();
        if (r6 == null) goto L11;
        HiidoReportVM r7 = r6.e();
        if (r7 == null) goto L12;
        r7.uf();
        return;
    L12:
        return;
    }

    private final void setTagContent(String r2, View r3, YYTextView r4) {
        if (CommonExtensionsKt.k(r2) == false) goto L5;
        com.yy.weight.extensions.k.Y(r4);
        com.yy.weight.extensions.k.Y(r3);
        r4.setText(r2);
        return;
    L5:
        com.yy.weight.extensions.k.E(r4);
        com.yy.weight.extensions.k.E(r3);
    }

    private final void setUserSexLocation(UserInfoKS r7) {
        YYImageView r0 = this.binding.t;
        int r1 = r7.sex;
        ESexType r2 = ESexType.ESTFemale;
        if (r1 != r2.getValue()) goto L5;
        int r3 = R.drawable.icon_female_red_tag;
    L6:
        r0.setImageResource(r3);
        YYView r4 = this.binding.s;
        if (r7.sex != r2.getValue()) goto L9;
        int r5 = R.drawable.profile_personal_age_female;
    L10:
        r4.setBackgroundResource(r5);
        if (r7.sex != r2.getValue()) goto L13;
        String r6 = "#ff6892";
    L14:
        this.binding.u.setTextColor(com.yy.base.utils.i.e(r6));
        this.binding.u.setText(com.yy.base.utils.p1.p("%d", new Object[]{Integer.valueOf(com.yy.base.utils.m.e(r7.birthday))}));
        if (r7.hideLocation != 1) goto L17;
    L20:
        this.binding.j.setVisibility(8);
        this.binding.k.setVisibility(8);
        this.binding.l.setVisibility(8);
        return;
    L17:
        if (TextUtils.isEmpty(r7.lastLoginLocation) == true) goto L20;
        this.binding.j.setVisibility(0);
        this.binding.k.setVisibility(0);
        this.binding.l.setVisibility(0);
        this.binding.l.setText(r7.lastLoginLocation);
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

    public static /* synthetic */ void t(ChatMTProfileCardHolder r0, com.yy.im.model.a r1, View r2) {
        setData$lambda$5(r0, r1, r2);
    }

    public static /* synthetic */ void u(ChatMTProfileCardHolder r0, View r1) {
        _init_$lambda$0(r0, r1);
    }

    private final void updateMangePlanetView() {
        if (getData().a.getUid() > 0) goto L5;
    L7:
        long r0 = getData().a.getToUserId();
    L8:
        UserInfoKS r1 = ((com.yy.appbase.service.g0) ServiceManagerProxy.getService(com.yy.appbase.service.g0.class)).u3(r0);
        Intrinsics.checkNotNullExpressionValue(r1, "serviceOf<IUserInfoService>().getUserInfo(uid)");
        if (AcData.isActivity$default(getMMatchService().getData().getAcData(), false, 1, null) == true) goto L11;
    L13:
        this.binding.n.setVisibility(8);
        this.binding.m.setVisibility(8);
        return;
    L11:
        if (com.yy.appbase.extensions.f.d(r1) == false) goto L13;
        this.binding.n.setVisibility(0);
        this.binding.m.setVisibility(0);
        return;
    L5:
        if (getData().a.getUid() == com.yy.appbase.account.b.n()) goto L7;
        r0 = getData().a.getUid();
        goto L8
    }

    private final void updateTag(MtProfileData r9) {
        if (r9 == null) goto L5;
        List<String> r1 = r9.getTags();
    L6:
        this.binding.h.removeAllViews();
        if (r1 == null) goto L12;
        Iterator<T> r2 = r1.iterator();
    L10:
        if (r2.hasNext() == false) goto L12;
        this.binding.h.addView(createTextView((String) r2.next()));
    L12:
        int r3 = 0;
        if (r1 != null) goto L15;
    L18:
        boolean r4 = true;
    L20:
        if (r4 == false) goto L22;
        FlowLayout r5 = this.binding.h;
        Intrinsics.checkNotNullExpressionValue(r5, "binding.flowLayoutTv");
        com.yy.weight.extensions.k.J(r5);
        YYImageView r6 = this.binding.z;
        Intrinsics.checkNotNullExpressionValue(r6, "binding.tagView");
        com.yy.weight.extensions.k.J(r6);
    L23:
        int r7 = 0;
    L25:
        if (r7 >= 3) goto L41;
        if (r9 == null) goto L30;
        List<String> r8 = r9.getContent();
        if (r8 == null) goto L30;
        String r10 = (String) kotlin.collections.r.k0(r8, r7);
    L31:
        if (r7 == 0) goto L38;
        if (r7 != 1) goto L34;
        YYView r11 = this.binding.q;
        Intrinsics.checkNotNullExpressionValue(r11, "binding.pointView1");
        YYTextView r12 = this.binding.x;
        String r13 = "binding.tagContentTv1";
    L39:
        Intrinsics.checkNotNullExpressionValue(r12, r13);
        setTagContent(r10, r11, r12);
    L40:
        r7 = r7 + 1;
        goto L25
    L34:
        if (r7 != 2) goto L40;
        r11 = this.binding.r;
        Intrinsics.checkNotNullExpressionValue(r11, "binding.pointView2");
        r12 = this.binding.y;
        r13 = "binding.tagContentTv2";
        goto L39
    L38:
        r11 = this.binding.p;
        Intrinsics.checkNotNullExpressionValue(r11, "binding.pointView");
        r12 = this.binding.w;
        r13 = "binding.tagContentTv";
    L30:
        r10 = null;
        goto L31
    L41:
        if (r9 == null) goto L43;
        int r0 = r9.getAppealNum();
    L45:
        if (r0 <= 0) goto L50;
        YYTextView r14 = this.binding.d;
        Intrinsics.checkNotNullExpressionValue(r14, "binding.appealTv");
        com.yy.weight.extensions.k.Y(r14);
        YYView r15 = this.binding.b;
        Intrinsics.checkNotNullExpressionValue(r15, "binding.appealBg");
        com.yy.weight.extensions.k.Y(r15);
        YYImageView r16 = this.binding.c;
        Intrinsics.checkNotNullExpressionValue(r16, "binding.appealImg");
        com.yy.weight.extensions.k.Y(r16);
        YYTextView r17 = this.binding.d;
        com.yy.base.utils.s0 r18 = com.yy.base.utils.s0.a;
        if (r9 == null) goto L49;
        r3 = r9.getAppealNum();
    L49:
        r17.setText(r18.c(r3));
        return;
    L50:
        YYTextView r19 = this.binding.d;
        Intrinsics.checkNotNullExpressionValue(r19, "binding.appealTv");
        com.yy.weight.extensions.k.E(r19);
        YYView r20 = this.binding.b;
        Intrinsics.checkNotNullExpressionValue(r20, "binding.appealBg");
        com.yy.weight.extensions.k.E(r20);
        YYImageView r21 = this.binding.c;
        Intrinsics.checkNotNullExpressionValue(r21, "binding.appealImg");
        com.yy.weight.extensions.k.E(r21);
        return;
    L43:
        r0 = 0;
        goto L45
    L22:
        FlowLayout r22 = this.binding.h;
        Intrinsics.checkNotNullExpressionValue(r22, "binding.flowLayoutTv");
        com.yy.weight.extensions.k.Y(r22);
        YYImageView r23 = this.binding.z;
        Intrinsics.checkNotNullExpressionValue(r23, "binding.tagView");
        com.yy.weight.extensions.k.Y(r23);
        goto L23
    L15:
        if (r1.isEmpty() == true) goto L18;
        r4 = false;
        goto L20
    L5:
        r1 = null;
        goto L6
    }

    private final void updateUserInfo() {
        if (getData().a.getUid() > 0) goto L5;
    L7:
        long r0 = getData().a.getToUserId();
    L8:
        ((com.yy.appbase.service.g0) ServiceManagerProxy.getService(com.yy.appbase.service.g0.class)).EB(r0, new b(this));
        return;
    L5:
        if (getData().a.getUid() == com.yy.appbase.account.b.n()) goto L7;
        r0 = getData().a.getUid();
        goto L8
    }

    @NotNull
    public final com.yy.im.databinding.l getBinding() {
        return this.binding;
    }

    @NotNull
    public final com.yy.hiyo.mvp.base.h getMvpContext() {
        return this.mvpContext;
    }

    @KvoMethodAnnotation(name = "headFrameType", sourceClass = HeadFrameType.class)
    public final void onOtherHeadFrameTypeUpdate(@NotNull com.yy.base.event.kvo.b r3) {
        Intrinsics.checkNotNullParameter(r3, "event");
        com.yy.base.event.kvo.e r4 = r3.t();
        Intrinsics.f(r4, "null cannot be cast to non-null type com.yy.appbase.kvo.HeadFrameType");
        int r5 = (int) ((HeadFrameType) r4).headFrameType;
        this.binding.i.setHeadFrame(((com.yy.appbase.service.t) ServiceManagerProxy.getService(com.yy.appbase.service.t.class)).JD(r5));
    }

    @Override // com.yy.im.module.room.holder.ChatBaseHolder, com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder, com.yy.base.memoryrecycle.views.g.a
    public /* bridge */ /* synthetic */ void onStartAnimation(com.yy.base.memoryrecycle.views.g r1, Animation r2) {
        com.yy.base.memoryrecycle.views.f.a(this, r1, r2);
    }

    @KvoMethodAnnotation(name = "key_mt_profile_tag_kvo", sourceClass = MtProfileData.class)
    public final void onTagUpdate(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, "event");
        com.yy.base.event.kvo.e r3 = r2.t();
        Intrinsics.f(r3, "null cannot be cast to non-null type com.yy.hiyo.im.base.data.MtProfileData");
        MtProfileData r4 = (MtProfileData) r3;
        this.profileData = r4;
        updateTag(r4);
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public void onViewDetach() {
        super.onViewDetach();
        this.kvoBinder.a();
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public void onViewShow() {
        super.onViewShow();
        YYConstraintLayout r0 = this.binding.b();
        Intrinsics.checkNotNullExpressionValue(r0, "binding.root");
        if (r0.getVisibility() != 0) goto L5;
        boolean r1 = true;
    L6:
        if (r1 == false) goto L26;
        MtProfileData r2 = this.profileData;
        if (r2 == null) goto L27;
        List<String> r3 = r2.getContent();
        if (r3 == null) goto L12;
        int r4 = r3.size();
    L14:
        if (r4 <= 3) goto L19;
        List<String> r5 = r2.getContent();
        if (r5 == null) goto L18;
        List<String> r6 = r5.subList(0, 3);
    L20:
        com.yy.im.module.room.refactor.a r7 = getEventCallback();
        if (r7 == null) goto L28;
        HiidoReportVM r8 = r7.e();
        if (r8 == null) goto L29;
        r8.wf(r2.getTagsId(), r6, r2.getAppealRule());
        return;
    L29:
        return;
    L28:
        return;
    L18:
        r6 = null;
        goto L20
    L19:
        r6 = r2.getContent();
        goto L20
    L12:
        r4 = 0;
        goto L14
    L27:
        return;
    L26:
        return;
    L5:
        r1 = false;
        goto L6
    }

    public void setData(@NotNull final com.yy.im.model.a r7) {
        Intrinsics.checkNotNullParameter(r7, RemoteMessageConst.DATA);
        super.setData(r7);
        ImMessageDBBean r0 = r7.a;
        if (r0 != null) goto L5;
        return;
    L5:
        boolean r1 = true;
        if (r0.isPostLiked() == true) goto L8;
    L14:
        this.binding.b().setVisibility(0);
        YYConstraintLayout r2 = this.binding.b();
        Intrinsics.checkNotNullExpressionValue(r2, "binding.root");
        ViewGroup.LayoutParams r3 = r2.getLayoutParams();
        if (r3 == null) goto L55;
        r3.height = -2;
    L17:
        r2.setLayoutParams(r3);
        updateUserInfo();
        com.yy.im.module.room.refactor.a r4 = getEventCallback();
        if (r4 == null) goto L20;
        MtProfileData r5 = r4.d(r7);
    L21:
        this.profileData = r5;
        this.binding.i.setOnClickListener(new v0(this, r7));
        String r6 = r7.a.getReserve1();
        if (r6 != null) goto L24;
    L27:
        String r8 = "";
        if (r1 == false) goto L31;
    L46:
        this.binding.v.setText(r8);
        this.kvoBinder.a();
        if (r7.a.getReserve1().equals("5") == true) goto L49;
    L52:
        this.kvoBinder.d(getOtherHeadFrameType());
        this.kvoBinder.d(this.profileData);
        return;
    L49:
        if (getMMatchService().Y7() == false) goto L51;
        updateMangePlanetView();
        goto L52
    L51:
        getMMatchService().dB(null);
        this.kvoBinder.d(getMMatchService().getData().getAcData());
        goto L52
    L31:
        if (r7.a.getReserve1().equals("4") == false) goto L35;
        int r9 = R.string.tips_mt_from_drift_bottle;
    L33:
        r8 = com.yy.base.utils.x0.k(r9);
        goto L46
    L35:
        if (r7.a.getReserve1().equals("1") == false) goto L38;
        r9 = R.string.tips_mt_from_recommend;
        goto L33
    L38:
        if (r7.a.getReserve1().equals("2") == false) goto L41;
        r9 = R.string.tips_mt_from_near_match;
        goto L33
    L41:
        if (r7.a.getReserve1().equals("3") == false) goto L44;
        r9 = R.string.tips_mt_from_soul_match;
        goto L33
    L44:
        if (r7.a.getReserve1().equals("5") == false) goto L46;
        r9 = R.string.tips_mt_from_mask_match;
        goto L33
    L24:
        if (r6.length() == 0) goto L27;
        r1 = false;
        goto L27
    L20:
        r5 = null;
        goto L21
    L55:
        throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
    L8:
        if (r7.a.isSameCity() == false) goto L14;
        this.binding.b().setVisibility(8);
        r2 = this.binding.b();
        Intrinsics.checkNotNullExpressionValue(r2, "binding.root");
        r3 = r2.getLayoutParams();
        if (r3 == null) goto L13;
        r3.height = 1;
        goto L17
    L13:
        throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        setData((com.yy.im.model.a) r1);
    }

    @KvoMethodAnnotation(name = "kvo_match_ac_data_has_update", sourceClass = AcData.class)
    public final void updateAcStatus(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, "event");
        if (getMMatchService().Y7() == false) goto L6;
        updateMangePlanetView();
        return;
    }
}
