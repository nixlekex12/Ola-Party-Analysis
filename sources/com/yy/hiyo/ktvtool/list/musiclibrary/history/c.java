package com.yy.hiyo.ktvtool.list.musiclibrary.history;

import android.content.Context;
import android.view.View;
import android.view.animation.Animation;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.live.party.R;
import com.yy.appbase.ui.widget.status.CommonStatusLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.e;
import com.yy.base.utils.r;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.cbase.module.ktv.bean.KTVMusicInfo;
import com.yy.hiyo.ktvtool.list.musiclibrary.view.KTVMusicItemAdapter;
import com.yy.hiyo.mvp.base.f;
import com.yy.hiyo.mvp.base.g;
import java.util.List;

/* JADX INFO: loaded from: classes8.dex */
public class c extends com.yy.hiyo.channel.component.base.ui.widget.a implements g, View.OnClickListener, KTVMusicItemAdapter.e {
    private com.yy.hiyo.ktvtool.list.musiclibrary.history.a g;
    private YYImageView h;
    private RecyclerView i;
    private CommonStatusLayout j;
    private KTVMusicItemAdapter k;
    private com.yy.hiyo.ktvtool.list.musiclibrary.b l;
    private a m;

    interface a {
        void onHide();
    }

    public c(Context r1) {
        super(r1);
        v3();
    }

    private void v3() {
        View.inflate(this.d, R.layout.layout_history_channel, this);
        ((YYTextView) findViewById(R.id.tv_title)).setText(x0.k(R.string.title_ktv_record));
        this.h = (YYImageView) findViewById(R.id.iv_close);
        findViewById(R.id.ll_container).setOnClickListener(this);
        this.h.setOnClickListener(this);
        w3();
    }

    private void w3() {
        LinearLayoutManager r0 = new LinearLayoutManager(getContext());
        this.i = (RecyclerView) findViewById(R.id.rv_song_history);
        this.j = (CommonStatusLayout) findViewById(R.id.csl_status);
        KTVMusicItemAdapter r1 = new KTVMusicItemAdapter(getContext(), 2);
        this.k = r1;
        r1.t(this);
        this.i.setLayoutManager(r0);
        this.i.setAdapter(this.k);
        this.j.showNoData(R.drawable.icon_default_no_data, x0.k(R.string.short_tips_no_song), null);
    }

    @Override // com.yy.hiyo.ktvtool.list.musiclibrary.view.KTVMusicItemAdapter.e
    public void e3(KTVMusicInfo r3) {
        com.yy.hiyo.ktvtool.list.musiclibrary.b r0 = this.l;
        if (r0 == null) goto L6;
        r0.h(r3, "2");
        return;
    }

    @Override // com.yy.hiyo.channel.component.base.ui.widget.a, com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    @Override // com.yy.hiyo.channel.component.base.ui.widget.a, android.view.animation.Animation.AnimationListener
    public void onAnimationEnd(Animation r2) {
        super.onAnimationEnd(r2);
        this.h.setEnabled(true);
        a r3 = this.m;
        if (r3 == null) goto L6;
        r3.onHide();
        return;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View r2) {
        if (r2.getId() != R.id.iv_close) goto L6;
        this.h.setEnabled(false);
        t3();
        return;
    }

    public void setOnHideListener(a r1) {
        this.m = r1;
    }

    public void setOnSelectSongListener(com.yy.hiyo.ktvtool.list.musiclibrary.b r1) {
        this.l = r1;
    }

    public void setPresenter(com.yy.hiyo.ktvtool.list.musiclibrary.history.a r1) {
        this.g = r1;
    }

    @Override // com.yy.hiyo.mvp.base.g
    public /* bridge */ /* synthetic */ void setPresenter(com.yy.hiyo.mvp.base.e r1) {
        setPresenter((com.yy.hiyo.ktvtool.list.musiclibrary.history.a) r1);
    }

    @Override // com.yy.hiyo.mvp.base.g
    public /* bridge */ /* synthetic */ void setViewModel(@NonNull com.yy.hiyo.mvp.base.e r1) {
        f.b(this, r1);
    }

    public void y3(List<KTVMusicInfo> r5) {
        if (r.f(r5) == false) goto L5;
        this.j.showNoData(R.drawable.icon_default_no_data, x0.k(R.string.short_tips_no_song), null);
    L6:
        this.k.setData(r5);
        return;
    L5:
        this.j.hideNoData();
        goto L6
    }
}
