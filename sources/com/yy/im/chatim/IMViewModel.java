package com.yy.im.chatim;

import android.content.Context;
import com.yy.appbase.data.relation.BlacklistInfo;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.hiyo.mvp.base.BasePresenter;
import java.util.Iterator;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public abstract class IMViewModel extends BasePresenter<IMContext> {

    @NotNull
    public static final a d = null;

    @NotNull
    private final kotlin.j a;

    @NotNull
    private final kotlin.j b;

    @NotNull
    private final kotlin.j c;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        d = new a(null);
    }

    public IMViewModel() {
        this.a = kotlin.k.b(new IMViewModel$mTargetUid$2(this));
        this.b = kotlin.k.b(new IMViewModel$mContext$2(this));
        this.c = kotlin.k.b(new IMViewModel$sessionId$2(this));
    }

    @NotNull
    public final Context Xe() {
        return (Context) this.b.getValue();
    }

    public final long Ye() {
        return ((Number) this.a.getValue()).longValue();
    }

    @NotNull
    public final String Ze() {
        Object r0 = this.c.getValue();
        Intrinsics.checkNotNullExpressionValue(r0, "<get-sessionId>(...)");
        return (String) r0;
    }

    protected final boolean af(long r8) {
        Iterator<BlacklistInfo> r0 = ((com.yy.hiyo.relation.base.a) getServiceManager().U(com.yy.hiyo.relation.base.a.class)).M().getBlacklist().iterator();
    L4:
        if (r0.hasNext() == false) goto L11;
        BlacklistInfo r1 = r0.next();
        if (r1.getUid() != r8) goto L8;
        boolean r4 = true;
    L9:
        if (r4 == false) goto L4;
    L12:
        if (r1 != null) goto L21;
        return false;
    L21:
        return true;
    L8:
        r4 = false;
        goto L9
    L11:
        r1 = null;
        goto L12
    }

    @NotNull
    public final c0 getServiceManager() {
        c0 r0 = ServiceManagerProxy.d();
        Intrinsics.f(r0, "null cannot be cast to non-null type com.yy.appbase.service.IServiceManager");
        return r0;
    }
}
