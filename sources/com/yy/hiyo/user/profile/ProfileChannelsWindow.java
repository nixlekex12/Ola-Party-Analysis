package com.yy.hiyo.user.profile;

import android.content.Context;
import android.os.Message;
import android.view.LayoutInflater;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.huawei.hms.support.api.entity.core.CommonCode;
import com.live.party.R;
import com.yy.appbase.ui.widget.bar.SimpleTitleBar;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.framework.core.ui.DefaultWindow;
import com.yy.hiyo.channel.base.EnterParam;
import com.yy.hiyo.channel.base.EntryInfo;
import com.yy.hiyo.channel.base.FirstEntType;
import com.yy.hiyo.channel.base.bean.DiscoveryChannelParams;
import com.yy.hiyo.channel.base.bean.MyJoinChannelItem;
import com.yy.hiyo.user.profile.bean.ModelData;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class ProfileChannelsWindow extends DefaultWindow {

    @Nullable
    private ModelData a;

    @Nullable
    private SimpleTitleBar b;

    @Nullable
    private YYRecyclerView c;

    @Nullable
    private me.drakeet.multitype.f d;

    @NotNull
    private final List<Object> f;
    private long g;

    public static final class a implements q0 {
        final /* synthetic */ ProfileChannelsWindow a;

        a(ProfileChannelsWindow r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.user.profile.q0
        public void a(@NotNull com.yy.hiyo.user.profile.bean.b r8) {
            Intrinsics.checkNotNullParameter(r8, "channel");
            com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023799").p("room_id", r8.a()).p("function_id", "channel_im_group_click").p("discoverd_group_source", String.valueOf(DiscoveryChannelParams.From.PROFILE_SECOND_PAGE.getIndex())));
            EnterParam r9 = EnterParam.obtain(r8.a(), 0);
            r9.forceShowHomePage = true;
            r9.entryInfo = new EntryInfo(FirstEntType.BIG_PROFILE_CARD, "4", null, 4, null);
            r9.setExtra("follow_uid", String.valueOf(ProfileChannelsWindow.xc(this.a)));
            Message r0 = Message.obtain();
            r0.what = com.yy.appbase.a.d.f;
            r0.obj = r9;
            com.yy.framework.core.v.r().v(r0);
        }
    }

    public ProfileChannelsWindow(@NotNull Context r6, @NotNull final com.yy.framework.core.ui.g0 r7) {
        Intrinsics.checkNotNullParameter(r6, "context");
        Intrinsics.checkNotNullParameter(r7, "callback");
        super(r6, r7, "ProfileChannelsWindow");
        ArrayList r0 = new ArrayList();
        this.f = r0;
        LayoutInflater.from(r6).inflate(R.layout.layout_profile_channels_page, getBaseLayer(), true);
        SimpleTitleBar r1 = (SimpleTitleBar) findViewById(R.id.stb);
        this.b = r1;
        if (r1 == null) goto L5;
        r1.setLeftTitle(com.yy.base.utils.x0.k(R.string.title_profile_joined_channel));
    L5:
        SimpleTitleBar r2 = this.b;
        if (r2 == null) goto L8;
        r2.C3(R.drawable.icon_nav_back, new u1(r7));
    L8:
        this.c = (YYRecyclerView) findViewById(R.id.rv_channels);
        me.drakeet.multitype.f r8 = new me.drakeet.multitype.f(r0);
        this.d = r8;
        s1 r3 = s1.a;
        Intrinsics.e(r8);
        r3.a(r8, new a(this));
        YYRecyclerView r9 = this.c;
        if (r9 == null) goto L12;
        r9.setLayoutManager(new LinearLayoutManager(r6, 1, false));
    L12:
        YYRecyclerView r10 = this.c;
        if (r10 == null) goto L17;
        r10.setAdapter(this.d);
        return;
    }

    private final void Bc(List<com.yy.hiyo.user.profile.bean.b> r11) {
        List<Object> r0 = new ArrayList();
        ArrayList r1 = new ArrayList();
        ArrayList r2 = new ArrayList();
        if (this.g != com.yy.appbase.account.b.n()) goto L5;
        boolean r3 = true;
    L6:
        Iterator<T> r12 = r11.iterator();
    L8:
        if (r12.hasNext() == false) goto L13;
        com.yy.hiyo.user.profile.bean.b r4 = (com.yy.hiyo.user.profile.bean.b) r12.next();
        if (r4.c().channelJoinedStateWithLocalUid == MyJoinChannelItem.ChannelJoinStateWithLocalUid.LOCAL_UID_HAS_JOIN) goto L11;
        r2.add(r4);
        goto L8
    L11:
        r1.add(r4);
        goto L8
    L13:
        if (r3 == false) goto L15;
    L17:
        r0.addAll(r1);
        if (r3 == false) goto L20;
    L22:
        r0.addAll(r2);
        Cc(r0);
        return;
    L20:
        if ((!r2.isEmpty()) == false) goto L22;
        String r5 = com.yy.base.utils.x0.k(R.string.title_profile_joined_channel);
        Intrinsics.checkNotNullExpressionValue(r5, "getString(R.string.title_profile_joined_channel)");
        r0.add(new com.yy.hiyo.user.profile.a(r5));
        goto L22
    L15:
        if ((!r1.isEmpty()) == false) goto L17;
        String r6 = com.yy.base.utils.x0.l(R.string.title_both_join_channel, new Object[]{Integer.valueOf(r1.size())});
        Intrinsics.checkNotNullExpressionValue(r6, "getString(R.string.title…channel, bothJoined.size)");
        r0.add(new com.yy.hiyo.user.profile.a(r6));
        goto L17
    L5:
        r3 = false;
        goto L6
    }

    private final void Cc(List<Object> r2) {
        this.f.clear();
        this.f.addAll(r2);
        me.drakeet.multitype.f r3 = this.d;
        if (r3 == null) goto L6;
        r3.notifyDataSetChanged();
        return;
    }

    public static /* synthetic */ void uc(com.yy.framework.core.ui.g0 r0, View r1) {
        wc(r0, r1);
    }

    private static final void wc(com.yy.framework.core.ui.g0 r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "$callback");
        if ((r0 instanceof t1) == false) goto L5;
        t1 r2 = (t1) r0;
    L6:
        if (r2 == null) goto L9;
        r2.tO();
        return;
    L9:
        return;
    L5:
        r2 = null;
        goto L6
    }

    public static final /* synthetic */ long xc(ProfileChannelsWindow r2) {
        return r2.g;
    }

    public final void Ac(@NotNull ModelData r2) {
        Intrinsics.checkNotNullParameter(r2, "model");
        this.a = r2;
        com.yy.base.event.kvo.a.a(r2, this, "onDataChange");
    }

    @KvoMethodAnnotation(name = "rawChannels", sourceClass = ModelData.class)
    public final void onDataChange(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, CommonCode.Resolution.HAS_RESOLUTION_FROM_APK);
        Object r3 = r2.n(new ArrayList());
        Intrinsics.checkNotNullExpressionValue(r3, "intent.caseNewValue(muta…istOf<ChannelItemWrap>())");
        Bc((List) r3);
    }

    @Override // com.yy.framework.core.ui.r
    public void onDetached() {
        super.onDetached();
        ModelData r0 = this.a;
        if (r0 == null) goto L6;
        Intrinsics.e(r0);
        com.yy.base.event.kvo.a.h(r0, this, "onDataChange");
        return;
    }

    public final void setUid(long r1) {
        this.g = r1;
    }
}
