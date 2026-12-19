package com.yy.im.module.room.holder;

import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.live.party.R;
import com.yy.appbase.honor.HonorInfo;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYRelativeLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.DontProguardClass;
import com.yy.base.utils.FontUtils;
import com.yy.weight.image.RoundConerImageView;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
@DontProguardClass
public class ChatProfileHolder extends ChatBaseHolder implements View.OnClickListener {
    private Drawable drawableFemale;
    private Drawable drawableMale;
    private boolean isGetHonrInfo;
    private boolean isGetphotos;
    private boolean isgetInstagramPhotos;
    private boolean isgetUserInfo;
    private RoundConerImageView ivAvatar;
    private RecycleImageView ivHonor;
    private YYImageView ivOverlap;
    private HonorInfo mHonorInfo;
    private long mUid;
    private YYRelativeLayout rlytCard;
    private YYRelativeLayout rlytCardInfo;
    private YYTextView tvAddress;
    private YYTextView tvAge;
    private YYTextView tvSign;
    private YYTextView tvTime;
    private YYTextView tvUserName;
    private List<String> urlList;
    private UserInfoKS userInfo;
    private com.yy.appbase.service.g0 userInfoService;
    private YYImageView viewBg;

    class a extends BaseItemBinder<com.yy.im.model.a, ChatProfileHolder> {
        final /* synthetic */ com.yy.hiyo.mvp.base.h b;

        a(com.yy.hiyo.mvp.base.h r1) {
            this.b = r1;
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
        @NonNull
        protected /* bridge */ /* synthetic */ RecyclerView.a0 f(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
            return q(r1, r2);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder
        @NonNull
        protected /* bridge */ /* synthetic */ BaseItemBinder.ViewHolder n(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
            return q(r1, r2);
        }

        @NonNull
        protected ChatProfileHolder q(@NonNull LayoutInflater r4, @NonNull ViewGroup r5) {
            return new ChatProfileHolder(r4.inflate(R.layout.layout_item_im_profile_info_card, r5, false), this.b);
        }
    }

    class b implements com.yy.appbase.service.callback.t {
        final /* synthetic */ com.yy.im.model.a a;
        final /* synthetic */ ChatProfileHolder b;

        b(ChatProfileHolder r1, com.yy.im.model.a r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.appbase.service.callback.t
        public void a(String r1, long r2) {
        }

        @Override // com.yy.appbase.service.callback.t
        public void b(@NonNull List<UserInfoKS> r3) {
            if (r3 != null) goto L4;
            return;
        L4:
            if (r3.isEmpty() == true) goto L8;
            UserInfoKS r4 = r3.get(0);
            ChatProfileHolder.access$000(this.b, this.a, r4);
            return;
        }
    }

    class c implements com.yy.appbase.service.callback.k {
        final /* synthetic */ ChatProfileHolder a;

        c(ChatProfileHolder r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.service.callback.k
        public void o(List<String> r4, long r5) {
            if (r5 != ChatProfileHolder.access$100(this.a)) goto L6;
            ChatProfileHolder.access$200(this.a, r4);
            ChatProfileHolder.access$302(this.a, true);
            ChatProfileHolder.access$400(this.a);
            return;
        }

        @Override // com.yy.appbase.service.callback.b0
        public void onError(com.hiyo.grace.g r1, Exception r2, int r3) {
        }
    }

    class d implements com.yy.appbase.service.callback.p {
        final /* synthetic */ ChatProfileHolder a;

        d(ChatProfileHolder r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.service.callback.p
        public void d(List<String> r1, List<String> r2) {
            ChatProfileHolder.access$200(this.a, r1);
            ChatProfileHolder.access$502(this.a, true);
            ChatProfileHolder.access$400(this.a);
        }
    }

    class e implements com.yy.appbase.service.callback.r {
        final /* synthetic */ ChatProfileHolder a;

        class a implements Runnable {
            final /* synthetic */ HonorInfo a;
            final /* synthetic */ e b;

            a(e r1, HonorInfo r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // java.lang.Runnable
            public void run() {
                ChatProfileHolder.access$600(this.b.a, this.a);
                ChatProfileHolder.access$702(this.b.a, true);
                ChatProfileHolder.access$802(this.b.a, this.a);
                ChatProfileHolder.access$400(this.b.a);
            }
        }

        e(ChatProfileHolder r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.service.callback.r
        public void a() {
        }

        @Override // com.yy.appbase.service.callback.r
        public void i(HonorInfo r2) {
            com.yy.base.taskexecutor.u.W(new a(this, r2));
        }
    }

    class f implements View.OnClickListener {
        final /* synthetic */ ChatProfileHolder a;

        f(ChatProfileHolder r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r4) {
            new com.yy.hiyo.user.base.honor.a(r4.getContext()).c(r4, ((HonorInfo) r4.getTag()).getName(), ((HonorInfo) r4.getTag()).getDesc());
        }
    }

    public ChatProfileHolder(View r3, com.yy.hiyo.mvp.base.h r4) {
        super(r3, r4);
        this.rlytCard = (YYRelativeLayout) r3.findViewById(R.id.rlyt_card);
        this.rlytCardInfo = (YYRelativeLayout) r3.findViewById(R.id.rlyt_card_info);
        this.ivAvatar = (RoundConerImageView) r3.findViewById(R.id.iv_user_avatar);
        this.tvUserName = (YYTextView) r3.findViewById(R.id.tv_user_name);
        this.tvAge = (YYTextView) r3.findViewById(R.id.tv_user_age);
        this.tvSign = (YYTextView) r3.findViewById(R.id.tv_sign);
        this.tvAddress = (YYTextView) r3.findViewById(R.id.tv_user_address);
        this.tvTime = (YYTextView) r3.findViewById(R.id.tv_time);
        this.viewBg = (YYImageView) r3.findViewById(R.id.iv_profile_card_bg);
        this.ivOverlap = (YYImageView) r3.findViewById(R.id.iv_overlap);
        this.ivHonor = (RecycleImageView) r3.findViewById(R.id.iv_user_honor);
        Drawable r5 = com.yy.base.utils.x0.e(R.drawable.icon_female_white);
        this.drawableFemale = r5;
        r5.setBounds(0, 0, r5.getIntrinsicWidth(), this.drawableFemale.getIntrinsicHeight());
        Drawable r6 = com.yy.base.utils.x0.e(R.drawable.icon_male_white);
        this.drawableMale = r6;
        r6.setBounds(0, 0, r6.getIntrinsicWidth(), this.drawableMale.getIntrinsicHeight());
    }

    static /* synthetic */ void access$000(ChatProfileHolder r0, com.yy.im.model.a r1, UserInfoKS r2) {
        r0.fillUserInfo(r1, r2);
    }

    static /* synthetic */ long access$100(ChatProfileHolder r2) {
        return r2.mUid;
    }

    static /* synthetic */ void access$200(ChatProfileHolder r0, List r1) {
        r0.updateAvatarOvetlapStatus(r1);
    }

    static /* synthetic */ boolean access$302(ChatProfileHolder r0, boolean r1) {
        r0.isGetphotos = r1;
        return r1;
    }

    static /* synthetic */ void access$400(ChatProfileHolder r0) {
        r0.reportProfileCardShow();
    }

    static /* synthetic */ boolean access$502(ChatProfileHolder r0, boolean r1) {
        r0.isgetInstagramPhotos = r1;
        return r1;
    }

    static /* synthetic */ void access$600(ChatProfileHolder r0, HonorInfo r1) {
        r0.initHonor(r1);
    }

    static /* synthetic */ boolean access$702(ChatProfileHolder r0, boolean r1) {
        r0.isGetHonrInfo = r1;
        return r1;
    }

    static /* synthetic */ HonorInfo access$802(ChatProfileHolder r0, HonorInfo r1) {
        r0.mHonorInfo = r1;
        return r1;
    }

    private void fillUserInfo(com.yy.im.model.a r10, UserInfoKS r11) {
        this.isgetUserInfo = true;
        this.userInfo = r11;
        reportProfileCardShow();
        showAvatar(this.ivAvatar, getUserInfo(r11.uid));
        setFormatTimeInfo(this.tvTime, r10);
        this.tvUserName.setText(r11.nick);
        this.ivAvatar.setTag(R.id.chat_message_data, r10);
        this.viewBg.setTag(R.id.chat_message_data, r10);
        this.rlytCardInfo.setTag(R.id.chat_message_data, r10);
        this.rlytCard.setTag(R.id.chat_message_data, r10);
        this.ivAvatar.setOnClickListener(this);
        this.viewBg.setOnClickListener(this);
        this.rlytCardInfo.setOnClickListener(this);
        this.rlytCard.setOnClickListener(this);
        YYTextView r12 = this.tvAge;
        FontUtils.FontType r1 = FontUtils.FontType.DINMittelschriftAlternate;
        r12.setTypeface(FontUtils.b(r1));
        this.tvAddress.setTypeface(FontUtils.b(r1));
        if (TextUtils.isEmpty(r11.sign) == false) goto L5;
        this.tvSign.setVisibility(8);
    L7:
        if (r11.ver > 0) goto L9;
    L11:
        this.tvAddress.setVisibility(0);
        if (com.yy.base.utils.r.e(r11.city) == true) goto L19;
        String r13 = r11.city;
        if (TextUtils.isEmpty(r13) == true) goto L17;
        this.tvAddress.setText(r13);
    L21:
        if (r11.ver != 0) goto L23;
    L27:
        this.tvAge.setText(com.yy.base.utils.p1.p("%d", new Object[]{Integer.valueOf(com.yy.base.utils.m.e(r11.birthday))}));
        com.yy.weight.e.b(this.tvAge, this.drawableFemale, null, null, null);
        this.tvAge.setBackgroundResource(R.drawable.bg_pink_corner);
        YYImageView r14 = this.viewBg;
        int r15 = R.drawable.ico_im_profile_card_female_bg;
    L26:
        r14.setImageResource(r15);
        return;
    L23:
        if (r11.sex == UserInfoKS.FEMALE) goto L27;
        this.tvAge.setText(com.yy.base.utils.p1.p("%d", new Object[]{Integer.valueOf(com.yy.base.utils.m.e(r11.birthday))}));
        com.yy.weight.e.b(this.tvAge, this.drawableMale, null, null, null);
        this.tvAge.setBackgroundResource(R.drawable.bg_blue_corner);
        r14 = this.viewBg;
        r15 = R.drawable.ico_im_profile_card_male_bg;
        goto L26
    L17:
        if (com.yy.base.utils.r.e(r11.lastLoginLocation) == true) goto L19;
        this.tvAddress.setText(r11.lastLoginLocation);
    L19:
        this.tvAddress.setText(R.string.profile_no_location);
        goto L21
    L9:
        if (r11.hideLocation != 1) goto L11;
        this.tvAddress.setVisibility(8);
        goto L21
    L5:
        this.tvSign.setVisibility(0);
        this.tvSign.setText(r11.sign);
        goto L7
    }

    public static BaseItemBinder<com.yy.im.model.a, ChatProfileHolder> getBinder(com.yy.hiyo.mvp.base.h r1) {
        return new a(r1);
    }

    private void getPhotos() {
        if (this.userInfoService != null) goto L5;
        return;
    L5:
        this.urlList = new ArrayList();
        this.userInfoService.requestAlbum(this.mUid, new c(this));
        this.userInfoService.Tm(this.mUid, new d(this));
    }

    private void handleHonor() {
        if (this.userInfoService != null) goto L5;
        return;
    L5:
        this.ivHonor.setVisibility(8);
        this.userInfoService.an(this.mUid, new e(this));
    }

    private void initHonor(HonorInfo r3) {
        if (r3 != null) goto L5;
        this.ivHonor.setVisibility(8);
        ViewGroup.LayoutParams r4 = this.tvUserName.getLayoutParams();
        r4.width = -2;
        this.tvUserName.setLayoutParams(r4);
        return;
    L5:
        ViewGroup.LayoutParams r0 = this.tvUserName.getLayoutParams();
        r0.width = -1;
        this.tvUserName.setLayoutParams(r0);
        this.ivHonor.setVisibility(0);
        this.ivHonor.setTag(r3);
        this.ivHonor.setOnClickListener(new f(this));
        com.yy.base.imageloader.g.Q(this.ivHonor, r3.getSicon());
    }

    private void reportProfileCardShow() {
        if (this.isGetHonrInfo == true) goto L5;
        return;
    L5:
        if (this.isGetphotos == true) goto L7;
        return;
    L7:
        if (this.isgetInstagramPhotos == true) goto L9;
        return;
    L9:
        if (this.isgetUserInfo == true) goto L11;
        return;
    L11:
        if (this.userInfo == null) goto L22;
        com.yy.yylite.commonbase.hiido.a r0 = com.yy.yylite.commonbase.hiido.a.o().d("20023799").p("function_id", "profile_card_show").p("act_photo_num", String.valueOf(com.yy.base.utils.r.t(this.urlList) + 1)).p("act_uid", String.valueOf(this.userInfo.uid));
        HonorInfo r1 = this.mHonorInfo;
        if (r1 == null) goto L15;
        String r2 = String.valueOf(r1.getId());
    L16:
        r0.p("honor_id", r2);
        com.yy.yylite.commonbase.hiido.i.O(r0);
        this.isgetUserInfo = false;
        this.isgetInstagramPhotos = false;
        this.isGetphotos = false;
        this.isGetHonrInfo = false;
        return;
    L15:
        r2 = String.valueOf(0);
        goto L16
    }

    private void updateAvatarOvetlapStatus(List<String> r2) {
        if (r2 == null) goto L4;
        this.urlList.addAll(r2);
    L4:
        List<String> r3 = this.urlList;
        if (r3 != null) goto L7;
    L9:
        YYImageView r4 = this.ivOverlap;
        int r0 = 8;
    L10:
        r4.setVisibility(r0);
        return;
    L7:
        if (r3.isEmpty() == true) goto L9;
        r4 = this.ivOverlap;
        r0 = 0;
        goto L10
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View r6) {
        if ((r6.getTag(R.id.chat_message_data) instanceof com.yy.im.model.a) == false) goto L15;
        com.yy.im.model.a r7 = (com.yy.im.model.a) r6.getTag(R.id.chat_message_data);
        com.yy.yylite.commonbase.hiido.a r0 = com.yy.yylite.commonbase.hiido.a.o().d("20023799").p("function_id", "profile_card_click").p("act_uid", String.valueOf(r7.a.getUid()));
        List<String> r1 = this.urlList;
        if (r1 == null) goto L7;
        r0.p("act_photo_num", String.valueOf(com.yy.base.utils.r.t(r1) + 1));
    L7:
        HonorInfo r2 = this.mHonorInfo;
        if (r2 == null) goto L10;
        String r3 = String.valueOf(r2.getId());
    L11:
        r0.p("honor_id", r3);
        com.yy.yylite.commonbase.hiido.i.O(r0);
        if (getEventCallback() == null) goto L16;
        getEventCallback().D(r7.a.getUid(), 8);
        return;
    L16:
        return;
    L10:
        r3 = String.valueOf(0);
        goto L11
    }

    @Override // com.yy.im.module.room.holder.ChatBaseHolder, com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder, com.yy.base.memoryrecycle.views.g.a
    public /* bridge */ /* synthetic */ void onStartAnimation(com.yy.base.memoryrecycle.views.g r1, Animation r2) {
        com.yy.base.memoryrecycle.views.f.a(this, r1, r2);
    }

    public void setData(com.yy.im.model.a r11) {
        super.setData(r11);
        com.yy.appbase.service.g0 r1 = (com.yy.appbase.service.g0) ServiceManagerProxy.getService(com.yy.appbase.service.g0.class);
        UserInfoKS r2 = r1.u3(r11.a.getUid());
        long r3 = r11.a.getUid();
        this.mUid = r3;
        if (r2.ver != 0) goto L5;
        r1.EB(r3, new b(this, r11));
    L6:
        this.userInfoService = (com.yy.appbase.service.g0) getServiceManager().U(com.yy.appbase.service.g0.class);
        getPhotos();
        handleHonor();
        return;
    L5:
        fillUserInfo(r11, r2);
        goto L6
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        setData((com.yy.im.model.a) r1);
    }
}
