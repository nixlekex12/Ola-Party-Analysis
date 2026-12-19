package com.yy.hiyo.channel.module.endpage;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.TextView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.p1;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.module.endpage.view.EndPageDataItemBaseView;
import com.yy.pushsvc.BuildConfig;
import com.yy.weight.image.CircleImageView;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public abstract class b extends YYFrameLayout {

    @Nullable
    private n a;

    @Nullable
    private com.yy.hiyo.channel.module.endpage.data.b b;
    private View c;
    private CircleImageView d;
    private RecycleImageView f;

    @Nullable
    private YYTextView g;

    @Nullable
    private YYTextView h;
    protected EndPageDataItemBaseView i;
    protected EndPageDataItemBaseView j;
    protected EndPageDataItemBaseView k;

    public b(@Nullable Context r1, @Nullable n r2) {
        super(r1);
        this.a = r2;
        jc();
    }

    public static /* synthetic */ void gc(b r0, View r1) {
        lc(r0, r1);
    }

    private static final void lc(b r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        n r2 = r0.a;
        if (r2 == null) goto L6;
        r2.close();
        return;
    }

    private final void setGrowthData(double r6) {
        com.yy.hiyo.channel.module.endpage.data.b r0 = this.b;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.e() > 0) goto L7;
        return;
    L7:
        if (r0.g() > 0) goto L9;
        return;
    L9:
        if (r6 <= 0.0d) goto L15;
        EndPageDataItemBaseView r1 = getAudienceView();
        String r2 = p1.t(r0.e(), 1);
        Intrinsics.checkNotNullExpressionValue(r2, "getFormatedNumber(it.enterCountDelta.toLong(), 1)");
        r1.setGrowthData(r2);
        EndPageDataItemBaseView r3 = getFansView();
        String r4 = p1.t(r0.g(), 1);
        Intrinsics.checkNotNullExpressionValue(r4, "getFormatedNumber(it.fanCountDelta.toLong(), 1)");
        r3.setGrowthData(r4);
        EndPageDataItemBaseView r5 = getBeanView();
        StringBuilder r7 = new StringBuilder();
        r7.append(r6);
        r7.append('%');
        r5.setGrowthData(r7.toString());
        return;
    }

    @NotNull
    protected final EndPageDataItemBaseView getAudienceView() {
        EndPageDataItemBaseView r0 = this.i;
        if (r0 == null) goto L5;
        return r0;
    L5:
        Intrinsics.x("audienceView");
        return null;
    }

    @NotNull
    protected final EndPageDataItemBaseView getBeanView() {
        EndPageDataItemBaseView r0 = this.k;
        if (r0 == null) goto L5;
        return r0;
    L5:
        Intrinsics.x("beanView");
        return null;
    }

    @Nullable
    public final n getCallBacks() {
        return this.a;
    }

    @NotNull
    protected final EndPageDataItemBaseView getFansView() {
        EndPageDataItemBaseView r0 = this.j;
        if (r0 == null) goto L5;
        return r0;
    L5:
        Intrinsics.x("fansView");
        return null;
    }

    public abstract int getLayoutId();

    @Nullable
    protected final YYTextView getLiveContentTv() {
        return this.g;
    }

    @Nullable
    protected final com.yy.hiyo.channel.module.endpage.data.b getMEndPageData() {
        return this.b;
    }

    @Nullable
    protected final YYTextView getTimeTv() {
        return this.h;
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @NotNull
    protected final String hc(int r8) {
        int r0 = r8 / BuildConfig.VERSION_CODE;
        int r1 = (r8 - (r0 * BuildConfig.VERSION_CODE)) / 60;
        int r9 = r8 % 60;
        StringBuilder r2 = new StringBuilder();
        r2.append("");
        if (r0 >= 10) goto L5;
        StringBuilder r6 = new StringBuilder();
        r6.append('0');
    L6:
        r6.append(r0);
        r6.append(':');
        r2.append(r6.toString());
        String r3 = r2.toString();
        StringBuilder r4 = new StringBuilder();
        r4.append(r3);
        if (r1 >= 10) goto L9;
        StringBuilder r5 = new StringBuilder();
        r5.append('0');
    L10:
        r5.append(r1);
        r5.append(':');
        r4.append(r5.toString());
        String r7 = r4.toString();
        StringBuilder r10 = new StringBuilder();
        r10.append(r7);
        if (r9 >= 10) goto L13;
        StringBuilder r11 = new StringBuilder();
        r11.append('0');
        r11.append(r9);
        String r12 = r11.toString();
    L14:
        r10.append(r12);
        return r10.toString();
    L13:
        r12 = String.valueOf(r9);
        goto L14
    L9:
        r5 = new StringBuilder();
        goto L10
    L5:
        r6 = new StringBuilder();
        goto L6
    }

    public void jc() {
        LayoutInflater.from(getContext()).inflate(getLayoutId(), this);
        View r0 = findViewById(R.id.closeTv);
        Intrinsics.checkNotNullExpressionValue(r0, "findViewById(R.id.closeTv)");
        this.c = r0;
        View r1 = findViewById(R.id.avatarIv);
        Intrinsics.checkNotNullExpressionValue(r1, "findViewById(R.id.avatarIv)");
        this.d = (CircleImageView) r1;
        View r2 = findViewById(R.id.recommendIv);
        Intrinsics.checkNotNullExpressionValue(r2, "findViewById(R.id.recommendIv)");
        this.f = (RecycleImageView) r2;
        this.g = (YYTextView) findViewById(R.id.liveContentTv);
        this.h = (YYTextView) findViewById(R.id.timeTv);
        View r3 = findViewById(R.id.audienceView);
        Intrinsics.checkNotNullExpressionValue(r3, "findViewById(R.id.audienceView)");
        setAudienceView((EndPageDataItemBaseView) r3);
        View r4 = findViewById(R.id.fansView);
        Intrinsics.checkNotNullExpressionValue(r4, "findViewById(R.id.fansView)");
        setFansView((EndPageDataItemBaseView) r4);
        View r5 = findViewById(R.id.beanView);
        Intrinsics.checkNotNullExpressionValue(r5, "findViewById(R.id.beanView)");
        setBeanView((EndPageDataItemBaseView) r5);
        View r6 = this.c;
        if (r6 != null) goto L5;
        Intrinsics.x("closeTv");
        r6 = null;
    L5:
        r6.setOnClickListener(new a(this));
    }

    protected final int mc(@NotNull com.yy.hiyo.channel.module.endpage.data.b r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
        return r2.c();
    }

    protected final int pc(@NotNull com.yy.hiyo.channel.module.endpage.data.b r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
        return r2.k();
    }

    public final void qc(long r6, double r8) {
        getBeanView().setVisibility(0);
        if (r6 < 0) goto L5;
        String r0 = p1.t(r6, 3);
        String r2 = "getFormatedNumber(beans, 3)";
    L6:
        Intrinsics.checkNotNullExpressionValue(r0, r2);
        EndPageDataItemBaseView r3 = getBeanView();
        String r4 = x0.k(R.string.btn_bean_income);
        Intrinsics.checkNotNullExpressionValue(r4, "getString(R.string.btn_bean_income)");
        r3.r(r0, r4);
        com.yy.base.logger.m.l("ChannelEndBasePage", "setBeansData beansStr:%s beans:%s", new Object[]{r0, String.valueOf(r6)});
        setGrowthData(r8);
        return;
    L5:
        r0 = p1.t(0, 3);
        r2 = "getFormatedNumber(0, 3)";
        goto L6
    }

    protected final void setAudienceView(@NotNull EndPageDataItemBaseView r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.i = r2;
    }

    public final void setAvatar(@Nullable String r2) {
        if (p1.E(r2) == true) goto L9;
        CircleImageView r0 = this.d;
        if (r0 != null) goto L7;
        Intrinsics.x("avatarIv");
        r0 = null;
    L7:
        com.yy.base.imageloader.g.Q(r0, r2);
        return;
    }

    protected final void setBeanView(@NotNull EndPageDataItemBaseView r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.k = r2;
    }

    public final void setCallBacks(@Nullable n r1) {
        this.a = r1;
    }

    public final void setCountdown(int r4) {
        View r0 = this.c;
        TextView r1 = null;
        if (r0 != null) goto L6;
        Intrinsics.x("closeTv");
        r0 = null;
    L6:
        if ((r0 instanceof TextView) == false) goto L8;
        r1 = (TextView) r0;
    L8:
        if (r1 == null) goto L12;
        r1.setText(x0.k(R.string.btn_live_close) + '(' + r4 + ')');
        return;
    }

    public void setEndPageData(@Nullable com.yy.hiyo.channel.module.endpage.data.b r5) {
        if (r5 == null) goto L30;
        this.b = r5;
        RecycleImageView r1 = null;
        if (r5.i() == false) goto L13;
        RecycleImageView r0 = this.f;
        if (r0 != null) goto L8;
        Intrinsics.x("recommendIv");
    L9:
        r1.setVisibility(0);
        YYTextView r2 = this.g;
        if (r2 == null) goto L21;
        r2.setVisibility(0);
    L21:
        YYTextView r3 = this.h;
        if (r3 == null) goto L26;
        r3.setText(hc(pc(r5)));
    L26:
        if (r5.d() < 0) goto L28;
        getAudienceView().setVisibility(0);
        EndPageDataItemBaseView r4 = getAudienceView();
        String r6 = p1.t(r5.d(), 1);
        Intrinsics.checkNotNullExpressionValue(r6, "getFormatedNumber(it.enterCount.toLong(), 1)");
        String r7 = x0.k(R.string.title_audience);
        Intrinsics.checkNotNullExpressionValue(r7, "getString(R.string.title_audience)");
        r4.r(r6, r7);
    L28:
        setFansData(Long.valueOf(CommonExtensionsKt.o(Integer.valueOf(r5.f()))));
        return;
    L8:
        r1 = r0;
        goto L9
    L13:
        RecycleImageView r8 = this.f;
        if (r8 != null) goto L16;
        Intrinsics.x("recommendIv");
    L17:
        r1.setVisibility(8);
        YYTextView r9 = this.g;
        if (r9 == null) goto L21;
        r9.setVisibility(8);
        goto L21
    L16:
        r1 = r8;
        goto L17
    }

    protected final void setFansData(@Nullable Long r6) {
        if (r6 != null) goto L4;
    L6:
        com.yy.weight.extensions.k.E(getFansView());
        return;
    L4:
        if (r6.longValue() < 0) goto L6;
        getFansView().setVisibility(0);
        EndPageDataItemBaseView r0 = getFansView();
        String r7 = p1.t(r6.longValue(), 1);
        Intrinsics.checkNotNullExpressionValue(r7, "getFormatedNumber(fanCount.toLong(), 1)");
        String r1 = x0.k(R.string.title_new_fans);
        Intrinsics.checkNotNullExpressionValue(r1, "getString(R.string.title_new_fans)");
        r0.r(r7, r1);
    }

    protected final void setFansView(@NotNull EndPageDataItemBaseView r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.j = r2;
    }

    protected final void setLiveContentTv(@Nullable YYTextView r1) {
        this.g = r1;
    }

    protected final void setMEndPageData(@Nullable com.yy.hiyo.channel.module.endpage.data.b r1) {
        this.b = r1;
    }

    public void setRoomId(@Nullable String r1) {
    }

    protected final void setTimeTv(@Nullable YYTextView r1) {
        this.h = r1;
    }
}
