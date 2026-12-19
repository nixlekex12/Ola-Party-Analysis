package com.yy.hiyo.linkmic.business.options;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.c0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import net.ihago.channel.srv.mgr.JoinMicType;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
final class LinkMicOptionsViewModel$isModeChanged$2 extends Lambda implements Function0<LiveData<Boolean>> {
    final /* synthetic */ LinkMicOptionsViewModel this$0;

    LinkMicOptionsViewModel$isModeChanged$2(LinkMicOptionsViewModel r1) {
        this.this$0 = r1;
        super(0);
    }

    public static /* synthetic */ Boolean a(com.yy.hiyo.linkmic.data.entity.b r0) {
        return invoke$lambda$0(r0);
    }

    private static final Boolean invoke$lambda$0(com.yy.hiyo.linkmic.data.entity.b r2) {
        boolean r0 = false;
        if (r2 == null) goto L8;
        if (r2.a() != JoinMicType.JAT_VIDEO.getValue()) goto L8;
        r0 = true;
    L8:
        return Boolean.valueOf(r0);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function0
    @NotNull
    public final LiveData<Boolean> invoke() {
        return c0.a(this.this$0.getMvpContext().h().f(), new r());
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ LiveData<Boolean> invoke() {
        return invoke();
    }
}
