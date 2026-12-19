package com.yy.hiyo.channel.plugins.micup.songrepo;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.ui.widget.status.CommonStatusLayout;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class h extends YYFrameLayout implements d.a {
    private CommonStatusLayout a;
    private RecyclerView b;

    @NotNull
    private final d c;

    @Nullable
    private f d;

    @Nullable
    private b f;

    public static final class a implements com.yy.appbase.common.f<List<? extends g>> {
        final /* synthetic */ h a;

        a(h r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.common.f
        public void a(long r1, @NotNull String r3) {
            Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.MessageBody.MSG);
            CommonStatusLayout r2 = h.hc(this.a);
            CommonStatusLayout r4 = null;
            if (r2 != null) goto L5;
            Intrinsics.x("statusLayout");
            r2 = null;
        L5:
            r2.hideLoading();
            CommonStatusLayout r5 = h.hc(this.a);
            if (r5 != null) goto L8;
            Intrinsics.x("statusLayout");
        L9:
            r4.showNoData();
            return;
        L8:
            r4 = r5;
            goto L9
        }

        public void b(@Nullable List<g> r4) {
            CommonStatusLayout r0 = h.hc(this.a);
            CommonStatusLayout r1 = null;
            if (r0 != null) goto L5;
            Intrinsics.x("statusLayout");
            r0 = null;
        L5:
            r0.hideLoading();
            if (r4 != null) goto L8;
        L14:
            CommonStatusLayout r5 = h.hc(this.a);
            if (r5 != null) goto L17;
            Intrinsics.x("statusLayout");
        L18:
            r1.showNoData();
            return;
        L17:
            r1 = r5;
            goto L18
        L8:
            if ((!r4.isEmpty()) == false) goto L14;
            h.gc(this.a).setData(r4);
            CommonStatusLayout r6 = h.hc(this.a);
            if (r6 != null) goto L12;
            Intrinsics.x("statusLayout");
        L13:
            r1.hideAllStatus();
            return;
        L12:
            r1 = r6;
            goto L13
        }

        @Override // com.yy.appbase.common.f
        public /* bridge */ /* synthetic */ void onSuccess(List<? extends g> r1) {
            b(r1);
        }
    }

    public h(@Nullable Context r1) {
        super(r1);
        this.c = new d();
        jc();
    }

    public static final /* synthetic */ d gc(h r0) {
        return r0.c;
    }

    private final f getDataProvider() {
        if (this.d != null) goto L5;
        this.d = new f();
    L5:
        f r0 = this.d;
        Intrinsics.e(r0);
        return r0;
    }

    public static final /* synthetic */ CommonStatusLayout hc(h r0) {
        return r0.a;
    }

    private final void jc() {
        LayoutInflater.from(getContext()).inflate(R.layout.layout_song_repo_list_page_channel, this);
        View r0 = findViewById(R.id.status_layout);
        Intrinsics.checkNotNullExpressionValue(r0, "findViewById(R.id.status_layout)");
        this.a = (CommonStatusLayout) r0;
        View r1 = findViewById(R.id.rv_list);
        Intrinsics.checkNotNullExpressionValue(r1, "findViewById(R.id.rv_list)");
        RecyclerView r2 = (RecyclerView) r1;
        this.b = r2;
        RecyclerView r3 = null;
        if (r2 != null) goto L5;
        Intrinsics.x("recyclerView");
        r2 = null;
    L5:
        r2.setOverScrollMode(2);
        RecyclerView r4 = this.b;
        if (r4 != null) goto L8;
        Intrinsics.x("recyclerView");
        r4 = null;
    L8:
        r4.setLayoutManager(new LinearLayoutManager(getContext()));
        RecyclerView r5 = this.b;
        if (r5 != null) goto L11;
        Intrinsics.x("recyclerView");
    L12:
        r3.setAdapter(this.c);
        this.c.v(this);
        return;
    L11:
        r3 = r5;
        goto L12
    }

    @Override // com.yy.hiyo.channel.plugins.micup.songrepo.d.a
    public void Pb(@NotNull g r2) {
        Intrinsics.checkNotNullParameter(r2, "songRepo");
        b r0 = this.f;
        if (r0 == null) goto L6;
        r0.Xa(r2);
        return;
    }

    @Nullable
    public final f getSongRepoDataProvider() {
        return this.d;
    }

    @Nullable
    public final b getSongRepoSelectListener() {
        return this.f;
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void lc() {
        CommonStatusLayout r0 = this.a;
        if (r0 != null) goto L5;
        Intrinsics.x("statusLayout");
        r0 = null;
    L5:
        r0.showLoading();
        getDataProvider().c(new a(this));
    }

    public final void setSongRepoDataProvider(@Nullable f r1) {
        this.d = r1;
    }

    public final void setSongRepoSelectListener(@Nullable b r1) {
        this.f = r1;
    }
}
