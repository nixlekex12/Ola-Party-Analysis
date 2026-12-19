package com.yy.hiyo.channel.plugins.voiceroom.plugin.common.followbubble;

import androidx.lifecycle.t;
import com.yy.appbase.data.relation.RelationInfo;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
final class g {

    @NotNull
    private final t<FollowBubble.FollowState> a;

    @NotNull
    private final com.yy.base.event.kvo.helper.a b;

    public g(@NotNull t<FollowBubble.FollowState> r2, long r3) {
        Intrinsics.checkNotNullParameter(r2, "state");
        this.a = r2;
        com.yy.base.event.kvo.helper.a r4 = new com.yy.base.event.kvo.helper.a(this);
        this.b = r4;
        com.yy.hiyo.relation.base.a r0 = (com.yy.hiyo.relation.base.a) ServiceManagerProxy.getService(com.yy.hiyo.relation.base.a.class);
        if (r0 == null) goto L8;
        RelationInfo r5 = r0.zE(r3);
        if (r5 == null) goto L9;
        r4.d(r5);
        return;
    L9:
        return;
    }

    public final void a() {
        this.b.a();
    }

    @KvoMethodAnnotation(name = "relation", sourceClass = RelationInfo.class, thread = 1)
    public final void updateFollowStatus(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, "event");
        com.yy.base.event.kvo.e r3 = r2.t();
        Intrinsics.checkNotNullExpressionValue(r3, "event.source<RelationInfo>()");
        if (((RelationInfo) r3).isFollow() == false) goto L5;
        t<FollowBubble.FollowState> r4 = this.a;
        FollowBubble.FollowState r0 = FollowBubble.FollowState.FOLLOWED;
    L6:
        r4.n(r0);
        return;
    L5:
        r4 = this.a;
        r0 = FollowBubble.FollowState.NOT_FOLLOW;
        goto L6
    }
}
