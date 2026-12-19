package com.yy.hiyo.channel.component.wish.data;

import biz.UserInfo;
import com.yy.base.event.kvo.KvoFieldAnnotation;
import com.yy.base.event.kvo.e;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.money.api.reward.Reward;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class WishItemInfo extends e {

    @NotNull
    public static final a Companion = null;

    @KvoFieldAnnotation(name = "kvo_wish_current")
    private long current;
    private final boolean finished;
    private final long id;
    private final int propId;

    @NotNull
    private final Reward reward;

    @KvoFieldAnnotation(name = "kvo_wish_target")
    private long target;
    private long thanksId;

    @Nullable
    private UserInfo user;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        Companion = new a(null);
    }

    public WishItemInfo(long r2, @NotNull Reward r4, boolean r5) {
        Intrinsics.checkNotNullParameter(r4, "reward");
        this.id = r2;
        this.reward = r4;
        this.finished = r5;
        Integer r3 = r4.reward_id;
        Intrinsics.checkNotNullExpressionValue(r3, "reward.reward_id");
        this.propId = r3.intValue();
        this.thanksId = -1;
    }

    public /* synthetic */ WishItemInfo(long r1, Reward r3, boolean r4, int r5, DefaultConstructorMarker r6) {
        if ((r5 & 1) == 0) goto L5;
        r1 = 0;
    L5:
        this(r1, r3, r4);
    }

    public final long getCurrent() {
        return this.current;
    }

    public final boolean getFinished() {
        return this.finished;
    }

    public final long getId() {
        return this.id;
    }

    public final int getPropId() {
        return this.propId;
    }

    @NotNull
    public final Reward getReward() {
        return this.reward;
    }

    public final long getTarget() {
        return this.target;
    }

    public final long getThanksId() {
        return this.thanksId;
    }

    @Nullable
    public final UserInfo getUser() {
        return this.user;
    }

    public final void setCurrent(long r1) {
        setValue("kvo_wish_current", Long.valueOf(r1));
    }

    public final void setTarget(long r1) {
        setValue("kvo_wish_target", Long.valueOf(r1));
    }

    public final void setThanksId(long r1) {
        this.thanksId = r1;
    }

    public final void setUser(@Nullable UserInfo r1) {
        this.user = r1;
    }

    @NotNull
    public String toString() {
        return "{propId " + this.propId + ", current " + this.current + " target " + this.target + " id " + this.id + " finished " + this.finished + '}';
    }
}
