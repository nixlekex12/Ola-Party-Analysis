package com.yy.hiyo.wallet.coupon.ui.tab;

import android.graphics.Color;
import android.text.TextUtils;
import android.view.View;
import android.widget.CheckBox;
import android.widget.TextView;
import com.live.party.R;
import com.yy.appbase.envsetting.EnvSettingType;
import com.yy.base.utils.SystemUtils;
import com.yy.base.utils.s1;
import com.yy.base.utils.x0;
import com.yy.hiyo.wallet.base.pay.bean.CouponBean;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes9.dex */
public class h extends com.yy.hiyo.wallet.coupon.ui.tab.a {
    private View b;
    private CheckBox c;
    private TextView d;
    private TextView f;
    private TextView g;
    private TextView h;
    private boolean i;

    class a implements View.OnClickListener {
        final /* synthetic */ j a;
        final /* synthetic */ h b;

        a(h r1, j r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r3) {
            h.t(this.b).setChecked(!h.t(this.b).isChecked());
            j r0 = this.a;
            if (r0 == null) goto L6;
            r0.a(h.t(this.b).isChecked(), ((Integer) r3.getTag()).intValue());
            return;
        }
    }

    public h(View r2, boolean r3, j r4) {
        super(r2);
        this.i = r3;
        this.b = r2;
        this.c = (CheckBox) r2.findViewById(R.id.coupon_cb);
        this.d = (TextView) r2.findViewById(R.id.tv_coupon_name);
        this.f = (TextView) r2.findViewById(R.id.tv_coupon_expire);
        this.g = (TextView) r2.findViewById(R.id.tv_coupon_range);
        this.h = (TextView) r2.findViewById(R.id.tv_end_time_test);
        if (r3 == false) goto L5;
        this.c.setVisibility(0);
        this.d.setTextColor(Color.parseColor("#0b0505"));
        r2.setOnClickListener(new a(this, r4));
        return;
    L5:
        this.c.setVisibility(8);
        this.d.setTextColor(Color.parseColor("#999999"));
    }

    static /* synthetic */ CheckBox t(h r0) {
        return r0.c;
    }

    @Override // com.yy.hiyo.wallet.coupon.ui.tab.a
    public void s(CouponBean r8, int r9) {
        if (r8 != null) goto L4;
        return;
    L4:
        this.c.setChecked(r8.isCheck);
        this.b.setTag(Integer.valueOf(r9));
        this.d.setText(r8.couponName);
        this.g.setText(u(r8));
        if (this.i == false) goto L10;
        long r1 = (r8.validEndTime - r8.serverCurrentTime) - (System.currentTimeMillis() - r8.localCurrentTime);
        long r5 = r1 / 86400000;
        if ((r1 / 3600000) > s1.j(r8.validEndTime)) goto L9;
        TextView r10 = this.f;
        int r2 = R.string.tips_coupon_expire_today;
    L11:
        String r3 = x0.k(r2);
    L12:
        r10.setText(r3);
        this.h.setVisibility(8);
        if (com.yy.appbase.envsetting.a.j().h() != EnvSettingType.Test) goto L16;
        this.h.setText("Test:" + s1.n(r8.validEndTime));
        this.h.setVisibility(0);
        return;
    L16:
        return;
    L9:
        r10 = this.f;
        r3 = x0.l(R.string.short_tips_theme_expire, new Object[]{r5 + ""});
        goto L12
    L10:
        r10 = this.f;
        r2 = R.string.tips_used;
        goto L11
    }

    public String u(CouponBean r8) {
        String r1 = "";
        if (TextUtils.isEmpty(r8.couponUseWayInfo) == false) goto L5;
    L27:
        return r1;
    L5:
        if (TextUtils.isEmpty(r8.couponRangeTip) == true) goto L28;
        return r8.couponRangeTip;
    L28:
        JSONObject r3 = com.yy.base.utils.json.a.f(r8.couponUseWayInfo);     // Catch: JSONException -> L24
        int r4 = r3.getInt("subType");     // Catch: JSONException -> L24
        if (r4 != 0) goto L13;
        String r0 = x0.k(R.string.tips_all_recharges);     // Catch: JSONException -> L24
    L12:
        r1 = r0;
    L26:
        r8.couponRangeTip = r1;
        goto L27
    L13:
        JSONObject r5 = r3.getJSONObject("countryToAmount");     // Catch: JSONException -> L24
        String r6 = r5.getString("US");     // Catch: JSONException -> L24
        if (r5.has(SystemUtils.e()) == false) goto L17;
        r6 = r5.getString(SystemUtils.e());     // Catch: JSONException -> L24
    L17:
        if (TextUtils.isEmpty(r6) == true) goto L26;
        if (r4 != 1) goto L21;
        r0 = x0.l(R.string.tips_only_recharges, new Object[]{r6});     // Catch: JSONException -> L24
        goto L12
    L21:
        if (r4 != 2) goto L26;
        r0 = x0.l(R.string.tips_after_reaching, new Object[]{r6});     // Catch: JSONException -> L24
    L24:
        e = move-exception;
        com.yy.base.featurelog.d.b("FTPayCoupon", "优惠券使用范围解析异常：%s", new Object[]{e.toString()});
        goto L26
    }
}
