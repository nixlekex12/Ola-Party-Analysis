package com.yy.hiyo.channel.plugins.family.square;

import android.app.Activity;
import android.content.Context;
import android.os.Message;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.viewpager.widget.ViewPager;
import biz.CInfo;
import com.hiyo.hgimage.HgImageLoader;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.i0;
import com.yy.appbase.ui.widget.RoundedImageView;
import com.yy.architecture.LifecycleWindow2;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.utils.x0;
import com.yy.framework.core.v;
import com.yy.hiyo.channel.base.EnterParam;
import com.yy.hiyo.channel.base.EntryInfo;
import com.yy.hiyo.channel.base.FirstEntType;
import com.yy.hiyo.channel.plugins.family.base.q;
import com.yy.hiyo.channel.plugins.family.service.FamilySquareService;
import java.util.List;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.r;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.n;
import kotlinx.coroutines.g0;
import kotlinx.coroutines.h0;
import kotlinx.coroutines.l0;
import kotlinx.coroutines.s0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class FamilySquareWindow extends LifecycleWindow2 {

    @NotNull
    public static final d h = null;

    @NotNull
    private final com.yy.hiyo.channel.plugins.family.databinding.k f;

    @NotNull
    private final com.yy.hiyo.channel.plugins.family.square.d g;

    /* JADX INFO: renamed from: com.yy.hiyo.channel.plugins.family.square.FamilySquareWindow$6, reason: invalid class name */
    @DebugMetadata(c = "com.yy.hiyo.channel.plugins.family.square.FamilySquareWindow$6", f = "FamilySquareWindow.kt", l = {139, 140}, m = "invokeSuspend")
    static final class AnonymousClass6 extends SuspendLambda implements Function2<g0, kotlin.coroutines.c<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ FamilySquareWindow this$0;

        AnonymousClass6(FamilySquareWindow r1, kotlin.coroutines.c<? super AnonymousClass6> r2) {
            this.this$0 = r1;
            super(2, r2);
        }

        public static /* synthetic */ void e(q r0, View r1) {
            invokeSuspend$lambda$0(r0, r1);
        }

        public static /* synthetic */ void g(FamilySquareWindow r0, View r1) {
            invokeSuspend$lambda$1(r0, r1);
        }

        private static final void invokeSuspend$lambda$0(q r8, View r9) {
            Message r10 = Message.obtain();
            r10.what = com.yy.appbase.a.d.f;
            com.yy.hiyo.channel.plugins.family.base.c r0 = r8.a();
            if (r0 == null) goto L7;
            CInfo r1 = r0.a();
            if (r1 == null) goto L7;
            String r2 = r1.cid;
        L8:
            EnterParam r3 = EnterParam.obtain(r2, 0);
            r3.entryInfo = new EntryInfo(FirstEntType.FAMILY, null, null, 6, null);
            r3.setExtra("pluginType", 1);
            r10.obj = r3;
            v.r().v(r10);
            com.yy.hiyo.channel.plugins.family.base.g r11 = com.yy.hiyo.channel.plugins.family.base.g.a;
            com.yy.hiyo.channel.plugins.family.base.c r12 = r8.a();
            Intrinsics.e(r12);
            r11.e(r12.b());
            return;
        L7:
            r2 = null;
            goto L8
        }

        private static final void invokeSuspend$lambda$1(FamilySquareWindow r0, View r1) {
            FamilySquareWindow.Fc(r0);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final kotlin.coroutines.c<Unit> create(@Nullable Object r3, @NotNull kotlin.coroutines.c<?> r4) {
            AnonymousClass6 r0 = new AnonymousClass6(this.this$0, r4);
            r0.L$0 = r3;
            return r0;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(g0 r1, kotlin.coroutines.c<? super Unit> r2) {
            return invoke2(r1, r2);
        }

        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(@NotNull g0 r1, @Nullable kotlin.coroutines.c<? super Unit> r2) {
            return ((AnonymousClass6) create(r1, r2)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object r13) {
            Object r0 = kotlin.coroutines.intrinsics.a.d();
            int r1 = this.label;
            String r3 = null;
            boolean r4 = true;
            if (r1 == 0) goto L10;
            if (r1 == 1) goto L9;
            if (r1 != 2) goto L8;
            final q r2 = (q) this.L$0;
            n.b(r13);
        L18:
            Boolean r14 = (Boolean) r13;
            StringBuilder r5 = new StringBuilder();
            r5.append("hadPermission: ");
            r5.append(r14);
            r5.append(", hadJoin: ");
            if (r2 == null) goto L21;
            Boolean r6 = kotlin.coroutines.jvm.internal.a.a(r2.b());
        L22:
            r5.append(r6);
            r5.append(", cid: ");
            if (r2 == null) goto L29;
            com.yy.hiyo.channel.plugins.family.base.c r7 = r2.a();
            if (r7 == null) goto L29;
            CInfo r8 = r7.a();
            if (r8 == null) goto L29;
            r3 = r8.cid;
        L29:
            r5.append(r3);
            m.l("FamilySquareWindow", r5.toString(), new Object[0]);
            if (Intrinsics.c(r14, kotlin.coroutines.jvm.internal.a.a(true)) == false) goto L47;
            if (r2 == null) goto L47;
            YYFrameLayout r15 = FamilySquareWindow.Kc(this.this$0).c;
            Intrinsics.checkNotNullExpressionValue(r15, "binding.actionButtonContainer");
            com.yy.weight.extensions.k.Y(r15);
            if (r2.b() == false) goto L46;
            com.yy.hiyo.channel.plugins.family.base.c r16 = r2.a();
            if (r16 == null) goto L43;
            CInfo r17 = r16.a();
            if (r17 == null) goto L43;
            String r18 = r17.cid;
            if (r18 == null) goto L43;
            if (CommonExtensionsKt.k(r18) != true) goto L43;
        L44:
            if (r4 == false) goto L46;
            YYImageView r19 = FamilySquareWindow.Kc(this.this$0).d;
            Intrinsics.checkNotNullExpressionValue(r19, "binding.actionButtonIcon");
            com.yy.weight.extensions.k.E(r19);
            FamilySquareWindow.Kc(this.this$0).f.setText(x0.k(R.string.title_enter_family));
            FamilySquareWindow.Kc(this.this$0).b.setOnClickListener(new j(r2));
            com.yy.hiyo.channel.plugins.family.base.g r110 = com.yy.hiyo.channel.plugins.family.base.g.a;
            com.yy.hiyo.channel.plugins.family.base.c r9 = r2.a();
            Intrinsics.e(r9);
            r110.f(r9.b());
        L49:
            return Unit.a;
        L43:
            r4 = false;
        L46:
            com.yy.hiyo.channel.plugins.family.base.g.a.d();
            YYLinearLayout r111 = FamilySquareWindow.Kc(this.this$0).b;
            final FamilySquareWindow r10 = this.this$0;
            r111.setOnClickListener(new k(r10));
            FamilySquareWindow.Kc(this.this$0).f.setText(x0.k(R.string.title_create_family));
            YYImageView r112 = FamilySquareWindow.Kc(this.this$0).d;
            Intrinsics.checkNotNullExpressionValue(r112, "binding.actionButtonIcon");
            com.yy.weight.extensions.k.Y(r112);
        L47:
            YYFrameLayout r113 = FamilySquareWindow.Kc(this.this$0).c;
            Intrinsics.checkNotNullExpressionValue(r113, "binding.actionButtonContainer");
            com.yy.weight.extensions.k.E(r113);
            YYLinearLayout r114 = FamilySquareWindow.Kc(this.this$0).b;
            Intrinsics.checkNotNullExpressionValue(r114, "binding.actionButton");
            com.yy.weight.extensions.k.E(r114);
            goto L49
        L21:
            r6 = null;
            goto L22
        L8:
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        L9:
            l0 r11 = (l0) this.L$0;
            n.b(r13);
        L14:
            q r115 = (q) r13;
            this.L$0 = r115;
            this.label = 2;
            Object r12 = r11.g(this);
            if (r12 != r0) goto L17;
            return r0;
        L17:
            r2 = r115;
            r13 = r12;
            goto L18
        L10:
            n.b(r13);
            g0 r116 = (g0) this.L$0;
            l0 r20 = kotlinx.coroutines.g.b(r116, null, null, new FamilySquareWindow$6$familyInfo$1(this.this$0, null), 3, null);
            l0 r117 = kotlinx.coroutines.g.b(r116, null, null, new FamilySquareWindow$6$permission$1(this.this$0, null), 3, null);
            this.L$0 = r117;
            this.label = 1;
            Object r21 = r20.g(this);
            if (r21 != r0) goto L13;
            return r0;
        L13:
            r11 = r117;
            r13 = r21;
            goto L14
        }
    }

    public static final class a extends ViewPager.SimpleOnPageChangeListener {
        a() {
        }

        @Override // androidx.viewpager.widget.ViewPager.SimpleOnPageChangeListener, androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageSelected(int r1) {
            super.onPageSelected(r1);
        }
    }

    public static final class b implements com.yy.appbase.callback.b<List<? extends FamilySquareTab>> {
        final /* synthetic */ FamilySquareWindow a;

        b(FamilySquareWindow r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(List<? extends FamilySquareTab> r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r1, @Nullable String r2, @NotNull Object... r3) {
            Intrinsics.checkNotNullParameter(r3, "ext");
        }

        public void a(@NotNull List<FamilySquareTab> r2, @NotNull Object... r3) {
            Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
            Intrinsics.checkNotNullParameter(r3, "ext");
            FamilySquareWindow.Jc(this.a).b(r2);
            FamilySquareWindow.Jc(this.a).notifyDataSetChanged();
            FamilySquareWindow.Kc(this.a).q.r();
        }
    }

    @SourceDebugExtension
    public static final class c implements com.yy.appbase.callback.b<com.yy.hiyo.channel.plugins.family.base.f> {
        final /* synthetic */ FamilySquareWindow a;

        c(FamilySquareWindow r1) {
            this.a = r1;
        }

        public static /* synthetic */ void a(com.yy.hiyo.channel.plugins.family.base.f r0, View r1) {
            c(r0, r1);
        }

        private static final void c(com.yy.hiyo.channel.plugins.family.base.f r0, View r1) {
            Intrinsics.checkNotNullParameter(r0, "$data");
            ((i0) ServiceManagerProxy.getService(i0.class)).nO(r0.b());
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(com.yy.hiyo.channel.plugins.family.base.f r1, Object[] r2) {
            b(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r1, @Nullable String r2, @NotNull Object... r3) {
            Intrinsics.checkNotNullParameter(r3, "ext");
            RoundedImageView r4 = FamilySquareWindow.Kc(this.a).i;
            Intrinsics.checkNotNullExpressionValue(r4, "binding.no1Cover");
            com.yy.weight.extensions.k.E(r4);
            RoundedImageView r5 = FamilySquareWindow.Kc(this.a).k;
            Intrinsics.checkNotNullExpressionValue(r5, "binding.no2Cover");
            com.yy.weight.extensions.k.E(r5);
            RoundedImageView r6 = FamilySquareWindow.Kc(this.a).m;
            Intrinsics.checkNotNullExpressionValue(r6, "binding.no3Cover");
            com.yy.weight.extensions.k.E(r6);
            YYImageView r7 = FamilySquareWindow.Kc(this.a).j;
            Intrinsics.checkNotNullExpressionValue(r7, "binding.no1Decoration");
            com.yy.weight.extensions.k.E(r7);
            YYImageView r8 = FamilySquareWindow.Kc(this.a).l;
            Intrinsics.checkNotNullExpressionValue(r8, "binding.no2Decoration");
            com.yy.weight.extensions.k.E(r8);
            YYImageView r9 = FamilySquareWindow.Kc(this.a).n;
            Intrinsics.checkNotNullExpressionValue(r9, "binding.no3Decoration");
            com.yy.weight.extensions.k.E(r9);
            YYImageView r10 = FamilySquareWindow.Kc(this.a).p;
            Intrinsics.checkNotNullExpressionValue(r10, "binding.rankingBg");
            com.yy.weight.extensions.k.E(r10);
        }

        public void b(@NotNull final com.yy.hiyo.channel.plugins.family.base.f r7, @NotNull Object... r8) {
            Intrinsics.checkNotNullParameter(r7, RemoteMessageConst.DATA);
            Intrinsics.checkNotNullParameter(r8, "ext");
            com.yy.hiyo.channel.plugins.family.base.c r9 = (com.yy.hiyo.channel.plugins.family.base.c) r.k0(r7.a(), 0);
            Unit r3 = null;
            if (r9 == null) goto L7;
            CInfo r10 = r9.a();
            if (r10 == null) goto L7;
            FamilySquareWindow r4 = this.a;
            RoundedImageView r5 = FamilySquareWindow.Kc(r4).i;
            Intrinsics.checkNotNullExpressionValue(r5, "binding.no1Cover");
            com.yy.weight.extensions.k.Y(r5);
            RoundedImageView r6 = FamilySquareWindow.Kc(r4).i;
            Intrinsics.checkNotNullExpressionValue(r6, "binding.no1Cover");
            String r11 = r10.avatar;
            Intrinsics.checkNotNullExpressionValue(r11, "it.avatar");
            HgImageLoader.t(r6).l(r11).m();
            YYImageView r12 = FamilySquareWindow.Kc(r4).j;
            Intrinsics.checkNotNullExpressionValue(r12, "binding.no1Decoration");
            com.yy.weight.extensions.k.Y(r12);
            Unit r13 = Unit.a;
        L8:
            if (r13 != null) goto L10;
            FamilySquareWindow r14 = this.a;
            RoundedImageView r15 = FamilySquareWindow.Kc(r14).i;
            Intrinsics.checkNotNullExpressionValue(r15, "binding.no1Cover");
            com.yy.weight.extensions.k.E(r15);
            YYImageView r16 = FamilySquareWindow.Kc(r14).j;
            Intrinsics.checkNotNullExpressionValue(r16, "binding.no1Decoration");
            com.yy.weight.extensions.k.E(r16);
        L10:
            com.yy.hiyo.channel.plugins.family.base.c r17 = (com.yy.hiyo.channel.plugins.family.base.c) r.k0(r7.a(), 1);
            if (r17 == null) goto L15;
            CInfo r18 = r17.a();
            if (r18 == null) goto L15;
            FamilySquareWindow r19 = this.a;
            RoundedImageView r20 = FamilySquareWindow.Kc(r19).k;
            Intrinsics.checkNotNullExpressionValue(r20, "binding.no2Cover");
            String r21 = r18.avatar;
            Intrinsics.checkNotNullExpressionValue(r21, "it.avatar");
            HgImageLoader.t(r20).l(r21).m();
            YYImageView r22 = FamilySquareWindow.Kc(r19).l;
            Intrinsics.checkNotNullExpressionValue(r22, "binding.no2Decoration");
            com.yy.weight.extensions.k.Y(r22);
            Unit r23 = Unit.a;
        L16:
            if (r23 != null) goto L18;
            FamilySquareWindow r24 = this.a;
            RoundedImageView r25 = FamilySquareWindow.Kc(r24).k;
            Intrinsics.checkNotNullExpressionValue(r25, "binding.no2Cover");
            com.yy.weight.extensions.k.E(r25);
            YYImageView r26 = FamilySquareWindow.Kc(r24).l;
            Intrinsics.checkNotNullExpressionValue(r26, "binding.no2Decoration");
            com.yy.weight.extensions.k.E(r26);
        L18:
            com.yy.hiyo.channel.plugins.family.base.c r27 = (com.yy.hiyo.channel.plugins.family.base.c) r.k0(r7.a(), 2);
            if (r27 == null) goto L23;
            CInfo r28 = r27.a();
            if (r28 == null) goto L23;
            FamilySquareWindow r29 = this.a;
            RoundedImageView r30 = FamilySquareWindow.Kc(r29).m;
            Intrinsics.checkNotNullExpressionValue(r30, "binding.no3Cover");
            String r31 = r28.avatar;
            Intrinsics.checkNotNullExpressionValue(r31, "it.avatar");
            HgImageLoader.t(r30).l(r31).m();
            YYImageView r32 = FamilySquareWindow.Kc(r29).n;
            Intrinsics.checkNotNullExpressionValue(r32, "binding.no3Decoration");
            com.yy.weight.extensions.k.Y(r32);
            r3 = Unit.a;
        L23:
            if (r3 != null) goto L25;
            FamilySquareWindow r33 = this.a;
            RoundedImageView r1 = FamilySquareWindow.Kc(r33).m;
            Intrinsics.checkNotNullExpressionValue(r1, "binding.no3Cover");
            com.yy.weight.extensions.k.E(r1);
            YYImageView r34 = FamilySquareWindow.Kc(r33).n;
            Intrinsics.checkNotNullExpressionValue(r34, "binding.no3Decoration");
            com.yy.weight.extensions.k.E(r34);
        L25:
            YYImageView r35 = FamilySquareWindow.Kc(this.a).p;
            Intrinsics.checkNotNullExpressionValue(r35, "binding.rankingBg");
            com.yy.weight.extensions.k.Y(r35);
            FamilySquareWindow.Kc(this.a).p.setOnClickListener(new i(r7));
            return;
        L15:
            r23 = null;
        L7:
            r13 = null;
            goto L8
        }
    }

    public static final class d {
        private d() {
        }

        public /* synthetic */ d(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class e implements com.yy.appbase.callback.b<Boolean> {
        final /* synthetic */ kotlin.coroutines.c<Boolean> a;

        /* JADX WARN: Multi-variable type inference failed */
        e(kotlin.coroutines.c<? super Boolean> r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(Boolean r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r1, @NotNull String r2, @NotNull Object... r3) {
            Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.MessageBody.MSG);
            Intrinsics.checkNotNullParameter(r3, "ext");
            kotlin.coroutines.c<Boolean> r4 = this.a;
            Result.a r5 = Result.Companion;
            r4.resumeWith(Result.m826constructorimpl(Boolean.FALSE));
        }

        public void a(@Nullable Boolean r2, @NotNull Object... r3) {
            Intrinsics.checkNotNullParameter(r3, "ext");
            this.a.resumeWith(Result.m826constructorimpl(r2));
        }
    }

    public static final class f implements com.yy.appbase.callback.b<q> {
        final /* synthetic */ kotlin.coroutines.c<q> a;

        /* JADX WARN: Multi-variable type inference failed */
        f(kotlin.coroutines.c<? super q> r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(q r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r1, @Nullable String r2, @NotNull Object... r3) {
            Intrinsics.checkNotNullParameter(r3, "ext");
            this.a.resumeWith(Result.m826constructorimpl(null));
        }

        public void a(@NotNull q r2, @NotNull Object... r3) {
            Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
            Intrinsics.checkNotNullParameter(r3, "ext");
            this.a.resumeWith(Result.m826constructorimpl(r2));
        }
    }

    static {
        h = new d(null);
    }

    public FamilySquareWindow(@NotNull com.yy.hiyo.mvp.base.h r7, @NotNull com.yy.hiyo.channel.plugins.family.square.a r8) {
        Intrinsics.checkNotNullParameter(r7, "mvpContext");
        Intrinsics.checkNotNullParameter(r8, "controller");
        super(r7, r8, "FamilySquareWindow");
        ViewGroup r9 = getBaseLayer();
        Context r10 = getContext();
        Intrinsics.checkNotNullExpressionValue(r10, "context");
        boolean r1 = true;
        LayoutInflater r3 = LayoutInflater.from(r10);     // Catch: Exception -> L9
        Intrinsics.checkNotNullExpressionValue(r3, "from(context)");     // Catch: Exception -> L9
        if (r9 == null) goto L6;
        boolean r4 = true;
    L7:
        com.yy.hiyo.channel.plugins.family.databinding.k r11 = com.yy.hiyo.channel.plugins.family.databinding.k.c(r3, r9, r4);     // Catch: Exception -> L9
    L15:
        Intrinsics.checkNotNullExpressionValue(r11, "bindingInflate(baseLayer…lySquareBinding::inflate)");
        this.f = r11;
        com.yy.hiyo.channel.plugins.family.square.d r12 = new com.yy.hiyo.channel.plugins.family.square.d(this);
        this.g = r12;
        r11.r.setNavOnClickListener(new g(this));
        r11.r.D3(R.drawable.main_btn_search, new h());
        r11.s.setAdapter(r12);
        r11.q.setViewPager(r11.s);
        r11.s.addOnPageChangeListener(new a());
        FamilySquareService.a.c(new b(this));
        ((com.yy.hiyo.channel.plugins.family.base.n) ServiceManagerProxy.getService(com.yy.hiyo.channel.plugins.family.base.n.class)).Et(new c(this));
        kotlinx.coroutines.g.d(h0.a(s0.c()), null, null, new AnonymousClass6(this, null), 3, null);
        com.yy.hiyo.channel.plugins.family.base.g.a.i();
        return;
    L6:
        r4 = false;
    L9:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r10, e);
        LayoutInflater r13 = LayoutInflater.from(r10);
        Intrinsics.checkNotNullExpressionValue(r13, "from(context)");
        if (r9 != null) goto L14;
        r1 = false;
    L14:
        r11 = com.yy.hiyo.channel.plugins.family.databinding.k.c(r13, r9, r1);
        goto L15
    }

    public static /* synthetic */ void Ac(View r0) {
        Cc(r0);
    }

    private static final void Bc(FamilySquareWindow r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        Activity r2 = com.yy.weight.extensions.k.n(r0);
        Intrinsics.e(r2);
        r2.onBackPressed();
    }

    private static final void Cc(View r3) {
        Message r4 = Message.obtain();
        r4.what = com.yy.hiyo.channel.b.i;
        r4.getData().putInt("bundle_search_type", 1);
        v.r().v(r4);
    }

    public static final /* synthetic */ Object Ec(FamilySquareWindow r0, kotlin.coroutines.c r1) {
        return r0.Mc(r1);
    }

    public static final /* synthetic */ void Fc(FamilySquareWindow r0) {
        r0.Nc();
    }

    public static final /* synthetic */ Object Ic(FamilySquareWindow r0, kotlin.coroutines.c r1) {
        return r0.Oc(r1);
    }

    public static final /* synthetic */ com.yy.hiyo.channel.plugins.family.square.d Jc(FamilySquareWindow r0) {
        return r0.g;
    }

    public static final /* synthetic */ com.yy.hiyo.channel.plugins.family.databinding.k Kc(FamilySquareWindow r0) {
        return r0.f;
    }

    private final Object Mc(kotlin.coroutines.c<? super Boolean> r4) {
        kotlin.coroutines.f r0 = new kotlin.coroutines.f(kotlin.coroutines.intrinsics.a.c(r4));
        ((com.yy.hiyo.channel.base.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.l.class)).Us(new e(r0));
        Object r1 = r0.b();
        if (r1 != kotlin.coroutines.intrinsics.a.d()) goto L5;
        kotlin.coroutines.jvm.internal.e.c(r4);
    L5:
        return r1;
    }

    private final void Nc() {
        com.yy.hiyo.channel.plugins.family.base.g.a.c();
        Message r0 = Message.obtain();
        com.yy.hiyo.channel.base.bean.create.a r1 = com.yy.hiyo.channel.base.bean.create.a.b("", com.yy.hiyo.channel.base.bean.create.a.b.o);
        r1.v = "hago.family";
        r0.what = com.yy.appbase.a.d.G;
        r0.obj = r1;
        v.r().v(r0);
    }

    private final Object Oc(kotlin.coroutines.c<? super q> r7) {
        kotlin.coroutines.f r0 = new kotlin.coroutines.f(kotlin.coroutines.intrinsics.a.c(r7));
        com.yy.hiyo.channel.plugins.family.base.n.a.a((com.yy.hiyo.channel.plugins.family.base.n) ServiceManagerProxy.getService(com.yy.hiyo.channel.plugins.family.base.n.class), false, new f(r0), 1, null);
        Object r1 = r0.b();
        if (r1 != kotlin.coroutines.intrinsics.a.d()) goto L5;
        kotlin.coroutines.jvm.internal.e.c(r7);
    L5:
        return r1;
    }

    public static /* synthetic */ void xc(FamilySquareWindow r0, View r1) {
        Bc(r0, r1);
    }

    @Override // com.yy.framework.core.ui.AbstractWindow
    @Nullable
    public View getNeedOffsetView() {
        return this.f.r;
    }

    @Override // com.yy.framework.core.ui.r, com.yy.framework.core.ui.AbstractWindow
    public boolean isDarkMode() {
        return true;
    }

    @Override // com.yy.framework.core.ui.r, com.yy.framework.core.ui.AbstractWindow
    public boolean isTranslucentBar() {
        return true;
    }
}
