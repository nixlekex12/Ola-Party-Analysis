package com.yy.hiyo.channel.component.spaceroomprofile;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.squareup.wire.AndroidMessage;
import com.yy.appbase.envsetting.uriprovider.UriProvider;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.h0;
import com.yy.appbase.unifyconfig.config.s8;
import com.yy.base.memoryrecycle.views.YYProgressBar;
import com.yy.base.memoryrecycle.views.YYRelativeLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.base.bean.e1;
import com.yy.hiyo.channel.databinding.s5;
import com.yy.webservice.WebEnvSettings;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.money.api.theme3d.ListAllRoomLvCfgReq;
import net.ihago.money.api.theme3d.ListAllRoomLvCfgRes;
import net.ihago.money.api.theme3d.RoomLvMeta;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class SpaceRoomProfileLevelView extends YYRelativeLayout {

    @NotNull
    public static final a f = null;

    @NotNull
    private final s5 a;

    @Nullable
    private String b;

    @Nullable
    private e1 c;

    @NotNull
    private List<RoomLvMeta> d;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b extends com.yy.hiyo.proto.callback.k<ListAllRoomLvCfgRes> {
        final /* synthetic */ SpaceRoomProfileLevelView g;
        final /* synthetic */ boolean h;

        b(SpaceRoomProfileLevelView r1, boolean r2) {
            this.g = r1;
            this.h = r2;
            super("SpaceRoomProfileLevelView");
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((ListAllRoomLvCfgRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@NotNull String r3, int r4) {
            Intrinsics.checkNotNullParameter(r3, "reason");
            super.u(r3, r4);
            com.yy.base.logger.m.d("SpaceRoomProfileLevelView", "refreshRoomLevelConfigs onError code: " + r4 + ", reason: " + r3, new Object[0]);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((ListAllRoomLvCfgRes) r1, r2, r4);
        }

        public void x(@NotNull ListAllRoomLvCfgRes r3, long r4, @NotNull String r6) {
            Intrinsics.checkNotNullParameter(r3, CrashHianalyticsData.MESSAGE);
            Intrinsics.checkNotNullParameter(r6, RemoteMessageConst.MessageBody.MSG);
            super.w(r3, r4, r6);
            com.yy.base.logger.m.l("SpaceRoomProfileLevelView", "refreshRoomLevelConfigs onResponse code: " + r4 + ", msg: " + r6 + ", res: " + com.yy.base.utils.json.a.o(r3), new Object[0]);
            if (com.yy.hiyo.proto.r.u(r4) == false) goto L6;
            SpaceRoomProfileLevelView r5 = this.g;
            List<RoomLvMeta> r7 = r3.info;
            Intrinsics.checkNotNullExpressionValue(r7, "message.info");
            SpaceRoomProfileLevelView.U(r5, r7);
            SpaceRoomProfileLevelView.V(this.g, this.h);
            return;
        }
    }

    static {
        f = new a(null);
    }

    public SpaceRoomProfileLevelView(@Nullable Context r4, @Nullable AttributeSet r5) {
        super(r4, r5);
        Context r6 = getContext();
        Intrinsics.checkNotNullExpressionValue(r6, "context");
        LayoutInflater r1 = LayoutInflater.from(r6);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r1, "from(context)");     // Catch: Exception -> L5
        s5 r7 = s5.c(r1, this, true);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r7, "bindingInflate(this, Vie…ileLevelBinding::inflate)");
        this.a = r7;
        this.d = kotlin.collections.r.m();
        r7.i.setOnClickListener(new z(this));
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r6, e);
        LayoutInflater r8 = LayoutInflater.from(r6);
        Intrinsics.checkNotNullExpressionValue(r8, "from(context)");
        r7 = s5.c(r8, this, true);
        goto L7
    }

    public SpaceRoomProfileLevelView(@Nullable Context r3, @Nullable AttributeSet r4, int r5) {
        super(r3, r4, r5);
        Context r6 = getContext();
        Intrinsics.checkNotNullExpressionValue(r6, "context");
        LayoutInflater r7 = LayoutInflater.from(r6);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r7, "from(context)");     // Catch: Exception -> L5
        s5 r8 = s5.c(r7, this, true);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r8, "bindingInflate(this, Vie…ileLevelBinding::inflate)");
        this.a = r8;
        this.d = kotlin.collections.r.m();
        r8.i.setOnClickListener(new z(this));
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r6, e);
        LayoutInflater r9 = LayoutInflater.from(r6);
        Intrinsics.checkNotNullExpressionValue(r9, "from(context)");
        r8 = s5.c(r9, this, true);
        goto L7
    }

    public static /* synthetic */ void S(SpaceRoomProfileLevelView r0, View r1) {
        T(r0, r1);
    }

    private static final void T(SpaceRoomProfileLevelView r2, View r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        WebEnvSettings r4 = new WebEnvSettings();
        r4.url = UriProvider.g1();
        r4.disablePullRefresh = true;
        com.yy.appbase.service.c0 r0 = ServiceManagerProxy.d();
        if (r0 == null) goto L7;
        h0 r1 = (h0) r0.U(h0.class);
        if (r1 == null) goto L7;
        r1.loadUrl(r4);
    L7:
        String r5 = r2.b;
        if (r5 == null) goto L11;
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("60131091").p("function_id", "space_description_click").p("grade_source", "1").p("gid", r5));
        return;
    }

    public static final /* synthetic */ void U(SpaceRoomProfileLevelView r0, List r1) {
        r0.d = r1;
    }

    public static final /* synthetic */ void V(SpaceRoomProfileLevelView r0, boolean r1) {
        r0.setUnlockData(r1);
    }

    private final void X(boolean r4) {
        ListAllRoomLvCfgReq r0 = new ListAllRoomLvCfgReq.Builder().build();
        com.yy.hiyo.proto.r.o().M(r0, new b(this, r4));
    }

    private final void Y() {
        this.a.j.setVisibility(8);
        ViewGroup.LayoutParams r0 = this.a.g.getLayoutParams();
        r0.height = w0.d(80.0f);
        this.a.g.setLayoutParams(r0);
    }

    private final void setUnlockData(boolean r7) {
        if (this.d.isEmpty() == true) goto L30;
        e1 r0 = this.c;
        if (r0 == null) goto L30;
        if (r7 == false) goto L30;
        if (r0 == null) goto L37;
        Iterator<T> r8 = this.d.iterator();
    L11:
        if (r8.hasNext() == false) goto L24;
        Object r1 = r8.next();
        RoomLvMeta r3 = (RoomLvMeta) r1;
        Integer r4 = r3.lv;
        Intrinsics.checkNotNullExpressionValue(r4, "roomLvMeta.lv");
        if (r4.intValue() > r0.b()) goto L15;
    L21:
        boolean r5 = false;
    L22:
        if (r5 == false) goto L11;
    L25:
        RoomLvMeta r2 = (RoomLvMeta) r1;
        if (r2 != null) goto L28;
        Y();
        return;
    L28:
        this.a.j.setVisibility(0);
        this.a.j.S(r2);
        ViewGroup.LayoutParams r9 = this.a.g.getLayoutParams();
        r9.height = -2;
        this.a.g.setLayoutParams(r9);
        return;
    L15:
        if (r3.capacity.__isDefaultInstance() == true) goto L17;
    L20:
        r5 = true;
        goto L22
    L17:
        if (r3.unlock_theme.__isDefaultInstance() == false) goto L20;
        if (r3.rec_plus.__isDefaultInstance() == true) goto L21;
    L24:
        r1 = null;
        goto L25
    L37:
        return;
    L30:
        Y();
    }

    public final void W(boolean r11, @NotNull e1 r12) {
        Intrinsics.checkNotNullParameter(r12, "levelInfo");
        if (r11 == true) goto L5;
        Y();     // Catch: Exception -> L35
    L6:
        this.c = r12;     // Catch: Exception -> L35
        List<Integer[]> r1 = s8.b.d();     // Catch: Exception -> L35
        if (r12.b() < r1.get(0)[0].intValue()) goto L13;
        if (r12.b() > r1.get(0)[1].intValue()) goto L13;
        this.a.c.getBackground().setLevel(0);     // Catch: Exception -> L35
        this.a.g.getBackground().setLevel(0);     // Catch: Exception -> L35
        this.a.b.getBackground().setLevel(0);     // Catch: Exception -> L35
        YYProgressBar r2 = this.a.h;     // Catch: Exception -> L35
        Drawable r3 = x0.e(R.drawable.bg_space_level_progress_1);     // Catch: Exception -> L35
    L11:
        r2.setProgressDrawable(r3);     // Catch: Exception -> L35
        this.a.f.setText("Lv." + r12.b());     // Catch: Exception -> L35
        YYTextView r4 = this.a.d;     // Catch: Exception -> L35
        if (r12.d() == false) goto L28;
        StringBuilder r5 = new StringBuilder();     // Catch: Exception -> L35
        r5.append(x0.k(R.string.text_space_room_profile_level_points_format));     // Catch: Exception -> L35
        r5.append(": ");     // Catch: Exception -> L35
        String r6 = String.format("%,d", Arrays.copyOf(new Object[]{Long.valueOf(r12.a())}, 1));     // Catch: Exception -> L35
        Intrinsics.checkNotNullExpressionValue(r6, "format(this, *args)");     // Catch: Exception -> L35
        r5.append(r6);     // Catch: Exception -> L35
    L29:
        r4.setText(r5.toString());     // Catch: Exception -> L35
        if (r12.c() > 0) goto L32;
        float r13 = 0.0f;
    L33:
        this.a.h.setProgress((int) (r13 * 100));     // Catch: Exception -> L35
        setUnlockData(r11);     // Catch: Exception -> L35
        return;
    L32:
        r13 = r12.a() / r12.c();     // Catch: Exception -> L35
        goto L33
    L28:
        r5 = new StringBuilder();     // Catch: Exception -> L35
        r5.append(x0.k(R.string.text_space_room_profile_level_points_format));     // Catch: Exception -> L35
        r5.append(": ");     // Catch: Exception -> L35
        String r7 = String.format("%,d", Arrays.copyOf(new Object[]{Long.valueOf(r12.a())}, 1));     // Catch: Exception -> L35
        Intrinsics.checkNotNullExpressionValue(r7, "format(this, *args)");     // Catch: Exception -> L35
        r5.append(r7);     // Catch: Exception -> L35
        r5.append('/');     // Catch: Exception -> L35
        String r8 = String.format("%,d", Arrays.copyOf(new Object[]{Long.valueOf(r12.c())}, 1));     // Catch: Exception -> L35
        Intrinsics.checkNotNullExpressionValue(r8, "format(this, *args)");     // Catch: Exception -> L35
        r5.append(r8);     // Catch: Exception -> L35
    L13:
        if (r12.b() < r1.get(1)[0].intValue()) goto L18;
        if (r12.b() > r1.get(1)[1].intValue()) goto L18;
        this.a.c.getBackground().setLevel(1);     // Catch: Exception -> L35
        this.a.g.getBackground().setLevel(1);     // Catch: Exception -> L35
        this.a.b.getBackground().setLevel(1);     // Catch: Exception -> L35
        r2 = this.a.h;     // Catch: Exception -> L35
        r3 = x0.e(R.drawable.bg_space_level_progress_2);     // Catch: Exception -> L35
    L18:
        if (r12.b() >= r1.get(2)[0].intValue()) goto L20;
    L22:
        this.a.c.getBackground().setLevel(3);     // Catch: Exception -> L35
        this.a.g.getBackground().setLevel(3);     // Catch: Exception -> L35
        this.a.b.getBackground().setLevel(3);     // Catch: Exception -> L35
        r2 = this.a.h;     // Catch: Exception -> L35
        r3 = x0.e(R.drawable.bg_space_level_progress_4);     // Catch: Exception -> L35
        goto L11
    L20:
        if (r12.b() > r1.get(2)[1].intValue()) goto L22;
        this.a.c.getBackground().setLevel(2);     // Catch: Exception -> L35
        this.a.g.getBackground().setLevel(2);     // Catch: Exception -> L35
        this.a.b.getBackground().setLevel(2);     // Catch: Exception -> L35
        r2 = this.a.h;     // Catch: Exception -> L35
        r3 = x0.e(R.drawable.bg_space_level_progress_3);     // Catch: Exception -> L35
        goto L11
    L5:
        X(r11);     // Catch: Exception -> L35
    L35:
        e = move-exception;
        com.yy.base.logger.m.d("SpaceRoomProfileLevelView", "refresh error: " + Log.getStackTraceString(e), new Object[0]);
    }

    @Nullable
    public final e1 getCurRoomLvDetail() {
        return this.c;
    }

    @Nullable
    public final String getPluginId() {
        return this.b;
    }

    @Override // com.yy.base.memoryrecycle.views.YYRelativeLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void setCurRoomLvDetail(@Nullable e1 r1) {
        this.c = r1;
    }

    public final void setPluginId(@Nullable String r1) {
        this.b = r1;
    }
}
