package com.yy.hiyo.channel.plugins.party3d.anchoract.bean;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.money.api.busitask.BoxRewardNotify;
import net.ihago.money.api.reward.Reward;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class b {

    @NotNull
    public static final a c = null;

    @SerializedName("lv")
    private int a;

    @SerializedName("rewardList")
    @Nullable
    private List<com.yy.hiyo.channel.plugins.party3d.anchoract.bean.a> b;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final b a(@NotNull BoxRewardNotify r4) {
            Intrinsics.checkNotNullParameter(r4, "bean");
            b r0 = new b();
            Integer r1 = r4.lv;
            Intrinsics.checkNotNullExpressionValue(r1, "bean.lv");
            r0.a(r1.intValue());
            List<Reward> r5 = r4.reward;
            Intrinsics.checkNotNullExpressionValue(r5, "bean.reward");
            r0.b(c.b(r5));
            return r0;
        }
    }

    static {
        c = new a(null);
    }

    public b() {
    }

    public final void a(int r1) {
        this.a = r1;
    }

    public final void b(@Nullable List<com.yy.hiyo.channel.plugins.party3d.anchoract.bean.a> r1) {
        this.b = r1;
    }
}
