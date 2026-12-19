package com.yy.im.module.room.post;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.data.ImMessageDBBean;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.base.logger.m;
import com.yy.hiyo.bbs.base.bean.postinfo.BasePostInfo;
import com.yy.im.module.room.utils.NoSocialGuideHandler;
import java.util.Iterator;
import java.util.List;
import kotlin.LazyThreadSafetyMode;
import kotlin.Unit;
import kotlin.j;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.k;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class NoSocialGuideAndNewPostComponent {

    @NotNull
    private final String a;

    @NotNull
    private final NoSocialGuideHandler b;

    @NotNull
    private final j c;

    @Nullable
    private com.yy.im.module.room.refactor.callback.c d;

    public static final class a implements NoSocialGuideHandler.b {
        final /* synthetic */ NoSocialGuideAndNewPostComponent a;

        a(NoSocialGuideAndNewPostComponent r1) {
            this.a = r1;
        }

        @Override // com.yy.im.module.room.utils.NoSocialGuideHandler.b
        public void a(long r2) {
            com.yy.im.module.room.refactor.callback.c r0 = NoSocialGuideAndNewPostComponent.c(this.a);
            if (r0 == null) goto L6;
            r0.q3(r2);
            return;
        }

        @Override // com.yy.im.module.room.utils.NoSocialGuideHandler.b
        public void b(@NotNull String r2, long r3, @NotNull String r5) {
            Intrinsics.checkNotNullParameter(r2, "gameId");
            Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.Notification.CONTENT);
            com.yy.im.module.room.refactor.callback.c r0 = NoSocialGuideAndNewPostComponent.c(this.a);
            if (r0 == null) goto L6;
            r0.A6(r3, r2, r5);
            return;
        }

        @Override // com.yy.im.module.room.utils.NoSocialGuideHandler.b
        public void c(long r2, @NotNull String r4) {
            Intrinsics.checkNotNullParameter(r4, "emotionString");
            com.yy.im.module.room.refactor.callback.c r0 = NoSocialGuideAndNewPostComponent.c(this.a);
            if (r0 == null) goto L6;
            r0.P1(r2, r4);
            return;
        }

        @Override // com.yy.im.module.room.utils.NoSocialGuideHandler.b
        public void d(long r2, @NotNull String r4) {
            Intrinsics.checkNotNullParameter(r4, "emotionString");
            com.yy.im.module.room.refactor.callback.c r0 = NoSocialGuideAndNewPostComponent.c(this.a);
            if (r0 == null) goto L6;
            r0.qa(r2, r4);
            return;
        }

        @Override // com.yy.im.module.room.utils.NoSocialGuideHandler.b
        public boolean q1() {
            com.yy.im.module.room.refactor.callback.c r0 = NoSocialGuideAndNewPostComponent.c(this.a);
            if (r0 != null) goto L7;
            return false;
        L7:
            return r0.q1();
        }
    }

    public NoSocialGuideAndNewPostComponent() {
        this.a = "SocialAndPostComponent";
        this.b = new NoSocialGuideHandler();
        this.c = k.a(LazyThreadSafetyMode.NONE, NoSocialGuideAndNewPostComponent$postComponent$2.INSTANCE);
        i();
    }

    public static final /* synthetic */ NoSocialGuideHandler a(NoSocialGuideAndNewPostComponent r0) {
        return r0.b;
    }

    public static final /* synthetic */ BasePostItemComponent b(NoSocialGuideAndNewPostComponent r0) {
        return r0.f();
    }

    public static final /* synthetic */ com.yy.im.module.room.refactor.callback.c c(NoSocialGuideAndNewPostComponent r0) {
        return r0.d;
    }

    public static final /* synthetic */ void d(NoSocialGuideAndNewPostComponent r0, int r1, long r2, BasePostInfo r4, com.yy.im.module.room.refactor.callback.c r5) {
        r0.j(r1, r2, r4, r5);
    }

    private final BasePostItemComponent f() {
        return (BasePostItemComponent) this.c.getValue();
    }

    private final void i() {
        this.b.D(new a(this));
    }

    private final void j(int r7, long r8, BasePostInfo r10, com.yy.im.module.room.refactor.callback.c r11) {
        if (r10 != null) goto L4;
        f().b(r7, r8, r11);
        return;
    L4:
        f().k(r10, r7, r8, r11);
    }

    public final void e(int r2, @Nullable UserInfoKS r3, @Nullable UserInfoKS r4, @NotNull Function2<? super String, ? super Integer, Unit> r5) {
        Intrinsics.checkNotNullParameter(r5, "callback");
        this.b.s(r2, r3, r4, r5);
    }

    public final void g(@NotNull ImMessageDBBean r2) {
        Intrinsics.checkNotNullParameter(r2, "postMessage");
        f().i(r2);
    }

    public final void h() {
        this.b.v();
    }

    public final boolean k() {
        return this.b.w();
    }

    public final boolean l() {
        return this.b.x();
    }

    public final void m(final int r14, final int r15, @NotNull final String r16, final long r17, @NotNull final List<? extends com.yy.hiyo.im.base.data.c> r19, @NotNull final com.yy.im.module.room.refactor.callback.c r20) {
        Intrinsics.checkNotNullParameter(r16, "gameIdFromResult");
        Intrinsics.checkNotNullParameter(r19, "msgHistories");
        Intrinsics.checkNotNullParameter(r20, "messagePage");
        this.d = r20;
        Iterator<T> r0 = r19.iterator();
    L3:
        boolean r2 = true;
        if (r0.hasNext() == false) goto L24;
        Object r1 = r0.next();
        com.yy.hiyo.im.base.data.c r4 = (com.yy.hiyo.im.base.data.c) r1;
        ImMessageDBBean r5 = r4.a();
        if (r5 != null) goto L8;
    L10:
        boolean r6 = false;
    L11:
        if (r6 == true) goto L21;
        ImMessageDBBean r7 = r4.a();
        if (r7 != null) goto L15;
    L17:
        boolean r8 = false;
    L18:
        if (r8 == true) goto L21;
        boolean r9 = false;
    L22:
        if (r9 == false) goto L3;
    L26:
        if (((com.yy.hiyo.im.base.data.c) r1) != null) goto L29;
        r2 = false;
    L29:
        m.l(this.a, "has post in msg: " + r2, new Object[0]);
        if (r2 == false) goto L33;
        this.b.o(r14, r17, r16, r19, true, new NoSocialGuideAndNewPostComponent$startFlow$1(r20, this, r15, r17));
        return;
    L33:
        f().l(r15, r17, new NoSocialGuideAndNewPostComponent$startFlow$2(this, r14, r17, r16, r19, r20, r15));
        return;
    L15:
        if (r7.getMsgType() != 68) goto L17;
        r8 = true;
    L21:
        r9 = true;
        goto L22
    L8:
        if (r5.getMsgType() != 57) goto L10;
        r6 = true;
        goto L11
    L24:
        r1 = null;
        goto L26
    }
}
