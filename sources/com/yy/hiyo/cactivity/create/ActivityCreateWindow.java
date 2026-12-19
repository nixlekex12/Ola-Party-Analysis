package com.yy.hiyo.cactivity.create;

import android.content.ClipData;
import android.content.Context;
import android.graphics.Rect;
import android.text.Editable;
import android.text.InputFilter;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.DatePicker;
import android.widget.EditText;
import android.widget.TimePicker;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.live.party.R;
import com.yy.appbase.envsetting.uriprovider.UriProvider;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.ui.dialog.m0;
import com.yy.appbase.ui.dialog.p0;
import com.yy.appbase.ui.dialog.q0;
import com.yy.appbase.ui.widget.bar.SimpleTitleBar;
import com.yy.architecture.LifecycleWindow2;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYEditText;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.d1;
import com.yy.base.utils.q1;
import com.yy.base.utils.s1;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.hiyo.cactivity.base.bean.Theme;
import com.yy.hiyo.channel.base.bean.ChannelDetailInfo;
import com.yy.hiyo.channel.base.bean.ChannelInfo;
import com.yy.weight.image.RoundImageView;
import java.util.Calendar;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.channel.srv.callact.AwardConfig;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public class ActivityCreateWindow extends LifecycleWindow2 implements com.yy.appbase.room.b {
    private static final int A = 0;

    @NotNull
    public static final a z = null;

    @NotNull
    private final com.yy.hiyo.cactivity.base.param.a f;

    @NotNull
    private final com.yy.hiyo.cactivity.base.bean.d g;

    @NotNull
    private final d0 h;

    @NotNull
    private final com.yy.hiyo.cactivity.databinding.l i;

    @NotNull
    private final kotlin.j j;

    @NotNull
    private final com.yy.framework.core.ui.dialog.frame.h k;

    @NotNull
    private final me.drakeet.multitype.f l;

    @NotNull
    private String m;
    private final long n;

    @NotNull
    private final String o;

    @NotNull
    private final String p;
    private int q;
    private long r;
    private long s;
    private long t;
    private long u;
    private int v;
    private int w;
    private int x;
    private int y;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    @SourceDebugExtension
    public static final class b implements Runnable {
        final /* synthetic */ ActivityCreateWindow a;

        public b(ActivityCreateWindow r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public final void run() {
            com.yy.framework.core.ui.dialog.frame.h r0 = this.a.getDialogManager();
            String r2 = UriProvider.A();
            Intrinsics.checkNotNullExpressionValue(r2, "getChannelActivityRuleUrl()");
            r0.x(new com.yy.appbase.ui.dialog.k(r2, false, false, 6, null));
            d1.u("key_showed_activity_create_guide", true);
        }
    }

    @SourceDebugExtension
    public static final class c implements TextWatcher {
        final /* synthetic */ ActivityCreateWindow a;

        public c(ActivityCreateWindow r1) {
            this.a = r1;
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(@Nullable Editable r1) {
            this.a.ed();
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(@Nullable CharSequence r1, int r2, int r3, int r4) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(@Nullable CharSequence r1, int r2, int r3, int r4) {
        }
    }

    @SourceDebugExtension
    public static final class d implements TextWatcher {
        final /* synthetic */ ActivityCreateWindow a;

        public d(ActivityCreateWindow r1) {
            this.a = r1;
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(@Nullable Editable r8) {
            String r9 = kotlin.text.h.f1(this.a.getBinding().s.getText().toString()).toString();
            if (this.a.getBinding().s.getText().toString().length() <= 0) goto L5;
            boolean r0 = true;
        L6:
            if (r0 == true) goto L8;
        L10:
            boolean r1 = false;
        L12:
            if (this.a.getBinding().s.getText().toString().length() <= 0) goto L14;
            boolean r3 = true;
        L15:
            if (r3 == true) goto L17;
        L19:
            boolean r10 = false;
        L21:
            if (r1 == false) goto L24;
            YYTextView r11 = this.a.getBinding().A;
            String r2 = x0.l(R.string.ca_at_least_words, new Object[]{Long.valueOf(com.yy.hiyo.cactivity.base.bean.d.c.a().i())});
        L23:
            r11.setText(r2);
            YYLinearLayout r12 = this.a.getBinding().z;
            Intrinsics.checkNotNullExpressionValue(r12, "binding.minDescLayout");
            r12.setVisibility(0);
        L27:
            this.a.ed();
            return;
        L24:
            if (r10 == false) goto L26;
            r11 = this.a.getBinding().A;
            r2 = x0.l(R.string.ca_at_most_words, new Object[]{Long.valueOf(com.yy.hiyo.cactivity.base.bean.d.c.a().g())});
            goto L23
        L26:
            YYLinearLayout r13 = this.a.getBinding().z;
            Intrinsics.checkNotNullExpressionValue(r13, "binding.minDescLayout");
            r13.setVisibility(8);
            goto L27
        L17:
            if (r9.length() < com.yy.hiyo.cactivity.base.bean.d.c.a().g()) goto L19;
            r10 = true;
            goto L21
        L14:
            r3 = false;
            goto L15
        L8:
            if (r9.length() >= com.yy.hiyo.cactivity.base.bean.d.c.a().i()) goto L10;
            r1 = true;
            goto L12
        L5:
            r0 = false;
            goto L6
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(@Nullable CharSequence r1, int r2, int r3, int r4) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(@Nullable CharSequence r1, int r2, int r3, int r4) {
        }
    }

    @SourceDebugExtension
    public static final class e implements com.yy.hiyo.channel.base.service.y.c {
        final /* synthetic */ ActivityCreateWindow a;

        e(ActivityCreateWindow r1) {
            this.a = r1;
        }

        public static /* synthetic */ void c(ActivityCreateWindow r0, ChannelInfo r1, View r2) {
            d(r0, r1, r2);
        }

        private static final void d(ActivityCreateWindow r1, ChannelInfo r2, View r3) {
            Intrinsics.checkNotNullParameter(r1, "this$0");
            Intrinsics.checkNotNullParameter(r2, "$it");
            q1.g(r1.getContext()).setPrimaryClip(ClipData.newPlainText("", r2.cvid));
            ToastUtils.l(r1.getContext(), R.string.channel_setting_copy_id);
        }

        @Override // com.yy.hiyo.channel.base.service.y.c
        public void a(@Nullable String r1, int r2, @Nullable String r3, @Nullable Exception r4) {
            RoundImageView r5 = this.a.getBinding().x;
            Intrinsics.checkNotNullExpressionValue(r5, "binding.ivRoomCover");
            com.yy.weight.extensions.k.E(r5);
            YYTextView r6 = this.a.getBinding().Q;
            Intrinsics.checkNotNullExpressionValue(r6, "binding.tvRoomName");
            com.yy.weight.extensions.k.E(r6);
            YYTextView r7 = this.a.getBinding().P;
            Intrinsics.checkNotNullExpressionValue(r7, "binding.tvRoomId");
            com.yy.weight.extensions.k.E(r7);
            YYImageView r8 = this.a.getBinding().v;
            Intrinsics.checkNotNullExpressionValue(r8, "binding.ivCopyId");
            com.yy.weight.extensions.k.E(r8);
        }

        @Override // com.yy.hiyo.channel.base.service.y.c
        public void b(@Nullable String r5, @Nullable ChannelDetailInfo r6) {
            if (r6 == null) goto L15;
            final ChannelInfo r7 = r6.baseInfo;
            if (r7 == null) goto L16;
            final ActivityCreateWindow r8 = this.a;
            RoundImageView r0 = r8.getBinding().x;
            if (r7.isTopChannel() == false) goto L8;
            String r1 = r7.avatar;
        L9:
            com.yy.base.imageloader.g.D(r0, r1, 45, 45, R.drawable.ico_default_channel_cover);
            r8.getBinding().Q.setText(r7.name);
            r8.getBinding().P.setText("ID: " + r7.cvid);
            r8.getBinding().v.setOnClickListener(new l(r8, r7));
            YYConstraintLayout r9 = r8.getBinding().B;
            Intrinsics.checkNotNullExpressionValue(r9, "binding.permissionContainer");
            if (r7.isTopChannel() == false) goto L12;
            int r10 = 0;
        L13:
            r9.setVisibility(r10);
            return;
        L12:
            r10 = 8;
            goto L13
        L8:
            r1 = r7.roomAvatar;
            goto L9
        L16:
            return;
        }
    }

    public static final class f extends RecyclerView.l {
        f() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.l
        public void getItemOffsets(@NotNull Rect r5, @NotNull View r6, @NotNull RecyclerView r7, @NotNull RecyclerView.x r8) {
            Intrinsics.checkNotNullParameter(r5, "outRect");
            Intrinsics.checkNotNullParameter(r6, "view");
            Intrinsics.checkNotNullParameter(r7, "parent");
            Intrinsics.checkNotNullParameter(r8, "state");
            if (r7.getChildAdapterPosition(r6) != (-1)) goto L5;
            return;
        L5:
            ViewGroup.LayoutParams r9 = r6.getLayoutParams();
            Intrinsics.f(r9, "null cannot be cast to non-null type androidx.recyclerview.widget.GridLayoutManager.LayoutParams");
            int r10 = ((GridLayoutManager.LayoutParams) r9).c();
            int r11 = ActivityCreateWindow.Vc();
            int r12 = ActivityCreateWindow.Vc();
            if (com.yy.base.utils.e0.i() == true) goto L12;
            if (r10 == 0) goto L11;
            if (r10 == 1) goto L11;
            if (r10 != 2) goto L21;
        L16:
            r5.set(0, r11, 0, 0);
            return;
        L21:
            return;
        L11:
            r5.set(0, r11, r12, 0);
            return;
        L12:
            if (r10 == 0) goto L17;
            if (r10 == 1) goto L17;
            if (r10 == 2) goto L16;
            return;
        L17:
            r5.set(r12, r11, 0, 0);
        }
    }

    public static final class g implements com.yy.appbase.callback.b<String> {
        final /* synthetic */ ActivityCreateWindow a;

        g(ActivityCreateWindow r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(String r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r1, @Nullable String r2, @NotNull Object... r3) {
            Intrinsics.checkNotNullParameter(r3, "ext");
            if (r1 == 1016) goto L5;
            ToastUtils.q(this.a.getContext(), x0.k(R.string.upload_failed), 0);
        L5:
            com.yy.base.imageloader.g.Q(this.a.getBinding().g, "");
            YYImageView r4 = this.a.getBinding().y;
            Intrinsics.checkNotNullExpressionValue(r4, "binding.ivUploadImg");
            com.yy.weight.extensions.k.Y(r4);
            YYTextView r5 = this.a.getBinding().j;
            Intrinsics.checkNotNullExpressionValue(r5, "binding.btnUploadImg");
            com.yy.weight.extensions.k.Y(r5);
            YYTextView r6 = this.a.getBinding().L;
            Intrinsics.checkNotNullExpressionValue(r6, "binding.tvCoverTip");
            com.yy.weight.extensions.k.Y(r6);
            this.a.id();
        }

        public void a(@Nullable String r2, @NotNull Object... r3) {
            Intrinsics.checkNotNullParameter(r3, "ext");
            this.a.getBinding().g.setOnClickListener(null);
            YYFrameLayout r4 = this.a.getBinding().u;
            Intrinsics.checkNotNullExpressionValue(r4, "binding.ivChangeCover");
            com.yy.weight.extensions.k.Y(r4);
            ActivityCreateWindow r5 = this.a;
            if (r2 != null) goto L5;
            r2 = "";
        L5:
            r5.setMCoverUrl(r2);
            this.a.id();
            this.a.ed();
        }
    }

    public static final class h implements p0.a {
        final /* synthetic */ ActivityCreateWindow a;
        final /* synthetic */ int b;

        h(ActivityCreateWindow r1, int r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.appbase.ui.dialog.p0.a
        public void onCancel() {
        }

        @Override // android.app.DatePickerDialog.OnDateSetListener
        public void onDateSet(@Nullable DatePicker r3, int r4, int r5, int r6) {
            Calendar r7 = Calendar.getInstance();
            r7.set(1, r4);
            r7.set(2, r5 - 1);
            r7.set(5, r6);
            r7.set(13, 0);
            String r8 = com.yy.base.utils.m.c(r7.getTime(), ActivityCreateWindow.Tc(this.a));
            com.yy.base.logger.m.l("ActivityCreateWindow", "selectDate type: " + this.b + ", date: " + r8, new Object[0]);
            ActivityCreateWindow r9 = this.a;
            int r10 = this.b;
            long r0 = r7.getTimeInMillis();
            Intrinsics.checkNotNullExpressionValue(r8, "timeStr");
            ActivityCreateWindow.ad(r9, r10, r0, r8);
        }
    }

    public static final class i implements q0.a {
        final /* synthetic */ int a;
        final /* synthetic */ ActivityCreateWindow b;

        i(int r1, ActivityCreateWindow r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.appbase.ui.dialog.q0.a
        public void onCancel() {
        }

        @Override // android.app.TimePickerDialog.OnTimeSetListener
        public void onTimeSet(@Nullable TimePicker r8, int r9, int r10) {
            Calendar r11 = Calendar.getInstance();
            if (this.a != 0) goto L5;
            long r0 = this.b.getMStartDate();
        L6:
            r11.setTimeInMillis(r0);
            r11.set(11, r9);
            r11.set(12, r10);
            r11.set(13, 0);
            String r1 = com.yy.base.utils.m.c(r11.getTime(), ActivityCreateWindow.Uc(this.b));
            int r2 = this.a;
            if (r2 == 0) goto L11;
            if (r2 != 1) goto L20;
            ActivityCreateWindow.bd(this.b, 1);
            this.b.setMEndHour(r9);
            this.b.setMEndMinute(r10);
            this.b.setMEndTime(r11.getTimeInMillis());
            ActivityCreateWindow r12 = this.b;
            Intrinsics.checkNotNullExpressionValue(r1, "timeStr");
            ActivityCreateWindow.Nc(r12, 1, r1);
        L20:
            this.b.ed();
            return;
        L11:
            ActivityCreateWindow.bd(this.b, 0);
            this.b.setMStartHour(r9);
            this.b.setMStarMinute(r10);
            this.b.setMStartTime(r11.getTimeInMillis());
            long r13 = this.b.getMStartTime();
            long r5 = System.currentTimeMillis();
            ActivityCreateWindow r14 = this.b;
            if (r13 > r5) goto L15;
            String r15 = x0.k(R.string.create_c_a_start_need_more_tips);
            Intrinsics.checkNotNullExpressionValue(r15, "getString(R.string.creat…c_a_start_need_more_tips)");
            ActivityCreateWindow.cd(r14, r15, new int[]{this.a});
            return;
        L15:
            long r16 = r14.getMStartTime() - System.currentTimeMillis();
            com.yy.hiyo.cactivity.base.bean.d.a r17 = com.yy.hiyo.cactivity.base.bean.d.c;
            long r6 = r17.a().c();
            ActivityCreateWindow r18 = this.b;
            if (r16 >= r6) goto L19;
            String r19 = x0.l(R.string.create_c_a_start_less_time_tips, new Object[]{r17.a().d()});
            Intrinsics.checkNotNullExpressionValue(r19, "getString(\n             …                        )");
            ActivityCreateWindow.cd(r18, r19, new int[]{this.a});
            return;
        L19:
            Intrinsics.checkNotNullExpressionValue(r1, "timeStr");
            ActivityCreateWindow.Nc(r18, 0, r1);
            goto L20
        L5:
            r0 = this.b.getMEndDate();
            goto L6
        }
    }

    static {
        z = new a(null);
        A = w0.d(10.0f);
    }

    public ActivityCreateWindow(@NotNull com.yy.hiyo.cactivity.base.param.a r4, @NotNull com.yy.hiyo.cactivity.base.bean.d r5, @Nullable Context r6, @NotNull d0 r7) {
        Intrinsics.checkNotNullParameter(r4, "createParam");
        Intrinsics.checkNotNullParameter(r5, "configData");
        Intrinsics.checkNotNullParameter(r7, "callBacks");
        super(r6, r7, "ActivityCreateWindow");
        this.f = r4;
        this.g = r5;
        this.h = r7;
        ViewGroup r8 = getBaseLayer();
        Context r9 = getContext();
        Intrinsics.checkNotNullExpressionValue(r9, "context");
        LayoutInflater r1 = LayoutInflater.from(r9);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r1, "from(context)");     // Catch: Exception -> L5
        com.yy.hiyo.cactivity.databinding.l r10 = com.yy.hiyo.cactivity.databinding.l.c(r1, r8, true);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r10, "bindingInflate(baseLayer…teWindowBinding::inflate)");
        this.i = r10;
        this.j = kotlin.k.b(ActivityCreateWindow$activityService$2.INSTANCE);
        this.k = new com.yy.framework.core.ui.dialog.frame.h(r6);
        this.l = new me.drakeet.multitype.f();
        this.m = "";
        this.n = System.currentTimeMillis();
        this.o = "HH:mm";
        this.p = "yyyy.MM.dd";
        pd();
        Ld();
        Dd();
        Md();
        sd();
        xd();
        Gd();
        ActivityCreateWindow_AwardKt.w(this, this.f.a(), r10);
        Wd();
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r9, e);
        LayoutInflater r11 = LayoutInflater.from(r9);
        Intrinsics.checkNotNullExpressionValue(r11, "from(context)");
        r10 = com.yy.hiyo.cactivity.databinding.l.c(r11, r8, true);
        goto L7
    }

    public static /* synthetic */ void Ac(ActivityCreateWindow r0, View r1) {
        Fd(r0, r1);
    }

    public static /* synthetic */ void Bc(ActivityCreateWindow r0, View r1) {
        Bd(r0, r1);
    }

    private static final void Bd(ActivityCreateWindow r5, View r6) {
        Intrinsics.checkNotNullParameter(r5, "this$0");
        if (r5.t != 0) goto L6;
        ToastUtils.m(com.yy.base.g.b, R.string.create_c_a_end_s_tips, 1);
        return;
    L6:
        r5.Xd(1);
    }

    public static /* synthetic */ void Cc(ActivityCreateWindow r0, View r1) {
        rd(r0, r1);
    }

    private static final void Cd(ActivityCreateWindow r5, View r6) {
        Intrinsics.checkNotNullParameter(r5, "this$0");
        if (r5.t != 0) goto L7;
        ToastUtils.m(com.yy.base.g.b, R.string.create_c_a_end_s_tips, 1);
        return;
    L7:
        if (r5.s != 0) goto L10;
        ToastUtils.m(com.yy.base.g.b, R.string.ca_choose_date_first, 0);
        return;
    L10:
        r5.Zd(1);
    }

    public static /* synthetic */ void Ec(ActivityCreateWindow r0, View r1) {
        Cd(r0, r1);
    }

    public static /* synthetic */ void Fc(ActivityCreateWindow r0, View r1) {
        yd(r0, r1);
    }

    private static final void Fd(ActivityCreateWindow r6, View r7) {
        Intrinsics.checkNotNullParameter(r6, "this$0");
        com.yy.framework.core.ui.dialog.frame.h r8 = r6.k;
        String r1 = UriProvider.A();
        Intrinsics.checkNotNullExpressionValue(r1, "getChannelActivityRuleUrl()");
        r8.x(new com.yy.appbase.ui.dialog.k(r1, false, false, 6, null));
    }

    public static /* synthetic */ void Ic(ActivityCreateWindow r0, com.yy.hiyo.camera.base.a r1, String r2) {
        Ud(r0, r1, r2);
    }

    public static /* synthetic */ void Jc(ActivityCreateWindow r0, View r1) {
        vd(r0, r1);
    }

    public static /* synthetic */ void Kc(ActivityCreateWindow r0, View r1) {
        qd(r0, r1);
    }

    private static final boolean Kd(ActivityCreateWindow r3, View r4, MotionEvent r5) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        if (Intrinsics.c(r4, r3.i.s) == false) goto L9;
        YYEditText r0 = r3.i.s;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.etActivityDetail");
        if (r3.dd(r0) == false) goto L9;
        r4.getParent().requestDisallowInterceptTouchEvent(true);
        if (r5.getAction() != 1) goto L9;
        r4.getParent().requestDisallowInterceptTouchEvent(false);
    L9:
        return false;
    }

    public static /* synthetic */ boolean Mc(ActivityCreateWindow r0, View r1, MotionEvent r2) {
        return Kd(r0, r1, r2);
    }

    private final void Md() {
        this.i.G.setLayoutManager(new GridLayoutManager(getContext(), 3));
        this.i.G.setAdapter(this.l);
        this.i.G.addItemDecoration(new f());
        this.l.w(Theme.class, com.yy.hiyo.cactivity.create.view.b.g.a(new ActivityCreateWindow$initThemeInfo$2(this)));
        List<Theme> r0 = com.yy.hiyo.cactivity.base.bean.d.c.a().m();
        if ((!r0.isEmpty()) == false) goto L12;
        Iterator<T> r1 = r0.iterator();
        int r3 = 0;
    L6:
        if (r1.hasNext() == false) goto L11;
        Object r4 = r1.next();
        int r5 = r3 + 1;
        if (r3 >= 0) goto L10;
        kotlin.collections.r.v();
    L10:
        ((Theme) r4).setSelect(false);
        r3 = r5;
        goto L6
    L11:
        this.l.y(r0);
        return;
    L12:
        YYTextView r2 = this.i.S;
        Intrinsics.checkNotNullExpressionValue(r2, "binding.tvThemeTitle");
        com.yy.weight.extensions.k.E(r2);
        YYRecyclerView r6 = this.i.G;
        Intrinsics.checkNotNullExpressionValue(r6, "binding.themeList");
        com.yy.weight.extensions.k.E(r6);
    }

    public static final /* synthetic */ void Nc(ActivityCreateWindow r0, int r1, String r2) {
        r0.hd(r1, r2);
    }

    public static final /* synthetic */ com.yy.hiyo.cactivity.base.service.d Oc(ActivityCreateWindow r0) {
        return r0.getActivityService();
    }

    private final void Pd(int r10, long r11, String r13) {
        if (r10 != 0) goto L9;
        if (this.t <= 0) goto L7;
        Calendar r1 = Calendar.getInstance();
        r1.setTimeInMillis(this.t);
        Calendar r2 = Calendar.getInstance();
        r2.setTimeInMillis(r11);
        r1.set(1, r2.get(1));
        r1.set(2, r2.get(2));
        r1.set(5, r2.get(5));
        this.t = r1.getTimeInMillis();
        String r3 = com.yy.base.utils.m.c(r1.getTime(), this.o);
        Intrinsics.checkNotNullExpressionValue(r3, "timeStr");
        hd(r10, r3);
        this.i.R.setText(r13);
    L7:
        this.r = r11;
        YYTextView r12 = this.i.R;
    L12:
        r12.setText(r13);
        return;
    L9:
        if (this.u <= 0) goto L11;
        Calendar r4 = Calendar.getInstance();
        r4.setTimeInMillis(this.u);
        Calendar r5 = Calendar.getInstance();
        r5.setTimeInMillis(r11);
        r4.set(1, r5.get(1));
        r4.set(2, r5.get(2));
        r4.set(5, r5.get(5));
        this.u = r4.getTimeInMillis();
        String r6 = com.yy.base.utils.m.c(r4.getTime(), this.o);
        Intrinsics.checkNotNullExpressionValue(r6, "timeStr");
        hd(r10, r6);
    L11:
        this.s = r11;
        r12 = this.i.M;
        goto L12
    }

    public static final /* synthetic */ me.drakeet.multitype.f Sc(ActivityCreateWindow r0) {
        return r0.l;
    }

    private final void Sd() {
        com.yy.appbase.service.c0 r0 = ServiceManagerProxy.d();
        if (r0 == null) goto L5;
        final com.yy.hiyo.camera.base.a r1 = (com.yy.hiyo.camera.base.a) r0.U(com.yy.hiyo.camera.base.a.class);
    L6:
        if (r1 == null) goto L9;
        r1.OI("FTVoiceRoom", new j(this, r1), 8, 1.8333334f);
        return;
    L9:
        return;
    L5:
        r1 = null;
        goto L6
    }

    public static final /* synthetic */ String Tc(ActivityCreateWindow r0) {
        return r0.p;
    }

    public static final /* synthetic */ String Uc(ActivityCreateWindow r0) {
        return r0.o;
    }

    private static final void Ud(ActivityCreateWindow r2, com.yy.hiyo.camera.base.a r3, String r4) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        if (CommonExtensionsKt.k(r4) == false) goto L5;
        com.yy.base.imageloader.g.Q(r2.i.g, r4);
        YYImageView r0 = r2.i.y;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.ivUploadImg");
        com.yy.weight.extensions.k.E(r0);
        YYTextView r1 = r2.i.j;
        Intrinsics.checkNotNullExpressionValue(r1, "binding.btnUploadImg");
        com.yy.weight.extensions.k.E(r1);
        YYTextView r5 = r2.i.L;
        Intrinsics.checkNotNullExpressionValue(r5, "binding.tvCoverTip");
        com.yy.weight.extensions.k.E(r5);
        r2.be();
        com.yy.hiyo.cactivity.base.service.f r6 = r2.getActivityService().Ht();
        Intrinsics.checkNotNullExpressionValue(r4, "it");
        r6.c(r4, new g(r2));
    L5:
        r3.Zq();
    }

    public static final /* synthetic */ int Vc() {
        return A;
    }

    private final void Vd() {
        com.yy.hiyo.cactivity.base.report.a.f(com.yy.hiyo.cactivity.base.report.a.a, "create_activity_click", this.f.a(), null, 4, null);
    }

    private final void Wd() {
        com.yy.hiyo.cactivity.base.report.a.f(com.yy.hiyo.cactivity.base.report.a.a, "create_activity_show", this.f.a(), null, 4, null);
    }

    private final void Xd(int r18) {
        Context r3 = getContext();
        Intrinsics.checkNotNullExpressionValue(r3, "context");
        p0 r8 = new p0(r3, new h(this, r18), null, 4, null);
        boolean r2 = true;
        r8.f(true);
        if (r18 == 0) goto L7;
        if (r18 == 1) goto L6;
        long r1 = 0;
    L19:
        if (r1 <= 0) goto L21;
        r8.g(r1);
    L21:
        r8.show();
        return;
    L6:
        r1 = this.s;
        long r9 = this.t;
        long r11 = com.yy.hiyo.cactivity.base.bean.d.c.a().a() + r9;
        r8.i(r9 - 1000);
        r8.h(r11 - 1000);
        goto L19
    L7:
        long r10 = this.r;
        long r12 = this.n;
        long r13 = this.u;
        if (r13 != 0) goto L10;
    L16:
        r13 = r12 + com.yy.hiyo.cactivity.base.bean.d.c.a().h();
    L17:
        r8.i(r12 - 1000);
        r8.h(r13 - 1000);
        r1 = r10;
        goto L19
    L10:
        if (1 <= r13) goto L12;
    L14:
        r2 = false;
    L15:
        if (r2 == false) goto L17;
    L12:
        if (r13 >= r12) goto L14;
        goto L14
    }

    public static final /* synthetic */ void Yc(ActivityCreateWindow r0) {
        wd(r0);
    }

    private final void Zd(int r5) {
        Context r1 = getContext();
        Intrinsics.checkNotNullExpressionValue(r1, "context");
        new q0(r1, new i(r5, this), kd(r5), od(r5)).show();
    }

    public static final /* synthetic */ void ad(ActivityCreateWindow r0, int r1, long r2, String r4) {
        r0.Pd(r1, r2, r4);
    }

    public static final /* synthetic */ void bd(ActivityCreateWindow r0, int r1) {
        r0.q = r1;
    }

    public static final /* synthetic */ void cd(ActivityCreateWindow r0, String r1, int... r2) {
        r0.ce(r1, r2);
    }

    private final void ce(String r8, int... r9) {
        ToastUtils.q(com.yy.base.g.b, r8, 1);
        int r10 = r9.length;
        int r2 = 0;
    L3:
        if (r2 >= r10) goto L11;
        int r3 = r9[r2];
        if (r3 == 0) goto L9;
        if (r3 != 1) goto L10;
        this.i.r.setText(x0.k(R.string.ca_choose_time));
        this.x = 0;
        this.y = 0;
        this.u = 0;
    L10:
        r2 = r2 + 1;
        goto L3
    L9:
        this.i.E.setText(x0.k(R.string.ca_choose_time));
        this.v = 0;
        this.w = 0;
        this.t = 0;
        goto L10
    }

    private final boolean dd(EditText r5) {
        int r0 = r5.getScrollY();
        int r1 = r5.getLayout().getHeight() - ((r5.getHeight() - r5.getCompoundPaddingTop()) - r5.getCompoundPaddingBottom());
        if (r1 != 0) goto L6;
        return false;
    L6:
        if (r0 <= 0) goto L8;
    L9:
        return true;
    L8:
        if (r0 < (r1 - 1)) goto L9;
        return false;
    }

    private final com.yy.hiyo.cactivity.base.service.d getActivityService() {
        return (com.yy.hiyo.cactivity.base.service.d) this.j.getValue();
    }

    private final void hd(int r10, String r11) {
        long r0 = this.u;
        if (r0 != 0) goto L6;
        this.i.E.setText(r11);
        return;
    L6:
        long r2 = this.t;
        if (r0 > r2) goto L9;
        String r12 = x0.k(R.string.create_c_a_end_not_less_start_tips);
        Intrinsics.checkNotNullExpressionValue(r12, "getString(R.string.creat…_end_not_less_start_tips)");
        ce(r12, new int[]{1});
        return;
    L9:
        long r1 = r0 - r2;
        com.yy.hiyo.cactivity.base.bean.d.a r3 = com.yy.hiyo.cactivity.base.bean.d.c;
        if (r1 >= r3.a().b()) goto L14;
        String r13 = x0.l(R.string.ca_activity_at_least_remain_time, new Object[]{CommonExtensionsKt.g(Long.valueOf(s1.c.d(r3.a().b())))});
        Intrinsics.checkNotNullExpressionValue(r13, "getString(\n             …Str\n                    )");
        ce(r13, new int[]{r10});
        return;
    L14:
        if ((this.u - this.t) <= r3.a().a()) goto L17;
        String r14 = x0.l(R.string.ca_activity_at_most_remain_time, new Object[]{CommonExtensionsKt.g(Long.valueOf(s1.c.d(r3.a().a())))});
        Intrinsics.checkNotNullExpressionValue(r14, "getString(\n             …Str\n                    )");
        ce(r14, new int[]{r10});
        return;
    L17:
        if (r10 != 0) goto L19;
        YYTextView r15 = this.i.E;
    L20:
        r15.setText(r11);
        return;
    L19:
        r15 = this.i.r;
        goto L20
    }

    private final int kd(int r3) {
        if (r3 != 0) goto L4;
        int r4 = this.v;
    L5:
        if (r4 != 0) goto L10;
        int r5 = Calendar.getInstance().get(11);
        if (Calendar.getInstance().get(12) >= 30) goto L9;
        return r5;
    L9:
        return r5 + 1;
    L10:
        return r4;
    L4:
        r4 = this.x;
        goto L5
    }

    private final int od(int r2) {
        if (r2 != 0) goto L4;
        int r3 = this.w;
    L5:
        if (r3 == 0) goto L7;
        return r3;
    L7:
        if (Calendar.getInstance().get(12) >= 30) goto L9;
        return 30;
    L9:
        return 0;
    L4:
        r3 = this.y;
        goto L5
    }

    private final void pd() {
        this.i.g.setOnClickListener(new com.yy.hiyo.cactivity.create.f(this));
        this.i.u.setOnClickListener(new com.yy.hiyo.cactivity.create.g(this));
    }

    private static final void qd(ActivityCreateWindow r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.Sd();
    }

    private static final void rd(ActivityCreateWindow r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.Sd();
    }

    private static final void vd(final ActivityCreateWindow r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        if (ActivityCreateWindow_AwardKt.B(r0) == false) goto L5;
        ActivityCreateWindow_AwardKt.I(r0, new ActivityCreateWindow$initCreateBtn$1$1(r0));
        return;
    L5:
        wd(r0);
    }

    private static final void wd(ActivityCreateWindow r13) {
        r13.be();
        r13.Vd();
        List<AwardConfig> r11 = ActivityCreateWindow_AwardKt.q(r13);
        long r7 = 1000;
        r13.getActivityService().Ht().f(r13.f.a(), kotlin.text.h.f1(r13.i.t.getText().toString()).toString(), kotlin.text.h.f1(r13.i.s.getText().toString()).toString(), r13.m, r13.t / r7, r13.u / r7, r13.i.T.isChecked(), r13.getThemeId(), r11, new ActivityCreateWindow$initCreateBtn$requestCreate$1(r13, r11));
    }

    public static /* synthetic */ void xc(ActivityCreateWindow r0, View r1) {
        zd(r0, r1);
    }

    private final void xd() {
        this.i.R.setOnClickListener(new com.yy.hiyo.cactivity.create.b(this));
        this.i.E.setOnClickListener(new com.yy.hiyo.cactivity.create.c(this));
        this.i.M.setOnClickListener(new com.yy.hiyo.cactivity.create.d(this));
        this.i.r.setOnClickListener(new com.yy.hiyo.cactivity.create.e(this));
    }

    private static final void yd(ActivityCreateWindow r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.Xd(0);
    }

    private static final void zd(ActivityCreateWindow r5, View r6) {
        Intrinsics.checkNotNullParameter(r5, "this$0");
        if (r5.r != 0) goto L6;
        ToastUtils.m(com.yy.base.g.b, R.string.ca_choose_date_first, 0);
        return;
    L6:
        r5.Zd(0);
    }

    protected void Dd() {
        this.i.w.setOnClickListener(new com.yy.hiyo.cactivity.create.i(this));
    }

    protected void Gd() {
        YYEditText r0 = this.i.t;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.etActivityName");
        r0.addTextChangedListener(new c(this));
        YYEditText r1 = this.i.s;
        Intrinsics.checkNotNullExpressionValue(r1, "binding.etActivityDetail");
        r1.addTextChangedListener(new d(this));
        YYEditText r2 = this.i.s;
        com.yy.hiyo.cactivity.base.bean.d.a r3 = com.yy.hiyo.cactivity.base.bean.d.c;
        r2.setHint(x0.l(R.string.ca_activity_detail_hint_v2, new Object[]{Long.valueOf(r3.a().i()), Long.valueOf(r3.a().g())}));
        this.i.s.setFilters(new InputFilter.LengthFilter[]{new InputFilter.LengthFilter((int) r3.a().g())});
        this.i.s.setOnTouchListener(new com.yy.hiyo.cactivity.create.a(this));
    }

    protected void Ld() {
        com.yy.hiyo.channel.base.service.j r0 = ((com.yy.hiyo.channel.base.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.l.class)).tm(this.f.a());
        if (r0 == null) goto L8;
        com.yy.hiyo.channel.base.service.y r1 = r0.x();
        if (r1 == null) goto L9;
        r1.zb(new e(this));
        return;
    L9:
        return;
    }

    protected final boolean Od() {
        Editable r0 = this.i.s.getText();
        Intrinsics.checkNotNullExpressionValue(r0, "binding.etActivityDetail.text");
        CharSequence r1 = kotlin.text.h.f1(r0);
        com.yy.hiyo.cactivity.base.bean.d.a r2 = com.yy.hiyo.cactivity.base.bean.d.c;
        if (r2.a().i() <= 1) goto L10;
        if (r1.toString().length() >= r2.a().i()) goto L11;
        return false;
    L11:
        return true;
    L10:
        return !kotlin.text.h.C(r1);
    }

    protected void Qd() {
        ed();
    }

    protected final void be() {
        m0 r0 = new m0("", true, false, null);
        this.k.x(r0);
    }

    public void ed() {
        if (kotlin.text.h.f1(this.i.t.getText().toString()).toString().length() != 0) goto L5;
        boolean r0 = true;
    L6:
        if (r0 == false) goto L8;
    L28:
        this.i.i.setEnabled(false);
        return;
    L8:
        if (Od() == false) goto L28;
        if (this.t == 0) goto L28;
        if (this.u == 0) goto L28;
        if (this.m.length() != 0) goto L16;
        boolean r1 = true;
    L17:
        if (r1 == true) goto L28;
        if (getThemeId().length() != 0) goto L21;
        boolean r2 = true;
    L22:
        if (r2 == true) goto L28;
        if (ActivityCreateWindow_AwardKt.z(this) == false) goto L28;
        this.i.i.setEnabled(true);
        return;
    L21:
        r2 = false;
        goto L22
    L16:
        r1 = false;
        goto L17
    L5:
        r0 = false;
        goto L6
    }

    protected void gd() {
        if (d1.g("key_showed_activity_create_guide", false) == true) goto L6;
        com.yy.base.taskexecutor.u.X(new b(this), 200);
        return;
    }

    @NotNull
    protected final com.yy.hiyo.cactivity.databinding.l getBinding() {
        return this.i;
    }

    @NotNull
    public final d0 getCallBacks() {
        return this.h;
    }

    @NotNull
    public final com.yy.hiyo.cactivity.base.bean.d getConfigData() {
        return this.g;
    }

    @NotNull
    public final com.yy.hiyo.cactivity.base.param.a getCreateParam() {
        return this.f;
    }

    @NotNull
    protected final com.yy.framework.core.ui.dialog.frame.h getDialogManager() {
        return this.k;
    }

    @NotNull
    protected final String getMCoverUrl() {
        return this.m;
    }

    protected final long getMEndDate() {
        return this.s;
    }

    protected final int getMEndHour() {
        return this.x;
    }

    protected final int getMEndMinute() {
        return this.y;
    }

    protected final long getMEndTime() {
        return this.u;
    }

    protected final int getMStarMinute() {
        return this.w;
    }

    protected final long getMStartDate() {
        return this.r;
    }

    protected final int getMStartHour() {
        return this.v;
    }

    protected final long getMStartTime() {
        return this.t;
    }

    @Override // com.yy.framework.core.ui.AbstractWindow
    @NotNull
    public View getNeedOffsetView() {
        SimpleTitleBar r0 = this.i.H;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.titleBar");
        return r0;
    }

    @NotNull
    protected final String getThemeId() {
        List<?> r0 = this.l.s();
        Intrinsics.checkNotNullExpressionValue(r0, "adapter.items");
        Iterator<T> r1 = r0.iterator();
    L3:
        Theme r2 = null;
        if (r1.hasNext() == false) goto L13;
        Object r3 = r1.next();
        if ((r3 instanceof Theme) == true) goto L8;
    L10:
        boolean r4 = false;
    L11:
        if (r4 == false) goto L3;
    L15:
        if ((r3 instanceof Theme) == false) goto L17;
        r2 = (Theme) r3;
    L17:
        if (r2 == null) goto L20;
        String r5 = r2.getId();
        if (r5 == null) goto L20;
        return r5;
    L20:
        return "";
    L8:
        if (((Theme) r3).isSelect() == false) goto L10;
        r4 = true;
        goto L11
    L13:
        r3 = null;
        goto L15
    }

    protected final void id() {
        this.k.a();
    }

    @Override // com.yy.framework.core.ui.r, com.yy.framework.core.ui.AbstractWindow
    public boolean isDarkMode() {
        return true;
    }

    @Override // com.yy.framework.core.ui.r, com.yy.framework.core.ui.AbstractWindow
    public boolean isTranslucentBar() {
        return true;
    }

    @Override // com.yy.architecture.LifecycleWindow2, com.yy.framework.core.ui.r
    public void onShown() {
        super.onShown();
        setSoftInputMode(16);
        gd();
    }

    @Override // com.yy.appbase.room.b
    public /* synthetic */ boolean s7() {
        return com.yy.appbase.room.a.a(this);
    }

    protected void sd() {
        this.i.i.setOnClickListener(new com.yy.hiyo.cactivity.create.h(this));
    }

    protected final void setMCoverUrl(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.m = r2;
    }

    protected final void setMEndDate(long r1) {
        this.s = r1;
    }

    protected final void setMEndHour(int r1) {
        this.x = r1;
    }

    protected final void setMEndMinute(int r1) {
        this.y = r1;
    }

    protected final void setMEndTime(long r1) {
        this.u = r1;
    }

    protected final void setMStarMinute(int r1) {
        this.w = r1;
    }

    protected final void setMStartDate(long r1) {
        this.r = r1;
    }

    protected final void setMStartHour(int r1) {
        this.v = r1;
    }

    protected final void setMStartTime(long r1) {
        this.t = r1;
    }
}
