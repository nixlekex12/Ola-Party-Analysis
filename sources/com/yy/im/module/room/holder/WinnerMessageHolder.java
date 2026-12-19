package com.yy.im.module.room.holder;

import android.graphics.Color;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.live.party.R;
import com.yy.appbase.data.ImMessageDBBean;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.DontProguardClass;
import com.yy.base.utils.FontUtils;
import com.yy.hiyo.wallet.base.GiftChannel;
import com.yy.hiyo.wallet.base.revenue.gift.bean.GiftItemInfo;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes9.dex */
@DontProguardClass
public class WinnerMessageHolder extends ChatBaseHolder {
    private LinearLayout mLlContent;
    private TextView mTvDiamond;
    private TextView mTvTime;

    class a extends BaseItemBinder<com.yy.im.model.a, WinnerMessageHolder> {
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
        protected WinnerMessageHolder q(@NonNull LayoutInflater r4, @NonNull ViewGroup r5) {
            return new WinnerMessageHolder(r4.inflate(R.layout.layout_im_wealth_item, r5, false), this.b);
        }
    }

    class b implements com.yy.hiyo.wallet.base.revenue.gift.event.e<List<GiftItemInfo>> {
        final /* synthetic */ Map a;
        final /* synthetic */ WinnerMessageHolder b;

        b(WinnerMessageHolder r1, Map r2) {
            this.b = r1;
            this.a = r2;
        }

        public void a(List<GiftItemInfo> r4) {
            if (r4 != null) goto L5;
            com.yy.base.featurelog.d.b("FTWealth", "gift null", new Object[0]);
            return;
        L5:
            Iterator<GiftItemInfo> r5 = r4.iterator();
        L7:
            if (r5.hasNext() == false) goto L9;
            GiftItemInfo r0 = r5.next();
            String r1 = (String) this.a.get(Integer.valueOf(r0.getPropsId()));
            WinnerMessageHolder.access$000(this.b, r0, r1);
            goto L7
        }

        @Override // com.yy.hiyo.wallet.base.revenue.gift.event.e
        public /* bridge */ /* synthetic */ void b(List<GiftItemInfo> r1) {
            a(r1);
        }

        @Override // com.yy.hiyo.wallet.base.revenue.gift.event.e
        public void onFailed(int r1, String r2) {
        }
    }

    public WinnerMessageHolder(View r1, com.yy.hiyo.mvp.base.h r2) {
        super(r1, r2);
        this.mTvTime = (TextView) r1.findViewById(R.id.tv_im_wealth_time);
        this.mTvDiamond = (TextView) r1.findViewById(R.id.tv_wealth_im_diamond);
        this.mLlContent = (LinearLayout) r1.findViewById(R.id.ll_wealth_im_content);
    }

    static /* synthetic */ void access$000(WinnerMessageHolder r0, GiftItemInfo r1, String r2) {
        r0.createGiftView(r1, r2);
    }

    private void createGiftView(GiftItemInfo r8, String r9) {
        if (r8 != null) goto L5;
        com.yy.base.featurelog.d.b("FTWealth", "gift null", new Object[0]);
        return;
    L5:
        YYLinearLayout r0 = new YYLinearLayout(getContext());
        r0.setOrientation(1);
        LinearLayout.LayoutParams r2 = new LinearLayout.LayoutParams(-2, -2);
        r2.rightMargin = com.yy.base.utils.w0.d(4.0f);
        com.yy.weight.e.e(r2);
        r0.setLayoutParams(r2);
        RecycleImageView r3 = new RecycleImageView(getContext());
        LinearLayout.LayoutParams r4 = new LinearLayout.LayoutParams(com.yy.base.utils.w0.d(35.0f), com.yy.base.utils.w0.d(35.0f));
        com.yy.base.imageloader.g.R(r3, r8.getStaticIcon(), R.drawable.icon_gift_default);
        r3.setLayoutParams(r4);
        r0.addView(r3);
        YYTextView r10 = new YYTextView(getContext());
        r10.setText("x" + r9);
        r10.setTextSize(10.0f);
        r10.setGravity(17);
        r10.setTextColor(Color.parseColor("#000000"));
        LinearLayout.LayoutParams r11 = new LinearLayout.LayoutParams(-2, -2);
        r11.topMargin = com.yy.base.utils.w0.d(3.0f);
        r11.gravity = 1;
        r10.setLayoutParams(r11);
        r0.addView(r10);
        this.mLlContent.addView(r0);
    }

    public static BaseItemBinder<com.yy.im.model.a, WinnerMessageHolder> getBinder(com.yy.hiyo.mvp.base.h r1) {
        return new a(r1);
    }

    @Override // com.yy.im.module.room.holder.ChatBaseHolder, com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder, com.yy.base.memoryrecycle.views.g.a
    public /* bridge */ /* synthetic */ void onStartAnimation(com.yy.base.memoryrecycle.views.g r1, Animation r2) {
        com.yy.base.memoryrecycle.views.f.a(this, r1, r2);
    }

    public void setData(com.yy.im.model.a r10) {
        super.setData(r10);
        ImMessageDBBean r11 = r10.a;
        if (r11 != null) goto L6;
        com.yy.base.logger.m.d("WinnerMessageHolder", "updateItem message is null", new Object[0]);
        return;
    L6:
        long r1 = Long.valueOf(r11.getReserve2()).longValue();
        this.mTvTime.setText(com.yy.base.utils.s1.o(r1, "%04d-%02d-%02d %02d:%02d"));
        String r2 = r11.getReserve1();
        this.mTvDiamond.setText(r2);
        FontUtils.d(this.mTvDiamond, FontUtils.b(FontUtils.FontType.DINMittelschriftAlternate));
        this.mTvDiamond.setIncludeFontPadding(false);
        this.mLlContent.removeAllViews();
        String[] r3 = r11.getReserve3().split(",");
        String[] r12 = r11.getReserve4().split(",");
        ArrayList r4 = new ArrayList();
        HashMap r5 = new HashMap();
        int r6 = r3.length;
        int r7 = 0;
    L7:
        if (r7 >= r6) goto L13;
        if (TextUtils.isEmpty(r3[r7]) == false) goto L11;
        com.yy.base.featurelog.d.b("FTWealth", "gift null", new Object[0]);
    L12:
        r7 = r7 + 1;
        goto L7
    L11:
        int r8 = Integer.valueOf(r3[r7]).intValue();
        r5.put(Integer.valueOf(r8), r12[r7]);
        r4.add(Integer.valueOf(r8));
        goto L12
    L13:
        ((com.yy.hiyo.wallet.base.k) ServiceManagerProxy.d().U(com.yy.hiyo.wallet.base.k.class)).On(GiftChannel.VOICE_ROOM_USED_CHANNEL.getChannel(), r4, new b(this, r5));
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        setData((com.yy.im.model.a) r1);
    }
}
