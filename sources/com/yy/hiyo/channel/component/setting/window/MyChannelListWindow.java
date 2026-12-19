package com.yy.hiyo.channel.component.setting.window;

import android.content.Context;
import android.graphics.Color;
import android.view.View;
import android.widget.LinearLayout;
import com.live.party.R;
import com.yy.appbase.ui.widget.bar.SimpleTitleBar;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.DefaultWindow;
import com.yy.framework.core.ui.g0;
import com.yy.hiyo.bbs.base.bean.TagBean;
import com.yy.hiyo.channel.component.setting.page.o1;
import com.yy.hiyo.mvp.base.PageMvpContext;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class MyChannelListWindow extends DefaultWindow implements com.yy.appbase.room.b {

    @NotNull
    private final o1 a;

    @Nullable
    private a b;

    @Nullable
    private LinearLayout c;

    @NotNull
    private ArrayList<String> d;

    @Nullable
    private TagBean f;

    public interface a {
        void L0();

        void pg(@Nullable ArrayList<String> r1);
    }

    public MyChannelListWindow(@NotNull Context r2, @NotNull g0 r3, @NotNull ArrayList<String> r4, @Nullable TagBean r5) {
        Intrinsics.checkNotNullParameter(r2, "context");
        Intrinsics.checkNotNullParameter(r3, "uiCallback");
        Intrinsics.checkNotNullParameter(r4, "channelIdList");
        super(r2, r3, "MyChannelListWindow");
        new ArrayList();
        this.f = r5;
        this.d = r4;
        setBackgroundColor(x0.b(R.color.white));
        YYLinearLayout r6 = new YYLinearLayout(r2);
        this.c = r6;
        r6.setOrientation(1);
        LinearLayout.LayoutParams r7 = new LinearLayout.LayoutParams(-1, -1);
        LinearLayout r8 = this.c;
        if (r8 == null) goto L6;
        r8.setLayoutParams(r7);
    L6:
        xc();
        o1 r9 = new o1(r2, this.d, this.f);
        this.a = r9;
        LinearLayout r10 = this.c;
        if (r10 == null) goto L9;
        r10.addView(r9);
    L9:
        getBaseLayer().addView(this.c);
        r9.mc(PageMvpContext.k.c(this));
    }

    private static final void Ac(MyChannelListWindow r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        a r2 = r0.b;
        if (r2 == null) goto L6;
        r2.L0();
        return;
    }

    private static final void Bc(MyChannelListWindow r3, View r4) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        StringBuilder r5 = new StringBuilder();
        Iterator<T> r0 = r3.d.iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        r5.append((String) r0.next());
        r5.append("#");
        goto L4
    L6:
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20036879").p("function_id", "synchro_pg_synchro_sure_click").p("synchro_roomid", r5.toString()));
        a r6 = r3.b;
        if (r6 == null) goto L11;
        r6.pg(r3.a.getChannelIdList());
        return;
    }

    public static /* synthetic */ void uc(MyChannelListWindow r0, View r1) {
        Ac(r0, r1);
    }

    public static /* synthetic */ void wc(MyChannelListWindow r0, View r1) {
        Bc(r0, r1);
    }

    private final void xc() {
        SimpleTitleBar r0 = new SimpleTitleBar(getContext());
        r0.setLayoutParams(new LinearLayout.LayoutParams(-1, w0.d(48.0f)));
        r0.C3(R.drawable.icon_nav_back, new q(this));
        r0.setBottomLineVisibility(true);
        r0.setRightBtnColor(Color.parseColor("#ffc102"));
        r0.setRightBtnPadding(w0.d(15.0f));
        r0.H3(x0.k(R.string.date_picker_confirm), new r(this));
        r0.setLeftTitle(x0.k(R.string.title_channel_choose));
        LinearLayout r1 = this.c;
        if (r1 == null) goto L6;
        r1.addView(r0);
        return;
    }

    @Override // com.yy.appbase.room.b
    public /* synthetic */ boolean s7() {
        return com.yy.appbase.room.a.a(this);
    }

    public final void setUiCallback(@Nullable a r2) {
        this.b = r2;
        this.a.setUiCallback(r2);
    }
}
