package com.yy.hiyo.ktvtool.upload.scan;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.live.party.R;
import com.yy.appbase.data.MusicPlaylistDBBean;
import com.yy.appbase.ui.widget.status.CommonStatusLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.r;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.DefaultWindow;
import com.yy.framework.core.v;
import com.yy.hiyo.channel.x2;
import java.util.List;

/* JADX INFO: loaded from: classes8.dex */
public class KTVScanLocalMusicWindow extends DefaultWindow implements View.OnClickListener, com.yy.hiyo.channel.cbase.module.ktv.base.d, a.c {
    private YYTextView a;
    private YYTextView b;
    private YYImageView c;
    private RecyclerView d;
    private CommonStatusLayout f;
    private a g;
    private b h;

    public KTVScanLocalMusicWindow(Context r2, b r3) {
        super(r2, r3, "KTVScan");
        this.h = r3;
        uc();
    }

    private void uc() {
        View r0 = LayoutInflater.from(getContext()).inflate(R.layout.window_ktv_scan_local_music_channel, getBarLayer(), true);
        this.c = (YYImageView) r0.findViewById(R.id.iv_back);
        this.a = (YYTextView) r0.findViewById(R.id.tv_title);
        this.b = (YYTextView) r0.findViewById(R.id.tv_rescan);
        this.f = (CommonStatusLayout) r0.findViewById(R.id.csl_status);
        this.d = (RecyclerView) r0.findViewById(R.id.rv_music_list);
        LinearLayoutManager r1 = new LinearLayoutManager(getContext());
        this.d.setLayoutManager(r1);
        a r2 = new a(getContext());
        this.g = r2;
        this.d.setAdapter(r2);
        this.g.u(new c(this));
        this.c.setOnClickListener(new d(this));
        this.b.setOnClickListener(new d(this));
    }

    @Override // com.yy.hiyo.ktvtool.upload.scan.a.c
    public void L1(MusicPlaylistDBBean r3) {
        v.r().e(com.yy.framework.core.d.KTV_SEL_UPLOAD_SONG, r3);
        this.h.n();
    }

    public void hideLoading() {
        this.f.hideLoading();
    }

    public void hideNoData() {
        this.f.hideNoData();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View r3) {
        if (r3.getId() != R.id.iv_back) goto L6;
        this.h.n();
        return;
    L6:
        if (r3.getId() != R.id.tv_rescan) goto L10;
        this.d.setVisibility(8);
        this.h.zO(true);
        return;
    }

    public void showLoading() {
        this.a.setText(x0.k(R.string.title_local_music));
        this.f.showLoading(x0.k(R.string.tips_scanning), x2.K, w0.d(130.0f), w0.d(130.0f));
    }

    public void showNoData() {
        this.f.showNoDataCenter(R.drawable.icon_search_result_no_data, x0.k(R.string.tips_no_music_available), null);
    }

    public void wc(List<MusicPlaylistDBBean> r3) {
        this.d.setVisibility(0);
        if (r.f(r3) == true) goto L5;
        YYTextView r0 = this.a;
        int r1 = R.string.tip_choose_local_song;
    L6:
        r0.setText(x0.k(r1));
        this.g.setData(r3);
        return;
    L5:
        r0 = this.a;
        r1 = R.string.title_local_music;
        goto L6
    }
}
