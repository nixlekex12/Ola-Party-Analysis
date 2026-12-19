package com.yy.hiyo.channel.plugins.voiceroom.plugin.interactivegame.worldfighting.search;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import biz.ESexType;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.huawei.hms.support.api.entity.core.CommonCode;
import com.live.party.R;
import com.opensource.svgaplayer.z;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.event.fw.FWEventActionKey;
import com.yy.base.event.fw.FWEventAnnotation;
import com.yy.base.imageloader.g;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.a0;
import com.yy.base.utils.x0;
import com.yy.base.utils.x1;
import com.yy.framework.core.ui.svga.YYSvgaImageView;
import com.yy.framework.core.v;
import com.yy.hiyo.channel.plugins.game.databinding.h;
import com.yy.hiyo.channel.plugins.voiceroom.plugin.interactivegame.worldfighting.service.RoomState;
import com.yy.hiyo.dyres.api.DyResLoader;
import com.yy.hiyo.user.base.e;
import com.yy.hiyo.user.base.profilesource.ProfileReportBean;
import com.yy.weight.image.RoundImageView;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.r;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.d0;
import net.ihago.ymicro.api.interactivegamematch.UserInfo;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class PKSearchView extends YYLinearLayout {

    @NotNull
    public static final a g = null;

    @NotNull
    private final Function0<Unit> a;

    @NotNull
    private final h b;

    @NotNull
    private List<UserInfo> c;

    @NotNull
    private List<UserInfo> d;

    @NotNull
    private final Map<Long, Boolean> f;

    @SourceDebugExtension
    private static final class SearchUserItemHolder extends RecyclerView.a0 {
        private final YYTextView b;
        private final RoundImageView c;
        private final YYTextView d;
        private final YYSvgaImageView f;
        private final View g;
        private final View h;
        private final View i;
        private final YYTextView j;

        @Nullable
        private UserInfo k;
        private int l;

        @NotNull
        private Map<Long, Boolean> m;

        public static final class a implements com.yy.framework.core.ui.svga.a {
            final /* synthetic */ SearchUserItemHolder a;

            a(SearchUserItemHolder r1) {
                this.a = r1;
            }

            @Override // com.yy.framework.core.ui.svga.a
            public void onFailed(@NotNull Exception r2) {
                Intrinsics.checkNotNullParameter(r2, "e");
            }

            @Override // com.yy.framework.core.ui.svga.a
            public void onFinished(@NotNull z r2) {
                Intrinsics.checkNotNullParameter(r2, "svgaVideoEntity");
                if (Intrinsics.c(SearchUserItemHolder.A(this.a).getTag(), SearchUserItemHolder.w(this.a)) == false) goto L5;
                SearchUserItemHolder.A(this.a).setVisibility(0);
                SearchUserItemHolder.A(this.a).A();
                return;
            L5:
                SearchUserItemHolder.A(this.a).setVisibility(8);
            }
        }

        public SearchUserItemHolder(@NotNull View r3) {
            Intrinsics.checkNotNullParameter(r3, "itemView");
            super(r3);
            this.b = (YYTextView) r3.findViewById(R.id.lisui_name);
            this.c = (RoundImageView) r3.findViewById(R.id.lisui_logo);
            this.d = (YYTextView) r3.findViewById(R.id.lisui_vid);
            this.f = (YYSvgaImageView) r3.findViewById(R.id.lisui_logo_svga);
            this.g = r3.findViewById(R.id.lisui_offline);
            View r0 = r3.findViewById(R.id.lisui_invite);
            this.h = r0;
            this.i = r3.findViewById(R.id.lisui_invited);
            this.j = (YYTextView) r3.findViewById(R.id.lisui_location);
            this.m = new LinkedHashMap();
            r3.setOnClickListener(new com.yy.hiyo.channel.plugins.voiceroom.plugin.interactivegame.worldfighting.search.c(this));
            r0.setOnClickListener(new d(this));
        }

        public static final /* synthetic */ YYSvgaImageView A(SearchUserItemHolder r0) {
            return r0.f;
        }

        private final void B(final long r3) {
            ((com.yy.hiyo.channel.plugins.voiceroom.plugin.interactivegame.worldfighting.service.b) ServiceManagerProxy.getService(com.yy.hiyo.channel.plugins.voiceroom.plugin.interactivegame.worldfighting.service.b.class)).Oe(r3, new PKSearchView$SearchUserItemHolder$invite$1(this, r3));
        }

        public static /* synthetic */ void s(SearchUserItemHolder r0, View r1) {
            u(r0, r1);
        }

        public static /* synthetic */ void t(SearchUserItemHolder r0, View r1) {
            v(r0, r1);
        }

        private static final void u(SearchUserItemHolder r2, View r3) {
            Intrinsics.checkNotNullParameter(r2, "this$0");
            UserInfo r4 = r2.k;
            if (r4 == null) goto L6;
            ProfileReportBean r5 = new ProfileReportBean();
            r5.setUid(r4.user.uid);
            r5.setShowSource(Integer.valueOf(ProfileReportBean.ShowSource.h()));
            r5.setSource(0);
            v.r().d(e.z, -1, -1, r5);
            return;
        }

        private static final void v(SearchUserItemHolder r2, View r3) {
            Intrinsics.checkNotNullParameter(r2, "this$0");
            UserInfo r4 = r2.k;
            if (r4 == null) goto L6;
            Long r5 = r4.user.uid;
            Intrinsics.checkNotNullExpressionValue(r5, "it.user.uid");
            r2.B(r5.longValue());
            return;
        }

        public static final /* synthetic */ UserInfo w(SearchUserItemHolder r0) {
            return r0.k;
        }

        public static final /* synthetic */ View x(SearchUserItemHolder r0) {
            return r0.h;
        }

        public static final /* synthetic */ View y(SearchUserItemHolder r0) {
            return r0.i;
        }

        public static final /* synthetic */ Map z(SearchUserItemHolder r0) {
            return r0.m;
        }

        public final void C(int r7, @NotNull UserInfo r8, @NotNull Map<Long, Boolean> r9) {
            Intrinsics.checkNotNullParameter(r8, RemoteMessageConst.DATA);
            Intrinsics.checkNotNullParameter(r9, "invitedMap");
            this.k = r8;
            this.l = r7;
            this.m = r9;
            RoundImageView r10 = this.c;
            String r0 = r8.user.avatar + x1.s(75);
            Long r1 = r8.user.sex;
            long r2 = ESexType.ESTFemale.getValue();
            if (r1 != null) goto L6;
        L8:
            int r3 = R.drawable.icon_avatar_default_male;
        L9:
            g.R(r10, r0, r3);
            this.b.setText(r8.user.nick);
            YYTextView r11 = this.d;
            d0 r4 = d0.a;
            String r5 = x0.k(R.string.title_search_result_vid);
            Intrinsics.checkNotNullExpressionValue(r5, "getString(R.string.title_search_result_vid)");
            String r6 = String.format(r5, Arrays.copyOf(new Object[]{r8.user.vid}, 1));
            Intrinsics.checkNotNullExpressionValue(r6, "format(format, *args)");
            r11.setText(r6);
            if (TextUtils.isEmpty(r8.user.last_login_location) == true) goto L12;
            YYTextView r12 = this.j;
            String r13 = r8.user.last_login_location;
        L13:
            r12.setText(r13);
            Boolean r14 = r8.online;
            Intrinsics.checkNotNullExpressionValue(r14, "data.online");
            if (r14.booleanValue() == true) goto L16;
            this.h.setVisibility(8);
            this.i.setVisibility(8);
            this.g.setVisibility(0);
            this.f.setVisibility(8);
            this.f.setTag(null);
            return;
        L16:
            if (com.yy.appbase.extension.a.a(r9.get(r8.user.uid)) == false) goto L18;
            this.h.setVisibility(8);
            this.i.setVisibility(0);
        L19:
            this.g.setVisibility(8);
            this.f.setTag(r8);
            DyResLoader r15 = DyResLoader.a;
            YYSvgaImageView r16 = this.f;
            com.yy.hiyo.dyres.inner.d r17 = com.yy.hiyo.channel.base.h.e;
            Intrinsics.checkNotNullExpressionValue(r17, "interactive_search_online");
            r15.k(r16, r17, new a(this));
            return;
        L18:
            this.h.setVisibility(0);
            this.i.setVisibility(8);
            goto L19
        L12:
            r12 = this.j;
            r13 = x0.k(R.string.profile_no_location);
            goto L13
        L6:
            if (r1.longValue() != r2) goto L8;
            r3 = R.drawable.icon_avatar_default_female;
            goto L9
        }
    }

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    @SourceDebugExtension
    public static final class b implements TextWatcher {
        final /* synthetic */ PKSearchView a;

        b(PKSearchView r1) {
            this.a = r1;
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(@Nullable Editable r1) {
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(@Nullable CharSequence r1, int r2, int r3, int r4) {
        }

        @Override // android.text.TextWatcher
        @SuppressLint({"NotifyDataSetChanged"})
        public void onTextChanged(@Nullable CharSequence r8, int r9, int r10, int r11) {
            if (r8 != null) goto L5;
        L8:
            boolean r12 = true;
        L9:
            if (r12 == false) goto L15;
            PKSearchView.u(this.a).b.setVisibility(4);
            PKSearchView r13 = this.a;
            List r14 = PKSearchView.A(r13);
            ArrayList r15 = new ArrayList(r.w(r14, 10));
            Iterator r16 = r14.iterator();
        L12:
            if (r16.hasNext() == false) goto L14;
            r15.add((UserInfo) r16.next());
            goto L12
        L14:
            PKSearchView.D(r13, r15);
        L28:
            RecyclerView.Adapter r17 = PKSearchView.u(this.a).f.getAdapter();
            if (r17 == null) goto L38;
            r17.notifyDataSetChanged();
            return;
        L38:
            return;
        L15:
            PKSearchView.u(this.a).b.setVisibility(0);
            PKSearchView r18 = this.a;
            List r0 = PKSearchView.A(r18);
            ArrayList r1 = new ArrayList();
            Iterator r2 = r0.iterator();
        L17:
            if (r2.hasNext() == false) goto L27;
            Object r3 = r2.next();
            UserInfo r4 = (UserInfo) r3;
            if (kotlin.text.h.U(String.valueOf(r4.user.vid), r8, false, 2, null) == true) goto L24;
            String r5 = r4.user.nick;
            Intrinsics.checkNotNullExpressionValue(r5, "it.user.nick");
            if (kotlin.text.h.U(r5, r8, false, 2, null) == true) goto L24;
            boolean r6 = false;
        L25:
            if (r6 == false) goto L17;
            r1.add(r3);
        L24:
            r6 = true;
            goto L25
        L27:
            PKSearchView.D(r18, r1);
            goto L28
        L5:
            if (kotlin.text.h.C(r8) == true) goto L8;
            r12 = false;
            goto L9
        }
    }

    public static final class c extends RecyclerView.Adapter<SearchUserItemHolder> {
        final /* synthetic */ PKSearchView i;

        c(PKSearchView r1) {
            this.i = r1;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public int getItemCount() {
            return PKSearchView.B(this.i).size();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public long getItemId(int r3) {
            Long r4 = ((UserInfo) PKSearchView.B(this.i).get(r3)).user.uid;
            Intrinsics.checkNotNullExpressionValue(r4, "mShowSearchUserList[position].user.uid");
            return r4.longValue();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.a0 r1, int r2) {
            r((SearchUserItemHolder) r1, r2);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public /* bridge */ /* synthetic */ RecyclerView.a0 onCreateViewHolder(ViewGroup r1, int r2) {
            return s(r1, r2);
        }

        public void r(@NotNull SearchUserItemHolder r3, int r4) {
            Intrinsics.checkNotNullParameter(r3, "holder");
            r3.C(r4, (UserInfo) PKSearchView.B(this.i).get(r4), PKSearchView.z(this.i));
        }

        @NotNull
        public SearchUserItemHolder s(@NotNull ViewGroup r4, int r5) {
            Intrinsics.checkNotNullParameter(r4, "parent");
            View r6 = LayoutInflater.from(r4.getContext()).inflate(R.layout.layout_interactive_search_user_item, r4, false);
            Intrinsics.checkNotNullExpressionValue(r6, "from(parent.context)\n   …user_item, parent, false)");
            return new SearchUserItemHolder(r6);
        }
    }

    static {
        g = new a(null);
    }

    public PKSearchView(@NotNull Context r4, @NotNull Function0<Unit> r5) {
        Intrinsics.checkNotNullParameter(r4, "context");
        Intrinsics.checkNotNullParameter(r5, "callback");
        super(r4);
        this.a = r5;
        Context r6 = getContext();
        Intrinsics.checkNotNullExpressionValue(r6, "context");
        LayoutInflater r1 = LayoutInflater.from(r6);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r1, "from(context)");     // Catch: Exception -> L5
        h r7 = h.c(r1, this, true);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r7, "bindingInflate(this, Vie…PkSearchBinding::inflate)");
        this.b = r7;
        this.c = r.m();
        this.d = r.m();
        this.f = new LinkedHashMap();
        initView();
        E();
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r6, e);
        LayoutInflater r8 = LayoutInflater.from(r6);
        Intrinsics.checkNotNullExpressionValue(r8, "from(context)");
        r7 = h.c(r8, this, true);
        goto L7
    }

    public static final /* synthetic */ List A(PKSearchView r0) {
        return r0.c;
    }

    public static final /* synthetic */ List B(PKSearchView r0) {
        return r0.d;
    }

    public static final /* synthetic */ void C(PKSearchView r0, List r1) {
        r0.c = r1;
    }

    public static final /* synthetic */ void D(PKSearchView r0, List r1) {
        r0.d = r1;
    }

    @SuppressLint({"NotifyDataSetChanged"})
    private final void E() {
        com.yy.base.event.fw.b.b(this);
        this.f.clear();
        ((com.yy.hiyo.channel.plugins.voiceroom.plugin.interactivegame.worldfighting.service.b) ServiceManagerProxy.getService(com.yy.hiyo.channel.plugins.voiceroom.plugin.interactivegame.worldfighting.service.b.class)).nw(new PKSearchView$initData$1(this));
    }

    private static final void F(PKSearchView r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.b.d.setText("");
    }

    private static final boolean H(PKSearchView r0, TextView r1, int r2, KeyEvent r3) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        if (r2 != 3) goto L7;
        a0.a((Activity) r0.getContext());
        return true;
    L7:
        return true;
    }

    private final void initView() {
        this.b.b.setOnClickListener(new com.yy.hiyo.channel.plugins.voiceroom.plugin.interactivegame.worldfighting.search.a(this));
        this.b.d.setOnEditorActionListener(new com.yy.hiyo.channel.plugins.voiceroom.plugin.interactivegame.worldfighting.search.b(this));
        this.b.d.addTextChangedListener(new b(this));
        YYRecyclerView r0 = this.b.f;
        c r1 = new c(this);
        r1.setHasStableIds(true);
        r0.setAdapter(r1);
    }

    public static /* synthetic */ void r(PKSearchView r0, View r1) {
        F(r0, r1);
    }

    public static /* synthetic */ boolean s(PKSearchView r0, TextView r1, int r2, KeyEvent r3) {
        return H(r0, r1, r2, r3);
    }

    public static final /* synthetic */ h u(PKSearchView r0) {
        return r0.b;
    }

    public static final /* synthetic */ Map z(PKSearchView r0) {
        return r0.f;
    }

    @Override // com.yy.base.memoryrecycle.views.YYLinearLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.base.memoryrecycle.views.YYLinearLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        com.yy.base.event.fw.b.c(this);
    }

    @FWEventAnnotation(name = FWEventActionKey.FWAction_On_WorldFightingStateChange, thread = 1)
    public final void onGameStateChange(@NotNull com.yy.base.event.core.d r4) {
        Intrinsics.checkNotNullParameter(r4, CommonCode.Resolution.HAS_RESOLUTION_FROM_APK);
        RoomState r5 = (RoomState) r4.b();
        m.l("PKSearchView", "onGameStateChange state: " + r5, new Object[0]);
        if (r5 != RoomState.Ready) goto L5;
    L6:
        this.a.invoke();
        return;
    L5:
        if (r5 == RoomState.Playing) goto L6;
    }
}
