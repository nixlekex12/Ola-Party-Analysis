package com.yy.hiyo.channel.plugins.family.square;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.base.event.kvo.KvoFieldAnnotation;
import com.yy.base.logger.m;
import com.yy.hiyo.channel.plugins.family.service.FamilySquareService;
import common.Page;
import java.util.List;
import kotlin.collections.r;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$BooleanRef;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class FamilySquareTab extends com.yy.base.event.kvo.e {

    @NotNull
    public static final a Companion = null;

    @KvoFieldAnnotation(name = "kvo_can_load_more")
    private boolean canLoadMore;

    /* JADX INFO: renamed from: default, reason: not valid java name */
    private boolean f797default;

    @KvoFieldAnnotation(name = "kvo_family_list")
    @NotNull
    private List<com.yy.hiyo.channel.plugins.family.base.c> families;
    private final int id;

    @Nullable
    private Page mPage;

    @NotNull
    private String name;

    @KvoFieldAnnotation(name = "kvo_request_state")
    @NotNull
    private State state;

    public static final enum State extends Enum<State> {
        private static final /* synthetic */ State[] $VALUES = null;
        public static final State ERROR = null;
        public static final State IDLE = null;
        public static final State LOADING_MORE = null;
        public static final State REFRESHING = null;

        private static final /* synthetic */ State[] $values() {
            return new State[]{REFRESHING, LOADING_MORE, IDLE, ERROR};
        }

        static {
            REFRESHING = new State("REFRESHING", 0);
            LOADING_MORE = new State("LOADING_MORE", 1);
            IDLE = new State("IDLE", 2);
            ERROR = new State("ERROR", 3);
            $VALUES = $values();
        }

        private State(String r1, int r2) {
            super(r1, r2);
        }

        public static State valueOf(String r1) {
            return (State) Enum.valueOf(State.class, r1);
        }

        public static State[] values() {
            return (State[]) $VALUES.clone();
        }
    }

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements com.yy.appbase.callback.b<List<? extends com.yy.hiyo.channel.plugins.family.base.c>> {
        final /* synthetic */ FamilySquareTab a;
        final /* synthetic */ Ref$BooleanRef b;

        b(FamilySquareTab r1, Ref$BooleanRef r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(List<? extends com.yy.hiyo.channel.plugins.family.base.c> r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r1, @Nullable String r2, @NotNull Object... r3) {
            Intrinsics.checkNotNullParameter(r3, "ext");
            this.a.setState(State.ERROR);
        }

        public void a(@NotNull List<com.yy.hiyo.channel.plugins.family.base.c> r8, @NotNull Object... r9) {
            Intrinsics.checkNotNullParameter(r8, RemoteMessageConst.DATA);
            Intrinsics.checkNotNullParameter(r9, "ext");
            FamilySquareTab r0 = this.a;
            Object r10 = kotlin.collections.j.L(r9, 0);
            if ((r10 instanceof Page) == false) goto L5;
            Page r11 = (Page) r10;
        L6:
            FamilySquareTab.access$setMPage$p(r0, r11);
            FamilySquareTab r12 = this.a;
            Page r1 = FamilySquareTab.access$getMPage$p(r12);
            boolean r2 = true;
            if (r1 == null) goto L12;
            Long r3 = r1.offset;
            Intrinsics.checkNotNullExpressionValue(r3, "it.offset");
            long r4 = r3.longValue();
            Long r5 = r1.total;
            Intrinsics.checkNotNullExpressionValue(r5, "it.total");
            if (r4 < r5.longValue()) goto L12;
            r2 = false;
        L12:
            r12.setCanLoadMore(r2);
            m.l("FamilySquareTabPageTAG", this.a.getId() + " onSuccess page=" + FamilySquareTab.access$getMPage$p(this.a) + " data=" + r8.size(), new Object[0]);
            if (this.b.element == false) goto L15;
            FamilySquareTab r13 = this.a;
        L16:
            r13.setFamilies(r8);
            this.a.setState(State.IDLE);
            return;
        L15:
            r13 = this.a;
            r8 = r.A0(r13.getFamilies(), r8);
            goto L16
        L5:
            r11 = null;
            goto L6
        }
    }

    static {
        Companion = new a(null);
    }

    public FamilySquareTab(int r1, @Nullable Page r2) {
        this.id = r1;
        this.mPage = r2;
        this.name = "";
        this.families = r.m();
        this.state = State.IDLE;
        this.canLoadMore = true;
    }

    public /* synthetic */ FamilySquareTab(int r1, Page r2, int r3, DefaultConstructorMarker r4) {
        if ((r3 & 2) == 0) goto L5;
        r2 = null;
    L5:
        this(r1, r2);
    }

    public static final /* synthetic */ Page access$getMPage$p(FamilySquareTab r0) {
        return r0.mPage;
    }

    public static final /* synthetic */ void access$setMPage$p(FamilySquareTab r0, Page r1) {
        r0.mPage = r1;
    }

    private final Page component2() {
        return this.mPage;
    }

    public static /* synthetic */ FamilySquareTab copy$default(FamilySquareTab r0, int r1, Page r2, int r3, Object r4) {
        if ((r3 & 1) == 0) goto L6;
        r1 = r0.id;
    L6:
        if ((r3 & 2) == 0) goto L9;
        r2 = r0.mPage;
    L9:
        return r0.copy(r1, r2);
    }

    public static /* synthetic */ void requestFamilyList$default(FamilySquareTab r0, boolean r1, int r2, Object r3) {
        if ((r2 & 1) == 0) goto L5;
        r1 = false;
    L5:
        r0.requestFamilyList(r1);
    }

    public final int component1() {
        return this.id;
    }

    @NotNull
    public final FamilySquareTab copy(int r2, @Nullable Page r3) {
        return new FamilySquareTab(r2, r3);
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof FamilySquareTab) == true) goto L8;
        return false;
    L8:
        FamilySquareTab r6 = (FamilySquareTab) r5;
        if (this.id == r6.id) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.mPage, r6.mPage) == true) goto L14;
        return false;
    L14:
        return true;
    }

    public final boolean getCanLoadMore() {
        return this.canLoadMore;
    }

    public final boolean getDefault() {
        return this.f797default;
    }

    @NotNull
    public final List<com.yy.hiyo.channel.plugins.family.base.c> getFamilies() {
        return this.families;
    }

    public final int getId() {
        return this.id;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    @NotNull
    public final State getState() {
        return this.state;
    }

    public int hashCode() {
        int r0 = this.id * 31;
        Page r1 = this.mPage;
        if (r1 != null) goto L5;
        int r2 = 0;
    L7:
        return r0 + r2;
    L5:
        r2 = r1.hashCode();
        goto L7
    }

    public final void requestFamilyList(boolean r8) {
        Ref$BooleanRef r0 = new Ref$BooleanRef();
        if (r8 == false) goto L5;
    L8:
        r0.element = true;
        setState(State.REFRESHING);
        this.mPage = new Page(0L, 0L, 20L, 0L);
    L9:
        FamilySquareService r9 = FamilySquareService.a;
        int r1 = this.id;
        Page r2 = this.mPage;
        Intrinsics.e(r2);
        r9.b(r1, r2, new b(this, r0));
        return;
    L5:
        if (this.mPage == null) goto L8;
        setState(State.LOADING_MORE);
        goto L9
    }

    public final void setCanLoadMore(boolean r2) {
        setValue("kvo_can_load_more", Boolean.valueOf(r2));
    }

    public final void setDefault(boolean r1) {
        this.f797default = r1;
    }

    public final void setFamilies(@NotNull List<com.yy.hiyo.channel.plugins.family.base.c> r2) {
        Intrinsics.checkNotNullParameter(r2, "value");
        setValue("kvo_family_list", r2);
    }

    public final void setName(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.name = r2;
    }

    public final void setState(@NotNull State r2) {
        Intrinsics.checkNotNullParameter(r2, "value");
        setValue("kvo_request_state", r2);
    }

    @NotNull
    public String toString() {
        return "FamilySquareTab(id=" + this.id + ", mPage=" + this.mPage + ')';
    }
}
