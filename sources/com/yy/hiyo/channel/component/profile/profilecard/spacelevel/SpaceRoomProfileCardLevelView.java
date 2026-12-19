package com.yy.hiyo.channel.component.profile.profilecard.spacelevel;

import android.content.Context;
import android.os.Message;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import com.duowan.hago.virtualscenelist.base.bean.VirtualSceneListItemInfo;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.squareup.wire.AndroidMessage;
import com.yy.appbase.envsetting.uriprovider.UriProvider;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.appbase.service.h0;
import com.yy.appbase.unifyconfig.config.s8;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYProgressBar;
import com.yy.base.memoryrecycle.views.YYRelativeLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.e;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.base.bean.ChannelDetailInfo;
import com.yy.hiyo.channel.base.bean.ChannelInfo;
import com.yy.hiyo.channel.base.bean.Party3dData;
import com.yy.hiyo.channel.base.bean.plugins.ChannelPluginData;
import com.yy.hiyo.channel.base.l;
import com.yy.hiyo.channel.base.service.j;
import com.yy.hiyo.channel.base.service.s1;
import com.yy.hiyo.channel.cbase.d;
import com.yy.hiyo.channel.component.profile.profilecard.base.v;
import com.yy.hiyo.channel.databinding.p5;
import com.yy.hiyo.proto.callback.k;
import com.yy.hiyo.proto.r;
import com.yy.webservice.WebEnvSettings;
import com.yy.yylite.commonbase.hiido.i;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.money.api.theme3d.GetRoomLvInfoReq;
import net.ihago.money.api.theme3d.GetRoomLvInfoRes;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class SpaceRoomProfileCardLevelView extends YYRelativeLayout {

    @NotNull
    public static final a d = null;

    @NotNull
    private final p5 a;

    @Nullable
    private v b;

    @Nullable
    private com.yy.hiyo.channel.component.profile.profilecard.spacelevel.a c;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b extends k<GetRoomLvInfoRes> {
        final /* synthetic */ SpaceRoomProfileCardLevelView g;

        b(SpaceRoomProfileCardLevelView r1) {
            this.g = r1;
            super("SpaceRoomProfileCardLevelView");
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((GetRoomLvInfoRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@NotNull String r3, int r4) {
            Intrinsics.checkNotNullParameter(r3, "reason");
            super.u(r3, r4);
            m.d("SpaceRoomProfileCardLevelView", "refresh onError code: " + r4 + ", reason: " + r3, new Object[0]);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((GetRoomLvInfoRes) r1, r2, r4);
        }

        public void x(@NotNull GetRoomLvInfoRes r6, long r7, @NotNull String r9) {
            Intrinsics.checkNotNullParameter(r6, CrashHianalyticsData.MESSAGE);
            Intrinsics.checkNotNullParameter(r9, RemoteMessageConst.MessageBody.MSG);
            super.w(r6, r7, r9);
            m.l("SpaceRoomProfileCardLevelView", "refresh onResponse code: " + r7 + ", msg: " + r9 + ", res: " + com.yy.base.utils.json.a.o(r6), new Object[0]);
            if (r.u(r7) == false) goto L31;
            this.g.setVisibility(0);
            List<Integer[]> r8 = s8.b.d();
            Integer r10 = r6.cur.meta.lv;
            Intrinsics.checkNotNullExpressionValue(r10, "message.cur.meta.lv");
            if (r10.intValue() < r8.get(0)[0].intValue()) goto L10;
            Integer r11 = r6.cur.meta.lv;
            Intrinsics.checkNotNullExpressionValue(r11, "message.cur.meta.lv");
            if (r11.intValue() > r8.get(0)[1].intValue()) goto L10;
            SpaceRoomProfileCardLevelView.W(this.g).d.getBackground().setLevel(0);
            SpaceRoomProfileCardLevelView.W(this.g).h.getBackground().setLevel(0);
            SpaceRoomProfileCardLevelView.W(this.g).c.getBackground().setLevel(0);
            YYProgressBar r12 = SpaceRoomProfileCardLevelView.W(this.g).i;
            int r13 = R.drawable.bg_space_level_progress_1;
        L9:
            r12.setProgressDrawable(x0.e(r13));
            SpaceRoomProfileCardLevelView.W(this.g).g.setText("Lv." + r6.cur.meta.lv);
            YYTextView r14 = SpaceRoomProfileCardLevelView.W(this.g).f;
            Boolean r15 = r6.is_full_finish;
            Intrinsics.checkNotNullExpressionValue(r15, "message.is_full_finish");
            if (r15.booleanValue() == false) goto L24;
            StringBuilder r16 = new StringBuilder();
            r16.append(x0.k(R.string.text_space_room_profile_level_points_format));
            r16.append(": ");
            String r17 = String.format("%,d", Arrays.copyOf(new Object[]{r6.total_score}, 1));
        L25:
            Intrinsics.checkNotNullExpressionValue(r17, "format(this, *args)");
            r16.append(r17);
            r14.setText(r16.toString());
            Long r18 = r6.score_target;
            Intrinsics.checkNotNullExpressionValue(r18, "message.score_target");
            if (r18.longValue() > 0) goto L28;
            float r19 = 0.0f;
        L29:
            SpaceRoomProfileCardLevelView.W(this.g).i.setProgress((int) (r19 * 100));
            return;
        L28:
            float r20 = r6.total_score.longValue();
            Long r21 = r6.score_target;
            Intrinsics.checkNotNullExpressionValue(r21, "message.score_target");
            r19 = r20 / r21.floatValue();
            goto L29
        L24:
            r16 = new StringBuilder();
            r16.append(x0.k(R.string.text_space_room_profile_level_points_format));
            r16.append(": ");
            String r22 = String.format("%,d", Arrays.copyOf(new Object[]{r6.total_score}, 1));
            Intrinsics.checkNotNullExpressionValue(r22, "format(this, *args)");
            r16.append(r22);
            r16.append('/');
            r17 = String.format("%,d", Arrays.copyOf(new Object[]{r6.score_target}, 1));
        L10:
            Integer r23 = r6.cur.meta.lv;
            Intrinsics.checkNotNullExpressionValue(r23, "message.cur.meta.lv");
            if (r23.intValue() < r8.get(1)[0].intValue()) goto L15;
            Integer r24 = r6.cur.meta.lv;
            Intrinsics.checkNotNullExpressionValue(r24, "message.cur.meta.lv");
            if (r24.intValue() > r8.get(1)[1].intValue()) goto L15;
            SpaceRoomProfileCardLevelView.W(this.g).d.getBackground().setLevel(1);
            SpaceRoomProfileCardLevelView.W(this.g).h.getBackground().setLevel(1);
            SpaceRoomProfileCardLevelView.W(this.g).c.getBackground().setLevel(1);
            r12 = SpaceRoomProfileCardLevelView.W(this.g).i;
            r13 = R.drawable.bg_space_level_progress_2;
        L15:
            Integer r25 = r6.cur.meta.lv;
            Intrinsics.checkNotNullExpressionValue(r25, "message.cur.meta.lv");
            if (r25.intValue() < r8.get(2)[0].intValue()) goto L20;
            Integer r26 = r6.cur.meta.lv;
            Intrinsics.checkNotNullExpressionValue(r26, "message.cur.meta.lv");
            if (r26.intValue() > r8.get(2)[1].intValue()) goto L20;
            SpaceRoomProfileCardLevelView.W(this.g).d.getBackground().setLevel(2);
            SpaceRoomProfileCardLevelView.W(this.g).h.getBackground().setLevel(2);
            SpaceRoomProfileCardLevelView.W(this.g).c.getBackground().setLevel(2);
            r12 = SpaceRoomProfileCardLevelView.W(this.g).i;
            r13 = R.drawable.bg_space_level_progress_3;
        L20:
            SpaceRoomProfileCardLevelView.W(this.g).d.getBackground().setLevel(3);
            SpaceRoomProfileCardLevelView.W(this.g).h.getBackground().setLevel(3);
            SpaceRoomProfileCardLevelView.W(this.g).c.getBackground().setLevel(3);
            r12 = SpaceRoomProfileCardLevelView.W(this.g).i;
            r13 = R.drawable.bg_space_level_progress_4;
            goto L9
        }
    }

    static {
        d = new a(null);
    }

    public SpaceRoomProfileCardLevelView(@Nullable Context r4, @Nullable AttributeSet r5) {
        super(r4, r5);
        Context r6 = getContext();
        Intrinsics.checkNotNullExpressionValue(r6, "context");
        LayoutInflater r1 = LayoutInflater.from(r6);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r1, "from(context)");     // Catch: Exception -> L5
        p5 r7 = p5.c(r1, this, true);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r7, "bindingInflate(this, Vie…ardLevelBinding::inflate)");
        this.a = r7;
        r7.j.setOnClickListener(new com.yy.hiyo.channel.component.profile.profilecard.spacelevel.b(this));
        r7.b.setOnClickListener(new c(this));
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r6, e);
        LayoutInflater r8 = LayoutInflater.from(r6);
        Intrinsics.checkNotNullExpressionValue(r8, "from(context)");
        r7 = p5.c(r8, this, true);
        goto L7
    }

    public SpaceRoomProfileCardLevelView(@Nullable Context r3, @Nullable AttributeSet r4, int r5) {
        super(r3, r4, r5);
        Context r6 = getContext();
        Intrinsics.checkNotNullExpressionValue(r6, "context");
        LayoutInflater r7 = LayoutInflater.from(r6);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r7, "from(context)");     // Catch: Exception -> L5
        p5 r8 = p5.c(r7, this, true);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r8, "bindingInflate(this, Vie…ardLevelBinding::inflate)");
        this.a = r8;
        r8.j.setOnClickListener(new com.yy.hiyo.channel.component.profile.profilecard.spacelevel.b(this));
        r8.b.setOnClickListener(new c(this));
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r6, e);
        LayoutInflater r9 = LayoutInflater.from(r6);
        Intrinsics.checkNotNullExpressionValue(r9, "from(context)");
        r8 = p5.c(r9, this, true);
        goto L7
    }

    public static /* synthetic */ void S(SpaceRoomProfileCardLevelView r0, View r1) {
        U(r0, r1);
    }

    public static /* synthetic */ void T(SpaceRoomProfileCardLevelView r0, View r1) {
        V(r0, r1);
    }

    private static final void U(SpaceRoomProfileCardLevelView r3, View r4) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        WebEnvSettings r5 = new WebEnvSettings();
        r5.url = UriProvider.h1();
        r5.disablePullRefresh = true;
        c0 r0 = ServiceManagerProxy.d();
        if (r0 == null) goto L7;
        h0 r1 = (h0) r0.U(h0.class);
        if (r1 == null) goto L7;
        r1.loadUrl(r5);
    L7:
        v r6 = r3.b;
        if (r6 == null) goto L10;
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("60131091").p("function_id", "space_description_click").p("grade_source", "2").p("gid", ((l) ServiceManagerProxy.getService(l.class)).tm(r6.c).R2().yf().getPluginId()));
    L10:
        com.yy.hiyo.channel.component.profile.profilecard.spacelevel.a r7 = r3.c;
        if (r7 == null) goto L14;
        r7.a();
        return;
    }

    private static final void V(SpaceRoomProfileCardLevelView r2, View r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        v r4 = r2.b;
        if (r4 == null) goto L8;
        Message r0 = Message.obtain();
        r0.what = d.N;
        r0.obj = Boolean.valueOf(((l) ServiceManagerProxy.getService(l.class)).tm(r4.c).t3().S1());
        com.yy.framework.core.v.r().v(r0);
        com.yy.hiyo.channel.component.profile.profilecard.spacelevel.a r5 = r2.c;
        if (r5 == null) goto L9;
        r5.a();
        return;
    L9:
        return;
    }

    public static final /* synthetic */ p5 W(SpaceRoomProfileCardLevelView r0) {
        return r0.a;
    }

    public final void X(@NotNull v r10) {
        Intrinsics.checkNotNullParameter(r10, RemoteMessageConst.DATA);
        this.b = r10;
        if (r10.d == 19) goto L6;
        setVisibility(8);
        return;
    L6:
        Long r1 = null;
        if (com.yy.appbase.account.b.n() != r10.b) goto L42;
        Ref$BooleanRef r3 = new Ref$BooleanRef();
        j r4 = ((l) ServiceManagerProxy.getService(l.class)).tm(r10.c);
        if (r4 == null) goto L15;
        com.yy.hiyo.channel.base.service.plugin.a r5 = r4.R2();
        if (r5 == null) goto L15;
        ChannelPluginData r6 = r5.yf();
        if (r6 == null) goto L15;
        String r7 = r6.getPluginId();
    L17:
        if (r7 == null) goto L30;
        Iterator<T> r8 = ((com.duowan.hago.virtualscenelist.base.d) ServiceManagerProxy.getService(com.duowan.hago.virtualscenelist.base.d.class)).qu().getListInfo().iterator();
    L20:
        if (r8.hasNext() == false) goto L24;
        Object r9 = r8.next();
        if (Intrinsics.c(((VirtualSceneListItemInfo) r9).getThemeInfo().getTheme_id(), r7) == false) goto L20;
    L25:
        VirtualSceneListItemInfo r11 = (VirtualSceneListItemInfo) r9;
        if (r11 == null) goto L28;
        boolean r12 = r11.isManager();
    L29:
        r3.element = r12;
        goto L30
    L28:
        r12 = false;
        goto L29
    L24:
        r9 = null;
    L30:
        j r13 = ((l) ServiceManagerProxy.getService(l.class)).tm(r10.c);
        if (r13 == null) goto L37;
        s1 r14 = r13.M2();
        if (r14 == null) goto L37;
        Party3dData r15 = r14.a();
        if (r15 == null) goto L37;
        boolean r16 = r15.getShowSceneUpGrade();
    L39:
        if (r3.element == false) goto L42;
        if (r16 == false) goto L42;
        this.a.b.setVisibility(0);
    L43:
        GetRoomLvInfoReq.Builder r2 = new GetRoomLvInfoReq.Builder().fix_uid(Long.valueOf(r10.b));
        ChannelDetailInfo r0 = ((l) ServiceManagerProxy.getService(l.class)).tm(r10.c).x().a1();
        if (r0 == null) goto L48;
        ChannelInfo r17 = r0.baseInfo;
        if (r17 == null) goto L48;
        r1 = Long.valueOf(r17.ownerUid);
    L48:
        long r18 = r10.b;
        if (r1 != null) goto L52;
    L54:
        r.o().M(r2.build(), new b(this));
        return;
    L52:
        if (r1.longValue() != r18) goto L54;
        r2.cid(r10.c);
    L37:
        r16 = false;
    L15:
        r7 = null;
    L42:
        this.a.b.setVisibility(8);
        goto L43
    }

    @Nullable
    public final com.yy.hiyo.channel.component.profile.profilecard.spacelevel.a getListener() {
        return this.c;
    }

    @Override // com.yy.base.memoryrecycle.views.YYRelativeLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    public final void setListener(@Nullable com.yy.hiyo.channel.component.profile.profilecard.spacelevel.a r1) {
        this.c = r1;
    }
}
