package com.yy.hiyo.bbs.bussiness.publish.hottag;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.RadioButton;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.hiyo.bbs.base.bean.TagBean;
import java.util.List;
import kotlin.collections.r;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class a extends BaseItemBinder.a<TagBean> {

    @NotNull
    public static final C1114a d = null;

    @NotNull
    private YYTextView b;

    @NotNull
    private RadioButton c;

    /* JADX INFO: renamed from: com.yy.hiyo.bbs.bussiness.publish.hottag.a$a, reason: collision with other inner class name */
    public static final class C1114a {
        private C1114a() {
        }

        public /* synthetic */ C1114a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        d = new C1114a(null);
    }

    public a(@NotNull View r3) {
        Intrinsics.checkNotNullParameter(r3, "itemView");
        super(r3);
        View r0 = r3.findViewById(R.id.mPublishHotTagTv);
        Intrinsics.checkNotNullExpressionValue(r0, "itemView.findViewById(R.id.mPublishHotTagTv)");
        this.b = (YYTextView) r0;
        View r4 = r3.findViewById(R.id.mPublishHotTagTb);
        Intrinsics.checkNotNullExpressionValue(r4, "itemView.findViewById(R.id.mPublishHotTagTb)");
        this.c = (RadioButton) r4;
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void onPartialUpdate(Object r1, List r2) {
        v((TagBean) r1, r2);
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        w((TagBean) r1);
    }

    public void v(@Nullable TagBean r1, @Nullable List<Object> r2) {
        if (r2 != null) goto L4;
        return;
    L4:
        if (r2.isEmpty() == true) goto L9;
        Object r3 = r.t0(r2);
        Intrinsics.f(r3, "null cannot be cast to non-null type kotlin.Boolean");
        x(((Boolean) r3).booleanValue());
        return;
    }

    public void w(@NotNull TagBean r6) {
        Intrinsics.checkNotNullParameter(r6, RemoteMessageConst.DATA);
        super.setData(r6);
        this.b.setText(String.valueOf(r6.getMText()));
        RadioButton r0 = this.c;
        if (r0.getVisibility() == 0) goto L5;
        r0.setVisibility(0);
    L5:
        Drawable r1 = x0.e(R.drawable.bbs_publish_tag_icon);
        r1.setBounds(0, 0, w0.d(12.0f), w0.d(12.0f));
        if (r6.getMHot() == false) goto L8;
        Drawable r7 = x0.e(R.drawable.bbs_publish_hot_icon);
        r7.setBounds(0, 0, w0.d(23.0f), w0.d(12.0f));
    L9:
        this.b.setCompoundDrawables(r1, null, r7, null);
        return;
    L8:
        r7 = null;
        goto L9
    }

    public final void x(boolean r2) {
        this.c.setChecked(r2);
    }
}
