package com.yy.hiyo.relation.findfriend.v2.ui.viewholder;

import android.os.Bundle;
import android.os.Message;
import android.view.View;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.framework.core.v;
import com.yy.hiyo.bbs.base.bean.e0;
import com.yy.hiyo.user.base.profilesource.ProfileReportBean;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public class a<DATA extends e0> extends BaseItemBinder.ViewHolder<DATA> {
    public a(@NotNull View r2) {
        Intrinsics.checkNotNullParameter(r2, "itemView");
        super(r2);
    }

    protected final void s(long r4) {
        Message r0 = Message.obtain();
        r0.what = com.yy.framework.core.d.IM_ROOM_SHOW;
        Bundle r1 = new Bundle();
        r1.putLong("target_uid", r4);
        r1.putInt("im_page_source", 2);
        r1.putInt("im_panel_type", 1);
        r1.putInt("im_bottom_game_tab_index", 1);
        r0.setData(r1);
        v.r().n(r0);
    }

    protected final void t(long r3) {
        ProfileReportBean r0 = new ProfileReportBean();
        r0.setUid(Long.valueOf(r3));
        r0.setShowSource(Integer.valueOf(ProfileReportBean.ShowSource.x()));
        r0.setSource(3);
        v.r().d(com.yy.hiyo.user.base.e.z, -1, -1, r0);
    }
}
