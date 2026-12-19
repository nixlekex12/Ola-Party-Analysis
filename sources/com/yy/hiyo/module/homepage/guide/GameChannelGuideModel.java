package com.yy.hiyo.module.homepage.guide;

import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.yy.appbase.common.c;
import com.yy.hiyo.proto.l;
import com.yy.hiyo.proto.p0;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.omega.api.gamelead.GetGameConfigReq;
import net.ihago.omega.api.gamelead.SendOfficialIMReq;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class GameChannelGuideModel {

    @NotNull
    private static final a e = null;

    @NotNull
    private List<String> a;
    private int b;
    private int c;

    @NotNull
    private final net.ihago.omega.api.gamelead.a d;

    private static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        e = new a(null);
    }

    public GameChannelGuideModel() {
        this.a = new ArrayList();
        this.b = 3;
        this.c = 4;
        p0.a r0 = p0.a;
        Object r1 = net.ihago.omega.api.gamelead.a.class.newInstance();
        Intrinsics.checkNotNullExpressionValue(r1, "T::class.java.newInstance()");
        this.d = (net.ihago.omega.api.gamelead.a) ((l) r1);
    }

    public final int a() {
        return this.c;
    }

    @NotNull
    public final List<String> b() {
        return this.a;
    }

    public final int c() {
        return this.b;
    }

    public final void d() {
        GetGameConfigReq r0 = new GetGameConfigReq.Builder().build();
        net.ihago.omega.api.gamelead.a r1 = this.d;
        Intrinsics.checkNotNullExpressionValue(r0, HiAnalyticsConstant.Direction.REQUEST);
        r1.a(r0).a().a(new GameChannelGuideModel$getGameConfig$1(this)).a(GameChannelGuideModel$getGameConfig$2.INSTANCE);
    }

    public final void e(@NotNull String r3, @NotNull final c r4) {
        Intrinsics.checkNotNullParameter(r3, "gameId");
        Intrinsics.checkNotNullParameter(r4, "callback");
        SendOfficialIMReq r5 = new SendOfficialIMReq.Builder().game_id(r3).build();
        net.ihago.omega.api.gamelead.a r0 = this.d;
        Intrinsics.checkNotNullExpressionValue(r5, HiAnalyticsConstant.Direction.REQUEST);
        r0.b(r5).a().a(new GameChannelGuideModel$sendOfficialImMsg$1(r4)).a(GameChannelGuideModel$sendOfficialImMsg$2.INSTANCE);
    }

    public final void f(int r1) {
        this.c = r1;
    }

    public final void g(int r1) {
        this.b = r1;
    }
}
