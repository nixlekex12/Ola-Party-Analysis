package com.yy.hiyo.teamup.list.bean;

import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.base.event.kvo.KvoFieldAnnotation;
import com.yy.base.utils.x0;
import com.yy.base.utils.y0;
import com.yy.hiyo.channel.base.bean.a2;
import com.yy.hiyo.channel.base.service.m1;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.service.callback.u;
import com.yy.hiyo.game.service.i;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.r;
import kotlin.j;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.k;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public class TeamUpFilter extends com.yy.base.event.kvo.e {

    @NotNull
    public static final a Companion = null;

    @NotNull
    private final j gameInfoUpdateListener$delegate;

    @NotNull
    private final i gameService;

    @KvoFieldAnnotation(name = "kvo_team_up_filter_list")
    @NotNull
    private final com.yy.base.event.kvo.list.a<FilterItemBean> mDataList;

    @NotNull
    private Map<String, y0<List<a2>>> matchConfigMap;

    @NotNull
    private Source source;

    @KvoFieldAnnotation(name = "kvo_team_up_filter_text")
    @NotNull
    private String text;

    public static final enum Source extends Enum<Source> {
        private static final /* synthetic */ Source[] $VALUES = null;
        public static final Source MAIN_PAGE = null;
        public static final Source PLAYER_PAGE = null;
        public static final Source PLAYER_PAGE_2 = null;

        private static final /* synthetic */ Source[] $values() {
            return new Source[]{MAIN_PAGE, PLAYER_PAGE, PLAYER_PAGE_2};
        }

        static {
            MAIN_PAGE = new Source("MAIN_PAGE", 0);
            PLAYER_PAGE = new Source("PLAYER_PAGE", 1);
            PLAYER_PAGE_2 = new Source("PLAYER_PAGE_2", 2);
            $VALUES = $values();
        }

        private Source(String r1, int r2) {
            super(r1, r2);
        }

        public static Source valueOf(String r1) {
            return (Source) Enum.valueOf(Source.class, r1);
        }

        public static Source[] values() {
            return (Source[]) $VALUES.clone();
        }
    }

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
            int[] r0 = new int[FilterItemBean.Type.values().length];
            r0[FilterItemBean.Type.GENDER.ordinal()] = 1;     // Catch: NoSuchFieldError -> L7
        L9:
            r0[FilterItemBean.Type.GAME.ordinal()] = 2;     // Catch: NoSuchFieldError -> L8
        L5:
            a = r0;
        }
    }

    @SourceDebugExtension
    public static final class c<T> implements com.yy.base.callback.a {
        final /* synthetic */ Function1 a;

        @SourceDebugExtension
        public static final class a<T> implements com.yy.base.callback.a {
            final /* synthetic */ Function1 a;

            public a(Function1 r1) {
                this.a = r1;
            }

            /* JADX WARN: Incorrect types in method signature: (TT;)V */
            public final void a(com.hgrouter.service.b r3) {
                Function1 r0 = this.a;
                Intrinsics.checkNotNullExpressionValue(r3, "it");
                r0.invoke(r3);
            }

            @Override // com.yy.base.callback.a
            public /* bridge */ /* synthetic */ void onResponse(Object r1) {
                a((com.hgrouter.service.b) r1);
            }
        }

        public c(Function1 r1) {
            this.a = r1;
        }

        public final void a(c0 r4) {
            r4.d(m1.class, new a(this.a));
        }

        @Override // com.yy.base.callback.a
        public /* bridge */ /* synthetic */ void onResponse(Object r1) {
            a((c0) r1);
        }
    }

    static {
        Companion = new a(null);
    }

    public TeamUpFilter() {
        this.mDataList = new com.yy.base.event.kvo.list.a(this, "kvo_team_up_filter_list");
        this.matchConfigMap = new LinkedHashMap();
        this.source = Source.MAIN_PAGE;
        this.text = "Filter";
        this.gameService = (i) ServiceManagerProxy.getService(i.class);
        this.gameInfoUpdateListener$delegate = k.b(new TeamUpFilter$gameInfoUpdateListener$2(this));
    }

    public static final /* synthetic */ void access$addGameFilter(TeamUpFilter r0) {
        r0.addGameFilter();
    }

    public static final /* synthetic */ u access$getGameInfoUpdateListener(TeamUpFilter r0) {
        return r0.getGameInfoUpdateListener();
    }

    public static final /* synthetic */ i access$getGameService$p(TeamUpFilter r0) {
        return r0.gameService;
    }

    private final void addGameFilter() {
        addGameFilter(null);
    }

    private final void addGameFilter(Game r17) {
        ArrayList r1 = new ArrayList();
        List<GameInfo> r2 = this.gameService.getInVoiceRoomGameInfoList();
        if (r2.isEmpty() == false) goto L5;
        this.gameService.removeGameInfoListener(getGameInfoUpdateListener());
        this.gameService.addGameInfoListener(getGameInfoUpdateListener(), false);
    L6:
        boolean r3 = true;
        if ((!r1.isEmpty()) == false) goto L27;
        r.H(this.mDataList, AnonymousClass2.INSTANCE);
        if (this.mDataList.size() <= 0) goto L11;
        int r4 = 1;
    L12:
        com.yy.base.event.kvo.list.a<FilterItemBean> r6 = this.mDataList;
        FilterItemBean.Type r8 = FilterItemBean.Type.GAME;
        FilterItemBean r7 = new FilterItemBean(r8);
        com.yy.base.event.kvo.list.a<FilterCategoryBean> r9 = r7.getCategoryList();
        FilterCategoryBean r10 = new FilterCategoryBean();
        r10.setType(r8);
        r10.setFieldType("selector");
        String r11 = x0.k(R.string.teamup_filter_category_game);
        Intrinsics.checkNotNullExpressionValue(r11, "getString(R.string.teamup_filter_category_game)");
        r10.setText(r11);
        Iterator r12 = r1.iterator();
        boolean r13 = false;
    L14:
        if (r12.hasNext() == false) goto L22;
        GameInfo r14 = (GameInfo) r12.next();
        if (r17 != null) goto L18;
    L20:
        com.yy.base.event.kvo.list.a<FilterContentBean> r15 = r10.getContentList();
        String r5 = r14.gid;
        Intrinsics.checkNotNullExpressionValue(r5, "it.gid");
        String r16 = r14.getGname();
        Intrinsics.checkNotNullExpressionValue(r16, "it.gname");
        r15.add(new Game(r5, r16));
    L21:
        r3 = true;
        goto L14
    L18:
        if (Intrinsics.c(r17.getGid(), r14.gid) == false) goto L20;
        String r18 = r14.gid;
        Intrinsics.checkNotNullExpressionValue(r18, "it.gid");
        String r19 = r14.getGname();
        Intrinsics.checkNotNullExpressionValue(r19, "it.gname");
        Game r110 = new Game(r18, r19);
        r110.setSelect(r3);
        r10.getContentList().add(r110);
        r13 = true;
        goto L21
    L22:
        com.yy.base.event.kvo.list.a<FilterContentBean> r20 = r10.getContentList();
        if (r13 == false) goto L25;
        None r21 = new None();
        r21.setSelect(false);
        Unit r111 = Unit.a;
    L26:
        r20.add(0, r21);
        r9.add(r10);
        Unit r22 = Unit.a;
        r6.add(r4, r7);
        goto L27
    L25:
        r21 = new None();
        goto L26
    L11:
        r4 = 0;
    L27:
        Iterator r23 = r1.iterator();
    L29:
        if (r23.hasNext() == false) goto L31;
        String r24 = ((GameInfo) r23.next()).gid;
        Intrinsics.checkNotNullExpressionValue(r24, "it.gid");
        refreshMatchConfig(r24);
        goto L29
    L31:
        return;
    L5:
        Intrinsics.checkNotNullExpressionValue(r2, "gameList");
        r1.addAll(r2);
        r.H(r1, AnonymousClass1.INSTANCE);
        goto L6
    }

    private final u getGameInfoUpdateListener() {
        return (u) this.gameInfoUpdateListener$delegate.getValue();
    }

    @NotNull
    public final TeamUpFilter copy() {
        TeamUpFilter r0 = new TeamUpFilter();
        r0.matchConfigMap = this.matchConfigMap;
        r0.source = this.source;
        r0.setText(this.text);
        Iterator<FilterItemBean> r1 = this.mDataList.iterator();
    L4:
        if (r1.hasNext() == false) goto L6;
        FilterItemBean r2 = r1.next();
        r0.mDataList.add(r2.copy());
        goto L4
    L6:
        return r0;
    }

    @NotNull
    public final com.yy.base.event.kvo.list.a<FilterItemBean> getMDataList() {
        return this.mDataList;
    }

    @NotNull
    public final Map<String, y0<List<a2>>> getMatchConfigMap() {
        return this.matchConfigMap;
    }

    @NotNull
    public final Source getSource() {
        return this.source;
    }

    @NotNull
    public final String getText() {
        return this.text;
    }

    public final boolean noneSelect() {
        Iterator<FilterItemBean> r0 = this.mDataList.iterator();
        boolean r2 = false;
    L4:
        if (r0.hasNext() == false) goto L13;
        FilterItemBean r3 = r0.next();
        int r5 = b.a[r3.getType().ordinal()];
        if (r5 != 1) goto L8;
    L10:
        r2 = !(r3.getSelectedItem() instanceof None);
    L11:
        if (r2 == false) goto L4;
        return false;
    L8:
        if (r5 == 2) goto L10;
    L13:
        return true;
    }

    public final void refreshData() {
        refreshData(null);
    }

    public final void refreshData(@Nullable Game r7) {
        this.mDataList.clear();
        com.yy.base.event.kvo.list.a<FilterItemBean> r0 = this.mDataList;
        FilterItemBean.Type r2 = FilterItemBean.Type.GENDER;
        FilterItemBean r1 = new FilterItemBean(r2);
        com.yy.base.event.kvo.list.a<FilterCategoryBean> r3 = r1.getCategoryList();
        FilterCategoryBean r4 = new FilterCategoryBean();
        r4.setType(r2);
        r4.setFieldType("selector");
        String r5 = x0.k(R.string.teamup_filter_category_gender);
        Intrinsics.checkNotNullExpressionValue(r5, "getString(R.string.teamup_filter_category_gender)");
        r4.setText(r5);
        r4.getContentList().add(new None());
        r4.getContentList().add(new Male());
        r4.getContentList().add(new Female());
        r3.add(r4);
        r0.add(r1);
        addGameFilter(r7);
        if (this.source != Source.MAIN_PAGE) goto L6;
        this.mDataList.add(new FilterItemBean(FilterItemBean.Type.MATCH));
        return;
    }

    public final void refreshMatchConfig(@NotNull final String r2) {
        Intrinsics.checkNotNullParameter(r2, "gid");
        ServiceManagerProxy.b(new c(new C40421(r2, this)));
    }

    public final void reset() {
        this.mDataList.clear();
    }

    public final void setMatchConfigMap(@NotNull Map<String, y0<List<a2>>> r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.matchConfigMap = r2;
    }

    public final void setSource(@NotNull Source r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.source = r2;
    }

    public final void setText(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "value");
        setValue("kvo_team_up_filter_text", r2);
    }
}
