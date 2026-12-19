package com.yy.hiyo.gamelist.home.adapter.module.rubygame;

import android.view.ViewGroup;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.squareup.wire.AndroidMessage;
import com.yy.base.logger.m;
import com.yy.hiyo.gamelist.home.adapter.module.ModuleContainer;
import com.yy.hiyo.proto.callback.k;
import com.yy.hiyo.proto.r;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.rec.srv.home.GetRedGemStoneHorseRacesReq;
import net.ihago.rec.srv.home.GetRedGemStoneHorseRacesRes;
import net.ihago.rec.srv.home.RedGemStoneGettingInfo;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class b extends com.yy.hiyo.gamelist.home.adapter.item.a<com.yy.hiyo.gamelist.home.adapter.module.rubygame.a> {

    @NotNull
    private static final a b = null;
    private boolean a;

    private static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    /* JADX INFO: renamed from: com.yy.hiyo.gamelist.home.adapter.module.rubygame.b$b, reason: collision with other inner class name */
    public static final class C1905b extends k<GetRedGemStoneHorseRacesRes> {
        final /* synthetic */ b g;
        final /* synthetic */ Function1<GetRedGemStoneHorseRacesRes, Unit> h;

        /* JADX WARN: Multi-variable type inference failed */
        C1905b(b r1, Function1<? super GetRedGemStoneHorseRacesRes, Unit> r2) {
            this.g = r1;
            this.h = r2;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((GetRedGemStoneHorseRacesRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r1, int r2) {
            super.u(r1, r2);
            this.g.j(false);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((GetRedGemStoneHorseRacesRes) r1, r2, r4);
        }

        public void x(@NotNull GetRedGemStoneHorseRacesRes r3, long r4, @Nullable String r6) {
            Intrinsics.checkNotNullParameter(r3, CrashHianalyticsData.MESSAGE);
            super.w(r3, r4, r6);
            this.g.j(false);
            StringBuilder r7 = new StringBuilder();
            r7.append("GetRedGemStoneHorseRaces rsp:");
            r7.append(r4);
            r7.append(", size=");
            List<RedGemStoneGettingInfo> r5 = r3.horseRaceInfos;
            if (r5 == null) goto L5;
            Integer r8 = Integer.valueOf(r5.size());
        L6:
            r7.append(r8);
            m.b("RubyGameModulePresenter", r7.toString(), new Object[0]);
            Function1<GetRedGemStoneHorseRacesRes, Unit> r9 = this.h;
            if (r9 == null) goto L10;
            r9.invoke(r3);
            return;
        L10:
            return;
        L5:
            r8 = null;
            goto L6
        }
    }

    static {
        b = new a(null);
    }

    public b() {
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.a
    public /* bridge */ /* synthetic */ com.yy.hiyo.gamelist.home.adapter.item.b g(ViewGroup r1, int r2) {
        return i(r1, r2);
    }

    public final void h(@Nullable Function1<? super GetRedGemStoneHorseRacesRes, Unit> r4) {
        if (this.a == false) goto L5;
        return;
    L5:
        this.a = true;
        GetRedGemStoneHorseRacesReq r0 = new GetRedGemStoneHorseRacesReq.Builder().limit(10L).build();
        r.o().H(r0, new C1905b(this, r4));
    }

    @NotNull
    public com.yy.hiyo.gamelist.home.adapter.module.rubygame.a i(@NotNull ViewGroup r2, int r3) {
        Intrinsics.checkNotNullParameter(r2, "parent");
        return new com.yy.hiyo.gamelist.home.adapter.module.rubygame.a(this, new ModuleContainer(r2.getContext()));
    }

    public final void j(boolean r1) {
        this.a = r1;
    }
}
