package com.yy.hiyo.relation.base.follow.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.DrawableRes;
import com.live.party.R;
import com.yy.appbase.data.relation.Relation;
import com.yy.appbase.data.relation.RelationInfo;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.e;
import com.yy.base.utils.i;
import com.yy.base.utils.r;
import com.yy.base.utils.x0;
import com.yy.weight.extensions.k;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.room.srv.follow.EPath;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public class FollowView extends YYFrameLayout implements View.OnClickListener {

    @NotNull
    public static final a H = null;
    private boolean A;

    @NotNull
    private String B;

    @Nullable
    private Integer C;

    @Nullable
    private Integer D;

    @Nullable
    private Integer E;
    private boolean F;

    @NotNull
    private final com.yy.base.event.kvo.helper.a G;

    @NotNull
    private YYTextView a;

    @NotNull
    private YYImageView b;

    @NotNull
    private View c;

    @Nullable
    private RelationInfo d;

    @Nullable
    private com.yy.hiyo.relation.base.follow.view.a f;

    @NotNull
    private Relation g;
    private long h;
    private int i;
    private int j;
    private int k;

    @Nullable
    private Drawable l;

    @Nullable
    private Drawable m;

    @Nullable
    private Drawable n;

    @Nullable
    private Drawable o;

    @Nullable
    private Drawable p;

    @Nullable
    private Drawable q;
    private long r;

    @Nullable
    private c s;

    @Nullable
    private com.yy.hiyo.relation.base.follow.view.b t;
    private int u;
    private boolean v;

    @NotNull
    private String w;

    @Nullable
    private Drawable x;
    private boolean y;
    private boolean z;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public /* synthetic */ class b {
        public static final /* synthetic */ int[] a = null;

        static {
            int[] r0 = new int[Relation.values().length];
            r0[Relation.FOLLOW.ordinal()] = 1;     // Catch: NoSuchFieldError -> L7
        L9:
            r0[Relation.FRIEND.ordinal()] = 2;     // Catch: NoSuchFieldError -> L8
        L5:
            a = r0;
        }
    }

    static {
        H = new a(null);
    }

    public FollowView(@NotNull Context r2) {
        Intrinsics.checkNotNullParameter(r2, "context");
        super(r2);
        this.g = Relation.NONE;
        this.i = 17;
        this.j = 20;
        this.l = x0.e(R.drawable.bg_follow_base);
        this.u = EPath.PATH_OTHER.getValue();
        this.v = true;
        this.w = "";
        this.B = "";
        this.G = new com.yy.base.event.kvo.helper.a(this);
        pc();
        View.inflate(r2, getLayoutId(), this);
        View r3 = findViewById(R.id.voice_room_fl_follow);
        Intrinsics.checkNotNullExpressionValue(r3, "findViewById(R.id.voice_room_fl_follow)");
        this.c = r3;
        View r4 = findViewById(R.id.voice_room_tv_follow);
        Intrinsics.checkNotNullExpressionValue(r4, "findViewById(R.id.voice_room_tv_follow)");
        this.a = (YYTextView) r4;
        View r5 = findViewById(R.id.icon_img);
        Intrinsics.checkNotNullExpressionValue(r5, "findViewById(R.id.icon_img)");
        this.b = (YYImageView) r5;
        setOnClickListener(this);
    }

    public FollowView(@NotNull Context r8, @NotNull AttributeSet r9) {
        Intrinsics.checkNotNullParameter(r8, "context");
        Intrinsics.checkNotNullParameter(r9, "attributeSet");
        super(r8, r9);
        this.g = Relation.NONE;
        this.i = 17;
        this.j = 20;
        this.l = x0.e(R.drawable.bg_follow_base);
        this.u = EPath.PATH_OTHER.getValue();
        this.v = true;
        this.w = "";
        this.B = "";
        this.G = new com.yy.base.event.kvo.helper.a(this);
        pc();
        TypedArray r10 = getResources().obtainAttributes(r9, new int[]{R.attr.follow_bg, R.attr.follow_bold, R.attr.follow_each_bg, R.attr.follow_each_img, R.attr.follow_each_text_color, R.attr.follow_img, R.attr.follow_img_size, R.attr.follow_is_new_ui, R.attr.follow_is_no_img, R.attr.follow_text, R.attr.follow_text_color, R.attr.follow_text_size, R.attr.following_bg, R.attr.following_img, R.attr.following_text_color});
        if (r10.hasValue(7) == false) goto L5;
        this.v = r10.getBoolean(7, false);
    L5:
        View.inflate(r8, getLayoutId(), this);
        View r11 = findViewById(R.id.voice_room_fl_follow);
        Intrinsics.checkNotNullExpressionValue(r11, "findViewById(R.id.voice_room_fl_follow)");
        this.c = r11;
        View r12 = findViewById(R.id.voice_room_tv_follow);
        Intrinsics.checkNotNullExpressionValue(r12, "findViewById(R.id.voice_room_tv_follow)");
        this.a = (YYTextView) r12;
        View r13 = findViewById(R.id.icon_img);
        Intrinsics.checkNotNullExpressionValue(r13, "findViewById(R.id.icon_img)");
        this.b = (YYImageView) r13;
        setOnClickListener(this);
        if (this.v == false) goto L9;
        this.m = x0.e(R.drawable.bg_follow_base);
        this.n = x0.e(R.drawable.bg_follow_no_base);
        this.o = x0.e(R.drawable.ico_follow);
    L9:
        if (r10.hasValue(11) == false) goto L12;
        int r14 = r10.getDimensionPixelSize(11, 17);
        this.i = r14;
        this.a.setTextSize(0, r14);
    L12:
        if (r10.hasValue(6) == false) goto L15;
        this.j = r10.getDimensionPixelSize(6, 20);
        this.b.getLayoutParams().width = this.j;
    L15:
        if (r10.hasValue(1) == false) goto L20;
        boolean r15 = r10.getBoolean(1, false);
        this.A = r15;
        if (r15 == false) goto L20;
        this.a.setTypeface(Typeface.DEFAULT_BOLD);
    L20:
        if (r10.hasValue(10) == false) goto L23;
        Integer r0 = Integer.valueOf(r10.getColor(10, -1));
        this.C = r0;
        YYTextView r1 = this.a;
        Intrinsics.e(r0);
        r1.setTextColor(r0.intValue());
    L23:
        if (r10.hasValue(14) == false) goto L26;
        this.D = Integer.valueOf(r10.getColor(14, -16777216));
    L26:
        if (r10.hasValue(4) == false) goto L29;
        this.E = Integer.valueOf(r10.getColor(10, -16777216));
    L29:
        if (r10.hasValue(9) == false) goto L35;
        int r16 = r10.getInt(9, 0);
        this.k = r16;
        if (r16 != 1) goto L33;
        this.a.setVisibility(8);
        goto L35
    L33:
        this.a.setVisibility(0);
    L35:
        if (r10.hasValue(0) == false) goto L38;
        Drawable r17 = r10.getDrawable(0);
        this.l = r17;
        Bc(r17, this.o, R.drawable.select_ffc102_bg, R.drawable.ico_follow);
    L38:
        if (r10.hasValue(12) == false) goto L41;
        this.m = r10.getDrawable(12);
    L41:
        if (r10.hasValue(2) == false) goto L44;
        this.n = r10.getDrawable(2);
    L44:
        if (r10.hasValue(5) == false) goto L47;
        this.o = r10.getDrawable(5);
    L47:
        if (r10.hasValue(13) == false) goto L50;
        this.p = r10.getDrawable(13);
    L50:
        if (r10.hasValue(3) == false) goto L53;
        this.q = r10.getDrawable(3);
    L53:
        if (r10.hasValue(8) == false) goto L56;
        this.z = r10.getBoolean(8, false);
        return;
    }

    public FollowView(@NotNull Context r2, boolean r3) {
        Intrinsics.checkNotNullParameter(r2, "context");
        super(r2);
        this.g = Relation.NONE;
        this.i = 17;
        this.j = 20;
        this.l = x0.e(R.drawable.bg_follow_base);
        this.u = EPath.PATH_OTHER.getValue();
        this.v = true;
        this.w = "";
        this.B = "";
        this.G = new com.yy.base.event.kvo.helper.a(this);
        this.v = r3;
        View.inflate(r2, getLayoutId(), this);
        View r4 = findViewById(R.id.voice_room_fl_follow);
        Intrinsics.checkNotNullExpressionValue(r4, "findViewById(R.id.voice_room_fl_follow)");
        this.c = r4;
        View r5 = findViewById(R.id.voice_room_tv_follow);
        Intrinsics.checkNotNullExpressionValue(r5, "findViewById(R.id.voice_room_tv_follow)");
        this.a = (YYTextView) r5;
        View r6 = findViewById(R.id.icon_img);
        Intrinsics.checkNotNullExpressionValue(r6, "findViewById(R.id.icon_img)");
        this.b = (YYImageView) r6;
        setOnClickListener(this);
    }

    private final void Jc(RelationInfo r4) {
        m.l("FollowView", "LoadingState relation = " + r4.getRelation() + ", uid = " + r4.getUid(), new Object[0]);
        Relation r0 = r4.getRelation();
        this.g = r0;
        this.d = r4;
        if (this.v == false) goto L6;
        Fc(r0);
        return;
    }

    public static final /* synthetic */ void gc(FollowView r0, boolean r1) {
        r0.F = r1;
    }

    public static final /* synthetic */ void hc(FollowView r0, RelationInfo r1) {
        r0.Jc(r1);
    }

    private final boolean mc() {
        long r0 = System.currentTimeMillis();
        if (Math.abs(r0 - this.r) <= 300) goto L6;
        this.r = r0;
        return true;
    L6:
        return false;
    }

    private final void pc() {
        this.v = true;
    }

    public final void Ac() {
        final RelationInfo r0 = this.d;
        if (r0 == null) goto L10;
        this.F = true;
        c0 r1 = ServiceManagerProxy.d();
        if (r1 == null) goto L11;
        com.yy.hiyo.relation.base.a r2 = (com.yy.hiyo.relation.base.a) r1.U(com.yy.hiyo.relation.base.a.class);
        if (r2 == null) goto L12;
        r2.sO(r0.getUid(), new FollowView$requestUnFollow$1$1(this), new FollowView$requestUnFollow$1$2(this, r0));
        return;
    L12:
        return;
    L11:
        return;
    }

    public final void Bc(@Nullable Drawable r1, @Nullable Drawable r2, int r3, int r4) {
        if (r1 == null) goto L4;
        this.c.setBackground(r1);
    L5:
        YYImageView r5 = this.b;
        if (r2 == null) goto L8;
        r5.setImageDrawable(r2);
        return;
    L8:
        r5.setImageResource(r4);
        return;
    L4:
        this.c.setBackgroundResource(r3);
        goto L5
    }

    public final void Cc() {
        this.a.setTypeface(Typeface.DEFAULT_BOLD);
    }

    public void Ec(@NotNull Relation r5) {
        Intrinsics.checkNotNullParameter(r5, "followStatus");
        Ic(r5);
        int r6 = b.a[r5.ordinal()];
        if (r6 != 1) goto L5;
        Drawable r7 = this.m;
        Drawable r0 = this.p;
        int r3 = R.drawable.icon_followed_base;
    L9:
        Bc(r7, r0, R.drawable.select_99d3d3d3_bg, r3);
        YYTextView r8 = this.a;
        String r1 = x0.k(R.string.btn_profile_card_following);
    L10:
        r8.setText(r1);
        return;
    L5:
        if (r6 == 2) goto L7;
        Bc(this.l, this.o, R.drawable.select_ffc102_bg, R.drawable.ico_follow);
        r8 = this.a;
        r1 = x0.k(R.string.btn_profile_card_follow);
        goto L10
    L7:
        r7 = this.n;
        r0 = this.q;
        r3 = R.drawable.icon_follow_each;
        goto L9
    }

    public void Fc(@NotNull Relation r7) {
        Intrinsics.checkNotNullParameter(r7, "followStatus");
        if (this.y == false) goto L5;
        ViewGroup.LayoutParams r0 = getLayoutParams();
        int r1 = -1;
    L6:
        r0.width = r1;
        if (this.k != 1) goto L9;
        this.a.setVisibility(8);
        this.c.setBackgroundResource(0);
        return;
    L9:
        this.a.setVisibility(0);
        this.a.setAllCaps(false);
        if (r7 != Relation.NONE) goto L12;
    L39:
        this.a.setTextColor(i.e("#FFFFFF"));
        Integer r2 = this.C;
        if (r2 == null) goto L42;
        int r3 = r2.intValue();
        this.a.setTextColor(r3);
    L42:
        Drawable r4 = this.l;
        if (r4 == null) goto L45;
        this.c.setBackground(r4);
    L45:
        Drawable r5 = this.o;
        if (r5 == null) goto L49;
        this.b.setImageDrawable(r5);
    L49:
        if (this.F == false) goto L56;
        if (this.z == true) goto L66;
        this.b.setVisibility(8);
        View r6 = findViewById(R.id.followLoading);
        if (r6 == null) goto L66;
        k.Y(r6);
    L66:
        if (r7 == Relation.FAN) goto L68;
    L70:
        YYTextView r8 = this.a;
        String r9 = x0.k(R.string.string_follow);
    L71:
        r8.setText(r9);
        return;
    L68:
        if (TextUtils.isEmpty(this.w) == true) goto L70;
        r8 = this.a;
        r9 = this.w;
        goto L71
    L56:
        if (this.z == false) goto L58;
        this.b.setVisibility(8);
    L59:
        View r10 = findViewById(R.id.followLoading);
        if (r10 == null) goto L62;
        k.E(r10);
    L62:
        View r11 = findViewById(R.id.unfollowLoading);
        if (r11 == null) goto L66;
        k.E(r11);
        goto L66
    L58:
        this.b.setVisibility(0);
        goto L59
    L12:
        if (r7 == Relation.FAN) goto L39;
        this.a.setTextColor(i.e("#333333"));
        k.E(this.b);
        if (r7 != Relation.FRIEND) goto L19;
        this.a.setText(x0.k(R.string.string_friends));
        this.c.setBackground(this.n);
        Integer r12 = this.E;
        if (r12 == null) goto L23;
    L21:
        int r13 = r12.intValue();
        this.a.setTextColor(r13);
    L23:
        if (r.e(this.B) == true) goto L26;
        this.a.setText(this.B);
    L26:
        if (this.x == null) goto L29;
        k.Y(this.b);
        this.b.setImageDrawable(this.x);
    L29:
        if (this.F == false) goto L33;
        k.E(this.a);
        View r14 = findViewById(R.id.unfollowLoading);
        if (r14 == null) goto L74;
        k.Y(r14);
        return;
    L74:
        return;
    L33:
        k.Y(this.a);
        View r15 = findViewById(R.id.followLoading);
        if (r15 == null) goto L36;
        k.E(r15);
    L36:
        View r16 = findViewById(R.id.unfollowLoading);
        if (r16 == null) goto L76;
        k.E(r16);
        return;
    L76:
        return;
    L19:
        this.a.setText(x0.k(R.string.string_following));
        this.c.setBackground(this.m);
        r12 = this.D;
        if (r12 == null) goto L23;
    L5:
        r0 = getLayoutParams();
        r1 = -2;
        goto L6
    }

    public void Ic(@NotNull Relation r3) {
        Intrinsics.checkNotNullParameter(r3, "followStatus");
        int r0 = this.k;
        if (r0 != 1) goto L5;
    L12:
        YYTextView r4 = this.a;
        int r1 = 8;
    L13:
        r4.setVisibility(r1);
        return;
    L5:
        if (r0 == 2) goto L7;
    L11:
        r4 = this.a;
        r1 = 0;
        goto L13
    L7:
        if (r3 == Relation.FOLLOW) goto L12;
        if (r3 != Relation.FRIEND) goto L11;
        goto L11
    }

    @Nullable
    public final Drawable getFollowBg() {
        return this.l;
    }

    @NotNull
    protected final View getFollowContainer() {
        return this.c;
    }

    @Nullable
    public final Drawable getFollowEachBg() {
        return this.n;
    }

    @Nullable
    protected final Drawable getFollowEachImgDrawable() {
        return this.q;
    }

    @Nullable
    public final Integer getFollowEachTextColor() {
        return this.E;
    }

    @Nullable
    public final Drawable getFollowIcon() {
        return this.x;
    }

    @NotNull
    protected final YYImageView getFollowImg() {
        return this.b;
    }

    @Nullable
    protected final Drawable getFollowImgDrawable() {
        return this.o;
    }

    @NotNull
    public final String getFollowText() {
        return this.B;
    }

    @Nullable
    public final Integer getFollowTextColor() {
        return this.C;
    }

    @NotNull
    protected final YYTextView getFollowTv() {
        return this.a;
    }

    @Nullable
    public final Drawable getFollowingBg() {
        return this.m;
    }

    @Nullable
    protected final Drawable getFollowingImgDrawable() {
        return this.p;
    }

    @Nullable
    public final Integer getFollowingTextColor() {
        return this.D;
    }

    public int getLayoutId() {
        if (this.v == false) goto L5;
        return R.layout.layout_follow_state_new;
    L5:
        return R.layout.layout_follow_state;
    }

    @NotNull
    public final String getMFollowBackString() {
        return this.w;
    }

    public final boolean getMIsNewUi() {
        return this.v;
    }

    protected final boolean getMIsWidthMathParent() {
        return this.y;
    }

    @Nullable
    protected final RelationInfo getRelationship() {
        return this.d;
    }

    public final long getTargetUid() {
        return this.h;
    }

    public final int getTextStatus() {
        return this.k;
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    public final void jc(long r2) {
        lc(r2, EPath.PATH_OTHER.getValue());
    }

    public final void lc(long r2, int r4) {
        this.u = r4;
        this.h = r2;
        this.G.a();
        c0 r5 = ServiceManagerProxy.d();
        if (r5 == null) goto L7;
        com.yy.hiyo.relation.base.a r6 = (com.yy.hiyo.relation.base.a) r5.U(com.yy.hiyo.relation.base.a.class);
        if (r6 == null) goto L7;
        RelationInfo r3 = r6.zE(r2);
    L8:
        this.d = r3;
        if (r3 == null) goto L11;
        this.G.d(r3);
    L11:
        RelationInfo r7 = this.d;
        if (r7 == null) goto L14;
        this.g = r7.getRelation();
    L14:
        m.l("FollowView", "bindFollowStatus follow status: %d", new Object[]{Integer.valueOf(this.g.getValue())});
        return;
    L7:
        r3 = null;
        goto L8
    }

    @Override // android.view.View.OnClickListener
    public void onClick(@Nullable View r2) {
        if (mc() == true) goto L5;
        return;
    L5:
        RelationInfo r3 = this.d;
        if (r3 == null) goto L12;
        com.yy.hiyo.relation.base.follow.view.a r0 = this.f;
        if (r0 == null) goto L10;
        Boolean r4 = Boolean.valueOf(r0.a(r3));
    L11:
        boolean r5 = Intrinsics.c(r4, Boolean.TRUE);
    L13:
        if (r5 == false) goto L15;
        return;
    L15:
        Relation r6 = this.g;
        if (r6 != Relation.NONE) goto L18;
    L21:
        wc();
        return;
    L18:
        if (r6 == Relation.FAN) goto L21;
        Ac();
        return;
    L10:
        r4 = null;
        goto L11
    L12:
        r5 = false;
        goto L13
    }

    protected final boolean qc() {
        return this.F;
    }

    public final void setClickInterceptor(@NotNull com.yy.hiyo.relation.base.follow.view.a r2) {
        Intrinsics.checkNotNullParameter(r2, "interceptor");
        this.f = r2;
    }

    public final void setFollowBg(@DrawableRes int r1) {
        this.m = x0.e(r1);
    }

    public final void setFollowBg(@Nullable Drawable r1) {
        this.l = r1;
    }

    protected final void setFollowContainer(@NotNull View r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.c = r2;
    }

    public final void setFollowEPathListener(@NotNull com.yy.hiyo.relation.base.follow.view.b r2) {
        Intrinsics.checkNotNullParameter(r2, "ePathListener");
        this.t = r2;
    }

    public final void setFollowEachBg(@Nullable Drawable r1) {
        this.n = r1;
    }

    public final void setFollowEachImg(@DrawableRes int r1) {
        this.q = x0.e(r1);
    }

    protected final void setFollowEachImgDrawable(@Nullable Drawable r1) {
        this.q = r1;
    }

    public final void setFollowEachTextColor(@Nullable Integer r1) {
        this.E = r1;
    }

    public final void setFollowIcon(@Nullable Drawable r1) {
        this.x = r1;
    }

    protected final void setFollowImg(@NotNull YYImageView r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.b = r2;
    }

    protected final void setFollowImgDrawable(@Nullable Drawable r1) {
        this.o = r1;
    }

    public final void setFollowStatusListener(@NotNull c r2) {
        Intrinsics.checkNotNullParameter(r2, "statusListener");
        this.s = r2;
    }

    public final void setFollowText(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "text");
        this.B = r2;
    }

    public final void setFollowTextColor(@Nullable Integer r1) {
        this.C = r1;
    }

    protected final void setFollowTv(@NotNull YYTextView r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.a = r2;
    }

    public final void setFollowingBg(@Nullable Drawable r1) {
        this.m = r1;
    }

    public final void setFollowingEachBg(@DrawableRes int r1) {
        this.n = x0.e(r1);
    }

    public final void setFollowingImg(@DrawableRes int r1) {
        this.p = x0.e(r1);
    }

    protected final void setFollowingImgDrawable(@Nullable Drawable r1) {
        this.p = r1;
    }

    public final void setFollowingTextColor(@Nullable Integer r1) {
        this.D = r1;
    }

    public final void setIsNoImg(boolean r1) {
        this.z = r1;
    }

    public final void setMFollowBackString(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.w = r2;
    }

    public final void setMIsNewUi(boolean r1) {
        this.v = r1;
    }

    protected final void setMIsWidthMathParent(boolean r1) {
        this.y = r1;
    }

    protected final void setRelationship(@Nullable RelationInfo r1) {
        this.d = r1;
    }

    public final void setTextSize(float r2) {
        this.a.setTextSize(r2);
    }

    public final void setTextState(int r1) {
        this.k = r1;
    }

    public final void setTextStatus(int r1) {
        this.k = r1;
    }

    public final void setWidthMathParent(boolean r1) {
        this.y = r1;
    }

    public final void uc() {
        this.G.a();
    }

    @KvoMethodAnnotation(name = "path", sourceClass = RelationInfo.class, thread = 1)
    public void updateEPathStatus(@NotNull com.yy.base.event.kvo.b r4) {
        Intrinsics.checkNotNullParameter(r4, "event");
        com.yy.base.event.kvo.e r5 = r4.t();
        Intrinsics.checkNotNullExpressionValue(r5, "event.source()");
        RelationInfo r6 = (RelationInfo) r5;
        m.l("FollowView", "updateEPathStatus relation = " + r6.getRelation() + ", ePath = " + r6.getPath(), new Object[0]);
        com.yy.hiyo.relation.base.follow.view.b r0 = this.t;
        if (r0 == null) goto L6;
        r0.a(r6.getPath());
        return;
    }

    @KvoMethodAnnotation(name = "relation", sourceClass = RelationInfo.class, thread = 1)
    public void updateFollowStatus(@NotNull com.yy.base.event.kvo.b r8) {
        Intrinsics.checkNotNullParameter(r8, "event");
        com.yy.base.event.kvo.e r0 = r8.t();
        Intrinsics.checkNotNullExpressionValue(r0, "event.source()");
        RelationInfo r1 = (RelationInfo) r0;
        m.l("FollowView", "FollowStatus relation = " + r1.getRelation() + ", uid = " + r1.getUid(), new Object[0]);
        this.g = r1.getRelation();
        this.d = r1;
        if (com.yy.appbase.account.b.n() != this.h) goto L5;
        setVisibility(8);
        return;
    L5:
        setVisibility(0);
        c r2 = this.s;
        if (r2 == null) goto L9;
        r2.a(r1, (Relation) r8.p());
    L9:
        if (this.v == false) goto L11;
        Fc(this.g);
        return;
    L11:
        Ec(this.g);
    }

    public final void wc() {
        final RelationInfo r0 = this.d;
        if (r0 == null) goto L10;
        this.F = true;
        c0 r1 = ServiceManagerProxy.d();
        if (r1 == null) goto L11;
        com.yy.hiyo.relation.base.a r2 = (com.yy.hiyo.relation.base.a) r1.U(com.yy.hiyo.relation.base.a.class);
        if (r2 == null) goto L12;
        r2.Bd(r0.getUid(), this.u, new FollowView$requestFollow$1$1(this), new FollowView$requestFollow$1$2(this, r0));
        return;
    L12:
        return;
    L11:
        return;
    }

    public final void xc(int r9) {
        final RelationInfo r0 = this.d;
        if (r0 == null) goto L10;
        this.F = true;
        c0 r1 = ServiceManagerProxy.d();
        if (r1 == null) goto L11;
        com.yy.hiyo.relation.base.a r2 = (com.yy.hiyo.relation.base.a) r1.U(com.yy.hiyo.relation.base.a.class);
        if (r2 == null) goto L12;
        r2.Bd(r0.getUid(), r9, new FollowView$requestFollow$2$1(this), new FollowView$requestFollow$2$2(this, r0));
        return;
    L12:
        return;
    L11:
        return;
    }
}
