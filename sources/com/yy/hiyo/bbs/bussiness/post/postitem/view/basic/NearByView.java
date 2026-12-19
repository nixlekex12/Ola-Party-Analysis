package com.yy.hiyo.bbs.bussiness.post.postitem.view.basic;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.x0;
import com.yy.hiyo.bbs.base.bean.postinfo.BasePostInfo;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class NearByView extends BaseBasicView {

    @Nullable
    private View b;

    @Nullable
    private YYTextView c;

    @Nullable
    private YYTextView d;

    @Nullable
    private YYTextView f;

    @Nullable
    private View g;

    public NearByView(@NotNull Context r2, @NotNull AttributeSet r3) {
        Intrinsics.checkNotNullParameter(r2, "context");
        Intrinsics.checkNotNullParameter(r3, "attrs");
        super(r2, r3);
        initView();
    }

    public NearByView(@NotNull Context r2, @NotNull AttributeSet r3, int r4) {
        Intrinsics.checkNotNullParameter(r2, "context");
        Intrinsics.checkNotNullParameter(r3, "attrs");
        super(r2, r3, r4);
        initView();
    }

    private final void initView() {
        View.inflate(getContext(), R.layout.view_post_nearby, this);
        this.b = findViewById(R.id.vpn_nearby_layout);
        this.d = (YYTextView) findViewById(R.id.vpn_distance);
        this.f = (YYTextView) findViewById(R.id.vpn_location);
        this.c = (YYTextView) findViewById(R.id.vpn_time);
        this.g = findViewById(R.id.vpn_icon_layout);
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postitem.view.basic.BaseBasicView, com.yy.hiyo.bbs.bussiness.post.postitem.view.BaseView, com.yy.base.memoryrecycle.views.YYLinearLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postitem.view.basic.BaseBasicView
    public void setData(@NotNull BasePostInfo r10) {
        Intrinsics.checkNotNullParameter(r10, RemoteMessageConst.DATA);
        com.yy.hiyo.bbs.bussiness.post.postitem.view.a r0 = getMViewEventListener();
        if (r0 != null) goto L5;
    L7:
        boolean r1 = false;
    L9:
        if (r1 == false) goto L63;
        View r2 = this.b;
        if (r2 == null) goto L14;
        r2.setVisibility(0);
    L14:
        BasePostInfo.a r3 = r10.getExtUserData();
        if (r3 != null) goto L17;
    L19:
        boolean r4 = false;
    L20:
        com.yy.base.logger.m.l("NearByView", "nearby id: " + r10.getPostId() + " online: " + r4 + ", lastLoginTime: " + r10.getCreatorLastLoginTime() + ", postTime: " + r10.getModifyTime() + ", location: " + r10.getLocation() + ", distance: " + r10.getDistance(), new Object[0]);
        if (r4 == false) goto L27;
        YYTextView r5 = this.c;
        if (r5 == null) goto L44;
        String r6 = x0.l(R.string.square_nearby_post_time, new Object[]{com.yy.hiyo.bbs.base.f.a.b(r10.getModifyTime())});
    L26:
        r5.setText(r6);
    L44:
        YYTextView r7 = this.f;
        if (r7 == null) goto L48;
        r7.setText(r10.getLocation());
    L48:
        YYTextView r8 = this.d;
        if (r8 == null) goto L53;
        r8.setText(r10.getDistance());
    L53:
        if (TextUtils.isEmpty(r10.getLocation()) == true) goto L55;
    L59:
        View r11 = this.g;
        if (r11 == null) goto L70;
        r11.setVisibility(0);
        return;
    L70:
        return;
    L55:
        if (TextUtils.isEmpty(r10.getDistance()) == false) goto L59;
        View r12 = this.g;
        if (r12 == null) goto L69;
    L66:
        r12.setVisibility(8);
        return;
    L69:
        return;
    L27:
        Long r9 = r10.getCreatorLastLoginTime();
        long r13 = 0;
        if (r9 == null) goto L30;
        long r14 = r9.longValue();
    L31:
        Long r15 = r10.getModifyTime();
        if (r15 == null) goto L35;
        r13 = r15.longValue();
    L35:
        if (r14 > r13) goto L40;
        r5 = this.c;
        if (r5 == null) goto L44;
        r6 = x0.l(R.string.square_nearby_post_time, new Object[]{com.yy.hiyo.bbs.base.f.a.b(r10.getModifyTime())});
        goto L26
    L40:
        r5 = this.c;
        if (r5 == null) goto L44;
        r6 = x0.l(R.string.square_nearby_offline_time, new Object[]{com.yy.hiyo.bbs.base.f.a.b(r10.getCreatorLastLoginTime())});
        goto L26
    L30:
        r14 = 0;
        goto L31
    L17:
        if (r3.a() != true) goto L19;
        r4 = true;
        goto L20
    L63:
        r12 = this.b;
        if (r12 != null) goto L66;
        return;
    L5:
        if (r0.Md() != 32) goto L7;
        r1 = true;
        goto L9
    }
}
