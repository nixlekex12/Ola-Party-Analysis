package com.yy.hiyo.channel.component.theme;

import android.app.Activity;
import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.WorkerThread;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import com.bumptech.glide.load.DataSource;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.callback.t;
import com.yy.appbase.service.g0;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.w0;
import com.yy.hiyo.channel.databinding.q;
import com.yy.weight.extensions.k;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.collections.j0;
import kotlin.collections.r;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$IntRef;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.l;
import net.ihago.channel.srv.mgr.Background;
import net.ihago.channel.srv.mgr.BackgroundOverlayAttr;
import net.ihago.channel.srv.mgr.BackgroundOverlayAttrType;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class ThemeAvatarView2 extends IThemeAvatarView {

    @NotNull
    private final q a;

    public static final class a implements com.yy.base.imageloader.g.f {
        final /* synthetic */ CountDownLatch a;
        final /* synthetic */ Ref$ObjectRef<Drawable> b;

        a(CountDownLatch r1, Ref$ObjectRef<Drawable> r2) {
            this.a = r1;
            this.b = r2;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public void a(@Nullable Drawable r1, boolean r2, @Nullable DataSource r3) {
            this.b.element = r1;
            this.a.countDown();
        }

        @Override // com.hiyo.hgimage.api.g
        public void onLoadFailed(@NotNull Exception r2) {
            Intrinsics.checkNotNullParameter(r2, "e");
            this.a.countDown();
        }

        @Override // com.hiyo.hgimage.api.g
        public /* bridge */ /* synthetic */ void onResourceReady(Drawable r1, boolean r2, DataSource r3) {
            a(r1, r2, r3);
        }
    }

    public static final class b implements t {
        final /* synthetic */ Ref$ObjectRef<UserInfoKS> a;
        final /* synthetic */ CountDownLatch b;
        final /* synthetic */ long c;

        b(Ref$ObjectRef<UserInfoKS> r1, CountDownLatch r2, long r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        @Override // com.yy.appbase.service.callback.t
        public void a(@Nullable String r4, long r5) {
            m.d("ThemeAvatarView2.ThemeAvatarSvgaView", "requestUserInfoFromServer error uid " + this.c + ", " + r4 + ", " + r5, new Object[0]);
            this.b.countDown();
        }

        /* JADX WARN: Type inference failed for: r3v1, types: [T, java.lang.Object] */
        @Override // com.yy.appbase.service.callback.t
        public void b(@NotNull List<UserInfoKS> r3) {
            Intrinsics.checkNotNullParameter(r3, "userInfo");
            Ref$ObjectRef<UserInfoKS> r0 = this.a;
            r0.element = r3.get(0);
            this.b.countDown();
        }
    }

    @SourceDebugExtension
    public static final class c implements Runnable {
        final /* synthetic */ Background a;
        final /* synthetic */ ThemeAvatarView2 b;
        final /* synthetic */ com.yy.hiyo.channel.component.theme.f c;

        public c(Background r1, ThemeAvatarView2 r2, com.yy.hiyo.channel.component.theme.f r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        @Override // java.lang.Runnable
        public final void run() {
            List<BackgroundOverlayAttr> r0 = this.a.overlay_attrs;
            Intrinsics.checkNotNullExpressionValue(r0, "data.overlay_attrs");
            final LinkedHashMap r3 = new LinkedHashMap(l.c(j0.d(r.w(r0, 10)), 16));
            Iterator<T> r1 = r0.iterator();
        L4:
            if (r1.hasNext() == false) goto L6;
            Object r2 = r1.next();
            Integer r4 = ((BackgroundOverlayAttr) r2).type;
            Intrinsics.checkNotNullExpressionValue(r4, "it.type");
            r3.put(BackgroundOverlayAttrType.fromValue(r4.intValue()), r2);
            goto L4
        L6:
            m.l("ThemeAvatarView2", "setData elements " + r3.keySet() + ',' + ThemeAvatarView2Kt.a(this.a) + ", ", new Object[0]);
            final Ref$IntRef r6 = new Ref$IntRef();
            final Ref$IntRef r7 = new Ref$IntRef();
            ThemeAvatarView2 r5 = this.b;
            Long r8 = this.a.expand.overlay_attr_info.uid;
            Intrinsics.checkNotNullExpressionValue(r8, "data.expand.overlay_attr_info.uid");
            final UserInfoKS r9 = ThemeAvatarView2.d(r5, r8.longValue());
            ThemeAvatarView2 r10 = this.b;
            BackgroundOverlayAttr r11 = (BackgroundOverlayAttr) r3.get(BackgroundOverlayAttrType.BOAT_NICK);
            String r12 = null;
            if (r11 == null) goto L9;
            String r13 = r11.frame_url;
        L10:
            String r14 = "";
            if (r13 != null) goto L13;
            r13 = "";
        L14:
            final Drawable r15 = ThemeAvatarView2.c(r10, r13);
            ThemeAvatarView2 r16 = this.b;
            BackgroundOverlayAttr r17 = (BackgroundOverlayAttr) r3.get(BackgroundOverlayAttrType.BOAT_TEXT);
            if (r17 == null) goto L17;
            r12 = r17.frame_url;
        L17:
            if (r12 == null) goto L20;
            Intrinsics.checkNotNullExpressionValue(r12, "elements[BackgroundOverl…AT_TEXT]?.frame_url ?: \"\"");
            r14 = r12;
        L20:
            final Drawable r18 = ThemeAvatarView2.c(r16, r14);
            final ThemeAvatarView2 r19 = this.b;
            final com.yy.hiyo.channel.component.theme.f r20 = this.c;
            final Background r110 = this.a;
            ThemeAvatarView2.f(r19, r20, new ThemeAvatarView2$setData$1$1(r3, r19, r9, r6, r7, r20, r15, r18, r110));
            return;
        L13:
            Intrinsics.checkNotNullExpressionValue(r13, "elements[BackgroundOverl…AT_NICK]?.frame_url ?: \"\"");
            goto L14
        L9:
            r13 = null;
            goto L10
        }
    }

    @SourceDebugExtension
    public static final class d implements Runnable {
        final /* synthetic */ com.yy.hiyo.channel.component.theme.f a;
        final /* synthetic */ ThemeAvatarView2 b;
        final /* synthetic */ Function0 c;

        public d(com.yy.hiyo.channel.component.theme.f r1, ThemeAvatarView2 r2, Function0 r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        @Override // java.lang.Runnable
        public final void run() {
            com.yy.hiyo.channel.component.theme.f r0 = this.a;
            if (Intrinsics.c(r0, com.yy.hiyo.channel.component.theme.f.a.a) == false) goto L11;
            Guideline r1 = ThemeAvatarView2.b(this.b).d;
            Intrinsics.checkNotNullExpressionValue(r1, "bind.avatarGuide");
            ViewGroup.LayoutParams r2 = r1.getLayoutParams();
            if (r2 == null) goto L9;
            ConstraintLayout.LayoutParams r3 = (ConstraintLayout.LayoutParams) r2;
            r3.c = 0.4f;
            m.l("ThemeAvatarView2", "updateTop guidePercent " + r3.c, new Object[0]);
            Runnable r4 = new f(this.c);
        L7:
            u.X(r4, 200);
            r1.setLayoutParams(r3);
            return;
        L9:
            throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        L11:
            if (Intrinsics.c(r0, com.yy.hiyo.channel.component.theme.f.b.a) == false) goto L18;
            r1 = ThemeAvatarView2.b(this.b).d;
            Intrinsics.checkNotNullExpressionValue(r1, "bind.avatarGuide");
            ViewGroup.LayoutParams r5 = r1.getLayoutParams();
            if (r5 == null) goto L16;
            r3 = (ConstraintLayout.LayoutParams) r5;
            r3.c = 0.4f;
            m.l("ThemeAvatarView2", "updateTop guidePercent " + r3.c, new Object[0]);
            r4 = new g(this.c);
            goto L7
        L16:
            throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        L18:
            if (Intrinsics.c(r0, com.yy.hiyo.channel.component.theme.f.c.a) == false) goto L22;
            u.X(new e(this.b, this.c), 2000);
            return;
        }
    }

    @SourceDebugExtension
    public static final class e implements Runnable {
        final /* synthetic */ ThemeAvatarView2 a;
        final /* synthetic */ Function0 b;

        public e(ThemeAvatarView2 r1, Function0 r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            Context r0 = this.a.getContext();
            Intrinsics.f(r0, "null cannot be cast to non-null type android.app.Activity");
            View r1 = ((Activity) r0).findViewById(R.id.rv_chat);
            int[] r2 = {0, 0};
            if (r1 == null) goto L5;
            r1.getLocationInWindow(r2);
        L5:
            float r4 = ((r2[1] + w0.d(50)) * 1.0f) / (ThemeAvatarView2.b(this.a).b().getMeasuredHeight() - w0.d(80));
            Guideline r3 = ThemeAvatarView2.b(this.a).d;
            Intrinsics.checkNotNullExpressionValue(r3, "bind.avatarGuide");
            ViewGroup.LayoutParams r5 = r3.getLayoutParams();
            if (r5 == null) goto L14;
            ConstraintLayout.LayoutParams r6 = (ConstraintLayout.LayoutParams) r5;
            r6.c = Math.max(0.48f, r4);
            StringBuilder r7 = new StringBuilder();
            r7.append("updateTop percent ");
            r7.append(r4);
            r7.append(", guidePercent ");
            r7.append(r6.c);
            r7.append("， chatHolder.top ");
            if (r1 == null) goto L10;
            Integer r8 = Integer.valueOf(r1.getTop());
        L11:
            r7.append(r8);
            r7.append(",location.y ");
            r7.append(r2[1]);
            r7.append(", topHolder ");
            r7.append(r1);
            m.l("ThemeAvatarView2", r7.toString(), new Object[0]);
            this.b.invoke();
            r3.setLayoutParams(r6);
            return;
        L10:
            r8 = null;
            goto L11
        L14:
            throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        }
    }

    @SourceDebugExtension
    public static final class f implements Runnable {
        final /* synthetic */ Function0 a;

        public f(Function0 r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.a.invoke();
        }
    }

    @SourceDebugExtension
    public static final class g implements Runnable {
        final /* synthetic */ Function0 a;

        public g(Function0 r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.a.invoke();
        }
    }

    @JvmOverloads
    public ThemeAvatarView2(@NotNull Context r4, @Nullable AttributeSet r5) {
        Intrinsics.checkNotNullParameter(r4, "context");
        super(r4, r5);
        Context r6 = getContext();
        Intrinsics.checkNotNullExpressionValue(r6, "context");
        LayoutInflater r1 = LayoutInflater.from(r6);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r1, "from(context)");     // Catch: Exception -> L5
        q r7 = q.c(r1, this, true);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r7, "bindingInflate(this, Cha…eAvatar2Binding::inflate)");
        this.a = r7;
        k.J(this);
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r6, e);
        LayoutInflater r8 = LayoutInflater.from(r6);
        Intrinsics.checkNotNullExpressionValue(r8, "from(context)");
        r7 = q.c(r8, this, true);
        goto L7
    }

    public /* synthetic */ ThemeAvatarView2(Context r1, AttributeSet r2, int r3, DefaultConstructorMarker r4) {
        if ((r3 & 2) == 0) goto L5;
        r2 = null;
    L5:
        this(r1, r2);
    }

    public static final /* synthetic */ q b(ThemeAvatarView2 r0) {
        return r0.a;
    }

    public static final /* synthetic */ Drawable c(ThemeAvatarView2 r0, String r1) {
        return r0.g(r1);
    }

    public static final /* synthetic */ UserInfoKS d(ThemeAvatarView2 r0, long r1) {
        return r0.h(r1);
    }

    public static final /* synthetic */ void e(ThemeAvatarView2 r0, View r1, int r2, long r3, long r5) {
        r0.i(r1, r2, r3, r5);
    }

    public static final /* synthetic */ void f(ThemeAvatarView2 r0, com.yy.hiyo.channel.component.theme.f r1, Function0 r2) {
        r0.j(r1, r2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @WorkerThread
    private final Drawable g(String r6) {
        if (r6.length() != 0) goto L5;
        boolean r0 = true;
    L6:
        if (r0 == false) goto L9;
        return null;
    L9:
        Ref$ObjectRef r1 = new Ref$ObjectRef();
        CountDownLatch r2 = new CountDownLatch(1);
        com.yy.base.imageloader.g.a0(com.yy.base.g.b, r6, new a(r2, r1));
        r2.await(5, TimeUnit.SECONDS);
        return (Drawable) r1.element;
    L5:
        r0 = false;
        goto L6
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v2, types: [T, com.yy.appbase.kvo.UserInfoKS, java.lang.Object] */
    @WorkerThread
    private final UserInfoKS h(long r7) {
        Ref$ObjectRef r1 = new Ref$ObjectRef();
        ?? r2 = ((g0) ServiceManagerProxy.getService(g0.class)).u3(r7);
        Intrinsics.checkNotNullExpressionValue(r2, "serviceOf<IUserInfoService>().getUserInfo(uid)");
        r1.element = r2;
        if (r7 <= 0) goto L11;
        String r3 = r2.avatar;
        Intrinsics.checkNotNullExpressionValue(r3, "info.avatar");
        if (r3.length() != 0) goto L7;
        boolean r4 = true;
    L8:
        if (r4 == false) goto L11;
        CountDownLatch r5 = new CountDownLatch(1);
        ((g0) ServiceManagerProxy.getService(g0.class)).EB(r7, new b(r1, r5, r7));
        r5.await(5, TimeUnit.SECONDS);
        goto L11
    L7:
        r4 = false;
    L11:
        return (UserInfoKS) r1.element;
    }

    private final void i(View r18, int r19, long r20, long r22) {
        if (r20 == 0) goto L5;
    L7:
        float r6 = r19;
        float r7 = r6 / 360.0f;
        m.l("ThemeAvatarView2", "setOffset horizonWidth " + r19 + " dp, " + w0.d(r6) + " px, measuredWidth " + r18.getMeasuredWidth() + ", ratio " + r7 + ", offsetX " + r20 + ", offsetY " + r22 + ", view " + r18, new Object[0]);
        if (r7 > 0.2f) goto L10;
        return;
    L10:
        ViewGroup.LayoutParams r1 = r18.getLayoutParams();
        if (r1 == null) goto L28;
        ConstraintLayout.LayoutParams r2 = (ConstraintLayout.LayoutParams) r1;
        Object r11 = r18.getTag(R.id.theme_avatar_offset);
        if ((r11 instanceof Rect) == false) goto L15;
        Object r12 = (Rect) r11;
    L16:
        if (r12 != null) goto L18;
        r12 = new Rect(r2.getMarginStart(), ((ViewGroup.MarginLayoutParams) r2).topMargin, r2.getMarginEnd(), ((ViewGroup.MarginLayoutParams) r2).bottomMargin);
    L18:
        r18.setTag(R.id.theme_avatar_offset, r12);
        m.l("ThemeAvatarView2", "setOffset, from: marginStart " + r2.getMarginStart() + ", marginEnd " + r2.getMarginEnd() + ", topMargin " + ((ViewGroup.MarginLayoutParams) r2).topMargin + ", bottomMargin " + ((ViewGroup.MarginLayoutParams) r2).bottomMargin + ",translationX " + r18.getTranslationX() + ", translationY " + r18.getTranslationY(), new Object[0]);
        float r4 = (float) ((int) r22);
        r18.setTranslationY(((float) w0.d(r4)) * r7);
        r18.setTranslationX(((float) w0.d((float) ((int) r20))) * r7);
        if (Math.abs(r18.getTranslationX()) > ((w0.d(r6) - r18.getMeasuredWidth()) / 2.0f)) goto L21;
    L25:
        m.l("ThemeAvatarView2", "setOffset, to: marginStart " + r2.getMarginStart() + ", marginEnd " + r2.getMarginEnd() + ", topMargin " + ((ViewGroup.MarginLayoutParams) r2).topMargin + ", bottomMargin " + ((ViewGroup.MarginLayoutParams) r2).bottomMargin + ",translationX " + r18.getTranslationX() + ", translationY " + r18.getTranslationY(), new Object[0]);
        r18.setLayoutParams(r2);
        return;
    L21:
        if (r18.getTranslationX() <= 0.0f) goto L23;
        int r3 = 1;
    L24:
        r18.setTranslationX((r3 * (w0.d(r6) - r18.getMeasuredWidth())) / 2.0f);
        m.l("ThemeAvatarView2", "setOffset, 超出边界, translationX from " + (w0.d(r4) * r7) + ", to " + r18.getTranslationX(), new Object[0]);
        goto L25
    L23:
        r3 = -1;
        goto L24
    L15:
        r12 = null;
        goto L16
    L28:
        throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
    L5:
        if (r22 != 0) goto L7;
    }

    private final void j(com.yy.hiyo.channel.component.theme.f r2, Function0<Unit> r3) {
        u.X(new d(r2, this, r3), 0);
    }

    @Override // com.yy.hiyo.channel.component.theme.IThemeAvatarView
    public void a(@NotNull com.yy.hiyo.channel.component.theme.f r2, @NotNull Background r3, float r4) {
        Intrinsics.checkNotNullParameter(r2, "useAt");
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.DATA);
        com.yy.weight.extensions.a.C2724a r5 = com.yy.weight.extensions.a.C2724a.b;
        u.T(new c(r3, this, r2), 0, r5.a());
    }
}
