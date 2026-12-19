package com.yy.im.module.room.holder;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.load.DataSource;
import com.live.party.R;
import com.yy.appbase.data.ImMessageDBBean;
import com.yy.appbase.socialmdeia.SocialMediaInfo;
import com.yy.appbase.socialmdeia.SocialMediaSource;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.DontProguardClass;

/* JADX INFO: loaded from: classes9.dex */
@DontProguardClass
public class OfficialSocialHolder extends ChatBaseHolder {
    private View container;
    private RecycleImageView ivImage;
    private String lastImageUrl;
    private RecycleImageView leftIcon;
    private ImMessageDBBean msgBean;
    private RecycleImageView rightIcon;
    private YYTextView title;
    private YYTextView tvContent;
    private YYTextView tvTime;

    class a implements View.OnClickListener {
        final /* synthetic */ OfficialSocialHolder a;

        a(OfficialSocialHolder r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r10) {
            if (OfficialSocialHolder.access$000(this.a) == null) goto L9;
            Boolean r2 = Boolean.TRUE;
            SocialMediaInfo r11 = new SocialMediaInfo(r2, r2, OfficialSocialHolder.access$000(this.a).getContent(), OfficialSocialHolder.access$000(this.a).getImageUrl(), OfficialSocialHolder.access$000(this.a).getJumpUrl(), OfficialSocialHolder.access$000(this.a).getExtra(), OfficialSocialHolder.access$000(this.a).getReserve5(), SocialMediaSource.OFFICIAL_MSG);
            if (this.a.getEventCallback() == null) goto L7;
            this.a.getEventCallback().y(r11, this.a.getData());
        L7:
            com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20038709").p("function_id", "message_click"));
            return;
        }
    }

    class b extends BaseItemBinder<com.yy.im.model.a, OfficialSocialHolder> {
        final /* synthetic */ com.yy.hiyo.mvp.base.h b;

        b(com.yy.hiyo.mvp.base.h r1) {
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
        protected OfficialSocialHolder q(@NonNull LayoutInflater r4, @NonNull ViewGroup r5) {
            return new OfficialSocialHolder(r4.inflate(R.layout.layout_item_im_official_social, r5, false), this.b);
        }
    }

    class c implements com.yy.base.imageloader.g.d {
        private String a;
        final /* synthetic */ String b;
        final /* synthetic */ ConstraintLayout.LayoutParams c;
        final /* synthetic */ OfficialSocialHolder d;

        c(OfficialSocialHolder r1, String r2, ConstraintLayout.LayoutParams r3) {
            this.d = r1;
            this.b = r2;
            this.c = r3;
            this.a = r2;
        }

        @Override // com.hiyo.hgimage.api.g
        public void onLoadFailed(Exception r2) {
            if (com.yy.base.utils.p1.k(this.a, OfficialSocialHolder.access$000(this.d).getImageUrl()) == true) goto L5;
            return;
        L5:
            OfficialSocialHolder.access$100(this.d).setVisibility(8);
        }

        @Override // com.yy.base.imageloader.g.d
        public void onResourceReady(Bitmap r4) {
            if (com.yy.base.utils.p1.k(this.a, OfficialSocialHolder.access$000(this.d).getImageUrl()) == true) goto L5;
            return;
        L5:
            if (r4 != null) goto L7;
            return;
        L7:
            if (OfficialSocialHolder.access$100(this.d) == null) goto L11;
            int r0 = (int) (((r4.getHeight() * 1.0f) / r4.getWidth()) * OfficialSocialHolder.access$100(this.d).getWidth());
            ConstraintLayout.LayoutParams r1 = this.c;
            ((ViewGroup.MarginLayoutParams) r1).height = r0;
            r1.B = "";
            OfficialSocialHolder.access$100(this.d).setLayoutParams(this.c);
            OfficialSocialHolder.access$100(this.d).setImageDrawable(new BitmapDrawable(r4));
            return;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.yy.base.imageloader.g.d
        public /* synthetic */ void onResourceReady(Bitmap r1, boolean r2, DataSource r3) {
            com.yy.base.imageloader.k.a(this, r1, r2, r3);
        }

        @Override // com.hiyo.hgimage.api.g
        public /* bridge */ /* synthetic */ void onResourceReady(Bitmap r1, boolean r2, DataSource r3) {
            com.yy.base.imageloader.k.b(this, r1, r2, r3);
        }
    }

    public OfficialSocialHolder(View r1, com.yy.hiyo.mvp.base.h r2) {
        super(r1, r2);
        this.container = r1.findViewById(R.id.container);
        this.title = (YYTextView) r1.findViewById(R.id.title);
        this.tvContent = (YYTextView) r1.findViewById(R.id.content);
        this.tvTime = (YYTextView) r1.findViewById(R.id.tv_time);
        this.ivImage = (RecycleImageView) r1.findViewById(R.id.image);
        this.leftIcon = (RecycleImageView) r1.findViewById(R.id.leftIcon);
        this.rightIcon = (RecycleImageView) r1.findViewById(R.id.rightIcon);
        this.container.setOnClickListener(new a(this));
    }

    static /* synthetic */ ImMessageDBBean access$000(OfficialSocialHolder r0) {
        return r0.msgBean;
    }

    static /* synthetic */ RecycleImageView access$100(OfficialSocialHolder r0) {
        return r0.ivImage;
    }

    public static BaseItemBinder<com.yy.im.model.a, OfficialSocialHolder> getBinder(com.yy.hiyo.mvp.base.h r1) {
        return new b(r1);
    }

    @Override // com.yy.im.module.room.holder.ChatBaseHolder, com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder, com.yy.base.memoryrecycle.views.g.a
    public /* bridge */ /* synthetic */ void onStartAnimation(com.yy.base.memoryrecycle.views.g r1, Animation r2) {
        com.yy.base.memoryrecycle.views.f.a(this, r1, r2);
    }

    public void setData(com.yy.im.model.a r4) {
        super.setData(r4);
        setFormatTimeInfo(this.tvTime, r4);
        ImMessageDBBean r5 = r4.a;
        this.msgBean = r5;
        this.tvContent.setText(r5.getContent());
        com.yy.base.imageloader.g.Q(this.leftIcon, this.msgBean.getReserve1());
        com.yy.base.imageloader.g.Q(this.rightIcon, this.msgBean.getReserve3());
        if (com.yy.base.utils.r.e(this.msgBean.getReserve2()) == true) goto L5;
        this.title.setText(this.msgBean.getReserve2());
    L5:
        String r6 = this.msgBean.getReserve4();
        if (com.yy.base.utils.r.e(r6) == true) goto L8;
        boolean r7 = com.yy.base.utils.p1.J(r6);
    L9:
        String r0 = this.msgBean.getImageUrl();
        if (com.yy.base.utils.p1.k(r0, this.lastImageUrl) == true) goto L12;
        this.ivImage.yb();
    L12:
        this.lastImageUrl = r0;
        this.ivImage.setVisibility(0);
        ConstraintLayout.LayoutParams r1 = (ConstraintLayout.LayoutParams) this.ivImage.getLayoutParams();
        if (r7 == true) goto L15;
        r1.B = "H,330:240";
        this.ivImage.setLayoutParams(r1);
        com.yy.base.imageloader.g.Q(this.ivImage, r0);
    L16:
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20038709").p("function_id", "message_show"));
        return;
    L15:
        com.yy.base.imageloader.g.H(this.ivImage.getContext(), r0, new c(this, r0, r1));
        goto L16
    L8:
        r7 = false;
        goto L9
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        setData((com.yy.im.model.a) r1);
    }
}
