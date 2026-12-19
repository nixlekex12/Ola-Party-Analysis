package com.yy.im.module.room.holder;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.appbase.unifyconfig.config.data.ProfileLabel;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.hiyo.user.base.profilesource.ProfileReportBean;
import com.yy.im.module.room.widget.UserProfileTagLayout;
import com.yy.weight.image.CircleImageView;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.IndexedValue;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class ChatUserProfileHolder extends ChatBaseHolder {

    @NotNull
    public static final a Companion = null;

    @NotNull
    private final CircleImageView avatarIv;

    @NotNull
    private final UserProfileTagLayout constellationLayout;

    @NotNull
    private final RecycleImageView hometownIv;

    @NotNull
    private final YYTextView hometownTv;

    @NotNull
    private final YYTextView label1Tv;

    @NotNull
    private final YYTextView label2Tv;

    @NotNull
    private final YYTextView label3Tv;

    @NotNull
    private final RecycleImageView labelIv;

    @NotNull
    private final UserProfileTagLayout locationLayout;

    @NotNull
    private final YYTextView nickTv;

    @NotNull
    private final UserProfileTagLayout sexAndAgeLayout;

    public static final class a {

        /* JADX INFO: renamed from: com.yy.im.module.room.holder.ChatUserProfileHolder$a$a, reason: collision with other inner class name */
        public static final class C2607a extends BaseItemBinder<com.yy.im.model.a, ChatUserProfileHolder> {
            final /* synthetic */ com.yy.hiyo.mvp.base.h b;

            C2607a(com.yy.hiyo.mvp.base.h r1) {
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
            protected ChatUserProfileHolder q(@NotNull LayoutInflater r4, @NotNull ViewGroup r5) {
                Intrinsics.checkNotNullParameter(r4, "inflater");
                Intrinsics.checkNotNullParameter(r5, "parent");
                View r6 = r4.inflate(R.layout.item_im_user_profile_info_card, r5, false);
                Intrinsics.checkNotNullExpressionValue(r6, "inflater.inflate(R.layou…info_card, parent, false)");
                return new ChatUserProfileHolder(r6, this.b);
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final BaseItemBinder<com.yy.im.model.a, ChatUserProfileHolder> a(@NotNull com.yy.hiyo.mvp.base.h r2) {
            Intrinsics.checkNotNullParameter(r2, "mvpContext");
            return new C2607a(r2);
        }
    }

    @SourceDebugExtension
    public static final class b implements Runnable {
        final /* synthetic */ String a;
        final /* synthetic */ ChatUserProfileHolder b;

        public b(String r1, ChatUserProfileHolder r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            List r0 = com.yy.base.utils.json.a.i(this.a, ProfileLabel.class);
            if (r0 != null) goto L5;
        L8:
            boolean r1 = true;
        L9:
            if (r1 == true) goto L12;
            com.yy.base.taskexecutor.u.X(new c(this.b, r0), 0);
            return;
        L12:
            return;
        L5:
            if (r0.isEmpty() == true) goto L8;
            r1 = false;
            goto L9
        }
    }

    @SourceDebugExtension
    public static final class c implements Runnable {
        final /* synthetic */ ChatUserProfileHolder a;
        final /* synthetic */ List b;

        public c(ChatUserProfileHolder r1, List r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            com.yy.weight.extensions.k.Y(ChatUserProfileHolder.access$getLabelIv$p(this.a));
            Intrinsics.checkNotNullExpressionValue(this.b, "labels");
            Iterator r0 = kotlin.collections.r.a1(this.b).iterator();
        L4:
            if (r0.hasNext() == false) goto L22;
            IndexedValue r1 = (IndexedValue) r0.next();
            int r2 = r1.a();
            String r3 = null;
            if (r2 == 0) goto L18;
            if (r2 == 1) goto L15;
            if (r2 != 2) goto L4;
            com.yy.weight.extensions.k.Y(ChatUserProfileHolder.access$getLabel3Tv$p(this.a));
            YYTextView r4 = ChatUserProfileHolder.access$getLabel3Tv$p(this.a);
            ProfileLabel r5 = (ProfileLabel) r1.b();
            if (r5 != null) goto L20;
        L21:
            r4.setText(r3);
        L20:
            r3 = r5.getName();
            goto L21
        L15:
            com.yy.weight.extensions.k.Y(ChatUserProfileHolder.access$getLabel2Tv$p(this.a));
            r4 = ChatUserProfileHolder.access$getLabel2Tv$p(this.a);
            r5 = (ProfileLabel) r1.b();
            if (r5 == null) goto L21;
        L18:
            com.yy.weight.extensions.k.Y(ChatUserProfileHolder.access$getLabel1Tv$p(this.a));
            r4 = ChatUserProfileHolder.access$getLabel1Tv$p(this.a);
            r5 = (ProfileLabel) r1.b();
            if (r5 == null) goto L21;
        }
    }

    static {
        Companion = new a(null);
    }

    public ChatUserProfileHolder(@NotNull View r7, @NotNull com.yy.hiyo.mvp.base.h r8) {
        Intrinsics.checkNotNullParameter(r7, "itemView");
        Intrinsics.checkNotNullParameter(r8, "mvpContext");
        super(r7, r8);
        View r9 = r7.findViewById(R.id.avatar_iv);
        Intrinsics.checkNotNullExpressionValue(r9, "itemView.findViewById(R.id.avatar_iv)");
        this.avatarIv = (CircleImageView) r9;
        View r10 = r7.findViewById(R.id.nick_tv);
        Intrinsics.checkNotNullExpressionValue(r10, "itemView.findViewById(R.id.nick_tv)");
        this.nickTv = (YYTextView) r10;
        View r11 = r7.findViewById(R.id.sex_age_layout);
        Intrinsics.checkNotNullExpressionValue(r11, "itemView.findViewById(R.id.sex_age_layout)");
        this.sexAndAgeLayout = (UserProfileTagLayout) r11;
        View r12 = r7.findViewById(R.id.constellation_layout);
        Intrinsics.checkNotNullExpressionValue(r12, "itemView.findViewById(R.id.constellation_layout)");
        this.constellationLayout = (UserProfileTagLayout) r12;
        View r13 = r7.findViewById(R.id.location_layout);
        Intrinsics.checkNotNullExpressionValue(r13, "itemView.findViewById(R.id.location_layout)");
        this.locationLayout = (UserProfileTagLayout) r13;
        View r14 = r7.findViewById(R.id.label_iv);
        Intrinsics.checkNotNullExpressionValue(r14, "itemView.findViewById(R.id.label_iv)");
        this.labelIv = (RecycleImageView) r14;
        View r15 = r7.findViewById(R.id.label1_tv);
        Intrinsics.checkNotNullExpressionValue(r15, "itemView.findViewById(R.id.label1_tv)");
        this.label1Tv = (YYTextView) r15;
        View r16 = r7.findViewById(R.id.label2_tv);
        Intrinsics.checkNotNullExpressionValue(r16, "itemView.findViewById(R.id.label2_tv)");
        this.label2Tv = (YYTextView) r16;
        View r17 = r7.findViewById(R.id.label3_tv);
        Intrinsics.checkNotNullExpressionValue(r17, "itemView.findViewById(R.id.label3_tv)");
        this.label3Tv = (YYTextView) r17;
        View r18 = r7.findViewById(R.id.hometown_iv);
        Intrinsics.checkNotNullExpressionValue(r18, "itemView.findViewById(R.id.hometown_iv)");
        this.hometownIv = (RecycleImageView) r18;
        View r19 = r7.findViewById(R.id.hometown_tv);
        Intrinsics.checkNotNullExpressionValue(r19, "itemView.findViewById(R.id.hometown_tv)");
        this.hometownTv = (YYTextView) r19;
        com.yy.weight.extensions.k.k(r7, 0, new AnonymousClass1(this), 1, null);
    }

    public static final /* synthetic */ void access$enterProfilePage(ChatUserProfileHolder r0) {
        r0.enterProfilePage();
    }

    public static final /* synthetic */ YYTextView access$getLabel1Tv$p(ChatUserProfileHolder r0) {
        return r0.label1Tv;
    }

    public static final /* synthetic */ YYTextView access$getLabel2Tv$p(ChatUserProfileHolder r0) {
        return r0.label2Tv;
    }

    public static final /* synthetic */ YYTextView access$getLabel3Tv$p(ChatUserProfileHolder r0) {
        return r0.label3Tv;
    }

    public static final /* synthetic */ RecycleImageView access$getLabelIv$p(ChatUserProfileHolder r0) {
        return r0.labelIv;
    }

    private final void enterProfilePage() {
        ProfileReportBean r0 = new ProfileReportBean();
        r0.setUid(Long.valueOf(getData().a.getUid()));
        r0.setShowSource(Integer.valueOf(ProfileReportBean.ShowSource.i()));
        r0.setSource(8);
        com.yy.framework.core.v.r().d(com.yy.hiyo.user.base.e.z, -1, -1, r0);
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023799").p("function_id", "im_card_click").p("act_uid", String.valueOf(getData().a.getUid())).p("scene_source", String.valueOf(getData().a.getSource())));
    }

    private final void updateLabel() {
        com.yy.weight.extensions.k.E(this.labelIv);
        com.yy.weight.extensions.k.E(this.label1Tv);
        com.yy.weight.extensions.k.E(this.label2Tv);
        com.yy.weight.extensions.k.E(this.label3Tv);
        String r0 = getData().a.getExtra();
        if (r0 != null) goto L5;
    L8:
        boolean r1 = true;
    L9:
        if (r1 == false) goto L11;
        return;
    L11:
        com.yy.weight.extensions.a.C2724a r3 = com.yy.weight.extensions.a.C2724a.b;
        com.yy.base.taskexecutor.u.T(new b(r0, this), 0, r3.a());
        return;
    L5:
        if (kotlin.text.h.C(r0) == true) goto L8;
        r1 = false;
        goto L9
    }

    @Override // com.yy.im.module.room.holder.ChatBaseHolder, com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder, com.yy.base.memoryrecycle.views.g.a
    public /* bridge */ /* synthetic */ void onStartAnimation(com.yy.base.memoryrecycle.views.g r1, Animation r2) {
        com.yy.base.memoryrecycle.views.f.a(this, r1, r2);
    }

    public void setData(@NotNull com.yy.im.model.a r9) {
        Intrinsics.checkNotNullParameter(r9, RemoteMessageConst.DATA);
        super.setData(r9);
        boolean r3 = true;
        com.yy.base.imageloader.g.R(this.avatarIv, CommonExtensionsKt.B(r9.a.getReserve1(), 50, 50, true), R.drawable.icon_avatar_default_male);
        this.nickTv.setText(r9.a.getReserve2());
        if (r9.a.getReserveInt1() != 0) goto L5;
        int r0 = R.drawable.icon_user_profile_info_female;
    L6:
        int r1 = com.yy.base.utils.m.e(r9.a.getReserve3());
        this.sexAndAgeLayout.r(R.drawable.shape_user_profile_info_sex_age, r0, true, String.valueOf(r1));
        com.yy.appbase.util.i0 r2 = com.yy.appbase.util.i0.a;
        int r4 = r2.b(r9.a.getReserve3());
        String r5 = r2.a(r9.a.getReserve3());
        this.constellationLayout.r(R.drawable.shape_user_profile_info_constellation, r4, false, r5);
        String r6 = r9.a.getTag();
        Intrinsics.checkNotNullExpressionValue(r6, "data.message.tag");
        Long r7 = kotlin.text.h.p(r6);
        if (r7 != null) goto L10;
    L12:
        boolean r8 = false;
    L13:
        if (r8 == false) goto L15;
        com.yy.weight.extensions.k.E(this.locationLayout);
    L19:
        updateLabel();
        String r10 = r9.a.getReserve5();
        if (r10 != null) goto L22;
    L25:
        RecycleImageView r11 = this.hometownIv;
        if (r3 == false) goto L28;
        com.yy.weight.extensions.k.E(r11);
        com.yy.weight.extensions.k.E(this.hometownTv);
    L29:
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023799").p("function_id", "im_card_show").p("act_uid", String.valueOf(r9.a.getUid())).p("scene_source", String.valueOf(r9.a.getSource())));
        return;
    L28:
        com.yy.weight.extensions.k.Y(r11);
        com.yy.weight.extensions.k.Y(this.hometownTv);
        this.hometownTv.setText(r9.a.getReserve5());
        goto L29
    L22:
        if (kotlin.text.h.C(r10) == true) goto L25;
        r3 = false;
        goto L25
    L15:
        com.yy.weight.extensions.k.Y(this.locationLayout);
        String r12 = r9.a.getReserve4();
        if (kotlin.text.h.C(r12) == false) goto L18;
        r12 = com.yy.base.utils.x0.k(R.string.profile_no_location);
    L18:
        UserProfileTagLayout r13 = this.locationLayout;
        Intrinsics.checkNotNullExpressionValue(r12, "location");
        r13.r(R.drawable.shape_user_profile_info_location, R.drawable.profile_icon_location, false, r12);
        goto L19
    L10:
        if (r7.longValue() != 1) goto L12;
        r8 = true;
        goto L13
    L5:
        r0 = R.drawable.icon_user_profile_info_male;
        goto L6
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        setData((com.yy.im.model.a) r1);
    }
}
